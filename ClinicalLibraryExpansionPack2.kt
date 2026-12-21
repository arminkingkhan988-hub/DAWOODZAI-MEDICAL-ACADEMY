package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DrugCategory
import com.example.data.model.DrugEntry
import com.example.data.model.LabGroup
import com.example.data.model.LabTestEntry
import com.example.data.model.NursingSkillEntry

/**
 * Phase 5 Clinical Library Expansion Pack 2:
 * +8 Essential WHO Pharmacology Medications (26 -> 34; zero invented doses!)
 * +6 Detailed Bilingual Nursing Procedures (14 -> 20)
 * +8 Laboratory Medicine Panels (16 -> 24; explicit lab/method/age/sex variability notice)
 */
object ClinicalLibraryExpansionPack2 {

    val extraDrugs: List<DrugEntry> = listOf(
        dr(
            "doxycycline", DrugCategory.ANTIBIOTIC, "Doxycycline", "Vibramycin",
            "Tetracycline antibiotic", "ټیټراسایکلین انټي بیوتیک",
            "Inhibits 30S ribosomal subunit blocking bacterial protein synthesis.", "د باکتریا ۳۰S رایبوزوم بندوي او پروټین جوړول دروي.",
            "Rickettsial fevers (RMSF), Lyme, brucellosis, chlamydia, cholera adjunct, malaria prophylaxis.", "راکي ماونټین تبه، لایم، بروسلوزس، کلامیډیا او ملاریا وقایه.",
            "Severe allergy; caution in pregnancy and young children (RMSF exception!).", "سخت حساسیت؛ امیندوارۍ کې احتیاط (RMSF استثنا ده!).",
            "Photosensitivity, GI upset, esophageal irritation.", "لمر حساسیت، زړه بدوالی او د مرۍ سوځېدل.",
            "Esophageal ulceration, benign intracranial hypertension, tooth discoloration (chronic young kids).", "د مرۍ زخم، دماغي فشار او غاښ رنګ بدلون.",
            "Chelated by calcium, iron, antacids, milk — separate by 2+ hours!", "کلسیم، اوسپنه او شیدې یې جذب کموي — ۲ ساعته فاصله وساتئ!",
            "Oral (PO) / IV.", "د خولې یا رګ له لارې.",
            "Population-specific per WHO/CDC/BNF — NEVER invent doses; confirm indication & weight.", "دوز د ناروغۍ او عمر له مخې دی؛ له WHO/CDC/BNF تایید کړئ.",
            "Adults: take with full glass of water & stay upright 30 min.", "لویان: په پوره اوبو وخورئ او تر ۳۰ دقیقو مه پريوځئ.",
            "Children: CDC approves short course for suspected RMSF/anthrax.", "ماشومان: یوازې د متخصص په لارښوونه (لکه RMSF).",
            "Generally avoided in pregnancy unless life-threatening rickettsial risk.", "په امیندوارۍ کې معمولا نه ورکول کېږي مګر سخت بیړني حالت کې.",
            "Counsel on sunscreen/shade and upright posture after every dose.", "د لمر کریم او ناست حالت سپارښتنه وکړئ.",
            "Finish complete course and avoid lying down right after swallowing.", "ټول کورس بشپړ وخورئ او سمدلاسه مه پريوځئ."
        ),
        dr(
            "ciprofloxacin", DrugCategory.ANTIBIOTIC, "Ciprofloxacin", "Cipro",
            "Fluoroquinolone antibiotic", "فلوروکوینولون انټي بیوتیک",
            "Inhibits bacterial DNA gyrase and topoisomerase IV halting DNA replication.", "د باکتریا DNA انزایمونه بندوي او تکثر یې دروي.",
            "Complicated UTI/pyelonephritis, severe bacterial GI infection, anthrax exposure, Pseudomonas.", "پېچلی UTI، سخت باکتریایي اسهال، انتراکس او سوډوموناس.",
            "Prior tendon rupture/fluoroquinolone allergy; caution in pregnancy, children, myasthenia gravis.", "د وتر شلېدل، حساسیت، امیندواري او مایسټینیا ګراویس.",
            "Nausea, diarrhea, dizziness, mild rash.", "زړه بدوالی، اسهال او سر چکر.",
            "Tendonitis/Achilles rupture, QT prolongation, C. difficile colitis, aortic aneurysm warning.", "د وتر شلېدل، QT اوږدوالی او کولمو انتان.",
            "Antacids/iron/zinc drop absorption; raises theophylline & warfarin/INR.", "اوسپنه/انټي اسید جذب کموي؛ وارفارین سره احتیاط.",
            "Oral (PO) / IV.", "د خولې یا رګ له لارې.",
            "Indication/renal-dependent per BNF/WHO — adjust in CKD; verify prescribing reference.", "د پښتورګو دندې له مخې له BNF/WHO تایید کړئ.",
            "Adults: avoid routine use for simple uncomplicated cystitis (resistance!).", "لویان: ساده UTI کې له بې ځایه کارولو ډډه.",
            "Children: reserved for specific severe indications under specialist care.", "ماشومان: یوازې ځانګړو سختو حالاتو کې.",
            "Avoid during pregnancy unless no safer effective option.", "په امیندوارۍ کې تر ممکنه حده ډډه.",
            "Stop immediately if tendon/heel pain, numbness, or palpitations occur.", "که د پښې د شاتني وتر درد وي سمدلاسه بند کړئ.",
            "Stay hydrated and protect skin from direct strong sunlight.", "ډېرې اوبه وڅښئ او له تېز لمر ډډه وکړئ."
        ),
        dr(
            "heparin_ufh", DrugCategory.EMERGENCY, "Heparin (Unfractionated)", "UFH",
            "Parenteral anticoagulant", "رګي وینه رقیقوونکی",
            "Potentiates antithrombin III to rapidly inactivate factors IIa (thrombin) and Xa.", "انټي ترومبین III فعالوي او د وینې لخته کېدل ژر بندوي.",
            "DVT/PE, acute coronary syndrome, atrial fibrillation bridge, dialysis circuits.", "DVT/PE، د زړه سکته، AFib او ډایلیسز.",
            "Active major bleeding, severe thrombocytopenia, history of HIT!", "فعاله خونریزي، ټیټ پلاټلیټ او د HIT سابقه!",
            "Minor bruising at injection site.", "د ستنې ځای شینوالی.",
            "Major hemorrhage, Heparin-Induced Thrombocytopenia (HIT — check platelets!), hyperkalemia.", "شدیده خونریزي، HIT (پلاټلیټ چک کړئ!) او لوړ پوتاشیم.",
            "Additive bleeding with NSAIDs, aspirin, warfarin, DOACs.", "له اسپرین او NSAID سره د وینې خطر زیاتوي.",
            "IV infusion / Subcutaneous (SC).", "رګي یا د پوستکي لاندې.",
            "HIGH-ALERT weight/aPTT-protocol medication! Verify institutional protocol & double-check.", "ډېر حساس درمل! دوز د وزن/aPTT له مخې د دوه نرسانو په تایید!",
            "Adults: requires serial aPTT or anti-Xa plus baseline/periodic platelets.", "لویان: aPTT او پلاټلیټ پرله پسې وڅارئ.",
            "Pediatrics: strictly specialist pediatric hematology protocol.", "ماشومان: یوازې د متخصص پروتوکول.",
            "Does NOT cross placenta (safe obstetric choice when monitored).", "پلاسینټا نه تېروي (په څارنې سره خوندي).",
            "Keep protamine sulfate antidote available; monitor gums/urine/stool/neuro.", "د پروتامین ضد درمل نږدې وساتئ؛ وینه بهیدنه وڅارئ.",
            "Report unusual bruising, black stools, pink urine, or sudden headache.", "تور غایطه، سور ادرار یا ناڅاپه سر درد ژر وښایئ."
        ),
        dr(
            "digoxin", DrugCategory.CARDIO, "Digoxin", "Lanoxin",
            "Cardiac glycoside", "د زړه ګلایکوزایډ",
            "Inhibits Na+/K+ ATPase raising intracellular Ca2+ (contractility) and slows AV node via vagal tone.", "د زړه د پمپ قوت زیاتوي او AV نوډ ورو کوي.",
            "Rate control in atrial fibrillation; symptom relief in refractory HFrEF.", "د AFib ضربان کنټرول او د زړه ناکامۍ نښې کمول.",
            "Ventricular fibrillation, severe bradycardia, heart block, HOCM.", "VFib، ډېر ورو نبض او د زړه بلاک.",
            "Nausea, anorexia, mild fatigue.", "زړه بدوالی، بې اشتهایي او ستړیا.",
            "Toxicity (narrow index!): yellow-green vision halos, arrhythmias, hyperkalemia (acute).", "مسمومیت: ژیړ-شین لید، خطرناکه بې نظمي او لوړ پوتاشیم!",
            "Hypokalemia (furosemide!), amiodarone, verapamil, quinidine raise toxicity markedly!", "ټیټ پوتاشیم او امیوډارون یې مسمومیت ډېروي!",
            "Oral (PO) / IV.", "د خولې یا رګ له لارې.",
            "Narrow therapeutic index! Verify renal function, K+, and BNF/cardiology reference.", "تنګ خوندیتوب حد! پښتورګي، پوتاشیم او BNF وګورئ.",
            "Adults: count FULL 1-minute apical pulse before EVERY dose!", "لویان: له هر دوز مخکې پوره ۱ دقیقه د زړه نبض وشمېرئ!",
            "Pediatrics: high precision mg/kg/mcg dosing — double check calculations!", "ماشومان: خورا دقیق حساب او دوه ځله تایید!",
            "Used cautiously when maternal cardiac benefit outweighs risk.", "یوازې د ډاکټر په نږدې څارنه.",
            "Hold dose & call MD if apical pulse <60/min (adults) or visual halos appear.", "که نبض تر ۶۰ کم وي درمل مه ورکوئ او ډاکټر خبر کړئ.",
            "Never double missed doses; report nausea or yellow-tinted vision immediately.", "له منظم نبض څارنې پرته یې مه اخلئ."
        ),
        dr(
            "prednisolone", DrugCategory.RESP, "Prednisolone / Prednisone", "Prelone / Deltasone",
            "Systemic corticosteroid", "سټیرایډ (التهاب ضد)",
            "Binds glucocorticoid receptors suppressing inflammatory gene transcription and cytokines.", "د التهاب او معافیت غبرګون کموي.",
            "Asthma/COPD flares, autoimmune diseases, nephrotic syndrome, allergic reactions, IBD.", "د اسما/COPD حمله، معافیتي ناروغۍ او نفروټیک سندروم.",
            "Untreated systemic fungal infection; caution in TB, diabetes, active ulcer, live vaccines!", "فنجي انتان؛ په TB، شکر، زخم او ژوندیو واکسینونو کې سخت احتیاط!",
            "Increased appetite, insomnia, mood change, mild fluid retention.", "زیاته لوږه، بې خوبي، مزاج بدلون او لږ پړسوب.",
            "Hyperglycemia, GI bleed, osteoporosis, adrenal suppression, opportunistic infections (TB/Strongyloides!).", "لوړ شکر، د معدې زخم، هډوکو نري کېدل او TB/انتان خطر!",
            "NSAIDs increase GI bleed; lowers vaccine response; interacts with warfarin/diabetes meds.", "له NSAID سره د معدې خونریزي خطر ډېرېږي.",
            "Oral (PO) / IV equivalent.", "د خولې له لارې (یا IV).",
            "Indication/duration-specific per WHO/BNF — taper gradually after prolonged use!", "له اوږدې کارونې وروسته یې ورو ورو کم کړئ (WHO/BNF).",
            "Adults: take with food in the MORNING to mimic natural cortisol rhythm.", "لویان: سهار له خوړو سره وخورئ.",
            "Children: monitor growth curve closely during chronic therapy.", "ماشومان: د ودې او قد منظمه څارنه.",
            "Lowest effective dose when indicated; monitor gestational glucose.", "په حمل کې کمه اړینه کچه او شکر چک.",
            "Monitor blood glucose, BP, weight, stomach pain, and latent infection signs.", "شکر، فشار، وزن او د انتان نښې وڅارئ.",
            "NEVER stop long-term steroids suddenly — adrenal crisis risk!", "اوږدمهاله سټیرایډ ناڅاپه مه پرېږدئ!"
        ),
        dr(
            "naloxone", DrugCategory.EMERGENCY, "Naloxone", "Narcan",
            "Opioid receptor antagonist", "د اپیویډ ضد (انټي ډوټ)",
            "Competitively displaces opioids from mu-receptors rapidly reversing respiratory depression.", "له دماغ څخه مخدره/اپیویډونه لرې کوي او ساه بېرته راولي.",
            "Suspected acute opioid overdose with slow/absent breathing or unresponsiveness.", "د اپیویډ ډېر دوز له امله د ساه بندېدل یا بې هوشي.",
            "Known hypersensitivity (never withhold in life-threatening overdose!).", "په ژوند ګواښونکي حالت کې هیڅکله مه ځنډوئ!",
            "Transient agitation, nausea, sweating.", "نارامي، زړه بدوالی او خولې.",
            "Acute opioid withdrawal (vomiting, tachycardia, pulmonary edema rarely) — re-sedation risk!", "سخت وتل نښې او بیا خوبولې کېدو خطر!",
            "Reverses analgesia of all mu-agonist opioids.", "د ټولو اپیویډ درد ضد درملو اغېز ختموي.",
            "Intranasal (IN), IM, IV.", "پوزې سپرې، عضلې یا رګي.",
            "Emergency reversal per WHO/AHA overdose guideline — verify concentration & repeat need!", "د WHO/AHA بیړني پروتوکول له مخې؛ بیا دوز ته چمتو اوسئ!",
            "Adults: short half-life — opioid may outlast naloxone causing RE-OVERDOSE!", "لویان: اغېز یې لنډ دی؛ ناروغ ممکن بېرته بې هوشه شي!",
            "Pediatrics/neonates: specialized weight-based resuscitation dosing only.", "ماشومان: یوازې دقیق وزن پروتوکول.",
            "Use immediately if mother has life-threatening respiratory arrest.", "په بیړني ساه درېدو کې فوري وکاروئ.",
            "Support airway/BVM rescue breaths FIRST; observe patient continuously post-reversal!", "لومړی ساه ملاتړ او له راویښېدو وروسته نږدې څارنه!",
            "Always call emergency services even after someone wakes up from naloxone.", "حتا د راویښېدو وروسته هم بیړنی روغتون ته انتقال کړئ."
        ),
        dr(
            "potassium_chloride", DrugCategory.EMERGENCY, "Potassium Chloride (KCl)", "K-Dur / IV KCl",
            "Essential electrolyte replacement", "مهم الکترولیت (پوتاشیم)",
            "Restores intracellular potassium needed for cardiac, skeletal, and smooth muscle excitability.", "د زړه او عضلو عادي برقي فعالیت لپاره پوتاشیم پوره کوي.",
            "Hypokalemia (diarrhea, diuretics, DKA recovery, vomiting).", "ټیټ پوتاشیم (اسهال، ادرار راوړونکي، DKA او کانګې).",
            "Hyperkalemia, anuria/severe untreated renal failure!", "لوړ پوتاشیم یا د ادرار بندوالی!",
            "GI upset (PO), burning vein irritation (IV).", "معدې درد (خوله) یا رګ سوځېدل (IV).",
            "Lethal hyperkalemic cardiac arrest if infused fast or undiluted!", "خطرناک! که IV چټک یا غیر محلول ورکړل شي زړه دروي!",
            "ACEi, ARBs, spironolactone, NSAIDs increase hyperkalemia risk.", "له ACEi او سپايرونولاکټون سره پوتاشیم ډېر پورته ځي.",
            "Oral (PO) / Diluted IV infusion ONLY.", "د خولې یا یوازې نرم محلول IV.",
            "CRITICAL HIGH-ALERT! NEVER give IV push/bolus! Always confirm urine output & follow hospital protocol.", "ډېر خطرناک! هیڅکله مستقیم IV push مه ورکوئ! تل ادرار چک کړئ!",
            "Adults: oral route safest whenever gut works; IV requires pump + ECG monitoring.", "لویان: که خوله کار کوي PO غوره ده؛ IV پمپ او ECG غواړي.",
            "Pediatrics: pharmacy-prepared diluted infusion only — double independent check!", "ماشومان: یوازې درملتون چمتو محلول او دوه ځله تایید!",
            "Monitor serum K+ closely during pregnancy hyperemesis.", "په حمل کې سیرم پوتاشیم وڅارئ.",
            "Verify renal function/urine output, pump rate, IV site patency, repeat K+ labs.", "ادرار، پمپ سرعت، د رګ ځای او بیا K+ چک کړئ.",
            "Take oral potassium with plenty of water and food; never crush extended-release.", "ګولۍ له ډېرو اوبو او خوړو سره وخورئ."
        ),
        dr(
            "oxytocin", DrugCategory.EMERGENCY, "Oxytocin", "Pitocin",
            "Uterotonic peptide hormone", "د رحم ټولولو هورمون",
            "Binds uterine oxytocin receptors stimulating rhythmic smooth-muscle contractions.", "د رحم عضلې ټولوي او له زېږون وروسته وینه دروي.",
            "First-line prevention/treatment of postpartum hemorrhage (PPH); monitored labor induction.", "د زېږون وروسته وینې بهیدنې مخنیوی/درملنه (WHO لومړی انتخاب).",
            "Cephalopelvic disproportion, transverse lie, prior classical C-section, fetal distress (induction).", "تنګه حوصله، د ماشوم غلط وضعیت او پخوانی سخت عملیات.",
            "Nausea, cramping.", "د نس کلکوالی او زړه بدوالی.",
            "Uterine tachysystole/rupture (induction!), water intoxication/hyponatremia (high prolonged IV).", "د رحم څیرې کېدل (په درد ورکولو کې!) او ټیټ سوډیم.",
            "Additive hypotension with spinal anesthesia if fast IV bolus.", "چټک IV د فشار د غورځېدو خطر لري.",
            "IM / Controlled IV infusion.", "عضلي یا کنټرول شوی IV.",
            "High-alert obstetric drug per WHO PPH guidelines — verify exact storage (cold chain!) & protocol.", "د WHO PPH لارښود له مخې؛ یخچالي ساتنه چک کړئ!",
            "Adults: active management of 3rd stage of labor; monitor fundus & bleeding.", "لویان: د زېږون درېيم پړاو کې د رحم سختوالی وڅارئ.",
            "Not applicable to pediatric dosing (maternal medication).", "د ماشومانو درمل نه دي.",
            "Induction ONLY with continuous fetal heart & contraction monitoring!", "د درد لپاره یوازې د ماشوم زړه دوامداره څارنه سره!",
            "Check BP, uterine tone, lochia volume, and fetal heart tracing closely.", "فشار، رحم کلکوالی او وینه اندازه وڅارئ.",
            "Never self-administer or obtain outside supervised hospital care.", "یوازې په مجهز روغتون کې کارول کېږي."
        )
    )

