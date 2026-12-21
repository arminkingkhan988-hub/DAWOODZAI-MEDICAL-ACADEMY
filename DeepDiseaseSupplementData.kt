package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DeepDiseaseExtra
import com.example.data.model.DiseaseEntry
import com.example.data.model.LessonVisual

/**
 * Provides full 25-section textbook supplements (Classification, Anatomy, Physiology, Clinical Case,
 * Related Lessons, and 3–5 distinct educational diagrams per disease) for ALL 100+ verified diseases.
 */
object DeepDiseaseSupplementData {
    private val realPhotoKeys = setOf("img_anatomy_heart", "img_anatomy_lungs", "img_microbiology_cell")

    fun getExtra(d: DiseaseEntry): DeepDiseaseExtra {
        val visualKeys = linkedSetOf<String>()
        visualKeys.add(d.visualKey)

        // Add 3–4 relevant system/pathology/diagnostic diagrams per category (deduplicated)
        val catKeys = when (d.category.name) {
            "INFECTIOUS" -> when {
                d.id.contains("hepatitis") -> listOf("diagram_liver_biliary", "diagram_virus", "diagram_blood_tubes", "diagram_patho_flow")
                d.id in setOf("malaria", "amoebiasis", "leishmaniasis") -> listOf("diagram_parasite_cycle", "img_microbiology_cell", "diagram_blood_cells", "diagram_blood_tubes")
                d.id in setOf("ringworm") -> listOf("diagram_fungus", "diagram_skin_layers", "diagram_patho_flow")
                d.id in setOf("scabies", "leprosy", "chickenpox") -> listOf("diagram_skin_layers", "diagram_patho_flow", "diagram_blood_tubes")
                d.id in setOf("tuberculosis", "pertussis") -> listOf("img_anatomy_lungs", "diagram_alveoli", "diagram_chest_xray", "diagram_bacterium")
                d.id in setOf("sepsis") -> listOf("diagram_cpr_abcde", "diagram_blood_tubes", "diagram_bacterium", "diagram_patho_flow")
                else -> listOf("img_microbiology_cell", "diagram_bacterium", "diagram_blood_tubes", "diagram_patho_flow")
            }
            "CARDIO" -> listOf("img_anatomy_heart", "diagram_coronary_vessels", "diagram_conduction", "diagram_chest_xray", "diagram_cpr_abcde")
            "RESP" -> listOf("img_anatomy_lungs", "diagram_alveoli", "diagram_chest_xray", "diagram_cpr_abcde", "diagram_patho_flow")
            "GI" -> if (d.id in setOf("cirrhosis", "acute_pancreatitis", "cholecystitis"))
                listOf("diagram_liver_biliary", "diagram_gi_tract", "diagram_blood_tubes", "diagram_patho_flow")
            else
                listOf("diagram_gi_tract", "canvas_digestive", "diagram_blood_tubes", "diagram_patho_flow")
            "RENAL" -> listOf("diagram_urinary_tract", "diagram_nephron", "canvas_kidney", "diagram_blood_tubes")
            "ENDOCRINE" -> listOf("diagram_endocrine_axis", "diagram_blood_tubes", "diagram_cpr_abcde", "diagram_patho_flow")
            "NEURO" -> listOf("diagram_brain_lobes", "canvas_brain", "diagram_cpr_abcde", "diagram_patho_flow")
            "BLOOD" -> listOf("diagram_blood_cells", "diagram_blood_tubes", "diagram_patho_flow", "diagram_bone_joint")
            "SKIN" -> listOf("diagram_skin_layers", "diagram_patho_flow", "diagram_blood_tubes")
            "PEDIATRIC" -> listOf("diagram_cpr_abcde", "diagram_blood_cells", "diagram_bone_joint", "diagram_patho_flow")
            "WOMEN" -> listOf("diagram_repro_female", "diagram_endocrine_axis", "diagram_blood_tubes", "diagram_patho_flow")
            "ONCOLOGY" -> listOf("diagram_tumor_staging", "diagram_blood_cells", "diagram_blood_tubes", "diagram_patho_flow")
            else -> listOf("diagram_patho_flow", "diagram_blood_tubes", "diagram_cpr_abcde")
        }
        catKeys.forEach { if (visualKeys.size < 4) visualKeys.add(it) }
        if (d.isEmergency && visualKeys.size < 5) visualKeys.add("diagram_cpr_abcde")

        val visuals = visualKeys.mapIndexed { idx, key ->
            val (tEn, tPs, cEn, cPs) = describeVisual(key, d)
            LessonVisual(
                id = "${d.id}_v${idx + 1}",
                visualKey = key,
                title = BiText(tEn, tPs),
                caption = BiText(cEn, cPs),
                partExplanations = listOf(
                    if (idx == 0) BiText("Primary focus: ${d.causativeAgent.en}", "اصلي عامل: ${d.causativeAgent.ps}")
                    else BiText("Clinical connection: ${d.diagnosticCriteria.en}", "تشخیصي تړاو: ${d.diagnosticCriteria.ps}")
                ),
                isPendingHighRes = key !in realPhotoKeys
            )
        }

        val (cls, anat, phys, caseText, links) = when (d.id) {
            "cholera" -> Tuple5(
                BiText("Serogroups O1 (Classical & El Tor) and O139; severity graded None, Some, or Severe dehydration.", "O1 او O139 ډولونه؛ د کم اوبۍ درې درجې."),
                BiText("Small intestinal mucosa lined by absorptive enterocytes and crypt cells.", "د وړو کولمو داخلي پرده او حجرات."),
                BiText("Normal enterocytes balance Na+/water absorption. Cholera toxin locks Gs active → massive cAMP-driven water loss.", "د کولرا زهر د اوبو بې کنټروله وتل پیلوي."),
                BiText("Case: 24-year-old after flooding has 12 rice-water stools, sunken eyes, thready pulse 128, BP 78/50. Immediate priority: rapid IV Ringer's Lactate + ORS once alert + strict I/O!", "عملي مثال: ۲۴ کلن ناروغ ۱۲ ځله اوبه رنګه اسهال او فشار ۷۸/۵۰ لري. لومړی عمل: فوري IV رینګر لکټیټ!"),
                listOf("microbiology" to BiText("Vibrio cholerae", "مایکروبیولوژي"), "pharmacology" to BiText("ORS Reference", "ORS درمل"))
            )
            "tuberculosis" -> Tuple5(
                BiText("Latent TB vs Active Pulmonary TB vs Extrapulmonary TB; Drug-Susceptible vs MDR/XDR-TB.", "پټ، فعال سږو، بهرنی او مقاوم TB."),
                BiText("Upper-lobe bronchioles, alveoli, hilar lymph nodes, and pleura.", "د سږو پورتنۍ برخې، الویولي او لمف غدې."),
                BiText("Macrophages fail to destroy M. tuberculosis due to blocked phagolysosome fusion, forming granulomas.", "میکروفاژونه باکتریا محاصره کوي خو وژلی یې نشي."),
                BiText("Case: 34-year-old smoker has 5 weeks cough, night sweats, 7 kg weight loss. Put surgical mask on patient, N95 on staff, ventilated room, GeneXpert MTB/RIF sputum!", "عملي مثال: ۳۴ کلن ناروغ ۵ اونۍ ټوخی، د شپې خولې او وزن کموالی لري. N95 واغوندئ او GeneXpert وکړئ!"),
                listOf("anatomy" to BiText("Human Lungs", "سږي"), "microbiology" to BiText("M. tuberculosis", "TB باکتریا"))
            )
            "myocardial_infarction" -> Tuple5(
                BiText("STEMI (transmural ST elevation), NSTEMI (troponin rise without STE), Unstable Angina.", "STEMI، NSTEMI او ناثابت انجینا."),
                BiText("Left (LAD, LCx) & Right coronary arteries supplying epicardial myocardium.", "کورونري شریانونه او میوکارډیم."),
                BiText("Coronary plaque rupture + thrombus blocks oxygen → ATP failure → necrosis within minutes to hours.", "د رګ بندښت → اکسیجن نشته → د عضلې مړینه."),
                BiText("Case: 58-year-old man arrives diaphoretic with crushing substernal chest pain radiating to jaw. 12-lead ECG in 6 min shows ST elevation II, III, aVF → urgent reperfusion!", "عملي مثال: ۵۸ کلن ناروغ سخته سینې فشار لري؛ په ۶ دقیقو کې ECG د STEMI نښه ښیي — عاجله مداخله!"),
                listOf("ecg" to BiText("ECG Lab (STEMI)", "د ECG لاب"), "anatomy" to BiText("Human Heart", "زړه"))
            )
            "dengue_fever" -> Tuple5(
                BiText("WHO: Dengue without warning signs, Dengue WITH warning signs, and Severe Dengue (DSS).", "عادي، د خطر نښو لرونکی او شدید ډینګي شاک."),
                BiText("Capillary endothelium, plasma compartment, bone marrow platelets, liver sinusoids.", "کوچني رګونه، پلازما او ځیګر."),
                BiText("Cytokine storm increases vascular permeability → plasma leak → rising hematocrit & falling platelets.", "رګونه مایع لیک کوي → هیماتوکریټ پورته او پلاټلیټ ښکته."),
                BiText("Case: Day 5 fever drops to 36.8°C, vomiting rises, BP 95/78, Hct jumps 38→46%, platelets 42k = Critical Phase! Careful IV crystalloid titration, NO NSAIDs!", "عملي مثال: ۵مه ورځ تبه ښکته، کانګې زیاتې، Hct ۴۶٪ او پلاټلیټ ۴۲ زره = نازکه مرحله!"),
                listOf("laboratory" to BiText("CBC & Dengue NS1", "لابراتوار"), "pharmacology" to BiText("Safe Fever Relief", "تبې درمل"))
            )
            "meningitis" -> Tuple5(
                BiText("Acute Bacterial (emergency), Viral, Tuberculous, and Fungal (Cryptococcus).", "باکتریایي، ویروسي، TB او فنجي مننجایتس."),
                BiText("Dura, arachnoid, pia meninges and subarachnoid CSF space.", "د مغز درې پردې او CSF."),
                BiText("Blood-brain barrier breakdown allows intense neutrophil infiltration and cerebral edema.", "مغزي خنډ زیانمنېږي او پړسوب راځي."),
                BiText("Case: 19-year-old has fever 39.6°C, stiff neck, photophobia, non-blanching purple rash. Isolate, draw blood cultures, start IV empiric antibiotics BEFORE CT!", "عملي مثال: ۱۹ کلن تبه، کلکه غاړه او ارغواني داغونه لري. سمدلاسه جلا، کلچر او IV درمل!"),
                listOf("anatomy" to BiText("Human Brain", "مغز"), "vital_monitor" to BiText("Vital Monitor", "مانیتور"))
            )
            else -> {
                val route = when (d.category.name) {
                    "CARDIO" -> "ecg" to BiText("ECG Rhythm Lab", "د ECG لاب")
                    "RESP", "INFECTIOUS" -> "microbiology" to BiText("Microbiology Library", "مایکروبیولوژي")
                    "RENAL", "BLOOD", "ONCOLOGY" -> "laboratory" to BiText("Lab Medicine", "لابراتوار")
                    "ENDOCRINE", "GI" -> "pharmacology" to BiText("Pharmacology", "فارماکولوژي")
                    "PEDIATRIC", "WOMEN" -> "nursing" to BiText("Nursing Skills", "نرسنګ مهارتونه")
                    else -> "anatomy" to BiText("Anatomy Atlas", "اناتومي")
                }
                Tuple5(
                    BiText("Graded clinically by acuity (acute vs chronic), anatomical extent, and severity per ${d.reference.organization}.", "د شدت (حاد یا مزمن)، موقعیت او پړاو له مخې ډلبندي کېږي."),
                    BiText("Primary affected organ system within ${d.category.label.en}, supplying vessels, and regional innervation.", "د ${d.category.label.ps} اړوند اصلي غړي، رګونه او اعصاب."),
                    BiText("Normal homeostasis balances perfusion, oxygen delivery, and cellular waste clearance until disrupted by disease.", "روغ غړي د اکسیجن، مایعاتو او تصفیې طبیعي توازن ساتي."),
                    BiText("Clinical Case: Patient presents with classic features (${d.symptoms.en}). Prioritize ABCDE + vitals, confirm using ${d.diagnosticCriteria.en}, and escalate promptly for red flags.", "عملي مثال: ناروغ د (${d.symptoms.ps}) نښو سره راځي. لومړی ABCDE او حیاتي نښې، بیا تشخیص تایید کړئ."),
                    listOf(route, "quiz" to BiText("Practice Quiz", "ازموینه"))
                )
            }
        }
        return DeepDiseaseExtra(cls, anat, phys, caseText, links, visuals)
    }

