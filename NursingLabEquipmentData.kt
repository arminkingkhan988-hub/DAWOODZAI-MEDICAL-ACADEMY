package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DictionaryEntry
import com.example.data.model.EquipmentEntry
import com.example.data.model.ImagingEntry
import com.example.data.model.LabGroup
import com.example.data.model.LabTestEntry
import com.example.data.model.NursingSkillEntry

object NursingLabEquipmentData {
    val allNursingSkills: List<NursingSkillEntry> by lazy {
        nursingSkills +
            ClinicalLibraryExpansion.extraNursing +
            ClinicalLibraryExpansionPack2.extraNursing +
            NursingExpansionPack3.extraNursing +
            NursingExpansionPack4.extraNursing
    }

    val nursingSkills: List<NursingSkillEntry> = listOf(
        NursingSkillEntry(
            id = "hand_hygiene",
            name = BiText("Hand Hygiene (WHO 5 Moments)", "د لاسونو پاکوالی (د WHO ۵ شېبې)"),
            requiresSupervision = false,
            definition = BiText("Systematic cleaning of hands with alcohol rub or soap and water.", "په الکول یا صابون او اوبو سره د لاسونو منظمه مینځنه."),
            purpose = BiText("Prevents healthcare-associated infections (HAIs) and pathogen transmission.", "د روغتیایي انتاناتو د خپرېدو مخه نیسي."),
            equipment = BiText("Soap & running water (40–60s) OR alcohol-based rub (20–30s), paper towel.", "صابون او اوبه یا الکول محلول."),
            patientPrep = BiText("Explain hygiene helps keep patient safe.", "ناروغ ته ووایئ چې پاکوالی ستاسو د خوندیتوب لپاره دی."),
            staffPrep = BiText("Remove rings/watches, keep nails short without polish.", "ګوتې او ساعت وباسئ، نوکان لنډ وساتئ."),
            steps = listOf(
                BiText("1. Wet hands & apply soap (or apply palmful of alcohol rub).", "۱. لاسونه لوند کړئ او صابون ولګوئ."),
                BiText("2. Rub palms together, then backs of hands interlacing fingers.", "۲. ورغوي او د لاسونو شا ومینځئ."),
                BiText("3. Interlace fingers palm-to-palm and clean backs of fingers.", "۳. د ګوتو تر منځ ښه ومینځئ."),
                BiText("4. Rotational rubbing of thumbs and fingertips in opposite palm.", "۴. غټې ګوتې او سرونه پاک کړئ."),
                BiText("5. Rinse thoroughly, dry with clean towel, turn tap off with towel.", "۵. پاکې اوبه پرې ووهئ او په کاغذ یې وچ کړئ.")
            ),
            safetyPrecautions = BiText("Use soap & water (not alcohol!) for C. difficile or visibly soiled hands.", "په ښکاره چټليو یا C. diff کې حتما صابون وکاروئ."),
            commonMistakes = BiText("Missing thumbs, fingertips, and wrist creases.", "د غټو ګوتو او نوکانو هیرول."),
            complications = BiText("Irritant dermatitis — use hospital barrier moisturizer.", "د پوستکي وچوالی."),
            nursingResponsibilities = BiText("Follow all 5 moments: before patient, before aseptic task, after fluid exposure, after patient, after surroundings.", "د WHO ټولې ۵ شېبې مراعات کړئ."),
            documentation = BiText("Routine infection-control audit tracking.", "د څارنې چک لیست."),
            quizQuestion = BiText("How long should alcohol-based hand rub take?", "الکولي لاس مینځل باید څومره وخت ونیسي؟"),
            quizAnswer = BiText("20–30 seconds until hands are completely dry.", "۲۰ تر ۳۰ ثانیو پورې."),
            reference = MedicalRefs.who
        ),
        NursingSkillEntry(
            id = "vital_signs_skill",
            name = BiText("Measuring Vital Signs", "د حیاتي نښو اندازه کول"),
            requiresSupervision = false,
            definition = BiText("Core bedside measurement of T, P, RR, BP, SpO2, and Pain.", "د تودوخې، نبض، تنفس، فشار، SpO2 او درد اندازه."),
            purpose = BiText("Detects early physiological deterioration before collapse.", "د ناروغ د حالت خرابېدل ژر پېژني."),
            equipment = BiText("Thermometer, watch, BP cuff + stethoscope, pulse oximeter.", "ترمامیتر، ساعت، فشار اله او اکسی میتر."),
            patientPrep = BiText("Rest seated/supine calmly for 5 minutes; no recent caffeine/smoking.", "۵ دقیقې ارام استراحت."),
            staffPrep = BiText("Perform hand hygiene & clean equipment surfaces.", "لاسونه ومینځئ او وسایل پاک کړئ."),
            steps = listOf(
                BiText("1. Measure temperature by oral/tympanic/axillary route.", "۱. تودوخه وګورئ."),
                BiText("2. Count radial pulse rate & rhythm for 30s (60s if irregular!).", "۲. نبض وشمېرئ (نا منظم کې ۶۰ ثانیې)."),
                BiText("3. Count respirations discreetly while pretending to hold wrist.", "۳. په ارامه تنفس وشمېرئ."),
                BiText("4. Apply correctly sized BP cuff at heart level & record SBP/DBP.", "۴. د زړه په کچه سم کاف سره فشار واخلئ."),
                BiText("5. Check SpO2 on warm finger & ask pain score (0–10).", "۵. SpO2 او درد (۰–۱۰) ثبت کړئ.")
            ),
            safetyPrecautions = BiText("NEVER place BP cuff on AV fistula, lymphedema, or IV infusion arm.", "په AV فیستولا یا د IV په لاس فشار مه اخلئ!"),
            commonMistakes = BiText("Using too-small cuff (falsely high BP!) or letting patient talk.", "کوچنی کاف یا د ناروغ خبرې کول."),
            complications = BiText("Missed shock or hypertension if misread.", "تېر وتنه کې خطر."),
            nursingResponsibilities = BiText("Immediately escalate abnormal values (NEWS/EWS).", "غیر عادي ارزښتونه ژر ډاکټر ته ووایئ."),
            documentation = BiText("Chart exact values, site, posture, and O2 flow if any.", "دقیق ارزښتونه او حالت ثبت کړئ."),
            quizQuestion = BiText("How does a too-small BP cuff affect the reading?", "کوچنی د فشار کاف په نتیجه څه اغېز کوي؟"),
            quizAnswer = BiText("It produces a FALSELY HIGH blood pressure reading.", "فشار په درواغو لوړ ښیي."),
            reference = MedicalRefs.aha
        ),
        NursingSkillEntry(
            id = "iv_cannulation",
            name = BiText("IV Cannulation & Therapy", "د IV کنولا لګول او مایعات"),
            requiresSupervision = true,
            definition = BiText("Aseptic insertion of a flexible catheter into a peripheral vein.", "د ورید دننه د کنولا تعقیمي لګول."),
            purpose = BiText("Delivers fluids, blood products, and IV medications directly into circulation.", "مایعات، وینه او درمل رګ ته رسوي."),
            equipment = BiText("Tourniquet, alcohol/chlorhexidine swabs, IV cannula (appropriate gauge), transparent dressing, flush syringe, gloves, sharps bin.", "ټورنیکیټ، الکول، کنولا، پانسمان او دستکشې."),
            patientPrep = BiText("Verify identity, allergies, explain procedure, position supported arm.", "پیژندنه، حساسیت او لاس سم کېښودل."),
            staffPrep = BiText("Hand hygiene, clean gloves, inspect vein selection (avoid joints/damaged limbs).", "لاس مینځل، دستکشې او د سم رګ انتخاب."),
            steps = listOf(
                BiText("1. Apply tourniquet 10–15 cm above site & clean skin thoroughly (let dry!).", "۱. ټورنیکیټ وتړئ او پوستکی پاک کړئ."),
                BiText("2. Anchor vein below site; insert bevel-up at ~15–30° angle.", "۲. رګ کلک ونیسئ او په ۱۵–۳۰ درجې ننوځئ."),
                BiText("3. Observe flashback; lower angle, advance catheter slightly off needle.", "۳. د وینې بېرته راتګ وګورئ او کاتیتر مخکې کړئ."),
                BiText("4. Release tourniquet, compress proximal vein, safely discard needle straight into sharps bin!", "۴. ټورنیکیټ خلاص او ستنه سمدلاسه شارپس بکس کې واچوئ."),
                BiText("5. Attach connector, flush gently checking patency, cover with sterile transparent dressing.", "۵. کنیکټر وتړئ، معاینه کړئ او شفاف پانسمان ولګوئ.")
            ),
            safetyPrecautions = BiText("SUPERVISED SKILL ONLY. Never recap needles. Stop if pain, swelling, or pallor (infiltration).", "یوازې تر څارنې لاندې! ستنه بیا مه پوښئ."),
            commonMistakes = BiText("Blowing vein, forgetting tourniquet release, not letting antiseptic dry.", "د ټورنیکیټ خلاصول هیرول یا لوند پوستکی."),
            complications = BiText("Phlebitis, infiltration, hematoma, infection, air embolism.", "د رګ التهاب، پړسوب او انتان."),
            nursingResponsibilities = BiText("Inspect site every shift for redness, warmth, swelling, tenderness.", "هره دوره د پانسمان ځای وګورئ."),
            documentation = BiText("Site, gauge, attempts, date/time, dressing, patient tolerance.", "ځای، سایز، نېټه او حالت."),
            quizQuestion = BiText("What angle is typically used for peripheral IV insertion?", "د IV کنولا لپاره عادي زاویه څومره ده؟"),
            quizAnswer = BiText("Approximately 15–30° bevel up.", "شاوخوا ۱۵ تر ۳۰ درجې."),
            reference = MedicalRefs.merck
        ),
        NursingSkillEntry(
            id = "injection_tech",
            name = BiText("Injection Techniques (IM/SC/ID)", "د ستنو وهلو طریقه (IM/SC/ID)"),
            requiresSupervision = true,
            definition = BiText("Parenteral medication delivery into muscle (90°), subcutaneous tissue (45–90°), or dermis (10–15°).", "عضلې، لاندې نسج یا پوستکي کې د درملو ورکول."),
            purpose = BiText("Safe absorption of vaccines, insulin, emergency drugs, and antibiotics.", "د واکسین، انسولین او درملو خوندي جذب."),
            equipment = BiText("Verified medication, sterile syringe/needle, swabs, sharps container, gloves.", "سم درمل، ستنه، الکول او دستکشې."),
            patientPrep = BiText("Confirm 6+ Rights, allergies, site choice (deltoid/ventrogluteal/vastus lateralis).", "د درملو حقونه او حساسیت."),
            staffPrep = BiText("Hand hygiene, gloves, double-check vial dose & expiry.", "دوز او نېټه دوه ځله وګورئ."),
            steps = listOf(
                BiText("1. Clean skin circularly outward & allow antiseptic to air-dry.", "۱. پوستکی پاک کړئ او وچېدو ته يې پرېږدئ."),
                BiText("2. IM: 90° smooth dart into muscle. SC: pinch skin 45–90°. ID: bevel-up 10–15° creating small wheal.", "۲. IM: ۹۰ درجې، SC: ۴۵–۹۰ درجې، ID: ۱۰–۱۵ درجې."),
                BiText("3. Inject slowly at recommended rate.", "۳. درمل ورو تزریق کړئ."),
                BiText("4. Withdraw smoothly, apply gentle gauze (do NOT massage BCG/insulin/heparin!).", "۴. ورو یې وباسئ (BCG/انسولین مه مښئ!)."),
                BiText("5. Engage safety shield & drop directly into sharps bin.", "۵. ستنه سمدلاسه شارپس بکس ته واچوئ.")
            ),
            safetyPrecautions = BiText("SUPERVISED SKILL. Avoid dorsogluteal site (sciatic nerve risk!). Never recap needles.", "تر څارنې لاندې! د شا اصلي عصب (Sciatic) څخه ډډه وکړئ."),
            commonMistakes = BiText("Wrong needle length, massaging heparin causing bruising, poor site rotation.", "غلطه زاویه یا د انسولین ځای نه بدلول."),
            complications = BiText("Nerve injury, abscess, hematoma, anaphylaxis.", "عصبي زیان، ابسیس او حساسیت."),
            nursingResponsibilities = BiText("Observe patient 15–30 min after vaccines/new antibiotics.", "له واکسین وروسته ۱۵–۳۰ دقیقې څارنه."),
            documentation = BiText("Drug, dose, route, exact site, time, patient response.", "درمل، دوز، لاره او ځای."),
            quizQuestion = BiText("Which injection angle creates a small wheal for BCG/Mantoux?", "د BCG لپاره کومه زاویه کارېږي؟"),
            quizAnswer = BiText("Intradermal (ID) at 10–15° angle, bevel up.", "۱۰ تر ۱۵ درجې زاویه."),
            reference = MedicalRefs.who
        ),
        NursingSkillEntry(
            id = "wound_care",
            name = BiText("Sterile Wound Care & Dressing", "د ټپ تعقیمي پاملرنه او پانسمان"),
            requiresSupervision = true,
            definition = BiText("Aseptic cleansing, assessment, and dressing of surgical or traumatic wounds.", "د ټپ پاکول، ارزول او پانسمان."),
            purpose = BiText("Promotes moist healing while preventing infection.", "د انتان مخنیوی او ژر رغونه."),
            equipment = BiText("Sterile dressing pack, normal saline, sterile gloves, clean gloves, waste bag.", "تعقیمي سیټ، نارمل سالاین او دستکشې."),
            patientPrep = BiText("Offer pain relief prior if painful; ensure privacy.", "د درد کنټرول او حریم."),
            staffPrep = BiText("Hand hygiene, set up dry sterile field carefully.", "لاس مینځل او تعقیم ساحه."),
            steps = listOf(
                BiText("1. Remove old dressing gently with clean gloves (moisten if stuck).", "۱. زوړ پانسمان ورو وباسئ."),
                BiText("2. Assess size, edges, exudate, odor, redness, swelling, warmth.", "۲. د ټپ رنګ، بوی او پړسوب وګورئ."),
                BiText("3. Perform hand hygiene & don sterile gloves.", "۳. تعقیم دستکشې واغوندئ."),
                BiText("4. Clean from cleanest area outward with saline-soaked gauze (1 swipe per swab).", "۴. له پاکې برخې بهر ته پاک کړئ."),
                BiText("5. Apply appropriate sterile dressing & secure comfortably.", "۵. نوی پانسمان ولګوئ.")
            ),
            safetyPrecautions = BiText("SUPERVISED SKILL for complex/deep wounds. Avoid harsh antiseptics directly inside granulating tissue.", "په ژورو ټپونو کې له سختو کیمیاوي موادو ډډه."),
            commonMistakes = BiText("Dragging contaminated swab back across clean wound center.", "له چټل ځای بېرته پاک ځای ته پاکول."),
            complications = BiText("Infection, dehiscence, delayed healing.", "انتان او د ټپ خلاصېدل."),
            nursingResponsibilities = BiText("Escalate fever, spreading erythema, or foul purulent discharge.", "تبه یا چرک ژر راپور کړئ."),
            documentation = BiText("Location, dimensions, tissue bed, exudate, dressing type.", "د ټپ ټول جزیات ثبت کړئ."),
            quizQuestion = BiText("In which direction should a clean surgical incision be swabbed?", "پاک جراحي ټپ باید کوم لور ته پاک شي؟"),
            quizAnswer = BiText("From the cleanest center outward toward surrounding skin.", "له پاکې منځنۍ برخې څخه بهر خواته."),
            reference = MedicalRefs.merck
        ),
        NursingSkillEntry(
            id = "oxygen_therapy",
            name = BiText("Safe Oxygen Therapy", "د اکسیجن خوندي درملنه"),
            requiresSupervision = false,
            definition = BiText("Titrated delivery of supplemental O2 to maintain target SpO2.", "د اکسیجن اندازه شوې ورکونه."),
            purpose = BiText("Treats hypoxemia and reduces myocardial/respiratory workload.", "د اکسیجن کمښت سموي."),
            equipment = BiText("O2 source, flowmeter, humidifier if indicated, nasal cannula / simple mask / non-rebreather.", "سلنډر، فلو میټر او ماسک."),
            patientPrep = BiText("Upright semi/high-Fowler position; check baseline SpO2.", "ناست حالت او لومړی SpO2."),
            staffPrep = BiText("Verify prescribed target SpO2 (typically 94–98%, or 88–92% in chronic CO2-retaining COPD!).", "د هدف SpO2 تایید کړئ."),
            steps = listOf(
                BiText("1. Set flow rate per device (nasal cannula 1–4 L/min, NRB 10–15 L/min).", "۱. د وسیلې له مخې جریان تنظیم کړئ."),
                BiText("2. Confirm gentle gas flow before placing on patient.", "۲. د لګولو مخکې د اکسیجن جریان وګورئ."),
                BiText("3. Fit comfortably; pad behind ears to prevent pressure injury.", "۳. د غوږونو تر شا پاملرنه وکړئ."),
                BiText("4. Reassess SpO2, RR, and work of breathing continuously.", "۴. SpO2 او تنفس بیا بیا وګورئ.")
            ),
            safetyPrecautions = BiText("FIRE HAZARD: NO open flames, sparks, smoking, or petroleum jelly near oxygen!", "د اور خطر: لوګی، اور او غوړ کریم منع دی!"),
            commonMistakes = BiText("Giving excessive O2 unnecessarily to CO2-retaining COPD patients.", "COPD ناروغانو ته بې حده اکسیجن."),
            complications = BiText("Hypercapnia in COPD, nasal drying, pressure ulcers.", "د CO2 زیاتوالی او پوزې وچوالی."),
            nursingResponsibilities = BiText("Treat O2 like a medication — titrate to target range.", "اکسیجن لکه درمل وشمېرئ."),
            documentation = BiText("Device, L/min, SpO2, patient comfort.", "وسیله، لیتره/دقیقه او SpO2."),
            quizQuestion = BiText("What target SpO2 is commonly used for chronic CO2-retaining COPD?", "د COPD ناروغانو لپاره هدف SpO2 معمولا څومره دی؟"),
            quizAnswer = BiText("88–92% (unless physician specifies otherwise).", "۸۸ تر ۹۲٪."),
            reference = MedicalRefs.who
        ),
        NursingSkillEntry(
            id = "catheter_blood",
            name = BiText("Blood Transfusion Safety Checks", "د وینې ورکولو خوندیتوب"),
            requiresSupervision = true,
            definition = BiText("Rigorous two-nurse verification and monitoring during blood product infusion.", "د وینې ورکولو پر مهال دقیق دوه ګونی تایید."),
            purpose = BiText("Prevents fatal ABO-incompatible hemolytic transfusion reactions.", "د غلطې وینې د خطرناک غبرګون مخه نیسي."),
            equipment = BiText("Verified blood bag, Y-type blood tubing with filter, 0.9% Normal Saline ONLY, IV ≥20G, vitals set.", "د وینې کڅوړه، فلټر نل او نارمل سالاین."),
            patientPrep = BiText("Confirm consent, baseline T/P/RR/BP/SpO2 immediately before start.", "رضایت او لومړني حیاتي نښې."),
            staffPrep = BiText("TWO qualified professionals independently verify identity, blood group, Rh, unit #, expiry.", "دوه مسلکي کسان باید نوم، ګروپ او نېټه جلا جلا وګوري."),
            steps = listOf(
                BiText("1. Complete independent two-person bedside verification.", "۱. دوه کسه دقیق تایید."),
                BiText("2. Prime tubing with 0.9% Normal Saline ONLY (never dextrose or LR!).", "۲. یوازې نارمل سالاین سره نل ډک کړئ."),
                BiText("3. Start slowly & stay beside patient for the FIRST 15 minutes!", "۳. ورو پیل او لومړۍ ۱۵ دقیقې څنګ کې پاتې شئ!"),
                BiText("4. Re-check vitals at 15 min, hourly, and end of unit (finish within 4 hours).", "۴. په ۱۵ دقیقو، ساعت وار او پای کې نښې وګورئ.")
            ),
            safetyPrecautions = BiText("SUPERVISED SKILL. STOP IMMEDIATELY if fever, chills, flank pain, hives, or dyspnea occur!", "د تبې، لړزې یا ساه لنډۍ پر مهال سمدلاسه وینه ودروئ!"),
            commonMistakes = BiText("Using dextrose/calcium fluids or ignoring first 15 minutes.", "نارمل سالاین پرته بل مایع کارول."),
            complications = BiText("Acute hemolytic reaction, febrile reaction, TACO, TRALI, anaphylaxis.", "همولایټیک غبرګون او حساسیت."),
            nursingResponsibilities = BiText("If reaction occurs: STOP bag, keep vein open with NEW NS line, notify physician & blood bank.", "په غبرګون کې وینه بنده، نوی سالاین لاین او ژر ډاکټر خبر کړئ."),
            documentation = BiText("Unit #, verification signatures, start/end times, serial vitals.", "د وینې شمیره، لاسلیکونه او حیاتي نښې."),
            quizQuestion = BiText("Which IV fluid is the ONLY fluid compatible with blood transfusion tubing?", "د وینې ورکولو سره یوازې کوم مایع مطابقت لري؟"),
            quizAnswer = BiText("0.9% Normal Saline (isotonic sodium chloride).", "۰.۹٪ نارمل سالاین."),
            reference = MedicalRefs.who
        )
    )

