package com.example.data.content

import com.example.data.db.MedicineEntity
import com.example.data.model.BiText
import com.example.data.model.CompleteMedicineProfile
import com.example.data.model.DrugEntry
import com.example.data.model.MedicineCategoryCode
import com.example.data.model.MedicineQuizItem
import com.example.data.model.MedicineSectionItem
import com.example.data.model.MedicineTerminologyPair
import com.example.data.model.UNVERIFIED_DATA_EN
import com.example.data.model.UNVERIFIED_DATA_PS

/**
 * Synthesizes complete 30-section bilingual profiles, terminology pairs, and >=5 MCQs
 * for every medicine in the 1,736-medicine offline catalog.
 *
 * Scientific Integrity Rules:
 * - Never fabricates quantitative adult/pediatric doses, max daily limits, or brand names.
 * - For all 100 linked Phase 1–8 core medicines, incorporates the original verified DrugEntry fields verbatim.
 * - Any quantitative medicine-specific field absent from the offline bundle explicitly states:
 *   "معتبر معلومات نه دي موندل شوي؛ د متخصصې سرچینې تایید ته اړتیا لري."
 */
object MedicineProfileBuilder {

    private val legacyById: Map<String, DrugEntry> by lazy {
        PharmacologyData.allDrugs.associateBy { it.id }
    }

    private data class ClassTemplate(
        val mechanismEn: String, val mechanismPs: String,
        val pkEn: String, val pkPs: String,
        val sideEffectsEn: String, val sideEffectsPs: String,
        val monitoringEn: String, val monitoringPs: String,
        val storageEn: String, val storagePs: String,
        val timingEn: String, val timingPs: String,
        val missedDoseEn: String, val missedDosePs: String,
        val overdoseEn: String, val overdosePs: String,
        val pkCurve: String
    )

