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

package com.faendir.zachtronics.bot.ms.validation;


import com.faendir.zachtronics.bot.ms.model.MsPuzzle;
import com.faendir.zachtronics.bot.ms.model.MsScore;
import com.faendir.zachtronics.bot.ms.model.MsSubmission;
import com.faendir.zachtronics.bot.validation.ValidationException;
import jakarta.annotation.Nullable;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Arrays;

/** Wrapper for libmoleksimlatz from the molek-simlaz project */
public class MsValidator {
    private static final int CYCLES_LIMIT = 100_000;

    private MsValidator() {}

    public static MsSubmission validate(byte[] data, @Nullable String displayLink) throws ValidationException {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment solution = arena.allocateFrom(ValueLayout.JAVA_BYTE, data);
            MemorySegment sim = MolekSimlatzWrapper.moleksimlatz_create(solution, data.length)
                                                   .reinterpret(arena, MolekSimlatzWrapper::moleksimlatz_destroy);

            if (!getErrorMessage(sim).isEmpty()) {
                throw new ValidationException("```\n" + getErrorMessage(sim) + "\n```");
            }

            int puzzleId = MolekSimlatzWrapper.moleksimlatz_get_puzzle_id(sim);
            MsPuzzle puzzle = Arrays.stream(MsPuzzle.values())
                                    .filter(p -> p.getNumber() == puzzleId)
                                    .findFirst()
                                    .orElseThrow(() -> new ValidationException("Failed to deduce puzzle from submission"));

            boolean result = MolekSimlatzWrapper.moleksimlatz_simulate(sim, CYCLES_LIMIT);
            if (!result) {
                throw new ValidationException("```\n" + getErrorMessage(sim) + "\n```");
            }

            MsScore score = new MsScore((int) MolekSimlatzWrapper.moleksimlatz_get_cycles(sim),
                                        Byte.toUnsignedInt(MolekSimlatzWrapper.moleksimlatz_get_modules(sim)),
                                        Byte.toUnsignedInt(MolekSimlatzWrapper.moleksimlatz_get_symbols(sim)));

            return new MsSubmission(puzzle, score, displayLink, data);
        }
    }

    private static String getErrorMessage(MemorySegment sim) {
        return MolekSimlatzWrapper.moleksimlatz_get_error(sim).getString(0);
    }
}
