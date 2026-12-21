package com.example.data.model

import com.example.data.prefs.AppLanguage

data class BiText(val en: String, val ps: String) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.PS) ps else en
    fun get(isPashto: Boolean): String = if (isPashto) ps else en
}

data class ReferenceItem(
    val title: String,
    val organization: String,
    val url: String,
    val reviewed: String
)

enum class DeptCluster(val label: BiText) {
    PRECLINICAL(BiText("Pre-Clinical", "لومړني علوم")),
    INTERNAL(BiText("Internal Medicine", "داخله طب")),
    SURGICAL(BiText("Surgical & Special", "جراحي او ځانګړي")),
    MATERNAL_CHILD(BiText("Maternal & Child", "مور او ماشوم")),
    CRITICAL_DIAG(BiText("Critical & Lab", "عاجل او لابراتوار"))
}

data class Department(
    val id: String,
    val number: Int,
    val cluster: DeptCluster,
    val title: BiText,
    val scientificTerm: String,
    val intro: BiText,
    val lessons: List<BiText>,
    val keyTerms: List<String>,
    val clinicalImportance: BiText,
    val reviewQuestion: BiText,
    val packSizeMb: Float,
    val reference: ReferenceItem
)

data class BodySystem(
    val id: String,
    val name: BiText,
    val summary: BiText,
    val organIds: List<String>
)

data class OrganEntry(
    val id: String,
    val systemId: String,
    val name: BiText,
    val scientificTerm: String,
    val visualKey: String, // "img_anatomy_heart", "img_anatomy_lungs", "canvas_brain", etc.
    val location: BiText,
    val externalStructure: BiText,
    val internalStructure: BiText,
    val functions: BiText,
    val bloodSupply: BiText,
    val nerveSupply: BiText,
    val relatedOrgans: BiText,
    val commonDiseases: BiText,
    val clinicalImportance: BiText,
    val caption: BiText,
    val keyLabels: List<BiText> = emptyList(),
    val reference: ReferenceItem
)

enum class DiseaseCategory(val label: BiText) {
    ALL(BiText("All", "ټول")),
    INFECTIOUS(BiText("Infectious", "ساري")),
    CARDIO(BiText("Cardiovascular", "زړه او رګونه")),
    RESP(BiText("Respiratory", "تنفسي")),
    GI(BiText("Digestive", "هاضمي")),
    RENAL(BiText("Renal & Urinary", "پښتورګي")),
    ENDOCRINE(BiText("Endocrine", "انډوکراین")),
    NEURO(BiText("Neurological", "عصبي")),
    BLOOD(BiText("Hematology", "وینې ناروغۍ")),
    SKIN(BiText("Dermatology", "پوستکي")),
    PEDIATRIC(BiText("Pediatrics", "ماشومانو")),
    WOMEN(BiText("Women's Health", "ښځینه")),
    ONCOLOGY(BiText("Oncology", "سرطان"))
}

data class DiseaseEntry(
    val id: String,
    val category: DiseaseCategory,
    val name: BiText,
    val scientificTerm: String,
    val visualKey: String,
    val isEmergency: Boolean = false,
    val definition: BiText,
    val introduction: BiText,
    val history: BiText,
    val etiology: BiText,
    val causativeAgent: BiText,
    val riskFactors: BiText,
    val transmission: BiText,
    val pathophysiology: BiText,
    val signs: BiText,
    val symptoms: BiText,
    val manifestations: BiText,
    val complications: BiText,
    val diagnosticCriteria: BiText,
    val labTests: BiText,
    val imaging: BiText,
    val differentialDx: BiText,
    val treatment: BiText,
    val pharmacologicalMgmt: BiText,
    val nursingMgmt: BiText,
    val prevention: BiText,
    val patientEducation: BiText,
    val prognosis: BiText,
    val reviewQuestion: BiText,
    val reviewAnswer: BiText,
    val reference: ReferenceItem
)

enum class MicrobeGroup(val label: BiText) {
    ALL(BiText("All", "ټول")),
    BACTERIA(BiText("Bacteria", "باکتریا")),
    VIRUS(BiText("Viruses", "ویروسونه")),
    FUNGI(BiText("Fungi", "فنجي")),
    PARASITE(BiText("Parasites", "پرازیتونه"))
}

data class MicrobeEntry(
    val id: String,
    val group: MicrobeGroup,
    val scientificName: String,
    val commonName: BiText,
    val classification: BiText,
    val shape: BiText,
    val structure: BiText,
    val lifeCycle: BiText,
    val transmission: BiText,
    val diseasesCaused: BiText,
    val pathogenesis: BiText,
    val symptoms: BiText,
    val diagnosis: BiText,
    val labIdentification: BiText,
    val prevention: BiText,
    val treatmentOverview: BiText,
    val reference: ReferenceItem
)