    val extraNursing: List<NursingSkillEntry> = listOf(
        ns(
            "high_flow_oxygen", true, "Non-Rebreather & High-Flow O2 Escalation", "نان-ریبرېدر او لوړ جریان اکسیجن",
            "Administering supplemental oxygen via calibrated device to correct hypoxemia.", "د اکسیجن کمښت سمولو لپاره په مناسب وسیله اکسیجن ورکول.",
            "Maintain target SpO2 (typically 94–98% or 88–92% in chronic CO2-retaining COPD).", "مناسب اکسیجن کچه ساتل (معمولا ۹۴–۹۸٪، په COPD کې ۸۸–۹۲٪).",
            "Wall/cylinder O2, flowmeter, humidifier, nasal cannula/simple mask/NRB, pulse oximeter, signage.", "اکسیجن سرچینه، میټر، نل/ماسک، پلس اکسیمیتر او خبرداري تخته.",
            "Explain mask/cannula comfort; assess dyspnea, alertness, and target SpO2.", "ناروغ ته ډاډ ورکړئ او اوسنی اکسیجن وګورئ.",
            "Hand hygiene; inspect regulator/tubing integrity and confirm fire-safety zone.", "لاسونه ومینځئ او له اور څخه د فاصلې ډاډ ترلاسه کړئ.",
            listOf(
                BiText("1. Check order/target SpO2 and select appropriate device (cannula → NRB → BVM).", "۱. ټاکلی SpO2 وګورئ او سمه وسیله وټاکئ."),
                BiText("2. Set flowmeter carefully; ensure NRB reservoir bag inflates before placing.", "۲. جریان تنظیم کړئ؛ د NRB کڅوړه مخکې له اېښودو ډکه کړئ."),
                BiText("3. Fit gently over nose/mouth without pressure injury to ears or bridge.", "۳. پر پوزه او غوږونو نرمه وتړئ."),
                BiText("4. Reassess SpO2, RR, work of breathing, and consciousness within 5 minutes.", "۴. په ۵ دقیقو کې SpO2 او د ساه سرعت بیا وګورئ."),
                BiText("5. Escalate urgently if SpO2 falls or patient becomes drowsy/confused.", "۵. که اکسیجن ښکته یا خوبولي کېږي سمدلاسه ډاکټر خبر کړئ.")
            ),
            "SUPERVISED/PROTOCOL SKILL. Fire hazard: NO open flames, smoking, or oil near O2!", "اور خطر: اکسیجن ته نږدې سګرټ، لمبه یا تیل منع دي!",
            "Leaving NRB mask at low flow (causes CO2 rebreathing!) or over-oxygenating COPD.", "په کم جریان NRB کارول یا COPD ته ډېر اکسیجن.",
            "Dry mucosa, nasal/ear pressure ulcers, CO2 narcosis (COPD), oxygen toxicity.", "د پوزې وچوالی، فشار زخم او په COPD کې CO2 لوړېدل.",
            "Check skin behind ears q4h, secure cylinders upright, track weaning trends.", "هر ۴ ساعته غوږونه وګورئ او سلینډر ولاړ وتړئ.",
            "Device, flow L/min, pre/post SpO2, RR, work of breathing, escalation actions.", "وسیله، جریان، مخکې/وروسته SpO2 او د ساه حالت.",
            "What is the usual target SpO2 range for a chronic CO2-retaining COPD patient?", "په مزمن COPD کې معمول د SpO2 هدف څومره دی؟",
            "88–92% (to prevent suppressing hypoxic drive / worsening hypercapnia).", "۸۸–۹۲٪."
        ),
        ns(
            "blood_glucose_check", false, "Capillary Blood Glucose Monitoring", "د ګوتې څخه د وینې شکر چک",
            "Point-of-care measurement of capillary glucose using a validated glucometer.", "د ګلوکومیټر په واسطه د وینې شکر چټک معلومول.",
            "Detect dangerous hypoglycemia (<70 mg/dL) or hyperglycemia/DKA promptly.", "ټیټ شکر (<۷۰) یا لوړ شکر/DKA ژر موندل.",
            "Glucometer (QA checked), unexpired strips, sterile lancet, gloves, gauze, sharps box.", "ګلوکومیټر، روغې پټې، پاکه ستنه، دستکشې او شارپس بکس.",
            "Ask patient to wash & dry hands with warm water (soap removes fruit/sugar residue!).", "ناروغ دې لاسونه ومینځي او وچ کړي (خواږه پاتې نشي!).",
            "Hand hygiene, don non-sterile gloves, check strip expiration & control code.", "لاسونه ومینځئ، دستکشې واغوندئ او د پټو نېټه وګورئ.",
            listOf(
                BiText("1. Clean/dry side of middle or ring fingertip (avoid center pad — more painful!).", "۱. د منځنۍ یا څلورمې ګوتې څنګ پاک/وچ کړئ."),
                BiText("2. Lance gently; wipe away FIRST drop if contaminated, draw second drop onto strip.", "۲. ورو سوری کړئ او دویمه څاڅکې پټې ته واچوئ."),
                BiText("3. Apply gentle gauze pressure and dispose lancet straight into sharps box.", "۳. ستنه سمدلاسه شارپس بکس ته وغورځوئ."),
                BiText("4. Read result: act IMMEDIATELY for <70 mg/dL or >250–300 mg/dL with ketones.", "۴. پایله ولولئ؛ تر ۷۰ کم یا تر ۲۵۰ ډېر ژر اقدام!")
            ),
            "Dispose sharps safely; NEVER share lancets! Beware poor perfusion/shock errors.", "ستنه مه شریکوئ! په شاک کې وینې جریان کم پایله بدلولی شي.",
            "Testing wet alcohol finger (dilutes/stings) or dirty sugar-coated fingertip.", "په لمده یا خوږې لګېدلې ګوتې ټېسټ کول.",
            "Minor bruising, false highs from unwashed food residue, infection if reused.", "ناسمه پایله یا انتان که ستنه بیا وکارول شي.",
            "Rotate finger sites, follow Rule of 15 for conscious hypoglycemia, notify MD for extremes.", "د ګوتې ځای بدلوئ؛ په ټیټ شکر کې سمدلاسه عمل!",
            "Timestamp, exact value (mg/dL or mmol/L), symptoms, food/insulin timing, action taken.", "وخت، اندازه، نښې او شوی اقدام.",
            "Which part of the fingertip should be pricked for capillary glucose?", "د شکر چک لپاره د ګوتې کوم ځای سوری کېږي؟",
            "The lateral side of the fingertip (less painful and preserves tip sensation)." , "د ګوتې څنګ (کم درد لري)."
        ),
        ns(
            "wound_dressing", true, "Aseptic Wound Care & Dressing", "د ټپ پاکول او تعقیم پانسمان",
            "Sterile/aseptic cleansing, assessment, and protective covering of acute or chronic wounds.", "د ټپ پاکول، ارزونه او په پاکو وسایلو پوښل.",
            "Promote moist healing, protect from microbes, absorb exudate, detect early infection.", "رغېدل اسانول، له انتان ساتل او بدلونونه ژر لیدل.",
            "Sterile dressing pack, 0.9% NS, clean/sterile gloves, forceps, non-adherent gauze, tape, biohazard bag.", "تعقیم پک، نارمل سالاین، دستکشې، ګاز او د کثافاتو کڅوړه.",
            "Assess pain & pre-medicate 30 min prior if needed; ensure privacy & comfort.", "درد وګورئ او که اړتیا وي د درد درمل مخکې ورکړئ.",
            "Hand hygiene; clean trolley surface; open sterile pack maintaining strict no-touch field.", "لاسونه ومینځئ او پاک میدان وساتئ.",
            listOf(
                BiText("1. Remove old dressing gently with clean gloves; discard in biohazard bag.", "۱. زوړ پانسمان ورو وباسئ او کثافاتو کڅوړې ته یې وغورځوئ."),
                BiText("2. Re-perform hand hygiene and put on sterile gloves.", "۲. لاسونه بیا ومینځئ او تعقیم دستکشې واغوندئ."),
                BiText("3. Assess wound bed, size, odor, erythema, swelling, or pus (infection signs!).", "۳. د ټپ رنګ، اندازه، بوی، سوروالی او چرک وګورئ."),
                BiText("4. Irrigate gently with warm 0.9% NS from CLEANEST → dirtiest area.", "۴. په تود سالاین له پاک ځای نه چټل خوا ته ووینځئ."),
                BiText("5. Pat periwound dry, apply ordered dressing, secure comfortably without constriction.", "۵. شاوخوا وچ کړئ، نوی پانسمان ولګوئ او وتړئ.")
            ),
            "SUPERVISION for deep surgical/dehiscence/necrotic wounds. Never use harsh peroxide inside healing beds!", "د ژورو/جراحي ټپونو لپاره څارنه! په رغېدونکي ټپ کې تېز کیمیاوي مه اچوئ.",
            "Wiping dirty-to-clean or pulling dried adherent gauze off forcibly.", "له چټل نه پاک خوا ته مینځل یا وچ ګاز په زور ایستل.",
            "Secondary infection, delayed healing, bleeding, macerated surrounding skin.", "انتان، وینه بهیدنه او د شاوخوا پوستکي خرابېدل.",
            "Report spreading warmth/redness, fever, foul pus, or wound opening (dehiscence).", "تبه، چرک، سوروالی یا د ټپ خلاصېدل ژر وښایئ.",
            "Location, size (cm), tissue type, exudate color/odor, surrounding skin, dressing used, pain score.", "ځای، اندازه، چرک/رنګ، پانسمان او درد کچه.",
            "In what direction should a wound always be cleaned?", "ټپ تل کومې خوا ته باید ومینځل شي؟",
            "From the cleanest area (inside/incision) outward toward the dirtiest area.", "له پاکې برخې څخه بهر چټلې برخې ته."
        ),
        ns(
            "oral_suctioning", true, "Oropharyngeal / Airway Suctioning", "د هوا لارې پاکول (سکشن)",
            "Using gentle controlled negative pressure to clear obstructing secretions from airway.", "د سکشن ماشین په واسطه له خولې/ستوني بلغم او مایعات ایستل.",
            "Restore airway patency, prevent aspiration, improve oxygenation when patient cannot cough.", "د هوا لاره خلاصول او سږو ته د مایعاتو مخنیوی.",
            "Working wall/portable suction, Yankauer tip/catheter, sterile water/NS, O2, gloves, eye shield.", "سکشن ماشین، یانکاور نل، پاکې اوبه، اکسیجن، دستکشې او عینکې.",
            "Check SpO2 & pre-oxygenate if hypoxic; position HOB 30–45° (or lateral if unconscious).", "SpO2 چک او که اړتیا وي مخکې اکسیجن ورکړئ.",
            "Hand hygiene, PPE (mask + eye protection — splash risk!), test suction gauge.", "لاسونه، ماسک او عینکې واغوندئ؛ ماشین وازمایئ.",
            listOf(
                BiText("1. Set safe pressure (adults ~100–120 mmHg; lower for infants/children).", "۱. خوندي فشار تنظیم کړئ (په ماشومانو کې کم!)."),
                BiText("2. Insert tip gently WITHOUT suctioning on the way in.", "۲. نل ورو ننباسئ؛ د ننوتلو پر مهال سکشن مه چلوئ."),
                BiText("3. Apply intermittent suction ONLY while withdrawing (MAX 10–15 seconds!).", "۳. یوازې د راایستلو پر مهال (اعظمي ۱۰–۱۵ ثانیې!) سکشن چلوئ."),
                BiText("4. Re-oxygenate, allow rest between passes, monitor HR & SpO2 continuously.", "۴. اکسیجن ورکړئ او نبض/SpO2 په دوامداره توګه وڅارئ.")
            ),
            "SUPERVISED SKILL. STOP immediately if bradycardia, severe desaturation, or laryngospasm!", "که نبض ټیټ یا اکسیجن سخت ښکته شي سمدلاسه ودروئ!",
            "Suctioning too long (>15s causes hypoxia/arrest!) or triggering deep gag/vomiting.", "له ۱۵ ثانیو زیات سکشن کول ډېر خطرناک دی!",
            "Hypoxia, vagal bradycardia, mucosal bleeding, aspiration, arrhythmia.", "د اکسیجن کمښت، ورو نبض او وینه بهیدنه.",
            "Assess lung sounds & SpO2 pre/post; never force catheter past resistance.", "له سکشن مخکې او وروسته سږي او اکسیجن وګورئ.",
            "Secretion color/amount/consistency, tolerance, pre/post SpO2 & HR.", "د بلغم رنګ/مقدار، SpO2 او نبض.",
            "What is the maximum safe duration for one continuous suction pass?", "د یو سکشن تر ټولو اوږد خوندي وخت څومره دی؟",
            "10–15 seconds (withdraw while suctioning and re-oxygenate immediately)." , "۱۰–۱۵ ثانیې."
        ),
        ns(
            "im_injection_ztrack", true, "Safe IM Injection (Z-Track)", "په عضله کې خوندي ستنه (Z-Track)",
            "Administering medication deep into a large skeletal muscle while preventing leakage.", "په غټه عضله کې خوندي درمل لګول ترڅو بېرته ونه لیک شي.",
            "Ensure reliable deep absorption for vaccines, antibiotics, or depot medications.", "د واکسین او انټي بیوتیک سم جذب یقیني کول.",
            "Verified medication (5 Rights!), sterile syringe & right needle length, alcohol swab, gloves, sharps box.", "سم درمل، تعقیم سرنج، الکول، دستکشې او شارپس بکس.",
            "Verify allergies, 5+ Rights, explain brief sting, position muscle relaxed.", "حساسیت، سم ناروغ/درمل/دوز وګورئ او عضله نرمه وساتئ.",
            "Hand hygiene, gloves, draw medication aseptically; select safe site (ventrogluteal/deltoid/vastus).", "لاسونه ومینځئ او خوندي عضله (دلټویډ/واسټس/ونټروګلوټیل) وټاکئ.",
            listOf(
                BiText("1. Clean site with alcohol swab in circular motion & let AIR DRY completely.", "۱. ځای په الکول پاک کړئ او پرېږدئ چې وچ شي."),
                BiText("2. Displace skin ~2–3 cm sideways with non-dominant hand (Z-track!).", "۲. پوستکی ۲–۳ سانتي اړخ ته کش کړئ."),
                BiText("3. Insert needle swiftly at 90° angle deep into muscle.", "۳. ستنه په ۹۰ درجې چټکه عضلې ته ننباسئ."),
                BiText("4. Inject slowly (~10 sec/mL), wait 5–10 sec, withdraw swiftly, release skin!", "۴. درمل ورو ورکړئ، ۵–۱۰ ثانیې صبر، ستنه وباسئ او پوستکی خوشې کړئ."),
                BiText("5. Press gently with dry gauze (DO NOT massage!); drop needle uncapped in sharps box.", "۵. ورو فشار ورکړئ (مه مساج کوئ!)؛ ستنه شارپس بکس ته وغورځوئ.")
            ),
            "SUPERVISED SKILL. Avoid dorsogluteal sciatic nerve injury! Never recap dirty needles!", "د شاتني عصب ټپ څخه ډډه! ستنه بېرته مه پوښئ!",
            "Hitting sciatic nerve, recapping needles (needlestick risk!), injecting too fast.", "غلط ځای یا د ستنې پوښل.",
            "Abscess, nerve injury, hematoma, anaphylaxis (keep epinephrine nearby!).", "دانه، عصبي زیان او سخت حساسیت.",
            "Observe 15–30 min after vaccines/antibiotics for allergic reactions.", "له واکسین/انټي بیوتیک وروسته ۱۵–۳۰ دقیقې وڅارئ.",
            "Drug, dose, route, exact site, lot/expiry (vaccines), time, signature, tolerance.", "درمل، دوز، ځای، وخت او لاسلیک.",
            "What angle is used for an intramuscular (IM) injection?", "د عضلې ستنې (IM) لپاره کومه زاویه کارول کېږي؟",
            "90 degrees (perpendicular to the skin surface)." , "۹۰ درجې."
        ),
        ns(
            "manual_bp_measurement", false, "Accurate Manual Blood Pressure", "د فشار دقیق اندازه کول (BP)",
            "Auscultatory arterial blood pressure measurement using sphygmomanometer & stethoscope.", "د فشار آلې او سټیتوسکوپ په واسطه دقیق فشار معلومول.",
            "Screen hypertension, detect hypotension/shock early, guide acute therapy safely.", "لوړ فشار یا ټیټ فشار/شاک ژر موندل.",
            "Calibrated BP cuff (correct size!), stethoscope, alcohol wipes, chair with back support.", "مناسب کاف فشار آله، سټیتوسکوپ او پاکې څوکۍ.",
            "Seat quietly 5 min, feet flat, empty bladder, NO caffeine/smoking 30 min prior!", "۵ دقیقې آرام، پښې ځمکه کې، بې کافین/سګرټ!",
            "Hand hygiene; clean earpieces & diaphragm; choose cuff bladder 80% arm circumference.", "آله پاکه کړئ او د لاس مطابق سم کاف وټاکئ.",
            listOf(
                BiText("1. Support bare arm at HEART level (do NOT place cuff over thick sleeves!).", "۱. لوڅ لاس د زړه په کچه وساتئ (پر جامو مه تړئ!)."),
                BiText("2. Wrap cuff snugly 2–3 cm above elbow crease over brachial artery.", "۲. له څنګلې ۲–۳ سانتي پورته وتړئ."),
                BiText("3. Estimate systolic by palpating radial pulse until disappearance (+30 mmHg).", "۳. نبض سره لومړی پورته کچه اټکل کړئ."),
                BiText("4. Place stethoscope lightly; deflate steadily 2–3 mmHg/sec!", "۴. هره ثانیه ۲–۳ mmHg ورو هوا خوشې کړئ!"),
                BiText("5. First clear sound = Systolic (Korotkoff I); disappearance = Diastolic (V).", "۵. لومړی غږ = پورته؛ ورکېدل = لاندې فشار.")
            ),
            "Do NOT use an arm with AV dialysis fistula, lymphedema, or active IV line!", "په ډایلیسز فېسټولا، پړسېدلي لاس یا فعال IV لاس فشار مه اخلئ!",
            "Too-small cuff (falsely HIGH BP!), deflating too fast, dangling unsupported arm.", "کوچنی کاف غلط لوړ فشار ښیي!",
            "Misdiagnosis causing inappropriate antihypertensive or shock treatment.", "د غلطې اندازې له امله ناسمه درملنه.",
            "Recheck abnormal values after 2 min on BOTH arms initially; note position.", "ناسم فشار ۲ دقیقې وروسته بیا وګورئ.",
            "Exact reading (mmHg), arm used, cuff size, position (seated/lying), pulse.", "دقیق فشار، لاس، وضعیت او نبض.",
            "What error occurs if a blood pressure cuff is TOO SMALL for the patient's arm?", "که د فشار کاف ډېر کوچنی وي نو څه تېروتنه کېږي؟",
            "A falsely elevated (overestimated) blood pressure reading." , "غلط لوړ فشار ښیي."
        )
    )

