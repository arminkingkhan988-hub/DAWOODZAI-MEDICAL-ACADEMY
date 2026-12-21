package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DeepLabExtra
import com.example.data.model.DeepMicrobeExtra
import com.example.data.model.DeepNursingExtra
import com.example.data.model.DeepOrganExtra
import com.example.data.model.LessonVisual

object DeepContentSupplements {

    fun organExtra(id: String): DeepOrganExtra {
        val defaultVisuals = listOf(
            LessonVisual(
                id = "org_patho", visualKey = "diagram_patho_flow",
                title = BiText("Clinical Disease Progression", "د ناروغۍ د پرمختګ دوره"),
                caption = BiText("How organ injury progresses from etiology to clinical intervention.", "څنګه د غړي زیان له لامل څخه تر درملنې پرمخ ځي."),
                partExplanations = listOf(
                    BiText("Identify underlying cause early to halt tissue damage.", "د نسجي زیان مخنیوي لپاره لامل ژر وپېژنئ."),
                    BiText("Timely nursing & medical support restores homeostasis.", "په وخت پاملرنه د بدن توازن ساتي.")
                ),
                isPendingHighRes = true
            )
        )
        return when (id) {
            "heart" -> DeepOrganExtra(
                shapeAndSize = BiText(
                    "Roughly the size of a clenched fist (~12 cm long × 8–9 cm wide; ~250–300 g in adult females, ~300–350 g in adult males).",
                    "تقریبا د تړلي موټی په اندازه (~۱۲ سانتي متره اوږد، ~۲۵۰–۳۵۰ ګرامه)."
                ),
                tissueStructure = BiText(
                    "Three layers: outer epicardium (serous pericardium), thick striated myocardium (intercalated discs for synchronized contraction), and smooth inner endocardium (lines chambers & valves).",
                    "درې طبقې: بهرنۍ ایپي کارډیم، منځنۍ پنډه عضله (Myocardium)، او داخلي همواره انډوکارډیم."
                ),
                visuals = listOf(
                    LessonVisual(
                        "h_main", "img_anatomy_heart",
                        BiText("Chambers, Valves & Great Vessels", "د زړه خونې، والونه او لوی رګونه"),
                        BiText("Detailed anterior cutaway showing blood flow from vena cava to aorta.", "مخکنۍ پرې شوې برخه چې د وینې جریان ښیي."),
                        listOf(
                            BiText("Right Atrium/Ventricle: Deoxygenated blood → Lungs.", "ښي اذین/بطن: بې اکسیجنه وینه ← سږو ته."),
                            BiText("Left Atrium/Ventricle: Oxygenated blood → Body.", "کیڼ اذین/بطن: اکسیجنه وینه ← بدن ته.")
                        )
                    ),
                    LessonVisual(
                        "h_cond", "diagram_conduction",
                        BiText("Electrical Conduction System", "د زړه برقي سیستم"),
                        BiText("Specialized autorhythmic cells synchronize every heartbeat.", "ځانګړې برقي حجرې هر ضربان همغږی کوي."),
                        listOf(
                            BiText("SA Node fires 60–100/min (primary pacemaker).", "SA Node په دقیقه کې ۶۰–۱۰۰ ضربان جوړوي."),
                            BiText("AV Node delays ~0.1s allowing full ventricular filling.", "AV Node لږ ځنډ ورکوي چې بطنونه ډک شي."),
                            BiText("Purkinje fibers contract both ventricles rapidly from apex up.", "Purkinje ریشې بطنونه یوځای پمپ کوي.")
                        ),
                        isPendingHighRes = true
                    )
                )
            )
            "lungs" -> DeepOrganExtra(
                shapeAndSize = BiText(
                    "Paired spongy conical organs weighing ~1.0–1.3 kg combined; right lung slightly shorter and wider due to liver underneath.",
                    "دوه اسفنجي مخروطي غړي (~۱.۰–۱.۳ کیلوګرامه). ښي سږی لږ لنډ او پلن دی."
                ),
                tissueStructure = BiText(
                    "Pseudostratified ciliated columnar epithelium with goblet cells in airways; ultrathin Type I pneumocytes & surfactant-producing Type II pneumocytes in alveoli.",
                    "تنفسي لاره کې مژک لرونکې حجرې؛ الویولي کې د اکسیجن تبادلې نرۍ پردې او سرفکټنټ."
                ),
                visuals = listOf(
                    LessonVisual(
                        "l_main", "img_anatomy_lungs",
                        BiText("Trachea, Bronchial Tree & Lobes", "قصبة الريه، برونکای او سږي"),
                        BiText("Right 3-lobed lung, left 2-lobed lung with cardiac notch, and diaphragm.", "ښي ۳ لوپونه، کیڼ ۲ لوپونه او ډیافراګم."),
                        listOf(
                            BiText("C-shaped cartilage keeps trachea open during negative pressure.", "غضروفي حلقې د هوا لاره خلاصه ساتي."),
                            BiText("Diaphragm flattens on inspiration creating negative suction.", "ډیافراګم د ساه اخیستلو کې ښکته ځي.")
                        )
                    ),
                    LessonVisual(
                        "l_alv", "diagram_alveoli",
                        BiText("Alveolar-Capillary Gas Exchange", "د الویولي او رګ تر منځ تبادله"),
                        BiText("Diffusion driven by partial pressure gradients across ~0.5 μm respiratory membrane.", "د اکسیجن او کاربن ډای اکسایډ چټکه تبادله."),
                        listOf(
                            BiText("O2 diffuses from alveolar air into hemoglobin.", "اکسیجن له هوا څخه وینې ته ځي."),
                            BiText("CO2 diffuses out of venous blood to be exhaled.", "کاربن ډای اکسایډ بهر ته وځي.")
                        ),
                        isPendingHighRes = true
                    ),
                    LessonVisual(
                        "l_xr", "diagram_chest_xray",
                        BiText("Radiographic Concept (Air vs Consolidation)", "د اکسرې اصل (هوا او سینه بغل)"),
                        BiText("Air-filled lungs look dark; dense pneumonia exudate appears bright white.", "هوا توره ښکاري او د سینه بغل التهاب سپین ښکاري."),
                        listOf(BiText("Radiopaque heart & spine block X-rays appearing white.", "زړه او هډوکي سپین ښکاري.")),
                        isPendingHighRes = true
                    )
                )
            )
            "kidneys" -> DeepOrganExtra(
                shapeAndSize = BiText(
                    "Bean-shaped retroperitoneal organs: ~11 cm long × 6 cm wide × 3 cm thick (~130–160 g each).",
                    "د لوبیا شکله: ~۱۱ سانتي متره اوږد، ~۱۳۰–۱۶۰ ګرامه."
                ),
                tissueStructure = BiText(
                    "Outer fibrous capsule, granular renal cortex (glomeruli/PCT/DCT), inner medulla (renal pyramids & Loops of Henle), lined by transitional epithelium in pelvis/ureter.",
                    "بهرنی قشر (ګلومیرولس)، داخلي میډولا (نلونه) او یورټر."
                ),
                visuals = listOf(
                    LessonVisual(
                        "k_main", "canvas_kidney",
                        BiText("Macroscopic Kidney & Great Vessels", "د پښتورګي لوی جوړښت"),
                        BiText("Paired kidneys receiving ~20–25% of cardiac output directly from aorta.", "پښتورګي د زړه د پمپ ۲۰–۲۵٪ وینه ترلاسه کوي."),
                        listOf(BiText("Right kidney sits 1–2 cm lower because of the liver.", "ښي پښتورګی د ځیګر له امله لږ ښکته دی.")),
                        isPendingHighRes = true
                    ),
                    LessonVisual(
                        "k_nep", "diagram_nephron",
                        BiText("Microscopic Nephron Unit", "د نفرون جوړښت (~۱ میلیون)"),
                        BiText("Glomerular filtration, tubular reabsorption, and secretion regulate blood chemistry.", "تصفیه، بیا جذب او د فاضله موادو ایستل."),
                        listOf(
                            BiText("Glomerulus filters water/waste while keeping proteins/RBCs in blood.", "ګلومیرولس پروټین او حجرې ساتي."),
                            BiText("Loop of Henle concentrates urine saving body water.", "هنلي لوپ ادرار غلیظوي.")
                        ),
                        isPendingHighRes = true
                    )
                )
            )
            "brain" -> DeepOrganExtra(
                shapeAndSize = BiText(
                    "Adult brain weighs ~1.3–1.4 kg (~2% of body weight) yet consumes ~20% of resting oxygen and glucose.",
                    "وزن ~۱.۳–۱.۴ کیلوګرامه، خو د بدن ۲۰٪ اکسیجن او شکر کاروي."
                ),
                tissueStructure = BiText(
                    "~86 billion neurons supported by astrocytes, oligodendrocytes (CNS myelin), microglia, and ependymal cells forming the blood-brain barrier.",
                    "شاوخوا ۸۶ میلیارده نیورونونه او ملاتړي ګلیل حجرې."
                ),
                visuals = listOf(
                    LessonVisual(
                        "b_main", "canvas_brain",
                        BiText("Cerebral Lobes & Brainstem", "د مغز لوپونه او ساقه"),
                        BiText("Functional mapping of frontal, parietal, temporal, occipital lobes & cerebellum.", "د مغز د هرې برخې دندې."),
                        listOf(
                            BiText("Frontal: planning, speech (Broca), motor control.", "مخکینۍ: فکر، خبرې او حرکت."),
                            BiText("Occipital: visual processing.", "شاته: لید.")
                        ),
                        isPendingHighRes = true
                    ),
                    defaultVisuals.first()
                )
            )
            else -> AnatomyHistologySupplements.forOrgan(id) ?: DeepOrganExtra(
                shapeAndSize = BiText(
                    "Variable anatomical size depending on age, sex, and body habitus — see OpenStax Anatomy & Physiology 2e for exact morphometrics.",
                    "اندازه د عمر، جنس او بدن له مخې توپیر لري — د OpenStax مرجع وګورئ."
                ),
                tissueStructure = BiText(
                    "Composed of integrated epithelial, connective, muscular, and/or nervous tissues tailored to organ function.",
                    "د دندې له مخې له اپیتیل، نښلونکي، عضلاتي او عصبي نسجونو جوړ."
                ),
                visuals = defaultVisuals
            )
        }
    }

