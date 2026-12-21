package com.example.data.model

/**
 * Shared immutable data models for Phase 9:
 * - Module 1: Advanced Anatomy Academy
 * - Module 2: ECG Academy & Simulator
 * - Module 3: Clinical Case Studies Academy & Decision Simulator
 */

// ─────────────────────── MODULE 1: ADVANCED ANATOMY ACADEMY ───────────────────────

data class AnatomyHotspot(
    val id: String,
    val xFraction: Float, // 0f..1f on normalized 2D schematic canvas
    val yFraction: Float, // 0f..1f on normalized 2D schematic canvas
    val name: BiText,
    val scientificTerm: String,
    val location: BiText,
    val function: BiText,
    val bloodSupply: BiText,
    val nerveSupply: BiText,
    val relatedDiseases: BiText,
    val clinicalImportance: BiText
)

data class ModuleMcq(
    val id: String,
    val question: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val explanation: BiText
)

data class AdvancedAnatomyLesson(
    val id: String,
    val systemNumber: Int,
    val systemName: BiText,
    val structuresCovered: BiText,
    val diagramKey: String,
    val crossSectionLabel: BiText,
    val definition: BiText,
    val location: BiText,
    val structure: BiText,
    val mainFunctions: BiText,
    val bloodSupply: BiText,
    val nerveSupply: BiText,
    val anatomicalRelationships: BiText,
    val clinicalImportance: BiText,
    val commonDiseases: BiText,
    val nursingConsiderations: BiText,
    val englishTerminology: List<String>,
    val pashtoExplanation: String,
    val hotspots: List<AnatomyHotspot>,
    val knowledgeChecks: List<ModuleMcq>,
    val reference: ReferenceItem
)

// ────────────────────────── MODULE 2: ECG ACADEMY ──────────────────────────

enum class EcgAcademyRhythmId {
    NORMAL_SINUS,
    SINUS_BRADYCARDIA,
    SINUS_TACHYCARDIA,
    ATRIAL_FIBRILLATION,
    ATRIAL_FLUTTER,
    SVT,
    PVC,
    VENTRICULAR_TACHYCARDIA,
    VENTRICULAR_FIBRILLATION,
    FIRST_DEGREE_AV_BLOCK,
    SECOND_DEGREE_MOBITZ_I,
    SECOND_DEGREE_MOBITZ_II,
    THIRD_DEGREE_AV_BLOCK,
    BUNDLE_BRANCH_BLOCK,
    ST_ELEVATION_PATTERN,
    ST_DEPRESSION_PATTERN
}

data class EcgConductionStep(
    val order: Int,
    val title: BiText,
    val intrinsicRate: String,
    val role: BiText
)

data class EcgWaveformLesson(
    val id: String,
    val code: String,
    val title: BiText,
    val definition: BiText,
    val physiologicalMeaning: BiText,
    val normalReference: BiText,
    val commonAbnormalities: BiText,
    val contextNote: BiText,
    val highlightSegment: String // "P", "PR", "QRS", "ST", "T", "QT", "RR"
)

data class EcgPaperConcept(
    val id: String,
    val title: BiText,
    val value: String,
    val explanation: BiText
)

data class EcgRhythmLesson(
    val id: EcgAcademyRhythmId,
    val title: BiText,
    val urgency: BiText,
    val isLifeThreatening: Boolean,
    val isRegular: Boolean,
    val defaultHrBpm: Int,
    val minSimHr: Int,
    val maxSimHr: Int,
    val hrAdjustable: Boolean,
    val rateRange: String,
    val prIntervalText: String,
    val qrsDurationText: String,
    val characteristics: BiText,
    val electricalConcept: BiText,
    val clinicalSignificance: BiText,
    val nursingAction: BiText,
    val quiz: ModuleMcq,
    val reference: ReferenceItem
)

data class EcgPracticeExercise(
    val id: String,
    val title: BiText,
    val prompt: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val explanation: BiText
)