    val extraLabs: List<LabTestEntry> = listOf(
        lb(
            "d_dimer", LabGroup.HEMATOLOGY, "D-Dimer Assay", "ډي-ډایمر ټېسټ", "Fibrin Degradation Fragment",
            "Rules OUT DVT/pulmonary embolism in low-to-moderate pretest risk patients.", "په کم/منځني خطر ناروغانو کې DVT او د سږو لخته ردوي.",
            "Citrate plasma (blue top).", "سیټرېټ پلازما (آبي سر نل).",
            "No fasting; calculate Wells score FIRST!", "لومړی Wells نمره وګورئ.",
            "Fill blue tube completely to line; invert gently.", "آبي نل تر کرښې پوره ډک او ورو وښوروئ.",
            "Automated latex immunoturbidimetry.", "اتومات ایمیون ټېسټ.",
            "<0.50 µg/mL FEU (age-adjusted >50 yrs; varies by lab/method/age!)",
            "High sensitivity, LOW specificity! Positive in pregnancy, surgery, infection, cancer!", "لوړ حساسیت خو ډېرو حالاتو کې لوړېږي (امیندواري، انتان، جراحي)!",
            "Normal value safely excludes VTE in low-risk patients avoiding unnecessary CT." , "که نورمال وي نو بې اړتیا CT مخنیوی کوي."
        ),
        lb(
            "bnp_pro_bnp", LabGroup.BIOCHEMISTRY, "BNP & NT-proBNP", "د زړه ناکامۍ مارکر (BNP)", "Natriuretic Peptides",
            "Differentiates cardiac heart failure dyspnea from lung causes (COPD/asthma).", "د زړه ناکامۍ ساه لنډي له سږو ناروغیو بېلوي.",
            "EDTA plasma (purple top) or serum.", "EDTA پلازما (ارغواني سر).",
            "None.", "ځانګړی چمتووالی نشته.",
            "Routine venipuncture; process promptly.", "عادي وینه اخیستل.",
            "Chemiluminescent immunoassay.", "ایمیونواسي طریقه.",
            "BNP <100 pg/mL • NT-proBNP <125–300 pg/mL (varies by age, sex, renal function & lab!)",
            "LOW BNP makes acute HF unlikely; rises with age & CKD (obesity can LOWER BNP!).", "ټیټ BNP زړه ناکامي لرې کوي؛ عمر/پښتورګو سره لوړېږي!",
            "Crucial bedside dyspnea triage tool in ER and wards." , "په بیړني څانګه کې د ساه لنډۍ چټک تشخیص."
        ),
        lb(
            "amylase_lipase", LabGroup.BIOCHEMISTRY, "Serum Lipase & Amylase", "لیپیز او امیلیز (پانقراس)", "Pancreatic Enzymes",
            "Diagnoses acute pancreatitis (lipase is more specific & stays elevated longer!).", "د حاد پانکریاټایټس تشخیص (لیپیز ډېر دقیق دی!).",
            "Serum / heparin plasma.", "سیرم یا پلازما.",
            "No strict fast required in acute pain.", "په سخت درد کې سمدلاسه واخلئ.",
            "Routine venipuncture; avoid lipemic hemolysis.", "عادي وینه اخیستل.",
            "Enzymatic colorimetric assay.", "انزایمي طریقه.",
            "Lipase ~13–60 U/L • Amylase ~30–110 U/L (diagnostic >3× ULN; varies by lab/method!)",
            "Elevation ≥3× upper limit + typical pain/imaging confirms acute pancreatitis.", "له ۳ چنده زیات لوړوالی + درد = پانکریاټایټس.",
            "Preferred biochemical test for severe epigastric-to-back pain." , "د معدې-ملا سخت درد اصلي ټېسټ."
        ),
        lb(
            "calcium_mg_po4", LabGroup.BIOCHEMISTRY, "Calcium, Magnesium & Phosphate", "کلسیم، مګنیزیم او فاسفیټ", "Bone & Mineral Panel",
            "Evaluates tetany, arrhythmias, seizures, CKD mineral disease, and parathyroid disorders.", "د تشنج، بې نظمۍ، پښتورګو او پاراتایرایډ ارزونه.",
            "Serum (non-hemolyzed!).", "سیرم (بې همولایزز).",
            "Release tourniquet quickly (venous stasis falsely raises total Ca2+!).", "ټورنیکیټ ژر خلاص کړئ (غلط لوړ کلسیم!).",
            "Gentle venipuncture; always check albumin alongside total Ca2+.", "له کلسیم سره البومین هم چک کړئ.",
            "Photometric / ion-selective electrode.", "اتومات تحلیل.",
            "Ca: 8.5–10.5 mg/dL • Mg: 1.7–2.2 mg/dL • PO4: 2.5–4.5 mg/dL (varies by lab/age!)",
            "Low Mg2+ blocks K+ & Ca2+ correction! Always check ionized Ca2+ if critically ill.", "ټیټ مګنیزیم د کلسیم او پوتاشیم سمول بندوي!",
            "Prevents fatal QT arrhythmias and laryngospasm." , "د خطرناکې بې نظمۍ مخنیوی."
        ),
        lb(
            "serum_lactate", LabGroup.BIOCHEMISTRY, "Serum Lactate", "د وینې لکټیټ (سیپسیس)", "Lactic Acid",
            "Detects tissue hypoperfusion, shock, sepsis, and bowel ischemia early!", "د سیپسیس، شاک او د کولمو بې وینۍ ژر موندنه!",
            "Gray-top NaF/oxalate plasma OR chilled ABG heparin syringe.", "خړ سر نل یا یخ ABG سرنج.",
            "Avoid fist clenching & prolonged tourniquet (falsely raises lactate!).", "موټی مه تړئ او اوږد ټورنیکیټ مه تړئ.",
            "Transport ON ICE immediately to lab.", "سمدلاسه په یخ کې لابراتوار ته واستوئ.",
            "Enzymatic amperometry / blood gas analyzer.", "اتومات تحليل.",
            "Normal: 0.5–2.0 mmol/L (>4.0 = severe shock risk; varies by lab/method!)",
            "Rising lactate = inadequate tissue oxygen! Re-check clearance after fluid resuscitation.", "لوړ لکټیټ = نسجونو ته اکسیجن نه رسېدل!",
            "Core sepsis bundle biomarker guiding life-saving resuscitation." , "د سیپسیس درملنې مهم لارښود."
        ),
        lb(
            "hb_electrophoresis", LabGroup.HEMATOLOGY, "Hemoglobin Electrophoresis / HPLC", "د هیموګلوبین ډولونه (تلاسیمیا)", "Hb Variant Screen",
            "Definitively diagnoses beta-thalassemia trait/major and sickle-cell disease.", "تلاسیمیا او سېکل-سیل ناروغي په دقیقه توګه تاییدوي.",
            "EDTA whole blood (purple top).", "EDTA وینه (ارغواني سر).",
            "Do NOT test right after recent RBC transfusion (waits ~3 mo!).", "له وینې ورکولو سمدلاسه وروسته مه کوئ!",
            "Routine venipuncture.", "عادي وینه.",
            "HPLC / capillary electrophoresis.", "HPLC یا الیکټروفورېزیس.",
            "HbA >95% • HbA2 2.0–3.5% • HbF <1% (adult; age/lab dependent!)",
            "Elevated HbA2 (>3.5%) = beta-thalassemia trait; HbS band = sickle-cell!", "لوړ HbA2 = تلاسیمیا؛ HbS = سېکل-سیل!",
            "Essential pre-marital & anemia counseling test across South/Central Asia." , "د واده مخکې مهم ارثي سکرینینګ."
        ),
        lb(
            "h_pylori_stool_urea", LabGroup.MICROBIOLOGY, "H. pylori Stool Ag / Urea Breath", "د اېچ پایلوري ټېسټ", "Helicobacter Diagnostic",
            "Non-invasive confirmation of active H. pylori ulcer/gastritis infection & cure check.", "د معدې باکتریا فعال انتان او له درملنې وروسته پاکېدل.",
            "Fresh stool sample OR exhaled breath kit.", "تازه غایطه نمونه یا د ساه کیټ.",
            "HOLD PPI 2 weeks & antibiotics/bismuth 4 weeks prior (avoids false negative!).", "د PPI دوه اونۍ او انټي بیوتیک ۴ اونۍ مخکې بند کړئ!",
            "Collect clean uncontaminated stool cup or breath bag.", "پاک لوښي کې نمونه واخلئ.",
            "Monoclonal ELISA (stool) or C13/C14 urea breath.", "ELISA یا یوریا ساه ټېسټ.",
            "Negative / Not Detected (varies by assay cutoff!)",
            "Superior to blood IgG serology (IgG stays positive even after cure!).", "تر وینې IgG ډېر دقیق دی.",
            "Confirms true eradication preventing ulcer recurrence & bleeding." , "د معدې زخم بیا راتللو مخه نیسي."
        ),
        lb(
            "beta_hcg", LabGroup.BIOCHEMISTRY, "Quantitative Serum β-hCG", "د امیندوارۍ هورمون (β-hCG)", "Pregnancy Hormone",
            "Confirms early pregnancy, monitors ectopic/molar risk, and tracks germ-cell tumors.", "حمل تاییدوي او د رحم بهر حمل (Ectopic) څارنه کوي.",
            "Serum (gold/red top) or urine (qualitative).", "سیرم یا ادرار.",
            "None (first morning urine best for home test).", "سهارنی ادرار غوره دی.",
            "Routine venipuncture.", "عادي وینه اخیستل.",
            "Automated chemiluminescent immunoassay.", "ایمیونواسي طریقه.",
            "Non-pregnant <5 mIU/mL (doubles ~q48h in early viable intrauterine pregnancy; lab-dependent!)",
            "Plateau/slow rise or fall with pelvic pain warrants urgent ectopic ultrasound!", "که سست لوړ شي + درد وي نو Ectopic شک دی!",
            "CRITICAL safety test before X-rays, teratogenic drugs, or pelvic surgery!" , "له اکسرې او درملو مخکې حیاتي خوندیتوب ټېسټ!"
        )
    )