    fun microbeExtra(id: String, groupName: String): DeepMicrobeExtra {
        val visuals = when (groupName) {
            "BACTERIA" -> listOf(
                LessonVisual(
                    "mb_cell", "diagram_bacterium",
                    BiText("Prokaryotic Bacterial Cell Structure", "د باکتریا د حجرې جوړښت"),
                    BiText("Key antibiotic targets include the cell wall, ribosomes, and DNA replication.", "د انټي بیوتیک مهم هدفونه: دیوال، رایبوزوم او DNA."),
                    listOf(
                        BiText("Cell Wall: Peptidoglycan (thick in Gram+, thin in Gram−).", "دیوال: ګرام مثبت کې پنډ دی."),
                        BiText("Plasmid: Often carries antibiotic-resistance genes!", "پلازمید: د مقاومت جینونه ساتي.")
                    ),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mb_gram", "diagram_gram_stain",
                    BiText("Gram-Positive vs Gram-Negative Wall", "ګرام مثبت او ګرام منفي دیوال"),
                    BiText("Thick purple peptidoglycan vs thin pink wall + outer LPS endotoxin membrane.", "بنفش پنډ دیوال او ګلابي نری دیوال له LPS پوښ سره."),
                    listOf(BiText("Gram stain guides empiric antibiotic selection immediately.", "ګرام رنګ د لومړني انټي بیوتیک ټاکنه اسانوي.")),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mb_hero", "img_microbiology_cell",
                    BiText("Microbial Morphology Overview", "میکروسکوپي شکلونه"),
                    BiText("Cocci, bacilli, viral particles, and immune macrophage interaction.", "ګردي، لښته شکله باکتریا او دفاعي حجره."),
                    listOf(BiText("Immune macrophages engulf & destroy invading pathogens.", "میکروفاژونه میکروبونه له منځه وړي."))
                )
            )
            "VIRUS" -> listOf(
                LessonVisual(
                    "mv_vir", "diagram_virus",
                    BiText("Virion Envelope & Genome Structure", "د ویروس جوړښت"),
                    BiText("Obligate intracellular parasites lacking ribosomes or independent metabolism.", "ویروسونه یوازې د ژوندۍ حجرې دننه تکثر کولی شي."),
                    listOf(
                        BiText("Spike proteins attach specifically to host cell receptors.", "سپایک پروټینونه کوربه حجرې سره نښلي."),
                        BiText("Antibiotics CANNOT target viruses (no bacterial cell wall!).", "انټي بیوتیکونه په ویروس کار نه کوي!")
                    ),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mv_imm", "diagram_immune_response",
                    BiText("Host Immune Response", "د بدن دفاعي غبرګون"),
                    BiText("Macrophages, T-cells, B-cells, and neutralizing antibodies.", "مایکروفاژ، T/B حجرې او انټي باډي."),
                    listOf(BiText("Vaccines train immune memory safely before exposure.", "واکسین معافیتي حافظه روزي.")),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mv_rep", "diagram_viral_replication",
                    BiText("Viral Replication Cycle", "د ویروس تکثر دوره"),
                    BiText("Attachment, entry, replication, assembly, and budding.", "نښتل، ننوتل، تکثر، یوځای کول او وتل."),
                    emptyList(),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mv_hero", "img_microbiology_cell",
                    BiText("Pathogen & Host Immune Context", "ویروس او معافیت"),
                    BiText("Antibodies & T-cells neutralize viral particles.", "انټي باډي ویروسونه خنثی کوي."),
                    emptyList()
                )
            )
            "FUNGI" -> listOf(
                LessonVisual(
                    "mf_str", "diagram_fungus",
                    BiText("Yeast vs Septate Hyphae", "خمیره او هایفي جوړښت"),
                    BiText("Dimorphic fungi shift between budding yeast and branching molds.", "فنجي د خمیرې او تارونو په شکل وي."),
                    listOf(BiText("Ergosterol in fungal cell membranes is the target of azole antifungals.", "د فنجي پرده د انټي فنګل هدف دی.")),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mf_sp", "diagram_fungal_spores",
                    BiText("Fungal Growth Forms", "د فنجي د ودې بڼې"),
                    BiText("Budding yeast (37°C), mold hyphae/spores, and dimorphism.", "خمیر، هایفا/سپور او دوه بڼه فنجي."),
                    emptyList(),
                    isPendingHighRes = true
                )
            )
            else -> listOf(
                LessonVisual(
                    "mp_cyc", "diagram_parasite_cycle",
                    BiText("Vector-Host Parasite Life Cycle", "د پرازیت ژوند دوره"),
                    BiText("Illustrative Plasmodium transmission loop between mosquito and human RBCs.", "د غوماشي او انسان تر منځ د ملاریا دوره."),
                    listOf(
                        BiText("Liver stage explains relapse in P. vivax/ovale.", "د ځیګر مرحله بیا راګرځېدل تشریح کوي."),
                        BiText("RBC rupture causes cyclical fever & rigors.", "د سرو حجرو ماتېدل تبه او لړزه راولي.")
                    ),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "mp_frm", "diagram_protozoa_forms",
                    BiText("Protozoal Life Forms", "د پروتوزوا بڼې"),
                    BiText("Active trophozoite, resistant infective cyst, and flagellate forms.", "فعال ټروفوزوایټ، مقاوم کیست او لکۍ لرونکی."),
                    emptyList(),
                    isPendingHighRes = true
                )
            )
        }
        val size = when (id) {
            "staph_aureus", "strep_pneumo" -> "0.5–1.5 μm (cocci)"
            "e_coli", "salmonella" -> "1–3 μm × 0.5 μm (bacilli)"
            "m_tb" -> "2–4 μm × 0.2–0.5 μm (slender rod)"
            "v_cholerae" -> "1.5–3 μm curved comma rod"
            "sars_cov_2" -> "80–120 nm"
            "influenza" -> "80–120 nm"
            "hepatitis_b" -> "~42 nm (Dane particle)"
            "hiv" -> "~100–120 nm"
            "rabies" -> "~180 × 75 nm (bullet-shaped)"
            "candida" -> "3–6 μm yeast cells"
            "aspergillus" -> "2–4 μm septate hyphae"
            "plasmodium" -> "1–5 μm intracellular rings"
            "giardia" -> "10–20 μm pear-shaped trophozoite"
            "entamoeba" -> "20–40 μm active trophozoite"
            else -> "Microscopic — varies by growth phase"
        }
        return DeepMicrobeExtra(size, visuals)
    }