// ───────────────────── MODULE 3: CLINICAL CASE STUDIES ACADEMY ─────────────────────

enum class ClinicalCaseCategory(val label: BiText) {
    ALL(BiText("All Cases", "ټولې قضیې")),
    CARDIOLOGY(BiText("Cardiology", "زړه پوهنه")),
    RESPIRATORY(BiText("Respiratory", "تنفسي طب")),
    NEUROLOGY(BiText("Neurology", "عصبي طب")),
    GASTROENTEROLOGY(BiText("Gastroenterology", "هاضمه")),
    INFECTIOUS(BiText("Infectious Diseases", "ساري ناروغۍ")),
    PEDIATRICS(BiText("Pediatrics", "ماشومانو طب")),
    OB_GYN(BiText("OB & Gynecology", "نسایي او ولادي")),
    EMERGENCY(BiText("Emergency Nursing", "عاجل نرسنګ")),
    ENDOCRINOLOGY(BiText("Endocrinology", "انډوکراین")),
    RENAL(BiText("Renal Medicine", "بولي/پښتورګي")),
    HEMATOLOGY(BiText("Hematology", "وینې ناروغۍ")),
    GENERAL_NURSING(BiText("General Nursing", "عمومي نرسنګ"))
}

enum class CaseQuestionType(val label: BiText) {
    MCQ(BiText("Multiple Choice", "څو ټاکنې")),
    TRUE_FALSE(BiText("True / False", "سم / ناسم")),
    PRIORITIZATION(BiText("Prioritization", "لومړیتوب")),
    ABNORMAL_VITAL(BiText("Abnormal Vitals", "غیر عادي نښې")),
    LAB_INTERPRETATION(BiText("Lab Finding", "لابراتوار")),
    SAFEST_RESPONSE(BiText("Safest Response", "خوندي غبرګون"))
}

data class CaseVitalSign(
    val label: String,
    val value: String,
    val isAbnormal: Boolean
)

data class CaseLabResult(
    val test: String,
    val value: String,
    val reference: String,
    val isAbnormal: Boolean
)

data class CaseQuizQuestion(
    val id: String,
    val type: CaseQuestionType,
    val prompt: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val explanation: BiText
)

data class ClinicalCaseStudy(
    val id: String,
    val caseNumber: Int,
    val category: ClinicalCaseCategory,
    val title: BiText,
    val isUrgentEscalation: Boolean,
    val patientProfile: BiText,          // 1. Fictional patient profile
    val presentingComplaint: BiText,     // 2. Presenting complaint
    val historyPresentIllness: BiText,   // 3. HPI
    val medicalHistory: BiText,          // 4. Relevant PMH
    val vitals: List<CaseVitalSign>,     // 5. Vital signs
    val physicalExam: BiText,            // 6. Physical exam findings
    val labs: List<CaseLabResult>,       // 7. Lab results
    val diagnostics: BiText,             // 8. Diagnostic investigations
    val differentials: BiText,           // 9. Differential diagnoses
    val educationalDiagnosis: BiText,    // 10. Most likely educational diagnosis
    val nursingAssessment: BiText,       // 11. Nursing assessment
    val nursingPriorities: BiText,       // 12. Nursing priorities
    val nursingInterventions: BiText,    // 13. Nursing interventions
    val monitoring: BiText,              // 14. Monitoring requirements
    val complications: BiText,           // 15. Potential complications
    val patientEducation: BiText,        // 16. Patient education
    val expectedOutcomes: BiText,        // 17. Expected outcomes
    val answerExplanation: BiText,       // 18. Explanation of clinical reasoning
    val reference: ReferenceItem,        // 19. Reliable medical reference
    val warningSignsOptions: List<BiText>,
    val urgentWarningIndex: Int,
    val questions: List<CaseQuizQuestion> // >= 5 questions per case
)