enum class DrugCategory(val label: BiText) {
    ALL(BiText("All", "ټول")),
    ANTIBIOTIC(BiText("Antibiotics", "انټي بیوتیک")),
    ANTIVIRAL(BiText("Antivirals", "انټي وایرل")),
    ANTIFUNGAL(BiText("Antifungals", "انټي فنګل")),
    ANTIPARASITIC(BiText("Antiparasitics", "ضد پرازیت")),
    ANALGESIC(BiText("Analgesics & Antipyretics", "درد او تبې ضد")),
    CARDIO(BiText("Cardiac & BP", "زړه او فشار")),
    DIABETES(BiText("Antidiabetics", "شکر ضد")),
    RESP(BiText("Respiratory", "تنفسي")),
    GI(BiText("GI Medicines", "معدې درمل")),
    EMERGENCY(BiText("Emergency", "عاجل درمل")),
    VACCINE(BiText("Vitamins & Vaccines", "ویټامین او واکسین"))
}

data class DrugEntry(
    val id: String,
    val category: DrugCategory,
    val genericName: String,
    val brandNames: String,
    val drugClass: BiText,
    val mechanism: BiText,
    val indications: BiText,
    val contraindications: BiText,
    val sideEffects: BiText,
    val seriousAdverse: BiText,
    val interactions: BiText,
    val routes: BiText,
    val dosageNote: BiText,
    val adultNotes: BiText,
    val pediatricNotes: BiText,
    val pregnancyNotes: BiText,
    val nursingResponsibilities: BiText,
    val patientCounseling: BiText,
    val reference: ReferenceItem
)

data class NursingSkillEntry(
    val id: String,
    val name: BiText,
    val requiresSupervision: Boolean,
    val definition: BiText,
    val purpose: BiText,
    val equipment: BiText,
    val patientPrep: BiText,
    val staffPrep: BiText,
    val steps: List<BiText>,
    val safetyPrecautions: BiText,
    val commonMistakes: BiText,
    val complications: BiText,
    val nursingResponsibilities: BiText,
    val documentation: BiText,
    val quizQuestion: BiText,
    val quizAnswer: BiText,
    val reference: ReferenceItem
)

enum class LabGroup(val label: BiText) {
    ALL(BiText("All", "ټول")),
    HEMATOLOGY(BiText("Hematology", "وینه پېژندنه")),
    BIOCHEMISTRY(BiText("Biochemistry", "بایوکیمیا")),
    MICROBIOLOGY(BiText("Microbiology", "مایکروبیولوژي")),
    URINALYSIS(BiText("Urinalysis", "ادرار معاینه")),
    STOOL(BiText("Stool Exam", "غایطه معاینه"))
}

data class LabTestEntry(
    val id: String,
    val group: LabGroup,
    val name: BiText,
    val scientificTerm: String,
    val purpose: BiText,
    val specimen: BiText,
    val preparation: BiText,
    val collection: BiText,
    val procedure: BiText,
    val referenceRange: String,
    val interpretation: BiText,
    val clinicalSignificance: BiText,
    val reference: ReferenceItem
)

data class EquipmentEntry(
    val id: String,
    val name: BiText,
    val scientificTerm: String,
    val parts: BiText,
    val purpose: BiText,
    val principle: BiText,
    val howToUse: BiText,
    val safety: BiText,
    val commonErrors: BiText,
    val maintenance: BiText,
    val reference: ReferenceItem
)

data class ImagingEntry(
    val id: String,
    val name: BiText,
    val scientificTerm: String,
    val principle: BiText,
    val uses: BiText,
    val limitations: BiText,
    val safety: BiText,
    val reference: ReferenceItem
)

data class DictionaryEntry(
    val id: String,
    val termEn: String,
    val termPs: String,
    val pronunciation: String,
    val category: BiText,
    val definition: BiText,
    val relatedTerms: String
)

