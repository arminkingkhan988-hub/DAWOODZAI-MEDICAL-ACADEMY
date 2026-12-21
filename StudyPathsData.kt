package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.QuizType

data class StudyLessonStep(
    val id: String,
    val title: BiText,
    val summary: BiText,
    val targetRoute: String,
    val estMinutes: Int
)

data class StudyPath(
    val id: String,
    val title: BiText,
    val audience: BiText,
    val description: BiText,
    val objectives: List<BiText>,
    val lessons: List<StudyLessonStep>,
    val quizType: QuizType,
    val accentHex: Long
)

/**
 * 8 structured, bilingual, offline study paths for Dawoodzai Medical Academy.
 * Progress is stored non-destructively inside Room `lesson_progress` using key `STUDY_LESSON:{lessonId}`.
 */
object StudyPathsData {
    val allPaths: List<StudyPath> = listOf(
        StudyPath(
            id = "semester_1_nursing",
            title = BiText("First-Semester Nursing Students", "د لومړي سمستر نرسنګ محصلین"),
            audience = BiText("Semester 1 • Foundation", "لومړی سمستر • بنسټ"),
            description = BiText(
                "Step-by-step orientation covering core anatomy, terminology, hygiene, vitals, and safe bedside basics.",
                "د اناتومي، طبي اصطلاحاتو، پاکوالي، حیاتي نښو او خوندي نرسنګ د بنسټونو پړاو په پړاو لارښود."
            ),
            objectives = listOf(
                BiText("Identify major organ systems and basic anatomical terms.", "د بدن اصلي سیستمونه او اناتومیک اصطلاحات وپېژنئ."),
                BiText("Perform hand hygiene and standard PPE sequences accurately.", "د لاس مینځلو او PPE سم ترتیب زده کړئ."),
                BiText("Recognize normal adult vital sign ranges and red flags.", "د لویانو نورمال حیاتي نښې او خطر نښې وپېژنئ.")
            ),
            lessons = listOf(
                StudyLessonStep("s1_1", BiText("Explore 40 Medical Departments", "د ۴۰ طبي څانګو پېژندنه"), BiText("Overview of clinical specialties and study roadmap.", "د ټولو طبي څانګو بشپړه نقشه."), "departments", 10),
                StudyLessonStep("s1_2", BiText("Human Body Systems Overview", "د بدن ۱۴ سیستمونه"), BiText("Locate major organs and physiological roles.", "اصلي غړي او دندې وپېژنئ."), "anatomy", 15),
                StudyLessonStep("s1_3", BiText("Hand Hygiene & Asepsis", "د لاس مینځلو او پاکوالي اصول"), BiText("Prevent healthcare-associated infections.", "په روغتون کې د انتان مخنیوی."), "nursing", 12),
                StudyLessonStep("s1_4", BiText("Practice Vital Signs Simulator", "د حیاتي نښو شبیه‌ساز تمرین"), BiText("Interactive BP, pulse, RR, temp, and SpO2 lab.", "د فشار، نبض، تنفس، تودوخې او اکسیجن تمرین."), "nursing_sim", 15)
            ),
            quizType = QuizType.NURSING,
            accentHex = 0xFF0284C7
        ),
        StudyPath(
            id = "basic_anatomy",
            title = BiText("Basic Human Anatomy", "د انسان بنسټیزه اناتومي"),
            audience = BiText("Pre-Clinical • Visual", "بنسټیز • انځوریز"),
            description = BiText(
                "Visual tour through the heart, lungs, brain, kidneys, GI tract, and musculoskeletal structures.",
                "د زړه، سږو، مغز، پښتورګو، هاضمې او هډوکو انځوریز او علمي مرور."
            ),
            objectives = listOf(
                BiText("Name the four chambers and valves of the human heart.", "د زړه څلور خونې او والونه ونوموئ."),
                BiText("Trace airflow from trachea to alveolar gas exchange.", "له هوا نل څخه تر الویولي پورې د اکسیجن لاره وپېژنئ."),
                BiText("Connect organ structure with common clinical diseases.", "د غړي جوړښت له عامو ناروغیو سره وتړئ.")
            ),
            lessons = listOf(
                StudyLessonStep("ba_1", BiText("Heart & Conduction System", "زړه او برقي سیستم"), BiText("Chambers, coronary vessels, and valves.", "خونې، رګونه او والونه."), "anatomy", 15),
                StudyLessonStep("ba_2", BiText("Respiratory & Alveoli", "تنفسي سیستم او الویولي"), BiText("Lungs, lobes, and gas exchange.", "سږي او د اکسیجن تبادله."), "anatomy", 12),
                StudyLessonStep("ba_3", BiText("Brain, Kidneys & Liver", "مغز، پښتورګي او ځیګر"), BiText("Neuro, renal filtration, and biliary anatomy.", "عصبي، بولي او صفراوي اناتومي."), "anatomy", 18),
                StudyLessonStep("ba_4", BiText("ECG Basics Link", "د ECG بنسټونه"), BiText("Connect electrical anatomy to P-QRS-T waves.", "برقي اناتومي له ECG څپو سره وتړئ."), "ecg", 12)
            ),
            quizType = QuizType.ANATOMY,
            accentHex = 0xFFDC2626
        ),
        StudyPath(
            id = "medical_terminology",
            title = BiText("Medical Terminology", "طبي اصطلاحات"),
            audience = BiText("Bilingual EN ↔ پښتو", "دوه ژبې EN ↔ پښتو"),
            description = BiText(
                "Build fluent bilingual medical vocabulary using prefixes, suffixes, roots, and clinical examples.",
                "د مخکې‌تړونونو، وروسته‌تړونونو او کلینیکي بېلګو له لارې طبي لغات زده کړئ."
            ),
            objectives = listOf(
                BiText("Decode common clinical suffixes (-itis, -ectomy, -osis).", "عام طبي وروسته‌تړونونه وپېژنئ."),
                BiText("Pair Afghan Pashto clinical terms with English scientific equivalents.", "پښتو طبي اصطلاحات له انګلیسي سره وتړئ."),
                BiText("Recall core abbreviations safely without confusion.", "مهمې لنډونې په سمه توګه یادې کړئ.")
            ),
            lessons = listOf(
                StudyLessonStep("mt_1", BiText("Bilingual Medical Dictionary", "دوه ژبی طبي قاموس"), BiText("Study high-yield clinical definitions.", "مهم طبي لغات او تعریفونه."), "dictionary", 15),
                StudyLessonStep("mt_2", BiText("Flashcard Terminology Drill", "د اصطلاحاتو فلش کارډونه"), BiText("Active recall with EN term + PS meaning + example.", "فعال تکرار له بېلګې سره."), "flashcards", 12),
                StudyLessonStep("mt_3", BiText("Disease Naming Patterns", "د ناروغیو نومونې اصول"), BiText("Explore 300 diseases organized by body system.", "۳۰۰ ناروغۍ د سیستم له مخې."), "diseases", 15),
                StudyLessonStep("mt_4", BiText("Lab & Imaging Abbreviations", "د لابراتوار او انځورګرۍ لنډونې"), BiText("CBC, RFT, LFT, CTPA, MRI, SpO2.", "مهمې تشخیصي لنډونې."), "laboratory", 10)
            ),
            quizType = QuizType.TERMINOLOGY,
            accentHex = 0xFFD97706
        ),
        StudyPath(
            id = "nursing_fundamentals_path",
            title = BiText("Nursing Fundamentals", "د نرسنګ بنسټونه"),
            audience = BiText("Clinical Skills • Safe Care", "کلینیکي مهارتونه"),
            description = BiText(
                "Core bedside procedures: medication rights, IV cannulation principles, wound dressing, and safe oxygen delivery.",
                "د ناروغ تر څنګ اصلي مهارتونه: د درملو خوندیتوب، کنولا، ټپ پټۍ او اکسیجن ورکول."
            ),
            objectives = listOf(
                BiText("Apply the rights of safe medication administration.", "د خوندي درمل ورکولو اصول عملي کړئ."),
                BiText("Identify equipment and infection control steps for bedside procedures.", "د هر مهارت وسایل او د پاکوالي ګامونه وپېژنئ."),
                BiText("Recognize procedures requiring strict clinical supervision.", "هغه مهارتونه وپېژنئ چې استاد څارنه غواړي.")
            ),
            lessons = listOf(
                StudyLessonStep("nf_1", BiText("20 Illustrated Nursing Skills", "۲۰ نرسنګ مهارتونه"), BiText("Step-by-step checklists and safety alerts.", "پړاو په پړاو چک‌لیست او خوندیتوب."), "nursing", 20),
                StudyLessonStep("nf_2", BiText("Bedside Medical Equipment", "د بستر تر څنګ وسایل"), BiText("Stethoscope, cuff, oximeter, glucometer.", "سټیتوسکوپ، فشار آله او نور وسایل."), "equipment", 12),
                StudyLessonStep("nf_3", BiText("Patient Assessment Simulation", "د ناروغ ارزونې تمرین"), BiText("Practice ABCDE structured bedside review.", "د ABCDE منظم ارزونې شبیه‌ساز."), "nursing_sim", 15),
                StudyLessonStep("nf_4", BiText("Safe Injection & IV Principles", "د ستنې او IV خوندي اصول"), BiText("Review supervision warnings and documentation.", "د څارنې خبرداري او ثبت."), "nursing", 15)
            ),
            quizType = QuizType.NURSING,
            accentHex = 0xFF0EA5E9
        ),
        StudyPath(
            id = "vital_signs_path",
            title = BiText("Vital Signs Mastery", "د حیاتي نښو بشپړه زده کړه"),
            audience = BiText("Hands-On Simulator", "عملي شبیه‌ساز"),
            description = BiText(
                "Accurate measurement, artifact recognition, normal age-based ranges, and early-warning escalation.",
                "د دقیقې کچې اخیستلو، تېروتنو مخنیوي، عمر له مخې نورمال حدونو او د خطر پېژندلو تمرین."
            ),
            objectives = listOf(
                BiText("Measure BP accurately avoiding cuff-size and posture errors.", "فشار پرته له د کاف یا وضعیت تېروتنې اندازه کړئ."),
                BiText("Distinguish normal adult, child, and infant vital sign ranges.", "د لویانو، ماشومانو او نوزادانو حدونه توپیر کړئ."),
                BiText("Detect rising HR + falling SpO2 early-warning deterioration.", "د نبض لوړېدل او اکسیجن کمېدل ژر وپېژنئ.")
            ),
            lessons = listOf(
                StudyLessonStep("vs_1", BiText("BP & Pulse Simulator", "د فشار او نبض شبیه‌ساز"), BiText("Korotkoff phases and radial pulse counter.", "د فشار غږونه او نبض شمېرل."), "nursing_sim", 15),
                StudyLessonStep("vs_2", BiText("RR, Temp & SpO2 Simulator", "تنفس، تودوخه او SpO2"), BiText("Artifact checks and fever classification.", "تېروتنې پېژندنه او تبه ډلبندي."), "nursing_sim", 15),
                StudyLessonStep("vs_3", BiText("Live Monitor Waveform Lab", "ژوندی مانیتور تمرین"), BiText("Observe ECG, SpO2 pleth, and respiration strips.", "د ECG او SpO2 څپې وڅارئ."), "vital_monitor", 12),
                StudyLessonStep("vs_4", BiText("Vital Signs Nursing Procedure", "د حیاتي نښو رسمي تګلاره"), BiText("Documentation and escalation standards.", "د ثبت او راپور ورکولو معیار."), "nursing", 10)
            ),
            quizType = QuizType.NURSING,
            accentHex = 0xFFBE123C
        ),
        StudyPath(
            id = "infection_prevention",
            title = BiText("Infection Prevention & Control", "د انتان مخنیوی او کنټرول"),
            audience = BiText("WHO Safety Core", "د WHO خوندیتوب"),
            description = BiText(
                "Chain of infection, Gram stain basics, hand hygiene, PPE donning/doffing, and isolation precautions.",
                "د انتان زنځیر، ګرام رنګ، لاس مینځل، PPE اغوستل/ویستل او د جلاوالي (Isolation) اصول."
            ),
            objectives = listOf(
                BiText("Differentiate contact, droplet, and airborne precautions.", "لمس، څاڅکي او هوايي ساتنې توپیر کړئ."),
                BiText("Identify high-risk pathogens like TB, cholera, and MRSA.", "خطرناک میکروبونه لکه TB او کولرا وپېژنئ."),
                BiText("Apply WHO 5 moments for hand hygiene consistently.", "د WHO ۵ شېبې لاس مینځل عملي کړئ.")
            ),
            lessons = listOf(
                StudyLessonStep("ip_1", BiText("29 Pathogens Reference", "۲۹ میکروبونه"), BiText("Bacteria, viruses, fungi, and parasites.", "باکتریا، ویروس، فنجي او پرازیت."), "microbiology", 18),
                StudyLessonStep("ip_2", BiText("Infectious Diseases Module", "ساري ناروغۍ"), BiText("TB, Cholera, Hepatitis, Malaria, Ebola.", "ساري ناروغۍ او مخنیوی."), "diseases", 18),
                StudyLessonStep("ip_3", BiText("PPE & Asepsis Procedures", "د خوندیتوب جامې او پاکوالی"), BiText("Donning, doffing, and sharps disposal.", "د جامو او ستنو خوندي مدیریت."), "nursing", 12),
                StudyLessonStep("ip_4", BiText("Specimen & Blood Safety", "د نمونې او وینې خوندیتوب"), BiText("Safe lab tube handling and transport.", "د لابراتوار نلونو خوندي لېږد."), "laboratory", 10)
            ),
            quizType = QuizType.INFECTION,
            accentHex = 0xFF059669
        ),
        StudyPath(
            id = "basic_pharmacology",
            title = BiText("Basic Pharmacology", "بنسټیزه فارماکولوژي"),
            audience = BiText("Safety-First • No Invented Doses", "خوندیتوب لومړی"),
            description = BiText(
                "Drug classes, mechanisms, side effects, contraindications, interactions, and nursing monitoring across 34 essential medicines.",
                "د ۳۴ مهمو درملو ډلبندي، میکانېزم، جانبي عوارض، منع حالتونه، تعاملات او د نرسنګ څارنه."
            ),
            objectives = listOf(
                BiText("State major drug classes, indications, and key warnings.", "د درملو مهمې ډلې او خبرداري وپېژنئ."),
                BiText("Identify high-alert medications requiring double-checks.", "ډېر حساس درمل (لکه هیپارین، ډیګاکسین) وپېژنئ."),
                BiText("Always verify exact dosing from official WHO/BNF references.", "دقیق دوز تل له WHO/BNF تایید کړئ.")
            ),
            lessons = listOf(
                StudyLessonStep("bp_1", BiText("34 Essential Medications", "۳۴ مهم درمل"), BiText("Mechanisms, safety alerts, and monitoring.", "میکانېزم او خوندیتوب څارنه."), "pharmacology", 20),
                StudyLessonStep("bp_2", BiText("Lab Monitoring for Drugs", "د درملو لابراتواري څارنه"), BiText("K+, INR, renal function, glucose.", "پوتاشیم، INR او پښتورګي."), "laboratory", 15),
                StudyLessonStep("bp_3", BiText("Clinical Case Flashcards", "درملیز فلش کارډونه"), BiText("NSAIDs in pregnancy, MgSO4 toxicity, antidotes.", "مهم درملیز خبرداري."), "flashcards", 12),
                StudyLessonStep("bp_4", BiText("Pharmacology Exam Prep", "د فارماکولوژي ازموینه"), BiText("Test drug safety and interaction reasoning.", "د درملو تعاملات و ازمایئ."), "quiz", 12)
            ),
            quizType = QuizType.PHARMA,
            accentHex = 0xFF4F46E5
        ),
        StudyPath(
            id = "clinical_assessment",
            title = BiText("Clinical Assessment (ABCDE)", "کلینیکي ارزونه (ABCDE)"),
            audience = BiText("Emergency & Triage", "عاجل او ټریاژ"),
            description = BiText(
                "Systematic bedside assessment combining ABCDE triage, ECG recognition, imaging basics, and red-flag lab alerts.",
                "د ABCDE عاجل بهیر، ECG، طبي انځورګرۍ او مهمو لابراتواري خطر نښو یوځای کلینیکي ارزونه."
            ),
            objectives = listOf(
                BiText("Sequence Airway, Breathing, Circulation, Disability, and Exposure.", "د ABCDE دقیق ترتیب عملي کړئ."),
                BiText("Spot life-threatening ECG rhythms (STEMI, VTach, VFib).", "خطرناک ECG رېتمونه وپېژنئ."),
                BiText("Interpret critical lab flags such as severe hyperkalemia.", "خطرناک لابراتواري ارزښتونه تشخیص کړئ.")
            ),
            lessons = listOf(
                StudyLessonStep("ca_1", BiText("ABCDE Assessment Simulator", "د ABCDE شبیه‌ساز"), BiText("Interactive red-flag emergency walkthrough.", "عملي عاجل ارزونه."), "nursing_sim", 15),
                StudyLessonStep("ca_2", BiText("7 ECG Rhythms Lab", "د ECG ۷ رېتمونه"), BiText("Normal sinus through STEMI and VFib.", "له نارمل تر STEMI او VFib."), "ecg", 15),
                StudyLessonStep("ca_3", BiText("Medical Imaging Basics", "د انځورګرۍ بنسټونه"), BiText("Compare X-ray, ultrasound, CT, and MRI.", "د اکسرې، التراساونډ، CT او MRI توپیر."), "imaging", 12),
                StudyLessonStep("ca_4", BiText("24 Lab Diagnostic Panels", "۲۴ لابراتواري ټېسټونه"), BiText("Reference ranges and interpretation caveats.", "نورمال حدونه او احتیاطونه."), "laboratory", 15)
            ),
            quizType = QuizType.CASE,
            accentHex = 0xFF0F172A
        )
    )
}
