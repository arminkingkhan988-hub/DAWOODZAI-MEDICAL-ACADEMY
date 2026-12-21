package com.example.data.content

import com.example.data.db.DailyStudyActivityEntity
import com.example.data.model.BiText
import com.example.data.model.QuizDifficulty
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Phase 8 Expanded Examination Question Bank & Learning Analytics Helpers.
 * Covers all 7 required subjects across Beginner, Intermediate & Advanced levels:
 * 1. Nursing Fundamentals
 * 2. Anatomy
 * 3. Physiology
 * 4. Pharmacology
 * 5. Microbiology
 * 6. Medical Terminology
 * 7. Clinical Assessment
 */
object ExamQuestionBank {

    val subjectOrder: List<String> = listOf(
        "All Subjects",
        "Nursing Fundamentals",
        "Anatomy",
        "Physiology",
        "Pharmacology",
        "Microbiology",
        "Medical Terminology",
        "Clinical Assessment"
    )

    val extraQuestions: List<QuizQuestion> = listOf(
        // --- NURSING FUNDAMENTALS (6) ---
        QuizQuestion("ex_nf1", QuizType.MCQ,
            BiText("Which hand hygiene method is MANDATORY after caring for a patient with Clostridioides difficile (C. diff)?", "د C. diff ناروغ له پاملرنې وروسته کومه د لاس مینځلو طریقه حتمي ده؟"),
            listOf(BiText("Alcohol-based hand rub only", "یوازې الکول جیل"), BiText("Soap and running water", "صابون او بهیدونکې اوبه"), BiText("Dry paper towel wipe", "یوازې وچ کاغذ"), BiText("Double gloving without washing", "پرته له مینځلو دستکشې")),
            1, BiText("C. diff spores resist alcohol gels; mechanical friction with soap and running water physically washes spores away.", "د C. diff سپورونه په الکولو نه مري؛ صابون او اوبه یې پاکوي."),
            BiText("Review PPE & C. diff in Nursing Skills", "نرسنګ مهارتونو کې C. diff وګورئ"), QuizDifficulty.BEGINNER, BiText("Nursing Fundamentals", "د نرسنګ اساسات")),
        QuizQuestion("ex_nf2", QuizType.MCQ,
            BiText("During PPE doffing outside an airborne room, which item is typically removed LAST?", "د هوا خونې بهر د PPE ایستلو کې کومه برخه وروستۍ ایستل کېږي؟"),
            listOf(BiText("Outer gloves", "بهرنۍ دستکشې"), BiText("Isolation gown", "ګاون"), BiText("N95 respirator / mask", "N95 ماسک"), BiText("Face shield", "عینکې/سپر")),
            2, BiText("Remove the N95 respirator last after exiting the room and closing the door, followed immediately by hand hygiene.", "N95 ماسک تر وتلو وروسته وروستی ایستل کېږي او سمدلاسه لاسونه مینځل کېږي."),
            BiText("Review PPE Donning & Doffing", "د PPE ترتیب وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Nursing Fundamentals", "د نرسنګ اساسات")),
        QuizQuestion("ex_nf3", QuizType.MCQ,
            BiText("What is the correct Venipuncture Order of Draw for Blood Culture, Citrate (Blue), Serum (Red/Gold), and EDTA (Lavender)?", "د وینې کلچر، نیلي، سور/ژیړ او ارغواني (EDTA) ټیوبونو سم ترتیب څه دی؟"),
            listOf(BiText("Lavender -> Blue -> Gold -> Culture", "ارغواني -> نیلي -> ژیړ -> کلچر"), BiText("Culture -> Blue -> Red/Gold -> Lavender", "کلچر -> نیلي -> سور/ژیړ -> ارغواني"), BiText("Gold -> Lavender -> Culture -> Blue", "ژیړ -> ارغواني -> کلچر -> نیلي"), BiText("Any order is equally safe", "هر ترتیب سم دی")),
            1, BiText("Drawing culture first preserves sterility; EDTA comes after citrate/serum to prevent potassium/calcium contamination.", "کلچر لومړی پاکوالی ساتي؛ EDTA وروسته راځي تر څو K+/Ca2+ غلط نشي."),
            BiText("Review Venipuncture Order of Draw", "د وینې اخیستلو ترتیب وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Nursing Fundamentals", "د نرسنګ اساسات")),
        QuizQuestion("ex_nf4", QuizType.MCQ,
            BiText("Before administering an NG tube feeding, which bedside check is the SAFEST routine verification?", "له NG تغذیې مخکې تر ټولو خوندي چټک چک کوم دی؟"),
            listOf(BiText("Pushing air & listening over stomach ('whoosh')", "هوا وهل او د معدې غږ اورېدل"), BiText("Gastric aspirate pH ≤5.0–5.5 + external cm mark check", "د معدې pH ≤۵.۵ او بهرنۍ cm نښه"), BiText("Asking the patient if they feel hungry", "د لوږې پوښتنه"), BiText("Checking tube color only", "یوازې د ټیوب رنګ")),
            1, BiText("The air-whoosh test is unreliable and can sound gastric even in the lung! pH ≤5.5 + external length confirms placement.", "د هوا غږ باوري نه دی؛ pH او cm نښه خوندي ده."),
            BiText("Review NG/PEG Feeding Safety", "د NG تغذیې خوندیتوب وګورئ"), QuizDifficulty.ADVANCED, BiText("Nursing Fundamentals", "د نرسنګ اساسات")),
        QuizQuestion("ex_nf5", QuizType.MCQ,
            BiText("If a chest tube accidentally dislodges from the chest wall, what immediate dressing should the nurse apply?", "که چیسټ ټیوب ناڅاپه له سینې ووځي کومه پټۍ لګول کېږي؟"),
            listOf(BiText("Leave open to air completely", "بشپړ خلاص پرېښودل"), BiText("Sterile occlusive dressing taped on THREE sides", "په درېیو خواوو تړلې تعقیم پټۍ"), BiText("Push the same tube straight back in", "هماغه ټیوب بېرته دننه وهل"), BiText("Thick dry cotton pad taped tightly all around", "وچ پنبه له ټولو خواوو تړل")),
            1, BiText("A 3-sided occlusive dressing lets trapped air escape during exhalation while preventing air entry during inhalation.", "۳-طرفه پټۍ د فشار نیموتورکس مخه نیسي."),
            BiText("Review Chest Tube Care", "د سینې ټیوب څارنه وګورئ"), QuizDifficulty.ADVANCED, BiText("Nursing Fundamentals", "د نرسنګ اساسات")),
        QuizQuestion("ex_nf6", QuizType.MCQ,
            BiText("In SBAR handover, what does 'R' stand for?", "په SBAR سپارنه کې 'R' د څه لپاره دی؟"),
            listOf(BiText("Respiration", "تنفس"), BiText("Recommendation (plus Read-back!)", "وړاندیز (او بیا لوستل!)"), BiText("Referral only", "یوازې ریفرل"), BiText("Refusal", "انکار")),
            1, BiText("SBAR = Situation, Background, Assessment, Recommendation. Always read back critical verbal orders.", "SBAR: حالت، سابقه، ارزونه، وړاندیز."),
            BiText("Review SBAR Handover", "د SBAR چوکاټ وګورئ"), QuizDifficulty.BEGINNER, BiText("Nursing Fundamentals", "د نرسنګ اساسات")),

        // --- ANATOMY (6) ---
        QuizQuestion("ex_an1", QuizType.ANATOMY,
            BiText("Where is the normal adult cardiac Apex / Point of Maximal Impulse (PMI) located?", "د زړه څوکه (PMI) په عادي لویانو کې چیرې ده؟"),
            listOf(BiText("2nd right intercostal space", "دویمه ښۍ فضا"), BiText("5th left intercostal space, midclavicular line", "پنځمه کیڼه فضا، د ترقوې منځنۍ کرښه"), BiText("4th right sternal border", "څلورمه ښۍ څنډه"), BiText("Below right costal margin", "د ښیو پښتیو لاندې")),
            1, BiText("Displacement of the PMI laterally beyond the left midclavicular line suggests left ventricular enlargement.", "که دا نقطه بهر لاړه شي د زړه لویوالی ښيي."),
            BiText("Review Heart Landmarks", "د زړه اناتومي نښې وګورئ"), QuizDifficulty.BEGINNER, BiText("Anatomy", "اناتومي")),
        QuizQuestion("ex_an2", QuizType.ANATOMY,
            BiText("At which vertebral level does the adult spinal cord typically terminate as the conus medullaris?", "د لویانو ملا تیر (spinal cord) معمولا په کومه مهره کې ختمېږي؟"),
            listOf(BiText("C7–T1", "C7–T1"), BiText("T8–T9", "T8–T9"), BiText("L1–L2", "L1–L2"), BiText("S2–S3", "S2–S3")),
            2, BiText("Because the cord ends at L1–L2, lumbar puncture is safely performed below at L3–L4 or L4–L5 (iliac crest line).", "له همدې امله د ملا اوبه په L3–L4 یا L4–L5 کې اخیستل کېږي."),
            BiText("Review Spinal Cord Landmarks", "د ملا تیر نښې وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Anatomy", "اناتومي")),
        QuizQuestion("ex_an3", QuizType.ANATOMY,
            BiText("Why do aspirated foreign bodies enter the RIGHT main bronchus more often than the left?", "ولې بهرنی شی تر کیڼ زیات ښي برونکس ته ځي؟"),
            listOf(BiText("Right bronchus is narrower and horizontal", "ښی تنګ او افقي دی"), BiText("Right main bronchus is wider, shorter, and more vertical", "ښی پراخ، لنډ او نیغ دی"), BiText("Left lung lacks cartilage", "کیڼ سږی کارټیلیج نلري"), BiText("Left bronchus lies higher", "کیڼ پورته دی")),
            1, BiText("Because the right main bronchus aligns nearly straight with the trachea, objects and overly deep ET tubes head right.", "د ښي برونکس نیغ جوړښت له امله بهرنی شی ورځي."),
            BiText("Review Trachea & Airway", "قصبة الريه وګورئ"), QuizDifficulty.BEGINNER, BiText("Anatomy", "اناتومي")),
        QuizQuestion("ex_an4", QuizType.ANATOMY,
            BiText("Which thin skull junction overlies the middle meningeal artery (classic epidural hematoma site)?", "د جمجمې کومه نرۍ برخه د منځني مننجیل شریان دپاسه ده؟"),
            listOf(BiText("Occipital protuberance", "شاتنۍ برخه"), BiText("Pterion (temple region)", "پیټیریون (شقیقه)"), BiText("Foramen magnum", "لوی سوری"), BiText("Mastoid tip", "د غوږ شاته")),
            1, BiText("Blunt trauma to the pterion can tear the middle meningeal artery creating a rapid arterial epidural bleed.", "د شقیقې ضربه خطرناکه ایپیډورل خونریزي جوړوي."),
            BiText("Review Brain Landmarks", "د مغز اناتومي وګورئ"), QuizDifficulty.ADVANCED, BiText("Anatomy", "اناتومي")),
        QuizQuestion("ex_an5", QuizType.ANATOMY,
            BiText("Where is McBurney's point (classic surface landmark for acute appendicitis)?", "مک برني نقطه (د اپنډیسایټس نښه) چیرې ده؟"),
            listOf(BiText("Left upper quadrant", "کیڼ پورته ګېډه"), BiText("One-third distance from right ASIS to umbilicus", "له ښي ASIS تر نوم ۱/۳ لاره"), BiText("Midpoint of left clavicle", "د کیڼې ترقوې منځ"), BiText("Under left 10th rib", "د کیڼې ۱۰مې پښتۍ لاندې")),
            1, BiText("Tenderness at McBurney's point in RLQ is a classic physical exam clue for acute appendicitis.", "دا نقطه د ښي لاندې ګېډې درد کې مهمه ده."),
            BiText("Review Intestines Landmarks", "د کولمو نښې وګورئ"), QuizDifficulty.BEGINNER, BiText("Anatomy", "اناتومي")),
        QuizQuestion("ex_an6", QuizType.ANATOMY,
            BiText("A painless hard LEFT supraclavicular lymph node (Virchow node) most strongly warns of what?", "بې درد کلکه کیڼه سپراکلاویکلر غده (ویرشو غده) د څه خطر ښيي؟"),
            listOf(BiText("Simple earwax", "د غوږ موم"), BiText("Occult abdominal/GI malignancy", "د معدې/ګېډې پټ سرطان"), BiText("Normal infant immunity", "نورمال معافیت"), BiText("Ankle sprain", "د پښې موچ")),
            1, BiText("The thoracic duct drains abdominal lymph into the left venous angle right beside Virchow's node.", "دا غده د ګېډې لمف ترلاسه کوي نو د سرطان معاینه اړینه ده."),
            BiText("Review Lymph Node Landmarks", "لمف غدې وګورئ"), QuizDifficulty.ADVANCED, BiText("Anatomy", "اناتومي")),

        // --- PHYSIOLOGY (5) ---
        QuizQuestion("ex_ph1", QuizType.MCQ,
            BiText("Which formula accurately represents Cardiac Output (CO)?", "د زړه د تولید (CO) سمه فورمول کومه ده؟"),
            listOf(BiText("CO = BP × RR", "CO = فشار × تنفس"), BiText("CO = Heart Rate × Stroke Volume", "CO = ضربان × یوځلي حجم"), BiText("CO = MAP − ICP", "CO = MAP − ICP"), BiText("CO = Tidal Volume × SpO2", "CO = حجم × اکسیجن")),
            1, BiText("Resting adult CO is roughly 70 bpm × 70 mL ≈ 4.9–5.0 L/min.", "عادي تولید نږدې ۵ لیتره په دقیقه کې دی."),
            BiText("Review Cardiac Physiology", "د زړه فزیولوژي وګورئ"), QuizDifficulty.BEGINNER, BiText("Physiology", "فزیولوژي")),
        QuizQuestion("ex_ph2", QuizType.MCQ,
            BiText("Which pulmonary cells secrete surfactant to lower alveolar surface tension?", "د سږو کومې حجرې سرفیکټنټ تولیدوي؟"),
            listOf(BiText("Type I pneumocytes", "نوع I حجرې"), BiText("Type II pneumocytes", "نوع II حجرې"), BiText("Goblet cells", "ګابلیټ حجرې"), BiText("Kupffer cells", "کوفر حجرې")),
            1, BiText("Immaturity of Type II pneumocytes in preterm infants causes Neonatal Respiratory Distress Syndrome (RDS).", "د دوی کمښت په نوي زیږیدلي کې RDS جوړوي."),
            BiText("Review Lung Physiology", "د سږو فزیولوژي وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Physiology", "فزیولوژي")),
        QuizQuestion("ex_ph3", QuizType.MCQ,
            BiText("Which part of the gastrointestinal tract absorbs Vitamin B12 (bound to intrinsic factor)?", "ویټامین B12 د کولمو په کومه برخه کې جذبېږي؟"),
            listOf(BiText("Stomach fundus", "معده"), BiText("Duodenum", "ډیوډینم"), BiText("Terminal ileum", "وروستی ایلیم"), BiText("Sigmoid colon", "سیګمایډ")),
            2, BiText("Resection of the terminal ileum or autoimmune loss of intrinsic factor causes megaloblastic anemia.", "په وروستي ایلیم کې B12 جذبېږي."),
            BiText("Review GI Physiology", "د کولمو فزیولوژي وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Physiology", "فزیولوژي")),
        QuizQuestion("ex_ph4", QuizType.MCQ,
            BiText("According to Poiseuille's law, if blood vessel radius drops by HALF, vascular resistance increases by:", "که د رګ قطر نیمایي شي، مقاومت څو چنده زیاتېږي؟"),
            listOf(BiText("2×", "۲ چنده"), BiText("4×", "۴ چنده"), BiText("8×", "۸ چنده"), BiText("16×", "۱۶ چنده")),
            3, BiText("Resistance is inversely proportional to radius to the fourth power (1 / (0.5)⁴ = 16).", "مقاومت د شعاع څلورم طاقت سره معکوس تړاو لري."),
            BiText("Review Vascular Physiology", "د رګونو فزیولوژي وګورئ"), QuizDifficulty.ADVANCED, BiText("Physiology", "فزیولوژي")),
        QuizQuestion("ex_ph5", QuizType.MCQ,
            BiText("Normal arterial blood pH range maintained by lung + kidney buffering is:", "د وینې نورمال pH حد کوم دی؟"),
            listOf(BiText("7.00–7.20", "۷.۰۰–۷.۲۰"), BiText("7.35–7.45", "۷.۳۵–۷.۴۵"), BiText("7.55–7.65", "۷.۵۵–۷.۶۵"), BiText("6.80–7.00", "۶.۸۰–۷.۰۰")),
            1, BiText("Below 7.35 is acidemia; above 7.45 is alkalemia.", "له ۷.۳۵ کم تیزابي او له ۷.۴۵ زیات القلي دی."),
            BiText("Review Acid-Base Map", "د تیزاب-بیس نقشه وګورئ"), QuizDifficulty.BEGINNER, BiText("Physiology", "فزیولوژي")),

        // --- PHARMACOLOGY (6) ---
        QuizQuestion("ex_rx1", QuizType.MCQ,
            BiText("Which enzyme status MUST be checked before giving radical-cure primaquine for P. vivax malaria?", "د P. vivax لپاره له پریماکوین مخکې کوم انزایم باید چک شي؟"),
            listOf(BiText("HbA1c", "HbA1c"), BiText("G6PD deficiency", "G6PD کمښت"), BiText("Serum lipase", "لیپیز"), BiText("TSH", "TSH")),
            1, BiText("Primaquine causes catastrophic acute hemolytic anemia in G6PD-deficient individuals.", "په G6PD کمښت کې شدیده کم خوني رامنځته کوي!"),
            BiText("Review Primaquine Safety", "پریماکوین خوندیتوب وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Pharmacology", "فارماکولوژي")),
        QuizQuestion("ex_rx2", QuizType.MCQ,
            BiText("Which medication MUST be strictly avoided within 24–48 hours of taking nitroglycerin?", "له نایټروګلیسیرین سره کوم درمل په ۲۴–۴۸ ساعتونو کې کلک منع دی؟"),
            listOf(BiText("Paracetamol", "پاراسټامول"), BiText("PDE5 inhibitors (sildenafil/tadalafil)", "سایلډینافیل/ټاډالافیل"), BiText("Oral rehydration salts", "ORS"), BiText("Vitamin A", "ویټامین A")),
            1, BiText("Combined nitric-oxide vasodilation causes sudden fatal hypotension.", "دواړه یوځای د مړینې تر حده فشار ټیټوي!"),
            BiText("Review Nitroglycerin Safety", "نایټروګلیسیرین وګورئ"), QuizDifficulty.BEGINNER, BiText("Pharmacology", "فارماکولوژي")),
        QuizQuestion("ex_rx3", QuizType.MCQ,
            BiText("Why is Vitamin B6 (pyridoxine) commonly co-prescribed with isoniazid (INH)?", "ولې له آیزونیازایډ (INH) سره ویټامین B6 ورکول کېږي؟"),
            listOf(BiText("Turns urine orange", "ادرار نارنجي کوي"), BiText("Prevents peripheral neuropathy", "د اعصابو بې حسۍ/درد مخنیوی کوي"), BiText("Prevents cough", "ټوخی دروي"), BiText("Lowers blood sugar", "شکر ټیټوي")),
            1, BiText("INH depletes pyridoxine leading to tingling/numbness (especially in diabetics, pregnant & malnourished patients).", "B6 د عصبي کمزورۍ مخه نیسي."),
            BiText("Review Isoniazid in Pharmacology", "آیزونیازایډ وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Pharmacology", "فارماکولوژي")),
        QuizQuestion("ex_rx4", QuizType.MCQ,
            BiText("Which anticoagulant is SAFE throughout pregnancy because it does NOT cross the placenta?", "کوم وینه رقیقوونکی په حمل کې خوندي دی؟"),
            listOf(BiText("Warfarin", "وارفارین"), BiText("Enoxaparin (LMWH)", "اینوکسپیرین (LMWH)"), BiText("Apixaban", "ایپکسابان"), BiText("Aspirin high-dose", "لوړ دوز اسپرین")),
            1, BiText("Warfarin crosses the placenta causing teratogenicity; LMWH does not cross and is preferred.", "LMWH له پلاسینټا نه تېرېږي."),
            BiText("Review Anticoagulants", "د وینې رقیقوونکي وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Pharmacology", "فارماکولوژي")),
        QuizQuestion("ex_rx5", QuizType.MCQ,
            BiText("What is the life-saving antidote for opioid-induced respiratory depression?", "د اپیوایډ له امله د ساه درېدو ژغورونکی ضد درمل کوم دی؟"),
            listOf(BiText("Atropine", "اټروپین"), BiText("Naloxone", "نالوکسون"), BiText("Vitamin K", "ویټامین K"), BiText("Calcium gluconate", "کلسیم ګلوکونېټ")),
            1, BiText("Naloxone rapidly antagonizes mu-opioid receptors to restore spontaneous breathing.", "نالوکسون ژر تنفس بېرته راژوندی کوي."),
            BiText("Review Naloxone", "نالوکسون وګورئ"), QuizDifficulty.BEGINNER, BiText("Pharmacology", "فارماکولوژي")),
        QuizQuestion("ex_rx6", QuizType.MCQ,
            BiText("Which serious complication can SGLT2 inhibitors (like empagliflozin) cause even with NORMAL blood glucose?", "د SGLT2 درمل (لکه ایمپګلیفوزین) حتی په عادي شکر کې کوم خطر لري؟"),
            listOf(BiText("Euglycemic Diabetic Ketoacidosis (DKA)", "عادي شکر کې DKA"), BiText("Anemia from iron loss", "د اوسپنې کم خوني"), BiText("Optic neuritis", "د سترګو عصب التهاب"), BiText("Deafness", "کوڼوالی")),
            0, BiText("Check blood/urine ketones whenever an SGLT2-inhibitor patient develops nausea, vomiting, or acidosis—even if glucose <200!", "که کانګې/درد وي کیټون چک کړئ!"),
            BiText("Review Empagliflozin", "ایمپګلیفوزین وګورئ"), QuizDifficulty.ADVANCED, BiText("Pharmacology", "فارماکولوژي")),

        // --- MICROBIOLOGY (5) ---
        QuizQuestion("ex_mb1", QuizType.MCQ,
            BiText("Which bacteria lack a peptidoglycan cell wall, making ALL beta-lactams ineffective?", "کومه باکتریا دیوال نلري نو پنسلین پرې بې اثره دی؟"),
            listOf(BiText("Streptococcus pneumoniae", "سټریپټوکوکس"), BiText("Mycoplasma pneumoniae", "مایکوپلازما نمونیا"), BiText("Staphylococcus aureus", "سټافیلوکوکس"), BiText("Vibrio cholerae", "کولرا")),
            1, BiText("Mycoplasma has sterols in its membrane instead of a cell wall — treat with macrolides/doxycycline.", "پنسلین دیوال ماتوي، خو مایکوپلازما دیوال نلري!"),
            BiText("Review Mycoplasma in Microbiology", "مایکوپلازما وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Microbiology", "مایکروبیولوژي")),
        QuizQuestion("ex_mb2", QuizType.MCQ,
            BiText("Why must infants under 12 months NEVER be fed honey?", "ولې له یو کال کم ماشوم ته هیڅکله شات نه ورکول کېږي؟"),
            listOf(BiText("High salt content", "ډېره مالګه"), BiText("Clostridium botulinum spores causing infant botulism", "بوټولینم سپورونه (نرم فلج!)"), BiText("Causes tuberculosis", "TB جوړوي"), BiText("Contains warfarin", "وارفارین لري")),
            1, BiText("Immature infant gut flora allows C. botulinum spores to germinate and release paralyzing neurotoxin.", "بوټولینم زهر د ماشوم ساه درولی شي!"),
            BiText("Review C. botulinum", "بوټولینم وګورئ"), QuizDifficulty.BEGINNER, BiText("Microbiology", "مایکروبیولوژي")),
        QuizQuestion("ex_mb3", QuizType.MCQ,
            BiText("Which encapsulated yeast shows a wide clear halo on India ink CSF stain in advanced HIV?", "کوم کپسول لرونکی خمیر په India ink کې روښانه کړۍ ښيي؟"),
            listOf(BiText("Candida albicans", "کانډیډا"), BiText("Cryptococcus neoformans", "کریپټوکوکس"), BiText("Aspergillus", "اسپرجیلس"), BiText("Malassezia", "مالاسیزیا")),
            1, BiText("Screen CrAg antigen in advanced HIV (CD4 <100) to catch deadly cryptococcal meningitis early.", "د CrAg ټېسټ ژر تشخیص کوي."),
            BiText("Review Cryptococcus", "کریپټوکوکس وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Microbiology", "مایکروبیولوژي")),
        QuizQuestion("ex_mb4", QuizType.MCQ,
            BiText("Which organism causes fatal hyperinfection syndrome when systemic steroids are given blindly?", "کوم چینجی د سټیرایډ له امله خطرناک هایپر-انفیکشن جوړوي؟"),
            listOf(BiText("Enterobius (pinworm)", "پن ورم"), BiText("Strongyloides stercoralis", "سټرانګیلویډس"), BiText("Giardia", "جیارډیا"), BiText("Trichomonas", "ټرایکوموناس")),
            1, BiText("Always screen and treat Strongyloides with ivermectin before starting high-dose corticosteroids in exposed patients.", "سټیرایډ مخکې سټرانګیلویډس رد کړئ!"),
            BiText("Review Strongyloides", "سټرانګیلویډس وګورئ"), QuizDifficulty.ADVANCED, BiText("Microbiology", "مایکروبیولوژي")),
        QuizQuestion("ex_mb5", QuizType.MCQ,
            BiText("Which organism produces severe waterborne hepatitis with ~20% mortality in 3rd-trimester pregnancy?", "کوم ویروس په حمل کې خورا خطرناک هیپاټایټس جوړوي؟"),
            listOf(BiText("Hepatitis A", "هیپاټایټس A"), BiText("Hepatitis E (HEV)", "هیپاټایټس E"), BiText("Rotavirus", "روټاویروس"), BiText("Norovirus", "نورو ویروس")),
            1, BiText("HEV outbreaks from contaminated floodwater pose extreme fulminant liver failure risk during late pregnancy.", "په حمل کې HEV ډېر خطرناک دی."),
            BiText("Review Hepatitis E", "هیپاټایټس E وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Microbiology", "مایکروبیولوژي")),

        // --- MEDICAL TERMINOLOGY (4) ---
        QuizQuestion("ex_mt1", QuizType.MCQ,
            BiText("What does the prefix 'brady-' mean in medical terminology (e.g., bradycardia, bradypnea)?", "په طبي اصطلاحاتو کې 'brady-' څه مانا لري؟"),
            listOf(BiText("Fast / rapid", "چټک"), BiText("Slow", "ورو / سست"), BiText("Absent", "نشتوالی"), BiText("Painful", "دردناک")),
            1, BiText("Brady- = slow (HR <60 bpm); tachy- = fast (HR >100 bpm).", "brady = ورو؛ tachy = چټک."),
            BiText("Review Medical Dictionary", "طبي قاموس وګورئ"), QuizDifficulty.BEGINNER, BiText("Medical Terminology", "طبي اصطلاحات")),
        QuizQuestion("ex_mt2", QuizType.MCQ,
            BiText("What does 'hemoptysis' mean?", "د 'hemoptysis' طبي مانا څه ده؟"),
            listOf(BiText("Vomiting blood", "وینې کانګې"), BiText("Coughing up blood from the respiratory tract", "په ټوخي کې وینه"), BiText("Blood in urine", "په ادرار کې وینه"), BiText("Nosebleed", "د پوزې وینه")),
            1, BiText("Hemoptysis = coughing blood (lung/TB/PE); hematemesis = vomiting blood (GI); hematuria = blood in urine.", "ټوخي وینه = هموپټایسیس؛ کانګو وینه = هماټیمیسیس."),
            BiText("Review Dictionary Terms", "قاموس وګورئ"), QuizDifficulty.BEGINNER, BiText("Medical Terminology", "طبي اصطلاحات")),
        QuizQuestion("ex_mt3", QuizType.MCQ,
            BiText("Which term describes decreased urine output below <400 mL/day (<0.5 mL/kg/hr)?", "کم ادرار (<۴۰۰ mL/ورځ) ته څه ویل کېږي؟"),
            listOf(BiText("Polyuria", "پولي یوریا"), BiText("Oliguria", "اوليګوریا"), BiText("Dysuria", "ډیس یوریا"), BiText("Hematuria", "همیچوریا")),
            1, BiText("Oliguria is a vital early warning sign of shock or acute kidney injury; anuria = <100 mL/day.", "اوليګوریا د شاک یا پښتورګو زیان نښه ده."),
            BiText("Review Renal Terminology", "قاموس وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Medical Terminology", "طبي اصطلاحات")),
        QuizQuestion("ex_mt4", QuizType.MCQ,
            BiText("What does the suffix '-ectomy' mean (e.g., appendectomy, nephrectomy)?", "د '-ectomy' وروستاړی څه مانا لري؟"),
            listOf(BiText("Surgical opening", "سوری جوړول"), BiText("Surgical removal", "جراحي لرې کول"), BiText("Visual scoping", "کتنه"), BiText("Inflammation", "التهاب")),
            1, BiText("-ectomy = removal; -otomy = cutting into; -ostomy = creating a permanent/temporary opening.", "-ectomy = لرې کول؛ -itis = التهاب."),
            BiText("Review Medical Dictionary", "قاموس وګورئ"), QuizDifficulty.BEGINNER, BiText("Medical Terminology", "طبي اصطلاحات")),

        // --- CLINICAL ASSESSMENT (4) ---
        QuizQuestion("ex_ca1", QuizType.MCQ,
            BiText("In the primary ABCDE emergency survey, what MUST be checked during 'D' (Disability) in any unconscious patient?", "په بې هوشه ناروغ کې د ABCDE په 'D' برخه کې څه حتمي کتل کېږي؟"),
            listOf(BiText("Shoe size", "د بوټ اندازه"), BiText("Capillary blood glucose (DEFG!)", "د وینې شکر!"), BiText("Cholesterol level", "غوړ"), BiText("Dental caries", "غاښونه")),
            1, BiText("'Don't Ever Forget Glucose' — hypoglycemia mimics stroke/coma and is instantly reversible!", "ټیټ شکر د سکتې/کوما په څېر ښکاري خو ژر رغېږي!"),
            BiText("Review ABCDE Triage", "ABCDE ارزونه وګورئ"), QuizDifficulty.BEGINNER, BiText("Clinical Assessment", "کلینیکي ارزونه")),
        QuizQuestion("ex_ca2", QuizType.MCQ,
            BiText("Which triad defines Beck's Triad for acute cardiac tamponade?", "د کارډیاک ټمپونیډ لپاره د بیک درې نښې کومې دي؟"),
            listOf(BiText("Fever, rash, cough", "تبه، داغ، ټوخی"), BiText("Hypotension, JVD, muffled heart sounds", "ټیټ فشار، غاړې رګ پړسوب، بند زړه غږ"), BiText("Polyuria, polydipsia, polyphagia", "شکر درې نښې"), BiText("Jaundice, RUQ pain, fever", "شارکوټ درې نښې")),
            1, BiText("Beck's triad demands urgent emergency pericardiocentesis.", "دا درې نښې عاجله پاملرنه غواړي."),
            BiText("Review Cardiac Assessment", "کلینیکي ارزونه وګورئ"), QuizDifficulty.ADVANCED, BiText("Clinical Assessment", "کلینیکي ارزونه")),
        QuizQuestion("ex_ca3", QuizType.MCQ,
            BiText("What blood pressure drop defines positive orthostatic hypotension within 3 minutes of standing?", "په ولاړېدو مثبت آرتوسټاټیک ټیټ فشار څومره دی؟"),
            listOf(BiText("SBP drop ≥5 mmHg", "۵ mmHg"), BiText("SBP drop ≥20 mmHg OR DBP drop ≥10 mmHg", "SBP ≥۲۰ یا DBP ≥۱۰ mmHg"), BiText("SBP rise ≥10 mmHg", "۱۰ لوړېدل"), BiText("DBP drop ≥2 mmHg", "۲ ټیټېدل")),
            1, BiText("Orthostatic hypotension flags dehydration, bleeding, medication side effects, or autonomic dysfunction.", "دا د کم اوبۍ یا وینې کمښت مهمه نښه ده."),
            BiText("Review Orthostatic Vitals", "آرتوسټاټیک فشار وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Clinical Assessment", "کلینیکي ارزونه")),
        QuizQuestion("ex_ca4", QuizType.MCQ,
            BiText("In a suspected ischemic stroke patient arriving at ER, what imaging MUST occur FIRST before giving aspirin or thrombolytics?", "په سکته کې له اسپرین/ترامبولایټیک مخکې لومړی کوم انځور اړین دی؟"),
            listOf(BiText("Knee X-ray", "د زنګون اکسرې"), BiText("Non-contrast head CT", "بې کنټراسټ د سر CT"), BiText("Abdominal ultrasound", "د ګېډې الټراساونډ"), BiText("Thyroid scan", "تایرایډ سکن")),
            1, BiText("Non-contrast CT rapidly rules out hemorrhagic stroke — giving clot-busters to a bleed can be fatal!", "بې کنټراسټ CT د وینې بهیدنې سکته ردوي!"),
            BiText("Review Stroke Assessment", "سکته وګورئ"), QuizDifficulty.INTERMEDIATE, BiText("Clinical Assessment", "کلینیکي ارزونه"))
    )

