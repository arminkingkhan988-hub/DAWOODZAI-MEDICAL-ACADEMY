package com.example.data.content

import com.example.data.model.BiText

/**
 * Phase 8 Anatomy Landmarks & Deeper Physiology Supplement.
 * Provides explicit surface/surgical anatomical landmarks, deeper physiology mechanisms,
 * and bedside clinical pearls for all 25 illustrated organs (14 human body systems).
 */
data class OrganLandmarkSupplement(
    val landmarks: BiText,
    val physiologyDeepDive: BiText,
    val bedsidePearl: BiText
)

object AnatomyLandmarksSupplements {
    private val fallback = OrganLandmarkSupplement(
        landmarks = BiText(
            "Verify standard regional surface landmarks before physical exam or procedures.",
            "له فزیکي معاینې یا کړنې مخکې معیاري سطحي اناتومیکي نښې وڅېړئ."
        ),
        physiologyDeepDive = BiText(
            "Maintains homeostatic balance through integrated neural, vascular, and cellular pathways.",
            "د عصبي، رګیزو او حجروي لارو له لارې د بدن توازن ساتي."
        ),
        bedsidePearl = BiText(
            "Always correlate anatomical findings with vital signs and patient history.",
            "اناتومیکي موندنې تل له علایمو او تاریخچې سره پرتله کړئ."
        )
    )

