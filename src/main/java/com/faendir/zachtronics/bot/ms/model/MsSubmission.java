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

package com.faendir.zachtronics.bot.ms.model;

import com.faendir.zachtronics.bot.model.Submission;
import com.faendir.zachtronics.bot.ms.validation.MsValidator;
import com.faendir.zachtronics.bot.utils.Utils;
import com.faendir.zachtronics.bot.validation.ValidationException;
import lombok.Value;
import lombok.With;
import org.jspecify.annotations.Nullable;

@Value
public class MsSubmission implements Submission<MsCategory, MsPuzzle> {
    MsPuzzle puzzle;
    MsScore score;
    @With @Nullable String displayLink;
    byte[] data;

    @Override
    public @Nullable String getAuthor() {
        return null;
    }

    /**
     * @throws ValidationException if we can't correctly parse metadata
     */
    public static MsSubmission fromData(byte[] data, @Nullable String displayLink) throws ValidationException {
        return MsValidator.validate(data, displayLink);
    }

    public static MsSubmission fromLink(String link, @Nullable String displayLink) {
        byte[] data = Utils.downloadFile(link).getData();
        return fromData(data, displayLink);
    }
}
