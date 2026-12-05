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

import com.faendir.zachtronics.bot.repository.Solution;
import com.faendir.zachtronics.bot.ms.model.MsCategory;
import com.faendir.zachtronics.bot.ms.model.MsPuzzle;
import com.faendir.zachtronics.bot.ms.model.MsRecord;
import com.faendir.zachtronics.bot.ms.model.MsScore;
import lombok.Value;
import lombok.With;
import org.jspecify.annotations.Nullable;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static java.util.Objects.requireNonNull;

@Value
public class MsSolution implements Solution<MsCategory, MsPuzzle, MsScore, MsRecord> {
    MsScore score;
    @With @Nullable String displayLink;
    /** empty if it holds no categories */
    EnumSet<MsCategory> categories = EnumSet.noneOf(MsCategory.class);

    @Override
    public @Nullable String getAuthor() {
        return null;
    }

    @Override
    public MsRecord extendToRecord(MsPuzzle puzzle, @Nullable String dataLink, @Nullable Path dataPath) {
        if (dataPath != null && Files.exists(dataPath))
            return new MsRecord(puzzle, score, displayLink, dataLink, dataPath);
        else
            return new MsRecord(puzzle, score, displayLink, null, null);
    }

    public static MsSolution unmarshal(@Nullable String[] fields) {
        assert fields.length == 3;
        MsScore score = requireNonNull(MsScore.parseScore(requireNonNull(fields[0])));
        String displayLink = fields[1];
        String categories = fields[2];

        MsSolution solution = new MsSolution(score, displayLink);
        if (categories != null)
            Pattern.compile(",").splitAsStream(categories).map(MsCategory::valueOf).forEach(solution.categories::add);
        return solution;
    }

    @Override
    public @Nullable String[] marshal() {
        return new @Nullable String[]{
                score.toDisplayString(),
                displayLink,
                categories.stream()
                          .map(MsCategory::name)
                          .collect(Collectors.joining(","))
        };
    }
}
