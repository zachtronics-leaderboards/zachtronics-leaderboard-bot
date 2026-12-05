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

import com.faendir.zachtronics.bot.discord.command.AbstractSubmitCommand;
import com.faendir.zachtronics.bot.discord.command.option.CommandOption;
import com.faendir.zachtronics.bot.discord.command.security.Secured;
import com.faendir.zachtronics.bot.ms.MsQualifier;
import com.faendir.zachtronics.bot.ms.model.MsCategory;
import com.faendir.zachtronics.bot.ms.model.MsPuzzle;
import com.faendir.zachtronics.bot.ms.model.MsRecord;
import com.faendir.zachtronics.bot.ms.model.MsSubmission;
import com.faendir.zachtronics.bot.ms.repository.MsSolutionRepository;
import discord4j.core.event.domain.interaction.ChatInputInteractionEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.faendir.zachtronics.bot.discord.command.option.OptionHelpersKt.*;

@RequiredArgsConstructor
@Component
@MsQualifier
public class MsSubmitCommand extends AbstractSubmitCommand<MsCategory, MsPuzzle, MsSubmission, MsRecord> {
    private final CommandOption<String, String> solutionOption = solutionOptionBuilder().required().build();
    private final CommandOption<@Nullable String, @Nullable String> imageOption = imageOptionBuilder().build();
    @Getter
    private final List<CommandOption<?, ?>> options = List.of(solutionOption, imageOption);
    @Getter
    private final Secured secured = MsSecured.SUBMIT;
    @Getter
    private final MsSolutionRepository repository;

    @Override
    public MsSubmission parseSubmission(ChatInputInteractionEvent event) {
        return MsSubmission.fromLink(solutionOption.get(event), imageOption.get(event));
    }
}
