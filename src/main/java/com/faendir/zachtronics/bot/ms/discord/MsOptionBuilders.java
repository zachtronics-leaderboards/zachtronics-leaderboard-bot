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

package com.faendir.zachtronics.bot.ms.discord;

import com.faendir.zachtronics.bot.discord.command.option.CommandOptionBuilder;
import com.faendir.zachtronics.bot.discord.command.option.OptionHelpersKt;
import com.faendir.zachtronics.bot.ms.model.MsCategory;
import com.faendir.zachtronics.bot.ms.model.MsPuzzle;
import org.jspecify.annotations.Nullable;

public class MsOptionBuilders {
    public static CommandOptionBuilder<@Nullable String, @Nullable MsPuzzle> puzzleOptionBuilder() {
        return OptionHelpersKt.enumOptionBuilder("puzzle", MsPuzzle.class, MsPuzzle::getDisplayName)
                              .description("Puzzle name. Can be shortened or abbreviated. E.g. `nitr ox`, `DE`");
    }

    public static CommandOptionBuilder<@Nullable String, @Nullable MsCategory> categoryOptionBuilder() {
        return OptionHelpersKt.enumOptionBuilder("category", MsCategory.class, MsCategory::getDisplayName)
                              .description("Category. E.g. `CM`, `SC`");
    }

    private MsOptionBuilders() {}
}
