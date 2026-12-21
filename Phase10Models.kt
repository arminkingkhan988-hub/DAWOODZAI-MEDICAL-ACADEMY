package com.example.data.model

/**
 * Phase 10 — Advanced Pharmacology Academy immutable models.
 * Covers all 39 therapeutic categories, 1,000+ unique WHO INN generic medicines,
 * complete 30-section bilingual profiles, dosage safety calculations, drug interactions,
 * and honest evidence-verification labeling.
 */

const val UNVERIFIED_DATA_PS = "معتبر معلومات نه دي موندل شوي؛ د متخصصې سرچینې تایید ته اړتیا لري."
const val UNVERIFIED_DATA_EN = "Verified medicine-specific quantitative data is not stored offline; confirm with an authoritative source (WHO EML, FDA DailyMed, NHS/BNF, or national guideline)."

enum class MedicineCategoryCode(
    val number: Int,
    val labelEn: String,
    val labelPs: String,
    val diagramMode: String // "CELL_WALL", "RECEPTOR", "ENZYME", "ION_CHANNEL", "DNA_RNA", "HORMONE", "IMMUNE", "METABOLIC"
) {
    ANTIBIOTICS(1, "Antibiotics", "انټي بیوتیکونه", "CELL_WALL"),
    ANTIVIRALS(2, "Antivirals", "د ویروس ضد درمل", "DNA_RNA"),
    ANTIFUNGALS(3, "Antifungals", "د فنګس ضد درمل", "CELL_WALL"),
    ANTIPARASITICS(4, "Antiparasitics", "د پرازیت ضد درمل", "METABOLIC"),
    ANTIMALARIALS(5, "Antimalarials", "د ملاریا ضد درمل", "METABOLIC"),
    ANALGESICS(6, "Analgesics", "د درد ضد درمل", "RECEPTOR"),
    NSAIDS(7, "NSAIDs", "د التهاب او درد ضد (NSAIDs)", "ENZYME"),
    CORTICOSTEROIDS(8, "Corticosteroids", "کورټیکوسټیرویډونه", "HORMONE"),
    CARDIOVASCULAR(9, "Cardiovascular Medicines", "د زړه او رګونو درمل", "RECEPTOR"),
    ANTIHYPERTENSIVES(10, "Antihypertensives", "د لوړ فشار ضد درمل", "ION_CHANNEL"),
    ANTIARRHYTHMICS(11, "Antiarrhythmics", "د زړه بې نظمۍ ضد درمل", "ION_CHANNEL"),
    ANTICOAGULANTS(12, "Anticoagulants", "د وینې نري کوونکي (Anticoagulants)", "ENZYME"),
    ANTIPLATELETS(13, "Antiplatelets", "د پلېټلیټ ضد درمل", "RECEPTOR"),
    ANTIDIABETICS(14, "Antidiabetic Medicines", "د شکر ضد درمل", "METABOLIC"),
    INSULINS(15, "Insulins", "انسولینونه", "HORMONE"),
    GASTROINTESTINAL(16, "Gastrointestinal Medicines", "د هاضمې درمل", "RECEPTOR"),
    RESPIRATORY(17, "Respiratory Medicines", "د تنفسي سیستم درمل", "RECEPTOR"),
    ANTIHISTAMINES(18, "Antihistamines", "د حساسیت ضد (Antihistamines)", "RECEPTOR"),
    NEUROLOGICAL(19, "Neurological Medicines", "د عصبي سیستم درمل", "RECEPTOR"),
    PSYCHIATRIC(20, "Psychiatric Medicines", "د رواني روغتیا درمل", "RECEPTOR"),
    ANTIEPILEPTICS(21, "Antiepileptic Medicines", "د مرګي ضد درمل", "ION_CHANNEL"),
    ANESTHETICS(22, "Anesthetics", "بې هوش کوونکي درمل (Anesthetics)", "ION_CHANNEL"),
    HORMONAL(23, "Hormonal Medicines", "هورموني درمل", "HORMONE"),
    THYROID(24, "Thyroid Medicines", "د تایرایډ درمل", "HORMONE"),
    REPRODUCTIVE(25, "Reproductive Health", "د زیږون روغتیا درمل", "HORMONE"),
    OBSTETRIC(26, "Obstetric Medicines", "ولادي درمل", "HORMONE"),
    PEDIATRIC(27, "Pediatric Medicines", "د ماشومانو اړین درمل", "METABOLIC"),
    VITAMINS_MINERALS(28, "Vitamins & Minerals", "ویټامینونه او منرالونه", "METABOLIC"),
    DERMATOLOGICAL(29, "Dermatological Medicines", "د پوستکي درمل", "CELL_WALL"),
    OPHTHALMIC(30, "Ophthalmic Medicines", "د سترګو درمل", "RECEPTOR"),
    ENT(31, "ENT Medicines", "د غوږ، پزې او ستوني درمل", "RECEPTOR"),
    IMMUNOLOGICAL(32, "Immunological Medicines", "د معافیت درمل", "IMMUNE"),
    ANTICANCER(33, "Anticancer Medicines", "د سرطان ضد درمل", "DNA_RNA"),
    HEMATOLOGICAL(34, "Hematological Medicines", "د وینې ناروغیو درمل", "METABOLIC"),
    RENAL(35, "Renal Medicines", "د پښتورګو درمل", "ION_CHANNEL"),
    EMERGENCY(36, "Emergency Medicines", "عاجل درمل", "RECEPTOR"),
    VACCINES(37, "Vaccines & Immunization", "واکسینونه او معافیت", "IMMUNE"),
    ANTIDOTES(38, "Antidotes & Poisoning", "تریاق او مسمومیت درمل", "METABOLIC"),
    OTHER_ESSENTIAL(39, "Other Clinically Important", "نور اړین کلینیکي درمل", "METABOLIC");

    companion object {
        fun fromCode(code: String): MedicineCategoryCode =
            entries.find { it.name.equals(code, ignoreCase = true) } ?: OTHER_ESSENTIAL
    }
}

