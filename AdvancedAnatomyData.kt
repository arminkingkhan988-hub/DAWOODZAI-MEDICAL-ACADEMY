package com.example.data.content

import com.example.data.model.AdvancedAnatomyLesson
import com.example.data.model.AnatomyHotspot
import com.example.data.model.BiText
import com.example.data.model.ModuleMcq

/**
 * Phase 9 — Module 1: Advanced Anatomy Academy
 * Covers ALL 14 human body systems with 14-section bilingual lessons (EN + natural Afghan Pashto),
 * selectable 2D schematic hotspots (58 structures total), English terminology, and 28 knowledge-check MCQs.
 * Source: OpenStax Anatomy & Physiology 2e, NIH/MedlinePlus, Merck Manual Professional.
 */
object AdvancedAnatomyData {

    val allLessons: List<AdvancedAnatomyLesson> = listOf(
        // 1. Skeletal System
        AdvancedAnatomyLesson(
            id = "adv_skeletal", systemNumber = 1,
            systemName = BiText("Skeletal System", "د هډوکو سیستم"),
            structuresCovered = BiText("Bones, Axial/Appendicular Skeleton, Joints & Marrow", "هډوکي، بندونه او د هډوکي مغز"),
            diagramKey = "adv_skel",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Long Bone & Joint", "د اوږد هډوکي او بند تعلیمي مقطع"),
            definition = BiText(
                "The rigid internal framework of 206 adult bones, cartilages, ligaments, and joints that supports, protects, and enables levered movement.",
                "د ۲۰۶ لویانو هډوکو، غضروف، لیګامنټونو او بندونو کلک چوکاټ چې بدن ساتي، ملاتړ کوي او حرکت ممکن کوي."
            ),
            location = BiText("Axial skeleton (skull, vertebral column, thoracic cage) and appendicular skeleton (limbs, pectoral & pelvic girdles).", "محوري برخه (جمجمه، ملا تیر، د سینې قفس) او ضمیمه برخه (لاسونه، پښې او د اوږو/لګن کمربند)."),
            structure = BiText("Compact cortical outer bone (osteons), spongy trabecular inner bone housing red/yellow marrow, periosteum membrane, articular hyaline cartilage, and synovial joint capsules.", "کلک بهرنی قشر (کورتیکس)، سفنجي دننی نسج له سور/ژیړ مغز سره، پری اوسټیم پرده او د بندونو غضروف."),
            mainFunctions = BiText("Mechanical support, vital organ protection (brain, heart, lungs), movement leverage, calcium/phosphate reservoir, and hematopoiesis in red bone marrow.", "ملاتړ، د حیاتي غړو ساتنه، حرکت، د کلسیم او فاسفیت ذخیره او په سور مغز کې د وینې حجرو جوړول."),
            bloodSupply = BiText("Nutrient arteries entering diaphysis through nutrient foramen, metaphyseal/epiphyseal arteries, and rich periosteal vessels.", "د تغذیې شریانونه (nutrient arteries)، ایپیفیزیل رګونه او د پری اوسټیم رګونه."),
            nerveSupply = BiText("Pain-sensitive sensory fibers inside periosteum and articular capsules, plus vasomotor sympathetic nerves to marrow vessels.", "په پری اوسټیم او د بند په کپسول کې د درد اعصاب او سمپاتیک رګیز اعصاب."),
            anatomicalRelationships = BiText("Anchored by skeletal muscles via tendons; encloses CNS inside cranium/spinal canal; encloses heart & lungs in ribcage.", "د وترونو له لارې له عضلو سره نښتي؛ مغز، ملا تیر، زړه او سږي ساتي."),
            clinicalImportance = BiText("Long-bone fractures risk fat embolism or hemorrhagic shock (femur/pelvis); vertebral compression fractures signal osteoporosis; joint swelling requires ruling out septic arthritis.", "د ورن یا لګن ماتېدل د وینې بهیدنې یا د غوړ امبولي خطر لري؛ د بند پړسوب کې د چرک ردول حتمي دي."),
            commonDiseases = BiText("Osteoporosis, Osteoarthritis, Rheumatoid Arthritis, Fractures, Osteomyelitis, Scoliosis, Rickets/Osteomalacia.", "د هډوکو کمزوري (اوسټیوپروسیس)، د بندونو تخریب، ماتېدل، اوسټیومیلایټس او ریکیټس."),
            nursingConsiderations = BiText("Perform 6 P's neurovascular checks (Pain, Pallor, Pulselessness, Paresthesia, Paralysis, Poikilothermia) for casts/fractures; prevent pressure injuries and fall hazards.", "په پلستر یا ماتېدو کې د وینې او اعصابو ۶ نښې (درد، سپینوالی، نبض، بې حسي، حرکت، تودوخه) وڅارئ."),
            englishTerminology = listOf("Diaphysis", "Epiphysis", "Periosteum", "Osteon", "Trabecular bone", "Synovial joint", "Ligament", "Hematopoiesis"),
            pashtoExplanation = "د هډوکو سیستم یوازې یو وچ جوړښت نه دی بلکې ژوندی نسج دی چې تل بیا جوړېږي. د بندونو غضروف د سولېدو مخه نیسي او د هډوکو سور مغز د وینې حجرې تولیدوي.",
            hotspots = listOf(
                AnatomyHotspot("sk_skull", 0.50f, 0.14f, BiText("Cranial Vault / Skull", "جمجمه"), "Cranium", BiText("Superior axial skeleton", "د سر پورتنۍ برخه"), BiText("Protects brain and special sense organs", "مغز او حسي غړي ساتي"), BiText("Middle meningeal & scalp arteries", "مننجیل او سر پوستکي شریانونه"), BiText("Trigeminal & cervical cutaneous nerves", "ټرایجیمینل او غاړې اعصاب"), BiText("Epidural hematoma, skull fracture", "ایپیډورل خونریزي، ماتېدل"), BiText("Assess pupils & GCS after head trauma", "د سر ټپ وروسته سترګې او GCS وګورئ")),
                AnatomyHotspot("sk_ribs", 0.50f, 0.34f, BiText("Thoracic Cage (Ribs & Sternum)", "د سینې قفس"), "Cavea thoracis", BiText("Anterior/lateral chest", "د سینې مخ او اړخ"), BiText("Protects heart & lungs; breathing mechanics", "زړه او سږي ساتي؛ تنفس کې مرسته"), BiText("Intercostal & internal thoracic arteries", "انټرکوسټل شریانونه"), BiText("Intercostal nerves (T1–T11)", "انټرکوسټل اعصاب"), BiText("Flail chest, rib fracture, pneumothorax", "د پښتۍ ماتېدل، نیموتوریکس"), BiText("Monitor chest expansion & pain control to prevent pneumonia", "د تنفس ژوروالی او درد وڅارئ")),
                AnatomyHotspot("sk_spine", 0.50f, 0.50f, BiText("Vertebral Column", "د ملا تیر"), "Columna vertebralis", BiText("Posterior midline C1–coccyx", "د شا منځنۍ کرښه"), BiText("Supports trunk & guards spinal cord", "بدن ساتي او ملا تیر مغز ژغوري"), BiText("Segmental spinal arteries", "فقري شریانونه"), BiText("Spinal nerve roots exiting foramina", "د ملا عصبي ریښې"), BiText("Disc herniation, scoliosis, spinal injury", "ډیسک وتل، کږوالی، ضربه"), BiText("Maintain inline immobilization after trauma", "په ټپ کې ملا او غاړه سیده وساتئ")),
                AnatomyHotspot("sk_femur", 0.42f, 0.72f, BiText("Femur (Long Bone)", "د ورن هډوکی"), "Os femoris", BiText("Thigh (hip to knee)", "د ورن برخه"), BiText("Largest weight-bearing lever; marrow site", "تر ټولو لوی ملاتړ کوونکی هډوکی"), BiText("Femoral & profunda femoris arteries", "فیمورل شریان"), BiText("Femoral & sciatic nerves", "فیمورل او سایټیک اعصاب"), BiText("Hip fracture, fat embolism", "د ورن ماتېدل، غوړ امبولي"), BiText("Large blood loss risk — monitor BP/HR closely", "ډېره خونریزي ممکنه ده — فشار او نبض وڅارئ")),
                AnatomyHotspot("sk_knee", 0.58f, 0.86f, BiText("Synovial Joint (Knee)", "د زنګون بند"), "Articulatio genus", BiText("Junction of femur, tibia, patella", "د ورن او لېنګي تر منځ"), BiText("Flexion/extension with low-friction cartilage", "د پښې قاتېدل او غځېدل"), BiText("Genicular arterial anastomosis", "جنیکلر شریانونه"), BiText("Femoral, tibial & peroneal branches", "فیمورل او ټیبیل اعصاب"), BiText("Osteoarthritis, ACL tear, septic arthritis", "د بند تخریب، چرکین التهاب"), BiText("Check swelling, warmth & range of motion", "پړسوب، تودوخه او حرکت وګورئ"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_sk1", BiText("Where does most adult blood-cell production (hematopoiesis) occur?", "په لویانو کې د وینې حجرې زیاتره چیرې جوړېږي؟"),
                    listOf(BiText("Articular cartilage", "د بند غضروف"), BiText("Red bone marrow", "د هډوکي سور مغز"), BiText("Yellow marrow only", "یوازې ژیړ مغز"), BiText("Ligaments", "لیګامنټونه")),
                    1, BiText("Red bone marrow in pelvis, sternum, ribs, vertebrae, and proximal long bones produces RBCs, WBCs, and platelets.", "د هډوکو سور مغز سرې، سپینې او پلېټلېټ حجرې جوړوي.")),
                ModuleMcq("aa_sk2", BiText("Which bedside check immediately detects neurovascular compromise in a casted fracture?", "په پلستر شوي هډوکي کې د وینې/عصب زیان څنګه ژر پېژندل کېږي؟"),
                    listOf(BiText("6 P's neurovascular assessment", "د ۶ P's معاینه"), BiText("Serum cholesterol", "کولیسټرول"), BiText("Pupil dilation", "د سترګو کتل"), BiText("Urine pH", "د ادرار pH")),
                    0, BiText("Pain out of proportion, pallor, pulselessness, paresthesia, paralysis, and coolness flag compartment syndrome.", "سخت درد، سپینوالی، نبض کموالی او بې حسي د بیړني فشار نښې دي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 2. Muscular System
        AdvancedAnatomyLesson(
            id = "adv_muscular", systemNumber = 2,
            systemName = BiText("Muscular System", "عضلاتي سیستم"),
            structuresCovered = BiText("Skeletal Muscles, Tendons, Smooth & Cardiac Muscle", "هډوکیزې، نرمې او د زړه عضلې او وترونه"),
            diagramKey = "adv_musc",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Muscle Fiber & Tendon", "د عضلې د رېښو او وتر تعلیمي مقطع"),
            definition = BiText("Over 600 contractile tissues (skeletal, smooth, and cardiac) paired with fibrous tendons that drive movement, posture, circulation, and organ propulsion.", "له ۶۰۰ زیاتې انقباض کوونکې عضلې او وترونه چې حرکت، ولاړېدل، وینه پمپ کول او د داخلي غړو خوځښت پرمخ وړي."),
            location = BiText("Skeletal muscles attach to bones across joints; smooth muscle lines hollow organs/vessels; cardiac muscle forms the myocardium.", "هډوکیزې پر هډوکو، نرمې په کولمو/رګونو کې او د زړه عضله په زړه کې."),
            structure = BiText("Muscle belly -> fascicles -> multinucleated fibers -> myofibrils -> sarcomeres (actin & myosin filaments) anchored to dense collagen tendons.", "عضلاتي ګېډه -> بنډلونه -> فایبرونه -> اکټین او مایوسین -> وترونه."),
            mainFunctions = BiText("Voluntary movement, posture stability, joint protection, heat generation (shivering), venous return pump, and involuntary organ peristalsis.", "اختیاري حرکت، توازن، تودوخه جوړول، د وریدونو وینه پورته کول او د کولمو حرکت."),
            bloodSupply = BiText("Dense capillary networks branching from regional muscular arteries (e.g., brachial, femoral, coronary).", "ډک کیپیلري شبکې چې له سیمه‌ییزو شریانونو وینه اخلي."),
            nerveSupply = BiText("Alpha motor neurons at neuromuscular junctions (skeletal muscle, ACh) and autonomic nervous system (smooth/cardiac).", "موټر اعصاب (ACh) د هډوکیزو عضلو او اتونومیک اعصاب د نرمو/زړه عضلو لپاره."),
            anatomicalRelationships = BiText("Works as agonist/antagonist pairs around synovial joints; diaphragm separates thorax from abdomen.", "د بندونو شاوخوا په جوړو کې کار کوي؛ ډیافراګم سینه له ګېډې جلا کوي."),
            clinicalImportance = BiText("Rhabdomyolysis spills myoglobin & potassium causing AKI and arrhythmia; IM injection sites (deltoid, vastus lateralis, ventrogluteal) must avoid major nerves.", "شدید عضلاتي زیان پښتورګو ته زیان رسوي؛ د عضلې ستنې (IM) باید له لویو اعصابو لرې ولګول شي."),
            commonDiseases = BiText("Sprains/Strains, Tendonitis, Muscular Dystrophy, Myasthenia Gravis, Rhabdomyolysis, Compartment Syndrome.", "کشش/موچ، د وتر التهاب، میاسټینیا ګرایویس، ربدومایولایسیس او کمپارټمنټ سنډروم."),
            nursingConsiderations = BiText("Select correct IM injection landmarks (avoid sciatic nerve); assess muscle strength (0–5 scale); reposition bedbound patients to prevent contractures.", "د IM ستنې سم ځای وټاکئ، د عضلې ځواک (۰–۵) اندازه کړئ او د بستر ناروغ اړوئ."),
            englishTerminology = listOf("Sarcomere", "Actin", "Myosin", "Tendon", "Agonist", "Antagonist", "Neuromuscular junction", "Rhabdomyolysis"),
            pashtoExplanation = "عضلات یوازې کشولای شي، ټیل وهلای نشي؛ له همدې امله د بندونو شاوخوا په جوړو (لکه بایسیپس او ټرایسیپس) کې کار کوي. وتر عضله له هډوکي سره نښلوي.",
            hotspots = listOf(
                AnatomyHotspot("mu_deltoid", 0.30f, 0.25f, BiText("Deltoid (IM Site)", "ډیلټایډ عضله"), "Musculus deltoideus", BiText("Lateral shoulder cap", "د اوږې بهرنی سر"), BiText("Abducts arm; common adult vaccine IM site", "مټ پورته کوي؛ د واکسین ځای"), BiText("Posterior circumflex humeral artery", "هیمورل شریان"), BiText("Axillary nerve (C5–C6)", "اګزلري عصب"), BiText("SIRVA injury if injected too high", "که ډېر پورته ووهل شي د اوږې زیان"), BiText("Stay 2–3 fingerbreadths below acromion", "له اکرومین ۲–۳ ګوتې ښکته ووهئ")),
                AnatomyHotspot("mu_biceps", 0.72f, 0.36f, BiText("Biceps Brachii & Tendon", "بایسیپس او وتر"), "M. biceps brachii", BiText("Anterior upper arm", "د مټ مخکینۍ برخه"), BiText("Flexes elbow & supinates forearm", "څنګل قاتوي"), BiText("Brachial artery", "برېکیل شریان"), BiText("Musculocutaneous nerve", "مسکولوکوټینیس عصب"), BiText("Tendon rupture, strain", "د وتر شلېدل"), BiText("Antecubital fossa lies medial to tendon for venipuncture", "د وینې اخیستو لپاره مهمه نښه ده")),
                AnatomyHotspot("mu_diaphragm", 0.50f, 0.44f, BiText("Diaphragm", "ډیافراګم"), "Diaphragma", BiText("Thoraco-abdominal floor", "د سینې او ګېډې تر منځ"), BiText("Primary dome-shaped muscle of inspiration", "د ساه اخیستلو اصلي عضله"), BiText("Phrenic & lower intercostal arteries", "فرینک شریانونه"), BiText("Phrenic nerves (C3–C5)", "فرینک عصب (C3–C5)"), BiText("Paralysis, hiatal hernia", "فلج، هیاټل هارنیا"), BiText("High cervical injury (C3–C5) threatens breathing", "د غاړې پورتنی ټپ تنفس درولی شي")),
                AnatomyHotspot("mu_vastus", 0.38f, 0.72f, BiText("Vastus Lateralis", "واسټس لاټرالیس"), "M. vastus lateralis", BiText("Anterolateral middle third of thigh", "د ورن منځنی بهرنی اړخ"), BiText("Extends knee; safest infant/child IM site", "زنګون سیده کوي؛ د ماشوم خوندي IM ځای"), BiText("Lateral circumflex femoral artery", "فیمورل شریان"), BiText("Femoral nerve", "فیمورل عصب"), BiText("Injection abscess, quad strain", "کشش، د ستنې ابسه"), BiText("Preferred site for pediatric vaccines", "د ماشومانو واکسین غوره ځای")),
                AnatomyHotspot("mu_achilles", 0.60f, 0.88f, BiText("Achilles Tendon", "د پښې اکیلز وتر"), "Tendo calcaneus", BiText("Posterior lower leg to heel", "د پونډۍ شاته تر پښې"), BiText("Plantarflexes foot for walking/push-off", "پښه ښکته فشاروي"), BiText("Posterior tibial & peroneal vessels", "پښې شریانونه"), BiText("Tibial nerve (S1–S2)", "ټیبیل عصب"), BiText("Tendonitis, rupture (fluoroquinolone risk!)", "التهاب او شلېدل"), BiText("Educate patients on tendon pain with fluoroquinolones", "ځینې انټي بیوتیکونه د وتر خطر لري"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_mu1", BiText("Which nerve controls the diaphragm (primary breathing muscle)?", "کوم عصب ډیافراګم کنټرولوي؟"),
                    listOf(BiText("Sciatic nerve", "سایټیک عصب"), BiText("Phrenic nerve (C3–C5)", "فرینک عصب (C3–C5)"), BiText("Radial nerve", "ریډیل عصب"), BiText("Optic nerve", "د لید عصب")),
                    1, BiText("'C3, 4, 5 keeps the diaphragm alive!' — cervical cord trauma above C5 can halt breathing.", "فرینک عصب د غاړې C3–C5 څخه راځي.")),
                ModuleMcq("aa_mu2", BiText("Which muscle is generally preferred for infant IM vaccinations?", "د ماشومانو د عضلې واکسین لپاره کوم ځای غوره دی؟"),
                    listOf(BiText("Dorsogluteal", "شاتنۍ کونه"), BiText("Vastus lateralis (anterolateral thigh)", "واسټس لاټرالیس (د ورن بهر)"), BiText("Abdomen", "ګېډه"), BiText("Forearm", "مړوند")),
                    1, BiText("Vastus lateralis is well developed in infants and free of major nerves and large blood vessels.", "دا ځای له لویو اعصابو او رګونو خوندي دی."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 3. Nervous System
        AdvancedAnatomyLesson(
            id = "adv_nervous", systemNumber = 3,
            systemName = BiText("Nervous System", "عصبي سیستم"),
            structuresCovered = BiText("Brain, Spinal Cord, Cranial & Peripheral Nerves", "مغز، ملا تیر، قحفي او محیطی اعصاب"),
            diagramKey = "adv_neuro",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: CNS & Spinal Reflex Arc", "د مغز، ملا تیر او رفلکس تعلیمي مقطع"),
            definition = BiText("The body's high-speed electrochemical command network comprising the CNS (brain & spinal cord) and PNS (cranial, spinal, and autonomic nerves).", "د بدن چټک برقي-کیمیاوي کنټرول شبکه چې له مرکزي (مغز او ملا تیر) او محیطی اعصابو څخه جوړه ده."),
            location = BiText("Brain in cranial vault; spinal cord inside vertebral canal (ends L1–L2 in adults); peripheral nerves radiate throughout body.", "مغز په جمجمه کې، ملا تیر د ملا فقرو دننه (تر L1–L2) او محیطی اعصاب په ټول بدن کې."),
            structure = BiText("Neurons (dendrites, soma, myelinated axon, synapse), neuroglia support cells, gray matter (cell bodies), white matter (tracts), 3 meninges & CSF.", "نیورونونه، میلین پوښ، خړه او سپینه ماده، ۳ پردې (Meninges) او د مغز مایع (CSF)."),
            mainFunctions = BiText("Sensory integration, cognition/memory, voluntary motor control, balance, reflexes, and autonomic regulation (HR, BP, breathing).", "حسي پروسس، فکر/حافظه، حرکت، توازن، رفلکسونه او اتونومیک حیاتي کنټرول."),
            bloodSupply = BiText("Internal carotid & vertebral arteries uniting at the Circle of Willis; segmental spinal arteries.", "کاروټید او ورټیبرل شریانونه (Circle of Willis) او د ملا شریانونه."),
            nerveSupply = BiText("12 cranial nerve pairs (CN I–XII), 31 spinal nerve pairs, sympathetic & parasympathetic divisions.", "۱۲ جوړې قحفي، ۳۱ جوړې فقري اعصاب او اتونومیک سیستم."),
            anatomicalRelationships = BiText("Meninges cushion CNS; pituitary sits beneath hypothalamus; CN X (vagus) innervates heart, lungs & GI tract.", "پردې مغز ساتي؛ ویګس عصب زړه، سږو او کولمو ته ځي."),
            clinicalImportance = BiText("Acute stroke = 'Time is Brain'; adult spinal cord ends L1–L2 making L3–L4/L4–L5 safe for lumbar puncture; watch GCS & pupil symmetry.", "په سکته کې وخت ژوند ژغوري؛ د ملا اوبه په L3–L4 کې اخیستل کېږي."),
            commonDiseases = BiText("Ischemic/Hemorrhagic Stroke, Epilepsy, Meningitis, Parkinson Disease, Migraine, Guillain-Barré, Peripheral Neuropathy.", "مغزي سکته، مرګۍ، مننجایتس، پارکینسن، میګرین او عصبي کمزوري."),
            nursingConsiderations = BiText("Perform serial neuro checks (GCS, pupils, motor drift, speech); ALWAYS check bedside blood glucose in altered mental status; seizure precautions.", "GCS، د سترګو کسه، لاس حرکت او په بې هوښۍ کې لومړی د وینې شکر وګورئ."),
            englishTerminology = listOf("Neuron", "Myelin", "Synapse", "Circle of Willis", "Meninges", "CSF", "Conus medullaris", "Autonomic"),
            pashtoExplanation = "عصبي پیغامونه د برېښنا په څېر په اعصابو تېرېږي. د مغز کیڼ اړخ د بدن ښی اړخ کنټرولوي. کم اکسیجن یا کم شکر مغز ته ډېر ژر زیان رسوي.",
            hotspots = listOf(
                AnatomyHotspot("ne_cerebrum", 0.50f, 0.16f, BiText("Cerebral Lobes", "د مغز لوپونه"), "Cerebrum", BiText("Upper cranial cavity", "د جمجمې پورتنۍ برخه"), BiText("Executive thought, speech, vision, sensation, voluntary movement", "فکر، خبرې، لید، حس او حرکت"), BiText("ACA, MCA & PCA branches", "مغزي شریانونه"), BiText("Pyramidal & cortical tracts", "کورټیکل لارې"), BiText("Stroke, seizure, tumor", "سکته، مرګۍ، تومور"), BiText("FAST screening detects MCA/focal stroke early", "د FAST ازموینه سکته ژر پېژني")),
                AnatomyHotspot("ne_brainstem", 0.50f, 0.36f, BiText("Brainstem", "د مغز ساقه"), "Truncus encephali", BiText("Base of brain above foramen magnum", "د مغز بنسټ"), BiText("Automatic breathing, HR, BP & consciousness nuclei", "تنفس، ضربان، فشار او هوش"), BiText("Basilar & vertebral arteries", "بېزلر او ورټیبرل شریانونه"), BiText("Origin of CN III–XII", "د CN III–XII مبدا"), BiText("Herniation, locked-in syndrome", "مغزي فشار"), BiText("Fixed dilated pupils signal urgent herniation risk", "د سترګو کسو بدلېدل عاجل خطر دی")),
                AnatomyHotspot("ne_cord", 0.50f, 0.58f, BiText("Spinal Cord (Ends L1–L2)", "د ملا تیر مغز"), "Medulla spinalis", BiText("Vertebral canal C1 to L1–L2", "د فقرو دننه"), BiText("Relays motor/sensory tracts & reflexes", "پیغامونه لېږدوي او رفلکس"), BiText("Anterior & posterior spinal arteries", "د ملا شریانونه"), BiText("31 pairs of spinal nerves", "۳۱ جوړې اعصاب"), BiText("Cord compression, paraplegia", "فشار، فلج"), BiText("Lumbar puncture performed BELOW L2 (at L3–L4/L4–L5)", "LP د L2 څخه لاندې کېږي")),
                AnatomyHotspot("ne_pns", 0.25f, 0.78f, BiText("Peripheral Nerves (Sciatic)", "محیطی اعصاب"), "Nervi peripherici", BiText("Radiating into limbs", "لاسونو او پښو ته"), BiText("Carry limb sensation & motor signals", "د غړو حس او حرکت"), BiText("Vasa nervorum capillaries", "واړه عصب رګونه"), BiText("Mixed sensory/motor fibers", "ګډ اعصاب"), BiText("Diabetic neuropathy, carpal tunnel", "د شکر عصبي درد"), BiText("Inspect feet daily in diabetic neuropathy", "د شکر ناروغ پښې هره ورځ وګورئ")),
                AnatomyHotspot("ne_vagus", 0.74f, 0.50f, BiText("Vagus Nerve (CN X)", "ویګس عصب"), "Nervus vagus", BiText("Brainstem through neck to thorax/abdomen", "مغز څخه سینه او ګېډې ته"), BiText("Major parasympathetic brake on heart; gut motility", "د زړه ضربان ورو کوي"), BiText("Regional carotid/mediastinal vessels", "سیمه‌ییز رګونه"), BiText("Parasympathetic efferent/afferent", "پاراسمپاتیک"), BiText("Vasovagal syncope, dysphagia", "بې هوښي، تېرولو ستونزه"), BiText("Stimulation slows HR during certain SVT episodes", "ځینې وخت نبض ورو کوي"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_ne1", BiText("At which vertebral level does the adult spinal cord normally terminate?", "په لویانو کې د ملا تیر مغز معمولا په کومه مهره ختمېږي؟"),
                    listOf(BiText("C7", "C7"), BiText("T10", "T10"), BiText("L1–L2", "L1–L2"), BiText("S4", "S4")),
                    2, BiText("The conus medullaris ends at L1–L2; lumbar punctures are done safely below at L3–L4 or L4–L5.", "له همدې امله د ملا اوبه په L3–L4 کې اخلي.")),
                ModuleMcq("aa_ne2", BiText("What quick bedside check must ALWAYS be done in sudden confusion or suspected stroke?", "ناڅاپي ګډوډۍ یا سکته کې کوم چټک ټېسټ حتمي دی؟"),
                    listOf(BiText("Capillary blood glucose", "د وینې شکر"), BiText("Serum calcium", "کلسیم"), BiText("Cholesterol", "غوړ"), BiText("Height", "قد")),
                    0, BiText("Severe hypoglycemia perfectly mimics acute stroke and is rapidly reversible.", "ډېر ټیټ شکر کټ مټ د سکتې نښې ورکوي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 4. Cardiovascular System
        AdvancedAnatomyLesson(
            id = "adv_cardio", systemNumber = 4,
            systemName = BiText("Cardiovascular System", "زړه او رګونو سیستم"),
            structuresCovered = BiText("Heart Chambers & Valves, Arteries, Veins & Capillaries", "د زړه خونې، والونه، شریانونه، وریدونه او کیپیلرونه"),
            diagramKey = "adv_cardio",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: 4 Heart Chambers, Valves & Vessels", "د زړه څلور خونو او لویو رګونو تعلیمي مقطع"),
            definition = BiText("A closed high-efficiency dual pump (heart) and branching vascular tree (arteries, arterioles, capillaries, venules, veins) delivering oxygen and nutrients continuously.", "یو تړلی دوه ګونی پمپ (زړه) او د رګونو شبکه چې ټول بدن ته دوامداره وینه او اکسیجن رسوي."),
            location = BiText("Heart in middle mediastinum (2nd–5th ICS, apex at 5th left ICS midclavicular line); vessels reach every tissue.", "زړه د سینې منځ کې لږ کیڼ لور ته (څوکه یې ۵مه کیڼه فضا کې)؛ رګونه ټول بدن کې."),
            structure = BiText("4 chambers (RA, RV, LA, LV), 4 one-way valves (tricuspid, pulmonary, mitral, aortic), 3 layers (epicardium, myocardium, endocardium), arteries (thick elastic/muscular), capillaries (1-cell wall), veins (valved, low pressure).", "۴ خونې، ۴ والونه، ۳ طبقې؛ پنډ شریانونه، نرۍ کیپیلرونه او والولرونکي وریدونه."),
            mainFunctions = BiText("Pulmonary circulation oxygenates blood; systemic circulation perfuses organs; CO = HR × SV; capillaries exchange gases & solutes.", "سږو ته وینه وړي (اکسیجن اخلي)، ټول بدن ته یې پمپ کوي؛ CO = HR × SV."),
            bloodSupply = BiText("Left & Right Coronary Arteries arising directly from aortic root; venous return via coronary sinus to right atrium.", "ښي او کیڼ کورونري شریانونه."),
            nerveSupply = BiText("Intrinsic SA/AV/Purkinje conduction system modulated by sympathetic (accelerates) and vagus CN X (slows).", "داخلي برقي سیستم (SA/AV) د سمپاتیک او ویګس لخوا تنظیمېږي."),
            anatomicalRelationships = BiText("Flanked by lungs; sits above diaphragm; esophagus lies directly behind left atrium.", "د سږو تر منځ، د ډیافراګم پورته او د مرۍ مخې ته."),
            clinicalImportance = BiText("Coronary blockage causes myocardial infarction; left heart failure backs fluid into lungs; right failure causes JVD & leg edema; valve disease creates murmurs.", "کورونري بندښت سکته جوړوي؛ د کیڼ زړه ضعف سږو کې اوبه او د ښي زړه ضعف پښو کې پړسوب راولي."),
            commonDiseases = BiText("Hypertension, CAD/MI, Heart Failure, Arrhythmias, Valvular Disease, DVT/PE, Peripheral Arterial Disease.", "لوړ فشار، د زړه سکته، ضعف، بې نظمي، DVT او د والونو ناروغي."),
            nursingConsiderations = BiText("Assess apical pulse (1 full min before digoxin/beta-blockers), BP, capillary refill, edema, JVD; obtain ECG within 10 min for acute chest pain.", "د سینې درد کې په ۱۰ دقیقو کې ECG واخلئ؛ نبض، فشار او پړسوب وڅارئ."),
            englishTerminology = listOf("Myocardium", "Mitral valve", "Aortic valve", "Cardiac output", "Stroke volume", "Preload", "Afterload", "Capillary"),
            pashtoExplanation = "د زړه کیڼ بطن تر ټولو پنډ دیوال لري ځکه وینه ټول بدن ته پمپ کوي. کیپیلرونه یوازې یوه حجره پنډوالی لري تر څو اکسیجن په اسانۍ نسجونو ته تېر شي.",
            hotspots = listOf(
                AnatomyHotspot("cv_ra", 0.34f, 0.34f, BiText("Right Atrium & SA Node", "ښي اذین او SA Node"), "Atrium dextrum", BiText("Upper right heart", "د زړه ښۍ پورتنۍ برخه"), BiText("Receives venous blood & starts electrical beat", "بې اکسیجنه وینه اخلي او برقي ضربان پیلوي"), BiText("Right coronary artery", "ښی کورونري"), BiText("SA node pacemaker (60–100)", "SA Node"), BiText("Atrial fibrillation, sinus node dysfunction", "AFib، ورو ضربان"), BiText("Baseline pacemaker site seen as P wave", "په ECG کې P څپه جوړوي")),
                AnatomyHotspot("cv_lv", 0.64f, 0.64f, BiText("Left Ventricle", "کیڼ بطن"), "Ventriculus sinister", BiText("Lower left thick wall", "کیڼه لاندې برخه"), BiText("Main high-pressure systemic pump", "ټول بدن ته وینه پمپ کوي"), BiText("LAD & LCX coronary arteries", "LAD او LCX شریانونه"), BiText("Purkinje fibers", "پرکینجي فایبرونه"), BiText("Anterior STEMI, systolic heart failure", "سکته، د زړه ضعف"), BiText("PMI palpated at 5th left ICS midclavicular line", "د زړه څوکه دلته لمس کېږي")),
                AnatomyHotspot("cv_valves", 0.50f, 0.50f, BiText("Mitral & Tricuspid Valves", "میټرل او ټرای کسپډ والونه"), "Valvae AV", BiText("Between atria & ventricles", "د اذین او بطن تر منځ"), BiText("Prevent backward blood leak during systole", "د وینې بېرته تګ مخه نیسي"), BiText("Avascular leaflets fed by diffusion", "له وینې تغذیه کېږي"), BiText("Anchored by chordae tendineae", "په تارونو تړلي"), BiText("Mitral regurgitation/stenosis, endocarditis", "وال تنګوالی/لیک، انډوکارډایټس"), BiText("Closure generates the 'S1' (lub) heart sound", "د دوی بندېدل د S1 غږ جوړوي")),
                AnatomyHotspot("cv_aorta", 0.54f, 0.16f, BiText("Aorta & Great Arteries", "ایورټا شریان"), "Aorta", BiText("Exiting left ventricle", "له کیڼ بطن وتلی"), BiText("High-pressure elastic arterial highway", "ټول بدن ته وینه وړي"), BiText("Vasa vasorum", "دیوال رګونه"), BiText("Baroreceptors in aortic arch", "فشار حسوونکي"), BiText("Aortic dissection, aneurysm", "د ایورټا شلېدل"), BiText("Tearing chest-to-back pain = immediate emergency!", "د شا خوا ته سخت درد بیړنی دی!")),
                AnatomyHotspot("cv_cap", 0.80f, 0.78f, BiText("Capillaries & Veins", "کیپیلرونه او وریدونه"), "Vasa capillaria & venae", BiText("Tissue beds returning to SVC/IVC", "ټول نسجونه"), BiText("Gas exchange (capillaries) & low-pressure return (veins)", "تبادله او بېرته تګ"), BiText("Microvascular beds", "کوچني رګونه"), BiText("Smooth muscle vasomotor control", "تنګول/پراخول"), BiText("DVT, varicose veins, shock", "وینې ټوټه، شاک"), BiText("Check capillary refill (<2 s) & calf swelling", "د ګوتې رنګ (<۲ ثانیې) وګورئ"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_cv1", BiText("Which equation calculates Cardiac Output (CO)?", "د زړه د تولید (CO) سمه فورمول کومه ده؟"),
                    listOf(BiText("HR × Stroke Volume", "ضربان × یوځلي حجم"), BiText("BP ÷ RR", "فشار ÷ تنفس"), BiText("SpO2 × Temp", "اکسیجن × تودوخه"), BiText("Age × Weight", "عمر × وزن")),
                    0, BiText("Resting adult CO averages ~5 L/min (approx. 70 bpm × 70 mL).", "عادي تولید نږدې ۵ لیتره په دقیقه کې دی.")),
                ModuleMcq("aa_cv2", BiText("Closure of which valves creates the first heart sound (S1 'lub')?", "د کومو والونو بندېدل لومړی غږ (S1) جوړوي؟"),
                    listOf(BiText("Aortic & pulmonary", "ایورټیک او پلمونري"), BiText("Mitral & tricuspid (AV valves)", "میټرل او ټرای کسپډ"), BiText("Venous valves", "وریدي والونه"), BiText("Coronary sinus", "کورونري سینس")),
                    1, BiText("AV valves close at the start of ventricular contraction (systole), producing S1.", "د AV والونو بندېدل S1 غږ رامنځته کوي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 5. Respiratory System
        AdvancedAnatomyLesson(
            id = "adv_resp", systemNumber = 5,
            systemName = BiText("Respiratory System", "تنفسي سیستم"),
            structuresCovered = BiText("Upper Airways, Trachea, Bronchi, Lungs & Alveoli", "پورته لارې، قصبة الريه، برونکای، سږي او الویولي"),
            diagramKey = "adv_resp",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Bronchial Tree & Alveolar Unit", "د سږو او الویولي تعلیمي مقطع"),
            definition = BiText("Conducting airways and millions of gas-exchange alveoli supplying oxygen to blood and eliminating carbon dioxide to maintain acid-base balance.", "د هوا لارې او میلیونه کوچنۍ کڅوړې (الویولي) چې وینې ته اکسیجن ورکوي او CO2 وباسي."),
            location = BiText("Nasal cavity through thoracic cavity; right lung (3 lobes), left lung (2 lobes + cardiac notch).", "له پوزې تر سینې؛ ښی سږی ۳ لوپونه او کیڼ ۲ لوپونه لري."),
            structure = BiText("Trachea (C-rings), right (wider/shorter/vertical) & left bronchi, bronchioles, ~300 million alveoli (Type I exchange, Type II surfactant).", "قصبة الريه، برونکای، برونکیول او ~۳۰۰ میلیونه الویولي (سرفیکټنټ تولیدونکې حجرې)."),
            mainFunctions = BiText("Ventilation, alveolar gas diffusion, blood pH regulation, speech, humidification & innate defense (mucociliary escalator).", "تنفس، د ګازو تبادله، د pH توازن، غږ او د میکروبونو ایستل."),
            bloodSupply = BiText("Pulmonary arteries (low-pressure gas exchange) and bronchial arteries (airway wall nutrition).", "پلمونري شریانونه او برونکیل شریانونه."),
            nerveSupply = BiText("Phrenic nerve (diaphragm), intercostal nerves, vagus & sympathetic pulmonary plexus.", "فرینک، انټرکوسټل، ویګس او سمپاتیک اعصاب."),
            anatomicalRelationships = BiText("Pleural double membrane surrounds each lung; heart sits in left cardiac notch; esophagus runs behind trachea.", "پلورا پرده سږي پوښي؛ مرۍ د قصبة الريه شاته ده."),
            clinicalImportance = BiText("Right main bronchus captures aspirated objects/deep ET tubes most often; surfactant deficiency causes neonatal RDS; tension pneumothorax shifts trachea.", "بهرني توکي زیاتره ښي برونکس ته ځي؛ نیموتوریکس قصبة الريه بلې خوا ته اړوي."),
            commonDiseases = BiText("Asthma, Pneumonia, COPD, Tuberculosis, Pulmonary Embolism, Pneumothorax, Neonatal RDS.", "استما، سینه بغل، COPD، توبرکلوز، امبولي او نیموتوریکس."),
            nursingConsiderations = BiText("Auscultate lung fields systematically; track RR, SpO2, work of breathing; use high Fowler's position; COPD oxygen target 88–92% per guideline.", "د سږو غږونه واورئ، اکسیجن وڅارئ او COPD ناروغ کې ۸۸–۹۲٪ هدف وساتئ."),
            englishTerminology = listOf("Alveoli", "Surfactant", "Bronchiole", "Pleura", "Carina", "V/Q mismatch", "Hypercapnia", "Dyspnea"),
            pashtoExplanation = "د سږو الویولي ډېر نري دي او د وینې په کوچنیو رګونو پوښلي دي. سرفیکټنټ مایع نه پرېږدي چې دا کڅوړې د ساه ایستلو پر مهال سره ونښلي.",
            hotspots = listOf(
                AnatomyHotspot("re_trachea", 0.50f, 0.20f, BiText("Trachea & Carina", "قصبة الريه او کارینا"), "Trachea", BiText("Midline anterior neck/thorax", "د غاړې او سینې منځ"), BiText("Cartilage-ringed airway dividing at carina", "د هوا نلۍ"), BiText("Inferior thyroid & bronchial vessels", "تایرایډ او برونکیل رګونه"), BiText("Vagus nerve", "ویګس عصب"), BiText("Obstruction, tracheomalacia", "بندښت"), BiText("Confirm ET tube stays above carina on CXR", "د ET ټیوب ځای وګورئ")),
                AnatomyHotspot("re_rmb", 0.36f, 0.36f, BiText("Right Main Bronchus", "ښی اصلي برونکس"), "Bronchus principalis dexter", BiText("Right hilum", "د ښي سږي دروازه"), BiText("Wider, shorter, more vertical route", "پراخ، لنډ او نیغ"), BiText("Bronchial arteries", "برونکیل"), BiText("Pulmonary plexus", "سږو اعصاب"), BiText("Foreign-body aspiration, right-mainstem intubation", "بهرنی شی"), BiText("Listen bilaterally after intubation!", "له ټیوب وروسته دواړه سږي واورئ")),
                AnatomyHotspot("re_lobes", 0.30f, 0.58f, BiText("Right Lung (3 Lobes)", "ښی سږی (۳ لوپونه)"), "Pulmo dexter", BiText("Right hemithorax", "ښۍ سینه"), BiText("Superior, middle & inferior gas-exchange lobes", "۳ برخې"), BiText("Pulmonary circulation", "پلمونري"), BiText("Autonomic plexus", "اتونومیک"), BiText("Lobar pneumonia, pleural effusion", "سینه بغل، اوبه"), BiText("Auscultate right middle lobe anteriorly/axilla", "منځنی لوپ مخکې نه واورئ")),
                AnatomyHotspot("re_left", 0.68f, 0.58f, BiText("Left Lung (2 Lobes)", "کیڼ سږی (۲ لوپونه)"), "Pulmo sinister", BiText("Left hemithorax", "کیڼه سینه"), BiText("Superior & inferior lobes + cardiac notch", "۲ برخې او د زړه ځای"), BiText("Pulmonary circulation", "پلمونري"), BiText("Autonomic plexus", "اتونومیک"), BiText("Pneumonia, collapse", "سینه بغل"), BiText("Smaller slightly to accommodate heart apex", "د زړه لپاره لږ کوچنی دی")),
                AnatomyHotspot("re_alv", 0.72f, 0.80f, BiText("Alveolar-Capillary Unit", "الویولي او رګونه"), "Alveoli pulmonis", BiText("Terminal air sacs", "وروستۍ هوا کڅوړې"), BiText("O2/CO2 diffusion + Type II surfactant", "د ګازو تبادله"), BiText("Pulmonary capillary network", "کیپیلر شبکه"), BiText("None directly in epithelium", "بې مستقیم عصب"), BiText("Pulmonary edema, ARDS, emphysema", "اوبه، ARDS"), BiText("High PEEP/CPAP recruits collapsed alveoli", "CPAP بندې کڅوړې پرانیزي"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_re1", BiText("Why do aspirated foreign bodies most often lodge in the right main bronchus?", "ولې بهرنی شی زیاتره ښي برونکس ته ځي؟"),
                    listOf(BiText("It is longer and narrower", "اوږد او تنګ دی"), BiText("It is wider, shorter, and more vertical", "پراخ، لنډ او نیغ دی"), BiText("Left lung has no bronchus", "کیڼ برونکس نلري"), BiText("Right lung is higher", "پورته دی")),
                    1, BiText("The straighter angle of the right main bronchus directs aspirated items and deep tubes rightward.", "د ښي برونکس نیغوالی لوی علت دی.")),
                ModuleMcq("aa_re2", BiText("Which alveolar cell produces surfactant to prevent lung collapse?", "کومې حجرې سرفیکټنټ تولیدوي؟"),
                    listOf(BiText("Type I pneumocytes", "نوع I"), BiText("Type II pneumocytes", "نوع II"), BiText("Kupffer cells", "کوفر"), BiText("RBCs", "سرې حجرې")),
                    1, BiText("Type II pneumocytes secrete surfactant; prematurity deficiency leads to neonatal RDS.", "د نوع II کمښت RDS رامنځته کوي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 6. Digestive System
        AdvancedAnatomyLesson(
            id = "adv_digestive", systemNumber = 6,
            systemName = BiText("Digestive System", "هاضمي سیستم"),
            structuresCovered = BiText("Esophagus, Stomach, Intestines, Liver, Gallbladder & Pancreas", "مرۍ، معده، کولمې، ځیګر، تریخی او پانقراس"),
            diagramKey = "adv_gi",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: GI Tract & Accessory Organs", "د هاضمي نل او اړوند غړو تعلیمي مقطع"),
            definition = BiText("A continuous muscular tube from mouth to anus plus accessory glands (liver, gallbladder, pancreas) responsible for digestion, nutrient absorption, and waste elimination.", "له خولې تر مقعد یو دوامداره نل او مرستندویه غدې (ځیګر، تریخی، پانقراس) چې خواړه هضموي او مواد جذبوي."),
            location = BiText("Oral cavity through mediastinum (esophagus) into abdominal and pelvic cavities.", "له خولې تر سینې او بیا په ګېډه او حیض کې."),
            structure = BiText("4 histological layers: mucosa, submucosa, muscularis externa, serosa/adventitia. Small intestine has villi/microvilli multiplying surface area.", "۴ طبقې؛ کوچنۍ کولمې واړه ویلي (Villi) لري چې جذب زیاتوي."),
            mainFunctions = BiText("Ingestion, mechanical/chemical digestion, absorption (iron duodenum, B12 terminal ileum), bile/detoxification, water reclamation, elimination.", "خواړه هضم، جذب (B12 وروستی ایلیم کې)، صفرا، د زهرونو پاکول او د اوبو جذب."),
            bloodSupply = BiText("Celiac trunk (foregut), SMA (midgut), IMA (hindgut); nutrient-rich venous drainage via portal vein to liver.", "سیلیک، SMA، IMA شریانونه او پورټل رګ."),
            nerveSupply = BiText("Enteric nervous system (myenteric & submucosal plexuses), vagus CN X (promotes), sympathetic (inhibits).", "انټریک اعصاب، ویګس (حرکت زیاتوي) او سمپاتیک."),
            anatomicalRelationships = BiText("Liver sits RUQ under diaphragm; stomach LUQ; appendix RLQ at McBurney's point.", "ځیګر ښي پورته، معده کیڼ پورته او اپنډکس ښي لاندې (مک برني نقطه) کې."),
            clinicalImportance = BiText("Upper GI bleed causes melena/hematemesis; McBurney's tenderness flags appendicitis; cirrhosis raises portal pressure causing varices & ascites.", "معدې وینه تور غایطه مواد جوړوي؛ د ځیګر سیروز اسایټس او واریسونه راولي."),
            commonDiseases = BiText("GERD, Peptic Ulcer, Appendicitis, Cholecystitis, Hepatitis/Cirrhosis, Gastroenteritis, Pancreatitis, Bowel Obstruction.", "د معدې زخم، اپنډیسایټس، د تریخي ډبرې، هیپاټایټس او د کولمو بندښت."),
            nursingConsiderations = BiText("Inspect/auscultate/percuss/palpate (auscultate BEFORE palpating!); verify NG tube placement by aspirate pH + external mark; track I&O & stool.", "لومړی غږ واورئ بیا لمس کړئ؛ NG ټیوب pH وڅارئ."),
            englishTerminology = listOf("Peristalsis", "Villi", "Portal vein", "McBurney's point", "Duodenum", "Terminal ileum", "Melena", "Ascites"),
            pashtoExplanation = "ځیګر ۷۵٪ وینه د پورټل رګ له لارې له کولمو اخلي تر څو درمل او خواړه پاک کړي. د اپنډیسایټس درد زیاتره د ښي لاندې ګېډې مک برني نقطه کې وي.",
            hotspots = listOf(
                AnatomyHotspot("gi_liver", 0.34f, 0.28f, BiText("Liver & Gallbladder", "ځیګر او تریخی"), "Hepar & vesica biliaris", BiText("RUQ under diaphragm", "ښۍ پورته ګېډه"), BiText("Detoxification, albumin, clotting factors & bile storage", "پاکول، پروټین او صفرا"), BiText("Portal vein (75%) + hepatic artery (25%)", "پورټل رګ او هیپاتیک شریان"), BiText("Hepatic plexus", "هیپاتیک اعصاب"), BiText("Hepatitis, cirrhosis, gallstones", "هیپاټایټس، سیروز، تیږې"), BiText("Watch jaundice, INR & right-upper pain", "ژیړی او INR وګورئ")),
                AnatomyHotspot("gi_stomach", 0.64f, 0.32f, BiText("Stomach", "معده"), "Gaster", BiText("LUQ under ribs", "کیڼه پورته ګېډه"), BiText("Acid/pepsin digestion & intrinsic factor for B12", "تیزاب، هضم او B12 فکتور"), BiText("Left/right gastric & gastroepiploic", "معدې شریانونه"), BiText("Vagus CN X", "ویګس عصب"), BiText("Peptic ulcer, gastritis, GI bleed", "زخم، خونریزي"), BiText("Avoid NSAIDs in active ulcer disease", "په زخم کې NSAID منع دي")),
                AnatomyHotspot("gi_pancreas", 0.56f, 0.44f, BiText("Pancreas", "پانقراس"), "Pancreas", BiText("Retroperitoneal behind stomach", "د معدې شاته"), BiText("Digestive enzymes (exocrine) + insulin/glucagon", "انزایمونه او انسولین"), BiText("Splenic & pancreaticoduodenal", "سپیلینک شریان"), BiText("Autonomic plexus", "اتونومیک"), BiText("Acute pancreatitis, diabetes", "د پانقراس التهاب، شکر"), BiText("Severe epigastric pain radiating to back flags pancreatitis", "شا ته تلونکی درد مهم دی")),
                AnatomyHotspot("gi_small", 0.50f, 0.64f, BiText("Small Intestine (Villi)", "کوچنۍ کولمه"), "Intestinum tenue", BiText("Central abdomen", "منځنۍ ګېډه"), BiText("Primary site of nutrient, iron & B12 absorption", "د خوړو اصلي جذب"), BiText("Superior mesenteric artery (SMA)", "SMA شریان"), BiText("Enteric + vagus", "انټریک اعصاب"), BiText("Obstruction, celiac disease, cholera", "بندښت، کولرا"), BiText("High-pitched tinkling sounds signal obstruction", "تېز غږونه د بندښت نښه ده")),
                AnatomyHotspot("gi_appendix", 0.32f, 0.78f, BiText("Colon & Appendix (RLQ)", "لویه کولمه او اپنډکس"), "Colon & appendix", BiText("McBurney's point RLQ", "ښۍ لاندې ګېډه"), BiText("Water absorption & stool formation", "د اوبو جذب"), BiText("SMA & IMA branches", "SMA او IMA"), BiText("Autonomic plexuses", "اتونومیک"), BiText("Appendicitis, colitis, colon cancer", "اپنډیسایټس، سرطان"), BiText("Sudden pain relief after appendicitis can mean perforation!", "ناڅاپه ارامښت د چاودنې خطر دی"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_gi1", BiText("What is the correct abdominal exam order to avoid falsely altering bowel sounds?", "د ګېډې معاینې سم ترتیب کوم دی؟"),
                    listOf(BiText("Palpate -> Inspect -> Auscultate", "لمس -> کتنه -> غږ"), BiText("Inspect -> Auscultate -> Percuss -> Palpate", "کتنه -> غږ -> ټکول -> لمس"), BiText("Percuss -> Palpate -> Inspect", "ټکول -> لمس -> کتنه"), BiText("Order does not matter", "توپیر نلري")),
                    1, BiText("Palpation stimulates peristalsis and creates false bowel sounds, so always auscultate first.", "لمس د کولمو غږ بدلوي؛ تل لومړی غږ واورئ.")),
                ModuleMcq("aa_gi2", BiText("Where is Vitamin B12 absorbed when bound to intrinsic factor?", "ویټامین B12 چیرې جذبېږي؟"),
                    listOf(BiText("Esophagus", "مرۍ"), BiText("Terminal ileum", "وروستی ایلیم"), BiText("Rectum", "مقعد"), BiText("Gallbladder", "تریخی")),
                    1, BiText("Terminal ileum resection or pernicious anemia causes B12-deficiency megaloblastic anemia.", "د وروستي ایلیم زیان B12 کموي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 7. Urinary System
        AdvancedAnatomyLesson(
            id = "adv_urinary", systemNumber = 7,
            systemName = BiText("Urinary System", "بولي سیستم"),
            structuresCovered = BiText("Kidneys, Nephrons, Ureters, Bladder & Urethra", "پښتورګي، نفرونونه، یورټر، مثانه او یورترا"),
            diagramKey = "adv_renal",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Kidney & Nephron Filtration", "د پښتورګي او نفرون تعلیمي مقطع"),
            definition = BiText("Two kidneys, two ureters, the urinary bladder, and urethra filtering blood to excrete metabolic waste and maintain fluid, electrolyte, acid-base, and BP homeostasis.", "پښتورګي، نلونه، مثانه او بولي لاره چې وینه پاکوي او اوبه، مالګې او فشار تنظیموي."),
            location = BiText("Kidneys retroperitoneal at T12–L3 (right slightly lower under liver); bladder inside pelvis behind pubic symphysis.", "پښتورګي شا ته T12–L3 کې؛ مثانه په حیض کې."),
            structure = BiText("Cortex, medullary pyramids, renal pelvis, ~1 million nephrons per kidney (glomerulus, PCT, loop of Henle, DCT, collecting duct).", "قشر، میډولا، رینل پیلویس او یو میلیون نفرونونه."),
            mainFunctions = BiText("GFR waste clearance (urea/creatinine), electrolyte/pH regulation, RAAS blood pressure control, EPO red-cell stimulation, Vitamin D activation.", "وینه پاکول، مالګې/تیزابیت، فشار (RAAS)، EPO او ویټامین D فعالول."),
            bloodSupply = BiText("Renal arteries directly off abdominal aorta (~20–25% of cardiac output).", "رینل شریانونه (د زړه ۲۰–۲۵٪ وینه)."),
            nerveSupply = BiText("Autonomic renal plexus; pelvic splanchnic nerves control bladder detrusor voiding.", "رینل او حوصلي اعصاب."),
            anatomicalRelationships = BiText("Adrenal glands sit atop kidneys; ureters cross iliac vessels to enter bladder base.", "اډرینل غدې پر سر دي؛ یورټر مثانې ته ننوځي."),
            clinicalImportance = BiText("Oliguria (<0.5 mL/kg/hr) is an early shock/AKI warning; hyperkalemia threatens lethal arrhythmia; shorter female urethra elevates UTI risk.", "کم ادرار د شاک/پښتورګو زیان نښه ده؛ لوړ پوتاشیم خطرناکه بې نظمي جوړوي."),
            commonDiseases = BiText("UTI/Pyelonephritis, Kidney Stones, AKI, CKD, Glomerulonephritis, Nephrotic Syndrome, Urinary Retention.", "بولي انتان، ډبرې، حاد/مزمن زیان، نفروټیک سنډروم."),
            nursingConsiderations = BiText("Track strict hourly intake & output; monitor creatinine, eGFR & K+; maintain sterile closed Foley drainage kept below bladder level.", "ادرار په ساعت کې وڅارئ؛ کریټینین/K+ او د کتیټر تعقیم وساتئ."),
            englishTerminology = listOf("Nephron", "Glomerulus", "GFR", "RAAS", "Oliguria", "Anuria", "Erythropoietin", "Retroperitoneal"),
            pashtoExplanation = "پښتورګي یوازې ادرار نه جوړوي بلکې د وینې فشار، د وینې سور رګونه (EPO) او د هډوکو روغتیا (ویټامین D) هم کنټرولوي.",
            hotspots = listOf(
                AnatomyHotspot("ur_cortex", 0.38f, 0.28f, BiText("Renal Cortex & Glomeruli", "قشر او ګلومیرولس"), "Cortex renalis", BiText("Outer kidney rim", "د پښتورګي بهرنۍ برخه"), BiText("Filtration of plasma into Bowman's capsule", "د پلازما تصفیه"), BiText("Afferent/efferent arterioles", "رینل شریانکې"), BiText("Sympathetic tone", "سمپاتیک"), BiText("Glomerulonephritis, nephrotic syndrome", "د تصفیې التهاب"), BiText("Foamy urine/proteinuria signals glomerular injury", "په ادرار کې پروټین مهمه نښه ده")),
                AnatomyHotspot("ur_medulla", 0.56f, 0.44f, BiText("Medulla & Loop of Henle", "میډولا او هنلي کړۍ"), "Medulla renalis", BiText("Middle pyramids", "منځني اهرامونه"), BiText("Concentrates urine & conserves water", "ادرار غلیظوي"), BiText("Vasa recta", "واسا ریکټا"), BiText("Autonomic", "اتونومیک"), BiText("ATN, dehydration", "کم اوبۍ زیان"), BiText("Loop diuretics act directly in thick ascending limb", "لازیکس دلته کار کوي")),
                AnatomyHotspot("ur_pelvis", 0.50f, 0.60f, BiText("Renal Pelvis & Ureter", "رینل پیلویس او یورټر"), "Pelvis renalis", BiText("Medial hilum descending to bladder", "د پښتورګي دروازه تر مثانې"), BiText("Collects urine & propels via peristalsis", "ادرار مثانې ته وړي"), BiText("Renal & ureteric branches", "یورټریک رګونه"), BiText("T11–L2 pain fibers", "عصبي ریښې"), BiText("Kidney stones (flank-to-groin pain!)", "تیږه، سخت درد"), BiText("Strain urine for stones if ordered; hydrate safely", "که سپارښتنه وي ادرار چاڼ کړئ")),
                AnatomyHotspot("ur_bladder", 0.50f, 0.80f, BiText("Urinary Bladder", "مثانه"), "Vesica urinaria", BiText("Anterior pelvic cavity", "مخکینی حیض"), BiText("Muscular reservoir (detrusor) storing urine", "ادرار ذخیره کوي"), BiText("Internal iliac branches", "ایلیک شریانونه"), BiText("Pelvic/pudendal nerves", "حوصلي اعصاب"), BiText("Cystitis, retention, bladder cancer", "انتان، بندښت"), BiText("Painless gross hematuria requires cancer evaluation", "بې درد وینه معاینه غواړي"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_ur1", BiText("What adult hourly urine output below which oliguria/shock should be flagged?", "له کومې کچې کم ادرار د اوليګوریا/شاک نښه ده؟"),
                    listOf(BiText("<0.5 mL/kg/hr", "<۰.۵ mL/kg/hr"), BiText("2.0 mL/kg/hr", "۲.۰"), BiText("5.0 mL/kg/hr", "۵.۰"), BiText("10 mL/kg/hr", "۱۰")),
                    0, BiText("Urine output <0.5 mL/kg/hr (<400 mL/day) signals poor kidney perfusion requiring prompt evaluation.", "کم ادرار د شاک یا AKI لومړنۍ نښه ده.")),
                ModuleMcq("aa_ur2", BiText("Which hormone secreted by kidneys stimulates red blood cell production?", "پښتورګي د سرو حجرو لپاره کوم هورمون جوړوي؟"),
                    listOf(BiText("Insulin", "انسولین"), BiText("Erythropoietin (EPO)", "ایریتروپوایټین (EPO)"), BiText("Thyroxine", "تایروکسین"), BiText("Glucagon", "ګلوکاګون")),
                    1, BiText("Loss of EPO in chronic kidney disease explains chronic renal anemia.", "په CKD کې د EPO کمښت کم خوني راولي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 8. Reproductive System
        AdvancedAnatomyLesson(
            id = "adv_repro", systemNumber = 8,
            systemName = BiText("Reproductive System", "تناسلي سیستم"),
            structuresCovered = BiText("Male & Female Reproductive Organs & Pregnancy Anatomy", "نارینه او ښځینه تناسلي غړي او حمل"),
            diagramKey = "adv_repro",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Female & Male Pelvic Anatomy", "د تناسلي غړو تعلیمي مقطع"),
            definition = BiText("Sex-specific organs producing gametes (sperm/ova), sex hormones (testosterone/estrogen/progesterone), and supporting fetal development and childbirth.", "هغه غړي چې نسل، هورمونونه او حمل او زیږون ممکن کوي."),
            location = BiText("Female internal organs in pelvic cavity (ovaries, fallopian tubes, uterus, cervix, vagina); male organs in scrotum & pelvis (testes, epididymis, vas, prostate).", "ښځینه په حیض کې؛ نارینه په کڅوړه (scrotum) او حیض کې."),
            structure = BiText("Uterus (perimetrium, thick myometrium, endometrium); ovaries & fimbriated tubes; testes (seminiferous tubules), prostate surrounding proximal urethra.", "رحم (۳ طبقې)، تخمدانونه، ټیوبونه؛ خصیې او پروسټات غده."),
            mainFunctions = BiText("Gametogenesis, hormonal cycles, fertilization (ampulla of tube), implantation (uterus), labor contractions, lactation.", "تخمک/سپرم تولید، هورموني دوران، القاح، حمل او زیږون."),
            bloodSupply = BiText("Uterine & ovarian arteries (female); testicular & internal iliac/pudendal arteries (male).", "رحمي، تخمداني او خصیوي شریانونه."),
            nerveSupply = BiText("Autonomic hypogastric/pelvic plexuses & pudendal nerve (S2–S4).", "حوصلي او پودنډل اعصاب."),
            anatomicalRelationships = BiText("Uterus sits between bladder (anterior) & rectum (posterior); male urethra passes straight through prostate gland.", "رحم د مثانې او مقعد تر منځ دی؛ نارینه یورترا له پروسټات تېرېږي."),
            clinicalImportance = BiText("Sudden testicular pain = rule out torsion (surgical emergency!); ectopic pregnancy causes missed period + abdominal pain + shock; BPH compresses urethra.", "د خصیې ناڅاپي درد عاجل عملیات غواړي؛ له رحم بهر حمل خطرناک دی."),
            commonDiseases = BiText("Preeclampsia, Postpartum Hemorrhage, Ectopic Pregnancy, Cervical Cancer, BPH, Testicular Torsion, STIs.", "پری ایکلمپشیا، PPH، خارج‌رحمي حمل، BPH او تناسلي انتانات."),
            nursingConsiderations = BiText("Ensure dignity, privacy & informed consent during pelvic/breast exams; check pregnancy test in reproductive-age females before X-ray/teratogens.", "پټوالی او احترام وساتئ؛ له اکسرې مخکې د حمل ټېسټ وڅېړئ."),
            englishTerminology = listOf("Endometrium", "Myometrium", "Fallopian tube", "Cervix", "Prostate", "Epididymis", "Ectopic", "Torsion"),
            pashtoExplanation = "القاح زیاتره په فالوپین ټیوب کې کېږي، نه په رحم کې. که جنین په ټیوب کې پاتې شي خطرناک خارج‌رحمي حمل رامنځته کېږي.",
            hotspots = listOf(
                AnatomyHotspot("rp_uterus", 0.36f, 0.44f, BiText("Uterus & Endometrium", "رحم"), "Uterus", BiText("Midline pelvis", "د حیض منځ"), BiText("Houses & nourishes fetus; contracts during labor", "جنین ساتي او زیږون کې انقباض کوي"), BiText("Uterine arteries", "رحمي شریانونه"), BiText("T11–L1 / S2–S4", "اعصاب"), BiText("PPH, fibroids, endometrial cancer", "خونریزي، فایبروایډ"), BiText("Boggy soft uterus postpartum = uterine atony -> massage!", "نرم رحم د خونریزۍ نښه ده")),
                AnatomyHotspot("rp_tube", 0.24f, 0.32f, BiText("Fallopian Tube & Ovary", "ټیوب او تخمدان"), "Tuba uterina & ovarium", BiText("Lateral pelvis", "د حیض اړخ"), BiText("Ovulation, hormones & fertilization site", "تخمک او القاح"), BiText("Ovarian arteries", "تخمداني"), BiText("Autonomic", "اتونومیک"), BiText("Ectopic pregnancy, ovarian torsion", "خارج‌رحمي حمل"), BiText("Unilateral pain + missed period = urgent ectopic screen", "د درد سره ځنډ حمل معاینه کړئ")),
                AnatomyHotspot("rp_cervix", 0.36f, 0.64f, BiText("Cervix", "د رحم غاړه"), "Cervix uteri", BiText("Lower uterine neck", "د رحم لاندنۍ برخه"), BiText("Barrier during pregnancy; dilates to 10 cm in labor", "په زیږون کې ۱۰ سانتي خلاصېږي"), BiText("Uterine/vaginal arteries", "رحمي"), BiText("Pelvic plexus", "حوصلي"), BiText("Cervical cancer (HPV!), insufficiency", "سرطان (HPV!)"), BiText("HPV vaccination & Pap screening prevent cancer", "HPV واکسین سرطان دروي")),
                AnatomyHotspot("rp_prostate", 0.70f, 0.56f, BiText("Prostate & Urethra", "پروسټات غده"), "Prostata", BiText("Beneath male bladder", "د مثانې لاندې"), BiText("Produces seminal fluid; surrounds urethra", "د منی مایع جوړوي"), BiText("Inferior vesical arteries", "بولي رګونه"), BiText("Pelvic plexus", "حوصلي"), BiText("BPH (retention), prostatitis, cancer", "غټېدل، سرطان"), BiText("Hesitancy/weak stream flags BPH obstruction", "د ادرار کم جریان مهم دی")),
                AnatomyHotspot("rp_testis", 0.72f, 0.80f, BiText("Testis & Spermatic Cord", "خصیه"), "Testis", BiText("Scrotum", "کڅوړه"), BiText("Sperm & testosterone production", "سپرم او هورمون"), BiText("Testicular artery", "خصیوي شریان"), BiText("Genitofemoral nerve", "جینټوفیمورل"), BiText("Testicular torsion (6-hour emergency!)", "تاوېدل (بیړنی!)"), BiText("Sudden severe scrotal pain -> immediate urology referral!", "ناڅاپي سخت درد فوري روغتون غواړي"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_rp1", BiText("Where does normal fertilization typically occur?", "نورماله القاح معمولا چیرې کېږي؟"),
                    listOf(BiText("Vagina", "اندام"), BiText("Ampulla of fallopian tube", "فالوپین ټیوب"), BiText("Cervix", "د رحم غاړه"), BiText("Bladder", "مثانه")),
                    1, BiText("Fertilization occurs in the fallopian tube, then the zygote travels into the uterus for implantation.", "القاح په ټیوب کې ترسره کېږي.")),
                ModuleMcq("aa_rp2", BiText("Why is sudden severe unilateral testicular pain treated as a surgical emergency?", "د خصیې ناڅاپي سخت درد ولې عاجل دی؟"),
                    listOf(BiText("Rule out testicular torsion before ischemia", "د تاوېدو ردول"), BiText("It improves with sleep", "په خوب سمېږي"), BiText("Routine headache cause", "سر درد راولي"), BiText("Never urgent", "عاجل نه دی")),
                    0, BiText("Testicular torsion twists blood supply; permanent tissue loss rises rapidly after ~6 hours.", "د وینې بندېدل ژر دایمي زیان اړوي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 9. Endocrine System
        AdvancedAnatomyLesson(
            id = "adv_endo", systemNumber = 9,
            systemName = BiText("Endocrine System", "انډوکراین (هورموني) سیستم"),
            structuresCovered = BiText("Pituitary, Thyroid, Parathyroid, Adrenals & Pancreas", "پیټویټري، تایرایډ، پاراتایرایډ، اډرینل او پانقراس"),
            diagramKey = "adv_endo",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Hypothalamic–Endocrine Axis", "د هورموني غدو تعلیمي نقشه"),
            definition = BiText("Ductless hormone-secreting glands communicating slowly via bloodstream using negative feedback loops to regulate metabolism, growth, glucose, calcium, and stress.", "بې نلکه غدې چې هورمونونه وینې ته خوشې کوي او میټابولیزم، شکر، کلسیم، وده او فشار تنظیموي."),
            location = BiText("Scattered: brain base (pituitary), neck (thyroid/parathyroid), atop kidneys (adrenals), behind stomach (pancreas).", "مغز (پیټویټري)، غاړه (تایرایډ)، پښتورګو سر (اډرینل) او ګېډه (پانقراس)."),
            structure = BiText("Richly vascularized secretory epithelia (follicles in thyroid, islets of Langerhans in pancreas, cortex/medulla in adrenals).", "له رګونو ډک افرازي نسجونه لکه لانګرهانس ټاپوګان او تایرایډ فولیکولونه."),
            mainFunctions = BiText("Energy/BMR (T3/T4), glucose balance (insulin/glucagon), stress/electrolytes (cortisol/aldosterone), calcium homeostasis (PTH/calcitonin).", "انرژي، د شکر توازن، فشار/فشار مقابله او د کلسیم کنټرول."),
            bloodSupply = BiText("Dense fenestrated capillaries (hypophyseal portal, thyroid, adrenal, pancreatic arteries).", "ځانګړي سوری لرونکي کیپیلرونه."),
            nerveSupply = BiText("Hypothalamic neurohormonal control; sympathetic fibers trigger adrenal medulla catecholamines.", "هایپوتالموس او سمپاتیک اعصاب."),
            anatomicalRelationships = BiText("Pituitary sits beneath optic chiasm (tumors cut lateral vision!); recurrent laryngeal nerve runs behind thyroid.", "د پیټویټري تومور لید تنګوي؛ د غږ عصب د تایرایډ شاته دی."),
            clinicalImportance = BiText("DKA, thyroid storm, adrenal crisis, and severe hypoglycemia are fatal if missed; never stop chronic steroids abruptly.", "DKA، تایرایډ طوفان او ټیټ شکر ژوند اخلي؛ اوږدمهاله سټیرایډ ناڅاپه مه بندوئ."),
            commonDiseases = BiText("Diabetes Mellitus, Hypo/Hyperthyroidism, Cushing, Addison Disease, Goiter, Hyperparathyroidism.", "شکر، د تایرایډ کموالی/زیاتوالی، کوشنګ او اډیسن."),
            nursingConsiderations = BiText("Monitor blood glucose & ketones; watch airway/stridor & tetany (low Ca2+) post-thyroidectomy; rotate insulin injection sites.", "د تایرایډ جراحۍ وروسته ساه او کلسیم وګورئ؛ د شکر کچه وڅارئ."),
            englishTerminology = listOf("Negative feedback", "Islets of Langerhans", "Cortisol", "Aldosterone", "TSH", "Insulin", "Tetany", "Chiasm"),
            pashtoExplanation = "اکثره هورمونونه د منفي فیډبیک له مخې کار کوي: کله چې په وینه کې T3/T4 یا کورټیسول زیات شي، مغز یې امر کموي تر څو توازن پاتې شي.",
            hotspots = listOf(
                AnatomyHotspot("en_pit", 0.50f, 0.14f, BiText("Pituitary Gland", "پیټویټري غده"), "Hypophysis", BiText("Sella turcica below brain", "د مغز لاندې"), BiText("Master gland controlling thyroid, adrenal, gonads & growth", "د نورو غدو مشره غده"), BiText("Hypophyseal portal system", "پورټل رګونه"), BiText("Hypothalamic stalk", "هایپوتالموس"), BiText("Prolactinoma, acromegaly, DI", "تومور، ډایبټیس انسیپیډس"), BiText("Bitemporal vision loss warns of optic chiasm compression", "اړخیز لید ورکېدل مهم دي")),
                AnatomyHotspot("en_thyroid", 0.50f, 0.30f, BiText("Thyroid & Parathyroids", "تایرایډ او پاراتایرایډ"), "Glandula thyroidea", BiText("Anterior neck over trachea", "د غاړې مخ"), BiText("T3/T4 metabolism; PTH raises serum calcium", "میټابولیزم او کلسیم"), BiText("Superior/inferior thyroid", "تایرایډ شریانونه"), BiText("Recurrent laryngeal nearby", "د غږ عصب"), BiText("Hypothyroidism, Graves, hypocalcemia", "ګویټر، ټیټ کلسیم"), BiText("Post-op check hoarseness, airway & tingling lips (low Ca2+)", "جراحۍ وروسته ساه او شونډو بې حسي وګورئ")),
                AnatomyHotspot("en_adrenal", 0.42f, 0.54f, BiText("Adrenal Glands", "اډرینل غدې"), "Glandula suprarenalis", BiText("Atop each kidney", "د پښتورګو پر سر"), BiText("Cortisol, aldosterone & adrenaline (fight-or-flight)", "سټریس، مالګه او اډرینالین"), BiText("3 adrenal arteries", "درې شریانونه"), BiText("Preganglionic sympathetic", "سمپاتیک"), BiText("Addison crisis, Cushing, pheochromocytoma", "اډیسن، کوشنګ"), BiText("Abrupt withdrawal of chronic steroids triggers adrenal crisis!", "سټیرایډ ناڅاپه مه بندوئ")),
                AnatomyHotspot("en_pancreas", 0.60f, 0.66f, BiText("Pancreatic Islets", "د پانقراس ټاپوګان"), "Insulae pancreaticae", BiText("Endocrine pancreas", "د پانقراس دننه"), BiText("Beta cells make insulin; Alpha cells make glucagon", "انسولین او ګلوکاګون"), BiText("Splenic/pancreatic arteries", "پانقراس رګونه"), BiText("Autonomic", "اتونومیک"), BiText("Type 1/2 Diabetes, DKA, hypoglycemia", "شکر، DKA"), BiText("Classic hypoglycemia: shaky, sweaty, confused -> rapid glucose!", "د لړزې/خولې پر مهال شکر چک کړئ"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_en1", BiText("Which visual finding suggests a pituitary adenoma compressing the optic chiasm?", "کومه لید ستونزه د پیټویټري تومور نښه ده؟"),
                    listOf(BiText("Loss of outer peripheral vision (bitemporal hemianopia)", "د اړخونو لید کمېدل"), BiText("Color blindness only", "یوازې رنګ نه لیدل"), BiText("Normal vision", "عادي لید"), BiText("Dry eyes", "وچې سترګې")),
                    0, BiText("Crossing nasal fibers at the optic chiasm cause loss of outer visual fields when compressed.", "د تومور فشار اړخیز لید کموي.")),
                ModuleMcq("aa_en2", BiText("Why must post-thyroidectomy patients be monitored for tingling lips and muscle spasms?", "د تایرایډ جراحۍ وروسته ولې د شونډو بې حسي کتل کېږي؟"),
                    listOf(BiText("High sugar", "لوړ شکر"), BiText("Low calcium from parathyroid disturbance", "د پاراتایرایډ زیان له امله ټیټ کلسیم"), BiText("Fever", "تبه"), BiText("Low sodium", "ټیټ سوډیم")),
                    1, BiText("Hypocalcemia triggers neuromuscular irritability (Chvostek/Trousseau) and can cause laryngospasm.", "ټیټ کلسیم د عضلو تشنج او ساه بندېدل راولي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 10. Lymphatic System
        AdvancedAnatomyLesson(
            id = "adv_lymph", systemNumber = 10,
            systemName = BiText("Lymphatic System", "لمفاوي سیستم"),
            structuresCovered = BiText("Lymph Vessels, Nodes, Spleen, Thymus & Thoracic Duct", "لمفاوي رګونه، غدې، توری او تایمس"),
            diagramKey = "adv_lymph",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Lymph Node & Fluid Return", "د لمف غدې او مایع دوران تعلیمي مقطع"),
            definition = BiText("A one-way drainage network of vessels, filtering nodes, spleen, thymus, and MALT returning leaked interstitial fluid to venous blood and absorbing dietary fats.", "د یوه طرف رګونو او غدو شبکه چې اضافي اوبه وینې ته بېرته وړي، غوړ جذبوي او دفاعي حجرې ساتي."),
            location = BiText("Nodes clustered in neck, axilla, groin, mediastinum & mesentery; spleen in LUQ under ribs 9–11; thoracic duct empties into left venous angle.", "غدې غاړه، تخرګ او ورن کې؛ توری په کیڼه پورته ګېډه کې."),
            structure = BiText("Blind-ended permeable lymphatic capillaries, valved collecting vessels, bean-shaped lymph nodes, spleen (red/white pulp), thoracic duct.", "لمفاوي رګونه، والونه، د لوبیا شکله غدې او توری."),
            mainFunctions = BiText("Drain ~3 L/day interstitial fluid, absorb intestinal fats (lacteals/chyle), filter pathogens/cancer cells, recycle aged RBCs (spleen).", "ورځنۍ مایع تصفیه، د غوړو جذب، میکروب فلټر او د زړو سرو حجرو پاکول."),
            bloodSupply = BiText("Splenic artery (spleen); hilar vessels supplying every lymph node.", "سپیلینک شریان او وړې رګونه."),
            nerveSupply = BiText("Autonomic fibers accompanying vascular walls.", "اتونومیک اعصاب."),
            anatomicalRelationships = BiText("Thoracic duct drains ~75% of body (everything EXCEPT right upper quadrant) beside Virchow's left supraclavicular node.", "ټوراسک نل ۷۵٪ بدن کیڼې غاړې ته تشوي."),
            clinicalImportance = BiText("Hard painless fixed nodes warn of malignancy (Virchow node = GI cancer!); ruptured spleen in trauma causes hidden shock; axillary dissection risks lymphedema.", "کلکه بې درد غده د سرطان نښه ده؛ د توري شلېدل پټ شاک جوړوي."),
            commonDiseases = BiText("Lymphedema, Lymphadenitis, Lymphoma, Splenomegaly/Rupture, Infectious Mononucleosis, Filariasis.", "لمف پړسوب، لمفوما، د توري غټېدل/شلېدل."),
            nursingConsiderations = BiText("Avoid BP cuffs, IVs & blood draws on limbs with lymphedema or post-mastectomy; never palpate an enlarged tender spleen vigorously.", "په پړسېدلي لاس فشار/ستنه مه لګوئ؛ لوی توری په زور مه فشاروئ."),
            englishTerminology = listOf("Lymph", "Thoracic duct", "Virchow node", "Lymphedema", "Spleen", "Lacteal", "Splenectomy", "Splenomegaly"),
            pashtoExplanation = "لمفاوي سیستم د بدن اضافي اوبه راټولوي او د زهرونو او سرطان حجرو لومړۍ تصفیه کوي. له توري ایستلو وروسته واکسینونه خورا اړین دي.",
            hotspots = listOf(
                AnatomyHotspot("ly_virchow", 0.58f, 0.24f, BiText("Left Supraclavicular (Virchow) Node", "ویرشو غده"), "Nodus supraclavicularis sinister", BiText("Left collar bone hollow", "د کیڼې ترقوې سر"), BiText("Receives thoracic duct abdominal lymph", "د ګېډې لمف اخلي"), BiText("Regional venous angle", "کیڼ وریدي زاویه"), BiText("Cervical plexus", "غاړې اعصاب"), BiText("Occult GI/gastric malignancy", "د ګېډې سرطان"), BiText("Any hard painless Virchow node requires urgent workup", "کلکه بې درد غده معاینه غواړي")),
                AnatomyHotspot("ly_axilla", 0.30f, 0.36f, BiText("Axillary Nodes", "د تخرګ غدې"), "Nodi axillares", BiText("Armpit", "تخرګ"), BiText("Drain breast & upper limb", "سینه او مټ پاکوي"), BiText("Axillary vessels", "اګزلري رګونه"), BiText("Brachial plexus nearby", "برېکیل پلیکسس"), BiText("Breast cancer spread, lymphedema", "سرطان خپرېدل، پړسوب"), BiText("Post-mastectomy: avoid BP/IV on affected arm!", "په هغه لاس فشار/ستنه مه لګوئ")),
                AnatomyHotspot("ly_spleen", 0.68f, 0.48f, BiText("Spleen", "توری"), "Splen / Lien", BiText("LUQ ribs 9–11", "کیڼه پورته ګېډه"), BiText("Filters blood, recycles RBCs, immune defense", "وینه پاکوي او دفاع کوي"), BiText("Splenic artery", "سپیلینک شریان"), BiText("Splenic plexus", "اتونومیک"), BiText("Blunt trauma rupture, malaria enlargement", "شلېدل، ملاریا"), BiText("Left shoulder pain (Kehr sign) after trauma warns of rupture!", "د کیڼې اوږې درد د توري خونریزي ښيي")),
                AnatomyHotspot("ly_inguinal", 0.48f, 0.78f, BiText("Inguinal Nodes", "د ورن غدې"), "Nodi inguinales", BiText("Groin crease", "ورن"), BiText("Drain legs, perineum & external genitalia", "پښې او حیض پاکوي"), BiText("Femoral vessels", "فیمورل رګونه"), BiText("Femoral branches", "اعصاب"), BiText("Filariasis, STI lymphadenopathy, infection", "پړسوب، انتان"), BiText("Tenderness/redness suggests acute infection vs malignancy", "دردناک سوروالی زیاتره انتان دی"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_ly1", BiText("What safety rule applies to an arm with lymphedema after axillary node dissection?", "د تخرګ د غدو جراحۍ وروسته په هغه لاس کوم احتیاط اړین دی؟"),
                    listOf(BiText("Always take BP there", "تل فشار پرې وګورئ"), BiText("Avoid BP cuffs, IVs & venipunctures on that arm", "فشار، کنولا او ستنه پرې مه وهئ"), BiText("Apply tight tourniquet", "کلک یې وتړئ"), BiText("No precautions needed", "احتیاط نشته")),
                    1, BiText("Limb constriction or punctures impair fragile lymph drainage and increase infection/swelling.", "دا د پړسوب او انتان مخه نیسي.")),
                ModuleMcq("aa_ly2", BiText("Which organism group poses major risk after splenectomy (missing spleen)?", "د توري له ایستلو وروسته کوم میکروبونه ډېر خطرناک دي؟"),
                    listOf(BiText("Encapsulated bacteria (Pneumococcus, Meningococcus, Hib)", "کپسول لرونکې باکتریا"), BiText("Pinworms", "چینجي"), BiText("Dermatophytes", "د پوستکي فنګس"), BiText("Common dust", "دوړه")),
                    0, BiText("Asplenic patients need timely vaccinations and rapid fever evaluation for overwhelming sepsis.", "په دې ناروغانو کې تبه بیړنۍ ده."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 11. Immune System
        AdvancedAnatomyLesson(
            id = "adv_immune", systemNumber = 11,
            systemName = BiText("Immune System", "معافیتي (دفاعي) سیستم"),
            structuresCovered = BiText("Innate/Adaptive Cells, Thymus, Bone Marrow, Antibodies & Cytokines", "دفاعي حجرې، تایمس، انټي باډي او سایټوکین"),
            diagramKey = "adv_immune",
            crossSectionLabel = BiText("Interactive 2D Diagram: Innate vs Adaptive Immune Defense", "د طبیعي او اکتسابي دفاع تعلیمي ډیاګرام"),
            definition = BiText("Integrated network of physical barriers, white blood cells, antibodies, complement proteins, and lymphoid organs protecting against pathogens and abnormal cells.", "د پوستکي، سپینو حجرو، انټي باډيو او دفاعي غړو سیستم چې د میکروبونو او سرطاني حجرو پر وړاندې دفاع کوي."),
            location = BiText("Distributed everywhere: skin/mucosa, bone marrow (B-cell maturation), thymus (T-cell maturation), spleen, nodes, and blood.", "ټول بدن کې: پوستکی، د هډوکو مغز، تایمس، توری او وینه."),
            structure = BiText("Innate (skin, neutrophils, macrophages, NK cells, complement) + Adaptive (B cells -> antibodies, Helper T CD4+, Cytotoxic T CD8+, memory cells).", "طبیعي دفاع (نیوټروفیل، ماکروفیج) او اکتسابي دفاع (B او T حجرې)."),
            mainFunctions = BiText("Rapid barrier defense, phagocytosis, specific antibody neutralization, cytotoxic killing, immunologic memory (vaccination basis!).", "د میکروبونو مخنیوی، خوړل، انټي باډي او حافظه (واکسین!)."),
            bloodSupply = BiText("WBCs patrol continuously through arterial, venous & lymphatic circulations.", "دفاعي حجرې د وینې او لمف له لارې ګرځي."),
            nerveSupply = BiText("Neuro-immune cytokines communicate bi-directionally with hypothalamus (triggers fever!).", "سایټوکینونه د مغز سره اړیکه لري (تبه جوړوي)."),
            anatomicalRelationships = BiText("MALT lines gut, airways & genitourinary tracts to block entry.", "مخاطي دفاع په کولمو او سږو کې ده."),
            clinicalImportance = BiText("HIV destroys CD4+ T cells; anaphylaxis is severe IgE reaction requiring prompt IM epinephrine; neutropenia demands fever emergency response.", "HIV د CD4 حجرې وژني؛ انافیلاکسس فوري ایپینیفرین غواړي."),
            commonDiseases = BiText("HIV/AIDS, Anaphylaxis, SLE, Rheumatoid Arthritis, Sepsis, Immunodeficiencies, Autoimmune Thyroiditis.", "HIV، سخت حساسیت، لوپس، سیپسس."),
            nursingConsiderations = BiText("Practice WHO 5 Moments of Hand Hygiene; assess allergies BEFORE giving any antibiotic/vaccine; isolate neutropenic patients appropriately.", "لاس مینځل، له درملو مخکې حساسیت پوښتل او د ټیټ معافیت ساتنه."),
            englishTerminology = listOf("Antigen", "Antibody", "Phagocytosis", "CD4+ T cell", "IgE", "Anaphylaxis", "Cytokine", "Herd immunity"),
            pashtoExplanation = "واکسین بدن ته د میکروب کمزورې برخه ورښيي تر څو حافظوي حجرې (Memory cells) جوړې شي او راتلونکي کې سمدستي دفاع وکړي.",
            hotspots = listOf(
                AnatomyHotspot("im_thymus", 0.50f, 0.24f, BiText("Thymus (T-Cell School)", "تایمس غده"), "Thymus", BiText("Anterior superior mediastinum", "د سینې پورتنۍ مخ"), BiText("T-lymphocyte maturation & self-tolerance", "د T حجرو روزنه"), BiText("Internal thoracic arteries", "ټوراسک شریانونه"), BiText("Vagus/sympathetic", "اعصاب"), BiText("DiGeorge syndrome, myasthenia gravis", "د T حجرو کمښت"), BiText("Active in childhood; gradually shrinks in adulthood", "ماشومتوب کې لویه ده")),
                AnatomyHotspot("im_marrow", 0.34f, 0.56f, BiText("Bone Marrow (B Cells)", "د هډوکي مغز"), "Medulla ossium", BiText("Pelvis, sternum, ribs", "لګن، سینه، پښتۍ"), BiText("Produces all WBCs; B-cell maturation", "د سپینو حجرو فابریکه"), BiText("Nutrient arteries", "تغذیوي رګونه"), BiText("Sympathetic", "سمپاتیک"), BiText("Neutropenia, leukemia, aplastic anemia", "نیوټروپینیا، سرطان"), BiText("Fever in severe neutropenia = immediate emergency!", "ټیټ WBC + تبه بیړنی دی")),
                AnatomyHotspot("im_malt", 0.68f, 0.56f, BiText("MALT (Gut/Airway Defense)", "مخاطي دفاع"), "MALT / Peyer's patches", BiText("GI, respiratory & GU linings", "کولمې او سږي"), BiText("Secretory IgA neutralizes mucosal pathogens", "IgA دفاع"), BiText("Mesenteric/mucosal", "کولمو رګونه"), BiText("Enteric", "انټریک"), BiText("Food allergy, IBD, viral gastroenteritis", "حساسیت، انتان"), BiText("Breastmilk supplies maternal secretory IgA to infants!", "د مور شیدې IgA ورکوي")),
                AnatomyHotspot("im_ige", 0.50f, 0.80f, BiText("Mast Cells & IgE Response", "انافیلاکسس غبرګون"), "Mastocyti", BiText("Skin, airways, vessels", "پوستکی او سږي"), BiText("Histamine release in allergic reactions", "د حساسیت غبرګون"), BiText("Microvascular beds", "کوچني رګونه"), BiText("Autonomic", "اتونومیک"), BiText("Anaphylaxis, asthma, urticaria", "سخت حساسیت"), BiText("Airway swelling/wheeze + shock = immediate IM epinephrine per protocol", "انافیلاکسس عاجل درمل غواړي"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_im1", BiText("Which white blood cell population is specifically destroyed by HIV?", "HIV کومې دفاعي حجرې له منځه وړي؟"),
                    listOf(BiText("CD4+ Helper T cells", "CD4+ T حجرې"), BiText("Platelets", "پلېټلېټونه"), BiText("RBCs", "سرې حجرې"), BiText("Osteocytes", "هډوکو حجرې")),
                    0, BiText("Progressive CD4+ loss opens the door to opportunistic infections like TB, PCP, and Cryptococcus.", "د CD4 کمښت معافیت ماتوي.")),
                ModuleMcq("aa_im2", BiText("Which immunoglobulin mediates acute allergic anaphylaxis?", "حاده انافیلاکسس کومه انټي باډي جوړوي؟"),
                    listOf(BiText("IgE", "IgE"), BiText("IgG", "IgG"), BiText("IgM", "IgM"), BiText("IgA", "IgA")),
                    0, BiText("IgE cross-linking on mast cells dumps histamine causing bronchospasm, hives, and hypotension.", "IgE هیستامین خوشې کوي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 12. Integumentary System
        AdvancedAnatomyLesson(
            id = "adv_skin", systemNumber = 12,
            systemName = BiText("Integumentary System", "د پوستکي سیستم"),
            structuresCovered = BiText("Epidermis, Dermis, Subcutaneous Tissue, Hair, Nails & Glands", "د پوستکي ۳ طبقې، وېښته، نوکان او غدې"),
            diagramKey = "adv_skin",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Epidermis, Dermis & Hypodermis", "د پوستکي درې طبقو تعلیمي مقطع"),
            definition = BiText("The body's largest organ (~15% body weight): skin layers plus hair, nails, sweat, and sebaceous glands forming a waterproof, thermoregulatory barrier.", "د بدن تر ټولو لوی غړی چې د اوبو، میکروبونو، تودوخې او ټپونو پر وړاندې ساتنه کوي."),
            location = BiText("Covers the entire external body surface, transitioning to mucosa at orifices.", "ټول بهرنی بدن پوښي."),
            structure = BiText("Epidermis (avascular keratinized stratified squamous + melanocytes), Dermis (collagen, vessels, nerves, sweat/oil glands, hair follicles), Hypodermis (adipose insulation).", "اپي ډرمس (بې رګه)، ډرمس (رګونه/اعصاب/غدې) او لاندې غوړ طبقه."),
            mainFunctions = BiText("Infection barrier, fluid retention, thermoregulation, touch/pain/temp sensation, Vitamin D synthesis, UV protection (melanin).", "د انتان مخنیوی، تودوخه تنظیم، حس، ویټامین D او د لمر ساتنه."),
            bloodSupply = BiText("Superficial & deep dermal plexuses (epidermis nourished solely by diffusion!).", "ډرمس رګونه (اپي ډرمس رګ نلري)."),
            nerveSupply = BiText("Meissner, Pacinian, Merkel & free nerve endings (touch, pressure, vibration, pain, temp).", "د لمس، فشار، درد او تودوخې اعصاب."),
            anatomicalRelationships = BiText("Subcutaneous layer anchors skin over deep fascia/muscle; ideal site for insulin/heparin SC injections.", "غوړ طبقه د انسولین او هپارین SC ستنو ځای دی."),
            clinicalImportance = BiText("Burn depth & TBSA (Rule of Nines) dictate fluid resuscitation; pressure injuries develop over bony prominences; pallor/cyanosis/jaundice show on skin.", "د سوځېدنې ژوروالی او د بدن فیصدي مایعات ټاکي؛ د بستر زخمونه مخنیوی غواړي."),
            commonDiseases = BiText("Burns, Cellulitis, Pressure Injuries, Eczema, Psoriasis, Melanoma, Scabies, Tinea.", "سوځېدنه، سیلولایټس، د بستر زخم، اګزیما او سرطان."),
            nursingConsiderations = BiText("Turn immobile patients every 2 hours; inspect heels/sacrum/hips; ABCDE melanoma checks; stage pressure injuries accurately (Stages 1–4).", "ناخوځنده ناروغ هر ۲ ساعته اړوئ او هډوکیز ځایونه وګورئ."),
            englishTerminology = listOf("Epidermis", "Dermis", "Hypodermis", "Melanocyte", "Keratin", "Sebaceous gland", "Rule of Nines", "Pressure injury"),
            pashtoExplanation = "اپي ډرمس د وینې رګونه نه لري؛ له همدې امله لومړۍ درجې سوځېدنه (لکه لمر سوځېدنه) بې داغه رغېږي. د پوستکي رنګ د اکسیجن، کم خونۍ او ژیړي چټکه نښه ورکوي.",
            hotspots = listOf(
                AnatomyHotspot("skn_epi", 0.50f, 0.22f, BiText("Epidermis", "اپي ډرمس"), "Epidermis", BiText("Outermost avascular layer", "بهرنۍ طبقه"), BiText("Waterproof keratin shield & melanin UV guard", "میکروب او لمر ساتنه"), BiText("Diffusion from dermis only", "رګونه نلري"), BiText("Free endings (itch/pain)", "درد/خارښ"), BiText("Sunburn, superficial burn, fungal tinea", "لمر سوځېدنه، فنګس"), BiText("Stage 1 pressure injury = non-blanchable erythema", "سوروالی چې په فشار سپین نشي")),
                AnatomyHotspot("skn_dermis", 0.50f, 0.48f, BiText("Dermis (Vessels & Nerves)", "ډرمس"), "Dermis / Corium", BiText("Middle connective layer", "منځنۍ طبقه"), BiText("Strength, touch sensation, sweating & cooling", "حس، خوله، رګونه"), BiText("Dermal arterial plexuses", "رګیزې شبکې"), BiText("Pressure/temp/pain receptors", "حسي اخیستونکي"), BiText("2nd-degree blister burn, cellulitis", "تڼاکې سوځېدنه، التهاب"), BiText("Blistering = partial-thickness (2nd-degree) burn!", "تڼاکې ۲ درجې سوځېدنه ښيي")),
                AnatomyHotspot("skn_hypo", 0.50f, 0.78f, BiText("Subcutaneous / Hypodermis", "لاندې غوړ طبقه"), "Tela subcutanea", BiText("Deepest adipose layer", "ژوره طبقه"), BiText("Insulation, energy reserve, SC injection site", "تودوخه، SC ستنه"), BiText("Subcutaneous vessels", "غوړ رګونه"), BiText("Pacinian deep pressure", "فشار عصب"), BiText("3rd-degree burn, abscess, lipodystrophy", "۳ درجې سوځېدنه"), BiText("Rotate SC insulin sites to prevent lipohypertrophy", "د انسولین ځای بدل کړئ"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_skn1", BiText("How often should bedbound immobile patients typically be repositioned to help prevent pressure injuries?", "ناخوځنده ناروغ څومره وخت وروسته اړول کېږي؟"),
                    listOf(BiText("Once a week", "په اونۍ کې یو ځل"), BiText("Every 2 hours", "هر ۲ ساعته"), BiText("Only at discharge", "یوازې وتلو کې"), BiText("Never", "هیڅکله")),
                    1, BiText("Relieving sustained pressure every ~2 hours protects capillary perfusion over sacrum and heels.", "هر ۲ ساعته اړول د بستر زخم مخه نیسي.")),
                ModuleMcq("aa_skn2", BiText("Which burn depth characteristically presents with painful blisters?", "کومه سوځېدنه دردناکې تڼاکې لري؟"),
                    listOf(BiText("Superficial (1st-degree)", "لومړۍ درجه"), BiText("Partial-thickness (2nd-degree)", "دویمه درجه"), BiText("Only sunburn", "یوازې لمر"), BiText("None", "هیڅ یو")),
                    1, BiText("2nd-degree burns injure the dermis, separating layers with fluid-filled blisters and intact pain nerves.", "دویمه درجه تر ډرمس پورې رسېږي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 13. Special Senses
        AdvancedAnatomyLesson(
            id = "adv_senses", systemNumber = 13,
            systemName = BiText("Special Senses (Eyes & Ears)", "ځانګړي حواس (سترګې او غوږونه)"),
            structuresCovered = BiText("Eye Layers, Retina, External/Middle/Inner Ear & Vestibular System", "د سترګې طبقې، شبکیه او د غوږ درې برخې"),
            diagramKey = "adv_senses",
            crossSectionLabel = BiText("Interactive 2D Cross-Section: Eye & Ear Pathways", "د سترګې او غوږ تعلیمي مقطع"),
            definition = BiText("Specialized sensory organs converting light (vision), sound waves (hearing), and head acceleration (balance) into cranial nerve signals.", "ځانګړي غړي چې رڼا (لید)، غږ (اورېدل) او توازن په عصبي پیغامونو بدلوي."),
            location = BiText("Eyes in bony orbits protected by lids/lacrimal apparatus; middle & inner ears housed inside temporal bone.", "سترګې د سر په کڅوړو کې؛ غوږ د ټیمپورل هډوکي دننه."),
            structure = BiText("Eye: cornea, aqueous, iris/pupil, lens, vitreous, retina (rods/cones). Ear: pinna, tympanic membrane, ossicles (malleus, incus, stapes), cochlea & semicircular canals.", "سترګه: قرنیه، عدسیه، شبکیه. غوږ: پرده، ۳ واړه هډوکي، کوکلیا او نیم‌دایرې."),
            mainFunctions = BiText("Visual acuity/color/night vision, sound amplification/transduction, equilibrium & spatial orientation.", "روښانه لید، رنګ/شپې لید، غږ او د بدن توازن."),
            bloodSupply = BiText("Ophthalmic/central retinal arteries (eye); internal auditory/labyrinthine arteries (ear).", "د سترګې او غوږ ځانګړي شریانونه."),
            nerveSupply = BiText("CN II (vision), CN III/IV/VI (eye movement), CN VIII (hearing & balance), CN VII (taste/corneal blink).", "CN II لید، CN III/IV/VI حرکت، CN VIII اورېدل/توازن."),
            anatomicalRelationships = BiText("Eustachian tube connects middle ear to nasopharynx (shorter/flatter in kids -> more otitis media!).", "د یوسټاچین نل غوږ له ستوني سره نښلوي."),
            clinicalImportance = BiText("Sudden painless vision loss = retinal occlusion/detachment; painful red eye + halo = acute angle-closure glaucoma (emergency!); unilateral SNHL = check CN VIII.", "ناڅاپه بې درد ړوندوالی او سخت سور دردناک سترګې بیړنۍ دي!"),
            commonDiseases = BiText("Cataract, Glaucoma, Conjunctivitis, Otitis Media, Meniere Disease, Vertigo, Retinal Detachment.", "مروارید، د سترګو فشار، د غوږ انتان، سر چکر."),
            nursingConsiderations = BiText("Do NOT put drops into perforated eardrum; teach hand hygiene in conjunctivitis; assess fall risk in vertigo/vision impairment.", "سوري شوي غوږ ته څاڅکي مه اچوئ؛ د لوېدو مخنیوی وکړئ."),
            englishTerminology = listOf("Cornea", "Retina", "Rods & cones", "Optic nerve", "Tympanic membrane", "Ossicles", "Cochlea", "Vestibular"),
            pashtoExplanation = "په ماشومانو کې د غوږ او ستوني تر منځ نل لنډ او هوار دی، له همدې امله د منځني غوږ انتان په ماشومانو کې ډېر عام دی.",
            hotspots = listOf(
                AnatomyHotspot("ss_cornea", 0.24f, 0.42f, BiText("Cornea & Lens", "قرنیه او عدسیه"), "Cornea & lens", BiText("Anterior eye", "د سترګې مخ"), BiText("Refracts light onto retina", "رڼا تمرکز کوي"), BiText("Avascular (fed by tears/aqueous)", "بې رګه"), BiText("CN V1 corneal reflex", "CN V1"), BiText("Abrasion, ulcer, cataract", "زخم، مروارید"), BiText("Chemical splash -> immediate copious eye irrigation!", "کیمیاوي مواد ژر په ډېرو اوبو ووینځئ")),
                AnatomyHotspot("ss_retina", 0.44f, 0.50f, BiText("Retina & Optic Nerve (CN II)", "شبکیه او عصب"), "Retina", BiText("Posterior inner eye", "د سترګې شا"), BiText("Rods (dim light) & cones (color) convert light", "رڼا پیغام بدلوي"), BiText("Central retinal artery", "مرکزي شریان"), BiText("CN II (Optic)", "CN II"), BiText("Diabetic retinopathy, detachment", "شکر، جلا کېدل"), BiText("Flashes/floaters/curtain = urgent retinal detachment!", "برق/تورې پردې عاجل دي")),
                AnatomyHotspot("ss_tm", 0.64f, 0.48f, BiText("Tympanic Membrane & Ossicles", "د غوږ پرده او هډوکي"), "Membrana tympani", BiText("Middle ear boundary", "منځنی غوږ"), BiText("Vibrates & amplifies sound waves", "غږ زیاتوي"), BiText("Maxillary/auricular", "غوږ رګونه"), BiText("CN V3/IX/X", "اعصاب"), BiText("Otitis media, perforation", "التهاب، سوری"), BiText("Pull pinna UP/BACK for adults, DOWN/BACK for <3 yrs!", "ماشوم کې غوږ ښکته/شاته کش کړئ")),
                AnatomyHotspot("ss_cochlea", 0.80f, 0.44f, BiText("Cochlea & Semicircular Canals", "کوکلیا او توازن"), "Auris interna", BiText("Temporal bone inner ear", "داخلي غوږ"), BiText("Hearing (cochlea) & balance (canals)", "اورېدل او توازن"), BiText("Labyrinthine artery", "داخلي شریان"), BiText("CN VIII", "CN VIII"), BiText("SNHL, BPPV, Meniere", "کوڼوالی، سر چکر"), BiText("Implement fall precautions during acute vertigo", "د سر چکر پر مهال لوېدل بند کړئ"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_ss1", BiText("When examining the ear canal of a child under 3 years, which way should the pinna be pulled?", "د ۳ کلونو کم ماشوم غوږ کتلو کې غوږ کوم لوري ته کش کېږي؟"),
                    listOf(BiText("Up and forward", "پورته او مخکې"), BiText("Down and back", "ښکته او شاته"), BiText("Do not touch", "مه لمس کوئ"), BiText("Straight forward", "نیغ مخکې")),
                    1, BiText("Down and back straightens the shorter infant ear canal; up and back is used for adults.", "ماشومانو کې ښکته/شاته او لویانو کې پورته/شاته.")),
                ModuleMcq("aa_ss2", BiText("Which symptom warns of possible acute retinal detachment?", "کومه نښه د شبکیې جلا کېدو خطر ښيي؟"),
                    listOf(BiText("Sudden flashes, new floaters, or curtain over vision", "برق، تور ټکي یا پرده"), BiText("Mild itchy nose", "د پوزې خارښ"), BiText("Ear ringing", "د غوږ شړنګ"), BiText("Cold feet", "سړې پښې")),
                    0, BiText("Acute retinal detachment is an eye emergency requiring immediate ophthalmology referral.", "دا د سترګو بیړنی حالت دی."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        ),

        // 14. Hematological System
        AdvancedAnatomyLesson(
            id = "adv_heme", systemNumber = 14,
            systemName = BiText("Hematological System", "د وینې سیستم"),
            structuresCovered = BiText("RBCs, WBCs, Platelets, Plasma & Coagulation", "سرې، سپینې، پلېټلېټونه، پلازما او پرې کېدل"),
            diagramKey = "adv_heme",
            crossSectionLabel = BiText("Interactive 2D Diagram: Blood Cells & Coagulation Cascade", "د وینې حجرو او کلوټ تعلیمي مقطع"),
            definition = BiText("Specialized fluid connective tissue (~5 L in adults): plasma (55%) plus formed cellular elements (45%) carrying oxygen, fighting microbes, and stopping bleeding.", "ځانګړی مایع نسج (~۵ لیتره) چې له پلازما (۵۵٪) او حجرو (۴۵٪) جوړ دی او اکسیجن، دفاع او د وینې بندېدل سمبالوي."),
            location = BiText("Circulates throughout cardiovascular vessels; formed in red bone marrow; cleared in spleen & liver.", "په ټولو رګونو کې ګرځي؛ په سور مغز کې جوړېږي."),
            structure = BiText("RBCs (biconcave, no nucleus, hemoglobin, 120-day life), WBCs (neutrophils, lymphocytes, monocytes, eosinophils, basophils), Platelets (cell fragments, 7–10 days), Plasma (albumin, clotting factors, electrolytes).", "سرې حجرې (۱۲۰ ورځې)، ۵ ډوله سپینې حجرې، پلېټلېټونه او پلازما."),
            mainFunctions = BiText("O2/CO2 transport, immunity, hemostasis (platelet plug + fibrin clot), osmotic balance (albumin), thermoregulation.", "د اکسیجن انتقال، معافیت، د خونریزۍ بندول او تودوخه."),
            bloodSupply = BiText("Self-circulating fluid driven by cardiac output; marrow receives rich nutrient arteries.", "خپله د زړه پمپ په زور ګرځي."),
            nerveSupply = BiText("No intrinsic nerves; vessel walls adjust caliber via autonomic signals.", "رګونه د اعصابو لخوا تنظیمېږي."),
            anatomicalRelationships = BiText("Depends on kidney EPO (RBCs), liver clotting factors/albumin, and spleen clearance.", "پښتورګي EPO، ځیګر کلټ فکتور او توری تصفیه ورکوي."),
            clinicalImportance = BiText("Check blood type/crossmatch before EVERY transfusion; ONLY 0.9% normal saline is compatible in tubing; low platelets (<20k) risk spontaneous bleeding.", "له وینې ورکولو مخکې کراس‌میچ او یوازې نارمل سالاین وکاروئ."),
            commonDiseases = BiText("Iron/B12 Anemia, Sickle Cell, Thalassemia, Thrombocytopenia, Hemophilia, Leukemia, DIC.", "کم خوني، ټالیسیمیا، لیکومیا، هیموفیلیا او DIC."),
            nursingConsiderations = BiText("Two-clinician bedside identity check before blood transfusion; monitor vitals closely first 15 min for transfusion reaction; bleed precautions if low platelets.", "د وینې لومړیو ۱۵ دقیقو کې ناروغ ډېر کلک وڅارئ."),
            englishTerminology = listOf("Hemoglobin", "Hematocrit", "Neutrophil", "Lymphocyte", "Thrombocyte", "Fibrin", "Hemostasis", "Crossmatch"),
            pashtoExplanation = "د وینې پلېټلېټونه د زخم لومړۍ خښته ږدي، بیا د ځیګر کلټینګ فکتورونه فایبرین جال جوړوي. د وینې لیږد پر مهال یوازې ۰.۹٪ نارمل سالاین خوندي دی.",
            hotspots = listOf(
                AnatomyHotspot("hm_rbc", 0.28f, 0.44f, BiText("Red Blood Cells (RBC)", "سرې حجرې"), "Erythrocyti", BiText("45% blood volume (with Hct)", "د وینې ۴۵٪ برخه"), BiText("Carry O2 via hemoglobin (~120 days)", "اکسیجن وړي"), BiText("Bone marrow origin", "سور مغز"), BiText("EPO-regulated", "EPO"), BiText("Anemia, polycythemia, sickle cell", "کم خوني"), BiText("Low Hb -> pallor, fatigue, tachycardia, dyspnea", "ستړیا، سپینوالی او تېز نبض")),
                AnatomyHotspot("hm_wbc", 0.50f, 0.30f, BiText("White Blood Cells (WBC)", "سپینې حجرې"), "Leukocyti", BiText("~1% buffy coat", "۱٪ برخه"), BiText("Defend against infection & malignancy", "د میکروبونو دفاع"), BiText("Bone marrow / lymphatics", "مغز / لمف"), BiText("Cytokine guided", "سایټوکین"), BiText("Infection, leukemia, neutropenia", "انتان، سرطان"), BiText("Watch differential: neutrophils = bacterial; eosinophils = allergy/parasite", "نیوټروفیل = باکتریا")),
                AnatomyHotspot("hm_plt", 0.72f, 0.48f, BiText("Platelets & Fibrin", "پلېټلېټونه او فایبرین"), "Thrombocyti", BiText("Clotting elements", "د وینې بندولو برخه"), BiText("Primary platelet plug stops bleeding", "خونریزي دروي"), BiText("Megakaryocytes in marrow", "مغز"), BiText("Endothelial signals", "د رګ سطحه"), BiText("ITP, DIC, dengue thrombocytopenia", "ډینګي، خونریزي"), BiText("Petechiae/gum bleeding -> check platelets & avoid NSAIDs/IM shots!", "ټيټ پلېټلېټ کې IM مه وهئ")),
                AnatomyHotspot("hm_plasma", 0.50f, 0.74f, BiText("Plasma & Clotting Factors", "پلازما"), "Plasma sanguinis", BiText("55% liquid portion", "۵۵٪ مایع برخه"), BiText("Carries albumin, water, electrolytes & antibodies", "پروټین، مالګې، اوبه"), BiText("Whole circulation", "ټوله وینه"), BiText("Osmotic balance", "فشار توازن"), BiText("Edema (low albumin), hemophilia", "پړسوب، هیموفیلیا"), BiText("ONLY 0.9% Normal Saline may prime blood-transfusion lines!", "یوازې ۰.۹٪ نارمل سالاین"))
            ),
            knowledgeChecks = listOf(
                ModuleMcq("aa_hm1", BiText("Which IV fluid is safe to run alongside a blood transfusion?", "د وینې ورکولو سره یوازې کوم مایع خوندي دی؟"),
                    listOf(BiText("0.9% Normal Saline", "۰.۹٪ نارمل سالاین"), BiText("D5W", "D5W"), BiText("Ringer's Lactate", "رینګر لکټیټ"), BiText("Sterile water", "مقطر اوبه")),
                    0, BiText("D5W causes hemolysis and LR contains calcium that can clot blood; use 0.9% NS ONLY.", "نور مایعات وینه خرابوي یا کلکوي.")),
                ModuleMcq("aa_hm2", BiText("What is the normal approximate lifespan of a mature human red blood cell?", "د عادي سرې حجرې عمر څومره دی؟"),
                    listOf(BiText("2 days", "۲ ورځې"), BiText("10 days", "۱۰ ورځې"), BiText("120 days", "۱۲۰ ورځې"), BiText("5 years", "۵ کاله")),
                    2, BiText("Aged RBCs are recycled in the spleen after ~120 days, releasing bilirubin for liver processing.", "تر ۱۲۰ ورځو وروسته توري کې پاکېږي."))
            ),
            reference = MedicalRefs.openStaxAnatomy
        )
    )

    val totalHotspots: Int get() = allLessons.sumOf { it.hotspots.size }
    val totalQuestions: Int get() = allLessons.sumOf { it.knowledgeChecks.size }
}