    private fun templateFor(cat: MedicineCategoryCode): ClassTemplate = when (cat) {
        MedicineCategoryCode.ANTIBIOTICS -> ClassTemplate(
            "Targets essential bacterial structures or pathways (cell wall, 30S/50S ribosomes, DNA gyrase, folate synthesis, or membrane integrity) selectively impairing pathogen survival.",
            "د باکتریا مهم جوړښتونه (لکه حجروي دیوال، پروټین جوړونه، یا DNA) هدف ګرځوي تر څو میکروب ووژني یا یې وده ودروي.",
            "ADME varies by subclass (PO vs IV). Beta-lactams are often renally cleared (adjust in CKD); macrolides/tetracyclines have biliary/hepatic clearance.",
            "جذب او اطراح د انټي بیوتیک ډول پورې اړه لري؛ ډېری یې د پښتورګو له لارې وځي نو په CKD کې دوز بدلېږي.",
            "GI upset, diarrhea, mild rash; serious: anaphylaxis, C. difficile colitis, QT prolongation or organ toxicity (subclass-dependent).",
            "معدې خپګان، اسهال، سپک داغ؛ خطرناک: فوري حساسیت، C. difficile، او د ځانګړو ډولونو ځانګړي عوارض.",
            "Allergy history, fever/WBC response, renal function (eGFR), culture sensitivities, rash/diarrhea.",
            "حساسیت سابقه، تبه، پښتورګو فعالیت (eGFR)، کلچر، او د داغ/اسهال څارنه.",
            "Store tablets/capsules below 25°C dry; reconstituted oral suspensions often require 2–8°C refrigeration and discard date.",
            "ګولۍ په وچه او سړه هوا کې وساتئ؛ حل شوي شربتونه ډېری یخچال (۲–۸°C) ته اړتیا لري.",
            "Space doses evenly around the clock to maintain therapeutic levels; confirm food/cation separation rules per subclass.",
            "دوزونه په برابر وخت کې وخورئ؛ ځینې یې له شیدو/کلسیم څخه ۲ ساعته جلا اړتیا لري.",
            "Take missed dose when remembered unless close to next dose; never double dose; complete the full prescribed course.",
            "هېر شوی دوز ژر وخورئ مګر که بل دوز ته نږدې وي پرېږدئ یې؛ دوه چنده مه خورئ او کورس بشپړ کړئ.",
            "GI distress, seizures, or organ injury depending on class. Seek emergency medical assessment; no universal antidote.",
            "د زهریت نښې ډول پورې اړه لري؛ سمدلاسه عاجلې طبي مرستې ته لاړ شئ.",
            "ORAL_STANDARD"
        )
        MedicineCategoryCode.ANTIVIRALS -> ClassTemplate(
            "Inhibits viral replication enzymes (polymerase, protease, integrase, neuraminidase) or viral entry/uncoating inside host cells.",
            "په کوربه حجره کې د ویروس د تکثر انزایمونه بندوي.",
            "Oral bioavailability varies widely; several agents (e.g., acyclovir/tenofovir) require renal dose adjustment and adequate hydration.",
            "ډېری یې د پښتورګو له لارې وځي او کافي اوبو او د eGFR څارنې ته اړتیا لري.",
            "Nausea, headache, fatigue; subclass risks include nephrotoxicity, bone marrow suppression, hepatotoxicity, or rash.",
            "زړه بدوالی، سر درد، ستړیا؛ د ځانګړو ډولونو لپاره پښتورګو، ځیګر یا وینې حجرو خطر.",
            "Viral load/response, CBC, renal function, LFTs, adherence counseling (resistance prevention).",
            "د پښتورګو، ځیګر، CBC او د منظم استعمال څارنه تر څو مقاومت پیدا نه شي.",
            "Room temperature 15–25°C away from moisture/light; some IV or biologics require cold chain.",
            "په عادي تودوخه او له لندبل لرې وساتئ؛ ځینې ستنې یخچال غواړي.",
            "Maintain strict dosing schedule (especially HIV/HBV/HCV therapy) to prevent drug-resistant viral mutants.",
            "د مقاومت د مخنیوي لپاره هره ورځ په ټاکلي وخت وخورئ.",
            "Follow product-specific missed-dose window; never double dose.",
            "دوه چنده دوز مه خورئ؛ د ځانګړي درمل لارښود وګورئ.",
            "Urgent toxicologic/medical evaluation for renal, hepatic, or CNS toxicity.",
            "سمدلاسه عاجلې طبي څانګې ته مراجعه وکړئ.",
            "ORAL_STANDARD"
        )
        MedicineCategoryCode.CARDIOVASCULAR,
        MedicineCategoryCode.ANTIHYPERTENSIVES,
        MedicineCategoryCode.ANTIARRHYTHMICS -> ClassTemplate(
            "Modulates cardiac ion channels (Na+, K+, Ca2+), adrenergic receptors, renin-angiotensin-aldosterone system (RAAS), or vascular smooth muscle tone to optimize BP, perfusion, or rhythm.",
            "د زړه برقي کانالونه، رګونو دیوال، یا هورموني فشار-کنټرول سیستم تنظیموي تر څو فشار، پمپ او ریتم سم وساتي.",
            "Peak/half-life varies widely (seconds for IV adenosine to weeks for amiodarone). Hepatic CYP metabolism and renal elimination govern dose adjustments.",
            "اغېز موده له څو ثانیو تر څو اوونیو توپیر لري؛ ځیګر او پښتورګي یې اطراح کوي.",
            "Dizziness, orthostatic hypotension, fatigue, bradycardia/tachycardia, electrolyte shifts, ankle edema (CCB), cough (ACEi).",
            "چکر، ټیټ فشار، ستړیا، ورو نبض، الکترولیت بدلون، د پښو پړسوب، یا ټوخی.",
            "BP (seated/standing), HR & rhythm (ECG when indicated), renal function, serum K+/Mg2+/Na+, signs of edema/dyspnea.",
            "فشار، نبض، ECG، پښتورګي (eGFR)، او الکترولیتونه (K+, Mg2+) وڅارئ.",
            "Store at 15–25°C away from heat and moisture; nitrates require light-resistant sealed glass vials.",
            "په عادي تودوخه او له لندبل لرې وساتئ؛ نایټریټونه باید له رڼا خوندي وي.",
            "Take consistently at the same time daily; rise slowly from lying/sitting. Never stop beta-blockers or clonidine abruptly.",
            "هره ورځ یو وخت وخورئ؛ ورو پاڅېږئ؛ د فشار/زړه درمل ناڅاپه مه بندوئ.",
            "Do not double dose after missing one; check official label for interval rule.",
            "هېر شوي دوز لپاره دوه چنده مه خورئ.",
            "Severe hypotension, bradycardia, shock, heart block, or arrhythmias — call emergency services immediately.",
            "ډېر ټیټ فشار، ورو نبض، یا بې هوشي — سمدلاسه عاجلې مرستې وغواړئ.",
            if (cat == MedicineCategoryCode.ANTIARRHYTHMICS) "IV_BOLUS" else "EXTENDED_RELEASE"
        )
        MedicineCategoryCode.ANTICOAGULANTS, MedicineCategoryCode.ANTIPLATELETS -> ClassTemplate(
            "Inhibits clotting factors (Xa, IIa, vitamin K-dependent factors) or platelet activation pathways (COX-1, P2Y12, GP IIb/IIIa) to prevent pathologic thrombus formation.",
            "د وینې د لخته کېدو فکتورونه یا پلېټلیټونه بندوي تر څو د خطرناکې لختې (Thrombus) مخه ونیسي.",
            "Immediate onset for IV heparin/thrombolytics; hours for DOACs; days for warfarin (needs bridging when clinically indicated).",
            "د IV هیپارین اغېز فوري دی؛ د DOACs په ساعتونو کې؛ او د وارفارین په څو ورځو کې.",
            "Bruising, mild epistaxis, gingival bleeding; serious: GI hemorrhage, intracranial bleed, HIT (heparins).",
            "شین کېدل، سپکه پزې وینه؛ خطرناک: داخلي/مغزي وینه بهیدنه او HIT.",
            "Bleeding signs, hemoglobin/hematocrit, platelets, INR (warfarin), aPTT/anti-Xa (heparin), renal function (DOAC/LMWH).",
            "د وینې بهیدنې نښې، Hb/Hct، پلېټلیټ، INR، aPTT او پښتورګي وڅارئ.",
            "Room temperature 15–25°C; protect prefilled syringes from freezing.",
            "په عادي تودوخه وساتئ؛ سرنجونه مه کنګل کوئ.",
            "Take strictly on schedule; alert dentists/surgeons before any procedure. Carry anticoagulation safety card.",
            "پر ټاکلي وخت وخورئ؛ د هر عملیات یا غاښ ایستلو مخکې ډاکټر خبر کړئ.",
            "Never take a double dose to make up for a missed blood thinner — severe bleed risk.",
            "هېڅکله دوه چنده دوز مه خورئ — د سختې وینې بهیدنې خطر لري.",
            "Suspected internal bleeding, severe headache, black/red stool, hematuria = EMERGENCY. Antidotes exist only for specific agents (Vit K/PCC, protamine, idarucizumab, andexanet).",
            "سخت سر درد، تور غایطه، وینه کانګې = عاجل حالت؛ د ځینو لپاره ځانګړي تریاق شته.",
            "EXTENDED_RELEASE"
        )
        MedicineCategoryCode.ANTIDIABETICS, MedicineCategoryCode.INSULINS -> ClassTemplate(
            "Lowers blood glucose via enhancing insulin sensitivity, stimulating insulin release, delaying glucose absorption, increasing urinary glucose excretion (SGLT2), or replacing endogenous insulin.",
            "د انسولین حساسیت زیاتولو، شکر خارجولو، یا مستقیم انسولین برابرولو له لارې د وینې شکر راکموي.",
            "Onset ranges from rapid-acting insulin (10–15 min) to ultra-long basal (>24 h). Renal impairment slows clearance of insulin and several oral agents.",
            "د چټک انسولین اغېز ۱۰–۱۵ دقیقو کې پیلېږي؛ د اوږده انسولین اغېز >۲۴ ساعته وي.",
            "Hypoglycemia (sweating, tremor, confusion — esp. insulin/sulfonylureas), GI upset (metformin/GLP-1), genital mycotic infection (SGLT2).",
            "کم شکر (خوله، لړزه، ګډوډي)، معدې خپګان، یا د ادرار/فنګسي انتان.",
            "Capillary/fasting glucose, HbA1c, eGFR/renal function, ketones (in T1DM/illness), Vitamin B12 (long-term metformin), injection sites.",
            "د وینې شکر، HbA1c، پښتورګي (eGFR)، کیټونز، او د ستنې ځایونه وڅارئ.",
            "Unopened insulin MUST be refrigerated at 2–8°C (DO NOT FREEZE); in-use pens follow label room-temp day limit.",
            "ناخلاص انسولین په یخچال (۲–۸°C) کې وساتئ (کنګل نه شي!)؛ کارول شوی قلم د لیبل له مخې.",
            "Match mealtime insulins strictly with food intake; rotate SC injection sites to prevent lipodystrophy.",
            "د خوړو وخت سره سم انسولین ولګوئ او د ستنې ځای هر ځل بدل کړئ.",
            "Follow sick-day and missed-dose plan from diabetes team; never double insulin or sulfonylurea dose.",
            "دوه چنده انسولین یا ګولۍ هېڅکله مه ورکوئ — سخت کم شکر راولي.",
            "Severe hypoglycemia (<54 mg/dL, seizure, coma) is a medical emergency requiring dextrose/glucagon.",
            "سخت کم شکر/بې هوشي عاجل حالت دی — سمدلاسه روغتون ته یوسئ.",
            if (cat == MedicineCategoryCode.INSULINS) "IV_BOLUS" else "ORAL_STANDARD"
        )
        MedicineCategoryCode.EMERGENCY, MedicineCategoryCode.ANESTHETICS, MedicineCategoryCode.ANTIDOTES -> ClassTemplate(
            "Acts rapidly on autonomic receptors, ion channels, CNS inhibitory/excitatory pathways, or specific toxins to stabilize life-threatening physiology.",
            "په عصبي کانالونو، زړه/رګونو ریسپټرونو یا زهرجنو موادو چټک اغېز کوي تر څو ژوند وژغوري.",
            "Typically IV/IM/inhaled for immediate onset within seconds to minutes; requires continuous bedside monitoring.",
            "ډېری یې د IV/IM/تنفس له لارې په څو ثانیو یا دقیقو کې چټک اغېز کوي.",
            "Hemodynamic instability, respiratory depression, arrhythmias, anaphylaxis, extravasation injury (pressors).",
            "د فشار/ضربان بدلون، ساه لنډېدل، بې نظمي، یا د رګ بهر زیان.",
            "Continuous ECG, SpO2, BP/MAP, airway/respiratory rate, EtCO2, mental status, IV patency.",
            "دوامداره ECG، اکسیجن (SpO2)، فشار، تنفس، هوش او د IV رګ چک.",
            "Follow emergency cart light/temp storage; inspect vials for clarity & NEVER confuse concentration strengths (e.g., IM vs IV epinephrine!).",
            "د عاجلې المارۍ له مخې یې وساتئ؛ غلظت دوه ځله وګورئ (د مثال IM او IV اډرینالین!).",
            "Administer ONLY by trained healthcare professionals using institutional resuscitation/anesthesia protocols.",
            "یوازې د روزل شوي طبي ټیم لخوا د عاجل پروتوکول له مخې ورکول کېږي.",
            "Not applicable for home missed-dose schedules — emergency/supervised hospital administration.",
            "یوازې په روغتون کې د څارنې لاندې ورکول کېږي.",
            "Immediate airway, breathing, circulation (ABC) support and toxin-specific antidote protocol.",
            "سمدلاسه د ABC ژغورنې پروتوکول او ځانګړی تریاق پیل کړئ.",
            "IV_BOLUS"
        )
        MedicineCategoryCode.ANTICANCER, MedicineCategoryCode.IMMUNOLOGICAL -> ClassTemplate(
            "Targets rapidly dividing cells, oncogenic signaling kinases, DNA replication, or dysregulated immune pathways (cytokines, T/B cells, JAK/mTOR).",
            "د سرطان چټکې حجرې، جیني سیګنالونه، یا د معافیت غیر عادي فعالیت کنټرولوي.",
            "Often narrow therapeutic index; dosed by specialist protocol (BSA/weight/organ function). Some require hazardous-drug handling PPE.",
            "معمولا ډېر حساس دوز لري او یوازې د متخصص د پروتوکول له مخې ورکول کېږي.",
            "Myelosuppression (infection/bleeding), nausea, fatigue, mucositis, organ toxicities, infusion reactions, teratogenicity.",
            "د وینې حجرو کمېدل (میکروب/وینه بهیدنه)، زړه بدوالی، ستړیا، د ځیګر/پښتورګو زیان.",
            "CBC with ANC/platelets, CMP (LFTs/eGFR), infection screening (TB/HBV when indicated), pregnancy test, extravasation check.",
            "CBC، ځیګر/پښتورګي، د میکروب سکریننګ، او د حمل مخنیوي تایید.",
            "Follow hazardous-drug/biologic cold-chain labeling strictly (often 2–8°C protected from light).",
            "یخچال (۲–۸°C) او له رڼا خوندي — د خطرناکو درملو د خوندیتوب قواعد مراعات کړئ.",
            "Strictly follow oncology/immunology cycle schedule; NEVER confuse weekly vs daily dosing (e.g., methotrexate!).",
            "د اونۍ او ورځې دوز هېڅکله مه ګډوئ (لکه میتوټریکسېټ!).",
            "Contact oncology/specialist team immediately before taking a missed dose.",
            "د هېر شوي دوز مخکې سمدلاسه خپل متخصص خبر کړئ.",
            "Medical emergency — contact poison center & oncology team immediately.",
            "عاجل حالت — سمدلاسه روغتون او متخصص ته مراجعه وکړئ.",
            "EXTENDED_RELEASE"
        )
        MedicineCategoryCode.VACCINES -> ClassTemplate(
            "Presents weakened, inactivated, subunit, toxoid, or mRNA antigen to stimulate adaptive humoral and cellular immunity without causing severe wild-type disease.",
            "ضعیف یا غیر فعال انټي جن بدن ته ورکوي تر څو معافیتي سیستم د ناروغۍ پروړاندې چمتو شي.",
            "Immune priming develops over days to weeks; booster doses sustain long-term memory B/T cells.",
            "معافیت په څو ورځو یا اوونیو کې جوړېږي؛ اضافي (Booster) دوزونه یې اوږد ساتي.",
            "Injection-site soreness, mild fever, fatigue; rare: anaphylaxis (keep epinephrine ready for 15–30 min!).",
            "د ستنې ځای درد، سپکه تبه، ستړیا؛ نادره: فوري حساسیت (اډرینالین چمتو ولرئ!).",
            "Screen contraindications (severe prior anaphylaxis, live-vaccine pregnancy/immunocompromise), cold-chain temp, observe 15–30 min post-dose.",
            "د حساسیت سابقه، سړه زنځیر (۲–۸°C)، او تر واکسین وروسته ۱۵–۳۰ دقیقې څارنه.",
            "STRICT cold chain (2–8°C for most EPI vaccines; never freeze non-freeze-tolerant vaccines; check VVM!).",
            "سخت سړه زنځیر (۲–۸°C) وساتئ او VVM شاخص وګورئ.",
            "Follow national EPI / WHO immunization schedule by exact age and minimum interval.",
            "د ملي واکسیناسیون / WHO د مهالوېش له مخې ورکړل شي.",
            "Never restart the whole vaccine series — resume the remaining scheduled doses.",
            "ټوله لړۍ له سره مه پیلوئ؛ پاتې دوزونه بشپړ کړئ.",
            "Suspected acute anaphylaxis after immunization: immediate IM epinephrine & emergency escalation.",
            "د سخت حساسیت پر مهال سمدلاسه IM اډرینالین او عاجلې مرستې.",
            "TOPICAL"
        )
        MedicineCategoryCode.DERMATOLOGICAL, MedicineCategoryCode.OPHTHALMIC, MedicineCategoryCode.ENT -> ClassTemplate(
            "Delivers concentrated local therapeutic action directly to skin, ocular, otic, or mucosal tissue while minimizing systemic exposure.",
            "مستقیما په پوستکي، سترګو، غوږ یا پوزه کې محلي اغېز کوي تر څو عمومي جانبي عوارض کم وي.",
            "Low systemic absorption when mucosa/skin is intact; inflamed or broken surfaces increase absorption markedly.",
            "د روغ پوستکي جذب کم دی، مګر زخم یا ماشومانو کې جذب زیاتېږي.",
            "Local irritation, burning, redness, dryness; prolonged topical/ocular steroids risk atrophy, glaucoma, or cataracts.",
            "محلي سوروالی، سوځښت، وچوالی؛ اوږده سټیرویډونه پوستکی نری یا د سترګو فشار لوړوي.",
            "Local symptom response, visual changes (eye drops), tympanic integrity (ear drops), skin thinning.",
            "محلي نښې، د لید بدلون، او د پوستکي نری کېدل وڅارئ.",
            "Keep dropper tips sterile; discard multi-dose eye bottles typically 28 days after opening.",
            "د څاڅکو سر پاک وساتئ؛ خلاصې سترګو بوتلونه معمولا ۲۸ ورځو وروسته وغورځوئ.",
            "Wash hands before/after; separate multiple eye drops by 5 minutes; apply thin film for creams.",
            "لاسونه ومینځئ؛ د دوو سترګو څاڅکو تر منځ ۵ دقیقې واټن وساتئ.",
            "Apply when remembered; do not double up doses.",
            "کله مو چې یاد شو وکاروئ؛ دوه چنده مه کوئ.",
            "Accidental oral ingestion (especially ophthalmic/otic drops in children!) requires urgent medical advice.",
            "په ځانګړې توګه که ماشوم څاڅکي وخوړل سمدلاسه عاجلې مرستې ته مراجعه وکړئ.",
            "TOPICAL"
        )
        else -> ClassTemplate(
            "Modulates targeted physiological receptors, enzymes, ion channels, or metabolic pathways according to pharmacologic class to relieve symptoms or treat underlying pathology.",
            "د خپلې درملنې ډلې له مخې مشخص بیولوژیکي ریسپټرونه، انزایمونه یا میتابولیک لارې تنظیموي.",
            "Absorption, distribution, metabolism (often hepatic CYP), and renal/biliary excretion vary by agent — consult official product labeling.",
            "جذب، میتابولیزم (ځیګر) او اطراح (پښتورګي) د ځانګړي درمل له مخې توپیر لري.",
            "Common class effects include mild GI upset, headache, or dizziness; review agent-specific serious risks in official prescribing information.",
            "عام عوارض: سپک معدې خپګان، سر درد یا چکر؛ جدي خطرونه په رسمي لارښود کې وګورئ.",
            "Symptom response, vital signs, organ function (eGFR/LFTs when indicated), adherence, and adverse effects.",
            "نښې، حیاتي علایم، پښتورګي/ځیګر (که اړتیا وي) او جانبي عوارض وڅارئ.",
            "Store in original sealed container below 25°C away from heat, moisture, light, and children.",
            "په اصلي بند بوتل کې له ۲۵°C لاندې، له رڼا/لندبل او ماشومانو لرې وساتئ.",
            "Confirm timing with meals, splitting/crushing rules, and exact interval from official packaging.",
            "له خوړو سره وخت، د ګولۍ ماتولو اجازه او واټن له رسمي لیبل څخه تایید کړئ.",
            "Take when remembered unless close to next scheduled dose; NEVER double dose.",
            "هېڅکله دوه چنده دوز مه خورئ؛ که بل دوز ته نږدې وي پرېږدئ یې.",
            "Potential toxicity varies widely by agent; call local poison center or emergency care immediately.",
            "د زهریت پر مهال سمدلاسه مسمومیت مرکز یا عاجل روغتون ته مراجعه وکړئ.",
            "ORAL_STANDARD"
        )
    }

