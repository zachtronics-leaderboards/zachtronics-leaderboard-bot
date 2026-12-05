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

import com.faendir.zachtronics.bot.model.CategoryJava;
import lombok.Getter;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import static com.faendir.zachtronics.bot.ms.model.MsMetric.*;
import static com.faendir.zachtronics.bot.ms.model.MsType.STANDARD;

@Getter
public enum MsCategory implements CategoryJava<MsCategory, MsScore, MsMetric> {
    CM(List.of(CYCLES, MODULES, SYMBOLS), 0b100),
    CS(List.of(CYCLES, SYMBOLS, MODULES), 0b100),

    MC(List.of(MODULES, CYCLES, SYMBOLS), 0b010),
    MS(List.of(MODULES, SYMBOLS, CYCLES), 0b010),

    SC(List.of(SYMBOLS, CYCLES, MODULES), 0b001),
    SM(List.of(SYMBOLS, MODULES, CYCLES), 0b001);

    /** contains <tt>%d%s%d%s%d</tt> plus a bunch of <tt>*</tt> most likely */
    static final String[] FORMAT_STRINGS = {"%d%s%d%s%d", "%d%s%d%s**%d**", "%d%s**%d**%s%d", "", "**%d**%s%d%s%d"};

    private final String displayName;
    private final List<MsMetric> metrics;
    private final Comparator<MsScore> scoreComparator;
    private final Set<MsType> supportedTypes = Collections.singleton(STANDARD);
    private final int scoreFormatId;

    MsCategory(List<MsMetric> metrics, int scoreFormatId) {
        this.displayName = name();
        this.metrics = metrics;
        this.scoreComparator = makeCategoryComparator(metrics);
        this.scoreFormatId = scoreFormatId;
    }

    @Override
    public boolean supportsScore(MsScore score) {
        return true;
    }
}
