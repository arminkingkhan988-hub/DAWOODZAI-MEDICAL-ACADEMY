package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DrugInteractionRule
import com.example.data.model.InteractionSeverity

/**
 * Curated, evidence-based drug-drug, drug-food, and drug-alcohol interaction learning database.
 * Grounded in WHO, FDA DailyMed, NHS/BNF, and Stockley-level clinical pharmacology principles.
 */
object DrugInteractionEngine {

    val rules: List<DrugInteractionRule> = listOf(
        DrugInteractionRule(
            "int_nitrate_pde5", "nitroglycerin", "sildenafil", "Nitroglycerin / Nitrates", "Sildenafil / Tadalafil (PDE-5i)",
            InteractionSeverity.CONTRAINDICATED,
            BiText("Additive cGMP-mediated systemic vasodilation.", "د رګونو د پراخوالي ګډ او سخت اغېز."),
            BiText("Severe refractory hypotension, myocardial ischemia, death.", "ډېر ټیټ فشار، د زړه حمله او مړینه."),
            BiText("Strictly contraindicated together. Verify nitrate-free window.", "په کلکه منع دي. یوځای هېڅکله مه ورکوئ."),
            "FDA DailyMed / AHA"
        ),
        DrugInteractionRule(
            "int_warfarin_nsaid", "warfarin", "ibuprofen", "Warfarin", "Ibuprofen / NSAIDs",
            InteractionSeverity.MAJOR,
            BiText("Platelet inhibition + gastric mucosal injury + CYP displacement.", "معدې زخم + پلېټلیټ کموالی + وارفارین اغېز لوړېدل."),
            BiText("Life-threatening GI and systemic hemorrhage.", "د معدې او بدن شدیده وینه بهیدنه."),
            BiText("Avoid combination; use paracetamol cautiously & monitor INR closely.", "ډډه وکړئ؛ که اړتیا وي INR کلک وڅارئ."),
            "NHS / BNF"
        ),
        DrugInteractionRule(
            "int_warfarin_amiodarone", "warfarin", "amiodarone", "Warfarin", "Amiodarone",
            InteractionSeverity.MAJOR,
            BiText("CYP2C9 and CYP3A4 inhibition slows warfarin clearance.", "د وارفارین میتابولیزم ورو کوي."),
            BiText("Markedly elevated INR and severe bleeding risk.", "INR ډېر لوړېږي — د وینې بهیدنې خطر."),
            BiText("Clinician typically reduces warfarin dose & monitors INR frequently.", "د متخصص له مخې دوز تنظیم او INR وڅارئ."),
            "FDA DailyMed"
        ),
        DrugInteractionRule(
            "int_warfarin_tmpsmx", "warfarin", "trimethoprim", "Warfarin", "Co-trimoxazole (TMP-SMX)",
            InteractionSeverity.MAJOR,
            BiText("Potent CYP2C9 inhibition + protein binding displacement.", "وارفارین په وینه کې زیاتوي."),
            BiText("Sudden INR spike and bleeding within days.", "په څو ورځو کې INR ډېر لوړېږي."),
            BiText("Prefer alternative antibiotic if possible; recheck INR within 2–3 days.", "بدیل انټي بیوتیک غوره دی؛ INR ژر وګورئ."),
            "BNF / FDA"
        ),
        DrugInteractionRule(
            "int_warfarin_metro", "warfarin", "metronidazole", "Warfarin", "Metronidazole",
            InteractionSeverity.MAJOR,
            BiText("Inhibits CYP2C9 metabolism of S-warfarin.", "د وارفارین ماتول بندوي."),
            BiText("Significantly increased INR & hemorrhage risk.", "د وینې بهیدنې لوړ خطر."),
            BiText("Avoid or monitor INR closely with prescriber adjustment.", "INR وڅارئ یا بدیل وټاکئ."),
            "FDA DailyMed"
        ),
        DrugInteractionRule(
            "int_warfarin_rifampin", "warfarin", "rifampicin", "Warfarin", "Rifampicin (Rifampin)",
            InteractionSeverity.MAJOR,
            BiText("Potent CYP450 induction accelerates warfarin breakdown.", "د وارفارین اغېز ډېر ژر کموي."),
            BiText("Loss of anticoagulation — stroke/DVT/PE clotting risk.", "د وینې لخته کېدو خطر."),
            BiText("Frequent INR checks during initiation and stopping rifampicin.", "د INR دوامداره څارنه اړینه ده."),
            "WHO / FDA"
        ),
        DrugInteractionRule(
            "int_triple_whammy", "enalapril", "ibuprofen", "ACE Inhibitor / ARB (Enalapril, Losartan)", "NSAID (Ibuprofen, Naproxen, Diclofenac)",
            InteractionSeverity.MAJOR,
            BiText("NSAID constricts afferent arteriole while ACEi dilates efferent arteriole.", "د پښتورګو وینه کموي."),
            BiText("Acute kidney injury (AKI), especially with diuretics ('Triple Whammy')!", "د پښتورګو حاده ناکامي — په ځانګړې توګه له ادرار راوړونکو سره."),
            BiText("Avoid NSAIDs in CKD/HF; monitor creatinine & potassium.", "په CKD/فشار کې NSAID مه ورکوئ؛ Cr/K+ وڅارئ."),
            "NICE / NHS"
        ),
        DrugInteractionRule(
            "int_ace_spiro", "enalapril", "spironolactone", "ACE Inhibitor / ARB", "Spironolactone / K+ Supplements",
            InteractionSeverity.MAJOR,
            BiText("Both reduce aldosterone-mediated renal potassium excretion.", "دواړه په وینه کې پوټاشیم ساتي."),
            BiText("Severe hyperkalemia → lethal ventricular arrhythmias.", "لوړ پوټاشیم → خطرناکه د زړه بې نظمي."),
            BiText("Monitor serum K+ and eGFR closely at baseline and after dose change.", "پوټاشیم (K+) او eGFR په منظم ډول وڅارئ."),
            "AHA / ESC"
        ),
        DrugInteractionRule(
            "int_digoxin_amio", "digoxin", "amiodarone", "Digoxin", "Amiodarone",
            InteractionSeverity.MAJOR,
            BiText("P-glycoprotein inhibition doubles digoxin serum levels.", "په وینه کې ډیګوکسین دوه چنده کوي."),
            BiText("Digoxin toxicity (nausea, yellow vision, lethal arrhythmia).", "د ډیګوکسین زهریت او بې نظمي."),
            BiText("Check digoxin level, ECG, K+, and clinician dose reduction.", "د ډیګوکسین کچه، ECG او K+ وڅارئ."),
            "FDA DailyMed"
        ),
        DrugInteractionRule(
            "int_digoxin_furosemide", "digoxin", "furosemide", "Digoxin", "Furosemide / Thiazides",
            InteractionSeverity.MAJOR,
            BiText("Loop/thiazide diuretics cause hypokalemia sensitizing myocardium to digoxin.", "کم پوټاشیم د ډیګوکسین زهریت ډېروي."),
            BiText("Severe arrhythmias even at normal digoxin levels.", "حتی په عادي کچه خطرناکه بې نظمي."),
            BiText("Monitor K+ & Mg2+ closely; correct deficiencies promptly.", "پوټاشیم او مګنیزیم سم وساتئ."),
            "BNF / AHA"
        ),
        DrugInteractionRule(
            "int_opioid_bzd", "morphine", "diazepam", "Opioids (Morphine, Tramadol, Fentanyl)", "Benzodiazepines (Diazepam, Lorazepam)",
            InteractionSeverity.CONTRAINDICATED,
            BiText("Synergistic CNS & medullary respiratory depression.", "د تنفس مرکز دواړه په ګډه بندوي."),
            BiText("Profound sedation, coma, respiratory arrest, death (FDA Boxed Warning).", "ساه درېدل، کوما او مړینه (FDA خبرداری)."),
            BiText("Avoid concurrent prescribing whenever possible; monitor SpO2 & keep naloxone ready.", "ډډه وکړئ؛ SpO2 وڅارئ او نالوکسون چمتو ولرئ."),
            "FDA Boxed Warning"
        ),
        DrugInteractionRule(
            "int_macrolide_qt", "azithromycin", "amiodarone", "Macrolides (Azithromycin, Clarithromycin)", "QT-Prolonging Drugs (Amiodarone, Haloperidol)",
            InteractionSeverity.MAJOR,
            BiText("Additive blockade of cardiac hERG potassium channels.", "د زړه QT واټن اوږدوي."),
            BiText("Torsades de Pointes ventricular arrhythmia.", "ژوند ګواښونکی Torsades de Pointes."),
            BiText("Review ECG/QTc, K+/Mg2+, or choose non-QT-prolonging antibiotic.", "ECG/QTc او الکترولیتونه وګورئ."),
            "FDA / CredibleMeds"
        ),
        DrugInteractionRule(
            "int_ssri_maoi", "sertraline", "phenelzine", "SSRIs / SNRIs / Tramadol / Linezolid", "MAOIs (Phenelzine, Tranylcypromine)",
            InteractionSeverity.CONTRAINDICATED,
            BiText("Excessive synaptic serotonin accumulation.", "په مغز کې سیروټونین ډېر زیاتېږي."),
            BiText("Life-threatening serotonin syndrome (hyperthermia, clonus, agitation).", "خطرناکه سیروټونین سنډروم."),
            BiText("Strictly contraindicated — requires specialist washout period.", "په کلکه منع دي."),
            "FDA / NICE"
        ),
        DrugInteractionRule(
            "int_gent_furo", "gentamicin", "furosemide", "Aminoglycosides (Gentamicin, Amikacin)", "Loop Diuretics (Furosemide)",
            InteractionSeverity.MAJOR,
            BiText("Additive nephrotoxicity and cochlear ototoxicity.", "پښتورګو او غوږ ته ګډ زیان."),
            BiText("Irreversible hearing loss and acute kidney injury.", "دایمي کوڼوالی او پښتورګو ناکامي."),
            BiText("Avoid when possible; monitor creatinine, trough levels, and hearing.", "کریاټینین او غوږ څارنه اړینه ده."),
            "BNF / WHO"
        ),
        DrugInteractionRule(
            "int_metro_alcohol", "metronidazole", "alcohol", "Metronidazole / Tinidazole", "Alcohol",
            InteractionSeverity.MAJOR,
            BiText("Suspected disulfiram-like aldehyde accumulation reaction.", "سخت زړه بدوالی، کانګې او د مخ سوروالی."),
            BiText("Flushing, severe vomiting, headache, tachycardia.", "ډېر بد عکس العمل."),
            BiText("Avoid alcohol during therapy and for 48–72 hours after finishing.", "د درملو او ۳ ورځو وروسته الکول مه کاروئ."),
            "NHS / MedlinePlus"
        ),
        DrugInteractionRule(
            "int_rifampin_ocp", "rifampicin", "levonorgestrel", "Rifampicin", "Combined / Progestin Contraceptives",
            InteractionSeverity.MAJOR,
            BiText("Strong hepatic enzyme induction clears contraceptive hormones.", "د حمل مخنیوي هورمونونه ژر ختموي."),
            BiText("Contraceptive failure and unintended pregnancy.", "د حمل مخنیوي ناکامي."),
            BiText("Use reliable backup non-hormonal contraception (e.g., condoms / IUD).", "اضافي خوندي طریقه وکاروئ."),
            "WHO MEC"
        ),
        DrugInteractionRule(
            "int_cipro_dairy", "ciprofloxacin", "calcium", "Fluoroquinolones (Ciprofloxacin, Levofloxacin)", "Calcium / Iron / Mg-Al Antacids",
            InteractionSeverity.MODERATE,
            BiText("Divalent cations chelate fluoroquinolone in the gut.", "په معده کې انټي بیوتیک جذب بندوي."),
            BiText("Reduced absorption → antibiotic treatment failure.", "د درملو کم جذب او د انتان نه سمېدل."),
            BiText("Separate dosing by at least 2 hours before or 6 hours after cations.", "لږ تر لږه ۲–۶ ساعته واټن وساتئ."),
            "FDA DailyMed"
        ),
        DrugInteractionRule(
            "int_methotrexate_nsaid", "methotrexate", "ibuprofen", "Methotrexate", "NSAIDs (Ibuprofen, Naproxen)",
            InteractionSeverity.MAJOR,
            BiText("Decreased renal tubular secretion raises methotrexate levels.", "میتوټریکسېټ په بدن کې راټولېږي."),
            BiText("Severe myelosuppression, mucositis, hepatorenal toxicity.", "د وینې حجرو کمېدل او زهریت."),
            BiText("Avoid unapproved NSAIDs; monitor CBC, LFTs, creatinine.", "CBC، ځیګر او پښتورګي کلک وڅارئ."),
            "FDA / BNF"
        ),
        DrugInteractionRule(
            "int_lithium_nsaid", "lithium", "ibuprofen", "Lithium Carbonate", "NSAIDs / Thiazides / ACEi",
            InteractionSeverity.MAJOR,
            BiText("Reduces renal lithium clearance markedly.", "د لیتیم کچه په وینه کې لوړوي."),
            BiText("Lithium toxicity (coarse tremor, confusion, seizures, coma).", "د لیتیم سخت زهریت."),
            BiText("Avoid combination or monitor serum lithium levels tightly.", "د لیتیم وینې کچه کلکه وڅارئ."),
            "NICE / FDA"
        ),
        DrugInteractionRule(
            "int_aspirin_ibu", "aspirin", "ibuprofen", "Aspirin (Low-Dose)", "Ibuprofen",
            InteractionSeverity.MODERATE,
            BiText("Ibuprofen blocks COX-1 binding site before aspirin can acetylate platelets.", "د اسپرین زړه-ساتونکی اغېز بندوي."),
            BiText("Reduced cardioprotection + higher GI bleeding risk.", "د زړه محافظت کمېږي + معده وینه کوي."),
            BiText("Avoid routine ibuprofen with daily low-dose aspirin.", "د اسپرین سره ibuprofen ډډه وکړئ."),
            "FDA Safety Comm."
        ),
        DrugInteractionRule(
            "int_valproate_carbapenem", "valproate", "meropenem", "Sodium Valproate", "Carbapenems (Meropenem, Ertapenem)",
            InteractionSeverity.MAJOR,
            BiText("Rapidly drops serum valproate concentrations by 60–90%.", "په وینه کې والپروېټ ډېر ژر کموي."),
            BiText("Breakthrough seizures and status epilepticus.", "ناڅاپي د مرګي حملې."),
            BiText("Avoid combination; switch antibiotic or add alternative AED.", "یوځای کارولو څخه ډډه وکړئ."),
            "FDA / EMA"
        ),
        DrugInteractionRule(
            "int_metformin_contrast", "metformin", "contrast", "Metformin", "IV Iodinated Contrast Media",
            InteractionSeverity.MAJOR,
            BiText("Risk of transient contrast-associated AKI trapping metformin.", "د پښتورګو د کم فعالیت خطر."),
            BiText("Rare but serious lactic acidosis.", "لکټیک اسیډوزس خطر."),
            BiText("Follow hospital eGFR protocol for holding/restarting metformin.", "د eGFR له مخې د روغتون پروتوکول تعقیب کړئ."),
            "ACR / FDA"
        ),
        DrugInteractionRule(
            "int_statin_clarithro", "simvastatin", "clarithromycin", "Simvastatin / Atorvastatin", "Clarithromycin / Strong CYP3A4i",
            InteractionSeverity.CONTRAINDICATED,
            BiText("Severe CYP3A4 inhibition increases statin blood levels dramatically.", "د سټاټین کچه ډېره لوړوي."),
            BiText("Myopathy and life-threatening rhabdomyolysis.", "د عضلاتو ویجاړېدل (Rhabdomyolysis)."),
            BiText("Hold simvastatin or choose azithromycin instead.", "سیمواسټاټین ودروئ یا ازیټرومایسین وټاکئ."),
            "FDA DailyMed"
        ),
        DrugInteractionRule(
            "int_levothyroxine_iron", "levothyroxine", "ferrous", "Levothyroxine", "Iron / Calcium Supplements",
            InteractionSeverity.MODERATE,
            BiText("Intestinal binding reduces levothyroxine absorption.", "په معده کې جذب کموي."),
            BiText("Persistent hypothyroidism despite taking tablets.", "تایرایډ بېرته ټیټ پاتې کېږي."),
            BiText("Separate levothyroxine by at least 4 hours from iron/calcium.", "لږ تر لږه ۴ ساعته واټن وساتئ."),
            "ATA / NHS"
        ),
        DrugInteractionRule(
            "int_spiro_warfarin_k", "warfarin", "vitamin k", "Warfarin", "Vitamin K / Green Leafy Diet / St John's Wort",
            InteractionSeverity.MODERATE,
            BiText("Vitamin K opposes warfarin synthesis of clotting factors.", "د وارفارین اغېز کموي."),
            BiText("Unstable INR and clotting risk.", "INR بې ثباته کېږي."),
            BiText("Keep dietary Vitamin K consistent daily; avoid herbal St John's Wort.", "شنه خواړه ثابت وخورئ؛ بوټي مه کاروئ."),
            "NHS / MedlinePlus"
        ),
        DrugInteractionRule(
            "int_ssri_stjohns", "sertraline", "st john", "SSRIs / SNRIs", "St John's Wort (Herbal)",
            InteractionSeverity.MAJOR,
            BiText("Additive serotonergic effect.", "د سیروټونین ډېروالی."),
            BiText("Serotonin syndrome risk.", "د سیروټونین سنډروم خطر."),
            BiText("Avoid herbal St John's Wort with prescription antidepressants.", "له بوټي درملو ډډه وکړئ."),
            "NCCIH / NHS"
        ),
        DrugInteractionRule(
            "int_clopidogrel_omeprazole", "clopidogrel", "omeprazole", "Clopidogrel", "Omeprazole / Esomeprazole",
            InteractionSeverity.MODERATE,
            BiText("CYP2C19 inhibition slows conversion of clopidogrel to active form.", "د کلوپیدوګریل فعالېدل کموي."),
            BiText("Potentially reduced antiplatelet protection.", "د پلېټلیټ ضد اغېز کمېدی شي."),
            BiText("Prefer pantoprazole when GI gastroprotection is needed.", "د اړتیا په صورت کې pantoprazole غوره دی."),
            "FDA Safety Comm."
        ),
        DrugInteractionRule(
            "int_grapefruit_ccb", "amlodipine", "grapefruit", "Amlodipine / Nifedipine / Statins", "Grapefruit Juice (Food)",
            InteractionSeverity.MODERATE,
            BiText("Intestinal CYP3A4 inhibition raises oral bioavailability.", "د درملو کچه په وینه کې لوړوي."),
            BiText("Excessive hypotension, dizziness, or statin myopathy.", "ټیټ فشار یا د عضلو درد."),
            BiText("Avoid large amounts of grapefruit juice with affected drugs.", "د ګریپ فروټ جوس څخه ډډه وکړئ."),
            "FDA Consumer Guide"
        ),
        DrugInteractionRule(
            "int_insulin_beta", "insulin", "propranolol", "Insulin / Sulfonylureas", "Non-selective Beta Blockers (Propranolol)",
            InteractionSeverity.MODERATE,
            BiText("Masks tremor/palpitations warning signs of hypoglycemia (sweating persists).", "د کم شکر لړزه او تېز ضربان پټوي."),
            BiText("Delayed recognition of severe hypoglycemia.", "د کم شکر ناوخته پېژندل."),
            BiText("Educate patients to watch sweating & check capillary glucose.", "د خولو او شکر چک لارښوونه ورکړئ."),
            "ADA / BNF"
        ),
        DrugInteractionRule(
            "int_carb_ocp", "carbamazepine", "levonorgestrel", "Carbamazepine / Phenytoin", "Oral Contraceptives / DOACs",
            InteractionSeverity.MAJOR,
            BiText("Enzyme induction dramatically decreases plasma drug levels.", "د درملو کچه ډېره کموي."),
            BiText("Contraceptive failure or reduced anticoagulant protection.", "د درملو ناکامي."),
            BiText("Consult specialist for non-interacting alternatives.", "بدیلې لارې وټاکئ."),
            "WHO / FDA"
        ),
    )

    fun checkPair(drugA: String, drugB: String): List<DrugInteractionRule> {
        val a = drugA.trim().lowercase()
        val b = drugB.trim().lowercase()
        if (a.isEmpty() || b.isEmpty()) return emptyList()
        return rules.filter { r ->
            val matchAB = a.contains(r.drugAKeyword) && b.contains(r.drugBKeyword)
            val matchBA = b.contains(r.drugAKeyword) && a.contains(r.drugBKeyword)
            matchAB || matchBA
        }
    }

    fun findForDrug(drugName: String): List<DrugInteractionRule> {
        val q = drugName.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        return rules.filter {
            q.contains(it.drugAKeyword) || q.contains(it.drugBKeyword) ||
                it.drugADisplay.lowercase().contains(q) || it.drugBDisplay.lowercase().contains(q)
        }
    }

    fun searchRules(query: String): List<DrugInteractionRule> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return rules
        return rules.filter {
            it.drugADisplay.lowercase().contains(q) ||
                it.drugBDisplay.lowercase().contains(q) ||
                it.mechanism.en.lowercase().contains(q) ||
                it.mechanism.ps.contains(q) ||
                it.clinicalRisk.en.lowercase().contains(q)
        }
    }
}