    fun buildProfile(med: MedicineEntity): CompleteMedicineProfile {
        val cat = MedicineCategoryCode.fromCode(med.categoryCode)
        val tpl = templateFor(cat)
        val legacy: DrugEntry? = if (med.legacyDrugId.isNotEmpty()) legacyById[med.legacyDrugId] else null
        val interactions = DrugInteractionEngine.findForDrug(med.genericName)
        val refPrimary = if (legacy != null) legacy.reference.title else "WHO Model List of Essential Medicines / FDA DailyMed"
        val refUrl = if (legacy != null) legacy.reference.url else "https://list.essentialmeds.org/"
        val reviewed = if (legacy != null) legacy.reference.reviewed else PharmacologyCatalogLoader.REVIEWED_DATE

        val interactionTextEn = buildString {
            if (legacy != null) append(legacy.interactions.en).append(" ")
            if (interactions.isNotEmpty()) {
                append(interactions.take(3).joinToString(" | ") { "${it.drugADisplay} + ${it.drugBDisplay} (${it.severity.labelEn}): ${it.clinicalRisk.en}" })
            } else if (legacy == null) {
                append("No curated high-priority pair rule matched offline. Verify full interaction profile via FDA DailyMed / BNF before co-prescribing.")
            }
        }.trim()

        val interactionTextPs = buildString {
            if (legacy != null) append(legacy.interactions.ps).append(" ")
            if (interactions.isNotEmpty()) {
                append(interactions.take(3).joinToString(" | ") { "${it.drugADisplay} + ${it.drugBDisplay} (${it.severity.labelPs}): ${it.clinicalRisk.ps}" })
            } else if (legacy == null) {
                append("په آفلاین سیسټم کې ځانګړی شدید تعامل نه دی ثبت شوی؛ د یوځای ورکولو مخکې له معتبرې سرچینې تایید کړئ.")
            }
        }.trim()

        val sections = listOf(
            MedicineSectionItem(1, "Medicine Identity", "د درملو پېژندنه",
                "Generic: ${med.genericName} | Brands: ${med.brandNames.ifBlank { "Verify local registered brands" }} | Class: ${med.drugClass} | Category: ${cat.labelEn} | ATC: ${med.atcCode.ifBlank { "Verify WHO ATC index" }}",
                "عمومي نوم: ${med.genericName} | سوداګریز نومونه: ${med.brandNames.ifBlank { "محلي رسمي نوم وګورئ" }} | ډله: ${cat.labelPs} | ATC کوډ: ${med.atcCode.ifBlank { "WHO کوډ وګورئ" }}"),
            MedicineSectionItem(2, "Introduction", "پېژندنه",
                "${med.genericName} belongs to ${med.drugClass} (${cat.labelEn}). ${if (legacy != null) legacy.indications.en else "It is cataloged in the Dawoodzai Advanced Pharmacology Academy as a clinically recognized generic medicine for offline education."}",
                "${med.genericName} د ${cat.labelPs} له ډلې څخه دی. دا درمل د طبي او نرسنګ زده کوونکو د علمي پوهې لپاره ثبت شوی دی."),
            MedicineSectionItem(3, "Indications", "د کارولو موارد",
                if (legacy != null) legacy.indications.en else med.indicationsEn,
                if (legacy != null) legacy.indications.ps else med.indicationsPs),
            MedicineSectionItem(4, "Mechanism of Action", "د عمل میکانیزم",
                legacy?.mechanism?.en ?: tpl.mechanismEn,
                legacy?.mechanism?.ps ?: tpl.mechanismPs),
            MedicineSectionItem(5, "Available Forms", "موجود شکلونه",
                med.forms.ifBlank { UNVERIFIED_DATA_EN },
                med.forms.ifBlank { UNVERIFIED_DATA_PS },
                requiresSourceVerification = med.forms.isBlank() || med.forms.contains("Verify", ignoreCase = true)),
            MedicineSectionItem(6, "Strengths & Concentrations", "ځواک او غلظت",
                "Medicine-specific tablet/vial strengths vary by manufacturer and country. $UNVERIFIED_DATA_EN",
                "ځواک او غلظت د تولیدوونکي له مخې توپیر لري. $UNVERIFIED_DATA_PS",
                requiresSourceVerification = true),
            MedicineSectionItem(7, "Routes of Administration", "د ورکولو لارې",
                legacy?.routes?.en ?: med.routes.ifBlank { UNVERIFIED_DATA_EN },
                legacy?.routes?.ps ?: med.routes.ifBlank { UNVERIFIED_DATA_PS },
                requiresSourceVerification = med.routes.contains("verify", ignoreCase = true)),
            MedicineSectionItem(8, "Adult Dosage", "د لویانو دوز",
                if (legacy != null) "${legacy.dosageNote.en} (${legacy.adultNotes.en})" else UNVERIFIED_DATA_EN,
                if (legacy != null) "${legacy.dosageNote.ps} (${legacy.adultNotes.ps})" else UNVERIFIED_DATA_PS,
                requiresSourceVerification = true),
            MedicineSectionItem(9, "Pediatric Dosage", "د ماشومانو دوز",
                legacy?.pediatricNotes?.en?.plus(" Always verify weight-based mg/kg & max dose.") ?: "Pediatric and neonatal dosing must NEVER be guessed. $UNVERIFIED_DATA_EN",
                legacy?.pediatricNotes?.ps ?: "د ماشومانو دوز هېڅکله مه اټکلوئ. $UNVERIFIED_DATA_PS",
                requiresSourceVerification = true),
            MedicineSectionItem(10, "Timing & Administration", "د استعمال وخت او طریقه",
                tpl.timingEn, tpl.timingPs),
            MedicineSectionItem(11, "Treatment Duration", "د درملنې موده",
                "Duration depends on diagnosis, severity, culture/lab response, and comorbidities. Never stop chronic life-sustaining or seizure/cardiac medicines abruptly. $UNVERIFIED_DATA_EN",
                "موده د ناروغۍ شدت او لابراتوار پورې اړه لري؛ اوږدمهاله درمل ناڅاپه مه بندوئ. $UNVERIFIED_DATA_PS",
                requiresSourceVerification = true),
            MedicineSectionItem(12, "Pharmacokinetics (ADME)", "فارماکوکایڼیټیک",
                tpl.pkEn, tpl.pkPs),
            MedicineSectionItem(13, "Side Effects", "جانبي عوارض",
                if (legacy != null) "Common: ${legacy.sideEffects.en} | Serious: ${legacy.seriousAdverse.en}" else tpl.sideEffectsEn,
                if (legacy != null) "عام: ${legacy.sideEffects.ps} | خطرناک: ${legacy.seriousAdverse.ps}" else tpl.sideEffectsPs),
            MedicineSectionItem(14, "Contraindications", "د استعمال منع موارد",
                legacy?.contraindications?.en ?: "Known severe hypersensitivity to ${med.genericName} or excipients; review organ-failure & age exclusions in official labeling.",
                legacy?.contraindications?.ps ?: "د ${med.genericName} سره شدید حساسیت؛ نور موارد په رسمي لارښود کې وګورئ."),
            MedicineSectionItem(15, "Drug Interactions", "د درملو تعاملات",
                interactionTextEn, interactionTextPs),
            MedicineSectionItem(16, "Special Populations", "ځانګړي نفوس (حمل/شیدې/زاړه)",
                legacy?.pregnancyNotes?.en?.plus(" Also evaluate breastfeeding, elderly frailty, hepatic & renal function.") ?: "Evaluate pregnancy, lactation, elderly sensitivity, liver, and kidney function using current authoritative references before prescribing.",
                legacy?.pregnancyNotes?.ps ?: "په حمل، شیدو ورکولو، زړو، ځیګر او پښتورګو ناروغیو کې د متخصصې سرچینې تایید اړین دی."),
            MedicineSectionItem(17, "Precautions", "احتیاطي تدابیر",
                "Verify identity, allergies, indication, dose/concentration, route, and renal/hepatic baseline before administration.",
                "د ورکولو مخکې د ناروغ هویت، حساسیت، دوز، غلظت او پښتورګو/ځیګر حالت وګورئ."),
            MedicineSectionItem(18, "Overdose", "زیات خوړل / زهریت",
                tpl.overdoseEn, tpl.overdosePs),
            MedicineSectionItem(19, "Missed Dose", "هېر شوی دوز",
                tpl.missedDoseEn, tpl.missedDosePs),
            MedicineSectionItem(20, "Nursing Responsibilities", "د نرس مسوولیتونه",
                legacy?.nursingResponsibilities?.en ?: "Apply 5 Rights + allergy check before administration; observe response during/after therapy; document time/dose/route; escalate adverse events promptly.",
                legacy?.nursingResponsibilities?.ps ?: "د ۵ حقونو او حساسیت چک ترسره کړئ؛ د درملو وروسته ناروغ وڅارئ، ثبت یې کړئ او خطرناکه نښه ژر خبر کړئ."),
            MedicineSectionItem(21, "Patient Education", "د ناروغ روزنه",
                legacy?.patientCounseling?.en ?: "Follow exact schedule, never share medicines, report rash/shortness of breath/severe bleeding, and store safely away from children.",
                legacy?.patientCounseling?.ps ?: "درمل په سم وخت وخورئ، بل چا ته یې مه ورکوئ، د حساسیت/ساه لنډۍ/وینې بهیدنې پر مهال سمدلاسه ډاکټر ته لاړ شئ، او له ماشومانو یې لرې وساتئ."),
            MedicineSectionItem(22, "Monitoring", "کلینیکي څارنه",
                tpl.monitoringEn, tpl.monitoringPs),
            MedicineSectionItem(23, "Storage", "ساتنه",
                tpl.storageEn, tpl.storagePs),
            MedicineSectionItem(24, "Special Warnings", "ځانګړي خبرداري",
                buildString {
                    if (med.isHighAlert) append("HIGH-ALERT MEDICATION (ISMP class risk): independent double-check required. ")
                    if (med.hasBlackBoxWarning) append("BOXED WARNING EXISTS on official regulatory label — review before use. ")
                    append("Prevent look-alike/sound-alike (LASA) errors by reading generic name + strength + concentration aloud.")
                },
                buildString {
                    if (med.isHighAlert) append("لوړ خطر لرونکی درمل: دوه مسلکي کسان باید تایید کړي. ")
                    if (med.hasBlackBoxWarning) append("رسمي تور بکس خبرداری لري — حتما یې ولولئ. ")
                    append("د ورته نوم لرونکو درملو (LASA) غلطۍ مخنیوي لپاره نوم او غلظت بشپړ ولولئ.")
                }),
            MedicineSectionItem(25, "Comparison", "له ورته درملو سره پرتله",
                "Compare ${med.genericName} against other agents in ${cat.labelEn} on efficacy, dosing interval, renal adjustment, cost, and safety profile using the Comparison tool.",
                "${med.genericName} د ${cat.labelPs} د نورو درملو سره د اغېز، عوارضو، او پښتورګو د خوندیتوب له مخې د پرتلې په وسیله وګورئ."),
            MedicineSectionItem(26, "Clinical Example (Fictional)", "فرضي کلینیکي بېلګه",
                "Fictional teaching scenario: Before administering ${med.genericName} for an approved indication in ${cat.labelEn}, the nurse verifies allergy history, baseline vitals, renal/hepatic labs when required, and checks the label concentration twice with a colleague if High-Alert. (Educational example only — not a prescription.)",
                "فرضي تعلیمي بېلګه: د ${med.genericName} ورکولو مخکې نرس د حساسیت سابقه، حیاتي نښې، اړین لابراتوار، او د بوتل غلظت دوه ځله چک کوي. (یوازې تعلیمي بېلګه — نسخه نه ده.)"),
            MedicineSectionItem(27, "Medical Diagrams", "طبي ډیاګرامونه",
                "Includes 2D Mechanism of Action (${cat.diagramMode}), Pharmacokinetic Plasma Curve (${tpl.pkCurve}), and Administration Route Bioavailability schematics below. Clearly labeled as 2D educational diagrams — NOT 3D models or clinical photographs.",
                "لاندې ۲D تعلیمي ډیاګرامونه (د عمل میکانیزم، د وینې غلظت گراف، او د ورکولو لارې) شامل دي."),
            MedicineSectionItem(28, "English Medical Terminology", "انګلیسي اصطلاحات + پښتو",
                "Key terms paired with simple Afghan Pashto explanations are displayed in the terminology chips below.",
                "اړینې طبي اصطلاحات له ساده پښتو تشریح سره لاندې ښودل شوې دي."),
            MedicineSectionItem(29, "Knowledge Assessment (5 Qs)", "د پوهې ارزونه (۵ پوښتنې)",
                "Complete the 5 interactive MCQ questions below covering mechanism, nursing checks, safety warnings, interactions, and administration.",
                "لاندې ۵ پوښتنې حل کړئ تر څو خپله پوهه وازمایئ."),
            MedicineSectionItem(30, "References", "معتبرې سرچینې",
                "Primary: $refPrimary ($refUrl) • Reviewed: $reviewed • Secondary: FDA DailyMed & MedlinePlus. Evidence limitation: confirm current local protocols & exact doses before clinical care.",
                "سرچینه: $refPrimary • بیاکتنه: $reviewed • د دقیق دوز لپاره تل تازه رسمي لارښود وګورئ.")
        )

        val terms = listOf(
            MedicineTerminologyPair("Mechanism of Action", "د عمل میکانیزم"),
            MedicineTerminologyPair("Side Effects", "جانبي عوارض"),
            MedicineTerminologyPair("Contraindications", "د استعمال منع موارد"),
            MedicineTerminologyPair("Drug Interactions", "د درملو تعاملات"),
            MedicineTerminologyPair("Dosage", "د درملو اندازه"),
            MedicineTerminologyPair("Administration", "د درملو ورکولو طریقه"),
            MedicineTerminologyPair("Frequency", "د استعمال تکرار"),
            MedicineTerminologyPair("Duration", "د استعمال موده")
        )

        val quizzes = listOf(
            MedicineQuizItem(
                "${med.id}_q1",
                BiText("Which therapeutic category does ${med.genericName} belong to?", "${med.genericName} په کومه درملنې ډله پورې اړه لري؟"),
                listOf(
                    BiText(cat.labelEn, cat.labelPs),
                    BiText(if (cat != MedicineCategoryCode.VACCINES) "Vaccines & Immunization" else "NSAIDs", if (cat != MedicineCategoryCode.VACCINES) "واکسینونه" else "NSAIDs"),
                    BiText(if (cat != MedicineCategoryCode.ANTIDOTES) "Antidotes & Poisoning" else "Antihistamines", if (cat != MedicineCategoryCode.ANTIDOTES) "تریاق" else "د حساسیت ضد")
                ),
                0,
                BiText("${med.genericName} is classified under ${cat.labelEn} (${med.drugClass}).", "${med.genericName} د ${cat.labelPs} له ډلې دی."),
                "MECHANISM"
            ),
            MedicineQuizItem(
                "${med.id}_q2",
                BiText("Before administering ${med.genericName}, what MUST the nurse verify FIRST?", "د ${med.genericName} تر ورکولو مخکې نرس باید لومړی څه تایید کړي؟"),
                listOf(
                    BiText("Patient identity, allergies, indication & exact dose/route", "د ناروغ هویت، حساسیت، دوز او طریقه"),
                    BiText("Skip checking if the patient looks comfortable", "که ناروغ آرام وي چک مه کوئ"),
                    BiText("Guess the dose from memory", "دوز له حافظې اټکل کړئ")
                ),
                0,
                BiText("The 5 Rights + allergy verification prevent fatal medication errors.", "د ۵ حقونو او حساسیت چک د غلطۍ مخه نیسي."),
                "NURSING"
            ),
            MedicineQuizItem(
                "${med.id}_q3",
                BiText("Is ${med.genericName} flagged as a High-Alert medication in this academy?", "آیا ${med.genericName} په دې اکاډمۍ کې لوړ خطر لرونکی درمل نښه شوی؟"),
                if (med.isHighAlert) listOf(
                    BiText("Yes — independent double-check required", "هو — د دوو کسانو تایید اړین دی"),
                    BiText("No — routine unsupervised use", "نه — پرته له څارنې")
                ) else listOf(
                    BiText("Standard vigilance (still verify dose, allergy & interactions)", "عادي احتیاط (مګر دوز او حساسیت بیا هم چک کړئ)"),
                    BiText("Never check patient allergies", "هېڅکله حساسیت مه ګورئ")
                ),
                0,
                BiText(
                    if (med.isHighAlert) "High-alert medicines carry heightened risk of severe harm if used in error."
                    else "Even standard-risk medicines require verified dosing and allergy checks.",
                    if (med.isHighAlert) "لوړ خطر لرونکي درمل سخت زیان رسولی شي."
                    else "هر درمل سم دوز او حساسیت چک ته اړتیا لري."
                ),
                "SAFETY"
            ),
            MedicineQuizItem(
                "${med.id}_q4",
                BiText("If a patient misses a dose of ${med.genericName}, what is the safest general rule?", "که د ${med.genericName} یو دوز هېر شي، تر ټولو خوندي قاعده څه ده؟"),
                listOf(
                    BiText("Never double the next dose; check official missed-dose instructions", "هېڅکله دوه چنده مه خورئ؛ رسمي لارښود وګورئ"),
                    BiText("Always take triple the dose immediately", "سمدلاسه درې چنده وخورئ"),
                    BiText("Stop all prescribed medicines permanently", "ټول درمل تل لپاره بند کړئ")
                ),
                0,
                BiText("Double dosing increases toxicity and overdose risk.", "دوه چنده دوز د زهریت خطر زیاتوي."),
                "ADMINISTRATION"
            ),
            MedicineQuizItem(
                "${med.id}_q5",
                BiText("Where should exact quantitative adult/pediatric dosing for ${med.genericName} be confirmed?", "د ${med.genericName} دقیق دوز باید له کوم ځایه تایید شي؟"),
                listOf(
                    BiText("Authoritative references (WHO EML, FDA DailyMed, BNF/NHS) & prescriber", "معتبرې سرچینې (WHO/FDA/BNF) او ډاکټر"),
                    BiText("Unverified social media posts", "ټولنیزې شبکې"),
                    BiText("Another patient's old bottle", "د بل ناروغ زوړ بوتل")
                ),
                0,
                BiText("Offline educational apps never replace authoritative, patient-specific dosing references.", "دقیق دوز تل له معتبرې سرچینې تایید کړئ."),
                "INTERACTION"
            )
        )

        return CompleteMedicineProfile(
            medicineId = med.id,
            genericName = med.genericName,
            brandNames = med.brandNames,
            namePs = med.namePs,
            drugClass = med.drugClass,
            category = cat,
            atcCode = med.atcCode,
            isHighAlert = med.isHighAlert,
            hasBlackBoxWarning = med.hasBlackBoxWarning,
            isCoreDetailed = med.isCoreDetailed,
            legacyDrugId = med.legacyDrugId,
            routes = med.routes,
            forms = med.forms,
            reviewedDate = reviewed,
            referenceName = refPrimary,
            referenceUrl = refUrl,
            sections = sections,
            terminology = terms,
            quizzes = quizzes,
            pkCurveType = tpl.pkCurve
        )
    }
}
