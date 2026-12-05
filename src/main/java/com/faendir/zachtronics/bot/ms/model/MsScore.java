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

import com.faendir.zachtronics.bot.model.DisplayContext;
import com.faendir.zachtronics.bot.model.Score;
import com.faendir.zachtronics.bot.utils.Utils;
import lombok.Value;
import org.jspecify.annotations.Nullable;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Value
public class MsScore implements Score<MsCategory> {
    int cycles;
    int modules;
    int symbols;

    /** ccc/mm/ss */
    @Override
    public String toDisplayString(DisplayContext<MsCategory> context) {
        String separator = context.getSeparator();
        int formatId = Utils.getScoreFormatId(context);

        return String.format(MsCategory.FORMAT_STRINGS[formatId], cycles, separator, modules, separator, symbols);
    }

    /** ccc/mm/ss */
    public static final Pattern REGEX_SCORE = Pattern.compile(
            "\\**(?<cycles>\\d+)\\**/\\**(?<modules>\\d+)\\**/\\**(?<symbols>\\d+)\\**");

    /** <tt>ccc/mm/ss</tt>, tolerates extra <tt>*</tt> */
    @Nullable
    public static MsScore parseScore(String string) {
        Matcher m = REGEX_SCORE.matcher(string);
        return m.matches() ? parseScore(m) : null;
    }

    /** we assume m matches */
    public static MsScore parseScore(Matcher m) {
        int cycles = Integer.parseInt(m.group("cycles"));
        int modules = Integer.parseInt(m.group("modules"));
        int symbols = Integer.parseInt(m.group("symbols"));
        return new MsScore(cycles, modules, symbols);
    }
}