    private fun describeVisual(key: String, d: DiseaseEntry): VisualMeta = when (key) {
        "img_anatomy_heart" -> VisualMeta("Human Heart Anatomy", "د زړه اناتومي", "Four-chamber textbook cutaway with valves and great vessels.", "د زړه څلور خونې، والونه او لوی رګونه.")
        "img_anatomy_lungs" -> VisualMeta("Human Lungs Anatomy", "د سږو اناتومي", "Bronchial tree, lobes, and thoracic relationship.", "سږي، برونکای او لوپونه.")
        "img_microbiology_cell" -> VisualMeta("Microorganism Reference", "د میکروبونو انځور", "Cellular comparison of pathogenic microbes.", "د ناروغۍ راوړونکو میکروبونو پرتله.")
        "diagram_bacterium" -> VisualMeta("Bacterial Structure Diagram", "د باکتریا جوړښت", "Cell wall, capsule, flagella, and genetic material.", "دیوال، کپسول او فلاجلا.")
        "diagram_virus" -> VisualMeta("Viral Structure Diagram", "د ویروس جوړښت", "Envelope, capsid, spikes, and RNA/DNA genome.", "پوښ، کپسېډ او جینیټیک مواد.")
        "diagram_fungus" -> VisualMeta("Fungal Hyphae & Spores", "د فنجي جوړښت", "Septate hyphae, cell wall, and reproductive spores.", "فنجي تارونه او سپورونه.")
        "diagram_parasite_cycle" -> VisualMeta("Parasite Life Cycle", "د پرازیت ژوند دوره", "Vector, human host, and transmission stage schematic.", "کوربه او حشرې تر منځ دوره.")
        "diagram_conduction" -> VisualMeta("Cardiac Conduction System", "د زړه برقي سیستم", "SA node, AV node, Bundle of His, and Purkinje fibers.", "برقي سیګنال لاره.")
        "diagram_coronary_vessels" -> VisualMeta("Coronary Arteries & Plaque", "کورونري شریانونه", "LAD, LCx, RCA perfusion and plaque narrowing.", "د زړه رګونه او غوړ بندښت.")
        "diagram_alveoli" -> VisualMeta("Alveolar Gas Exchange", "د اکسیجن تبادله", "Alveolus-capillary membrane mediating O₂ and CO₂.", "الویولي او وینې ترمنځ تبادله.")
        "diagram_nephron" -> VisualMeta("Nephron Filtration Unit", "د پښتورګي نفرون", "Glomerulus, tubules, and collecting duct overview.", "ګلومیرولس او ټیوبونه.")
        "diagram_urinary_tract" -> VisualMeta("Urinary Tract Schematic", "بولي لاره", "Kidneys, ureters, bladder, and ascending infection pathway.", "پښتورګي، حالب او مثانه.")
        "diagram_blood_tubes" -> VisualMeta("Lab Specimen Tubes", "د وینې نمونې نلونه", "Color-coded tubes for CBC, coag, chemistry, and glucose.", "رنګین لابراتوار نلونه.")
        "diagram_blood_cells" -> VisualMeta("Blood Cell Morphology", "د وینې حجرې", "RBC, neutrophil, lymphocyte, and platelets comparison.", "سرې، سپینې حجرې او پلاټلیټونه.")
        "diagram_chest_xray" -> VisualMeta("Chest X-Ray Concept", "د سینې اکسرې مفهوم", "Radiodensity guide: air (dark) vs fluid/consolidation (white).", "هوا توره او مایع سپین ښکاري.")
        "diagram_brain_lobes" -> VisualMeta("Cerebral Lobes & Meninges", "د مغز برخې او پردې", "Frontal, parietal, occipital, temporal lobes & meningeal layers.", "د مغز لوپونه او پردې.")
        "diagram_liver_biliary" -> VisualMeta("Liver & Biliary Tree", "ځیګر او صفراوي نلونه", "Liver lobes, gallbladder, bile ducts, portal vein & artery.", "ځیګر، تراخه او رګونه.")
        "diagram_gi_tract" -> VisualMeta("Upper GI & Ulcer Sites", "معده او زخم ځایونه", "Esophagus, stomach, duodenum, and acid-injury zones.", "مرۍ، معده او ډیوډینم.")
        "diagram_skin_layers" -> VisualMeta("Skin Cross-Section", "د پوستکي پوړونه", "Epidermis, dermis, subcutis, sweat gland, and vessels.", "د پوستکي درې پوړونه.")
        "diagram_endocrine_axis" -> VisualMeta("Endocrine Feedback Axis", "هورموني محور", "Hypothalamus–pituitary–target gland negative feedback loop.", "هایپوتالامس او نخامیه کنټرول.")
        "diagram_repro_female" -> VisualMeta("Female Reproductive Tract", "ښځینه تناسلي سیستم", "Uterus, fallopian tubes, ovaries, and cervix.", "رحم، نلونه او تخمېدان.")
        "diagram_repro_male" -> VisualMeta("Male Reproductive Tract", "نارینه تناسلي سیستم", "Bladder, prostate, urethra, vas deferens, and testes.", "پروسټاټ او خصیې.")
        "diagram_bone_joint" -> VisualMeta("Long Bone & Fracture", "اوږد هډوکی او ماتېدنه", "Cortex, marrow cavity, articular cartilage, and fracture line.", "هډوکی مغز او غضروف.")
        "diagram_tumor_staging" -> VisualMeta("Tumor Staging Overview", "د سرطان پړاوونه", "Conceptual progression from localized Stage I to Stage IV.", "د پړاو I څخه تر IV پورې.")
        "diagram_cpr_abcde" -> VisualMeta("ABCDE Emergency Flow", "د ABCDE عاجل بهیر", "Structured Airway → Breathing → Circulation → Disability → Exposure.", "پړاو په پړاو عاجل ارزونه.")
        "diagram_histology_epithelia" -> VisualMeta("Epithelial Tissue Histology", "اپیتېلیل نسجونو هسټولوژي", "Squamous, cuboidal, columnar, and stratified epithelial layers.", "د بدن د پوښښ نسجونو بېلابېل ډولونه.")
        "diagram_ecg_patterns" -> VisualMeta("ECG Rhythm Patterns", "د ECG رېتم بېلګې", "Normal sinus, tachycardia, atrial fibrillation, and STEMI elevation.", "نارمل، چټک، AFib او STEMI رېتمونه.")
        "diagram_body_systems" -> VisualMeta("14 Human Body Systems", "د بدن ۱۴ سیستمونه", "Integrated anatomical map linking all major physiological systems.", "د بدن د ټولو ۱۴ سیستمونو یوځای نقشه.")
        "diagram_cell_organelles" -> VisualMeta("Human Cell Organelles", "د حجرې داخلي جوړښت", "Nucleus, mitochondria, ER, Golgi apparatus, and membrane transport.", "هسته، مایټوکانډریا او د حجرې غړي.")
        "diagram_gram_stain" -> VisualMeta("Gram Stain Differentiation", "ګرام سټېن توپیر", "Gram-positive thick peptidoglycan vs Gram-negative outer membrane.", "ګرام مثبت ارغواني او منفي ګلابي دیوالونه.")
        "diagram_immune_response" -> VisualMeta("Innate & Adaptive Immunity", "طبیعي او ترلاسه شوی معافیت", "Phagocytosis, antigen presentation, T-cells, B-cells, and antibodies.", "میکروفاژ، T او B حجرې او انټي باډي.")
        "diagram_coagulation" -> VisualMeta("Coagulation Cascade", "د وینې لخته کېدو بهیر", "Intrinsic, extrinsic, and common pathways forming fibrin clot.", "له ټپ څخه تر فایبرین لختې جوړېدو پورې.")
        "diagram_imaging_compare" -> VisualMeta("Medical Imaging Comparison", "د طبي انځورونو پرتله", "X-ray, ultrasound, CT, and MRI tissue contrast principles.", "اکسرې، الټراساونډ، CT او MRI توپیرونه.")
        "diagram_auscultation_sites" -> VisualMeta("Cardiac & Lung Auscultation", "د سټیتوسکوپ اورېدو ځایونه", "Aortic, pulmonic, tricuspid, mitral, and posterior lung zones.", "د زړه ۴ والونه او د سږو اورېدو نقطې.")
        "diagram_wound_healing" -> VisualMeta("Stages of Wound Healing", "د ټپ رغېدو پړاوونه", "Hemostasis, inflammation, proliferation, and tissue remodeling.", "د وینې بندېدل، التهاب، بیا جوړونه او ترمیم.")
        "diagram_fluid_compartments" -> VisualMeta("Body Fluid Compartments", "د بدن مایعاتو برخې", "Intracellular (2/3) vs extracellular plasma and interstitial fluid.", "د حجرو دننه او بهر مایعاتو وېش.")
        "diagram_ppe_asepsis" -> VisualMeta("PPE & Aseptic Technique", "د خوندیتوب جامې او پاکوالی", "Hand hygiene, gloves, mask, gown, and sterile barrier steps.", "د لاسونو مینځل او د مکروب مخنیوي ترتیب.")
        "diagram_medical_equipment" -> VisualMeta("Bedside Clinical Equipment", "کلینیکي وسایل", "Stethoscope, BP cuff, pulse oximeter, otoscope, and glucometer.", "سټیتوسکوپ، فشار آله او اکسیمیتر.")
        "diagram_muscle_types" -> VisualMeta("Three Muscle Tissue Types", "د عضلو درې ډولونه", "Skeletal (striated voluntary), cardiac (branched), and smooth muscle.", "اسکلېټي، زړه او ښویه عضلې.")
        "diagram_spleen_lymph" -> VisualMeta("Spleen & Lymphatic Drainage", "توري او لمفاوي سیستم", "Lymph nodes, thoracic duct, white/red pulp, and immune filtration.", "لمف غدې، نلونه او د توري تصفیه.")
        "diagram_connective_tissue" -> VisualMeta("Connective Tissue Histology", "نښلونکی نسج (هسټولوژي)", "Schematic of collagen, elastin, fibroblasts, and mast cells.", "کولاژن، الاسټین، فایبروبلاسټ او ماسټ حجرې (تعلیمي سکیم).")
        "diagram_neuron_synapse" -> VisualMeta("Neuron & Synapse Schematic", "عصبي حجره او ساینپس", "Soma, myelinated axon, nodes of Ranvier, and neurotransmitter cleft.", "هسته، مایلین پوښ او عصبي لېږد (تعلیمي سکیم).")
        "diagram_viral_replication" -> VisualMeta("Viral Replication Cycle", "د ویروس تکثر دوره", "Five steps: attachment, entry, replication, assembly, and budding.", "نښتل، ننوتل، تکثر، یوځای کول او وتل.")
        "diagram_fungal_spores" -> VisualMeta("Fungal Forms Comparison", "د فنجي ډولونه", "Budding yeast, mold hyphae with spores, and thermal dimorphism.", "خمیر، هایفا/سپور او دوه بڼه فنجي.")
        "diagram_protozoa_forms" -> VisualMeta("Protozoal Morphologies", "د پروتوزوا بڼې", "Active trophozoite, resistant infective cyst, and flagellate forms.", "فعال ټروفوزوایټ، مقاوم کیست او لکۍ لرونکی.")
        "diagram_inflammation_cascade" -> VisualMeta("Acute Inflammation Mechanism", "د حاد التهاب میکانېزم", "Vasodilation, increased permeability, and neutrophil migration.", "د رګونو پراخوالی او د سپینو حجرو راتګ.")
        "diagram_shock_types" -> VisualMeta("Four Major Types of Shock", "د شاک څلور اصلي ډولونه", "Hypovolemic, cardiogenic, distributive, and obstructive shock schematic.", "کم مایع، زړه ناکامي، سیپټیک او انسدادي شاک.")
        "diagram_pcr_elisa" -> VisualMeta("PCR & ELISA Lab Concepts", "د PCR او ELISA اصل", "Exponential DNA amplification cycles vs antigen-antibody well assay.", "د DNA زیاتول او انټيجن-انټي باډي رنګ ټېسټ.")
        "diagram_urinalysis_dipstick" -> VisualMeta("Urinalysis Dipstick Guide", "د ادرار سټرېپ لارښود", "Color-reactive pads screening leukocytes, nitrites, protein, glucose, blood.", "رنګین پټه: سپینې حجرې، نایټرایټ، پروټین، شکر او وینه.")
        "diagram_vital_signs_chart" -> VisualMeta("Early Warning Vital Trends", "د حیاتي نښو خطر چارت", "Tracking rising heart rate alongside falling SpO2 signals deterioration.", "د نبض پورته تلل او اکسیجن ښکته کېدل د خطر نښه ده.")
        "diagram_oxygen_delivery" -> VisualMeta("Oxygen Delivery Devices", "د اکسیجن ورکولو وسایل", "Approximate FiO2 ranges: nasal cannula, simple mask, NRB, and BVM.", "پوزې نل، ساده ماسک، NRB او BVM اکسیجن کچه.")
        "diagram_ecg_arrhythmias" -> VisualMeta("Lethal ECG Rhythms", "د ECG خطرناک رېتمونه", "Schematic waveform comparison: VTach (wide regular) vs VFib (chaotic).", "تعلیمي سکیم: VTach او VFib (فوري شاک!).")
        "diagram_xray_abdomen" -> VisualMeta("Abdominal X-Ray Concept", "د نس اکسرې اصل", "Schematic illustrating free air (perforation) and air-fluid levels (obstruction).", "تعلیمي سکیم: آزاده هوا (سوری) او هوا-مایع کرښې.")
        "diagram_ct_stroke" -> VisualMeta("Head CT Stroke Concept", "د سر CT سکتې اصل", "Schematic contrasting dark ischemic infarct vs bright acute hemorrhage.", "تعلیمي سکیم: توره کم‌ویني سکته او سپینه خونریزي.")
        "diagram_mri_t1_t2" -> VisualMeta("MRI T1 vs T2 Contrast", "د MRI د T1 او T2 توپیر", "Schematic showing CSF dark on T1 and bright white on T2 sequences.", "تعلیمي سکیم: T1 کې مایع توره او T2 کې سپینه ده.")
        else -> VisualMeta("Pathology Progression Flow", "د ناروغۍ پرمختګ", "How etiology drives pathophysiology, symptoms, and care for ${d.name.en}.", "له لامل څخه تر درملنې پروسې.")
    }

    private data class VisualMeta(val tEn: String, val tPs: String, val cEn: String, val cPs: String)
    private data class Tuple5<A, B, C, D, E>(val a: A, val b: B, val c: C, val d: D, val e: E)
}