    fun todayIso(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    /**
     * Computes consecutive study days ending today (or yesterday if not studied yet today).
     */
    fun computeCurrentStreak(activities: List<DailyStudyActivityEntity>): Int {
        val activeDates = activities
            .filter { it.lessonsCompleted > 0 || it.quizzesTaken > 0 || it.minutesStudied > 0 }
            .map { it.dateIso }
            .toSet()
        if (activeDates.isEmpty()) return 0

        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        val today = fmt.format(cal.time)
        if (today !in activeDates) {
            cal.add(Calendar.DAY_OF_YEAR, -1)
            val yesterday = fmt.format(cal.time)
            if (yesterday !in activeDates) return 0
        }

        var streak = 0
        while (fmt.format(cal.time) in activeDates) {
            streak++
            cal.add(Calendar.DAY_OF_YEAR, -1)
        }
        return streak
    }

    /**
     * Recommends weakest quiz subject for revision based on local attempt history.
     */
    fun recommendedRevisionTopic(attempts: List<com.example.data.db.QuizAttemptEntity>): String? {
        if (attempts.isEmpty()) return null
        return attempts
            .groupBy { it.category }
            .mapValues { (_, list) ->
                val scored = list.sumOf { it.score }
                val total = list.sumOf { it.total }.coerceAtLeast(1)
                scored.toFloat() / total.toFloat()
            }
            .minByOrNull { it.value }
            ?.takeIf { it.value < 0.85f }
            ?.key
    }
}
