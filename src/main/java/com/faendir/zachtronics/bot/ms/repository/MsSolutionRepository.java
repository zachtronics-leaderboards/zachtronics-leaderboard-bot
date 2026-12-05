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

import com.faendir.zachtronics.bot.git.GitRepository;
import com.faendir.zachtronics.bot.model.DisplayContext;
import com.faendir.zachtronics.bot.reddit.RedditService;
import com.faendir.zachtronics.bot.reddit.Subreddit;
import com.faendir.zachtronics.bot.repository.AbstractSolutionRepository;
import com.faendir.zachtronics.bot.ms.model.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

import static com.faendir.zachtronics.bot.ms.model.MsCategory.*;
import static com.faendir.zachtronics.bot.ms.model.MsMetric.*;

@Component
@RequiredArgsConstructor
@Getter(AccessLevel.PROTECTED)
public class MsSolutionRepository extends AbstractSolutionRepository<MsCategory, MsPuzzle, MsScore, MsSubmission, MsRecord, MsSolution> {
    private final MsCategory[][] wikiCategories = {{CM, CS}, {MC, MS}, {SC, SM}};
    private final RedditService redditService;
    private final Subreddit subreddit = Subreddit.MOLEK_SYNTEZ;

    @Qualifier("msRepository")
    private final GitRepository gitRepo;
    private final Class<MsCategory> categoryClass = MsCategory.class;
    private final Function<String[], MsSolution> solUnmarshaller = MsSolution::unmarshal;
    private final List<Comparator<MsScore>> frontierComparators = List.of(CYCLES, MODULES, SYMBOLS);
    private final List<MsPuzzle> trackedPuzzles = Arrays.asList(MsPuzzle.values());

    @Override
    protected String wikiPageName(@Nullable MsPuzzle puzzle) {
        return "index";
    }

    @Override
    protected MsSolution makeCandidateSolution(MsSubmission submission) {
        return new MsSolution(submission.getScore(), submission.getDisplayLink());
    }

    @Override
    protected Path relativePuzzlePath(MsPuzzle puzzle) {
        return Path.of(puzzle.getGroup().name()).resolve(puzzle.name());
    }

    static String makeFilename(MsPuzzle puzzle, MsScore score) {
        return puzzle.getPrefix() + "-" + score.toDisplayString(DisplayContext.fileName()) + ".solution";
    }

    @Override
    protected String makeArchiveLink(MsPuzzle puzzle, MsScore score) {
        return makeArchiveLink(puzzle, makeFilename(puzzle, score));
    }

    @Override
    protected Path makeArchivePath(Path puzzlePath, MsScore score) {
        MsPuzzle puzzle = MsPuzzle.valueOf(puzzlePath.getFileName().toString());
        return puzzlePath.resolve(makeFilename(puzzle, score));
    }
}