    val allLabTests: List<LabTestEntry> by lazy { labTests + ClinicalLibraryExpansion.extraLabs + ClinicalLibraryExpansionPack2.extraLabs }

    val labTests: List<LabTestEntry> = listOf(
        LabTestEntry("cbc_hb", LabGroup.HEMATOLOGY, BiText("Hemoglobin (Hb) / CBC", "هیموګلوبین / CBC"), "Complete Blood Count",
            BiText("Evaluates oxygen-carrying capacity, RBCs, WBCs, and platelets.", "د وینې سرو/سپینو حجرو او پلاټلیټونو ارزونه."),
            BiText("EDTA whole blood (purple top).", "EDTA وینه (ارغواني سر)."),
            BiText("No fasting required.", "نهاري اړین نه دی."),
            BiText("Venipuncture; invert tube gently 8–10× to prevent clotting.", "له اخیستو وروسته نل ورو وښوروئ."),
            BiText("Automated hematology analyzer + smear if abnormal.", "اتومات ماشین او سمییر."),
            "Hb: M 13.5–17.5 | F 12.0–15.5 g/dL • WBC: 4.5–11×10⁹/L • Plt: 150–450×10⁹/L",
            BiText("Low Hb = anemia; High WBC = infection/stress; Low Plt = bleeding risk.", "ټیټ Hb: کم خوني؛ لوړ WBC: انتان؛ ټیټ Plt: وینې خطر."),
            BiText("Cornerstone screen for anemia, sepsis, dengue, and leukemia.", "د کم خونۍ، سیپسیس او ډینګي اساسي ټېسټ."), MedicalRefs.nih),

        LabTestEntry("esr_crp", LabGroup.HEMATOLOGY, BiText("ESR & CRP", "ESR او CRP"), "Inflammatory Markers",
            BiText("Detects systemic inflammation, infection, or autoimmune flares.", "په بدن کې التهاب یا انتان مومي."),
            BiText("EDTA (ESR) & serum (CRP).", "وینه یا سیرم."),
            BiText("None.", "ځانګړی چمتووالی نشته."),
            BiText("Routine venipuncture.", "عادي وینه."),
            BiText("Westergren method (ESR) & immunoassay (CRP).", "لابراتوار پروسه."),
            "ESR: <15–20 mm/hr (age/sex dependent) • CRP: <5–10 mg/L",
            BiText("CRP rises & falls faster than ESR in acute infection.", "CRP تر ESR ژر لوړېږي او کمېږي."),
            BiText("Monitors response to TB, sepsis, or arthritis treatment.", "د درملنې اغېز څاري."), MedicalRefs.merck),

        LabTestEntry("glucose_hba1c", LabGroup.BIOCHEMISTRY, BiText("Blood Glucose & HbA1c", "د وینې شکر او HbA1c"), "Glycemic Panel",
            BiText("Screens, diagnoses, and monitors diabetes control.", "د شکر تشخیص او کنټرول."),
            BiText("Plasma (gray/NaF tube) & EDTA (HbA1c).", "پلازما او EDTA."),
            BiText("8–12 hr fast for fasting glucose; none for HbA1c.", "نهاري شکر لپاره ۸–۱۲ ساعته."),
            BiText("Venipuncture or capillary glucometer.", "وریدي یا د ګوتې څخه."),
            BiText("Hexokinase / enzymatic assay & HPLC.", "انزایمي ټېسټ."),
            "Fasting: 70–99 mg/dL • Diabetes ≥126 • HbA1c <5.7% (normal), ≥6.5% (DM)",
            BiText("HbA1c reflects ~3-month average glucose.", "HbA1c د تېرو ۳ میاشتو اوسط شکر ښیي."),
            BiText("Low glucose (<70 mg/dL) requires urgent action.", "له ۷۰ کم شکر عاجلې مرستې ته اړتیا لري."), MedicalRefs.nih),

        LabTestEntry("renal_panel", LabGroup.BIOCHEMISTRY, BiText("Urea, Creatinine & Electrolytes", "یوریا، کریټینین او الکترولیتونه"), "RFT / BMP",
            BiText("Assesses kidney filtration and life-critical electrolytes.", "د پښتورګو کار او مهمې مالګې."),
            BiText("Serum / heparin plasma.", "سیرم یا پلازما."),
            BiText("Avoid hemolysis (falsely raises K+!).", "له همولایزز څخه ډډه وکړئ."),
            BiText("Gentle venipuncture; avoid prolonged tourniquet.", "اوږد ټورنیکیټ مه تړئ."),
            BiText("Automated analyzer.", "اتومات تحلیل."),
            "Cr: 0.6–1.3 mg/dL • Na: 135–145 • K: 3.5–5.0 mEq/L • Ca: 8.5–10.5 mg/dL",
            BiText("Critical panic K+ >6.0 or <2.8 mEq/L threatens arrhythmias.", "ډېر لوړ/ټیټ پوتاشیم د زړه بې نظمي راولي."),
            BiText("Essential before dosing renally cleared drugs.", "د درملو دوز ټاکلو مخکې اړین دی."), MedicalRefs.merck),

        LabTestEntry("lfts", LabGroup.BIOCHEMISTRY, BiText("Liver Function Tests (LFTs)", "د ځیګر معاینات"), "Hepatic Panel",
            BiText("Screens hepatocellular injury, cholestasis, and synthetic function.", "د ځیګر زیان، صفرا او پروټین."),
            BiText("Serum.", "سیرم."),
            BiText("Usually none.", "عادي."),
            BiText("Standard venipuncture.", "وریدي نمونه."),
            BiText("Spectrophotometry.", "لابراتوار تحلیل."),
            "AST: 10–40 U/L • ALT: 7–56 U/L • Total Bili: 0.1–1.2 mg/dL • Alb: 3.5–5.0 g/dL",
            BiText("AST/ALT rise in hepatitis; Alk Phos/Bili rise in obstruction.", "AST/ALT التهاب او بلي روبین بندښت ښیي."),
            BiText("Monitor during TB (RIPE) and hepatotoxic medications.", "د TB درملو پر مهال یې وڅارئ."), MedicalRefs.merck),

        LabTestEntry("lipids_tsh", LabGroup.BIOCHEMISTRY, BiText("Lipid Profile & TSH", "د وینې غوړ او تایرایډ"), "Cardio-Endocrine",
            BiText("Evaluates cardiovascular risk and thyroid function.", "د زړه خطر او د تایرایډ کار."),
            BiText("Serum.", "سیرم."),
            BiText("9–12 hr fast preferred for triglycerides.", "غوړو لپاره نهاري ښه دی."),
            BiText("Venipuncture.", "وریدي."),
            BiText("Enzymatic & immunoassay.", "انزایمي ټېسټ."),
            "Total Chol <200 • LDL <100 • HDL >40–50 mg/dL • TSH: 0.4–4.0 mIU/L",
            BiText("High TSH = primary hypothyroidism; Low TSH = hyperthyroidism.", "لوړ TSH: کمزوری تایرایډ."),
            BiText("Guides stroke/MI prevention.", "د سکتې مخنیوي لارښود."), MedicalRefs.nih),

        LabTestEntry("gram_afb", LabGroup.MICROBIOLOGY, BiText("Gram Stain & Acid-Fast (AFB)", "ګرام او AFB رنګول"), "Microbiology Smears",
            BiText("Rapid bedside bacterial shape/group and TB identification.", "د باکتریا او TB چټکه پېژندنه."),
            BiText("Sputum, CSF, wound swab, blood culture.", "بلغم، CSF او ټپ نمونه."),
            BiText("Collect before starting antibiotics if safe.", "که امکان ولري له انټي بیوتیک مخکې."),
            BiText("Aseptic sterile container.", "تعقیم لوښی."),
            BiText("Crystal violet/safranin (Gram); Ziehl-Neelsen (AFB).", "رنګول او میکروسکوپ."),
            "Normal sterile site: No organisms seen",
            BiText("Purple = Gram+, Pink/Red = Gram−; Red rods on blue = AFB+.", "ارغواني ګرام مثبت؛ ګلابي ګرام منفي؛ سره لښتې AFB."),
            BiText("Guides immediate empiric antibiotic selection.", "د لومړنۍ درملنې لارښود."), MedicalRefs.cdc),

        LabTestEntry("urinalysis", LabGroup.URINALYSIS, BiText("Complete Urinalysis", "د ادرار بشپړه معاینه"), "Physical / Chemical / Micro",
            BiText("Screens UTI, diabetes, kidney injury, preeclampsia, hydration.", "د انتان، شکر او پښتورګو ارزونه."),
            BiText("Clean-catch midstream urine.", "پاک منځنی ادرار."),
            BiText("Wash periurethral area first.", "لومړی ساحه پاکه کړئ."),
            BiText("Sterile cup; process within 1 hr or refrigerate.", "په ۱ ساعت کې معاینه کړئ."),
            BiText("Dipstick + spun sediment microscopy.", "پټۍ او میکروسکوپ."),
            "Straw yellow • pH 4.5–8 • Neg protein/glucose/ketone/nitrite/LE",
            BiText("Nitrites + Leukocyte esterase + WBCs strongly suggest UTI.", "نایټرایټ + WBC د انتان نښه ده."),
            BiText("Simple rapid diagnostic window into kidneys & metabolism.", "چټکه او مهمه معاینه."), MedicalRefs.nih),

        LabTestEntry("stool_exam", LabGroup.STOOL, BiText("Stool Exam (O&P / Occult Blood)", "د غایطه معاینه"), "Fecal Analysis",
            BiText("Detects parasites, ova, cysts, WBCs, and hidden GI bleeding.", "پرازیتونه، وینه او انتان مومي."),
            BiText("Fresh stool in clean dry container (no urine!).", "تازه غایطه (بې ادرارو!)."),
            BiText("Collect promptly before drying.", "له وچېدو مخکې."),
            BiText("Multiple samples increase parasite sensitivity.", "څو نمونې غوره دي."),
            BiText("Wet mount microscopy + FOBT card.", "میکروسکوپ او FOBT."),
            "Normal: Negative for RBCs, pus, parasites, occult blood",
            BiText("Blood/WBCs suggest invasive dysentery; positive FOBT needs GI workup.", "پټه وینه د هاضمې معاینې ته اړتیا لري."),
            BiText("Vital in pediatric diarrhea and unexplained anemia.", "د اسهال او کم خونۍ لپاره اړین دی."), MedicalRefs.cdc)
    )

