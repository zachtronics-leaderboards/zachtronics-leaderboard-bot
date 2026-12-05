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

import com.faendir.zachtronics.bot.model.Puzzle;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

@Getter
public enum MsPuzzle implements Puzzle<MsCategory> {
    PEROXIDE(2, "Peroxide", MsGroup.MAIN_PUZZLES, "hydrogen-peroxide"),
    ETHANOL(5, "Ethanol", MsGroup.MAIN_PUZZLES, "ethanol"),
    NITROUS_OXIDE(4, "Nitrous Oxide", MsGroup.MAIN_PUZZLES, "nitrous-oxide"),
    AMPHETAMINE(19, "Amphetamine", MsGroup.MAIN_PUZZLES, "amphetamine"),
    GHB(6, "GHB", MsGroup.MAIN_PUZZLES, "yhydroxybutyric"),
    DIETHYL_ETHER(33, "Diethyl Ether", MsGroup.MAIN_PUZZLES, "diethyl-ether"),
    CHLOROFORM(35, "Chloroform", MsGroup.MAIN_PUZZLES, "chloroform"),
    DMSO(32, "DMSO", MsGroup.MAIN_PUZZLES, "dimethyl-sulfoxide"),
    T_CYPROMINE(8, "T-Cypromine", MsGroup.MAIN_PUZZLES, "tranylcypromine"),
    ASPIRIN(24, "Aspirin", MsGroup.MAIN_PUZZLES, "aspirin"),
    DAPSONE(39, "Dapsone", MsGroup.MAIN_PUZZLES, "dapsone"),
    PROPOFOL(14, "Propofol", MsGroup.MAIN_PUZZLES, "propofol"),
    DMAA(21, "DMAA", MsGroup.MAIN_PUZZLES, "methylhexanamine"),
    MESCALINE(40, "Mescaline", MsGroup.MAIN_PUZZLES, "mescaline"),
    KETAMINE(13, "Ketamine", MsGroup.MAIN_PUZZLES, "ketamine"),
    KOJIC_ACID(31, "Kojic Acid", MsGroup.MAIN_PUZZLES, "kojic-acid"),
    METFORMIN(22, "Metformin", MsGroup.MAIN_PUZZLES, "metformin"),
    VALNOCTAMIDE(36, "Valnoctamide", MsGroup.MAIN_PUZZLES, "valnoctamide"),
    EPINEPHRINE(26, "Epinephrine", MsGroup.MAIN_PUZZLES, "epinephrine"),
    BZP(27, "BZP", MsGroup.MAIN_PUZZLES, "benzylpiperazine"),
    PIRACETAM(34, "Piracetam", MsGroup.MAIN_PUZZLES, "piracetam"),
    PYRAZINAMIDE(28, "Pyrazinamide", MsGroup.MAIN_PUZZLES, "pyrazinamide"),
    DIMERCAPROL(10, "Dimercaprol", MsGroup.MAIN_PUZZLES, "dimercaprol"),
    PHENCYCLIDINE(18, "Phencyclidine", MsGroup.MAIN_PUZZLES, "phencyclidine"),
    DMT(15, "DMT", MsGroup.MAIN_PUZZLES, "dimethyltryptamine"),
    BARBITAL(20, "Barbital", MsGroup.MAIN_PUZZLES, "barbital"),
    MDMA(9, "MDMA", MsGroup.MAIN_PUZZLES, "mdma"),
    MEBICAR(17, "Mebicar", MsGroup.MAIN_PUZZLES, "mebicar"),
    LIDOCAINE(29, "Lidocaine", MsGroup.MAIN_PUZZLES, "lidocaine"),
    MODAFINIL(25, "Modafinil", MsGroup.MAIN_PUZZLES, "modafinil"),
    SERTRALINE(23, "Sertraline", MsGroup.MAIN_PUZZLES, "sertraline"),
    PROPRANOLOL(37, "Propranolol", MsGroup.MAIN_PUZZLES, "propranolol"),
    DMTB(41, "DMTB", MsGroup.MAIN_PUZZLES, "dimethylthiambutene"),
    DIAZEPAM(38, "Diazepam", MsGroup.MAIN_PUZZLES, "diazepam"),

