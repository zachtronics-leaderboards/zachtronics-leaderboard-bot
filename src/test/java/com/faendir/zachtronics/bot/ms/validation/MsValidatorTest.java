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
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MsValidatorTest {

    @Test
    void validateGood() throws IOException {
        ClassPathResource resource = new ClassPathResource("repositories/ms-leaderboard/MAIN_PUZZLES/peroxide/peroxide-60-10-6.solution");
        byte[] data = Files.readAllBytes(resource.getFile().toPath());

        MsSubmission result = MsValidator.validate(data, "https://li.nk");
        MsSubmission expected = new MsSubmission(MsPuzzle.PEROXIDE, new MsScore(60, 10, 6), "https://li.nk", data);
        assertEquals(expected, result);
    }
}