    fun nursingExtra(id: String): DeepNursingExtra = when (id) {
        "iv_cannulation", "injection_tech" -> DeepNursingExtra(
            indications = BiText("Prescribed IV fluids, medications, blood products, vaccines, or insulin delivery requiring safe parenteral access.", "د IV مایعاتو، درملو، واکسین او انسولین خوندي ورکونه."),
            contraindications = BiText("Avoid infected/burned skin, AV fistula arms, lymphedema post-mastectomy, or dorsogluteal sciatic nerve zone.", "انتان شوي ځای، سوځېدل، AV فیستولا او د شا اصلي عصب څخه ډډه وکړئ."),
            practicalCase = BiText(
                "Case: A dehydrated adult needs urgent IV access. Select a visible distal forearm vein, avoid flexion creases, insert bevel-up at 15–30° after skin prep dries, confirm flashback, advance gently, release tourniquet, secure & label date/gauge.",
                "عملي مثال: یو کم اوبه لرونکی ناروغ IV ته اړتیا لري. د لاس سیده رګ غوره کړئ، ۱۵–۳۰ درجې ننوځئ، ټورنیکیټ خلاص او نېټه ولیکئ."
            ),
            visuals = listOf(
                LessonVisual(
                    "ns_ang", "diagram_injection_angles",
                    BiText("Parenteral Angles & Skin Layers", "د ستنو زاویې او پوستکي طبقې"),
                    BiText("Compare exact insertion angles for IM, SC, IV, and ID routes.", "د IM، SC، IV او ID دقیقې زاویې پرتله کړئ."),
                    listOf(
                        BiText("IM (90°): reaches deep vascular muscle.", "IM (۹۰°): ژورې عضلې ته رسېږي."),
                        BiText("SC (45°): adipose layer for slower absorption (insulin).", "SC (۴۵°): غوړ نسج ته (انسولین)."),
                        BiText("IV (15–30°): enters lumen of superficial vein.", "IV (۱۵–۳۰°): ورید ته ننوځي."),
                        BiText("ID (10–15°): tiny wheal in dermis (BCG / Mantoux).", "ID (۱۰–۱۵°): کوچنی ټک په پوستکي.")
                    ),
                    isPendingHighRes = true
                )
            )
        )
        "catheter_blood" -> DeepNursingExtra(
            indications = BiText("Severe symptomatic anemia, acute hemorrhage, or thrombocytopenia per physician order.", "شدیده کم خوني، حاده وینه بهیدنه یا کم پلاټلیټ."),
            contraindications = BiText("Unverified patient/unit identity, expired bag, unapproved IV fluid compatibility, or active uninvestigated reaction.", "د نوم/ګروپ نه تایید یا له نارمل سالاین پرته بل مایع."),
            practicalCase = BiText(
                "Case: Ten minutes into a PRBC transfusion, a patient develops chills, fever, and flank pain. ACTION: STOP transfusion immediately, disconnect bag (do NOT flush!), attach new 0.9% NS line, stay with patient, notify physician & blood bank!",
                "عملي مثال: له ۱۰ دقیقو وروسته ناروغ لړزه او د ملا درد کوي. عمل: سمدستي وینه بنده کړئ، نوی سالاین لاین ولګوئ او ډاکټر خبر کړئ!"
            ),
            visuals = listOf(
                LessonVisual(
                    "ns_bt", "diagram_blood_tubes",
                    BiText("Specimen Tubes for Crossmatch & Labs", "د وینې ګروپ او کراس میچ نلونه"),
                    BiText("Strict sample labeling at bedside prevents fatal ABO mismatch.", "د ناروغ څنګ کې سم لیبل کول د غلطۍ مخه نیسي."),
                    listOf(BiText("EDTA (Purple) commonly used for CBC & blood typing.", "ارغواني نل د CBC او ګروپ لپاره.")),
                    isPendingHighRes = true
                )
            )
        )
        else -> DeepNursingExtra(
            indications = BiText("Routine safe patient care, infection prevention, and physiological monitoring across inpatient and clinic settings.", "د ناروغ ورځنۍ خوندي پاملرنه او د انتان مخنیوی."),
            contraindications = BiText("Adapt or pause procedure if patient refuses, shows acute instability, or requires higher clinical supervision.", "که ناروغ بې ثباته وي فوري استاد/ډاکټر خبر کړئ."),
            practicalCase = BiText(
                "Case: Perform hand hygiene before touching the patient, explain each step clearly in Pashto/English, verify comfort & dignity, and document accurately immediately afterward.",
                "عملي مثال: له لمس مخکې لاسونه ومینځئ، هر ګام ناروغ ته واضح تشریح کړئ او سمدلاسه دوسیه کې ثبت کړئ."
            ),
            visuals = listOf(
                LessonVisual(
                    "ns_ppe", "diagram_ppe_asepsis",
                    BiText("PPE & Infection Control Sequence", "د PPE او انتان مخنیوي ترتیب"),
                    BiText("Gown → Mask/N95 → Eye protection → Gloves.", "چپن ← ماسک ← عینکې ← دستکشې."),
                    emptyList(),
                    isPendingHighRes = true
                ),
                LessonVisual(
                    "ns_eq", when (id) {
                        "oxygen_therapy", "high_flow_oxygen" -> "diagram_oxygen_delivery"
                        "wound_care", "wound_dressing" -> "diagram_wound_healing"
                        "ecg_leads" -> "diagram_ecg_patterns"
                        "im_injection_ztrack" -> "diagram_injection_angles"
                        "vital_signs_skill", "manual_bp_measurement" -> "diagram_vital_signs_chart"
                        else -> "diagram_medical_equipment"
                    },
                    BiText("Bedside Clinical Reference", "کلینیکي مرجع"),
                    BiText("Standard equipment, landmarks, and recovery stages (educational schematic).", "معیاري وسایل، نښې او پړاوونه (تعلیمي سکیم)."),
                    emptyList(),
                    isPendingHighRes = true
                )
            )
        )
    }

