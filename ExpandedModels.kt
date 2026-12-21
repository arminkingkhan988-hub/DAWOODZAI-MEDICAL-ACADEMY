package com.example.data.model

import com.example.data.prefs.AppLanguage

/**
 * Represents an educational visual asset (generated illustration or interactive Canvas diagram)
 * attached to a lesson, with full bilingual labels, captions, part explanations, and honest status.
 */
data class LessonVisual(
    val id: String,
    val visualKey: String,
    val title: BiText,
    val caption: BiText,
    val partExplanations: List<BiText>,
    val isPendingHighRes: Boolean = false
)

/**
 * Holds additional deep 25-section fields (Classification, Anatomy, Physiology, Clinical Case,
 * multi-image gallery, related lessons) for diseases so every lesson delivers textbook-grade depth
 * in both English and natural Afghan Pashto without breaking existing database rows or routes.
 */
data class DeepDiseaseExtra(
    val classification: BiText,
    val relatedAnatomy: BiText,
    val physiology: BiText,
    val clinicalCase: BiText,
    val relatedLinks: List<Pair<String, BiText>>, // Pair(route, label)
    val visuals: List<LessonVisual>
)

/**
 * Deep organ extras: shape/size, tissue/histology structure, and multiple labeled diagrams.
 */
data class DeepOrganExtra(
    val shapeAndSize: BiText,
    val tissueStructure: BiText,
    val visuals: List<LessonVisual>
)

/**
 * Deep microorganism extras: established size range and multiple structure/life-cycle diagrams.
 */
data class DeepMicrobeExtra(
    val sizeRange: String,
    val visuals: List<LessonVisual>
)

/**
 * Deep nursing skill extras: indications, contraindications, practical clinical case, and diagrams.
 */
data class DeepNursingExtra(
    val indications: BiText,
    val contraindications: BiText,
    val practicalCase: BiText,
    val visuals: List<LessonVisual>
)

/**
 * Deep lab test extras: abnormal results breakdown, related diseases, and specimen diagram.
 */
data class DeepLabExtra(
    val abnormalResults: BiText,
    val relatedDiseases: BiText,
    val visuals: List<LessonVisual>
)

fun BiText.bilingual(lang: AppLanguage): String = if (lang == AppLanguage.PS) ps else en