    ETHCHLORVYNOL(77, "Ethchlorvynol", MsGroup.EXTRA_PUZZLES, "ethchlorvynol"),
    CHLORAL_HYDRATE(76, "Chloral Hydrate", MsGroup.EXTRA_PUZZLES, "chloral-hydrate"),
    MUSTARD_GAS(60, "Mustard Gas", MsGroup.EXTRA_PUZZLES, "mustard-gas"),
    S_HEXAFLUORIDE(52, "S-Hexafluoride", MsGroup.EXTRA_PUZZLES, "sulfur-hexafluoride"),
    SARIN(61, "Sarin", MsGroup.EXTRA_PUZZLES, "sarin"),
    LYSINE(72, "Lysine", MsGroup.EXTRA_PUZZLES, "lysine"),
    INOSITOL(50, "Inositol", MsGroup.EXTRA_PUZZLES, "inositol"),
    MEXILETINE(68, "Mexiletine", MsGroup.EXTRA_PUZZLES, "mexiletine"),
    FOSFOMYCIN(59, "Fosfomycin", MsGroup.EXTRA_PUZZLES, "fosfomycin"),
    PARACETAMOL(62, "Paracetamol", MsGroup.EXTRA_PUZZLES, "paracetamol"),
    CLODRONIC_ACID(63, "Clodronic Acid", MsGroup.EXTRA_PUZZLES, "clodronic-acid"),
    IBUPROFEN(46, "Ibuprofen", MsGroup.EXTRA_PUZZLES, "ibuprofen"),
    FLIPIPERAZINE(74, "Flipiperazine", MsGroup.EXTRA_PUZZLES, "flipiperazine"),
    HEXESTROL(66, "Hexestrol", MsGroup.EXTRA_PUZZLES, "hexestrol"),
    ALTRETAMINE(70, "Altretamine", MsGroup.EXTRA_PUZZLES, "altretamine"),
    FLUOROURACIL(55, "Fluorouracil", MsGroup.EXTRA_PUZZLES, "fluorouracil"),
    NERAMEXANE(75, "Neramexane", MsGroup.EXTRA_PUZZLES, "neramexane"),
    ISOFLURANE(49, "Isoflurane", MsGroup.EXTRA_PUZZLES, "isoflurane"),
    PTU(48, "PTU", MsGroup.EXTRA_PUZZLES, "propylthiouracil"),
    VITAMIN_B6(51, "Vitamin B6", MsGroup.EXTRA_PUZZLES, "vitamin-b6"),
    VITAMIN_C(73, "Vitamin C", MsGroup.EXTRA_PUZZLES, "vitamin-c"),
    METHAQUALONE(65, "Methaqualone", MsGroup.EXTRA_PUZZLES, "methaqualone"),
    PYRIMETHAMINE(71, "Pyrimethamine", MsGroup.EXTRA_PUZZLES, "pyrimethamine"),
    ETHAMBUTOL(57, "Ethambutol", MsGroup.EXTRA_PUZZLES, "ethambutol"),
    LAMOTRIGINE(64, "Lamotrigine", MsGroup.EXTRA_PUZZLES, "lamotrigine"),
    THIOTEPA(67, "Thiotepa", MsGroup.EXTRA_PUZZLES, "thiotepa"),
    CYTOPHOSPHANE(56, "Cytophosphane", MsGroup.EXTRA_PUZZLES, "cytophosphane"),
    BITHIONOL(79, "Bithionol", MsGroup.EXTRA_PUZZLES, "bithionol"),
    HCTZ(53, "HCTZ", MsGroup.EXTRA_PUZZLES, "hydrochlorothiazide"),
    NITROGLYCERIN(58, "Nitroglycerin", MsGroup.EXTRA_PUZZLES, "nitroglycerin"),
    CAFFEINE(16, "Caffeine", MsGroup.EXTRA_PUZZLES, "caffeine"),
    THALIDOMIDE(78, "Thalidomide", MsGroup.EXTRA_PUZZLES, "thalidomide"),
    PROMAZINE(69, "Promazine", MsGroup.EXTRA_PUZZLES, "promazine"),
    MIANSERIN(54, "Mianserin", MsGroup.EXTRA_PUZZLES, "mianserin");

    private final int number;
    private final String displayName;
    private final MsGroup group;
    private final String prefix;
    private final MsType type = MsType.STANDARD;
    private final List<MsCategory> supportedCategories = Arrays.asList(MsCategory.values());
    private final String link;

    MsPuzzle(int number, String displayName, MsGroup group, String prefix) {
        this.number = number;
        this.displayName = displayName;
        this.group = group;
        this.prefix = prefix;
        this.link = "https://zlbb.faendir.com/ms/" + name();
    }

}