    val equipment: List<EquipmentEntry> = listOf(
        EquipmentEntry("patient_monitor", BiText("Multiparameter Patient Monitor", "د ناروغ مانیتور"), "Bedside Monitor",
            BiText("Screen, ECG leads, SpO2 probe, NIBP cuff, Temp cable, alarm lights.", "سکرین، ECG سیمونه، SpO2، فشار کاف او زنګ."),
            BiText("Continuous bedside tracking of HR, ECG, SpO2, RR, NIBP, Temp.", "دوامداره حیاتي نښې څارنه."),
            BiText("Bioelectrical ECG sensing, optical plethysmography, oscillometric BP.", "برقي او نوري حسګرونه."),
            BiText("Apply clean leads, place SpO2 on warm digit, set patient-appropriate alarm limits.", "پاک لیډونه ولګوئ او سم الارمونه وټاکئ."),
            BiText("NEVER silence critical alarms permanently without assessing patient!", "خطرناک الارم بې له لیدو مه بندوئ!"),
            BiText("Loose lead artifacts, cold finger poor SpO2 trace.", "خراب لیډ یا یخه ګوته."),
            BiText("Wipe cables with approved disinfectant; inspect integrity daily.", "هر ورځ پاک او وګورئ."), MedicalRefs.merck),

        EquipmentEntry("stethoscope", BiText("Stethoscope", "سټیتوسکوپ"), "Acoustic Auscultation",
            BiText("Earpieces, binaural tubes, diaphragm (high-pitch), bell (low-pitch).", "غوږي، نلونه، ډیافراګم او بیل."),
            BiText("Auscultate heart, lungs, bowel sounds, and Korotkoff BP tones.", "د زړه، سږو، کولمو او فشار غږونه."),
            BiText("Acoustic amplification of internal body sounds.", "د داخلي غږونو لویول."),
            BiText("Orient earpieces slightly forward; use diaphragm for lungs/S1-S2.", "غوږي مخې ته کېږدئ."),
            BiText("Clean diaphragm with alcohol between EVERY patient!", "د هر ناروغ تر منځ پاک کړئ!"),
            BiText("Listening through thick clothing or cracked tubing.", "له جامو دپاسه اورېدل."),
            BiText("Store away from extreme heat/sun.", "له ګرمۍ وساتئ."), MedicalRefs.openStaxAnatomy),

        EquipmentEntry("bp_cuff", BiText("Sphygmomanometer", "د فشار اله"), "BP Monitor",
            BiText("Inflatable cuff, bladder, bulb, valve, aneroid/mercury-free dial.", "کاف، پمپ، والو او عقربه."),
            BiText("Non-invasive systolic & diastolic BP measurement.", "د فشار اندازه کول."),
            BiText("Occlusion of brachial artery followed by Korotkoff sound detection.", "د رګ بندول او غږ اورېدل."),
            BiText("Size bladder ~80% arm circumference; inflate 20–30 mmHg past pulse loss.", "سم کاف، له نبض ورکېدو ۲۰–۳۰ لوړ پمپ کړئ."),
            BiText("Avoid AV fistula/mastectomy/IV arms.", "په زیانمن لاس مه تړئ."),
            BiText("Rapid deflation (>3 mmHg/s) misreads systolic.", "چټک هوا ایستل غلط نتیجه ورکوي."),
            BiText("Calibrate annually.", "کلنۍ معیاري کول."), MedicalRefs.aha),

        EquipmentEntry("pulse_ox", BiText("Pulse Oximeter", "پلس اکسی میتر"), "SpO2 Sensor",
            BiText("Red/infrared LED emitter, photodetector, display.", "رڼا سرچینه، حسګر او سکرین."),
            BiText("Non-invasive arterial O2 saturation & pulse rate.", "د اکسیجن او نبض چټکه اندازه."),
            BiText("Light absorption ratio of oxyhemoglobin vs deoxyhemoglobin.", "د رڼا جذب توپیر."),
            BiText("Clip gently on warm, nail-polish-free finger.", "په ګرمه بې رنګه ګوته."),
            BiText("Note: Reads falsely normal in carbon monoxide poisoning!", "په CO زهریت کې درواغجن لوړ ښیي!"),
            BiText("Cold hands, dark nail polish, severe motion.", "یخ لاس یا نوکانو رنګ."),
            BiText("Disinfect sensor pad softly.", "په نرمۍ پاک کړئ."), MedicalRefs.who),

        EquipmentEntry("ecg_machine", BiText("12-Lead ECG Machine", "د ECG ماشین"), "Electrocardiograph",
            BiText("10 electrodes (4 limb + 6 chest), cables, thermal graph printer.", "۱۰ لیډونه، سیمونه او کاغذ."),
            BiText("Diagnoses arrhythmias, ischemia, MI, hypertrophy.", "د زړه بې نظمي او سکته."),
            BiText("Records electrical vector potentials across 12 standard angles.", "له ۱۲ زاویو برقي ثبت."),
            BiText("Prep skin, place V1–V6 precisely, ask patient to lie still.", "پوستکی پاک، V1-V6 دقیق ولګوئ."),
            BiText("Double-check limb lead colors (avoid reversal!).", "د رنګونو دقت وګورئ."),
            BiText("Muscle tremor or right/left arm reversal.", "لړزه یا غلط سیم."),
            BiText("Keep battery charged & paper stocked.", "بټرۍ چارج وساتئ."), MedicalRefs.aha),

        EquipmentEntry("defibrillator", BiText("Defibrillator / AED", "ډیفایبریلیټر / AED"), "Cardiac Resuscitation",
            BiText("Energy selector, shock pads, rhythm display, voice prompts (AED).", "انرژي ټاکونکی، پیډونه او سکرین."),
            BiText("Terminates lethal VF & pulseless VT rhythms.", "د VF او بې نبضه VT درول."),
            BiText("Brief high-energy shock depolarizes myocardium to reset SA node.", "د زړه برقي سیستم بیا پیلوي."),
            BiText("Apply pads firmly, analyze rhythm, shout 'CLEAR!' before shocking.", "له شاک مخکې لوړ ووایئ 'لرې شئ!'"),
            BiText("Ensure NO one touches patient/bed or oxygen mask during shock!", "هیڅوک ناروغ مه لمس کوئ!"),
            BiText("Shocking on wet chest or non-shockable asystole.", "لوند سینه یا غلط ریتم."),
            BiText("Daily readiness light check.", "هر ورځ چیک کړئ."), MedicalRefs.aha),

        EquipmentEntry("ventilator", BiText("Mechanical Ventilator", "وینټیلېټر"), "Life Support",
            BiText("Gas mixer, inspiratory/expiratory circuit, screen, humidification.", "نلونه، سکرین او رطوبت."),
            BiText("Supports or replaces breathing in acute respiratory failure.", "په سخت تنفسي ناکامۍ کې ساه ورکوي."),
            BiText("Delivers controlled pressure/volume breaths with PEEP.", "په کنټرول فشار هوا رسوي."),
            BiText("Used strictly by trained critical care clinicians.", "یوازې د متخصص لخوا."),
            BiText("Always keep manual bag-valve-mask (Ambu) beside bed!", "تل Ambu بیګ څنګ کې ولرئ!"),
            BiText("Circuit disconnection or high-pressure kink.", "د نل خلاصېدل یا تاوېدل."),
            BiText("Sterile filters & biomedical inspection.", "تعقیم فلټرونه."), MedicalRefs.merck),

        EquipmentEntry("infusion_pump", BiText("IV Infusion Pump", "انفیوژن پمپ"), "Smart Pump",
            BiText("Keypad, rate screen, peristaltic chamber, occlusion/air sensors.", "سکرین، کیپډ او حسګر."),
            BiText("Precise controlled mL/hr delivery of fluids & high-alert drugs.", "د مایعاتو دقیق کنټرول."),
            BiText("Motorized calibrated squeezing of IV tubing.", "د نل دقیق فشار."),
            BiText("Verify drug library concentration, rate, & volume-to-be-infused.", "دوز او سرعت دوه ځله وګورئ."),
            BiText("High-alert drugs require independent double-check.", "خطرناک درمل دوه کسه چک کړئ."),
            BiText("Air-in-line or unnoticed extravasation.", "نل کې هوا یا پړسوب."),
            BiText("Plug in continuously when idle.", "تل چارج ته ولګوئ."), MedicalRefs.merck),

        EquipmentEntry("glucometer", BiText("Glucometer", "د شکر اله"), "Capillary Glucose",
            BiText("Meter, test strips, sterile lancet device.", "ماشین، پټۍ او ستنه."),
            BiText("Rapid bedside blood glucose monitoring.", "د شکر چټک چک."),
            BiText("Electrochemical enzyme reaction on test strip.", "انزایمي غبرګون."),
            BiText("Wash finger, dry, prick side of fingertip, apply blood drop.", "د ګوتې اړخ څخه وینه واخلئ."),
            BiText("Single-use lancet ONLY — dispose in sharps bin.", "ستنه یو ځل استعمال!"),
            BiText("Expired strips or squeezing finger heavily (dilutes blood!).", "زوړ پټۍ یا سخت فشار."),
            BiText("Keep strip cap tightly closed.", "د پټیو سر کلک وتړئ."), MedicalRefs.nih),

        EquipmentEntry("nebulizer", BiText("Nebulizer", "نیبولایزر"), "Aerosol Therapy",
            BiText("Compressor, tubing, medication cup, mask/mouthpiece.", "پمپ، نل، پیاله او ماسک."),
            BiText("Converts liquid bronchodilator into fine breathable mist.", "درمل په بخار بدلوي."),
            BiText("High-flow compressed gas aerosolization.", "د هوا فشار په بخار."),
            BiText("Place patient upright; run until cup mists stop (~8–10 min).", "ناروغ ناست حالت، ۸–۱۰ دقیقې."),
            BiText("Clean cup & mask after every use to prevent bacterial growth.", "هر ځل پاک یې کړئ."),
            BiText("Slouching reduces deep lung deposition.", "ټیټ کښېناستل اغېز کموي."),
            BiText("Air-dry mask on clean towel.", "پاک وچ کړئ."), MedicalRefs.who)
    )