enum class EcgRhythmType(
    val label: BiText,
    val hrRange: String,
    val description: BiText,
    val keyFeatures: BiText,
    val urgency: BiText
) {
    NORMAL_SINUS(
        BiText("Normal Sinus Rhythm", "عادي ساینس ریتم"),
        "60–100 bpm",
        BiText(
            "Regular electrical rhythm originating in the SA node with one P wave before every QRS complex.",
            "منظم برقي ریتم چې له SA Node څخه پیل کېږي او له هر QRS مخکې یوه P څپه لري."
        ),
        BiText("Regular R-R | P upright before QRS | PR 0.12–0.20s | QRS <0.12s", "منظم R-R | P څپه شته | PR 0.12-0.20 ثانیې | QRS <0.12 ثانیې"),
        BiText("Routine baseline", "عادي حالت")
    ),
    SINUS_BRADY(
        BiText("Sinus Bradycardia", "ساینس براډیکارډیا"),
        "<60 bpm",
        BiText(
            "Slow sinus rhythm. Can be normal in athletes or sleep, or due to hypothyroidism, beta-blockers, or vagal tone.",
            "ورو ساینس ریتم. په ورزشکارانو کې عادي وي، یا د هایپوتایرایډیزم او ځینو درملو له امله."
        ),
        BiText("Regular R-R | Slow rate <60 bpm | Normal P & QRS", "منظم | ضربان له ۶۰ کم | عادي P او QRS"),
        BiText("Assess symptoms & perfusion", "نښې و ارزوئ")
    ),
    SINUS_TACHY(
        BiText("Sinus Tachycardia", "ساینس ټاکیکارډیا"),
        ">100 bpm",
        BiText(
            "Fast regular sinus rhythm. Common response to fever, pain, dehydration, anemia, anxiety, sepsis, or shock.",
            "ګړندی ساینس ریتم. د تبې، درد، کم اوبۍ، کم خونۍ، وېرې یا شاک له امله راځي."
        ),
        BiText("Regular R-R | Rate >100 bpm | Narrow QRS | Treat underlying cause", "منظم | ضربان له ۱۰۰ زیات | اصلي لامل درملنه کړئ"),
        BiText("Evaluate underlying cause", "اصلي لامل وګورئ")
    ),
    AFIB(
        BiText("Atrial Fibrillation", "ایټریل فایبریلیشن"),
        "Variable (often 90–160)",
        BiText(
            "Chaotic atrial electrical activity with no distinct P waves and an irregularly irregular ventricular response.",
            "بې نظمه اذيني برقي فعالیت، بې له P څپو او نا منظم بطني ضربان سره."
        ),
        BiText("Irregularly irregular R-R | Absent P waves | Fibrillatory baseline", "بې نظمه R-R | P څپه نشته | لړزېدونکی کرښه"),
        BiText("High clinical priority — stroke risk", "لوړ اهمیت — د سکتې خطر")
    ),
    VTACH(
        BiText("Ventricular Tachycardia", "وینټریکولر ټاکیکارډیا"),
        "140–220 bpm",
        BiText(
            "Rapid wide-complex rhythm originating in the ventricles. Potentially life-threatening medical emergency.",
            "ډېر ګړندی پراخ QRS ریتم چې له بطنونو پیل کېږي. خطرناکه عاجله پیښه ده."
        ),
        BiText("Wide QRS ≥0.12s | Very fast | AV dissociation possible", "پراخ QRS | ډېر ګړندی | عاجل ارزیابي"),
        BiText("MEDICAL EMERGENCY", "عاجله طبي پیښه")
    ),
    VFIB(
        BiText("Ventricular Fibrillation", "وینټریکولر فایبریلیشن"),
        "Chaotic / No effective pulse",
        BiText(
            "Completely disorganized chaotic ventricular quivering with zero effective cardiac output — cardiac arrest rhythm.",
            "په بشپړ ډول بې نظمه بطني لړزه، بې له نبض او وینې پمپ کولو څخه — د زړه د درېدو ریتم."
        ),
        BiText("No P, no QRS, no T | Chaotic irregular waves | Pulseless", "هيڅ P یا QRS نشته | بې نظمه څپې | نبض نشته"),
        BiText("CARDIAC ARREST — Immediate CPR/AED", "د زړه درېدل — عاجل CPR/AED")
    ),
    STEMI(
        BiText("STEMI Pattern (Educational)", "د STEMI نمونه (ښوونیز)"),
        "60–110 bpm",
        BiText(
            "Marked ST-segment elevation indicating acute transmural myocardial injury requiring urgent reperfusion evaluation.",
            "د ST برخې څرګنده لوړېدل چې د زړه د عضلې د حاد زیان نښه ده او عاجلې درملنې ته اړتیا لري."
        ),
        BiText("ST-segment elevation ≥1–2 mm | Possible hyperacute T wave", "د ST لوړېدل | احتمالي لوړ T څپه"),
        BiText("EMERGENCY — Urgent evaluation", "عاجل — فوري ارزونه")
    )
}

enum class QuizType(val label: BiText) {
    ALL(BiText("All Topics", "ټول موضوعات")),
    MCQ(BiText("Multiple Choice", "څو انتخابه")),
    TRUE_FALSE(BiText("True / False", "سم / ناسم")),
    CASE(BiText("Clinical Case", "کلینیکي پیښه")),
    LAB(BiText("Lab Interpretation", "لابراتوار")),
    ANATOMY(BiText("Anatomy ID", "اناتومي")),
    NURSING(BiText("Nursing Scenarios", "نرسنګ")),
    PHARMA(BiText("Pharmacology", "فارماکولوژي")),
    TERMINOLOGY(BiText("Terminology", "اصطلاحات")),
    INFECTION(BiText("Infection Control", "د انتان مخنیوی"))
}

enum class QuizDifficulty(val label: BiText) {
    ALL(BiText("All Levels", "ټولې درجې")),
    BEGINNER(BiText("Beginner", "لومړنی")),
    INTERMEDIATE(BiText("Intermediate", "منځنی")),
    ADVANCED(BiText("Advanced", "پرمختللی"))
}

data class QuizQuestion(
    val id: String,
    val type: QuizType,
    val question: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val explanation: BiText,
    val revisionHint: BiText,
    val difficulty: QuizDifficulty = QuizDifficulty.INTERMEDIATE,
    val topicTag: BiText = BiText("Core Medicine", "اصلي طب")
)

data class FlashcardItem(
    val id: String,
    val category: BiText,
    val front: BiText,
    val back: BiText,
    val termEn: String = "",
    val meaningPs: String = "",
    val example: BiText = BiText("", "")
)
