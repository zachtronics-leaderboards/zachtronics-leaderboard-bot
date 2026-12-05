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

import com.faendir.zachtronics.bot.discord.command.AbstractShowCommand;
import com.faendir.zachtronics.bot.discord.command.option.CommandOption;
import com.faendir.zachtronics.bot.ms.MsQualifier;
import com.faendir.zachtronics.bot.ms.model.MsCategory;
import com.faendir.zachtronics.bot.ms.model.MsPuzzle;
import com.faendir.zachtronics.bot.ms.model.MsRecord;
import com.faendir.zachtronics.bot.ms.repository.MsSolutionRepository;
import discord4j.core.event.domain.interaction.ChatInputInteractionEvent;
import kotlin.Pair;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
@MsQualifier
public class MsShowCommand extends AbstractShowCommand<MsCategory, MsPuzzle, MsRecord> {
    private final CommandOption<String, MsPuzzle> puzzleOption = MsOptionBuilders.puzzleOptionBuilder().required().build();
    private final CommandOption<String, MsCategory> categoryOption = MsOptionBuilders.categoryOptionBuilder().required().build();
    @Getter
    private final List<CommandOption<?, ?>> options = List.of(puzzleOption, categoryOption);
    @Getter
    private final MsSolutionRepository repository;

    @Override
    public Pair<MsPuzzle, MsCategory> findPuzzleAndCategory(ChatInputInteractionEvent event) {
        MsPuzzle puzzle = puzzleOption.get(event);
        MsCategory category = categoryOption.get(event);
        if (!puzzle.getSupportedCategories().contains(category))
            throw new IllegalArgumentException(
                "Category " + category.getDisplayName() + " does not support " + puzzle.getDisplayName());
        return new Pair<>(puzzle, category);
    }
}
