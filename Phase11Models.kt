package com.example.data.model

/**
 * Phase 11 — Advanced Practical Nursing & Clinical Skills Academy immutable models.
 * Strictly bilingual (English LTR + natural Afghan Pashto RTL), NO video lessons,
 * NO invented medication doses, honest evidence-verification notices.
 */

const val P11_REVIEWED_DATE = "2026-12-20"
const val P11_UNVERIFIED_EN = "Reliable information has not been verified. Specialist source confirmation is required."
const val P11_UNVERIFIED_PS = "معتبر معلومات نه دي تایید شوي؛ د متخصصې سرچینې تایید ته اړتیا ده."

enum class PracticalModuleCode(
    val number: Int,
    val titleEn: String,
    val titlePs: String,
    val summaryEn: String,
    val summaryPs: String,
    val diagramType: String
) {
    VITAL_SIGNS(1, "Vital Signs Academy", "د حیاتي نښو اکاډمي", "BP, Pulse, HR, RR, Temp, SpO2, Pain, GCS", "د وینې فشار، نبض، تنفس، تودوخه، SpO2، درد، GCS", "VITALS"),
    INJECTION_SKILLS(2, "Injection Skills Academy", "د پیچکارۍ مهارتونو اکاډمي", "IM, IV, SC, ID, Sites, Sharps Safety", "IM، IV، SC، ID، ځایونه او د ستنو خوندیتوب", "INJECTION"),
    IV_THERAPY(3, "IV Therapy Academy", "د IV درملنې اکاډمي", "Cannulation, Fluids, Pumps, Drip Rate", "رګ نیول، سیرومونه، پمپونه، څاڅکي محاسبه", "IV_THERAPY"),
    CPR_FIRST_AID(4, "CPR & First Aid Academy", "د CPR او لومړنیو مرستو اکاډمي", "BLS, CPR, AED, Choking, Bleeding, Shock", "BLS، CPR، AED، ساه بندیدل، وینه بهیدنه، شاک", "CPR"),
    MED_ADMIN(5, "Medication Administration", "د درملو ورکولو اکاډمي", "Routes, 10 Rights, Safety, High-Alert", "لارې، ۱۰ حقونه، خوندیتوب، لوړ خطر درمل", "TEN_RIGHTS"),
    WOUND_CARE(6, "Wound Care Academy", "د زخمونو پاملرنې اکاډمي", "Types, Assessment, Dressings, Burns, Healing", "ډولونه، ارزونه، پټۍ، سوځیدنه، رغیدنه", "WOUND"),
    BLOOD_COLLECTION(7, "Blood Collection Academy", "د وینې اخیستلو اکاډمي", "Venipuncture, Tubes, CBC, Culture, Safety", "رګ څخه وینه، ټیوبونه، CBC، کلچر، خوندیتوب", "TUBES"),
    PATIENT_ASSESSMENT(8, "Patient Assessment", "د ناروغ ارزونې اکاډمي", "ID, History, Allergies, Pain, Documentation", "هویت، تاریخچه، حساسیت، درد، ثبت", "ASSESSMENT"),
    PHYSICAL_EXAM(9, "Physical Examination", "د فزیکي معاینې اکاډمي", "Head-to-Toe, IPPA Technique", "له سر تر پښو معاینه او IPPA طریقه", "EXAM"),
    OXYGEN_THERAPY(10, "Oxygen Therapy Academy", "د اکسیجن درملنې اکاډمي", "Cylinders, Masks, Cannula, Nebulizer", "سلنډر، ماسکونه، کنولا، نیبولایزر", "OXYGEN"),
    CATHETERIZATION(11, "Catheterization Academy", "د کاتیټر اکاډمي", "Foley, Intermittent, Care, CAUTI Prevention", "فولي کاتیټر، پاملرنه، د انتان مخنیوی", "CATHETER"),
    BLOOD_TRANSFUSION(12, "Blood Transfusion Academy", "د وینې انتقال اکاډمي", "ABO/Rh, Crossmatch, Checks, Reactions", "ABO/Rh، مطابقت، چکونه، غبرګونونه", "ABO"),
    EMERGENCY_NURSING(13, "Emergency Nursing", "د عاجل نرسنګ اکاډمي", "Triage, ABCDE, Shock, Seizure, Anaphylaxis", "ټریاژ، ABCDE، شاک، تشنج، حساسیت", "ABCDE"),
    INFECTION_CONTROL(14, "Infection Prevention (IPC)", "د انتان مخنیوی (IPC)", "Hand Hygiene, PPE, Sterilization, Waste", "د لاسونو پاکوالی، PPE، تعقیم، فاضله مواد", "PPE"),
    CLINICAL_SIMULATION(15, "Clinical Simulation", "کلینیکي سیمولیشن اکاډمي", "10 Fictional Virtual Patient Cases", "۱۰ فرضي مجازی ناروغان او ارزونه", "SIMULATION");

    companion object {
        fun fromCode(code: String): PracticalModuleCode =
            entries.find { it.name.equals(code, ignoreCase = true) } ?: VITAL_SIGNS
    }
}

data class SkillQuizQuestion(
    val id: String,
    val question: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val explanation: BiText,
    val isTrueFalse: Boolean = false
)

/**
 * Full 20-section bilingual practical nursing skill specification.
 * Every field is present in BOTH English and natural Afghan Pashto.
 */