    fun labExtra(id: String): DeepLabExtra = DeepLabExtra(
        abnormalResults = when (id) {
            "cbc_hb" -> BiText("Low Hb: anemia, acute bleeding, malnutrition. High Hb: dehydration, COPD, polycythemia. High WBC: infection/steroids. Low Platelets: dengue, sepsis, DIC.", "ټیټ Hb: کم خوني؛ لوړ WBC: انتان؛ ټیټ Plt: ډینګي/سیپسیس.")
            "renal_panel" -> BiText("High Cr/BUN: AKI, CKD, dehydration. High K+ (>5.5): lethal arrhythmia risk! Low Na+ (<130): confusion, seizures.", "لوړ کریټینین: د پښتورګو زیان؛ لوړ پوتاشیم: د زړه بې نظمي.")
            "glucose_hba1c" -> BiText("Glucose <70 mg/dL: urgent hypoglycemia! Glucose >250 with ketones: evaluate for DKA.", "له ۷۰ کم: عاجل ټیټ شکر! له ۲۵۰ لوړ + کیټون: DKA.")
            "lfts" -> BiText("AST/ALT markedly high: viral hepatitis, ischemic/drug injury (paracetamol overdose). High bilirubin: hemolysis or biliary obstruction.", "لوړ AST/ALT: ځیګر التهاب؛ لوړ بلي روبین: ژیړی/بندښت.")
            else -> BiText("Interpret abnormal flags alongside clinical history, physical exam, and repeat trend testing — never in isolation.", "نتیجې تل د ناروغ د کلینیکي حالت سره یوځای و ارزوئ.")
        },
        relatedDiseases = when (id) {
            "cbc_hb" -> BiText("Iron Deficiency Anemia, Dengue, Sepsis, Leukemia, Malaria.", "کم خوني، ډینګي، سیپسیس او ملاریا.")
            "renal_panel" -> BiText("AKI, CKD, Cholera Dehydration, Diabetic Nephropathy.", "د پښتورګو ناکامي، کولرا او شکر.")
            "glucose_hba1c" -> BiText("Type 1 & 2 Diabetes, Gestational Diabetes, Sepsis.", "شکر، د حمل شکر او سیپسیس.")
            "lfts" -> BiText("Hepatitis A/B/C, Cirrhosis, Gallstones, Preeclampsia (HELLP).", "هیپاتیت، سیروز او HELLP.")
            else -> BiText("UTI, TB, Pneumonia, Typhoid, Parasitic Infections.", "ادرار انتان، TB، سینه بغل او پرازیتونه.")
        },
        visuals = listOf(
            LessonVisual(
                "lab_tubes", "diagram_blood_tubes",
                BiText("Color-Coded Specimen Tubes", "د نمونې رنګه نلونه"),
                BiText("Note: Reference ranges vary between laboratories, analyzers, age, sex, and pregnancy.", "یادونه: عادي ارزښتونه د لابراتوار او عمر له مخې لږ توپیر کوي."),
                listOf(
                    BiText("Purple (EDTA): CBC, HbA1c, ESR.", "ارغواني: CBC او HbA1c."),
                    BiText("Red/Gold (Serum): LFT, RFT, Lipids, TSH.", "سره/طلایي: کیمیا."),
                    BiText("Gray (NaF): Fasting Glucose.", "خړ: شکر.")
                ),
                isPendingHighRes = true
            ),
            LessonVisual(
                "lab_extra", when (id) {
                    "coag_ptinr", "d_dimer" -> "diagram_coagulation"
                    "urinalysis" -> "diagram_urinalysis_dipstick"
                    "dengue_ns1", "h_pylori_stool_urea", "beta_hcg", "bnp_pro_bnp" -> "diagram_pcr_elisa"
                    else -> "diagram_fluid_compartments"
                },
                when (id) {
                    "coag_ptinr", "d_dimer" -> BiText("Coagulation Cascade", "د وینې پرنډېدو پروسه")
                    "urinalysis" -> BiText("Urinalysis Dipstick Guide", "د ادرار سټرېپ لارښود")
                    "dengue_ns1", "h_pylori_stool_urea", "beta_hcg", "bnp_pro_bnp" -> BiText("PCR & ELISA Lab Concepts", "د PCR او ELISA اصل")
                    else -> BiText("Body Fluid Compartments", "د بدن د اوبو برخې")
                },
                when (id) {
                    "coag_ptinr", "d_dimer" -> BiText("Intrinsic (aPTT) and extrinsic (PT/INR) pathways forming fibrin.", "داخلي او خارجي لارې فایبرین لخته جوړوي.")
                    "urinalysis" -> BiText("Colorimetric pads screening leukocytes, nitrites, protein, glucose, and blood.", "رنګین پټه: سپینې حجرې، نایټرایټ، پروټین، شکر او وینه.")
                    "dengue_ns1", "h_pylori_stool_urea", "beta_hcg", "bnp_pro_bnp" -> BiText("Molecular PCR amplification vs antigen-antibody immunoassay.", "د DNA زیاتول او انټيجن-انټي باډي ټېسټ.")
                    else -> BiText("ICF (~2/3), interstitial (~25%), and plasma (~8%).", "داخلي اوبه، منځنۍ اوبه او پلازما.")
                },
                emptyList(),
                isPendingHighRes = true
            )
        )
    )
}
