/*
 * Copyright (c) 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.faendir.zachtronics.bot.ms.repository;

import com.faendir.zachtronics.bot.BotTest;
import com.faendir.zachtronics.bot.TestConfigurationKt;
import com.faendir.zachtronics.bot.config.GitProperties;
import com.faendir.zachtronics.bot.git.GitRepository;
import com.faendir.zachtronics.bot.ms.model.*;
import com.faendir.zachtronics.bot.reddit.RedditService;
import com.faendir.zachtronics.bot.reddit.Subreddit;
import com.faendir.zachtronics.bot.repository.CategoryRecord;
import com.faendir.zachtronics.bot.repository.SubmitResult;
import com.faendir.zachtronics.bot.validation.ValidationException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@BotTest
@Disabled("Massive tests only for manual testing or migrations")
public class MsManualTest {

    @Autowired
    private MsSolutionRepository repository;
    @Autowired
    private RedditService redditService;

    @TestConfiguration
    static class RepositoryConfiguration {
        @Bean("msRepository")
        public static GitRepository msRepository(GitProperties gitProperties) {
            return TestConfigurationKt.readOnlyLocalClone("../molek_syntez/leaderboard", gitProperties);
        }
    }

    @Test
    public void testFullIO() throws IOException {
        for (MsPuzzle p : repository.getTrackedPuzzles()) {

            Iterable<MsRecord> records = repository.findCategoryHolders(p, true).stream()
                                                   .map(CategoryRecord::getRecord)
                ::iterator;
            for (MsRecord r : records) {
                MsSubmission submission = new MsSubmission(p, r.getScore(), r.getDisplayLink(),
                                                           Files.readAllBytes(r.getDataPath()));
                repository.submit(submission);
            }

            System.out.println("Done " + p.getDisplayName());
        }
        System.out.println("Done");
    }

    @Test
    public void rebuildRedditWiki() {
        repository.rebuildRedditLeaderboard(null);
        String page = redditService.getWikiPage(Subreddit.MOLEK_SYNTEZ, repository.wikiPageName(null))
                                   .replaceAll("file:[^()]+/leaderboard/",
                                               "https://raw.githubusercontent.com/zachtronics-leaderboards/molek-syntez-leaderboard/master");
        System.out.println(page);
    }

    @Test
    public void createWiki() {
        StringBuilder page = new StringBuilder();
        for (MsGroup group : MsGroup.values()) {
            String header = String.format("""
                                          ### %s
                                          
                                          | Level | Cycles | Modules | Symbols
                                          | ---  | ---  | --- | ---
                                          """, group.getDisplayName());
            page.append(header);
            String groupTable = repository.getTrackedPuzzles().stream()
                                          .filter(p -> p.getGroup() == group)
                                          .map(p -> String.format("| [%s](%s) | | | \n", p.getDisplayName(), p.getLink()))
                                          .collect(Collectors.joining("|\n"));
            page.append(groupTable).append('\n');
        }
        System.out.println(page);
    }

    @Test
    public void initLeaderboard() throws IOException {
        Path repoPath = Path.of("../molek_syntez/leaderboard");
        for (MsPuzzle puzzle : repository.getTrackedPuzzles()) {
            Path puzzlePath = repoPath.resolve(repository.relativePuzzlePath(puzzle));
            if (!Files.exists(puzzlePath)) {
                Files.createDirectories(puzzlePath);
            }
            Path indexPath = puzzlePath.resolve("solutions.psv");
            if (!Files.exists(indexPath)) {
                Files.createFile(indexPath);
            }
            Path readmePath = puzzlePath.resolve("README.txt");
            if (!Files.exists(readmePath)) {
                Files.createSymbolicLink(readmePath, Path.of("solutions.psv"));
            }
        }
    }

    @Test
    public void validateLeaderboard() throws IOException {
        Path repoPath = Path.of("../molek_syntez/leaderboard");

        for (MsPuzzle puzzle : repository.getTrackedPuzzles()) {
            Path puzzlePath = repoPath.resolve(repository.relativePuzzlePath(puzzle));
            List<MsSolution> solutions = repository.unmarshalSolutions(puzzlePath);

            for (MsSolution solution : solutions) {
                Path dataPath = repository.makeArchivePath(puzzlePath, solution.getScore());
                if (!Files.exists(dataPath)) {
                    System.err.println("Missing data for " + repoPath.relativize(dataPath));
                    continue;
                }
                byte[] data = Files.readAllBytes(dataPath);
                MsSubmission submission;
                try {
                    submission = MsSubmission.fromData(data, solution.getDisplayLink());
                } catch (ValidationException e) {
                    System.err.println(repoPath.relativize(dataPath) + ": " + e.getMessage());
                    continue;
                }

                assertEquals(puzzle, submission.getPuzzle());
                assertEquals(solution.getScore(), submission.getScore());
            }
        }
    }

    @Test
    public void tagNewCategories() throws IOException {
        Path repoPath = Path.of("../molek_syntez/leaderboard");

        for (MsPuzzle puzzle : repository.getTrackedPuzzles()) {
            Path puzzlePath = repoPath.resolve(repository.relativePuzzlePath(puzzle));
            List<MsSolution> solutions = repository.unmarshalSolutions(puzzlePath);
            if (solutions.isEmpty())
                continue;

            solutions.stream().map(MsSolution::getCategories).forEach(Set::clear);
            for (MsCategory category : puzzle.getSupportedCategories()) {
                solutions.stream()
                         .filter(s -> category.supportsScore(s.getScore()))
                         .min(Comparator.comparing(MsSolution::getScore, category.getScoreComparator()))
                         .orElseThrow()
                         .getCategories()
                         .add(category);
            }
            repository.marshalSolutions(solutions, puzzlePath);
        }
    }

    @Test
    public void submitSaveFolder() throws IOException {
        List<String> authors = List.of("ToughThought");
//        List<String> authors = Files.list(Path.of("../molek_syntez/saves/")).map(p -> p.getFileName().toString()).sorted().toList();

        for (String author : authors) {
            System.out.println("Starting: " + author);
            Path basePath = Path.of("../molek_syntez/saves/" + author);

            try (Stream<Path> walkStream = Files.walk(basePath, FileVisitOption.FOLLOW_LINKS)) {
                Iterable<Path> paths = walkStream.filter(p -> p.getFileName().toString().endsWith(".solution"))
                    ::iterator;
                for (Path path : paths) {
                    byte[] data = Files.readAllBytes(path);
                    MsSubmission submission;
                    try {
                        submission = MsSubmission.fromData(data, null);
                    }
                    catch (Exception e) {
                        if (e instanceof ValidationException) {
                            String message = e.getMessage().replaceAll("\n?```\n?", "");
                            if (
                                message.equals("Invalid Puzzle ID") ||
                                message.equals("Timeout (cycle 100000) reached") ||
                                message.equals("Incorrect Product") ||
                                message.equals("Atom-Atom Collision") ||
                                message.equals("Atom-Wall Collision")
                            )
                                continue;
                        }
                        System.err.println(path);
                        throw e;
                    }
//                    assertThat(path.getFileName().toString()).startsWith(submission.getPuzzle().getId());

                    SubmitResult<MsRecord, MsCategory> result = repository.submit(submission);
                    if (result instanceof SubmitResult.Updated<MsRecord, MsCategory> update) {
                        MsRecord record = update.getOldRecord().getRecord();
                        if (record.getScore().equals(submission.getScore())) {
                            result = repository.submit(submission.withDisplayLink(record.getDisplayLink()));
                        }
                    }
                    System.out.println(result);
                }
            }
        }

        /*
        rsync -a --delete --exclude=README.txt $(ls -1dt /tmp/leaderboard* | head -n1)/* ../molek_syntez/leaderboard/
         */

        System.out.println("Done");
    }

    @Test
    public void importFromOldLb() throws IOException {
        // Peroxide     | [6/10/6](https://imgur.com/a/xI5sG3k)
        Pattern pattern = Pattern.compile("\\[?" + MsScore.REGEX_SCORE + "(?:\\]\\((?<displayLink>[^)]+)\\))?");
        Path oldPath = Path.of("../molek_syntez/index_old.md");

        MsPuzzle puzzle = null;
        List<String> lines = Files.readAllLines(oldPath);
        for (String line : lines) {
            String[] fields = line.split(" *\\| *");
            if (puzzle == null || !fields[0].isBlank()) {
                puzzle = Arrays.stream(MsPuzzle.values())
                               .filter(p -> p.getDisplayName().equals(fields[0]))
                               .findFirst().orElseThrow();
            }
            for (int i = 1; i < fields.length; i++) {
                if (fields[i].isBlank())
                    continue;
                Matcher m = pattern.matcher(fields[i]);
                if (!m.matches()) {
                    System.err.println("Failed to parse: " + fields[i]);
                    continue;
                }
                String displayLink = m.group("displayLink");
                MsScore score = MsScore.parseScore(m);
                MsSubmission submission = new MsSubmission(puzzle, score, displayLink, new byte[0]);
                repository.submit(submission);
            }
        }
        // find . -size 0 -print -delete
    }

}