data class PracticalSkill20(
    val id: String,
    val module: PracticalModuleCode,
    val isInvasiveOrHighRisk: Boolean,
    val skillName: BiText,             // 1
    val definition: BiText,            // 2
    val purpose: BiText,               // 3
    val clinicalImportance: BiText,    // 4
    val requiredEquipment: BiText,     // 5
    val equipmentDiagramNote: BiText,  // 6 (paired with native 2D Canvas schematic)
    val patientPreparation: BiText,    // 7
    val preProcedureAssessment: BiText,// 8
    val completeProcedure: BiText,     // 9
    val stepIllustrationNote: BiText,  // 10 (paired with native 2D step diagram)
    val stepExplanations: List<BiText>,// 11
    val safetyPrecautions: BiText,     // 12
    val contraindications: BiText,     // 13
    val possibleComplications: BiText, // 14
    val nursingResponsibilities: BiText,// 15
    val aftercare: BiText,             // 16
    val documentation: BiText,         // 17
    val commonMistakes: BiText,        // 18
    val referenceSource: String,       // 19
    val referencePubDate: String,
    val reviewedDate: String = P11_REVIEWED_DATE,
    val checklistSteps: List<BiText>,  // Interactive Room-persisted checklist
    val quizQuestions: List<SkillQuizQuestion> // 20
) {
    /**
     * Returns all 20 structured bilingual sections strictly ordered 1..20.
     */
    fun toOrdered20Sections(): List<Triple<Int, BiText, BiText>> = listOf(
        Triple(1, BiText("Skill Name", "د مهارت نوم"), skillName),
        Triple(2, BiText("Definition", "تعریف"), definition),
        Triple(3, BiText("Purpose", "موخه"), purpose),
        Triple(4, BiText("Clinical Importance", "کلینیکي اهمیت"), clinicalImportance),
        Triple(5, BiText("Required Equipment", "اړین وسایل"), requiredEquipment),
        Triple(6, BiText("Equipment Illustration (2D)", "د وسایلو ۲D ډیاګرام"), equipmentDiagramNote),
        Triple(7, BiText("Patient Preparation", "د ناروغ چمتووالی"), patientPreparation),
        Triple(8, BiText("Pre-Procedure Assessment", "د کړنلارې مخکې ارزونه"), preProcedureAssessment),
        Triple(9, BiText("Complete Procedure", "بشپړه کړنلاره"), completeProcedure),
        Triple(10, BiText("Step-by-Step Illustration (2D)", "ګام په ګام ۲D انځور"), stepIllustrationNote),
        Triple(
            11,
            BiText("Detailed Step Explanations", "د هر ګام تفصیلي تشریح"),
            BiText(
                stepExplanations.mapIndexed { i, b -> "${i + 1}. ${b.en}" }.joinToString("\n"),
                stepExplanations.mapIndexed { i, b -> "${i + 1}. ${b.ps}" }.joinToString("\n")
            )
        ),
        Triple(12, BiText("Safety Precautions", "د خوندیتوب تدابیر"), safetyPrecautions),
        Triple(13, BiText("Contraindications", "د استعمال منع موارد"), contraindications),
        Triple(14, BiText("Possible Complications", "احتمالي عوارض"), possibleComplications),
        Triple(15, BiText("Nursing Responsibilities", "د نرس مسوولیتونه"), nursingResponsibilities),
        Triple(16, BiText("Aftercare", "تر کړنلارې وروسته پاملرنه"), aftercare),
        Triple(17, BiText("Documentation & Reporting", "ثبت او راپور ورکول"), documentation),
        Triple(18, BiText("Common Mistakes", "عامې تېروتنې"), commonMistakes),
        Triple(
            19,
            BiText("Authoritative References", "معتبرې سرچینې"),
            BiText(
                "Source: $referenceSource • Published/Updated: $referencePubDate • Reviewed: $reviewedDate",
                "سرچینه: $referenceSource • خپرېدل/تازه کول: $referencePubDate • بیاکتنه: $reviewedDate"
            )
        ),
        Triple(
            20,
            BiText("Quiz & Practical Assessment", "ازموینه او عملي ارزونه"),
            BiText(
                "${quizQuestions.size} interactive assessment questions + ${checklistSteps.size}-step practical checklist available below.",
                "${quizQuestions.size} متقابلې پوښتنې + د ${checklistSteps.size} ګامونو عملي چک لست لاندې چمتو دی."
            )
        )
    )
}

data class NursingEquipmentItem(
    val id: String,
    val name: BiText,
    val diagramKey: String,
    val definition: BiText,
    val mainPurpose: BiText,
    val components: BiText,
    val howItWorks: BiText,
    val clinicalUses: BiText,
    val safetyPrecautions: BiText,
    val cleaningMaintenance: BiText,
    val commonMistakes: BiText,
    val quizQuestion: SkillQuizQuestion
)

data class VirtualPatientScenario(
    val id: String,
    val conditionTag: BiText,
    val patientProfile: BiText,        // 1
    val chiefComplaint: BiText,        // 2
    val patientHistory: BiText,        // 3
    val vitalSigns: BiText,            // 4
    val symptoms: BiText,              // 5
    val assessmentFindings: BiText,    // 6
    val relevantLabs: BiText,          // 7
    val questions: List<SkillQuizQuestion>, // 8 (includes escalation decision at last index)
    val nursingPriorities: BiText,     // 9
    val patientSafety: BiText,         // 10
    val appropriateEscalation: BiText, // 11
    val documentation: BiText,         // 12
    val referenceSource: String,
    val escalationQuestionIndex: Int
)
