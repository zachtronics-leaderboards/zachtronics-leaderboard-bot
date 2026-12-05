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

package com.faendir.zachtronics.bot.ms.rest;

import com.faendir.zachtronics.bot.repository.CategoryRecord;
import com.faendir.zachtronics.bot.rest.GameRestController;
import com.faendir.zachtronics.bot.rest.dto.CategoryDTO;
import com.faendir.zachtronics.bot.rest.dto.GroupDTO;
import com.faendir.zachtronics.bot.ms.model.MsCategory;
import com.faendir.zachtronics.bot.ms.model.MsGroup;
import com.faendir.zachtronics.bot.ms.model.MsPuzzle;
import com.faendir.zachtronics.bot.ms.model.MsRecord;
import com.faendir.zachtronics.bot.ms.repository.MsSolutionRepository;
import com.faendir.zachtronics.bot.ms.rest.dto.MsPuzzleDTO;
import com.faendir.zachtronics.bot.ms.rest.dto.MsRecordDTO;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

@RestController
@RequestMapping("/ms")
@RequiredArgsConstructor
public class MsController implements GameRestController<GroupDTO, MsPuzzleDTO, CategoryDTO, MsRecordDTO> {

    private final MsSolutionRepository repository;

    @Getter
    private final List<GroupDTO> groups = Arrays.stream(MsGroup.values()).map(GroupDTO::fromGroup).toList();

    @Getter
    private final List<MsPuzzleDTO> puzzles = Arrays.stream(MsPuzzle.values()).map(MsPuzzleDTO::fromPuzzle).toList();

    @Override
    public MsPuzzleDTO getPuzzle(String puzzleId) {
        return MsPuzzleDTO.fromPuzzle(findPuzzle(puzzleId));
    }

    @Override
    public List<MsPuzzleDTO> listPuzzlesByGroup(String groupId) {
        MsGroup group = findGroup(groupId);
        return Arrays.stream(MsPuzzle.values()).filter(p -> p.getGroup() == group).map(MsPuzzleDTO::fromPuzzle).toList();
    }

    @Getter
    private final List<CategoryDTO> categories = Arrays.stream(MsCategory.values()).map(CategoryDTO::fromCategory).toList();

    @Override
    public CategoryDTO getCategory(String categoryId) {
        return CategoryDTO.fromCategory(findCategory(categoryId));
    }

    @Override
    public List<MsRecordDTO> listRecords(String puzzleId, @Nullable Boolean includeFrontier) {
        MsPuzzle puzzle = findPuzzle(puzzleId);
        return repository.findCategoryHolders(puzzle, includeFrontier != null && includeFrontier).stream()
                         .map(MsRecordDTO::fromCategoryRecord)
                         .toList();
    }

    @Override
    public @Nullable MsRecordDTO getRecord(String puzzleId, String categoryId) {
        MsPuzzle puzzle = findPuzzle(puzzleId);
        MsCategory category = findCategory(categoryId);
        MsRecord record = repository.find(puzzle, category);
        if (record != null)
            return MsRecordDTO.fromCategoryRecord(new CategoryRecord<>(record, EnumSet.of(category)));
        else
            return null;
    }

    private static MsPuzzle findPuzzle(String puzzleId) {
        return Arrays.stream(MsPuzzle.values())
                     .filter(p -> p.name().equalsIgnoreCase(puzzleId))
                     .findFirst()
                     .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Puzzle " + puzzleId + " not found."));
    }

    private static MsCategory findCategory(String categoryId) {
        return Arrays.stream(MsCategory.values())
                     .filter(c -> c.name().equalsIgnoreCase(categoryId))
                     .findFirst()
                     .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category " + categoryId + " not found."));
    }

    private static MsGroup findGroup(String groupId) {
        return Arrays.stream(MsGroup.values())
                     .filter(g -> g.name().equalsIgnoreCase(groupId))
                     .findFirst()
                     .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Group " + groupId + " not found."));
    }
}