    private fun dr(
        id: String, cat: DrugCategory, gen: String, brand: String,
        clsEn: String, clsPs: String, mechEn: String, mechPs: String,
        indEn: String, indPs: String, contraEn: String, contraPs: String,
        seEn: String, sePs: String, advEn: String, advPs: String,
        interEn: String, interPs: String, rtEn: String, rtPs: String,
        doseEn: String, dosePs: String, adultEn: String, adultPs: String,
        pedEn: String, pedPs: String, pregEn: String, pregPs: String,
        nursEn: String, nursPs: String, counEn: String, counPs: String
    ) = DrugEntry(
        id, cat, gen, brand, BiText(clsEn, clsPs), BiText(mechEn, mechPs),
        BiText(indEn, indPs), BiText(contraEn, contraPs), BiText(seEn, sePs), BiText(advEn, advPs),
        BiText(interEn, interPs), BiText(rtEn, rtPs), BiText(doseEn, dosePs), BiText(adultEn, adultPs),
        BiText(pedEn, pedPs), BiText(pregEn, pregPs), BiText(nursEn, nursPs), BiText(counEn, counPs),
        MedicalRefs.bnf
    )

    private fun ns(
        id: String, sup: Boolean, en: String, ps: String,
        defEn: String, defPs: String, purpEn: String, purpPs: String,
        eqEn: String, eqPs: String, ppEn: String, ppPs: String, spEn: String, spPs: String,
        steps: List<BiText>, safEn: String, safPs: String, misEn: String, misPs: String,
        compEn: String, compPs: String, nrEn: String, nrPs: String, docEn: String, docPs: String,
        qEn: String, qPs: String, aEn: String, aPs: String
    ) = NursingSkillEntry(
        id, BiText(en, ps), sup, BiText(defEn, defPs), BiText(purpEn, purpPs),
        BiText(eqEn, eqPs), BiText(ppEn, ppPs), BiText(spEn, spPs), steps,
        BiText(safEn, safPs), BiText(misEn, misPs), BiText(compEn, compPs),
        BiText(nrEn, nrPs), BiText(docEn, docPs), BiText(qEn, qPs), BiText(aEn, aPs), MedicalRefs.who
    )

    private fun lb(
        id: String, grp: LabGroup, en: String, ps: String, sci: String,
        purpEn: String, purpPs: String, specEn: String, specPs: String,
        prepEn: String, prepPs: String, colEn: String, colPs: String,
        procEn: String, procPs: String, range: String,
        interpEn: String, interpPs: String, sigEn: String, sigPs: String
    ) = LabTestEntry(
        id, grp, BiText(en, ps), sci, BiText(purpEn, purpPs), BiText(specEn, specPs),
        BiText(prepEn, prepPs), BiText(colEn, colPs), BiText(procEn, procPs),
        range, BiText(interpEn, interpPs), BiText(sigEn, sigPs), MedicalRefs.merck
    )
}