    val byOrganId: Map<String, OrganLandmarkSupplement> = mapOf(
        "heart" to OrganLandmarkSupplement(
            BiText(
                "Base: 2nd intercostal space (ICS); Apex/PMI: 5th left ICS, midclavicular line (~7–9 cm from midline). Erb point: 3rd left ICS. Tricuspid: 4th–5th left sternal border.",
                "قاعده: دویمه د پښتیو ترمنځ فضا؛ څوکه (PMI): پنځمه کیڼه فضا د ترقوې منځنۍ کرښه. ایب نقطه: درېیمه کیڼه فضا."
            ),
            BiText(
                "Frank-Starling law: ↑ preload stretches sarcomeres boosting stroke volume up to physiologic limit. Cardiac Output = Heart Rate × Stroke Volume (~5 L/min at rest).",
                "د فرانک-سټارلینګ قانون: د وینې زیات ډکوالی د پمپ کولو ځواک زیاتوي. د زړه تولید = ضربان × یوځلي حجم (~۵ لیتره/دقیقه)."
            ),
            BiText(
                "Lateral shift of PMI beyond midclavicular line suggests LV dilation/heart failure; muffled tones + JVD + hypotension = Beck triad (tamponade!).",
                "که PMI بهر ته لاړ شي د زړه لویوالی ښيي؛ بند غږونه + د غاړې رګ پړسوب + ټیټ فشار = ټمپونیډ خطر!"
            )
        ),
        "lungs" to OrganLandmarkSupplement(
            BiText(
                "Apex rises ~2–3 cm above medial clavicle; oblique fissure tracks T3 spinous process to 6th rib anteriorly. Horizontal fissure (right lung only!) follows 4th rib. Diaphragmatic base ~6th rib midclavicular / 10th rib posteriorly.",
                "څوکه له ترقوې ۲–۳ سانتي متره پورته؛ افقي درز یوازې په ښي سږي کې (۴مه پښتۍ). قاعده شاته ۱۰مه پښتۍ."
            ),
            BiText(
                "Oxygen diffuses down partial pressure gradient across thin alveolar-capillary barrier (Fick law). Type II pneumocytes secrete surfactant lowering surface tension (Laplace law).",
                "اکسیجن د غلظت له مخې تېرېږي. نوع II حجرې سرفیکټنټ جوړوي تر څو کڅوړې بندې نشي."
            ),
            BiText(
                "Insert thoracentesis needle ABOVE the superior border of the lower rib to avoid the neurovascular bundle tucked under every rib groove!",
                "د سږو اوبو ایستلو ستنه تل د لاندېنۍ پښتۍ د پورته څنډې څخه پورته ننه باسئ تر څو رګ/عصب پرې نشي!"
            )
        ),
        "brain" to OrganLandmarkSupplement(
            BiText(
                "Central sulcus divides motor (precentral) from sensory (postcentral) cortex. Sylvian fissure separates temporal lobe. Broca area = inferior frontal; Wernicke = superior temporal (dominant hemisphere). Pterion = thin skull temple overlying middle meningeal artery!",
                "مرکزي درز حرکي او حسي قشر جلا کوي. پیټیریون (د شقیقې نرۍ برخه) لاندې منځنی مننجیل شریان تېرېږي!"
            ),
            BiText(
                "Monro-Kellie doctrine: fixed skull volume (brain + blood + CSF). Rising mass/edema forces herniation unless blood/CSF compensates. Normal CPP = MAP − ICP (goal ~60–70 mmHg).",
                "د جمجمې حجم ثابت دی؛ د پړسوب یا وینې زیاتېدل فشار لوړوي او مغز ښکته فشاروي."
            ),
            BiText(
                "Blunt blow to the pterion can rupture the middle meningeal artery causing epidural hematoma with a classic 'lucid interval' before rapid collapse!",
                "د شقیقې ضربه کولی شي شریان وشلوي او ایپیډورل خونریزي جوړه کړي!"
            )
        ),
        "kidneys" to OrganLandmarkSupplement(
            BiText(
                "Retroperitoneal at T12–L3; RIGHT kidney sits 1–2 cm LOWER than left (displaced by liver!). Costovertebral angle (CVA): 12th rib meets erector spinae muscle.",
                "شاته د T12–L3 ترمنځ؛ ښی پښتورګی د ځیګر له امله لږ ښکته دی. CVA: ۱۲مه پښتۍ او ملا عضلې."
            ),
            BiText(
                "~20–25% of cardiac output filters at glomerulus (~125 mL/min GFR). RAAS regulates BP/volume; EPO stimulates RBC marrow production; 1-alpha-hydroxylase activates Vitamin D.",
                "د زړه ۲۰–۲۵٪ وینه پکې تصفیه کېږي. EPO وینه جوړوي او ویټامین D فعالوي."
            ),
            BiText(
                "Gentle percussion tenderness at the costovertebral angle (CVA punch) suggests acute pyelonephritis or obstructing stone.",
                "د CVA په نقطه کې درد د پښتورګو انتان یا تیږې نښه ده."
            )
        ),
        "liver" to OrganLandmarkSupplement(
            BiText(
                "Right upper quadrant (RUQ) tucked beneath ribs 5–11; normal midclavicular span ~6–12 cm. Falciform ligament separates anatomic right & left lobes; Glisson triad carries portal vein, hepatic artery & bile duct.",
                "ښي پورتنۍ ګېډه (۵مه–۱۱مه پښتۍ)؛ عادي اوږدوالی ۶–۱۲ سانتي متره."
            ),
            BiText(
                "Dual blood supply: ~75% nutrient-rich portal vein + ~25% oxygen-rich hepatic artery. Synthesizes albumin, clotting factors (II/VII/IX/X), detoxifies ammonia via urea cycle.",
                "۷۵٪ پورټل رګ او ۲۵٪ شریاني وینه. البومین او د وینې لختې فکتورونه جوړوي."
            ),
            BiText(
                "Check span by percussing BOTH upper and lower borders — low downward displaced edge in COPD mimics hepatomegaly!",
                "تل پورتنۍ او لاندېنۍ دواړه پولې وټکوئ تر څو د COPD له امله غلط غټوالی ونه ښيي!"
            )
        ),
        "stomach" to OrganLandmarkSupplement(
            BiText(
                "Epigastric/LUQ region; cardia at T11, pylorus at L1 (transpyloric plane). Lesser & greater curvatures; fundus sits directly under left hemidiaphragm.",
                "د خېټې پورتنۍ/کیڼه برخه؛ پایلورس په L1 سطح کې دی."
            ),
            BiText(
                "Parietal cells secrete HCl + Intrinsic Factor (vital for B12 absorption!); chief cells secrete pepsinogen; G cells release gastrin; mucous neck cells protect wall with bicarbonate.",
                "پیریټل حجرې تیزاب او B12 جذب فکتور جوړوي؛ مخاطي حجرې دیوال ساتي."
            ),
            BiText(
                "Normal gastric aspirate pH ≤5.0–5.5 helps confirm bedside NG tube tip placement before enteral feeds.",
                "د NG ټیوب د تایید لپاره د معدې pH ≤۵.۵ مهمه نښه ده."
            )
        ),
        "intestines" to OrganLandmarkSupplement(
            BiText(
                "Duodenum (C-loop around pancreas head, retroperitoneal except 1st part); McBurney point = 1/3 distance from right ASIS to umbilicus (appendix surface landmark!). Sigmoid sits in LLQ.",
                "مک برني نقطه: له ښي ASIS تر نوم ۱/۳ لاره (د اپنډیکس سطحي نښه!)."
            ),
            BiText(
                "Small bowel absorbs iron (duodenum), folate (jejunum), B12/bile salts (terminal ileum!). Colon reabsorbs water/electrolytes & hosts microbiome synthesizing Vitamin K.",
                "اوسپنه په ډیوډینم، B12 په وروستي ایلیم کې جذبېږي. غټې کولمې اوبه جذبوي."
            ),
            BiText(
                "High-pitched tinkling bowel sounds + vomiting/obstipation signals mechanical obstruction; silent abdomen warns of ileus or peritonitis.",
                "تېز زنګ لرونکي غږونه د بندښت او خاموشه ګېډه د پیریټونایټس خطر ښيي."
            )
        ),
        "pancreas" to OrganLandmarkSupplement(
            BiText(
                "Retroperitoneal across L1–L2 (transpyloric plane). Head nestled inside duodenum C-loop; tail reaches splenic hilum (vulnerable during splenectomy!).",
                "شاته د L1–L2 سطح کې؛ سر په ډیوډینم او لکۍ توري ته نږدې ده."
            ),
            BiText(
                "Exocrine acinar cells release digestive zymogens (amylase, lipase, trypsinogen). Endocrine islets: beta (insulin), alpha (glucagon), delta (somatostatin).",
                "د هضم انزایمونه (امیلیز/لیپیز) او هورمونونه (انسولین/ګلوکاګون) تولیدوي."
            ),
            BiText(
                "Lipase is more specific than amylase for diagnosing acute pancreatitis; painless jaundice + palpable gallbladder (Courvoisier sign) suggests head mass!",
                "لیپیز له امیلیز دقیق دی؛ بې درد ژیړی + غټ تریخی د سرطان شک راپورته کوي!"
            )
        ),
        "spleen" to OrganLandmarkSupplement(
            BiText(
                "LUQ protected beneath left ribs 9–11 (long axis along 10th rib!). Normally NOT palpable below left costal margin unless ~2–3× enlarged.",
                "کیڼه پورتنۍ برخه د ۹مې–۱۱مې پښتیو لاندې؛ عادي حالت کې نه لمس کېږي."
            ),
            BiText(
                "Red pulp filters aged/sickled RBCs & clears encapsulated bacteria (SHiN: S. pneumo, H. flu, N. meningitidis!). White pulp coordinates B/T immune responses.",
                "زاړه RBC پاکوي او د کپسول لرونکو باکتریاوو پر ضد ساتنه کوي."
            ),
            BiText(
                "Post-splenectomy patients require life-long encapsulated-organism vaccines & urgent antibiotic evaluation for ANY high fever (OPSI!).",
                "بې توري ناروغانو ته واکسینونه او په هره تبه کې عاجله معاینه حتمي ده!"
            )
        ),
        "skin" to OrganLandmarkSupplement(
            BiText(
                "Three layers: Epidermis (avascular stratified keratin), Dermis (collagen, vessels, sweat/nerves), Subcutaneous hypodermis (fat/thermal cushion). Langer cleavage lines guide surgical incisions.",
                "درې پوړونه: ایپیډرمس، ډرمس او هایپوډرمس."
            ),
            BiText(
                "Physical antimicrobial barrier, thermoregulation (vasodilation/sweat), Vitamin D3 synthesis via UV-B, water conservation & sensory perception.",
                "د میکروبونو سد، تودوخه تنظیمول او ویټامین D جوړول."
            ),
            BiText(
                "Non-blanchable erythema over sacrum/heel = Stage 1 pressure injury! Use Rule of Nines (adult TBSA) to estimate burn resuscitation need.",
                "د ګوتې په فشار نه سپینېدونکی سوروالی = لومړۍ درجې فشار زخم!"
            )
        ),
        "eyes" to OrganLandmarkSupplement(
            BiText(
                "Orbit framed by thin medial ethmoid wall (lamina papyracea!). Extraocular 'H' test checks LR6-SO4-3 rule; optic disc lies ~3 mm nasal to fovea (blind spot!).",
                "LR6-SO4-3 د سترګو د حرکت اعصابو اسانه قانون دی."
            ),
            BiText(
                "Cornea provides ~2/3 refractive power; ciliary body makes aqueous humor draining via trabecular meshwork/Canal of Schlemm. Rods (dim light), cones (sharp color).",
                "د اوبو مایع د شلیم کانال له لارې وځي؛ بندښت یې ګلوکوما جوړوي."
            ),
            BiText(
                "ALWAYS inspect pupil symmetry & direct/consensual light reflex; sudden fixed dilated pupil with dropping GCS indicates CN III herniation!",
                "د سترګو تورو ناڅاپي غټېدل + بې هوشي د مغز خطرناک فشار نښه ده!"
            )
        ),
        "ears" to OrganLandmarkSupplement(
            BiText(
                "External canal curved S-shape: pull pinna UP & BACK in adults (DOWN & BACK in kids <3y!). Normal tympanic membrane shows translucent pearly gray + light cone (5 o'clock R / 7 o'clock L).",
                "لویانو کې غوږ پورته/شاته کش کړئ؛ وړو ماشومانو (<۳ کلونو) کې ښکته/شاته!"
            ),
            BiText(
                "Middle ear ossicles (malleus, incus, stapes) amplify sound waves onto oval window. Cochlea translates frequency; semicircular canals sense angular acceleration.",
                "درې هډوکي غږ غښتلی کوي؛ کوکلیا اورېدل او نیم-دایرې توازن ساتي."
            ),
            BiText(
                "Battle sign (ecchymosis behind ear over mastoid) warns of basilar skull fracture — NEVER place NG tubes nasally if suspected!",
                "د غوږ شاته شینوالی د جمجمې بیخ ماتېدل ښيي — NG ټیوب له پوزې مه ننه باسئ!"
            )
        ),
        "bones" to OrganLandmarkSupplement(
            BiText(
                "Axial (80: skull, spine, ribs, sternum) + Appendicular (126). Key exam landmarks: sternal angle (Louis, T4–T5, 2nd rib!), iliac crest (L4!), tibial tuberosity.",
                "د سینې زاویه (۲مه پښتۍ، T4–T5) او د ایلیاک څنډه (L4!)."
            ),
            BiText(
                "Dynamic remodeling: osteoblasts build osteoid; osteoclasts resorb bone. PTH raises serum Ca2+; calcitonin opposes. Red marrow produces blood cells.",
                "اوسټیوبلاست هډوکی جوړوي؛ اوسټیوکلاست یې جذبوي."
            ),
            BiText(
                "For intraosseous (IO) emergency access in shock, proximal tibia (1–2 cm below & medial to tibial tuberosity) is the classic rapid site.",
                "په بیړني حالت کې IO لار د زنګون لاندې پنډۍ څخه ترلاسه کېږي."
            )
        ),
        "muscles" to OrganLandmarkSupplement(
            BiText(
                "Key IM injection landmarks: Deltoid (2–3 fingerbreadths below acromion), Ventrogluteal (safest adult site — avoids sciatic nerve!), Vastus lateralis (infants/toddlers!).",
                "ډیلټویډ (له اوږې ۲–۳ ګوتې لاندې)؛ وینټروګلوټیل (تر ټولو خوندي لویان)؛ واستس لټرالیس (ماشومان!)."
            ),
            BiText(
                "Sliding-filament theory: Ca2+ binds troponin moving tropomyosin -> myosin heads bind actin using ATP; sarcoplasmic reticulum re-uptakes Ca2+ for relaxation.",
                "کلسیم او ATP د عضلو انقباض او آرامول کنټرولوي."
            ),
            BiText(
                "Pain out of proportion on passive stretch + tight swollen compartment = acute COMPARTMENT SYNDROME (surgical fasciotomy emergency!).",
                "د عضلې په غځولو سخت درد = کمپارټمنټ سنډروم (عاجله جراحي!)."
            )
        ),
        "blood_vessels" to OrganLandmarkSupplement(
            BiText(
                "Key pulses: Carotid (emergency CPR!), Brachial (infant CPR & BP!), Radial (lateral thumb side), Femoral (mid-inguinal), Popliteal, Posterior tibial, Dorsalis pedis.",
                "کاروټیډ (د لویانو CPR)، بریکیل (د ماشومانو CPR او فشار)، راډیل، فیمورل او پښو نبضونه."
            ),
            BiText(
                "Poiseuille law: Flow ∝ radius⁴ — halving vessel radius increases resistance 16×! Systemic capillaries govern gas/nutrient exchange (Starling hydrostatic vs oncotic forces).",
                "د رګ قطر لږ تنګېدل مقاومت ډېر زیاتوي."
            ),
            BiText(
                "Check '6 Ps' in suspected acute arterial occlusion: Pain, Pallor, Pulselessness, Paresthesia, Paralysis, Poikilothermia (coolness!).",
                "شپږ P نښې د شریاني بندښت عاجله پېژندنه ده."
            )
        ),
        "reproductive_male" to OrganLandmarkSupplement(
            BiText(
                "Inguinal canal runs from deep ring (midpoint of inguinal ligament) to superficial ring (above pubic tubercle). Spermatic cord contains vas deferens, testicular artery & pampiniform plexus.",
                "د خصیو رګونه د انګوینال کانال له لارې تېرېږي."
            ),
            BiText(
                "Testes sit 2–3°C cooler for spermatogenesis. LH stimulates Leydig testosterone; FSH stimulates Sertoli sperm support. Prostate contributes alkaline fluid protecting sperm.",
                "LH ټسټوسټیرون او FSH سپرم وده هڅوي."
            ),
            BiText(
                "Acute severe unilateral scrotal pain + absent cremasteric reflex + high-riding testis = TESTICULAR TORSION (save testis within 6 hours!).",
                "ناڅاپي سخت درد د خصیو تاوېدل (ټارشن) ښيي — تر ۶ ساعتونو عاجله جراحي!"
            )
        ),
        "reproductive_female" to OrganLandmarkSupplement(
            BiText(
                "Uterus typically anteverted/anteflexed between bladder (anterior) & rectum (posterior). Fundus reaches umbilicus ~20w, xiphoid ~36w gestation! 'Water under the bridge' = uterine artery crosses ABOVE ureter.",
                "په حمل کې د رحم لوړوالی: ۲۰ اونۍ = نوم؛ ۳۶ اونۍ = سینه!"
            ),
            BiText(
                "HPO axis drives follicular estrogen surge -> LH surge ovulation -> corpus luteum progesterone supporting endometrium; hCG rescues corpus luteum in pregnancy.",
                "ایسټروجن، LH او پروجیسټرون میاشتنی دوران کنټرولوي."
            ),
            BiText(
                "Positive pregnancy test + unilateral pelvic pain/spotting = rule out ECTOPIC PREGNANCY immediately via transvaginal ultrasound!",
                "مثبت حمل + یو طرفه درد = لومړی د رحم بهر حمل (Ectopic) رد کړئ!"
            )
        ),
        "thyroid" to OrganLandmarkSupplement(
            BiText(
                "Anterior lower neck (C5–T1) wrapping trachea just BELOW cricoid cartilage. Isthmus crosses tracheal rings 2–4; recurrent laryngeal nerve & 4 parathyroids sit right behind!",
                "د کریکوایډ کارټیلیج څخه سمدلاسه ښکته؛ عصب او پاراتایرایډ تر شا دي."
            ),
            BiText(
                "Follicular cells iodinate thyroglobulin making T4 (storage) & active T3 (metabolic rate, beta-1 sensitivity, brain growth). Negative feedback regulates pituitary TSH.",
                "T3/T4 میټابولیزم او ضربان تنظیموي؛ TSH یې کنټرولوي."
            ),
            BiText(
                "Moves UPWARD when swallowing (distinguishes thyroid goiter from static neck nodes!); post-thyroidectomy hoarseness or lip tingling = check airway & Ca2+!",
                "د تیرولو پر مهال پورته خوځېږي! له جراحۍ وروسته غږ/کلسیم وڅارئ."
            )
        ),
        "gallbladder" to OrganLandmarkSupplement(
            BiText(
                "Murphy point: intersection of right costal margin and midclavicular line (9th costal cartilage!). Calot triangle (cystic duct, common hepatic duct, liver edge) holds cystic artery.",
                "د مرفي نقطه: ښۍ ۹مه پښتۍ او منځنۍ ترقوې کرښه."
            ),
            BiText(
                "Concentrates liver bile ~5–10×; fatty chyme triggers duodenal CCK -> gallbladder contracts & Sphincter of Oddi relaxes releasing bile to emulsify lipids.",
                "د غوړو خوړو وروسته CCK صفرا خوشې کوي."
            ),
            BiText(
                "Positive Murphy sign (inspiratory arrest from RUQ pain during palpation) suggests acute cholecystitis; Charcot triad warns of ascending cholangitis!",
                "د سا اخیستلو پر مهال د درد له امله درېدل = مثبت Murphy نښه!"
            )
        ),
        "esophagus" to OrganLandmarkSupplement(
            BiText(
                "Three natural narrowings (impaction sites!): cricopharyngeus (C6), aortic arch/left main bronchus (T4), diaphragmatic hiatus (T10). Upper 1/3 skeletal -> lower 1/3 smooth muscle.",
                "درې طبیعي تنګ ځایونه: C6، T4 او T10 (ډیافراګم)."
            ),
            BiText(
                "Sequential vagal peristalsis propels bolus; lower esophageal sphincter (LES) relaxes transiently for swallowing then closes tightly blocking gastric acid.",
                "پیریسټالسیس خواړه ښکته وړي او LES تیزاب راپورته نه پرېږدي."
            ),
            BiText(
                "Portosystemic anastomosis in lower esophagus causes lethal hematemesis varices in cirrhosis — keep resuscitation + GI consult immediate!",
                "د ځیګر سیروسیز کې د مرۍ واریس خطرناکه وینه بهیدنه کوي."
            )
        ),
        "trachea" to OrganLandmarkSupplement(
            BiText(
                "Begins at C6 (below cricoid cartilage — ONLY complete hyaline cartilage ring!), bifurcates at sternal angle (carina, T4–T5!). Right main bronchus is WIDER, shorter & more vertical!",
                "پیل C6، وېش T4–T5 (کرینا). ښی برونکس پراخ او نیغ دی!"
            ),
            BiText(
                "Pseudostratified ciliated columnar epithelium ('mucociliary escalator') sweeps trapped dust/pathogens upward toward pharynx.",
                "کوچني ویښتان دوړې او میکروبونه پورته پاکوي."
            ),
            BiText(
                "Aspirated foreign bodies & overly deep ET tubes preferentially enter the RIGHT main bronchus — always listen bilaterally post-intubation!",
                "بهرنی شی او ET ټیوب زیاتره ښي برونکس ته ځي — تل دواړه خواوې واورئ!"
            )
        ),
        "bladder" to OrganLandmarkSupplement(
            BiText(
                "Retropubic space (pelvis when empty; rises above pubic symphysis when distended >150–300 mL!). Trigone between two ureteric orifices and internal urethra.",
                "تش حالت کې تر هډوکي لاندې؛ ډک حالت کې پورته ګېډې ته راپورته کېږي!"
            ),
            BiText(
                "Storage = sympathetic β3 relaxes detrusor + α1 tightens sphincter. Voiding = parasympathetic M3 contracts detrusor while relaxing internal sphincter.",
                "ذخیره او ادرار د سمپاتیک او پاراسمپاتیک ترمنځ همغږي ده."
            ),
            BiText(
                "An adult produces ≥0.5 mL/kg/hr urine (~30 mL/hr); oliguria below this threshold is an early hallmark of shock or AKI!",
                "که ادرار <0.5 mL/kg/hr شي د شاک یا پښتورګو ناکامۍ لومړنۍ نښه ده!"
            )
        ),
        "lymph_nodes" to OrganLandmarkSupplement(
            BiText(
                "Key chains: Cervical (pre/post-auricular, submandibular), Supraclavicular (left = Virchow node -> abdominal cancer alert!), Axillary, Epitrochlear, Inguinal.",
                "کیڼ سپراکلاویکلر (Virchow غده) د معدې/ګېډې سرطان خطرناکه نښه ده!"
            ),
            BiText(
                "Filters lymph through B-cell follicles (cortex) & T-cell paracortex capturing antigens for adaptive immune activation.",
                "لمف فلټر کوي او معافیتي حجرې فعالوي."
            ),
            BiText(
                "Tender soft mobile node usually signals reactive infection; hard, fixed, painless, rubbery supraclavicular node demands malignancy workup!",
                "نرم دردناک پړسوب = انتان؛ کلکه بې درد چسپېدلې غده = د سرطان معاینه!"
            )
        ),
        "spinal_cord" to OrganLandmarkSupplement(
            BiText(
                "Ends as conus medullaris at L1–L2 in adults (L3 in neonates!). Iliac crest line (Tuffier line) crosses L4 spinous process — safe lumbar puncture zone = L3–L4 or L4–L5!",
                "په لویانو کې په L1–L2 ختمېږي؛ د ملا اوبو (LP) خوندي ځای = L3–L4 یا L4–L5!"
            ),
            BiText(
                "Anterior horn = lower motor neurons; dorsal column = vibration/proprioception; spinothalamic = pain/temp (crosses within 1–2 levels!); corticospinal = voluntary movement.",
                "حرکي، لمس/حس او درد/تودوخه جلا لارې لري."
            ),
            BiText(
                "Saddle anesthesia + urinary retention/overflow + bowel loss + bilateral leg weakness = CAUDA EQUINA emergency (urgent MRI & decompression!).",
                "د ادرار بندېدل + د پښو کمزوري + د ناستې بې حسي = عاجله MRI!"
            )
        ),
        "joints" to OrganLandmarkSupplement(
            BiText(
                "Articular surfaces lined by smooth avascular hyaline cartilage enclosed in synovial capsule. Knee stability: ACL (stops anterior tibial slide), PCL, MCL, LCL & menisci.",
                "د زنګون ACL، PCL، MCL او LCL رباطونه ثبات ساتي."
            ),
            BiText(
                "Synovial membrane secretes hyaluronic-acid-rich fluid lubricating cartilage with near-zero friction and nourishing chondrocytes via compression-diffusion.",
                "سینوویل مایع غضروف ښویه او تغذیه کوي."
            ),
            BiText(
                "Hot swollen single joint + extreme pain on tiny passive motion + fever = assume SEPTIC ARTHRITIS until aspirated & ruled out!",
                "ګرم پړسېدلی یوازینی بند + تبه = لومړی چرک لرونکی بند (Septic Arthritis) رد کړئ!"
            )
        )
    )

    fun forOrgan(organId: String): OrganLandmarkSupplement = byOrganId[organId] ?: fallback
}