    val imaging: List<ImagingEntry> = listOf(
        ImagingEntry("xray", BiText("X-Ray (Radiography)", "اکسرې (X-Ray)"), "Radiography",
            BiText("Low-dose ionizing radiation passes through tissue (dense bone absorbs = white, air = black).", "هډوکي سپین او هوا توره ښکاره کوي."),
            BiText("Fractures, pneumonia, pneumothorax, TB screening, foreign bodies.", "ماتېدل، سینه بغل، TB او نیوموتوریکس."),
            BiText("2D overlap; poor soft-tissue detail vs CT/MRI.", "د نرمو نسجونو کم وضاحت."),
            BiText("ALARA radiation safety; shield & ask pregnancy status.", "د حمل پوښتنه وکړئ!"), MedicalRefs.merck),

        ImagingEntry("ultrasound", BiText("Ultrasound (Sonography)", "الټراساونډ"), "Diagnostic Sonography",
            BiText("High-frequency sound waves echo off tissues — ZERO radiation!", "د غږ څپو په واسطه — بې وړانګو!"),
            BiText("Pregnancy, gallbladder, kidneys, DVT, bedside FAST trauma scan.", "حمل، تریخی، پښتورګي او عاجله ارزونه."),
            BiText("Operator-dependent; blocked by bone and bowel gas.", "د هوا او هډوکو شاته نه ښیي."),
            BiText("Completely safe in pregnancy and children.", "په حمل او ماشومانو کې بشپړ خوندي."), MedicalRefs.merck),

        ImagingEntry("ct", BiText("CT Scan", "CT سکن"), "Computed Tomography",
            BiText("Rotating X-ray beam constructs detailed 3D cross-sectional slices.", "د ۳D دقیق پرې شوي انځورونه."),
            BiText("Acute stroke bleed rule-out, trauma, PE, appendicitis, tumor staging.", "سکته، صدمه، PE او تومورونه."),
            BiText("Higher radiation dose; IV contrast risk in renal failure/allergy.", "زیاتې وړانګې او کنټراسټ خطر."),
            BiText("Verify pregnancy & renal function before IV contrast.", "د کنټراسټ مخکې پښتورګي وګورئ."), MedicalRefs.merck),

        ImagingEntry("mri", BiText("MRI", "MRI"), "Magnetic Resonance Imaging",
            BiText("Strong magnetic field aligns hydrogen protons — ZERO ionizing radiation.", "مقناطیسي ساحه — بې وړانګو."),
            BiText("Brain, spinal cord, ligaments, soft-tissue tumors, joints.", "مغز، ملا تیر او نرم نسجونه."),
            BiText("Slow, loud, expensive; contraindicated with certain metal implants/pacemakers!", "گران او فلزي وسایلو سره خطرناک."),
            BiText("Strict ferromagnetic metal screening before entry!", "د ننوتلو مخکې هر فلز وګورئ!"), MedicalRefs.nih),

        ImagingEntry("echo", BiText("Echocardiography", "ایکوکارډیوګرافي"), "Cardiac Ultrasound",
            BiText("Real-time ultrasound + Doppler showing heart valves, walls, and ejection fraction.", "د زړه والونه، پمپ او وینې جریان."),
            BiText("Heart failure, valve disease, pericardial effusion, endocarditis.", "د زړه ضعف او والونه."),
            BiText("Limited acoustic window in severe COPD/obesity.", "ځینې وخت روښانه انځور سخت وي."),
            BiText("Zero radiation, bedside portable.", "بې وړانګو او خوندي."), MedicalRefs.aha),

        ImagingEntry("endoscopy", BiText("Endoscopy & Colonoscopy", "اندوسکوپي او کولونوسکوپي"), "GI Endoscopy",
            BiText("Flexible fiber-optic camera directly visualizes & biopsies GI mucosa.", "مستقیمه کمره د هاضمې لیدو او بایوپسي لپاره."),
            BiText("Peptic ulcers, GI bleeding, colorectal cancer screening, polyps.", "زخمونه، وینه بهیدنه او سرطان."),
            BiText("Invasive; requires fasting/bowel prep & sedation.", "نهاري او بې هوښۍ ته اړتیا لري."),
            BiText("Small bleeding/perforation risk — informed consent mandatory.", "رضایت لیک حتمي دی."), MedicalRefs.nih)
    )