enum class InteractionSeverity(val labelEn: String, val labelPs: String) {
    CONTRAINDICATED("Contraindicated", "په کلکه منع"),
    MAJOR("Major Interaction", "شدید تعامل"),
    MODERATE("Moderate Interaction", "منځنی تعامل")
}

data class DrugInteractionRule(
    val id: String,
    val drugAKeyword: String,
    val drugBKeyword: String,
    val drugADisplay: String,
    val drugBDisplay: String,
    val severity: InteractionSeverity,
    val mechanism: BiText,
    val clinicalRisk: BiText,
    val recommendation: BiText,
    val referenceOrg: String
)

data class MedicineTerminologyPair(
    val termEn: String,
    val explanationPs: String
)

data class MedicineQuizItem(
    val id: String,
    val question: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val explanation: BiText,
    val categoryTag: String // "MECHANISM", "NURSING", "SAFETY", "INTERACTION", "ADMINISTRATION"
)

data class MedicineSectionItem(
    val number: Int,
    val titleEn: String,
    val titlePs: String,
    val contentEn: String,
    val contentPs: String,
    val requiresSourceVerification: Boolean = false
)

/**
 * Full 30-section bilingual educational profile for any medicine in the Phase 10 academy.
 */
data class CompleteMedicineProfile(
    val medicineId: String,
    val genericName: String,
    val brandNames: String,
    val namePs: String,
    val drugClass: String,
    val category: MedicineCategoryCode,
    val atcCode: String,
    val isHighAlert: Boolean,
    val hasBlackBoxWarning: Boolean,
    val isCoreDetailed: Boolean,
    val legacyDrugId: String,
    val routes: String,
    val forms: String,
    val reviewedDate: String,
    val referenceName: String,
    val referenceUrl: String,
    val sections: List<MedicineSectionItem>, // Always all 30 numbered sections
    val terminology: List<MedicineTerminologyPair>,
    val quizzes: List<MedicineQuizItem>, // Always >= 5 questions
    val pkCurveType: String // "IV_BOLUS", "ORAL_STANDARD", "EXTENDED_RELEASE", "TOPICAL"
)

data class DosageCalcResult(
    val isValid: Boolean,
    val title: BiText,
    val formula: String,
    val resultFormatted: String,
    val unit: String,
    val steps: List<String>,
    val warnings: List<BiText>,
    val disclaimer: BiText
)