    val dictionary: List<DictionaryEntry> = listOf(
        dict("d1", "Tachycardia", "ټاکیکارډیا (چټک زړه)", "tak-ih-KAR-dee-uh", "Cardiology", "زړه پوهنه", "Resting adult heart rate >100 beats per minute.", "په استراحت کې د زړه ضربان له ۱۰۰ زیات.", "Bradycardia, Arrhythmia"),
        dict("d2", "Bradycardia", "براډیکارډیا (ورو زړه)", "bray-dee-KAR-dee-uh", "Cardiology", "زړه پوهنه", "Resting adult heart rate <60 beats per minute.", "په استراحت کې د زړه ضربان له ۶۰ کم.", "Tachycardia, SA Node"),
        dict("d3", "Dyspnea", "ډیسپنیا (ساه لنډي)", "disp-NEE-uh", "Pulmonology", "سږو پوهنه", "Subjective sensation of difficult or labored breathing.", "د ساه اخیستلو ستونزه یا تنګښت.", "Tachypnea, Orthopnea"),
        dict("d4", "Hypoxia", "هایپوکسیا (د اکسیجن کمښت)", "hy-POK-see-uh", "Emergency", "عاجل طب", "Inadequate oxygen delivery to body tissues.", "د بدن نسجونو ته د اکسیجن کموالی.", "Cyanosis, SpO2"),
        dict("d5", "Cyanosis", "سایانوزس (شینوالی)", "sy-uh-NO-sis", "Clinical Sign", "کلینیکي نښه", "Bluish discoloration of lips/skin from deoxygenated blood.", "د شونډو یا پوستکي شینوالی.", "Hypoxia"),
        dict("d6", "Anemia", "کم خوني (انیمیا)", "uh-NEE-mee-uh", "Hematology", "وینه پوهنه", "Reduced hemoglobin concentration or RBC mass.", "د وینې هیموګلوبین کموالی.", "Pallor, Ferritin"),
        dict("d7", "Edema", "اډیما (پړسوب)", "eh-DEE-muh", "Pathology", "پاتولوژي", "Accumulation of excess fluid in interstitial tissues.", "په نسجونو کې د اضافي اوبو راټولېدل.", "Heart Failure, Nephrotic"),
        dict("d8", "Homeostasis", "هومیوسټیسس (داخلي توازن)", "ho-mee-o-STAY-sis", "Physiology", "فزیولوژي", "Maintenance of stable internal body environment.", "د بدن د داخلي چاپیریال توازن.", "Thermoregulation"),
        dict("d9", "Pathogenesis", "پاتوجینسیس", "path-o-JEN-uh-sis", "Pathology", "پاتولوژي", "Biological mechanism by which a disease develops.", "د ناروغۍ د رامنځته کېدو میکانیزم.", "Etiology"),
        dict("d10", "Etiology", "ایټیولوژي (اصلي لامل)", "ee-tee-OL-uh-jee", "Pathology", "پاتولوژي", "Underlying cause or origin of a disease.", "د ناروغۍ اصلي لامل.", "Risk Factor"),
        dict("d11", "Prognosis", "پروګنوزس (راتلونکی اټکل)", "prog-NO-sis", "Clinical", "کلینیکي", "Expected course and outcome of a disease.", "د ناروغۍ احتمالي پایله.", "Diagnosis"),
        dict("d12", "Melena", "میلینا (تور غایطه)", "muh-LEE-nuh", "GI", "هاضمه", "Black, tarry stool indicating upper GI bleeding.", "تور رنګه غایطه مواد (د معدې وینه).", "Hematemesis"),
        dict("d13", "Hemoptysis", "هیموپټیسس (وینې بلغم)", "hee-MOP-tih-sis", "Pulmonology", "سږو پوهنه", "Coughing up blood from respiratory tract.", "د ټوخي سره وینه راوتل.", "TB, PE"),
        dict("d14", "Oliguria", "اولګیوریا (کم ادرار)", "ol-ih-GYOOR-ee-uh", "Nephrology", "پښتورګي", "Low urine output (<400 mL/day or <0.5 mL/kg/hr).", "د ادرار ډېر کموالی.", "AKI, Anuria"),
        dict("d15", "Asepsis", "ایسیپسس (تعقیموالی)", "ay-SEP-sis", "Nursing", "نرسنګ", "Freedom from disease-causing microorganisms.", "له میکروبونو پاک حالت.", "Sterilization"),
        dict("d16", "Ischemia", "اسکیمیا (کم وینې رسونه)", "iss-KEE-mee-uh", "Cardiology", "زړه پوهنه", "Insufficient blood flow causing tissue oxygen deficit.", "غړو ته د وینې کم رسېدل.", "Infarction, Necrosis"),
        dict("d17", "Necrosis", "نیکروز (حجروي مړینه)", "neh-KRO-sis", "Pathology", "پاتولوژي", "Irreversible death of cells or tissue.", "د حجرو یا نسج تلپاتې مړینه.", "Apoptosis"),
        dict("d18", "Anaphylaxis", "انافیلکسس (شدید حساسیت)", "an-uh-fuh-LAK-sis", "Emergency", "عاجل طب", "Rapid life-threatening systemic allergic reaction.", "ناڅاپي وژونکی حساسیت.", "Epinephrine"),
        dict("d19", "Jaundice", "ژیړی (ایکټرس)", "JAWN-dis", "Hepatology", "ځیګر پوهنه", "Yellowing of skin/sclera from elevated bilirubin.", "د سترګو او پوستکي ژیړوالی.", "Bilirubin, Hepatitis"),
        dict("d20", "Sepsis", "سیپسیس", "SEP-sis", "Infectious", "ساري", "Life-threatening organ dysfunction from dysregulated infection response.", "د انتان له امله خطرناکه عضوي ناکامي.", "qSOFA, Shock"),
        dict("d21", "Syncope", "سنکوپ (بې هوشي)", "SING-ko-pee", "Neurology", "عصبي", "Transient loss of consciousness due to reduced brain blood flow.", "د وینې کمښت له امله لنډمهاله بې هوشي.", "Orthostatic"),
        dict("d22", "Auscultation", "اوسکلټیشن (غږ اورېدل)", "aws-kul-TAY-shun", "Nursing", "نرسنګ", "Listening to internal sounds with a stethoscope.", "د سټیتوسکوپ په واسطه اورېدل.", "Palpation"),
        dict("d23", "Pyrexia", "تبه (پایریکسیا)", "py-REK-see-uh", "General", "عمومي", "Elevated core body temperature (>38.0°C).", "د بدن د تودوخې لوړوالی.", "Febrile"),
        dict("d24", "Orthopnea", "اورتوپنییا", "or-THOP-nee-uh", "Cardiology", "زړه پوهنه", "Shortness of breath when lying flat, relieved by sitting up.", "د ملاستې پر مهال ساه لنډي.", "Heart Failure")
    )

    private fun dict(id: String, en: String, ps: String, pron: String, catEn: String, catPs: String, defEn: String, defPs: String, rel: String) =
        DictionaryEntry(id, en, ps, pron, BiText(catEn, catPs), BiText(defEn, defPs), rel)
}
