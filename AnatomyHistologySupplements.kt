package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DeepOrganExtra
import com.example.data.model.LessonVisual

/**
 * Detailed bilingual (EN + natural Afghan Pashto) morphometrics, histology, and multi-diagram
 * visual packs for all 21 remaining organs (paired with heart, lungs, kidneys, brain = 25/25 organs).
 */
object AnatomyHistologySupplements {
    private fun v(id: String, key: String, tEn: String, tPs: String, cEn: String, cPs: String, p1: BiText) =
        LessonVisual(id, key, BiText(tEn, tPs), BiText(cEn, cPs), listOf(p1), isPendingHighRes = true)

    fun forOrgan(id: String): DeepOrganExtra? = when (id) {
        "liver" -> DeepOrganExtra(
            BiText("Largest internal gland (~1.2–1.6 kg); right lobe much larger than left, wedged beneath right diaphragm.", "تر ټولو لویه داخلي غده (~۱.۲–۱.۶ کیلوګرامه) د ښي ډیافراګم لاندې."),
            BiText("Hexagonal hepatic lobules with central veins, portal triads (artery, portal vein, bile duct), sinusoids, hepatocytes, and Kupffer macrophages.", "شپږ ضلعي لوبولونه، پورټل ټرایډ، ساینوسویډونه، هیپاټوسایټونه او کوفر دفاعي حجرې."),
            listOf(
                v("lv1", "diagram_liver_biliary", "Liver & Biliary Tree", "ځیګر او صفراوي نلونه", "Portal venous inflow, hepatic artery, gallbladder, and bile duct anatomy.", "د پورټل ورید، شریان، تریخي او صفراوي نلونو اړیکه.", BiText("Hepatocytes detoxify blood & synthesize albumin/clotting factors.", "هیپاټوسایټونه وینه پاکوي او پروټینونه جوړوي.")),
                v("lv2", "diagram_histology_epithelia", "Epithelial & Glandular Histology", "د حجرو هسټولوژي", "Comparison of secretory epithelial linings across organs.", "د بېلابېلو غړو د مخاطي حجرو پرتله.", BiText("Bile ducts are lined by simple cuboidal cholangiocytes.", "صفراوي نلونه له مکعبي حجرو پوښل شوي."))
            )
        )
        "stomach" -> DeepOrganExtra(
            BiText("J-shaped muscular reservoir (~25 cm long; expands from ~50 mL empty to 1–1.5 L after meals).", "J-شکله عضلاتي کڅوړه (خالي ~۵۰ mL او ډکه تر ۱.۵ لیتره غځېږي)."),
            BiText("Simple columnar mucus epithelium with gastric pits: parietal cells (HCl & intrinsic factor), chief cells (pepsinogen), G cells (gastrin), and 3 muscle layers.", "مخاطي پوړ کې پاریټل (تیزاب)، چیف (پیپسینوجن) او G حجرې؛ درې عضلاتي طبقې."),
            listOf(
                v("st1", "diagram_gi_tract", "Stomach & Ulcer Zones", "معده او د زخم ځایونه", "Fundus, body, antrum, pylorus, and peptic ulcer sites.", "فنډس، جسم، انټرم او د زخم عمومي برخې.", BiText("Mucus-bicarbonate barrier protects stomach from HCl.", "مخاطي پوړ معده له تیزاب څخه ساتي.")),
                v("st2", "diagram_histology_epithelia", "Gastric Columnar Lining", "د معدې ستني اپیتیل", "Simple columnar epithelium secreting protective mucus.", "ساده ستني اپیتیل چې ساتونکی بلغم تولیدوي.", BiText("Intrinsic factor is essential for Vitamin B12 absorption.", "انټرنسک فکټر د ویټامین B12 جذب لپاره اړین دی."))
            )
        )
        "intestines" -> DeepOrganExtra(
            BiText("Small intestine ~6–7 m (duodenum, jejunum, ileum); large intestine ~1.5 m (cecum to rectum).", "کوچنۍ کولمې ~۶–۷ متره؛ غټې کولمې ~۱.۵ متره."),
            BiText("Small bowel has villi & microvilli (brush border) lined by enterocytes & goblet cells; colon has deep crypts rich in mucus cells.", "کوچنۍ کولمې وېلي او مایکرووېلي لري؛ غټې کولمې ژور کریپټونه او ډېر بلغم لري."),
            listOf(
                v("in1", "diagram_gi_tract", "GI Tract Segments", "د هاضمي لارې برخې", "Continuous digestion, nutrient absorption, and stool formation.", "د خوړو هضم، جذب او د غایطه موادو جوړښت.", BiText("Brunner glands in duodenum neutralize gastric acid.", "د ډیوډینم برونر غدې تیزاب خنثی کوي.")),
                v("in2", "diagram_fluid_compartments", "Water & Electrolyte Balance", "د اوبو او مالګو توازن", "Daily intestinal fluid absorption prevents dehydration.", "د کولمو لخوا د اوبو جذب د کم اوبۍ مخه نیسي.", BiText("Colon reabsorbs water and hosts healthy microbiome.", "غټې کولمې اوبه بېرته جذبوي."))
            )
        )
        "pancreas" -> DeepOrganExtra(
            BiText("Retroperitoneal leaf-shaped gland (~15 cm long, ~70–100 g) crossing L1–L2 behind stomach.", "د معدې شاته پاڼه شکله غده (~۱۵ سانتي متره، ~۷۰–۱۰۰ ګرامه)."),
            BiText("98% exocrine serous acini (amylase, lipase, proteases) + 2% endocrine Islets of Langerhans (beta: insulin, alpha: glucagon, delta: somatostatin).", "۹۸٪ خارجي اسیني (انزایمونه) او ۲٪ لانګرهانس ټاپوګان (انسولین او ګلوکاګون)."),
            listOf(
                v("pn1", "diagram_liver_biliary", "Biliary-Pancreatic Ampulla", "صفراوي او پانکریاتیک نل", "Shared duodenal opening explains gallstone pancreatitis.", "د تریخي تیږه د پانکریاس نل بندولی شي.", BiText("Lipase is more specific than amylase in acute pancreatitis.", "په پانکریټایټس کې لایپیز ډېر دقیق ټېسټ دی.")),
                v("pn2", "diagram_endocrine_axis", "Glycemic Endocrine Loop", "د انسولین او شکر توازن", "Insulin lowers blood glucose; glucagon raises it.", "انسولین شکر ټیټوي او ګلوکاګون یې لوړوي.", BiText("Beta-cell destruction causes Type 1 diabetes.", "د بیټا حجرو زیان لومړی ډول شکر راولي."))
            )
        )
        "spleen" -> DeepOrganExtra(
            BiText("Fist-sized LUQ organ (~12 × 7 × 4 cm; ~150 g) tucked under left ribs 9–11.", "د کیڼو ۹–۱۱ پښتیو لاندې موټي شکله غړی (~۱۵۰ ګرامه)."),
            BiText("Thin capsule enclosing red pulp (venous sinusoids clearing old RBCs) and white pulp (periarterial T cells + B-cell lymphoid follicles).", "سور پالپ (د زړو سرو حجرو تصفیه) او سپین پالپ (T او B معافیتي حجرې)."),
            listOf(
                v("sp1", "diagram_spleen_lymph", "Spleen Red & White Pulp", "د توري سور او سپین پالپ", "Dual blood filtration and adaptive immune hub.", "د وینې تصفیه او معافیتي مرکز.", BiText("Asplenia raises severe risk of encapsulated bacteria.", "بې توري ناروغان د کپسول لرونکو باکتریا خطر کې دي.")),
                v("sp2", "diagram_blood_cells", "Blood Cell Clearance", "د وینې حجرو تصفیه", "Aged or sickle RBCs are recycled in splenic cords.", "زړې یا لور شکله سرې حجرې دلته پاکېږي.", BiText("Platelets are also transiently sequestered in spleen.", "پلاټلیټونه هم په توري کې زیرمه کېږي."))
            )
        )
        "skin" -> DeepOrganExtra(
            BiText("Body's largest organ (~1.7–2.0 m² surface area; thickness 0.5 mm eyelids to 4 mm soles).", "د بدن تر ټولو لوی غړی (~۱.۷–۲.۰ متر مربع)."),
            BiText("Epidermis (keratinized stratified squamous, melanocytes, Langerhans cells), Dermis (collagen, elastin, vessels, nerves, glands), and Subcutis (adipose).", "ایپي ډرمس (کیراټین)، ډرمس (کولاژن، رګونه، اعصاب) او سبکیوټانیس (غوړ)."),
            listOf(
                v("sk1", "diagram_skin_layers", "Skin Cross-Section", "د پوستکي طبقې", "Barrier, thermoregulation, sensation, and Vitamin D synthesis.", "ساتنه، تودوخه، حس او ویټامین D.", BiText("Subcutaneous layer absorbs insulin smoothly.", "غوړ پوړ انسولین ورو جذبوي.")),
                v("sk2", "diagram_wound_healing", "Wound Healing Stages", "د ټپ رغېدو پړاوونه", "Hemostasis → Inflammation → Proliferation → Remodeling.", "د وینې بندښت، التهاب، بیا جوړښت او کلکېدل.", BiText("Moist sterile dressings speed re-epithelialization.", "نمجنه تعقیم پټۍ ټپ ژر رغوي."))
            )
        )
        "eyes" -> DeepOrganExtra(
            BiText("Paired spheres (~24 mm axial diameter) inside protective bony orbits.", "د سترګو دوه ګولې (~۲۴ mm قطر) د هډوکين کڅوړو دننه."),
            BiText("Three tunics: fibrous (sclera/cornea), vascular (choroid/ciliary/iris), and neural (10-layer retina with rods & cones).", "درې پوړونه: بهرنی (سکلیرا/قرنیه)، منځنی (رګي) او داخلي (۱۰ طبقې ریټینا)."),
            listOf(
                v("ey1", "diagram_eye_ear", "Eye & Ear Sensory Map", "د سترګو او غوږ نقشه", "Refraction through cornea/lens focuses images on retina.", "رڼا له قرنیې او عدسیې څخه ریټینا ته رسېږي.", BiText("Optic disc forms the natural blind spot.", "آپټیک ډیسک طبیعي ړوند ټکی دی.")),
                v("ey2", "diagram_brain_lobes", "Visual Cortex Pathway", "د لید دماغي لاره", "Occipital lobe decodes visual impulses from CN II.", "شاتنۍ دماغي برخه د لید پیغامونه تعبیروي.", BiText("Sudden painless vision loss is a medical emergency.", "ناڅاپه بې درده ړندوالی عاجل حالت دی."))
            )
        )
        "ears" -> DeepOrganExtra(
            BiText("Divided into external pinna/canal, air-filled middle cavity with 3 ossicles, and inner cochlea + semicircular canals.", "درې برخې: بهرنی غوږ، منځنی (۳ واړه هډوکي) او داخلي (کوکلیا او توازن)."),
            BiText("Ceruminous glands line ear canal; hair-cell stereocilia in Organ of Corti transduce sound vibrations into CN VIII signals.", "د غوږ موم غدې او د کورټي ویښته حجرې غږ عصبي پیغام ته اړوي."),
            listOf(
                v("ea1", "diagram_eye_ear", "Auditory & Balance Anatomy", "اورېدل او توازن", "Ossicles amplify sound waves into fluid-filled cochlea.", "کوچني هډوکي غږ داخلي مایع ته رسوي.", BiText("Semicircular canals sense head rotation.", "نیمه دایروي نلونه د سر توازن کنټرولوي.")),
                v("ea2", "diagram_bacterium", "Otitis Media Pathogens", "د غوږ التهاب باکتریا", "S. pneumoniae and H. influenzae commonly ascend Eustachian tube.", "باکتریا د یوستاکین نل له لارې غوږ ته خېژي.", BiText("Kids have shorter, flatter Eustachian tubes.", "ماشومانو کې دا نل لنډ او هوار دی."))
            )
        )
        "bones" -> DeepOrganExtra(
            BiText("206 adult bones across axial (80) and appendicular (126) skeleton.", "په لویانو کې ۲۰۶ هډوکي (۸۰ محوري، ۱۲۶ غړو هډوکي)."),
            BiText("Dense cortical bone (Haversian osteons), spongy trabecular bone housing red marrow (hematopoiesis), periosteum, and osteoblasts/osteoclasts.", "کلک قشر، اسفنجي هډوکی (سور مغز)، پیري اوسټیم او جوړوونکې/ماتوونکې حجرې."),
            listOf(
                v("bn1", "diagram_bone_joint", "Long Bone & Fracture", "اوږد هډوکی او ماتېدنه", "Cortex, marrow cavity, growth plate, and cartilage cap.", "قشر، مغز، د ودې صفحه او غضروف.", BiText("Vitamin D & calcium are essential for mineralization.", "ویټامین D او کلسیم هډوکي کلکوي.")),
                v("bn2", "diagram_blood_cells", "Marrow Hematopoiesis", "د وینې حجرو تولید", "Red marrow continuously produces RBCs, WBCs, and platelets.", "سور مغز هره ورځ نوې وینې حجرې جوړوي.", BiText("Open fractures require urgent infection prophylaxis.", "خلاصې ماتېدنې ژر انټي بیوتیک ته اړتیا لري."))
            )
        )
        "muscles" -> DeepOrganExtra(
            BiText("Over 600 skeletal muscles accounting for ~40% of adult body weight.", "له ۶۰۰ ډېرې اسکلیټي عضلې (~۴۰٪ د بدن وزن)."),
            BiText("Three types: skeletal (striated, voluntary, multinucleated), cardiac (striated, branched, intercalated discs), and smooth (non-striated, involuntary).", "درې ډولونه: اسکلیټي (ارادي)، قلبي (څانګه‌لرونکې) او ښویه (غیر ارادي)."),
            listOf(
                v("ms1", "diagram_muscle_types", "Three Muscle Tissues", "د عضلو درې ډولونه", "Microscopic differences driving distinct functions.", "د اسکلیټي، قلبي او ښویه عضلو هسټولوژيکي توپیر.", BiText("Actin-myosin cross-bridging requires ATP and calcium.", "د عضلې انقباض ATP او کلسیم ته اړتیا لري.")),
                v("ms2", "diagram_bone_joint", "Tendon-Bone Mechanics", "ټنډون او هډوکي اړیکه", "Tendons transmit muscle force across synovial joints.", "ټنډون د عضلې ځواک هډوکي ته رسوي.", BiText("Rhabdomyolysis releases myoglobin risking kidney injury.", "د عضلو تخریب پښتورګو ته زیان رسوي."))
            )
        )
        "blood_vessels" -> DeepOrganExtra(
            BiText("~96,000 km total vascular network: arteries, arterioles, capillaries, venules, and veins.", "شاوخوا ۹۶،۰۰۰ کیلومتره رګونه (شریان، ورید او موی رګونه)."),
            BiText("Three tunics: intima (endothelium), media (smooth muscle & elastic fibers), and adventitia (connective tissue). Capillaries are a single endothelial layer.", "درې طبقې: انټيما (انډوټیلیم)، میډیا (عضله) او اډونټيشیا؛ موی رګونه یوازې یوه طبقه ده."),
            listOf(
                v("bv1", "diagram_coronary_vessels", "Arterial Wall & Plaque", "د رګ دیوال او غوړ بندښت", "Atherosclerosis narrows lumen impairing perfusion.", "د غوړو بندښت د وینې جریان کموي.", BiText("Veins contain one-way valves preventing backflow.", "وریدونه یو طرفه والونه لري.")),
                v("bv2", "diagram_coagulation", "Hemostasis & Clotting", "د وینې لخته کېدو پروسه", "Intrinsic & extrinsic pathways form stable fibrin mesh.", "داخلي او خارجي لارې فایبرین لخته جوړوي.", BiText("Stasis + injury + hypercoagulability = Virchow triad (DVT).", "بندښت، ټپ او غلیظه وینه د DVT لامل دی."))
            )
        )
        "reproductive_male" -> DeepOrganExtra(
            BiText("Testes (~4–5 cm oval), epididymis, vas deferens, walnut-sized prostate (~20 g), seminal vesicles, and urethra.", "خصیې (~۴–۵ cm)، ایپیډیډیمس، نلونه، پروسټاټ (~۲۰ g) او مجرا."),
            BiText("Seminiferous tubules produce sperm (Sertoli cells nourish; Leydig cells secrete testosterone). Prostate lined by glandular pseudostratified epithelium.", "سرټولي حجرې سپرم روزي؛ لیډیګ حجرې ټیسټوسټیرون جوړوي."),
            listOf(
                v("rm1", "diagram_repro_male", "Male Reproductive Tract", "نارینه تناسلي سیستم", "Prostate surrounds proximal urethra below bladder.", "پروسټاټ د مثانې لاندې مجرا راتاو کړې.", BiText("BPH compresses urethra causing weak urinary stream.", "BPH مجرا تنګوي او ادرار کمزوری کوي.")),
                v("rm2", "diagram_endocrine_axis", "HPG Hormone Axis", "هورموني کنټرول", "LH stimulates Leydig testosterone; FSH drives spermatogenesis.", "LH ټیسټوسټیرون او FSH سپرم تولیدوي.", BiText("Sudden testicular pain = rule out TORSION urgently!", "ناڅاپه شدید درد = تاوېدنه سمدستي رد کړئ!"))
            )
        )
        "reproductive_female" -> DeepOrganExtra(
            BiText("Pear-shaped uterus (~7.5 cm), paired fallopian tubes (~10 cm), ovaries (~3.5 cm), cervix, and vagina.", "ناک شکله رحم (~۷.۵ cm)، نفیرې نلونه، تخمېدانونه او د رحم خوله."),
            BiText("Endometrium (cyclic functionalis + basalis), thick smooth-muscle myometrium, and outer serosa; cervix transforms from columnar to stratified squamous.", "انډومیټریم (میاشتنی پوړ)، پنډ میومیټریم او د رحم خوله اپیتیل بدلون."),
            listOf(
                v("rf1", "diagram_repro_female", "Female Reproductive Tract", "ښځینه تناسلي سیستم", "Uterus, ovaries, fallopian tubes, and cervical canal.", "رحم، تخمېدانونه او د حمل لاره.", BiText("Most ectopic pregnancies implant inside fallopian tube.", "اکثره بهرني حملونه په نفیره نل کې وي.")),
                v("rf2", "diagram_endocrine_axis", "Menstrual Endocrine Cycle", "هورموني میاشتنی دور", "FSH/LH, estrogen, and progesterone regulate ovulation.", "FSH، LH، اسټروجن او پروجیسټرون تخمک تنظیموي.", BiText("Transformation zone is key site for cervical Pap screening.", "د رحم خوله د سرطان سکریننګ اصلي ځای دی."))
            )
        )
        "thyroid" -> DeepOrganExtra(
            BiText("Butterfly-shaped gland (~15–25 g) wrapping anterior trachea (C5–T1).", "پتنګ شکله غده (~۱۵–۲۵ ګرامه) د قصبة الريه مخې ته."),
            BiText("Colloid-filled follicles lined by simple cuboidal follicular cells (T3/T4) plus parafollicular C cells (calcitonin).", "کولیډ لرونکي فولیکولونه (T3/T4) او C حجرې (کالسیټونین)."),
            listOf(
                v("th1", "diagram_endocrine_axis", "HPT Feedback Axis", "د تایرایډ محور", "TRH → TSH → T3/T4 negative feedback controls metabolism.", "TSH د T3/T4 تولید کنټرولوي.", BiText("Low TSH + High Free T4 = primary hyperthyroidism.", "ټیټ TSH او لوړ T4 = لوړ تایرایډ.")),
                v("th2", "diagram_histology_epithelia", "Cuboidal Follicular Cells", "مکعبي غدوي حجرې", "Simple cuboidal cells actively synthesize & secrete hormones.", "مکعبي حجرې هورمونونه جوړوي او خوشې کوي.", BiText("Recurrent laryngeal nerve lies immediately posterior.", "د غږ عصب تر شا یې تېرېږي."))
            )
        )
        "gallbladder" -> DeepOrganExtra(
            BiText("Pear-shaped sac (~7–10 cm, 30–50 mL) tucked beneath right hepatic lobe.", "ناک شکله کڅوړه (~۳۰–۵۰ mL) د ځیګر ښي لوپ لاندې."),
            BiText("Tall simple columnar mucosa, lamina propria, thin smooth muscle, NO submucosa, outer serosa/adventitia.", "ساده ستني مخاط، نرۍ عضله او بې سب‌میوکوسا."),
            listOf(
                v("gb1", "diagram_liver_biliary", "Gallbladder & Bile Ducts", "تریخی او صفراوي نلونه", "Cystic duct joins common hepatic duct → CBD.", "سیسټیک نل له صفراوي نل سره یوځای کېږي.", BiText("CCK triggers contraction after fatty meals.", "غوړ خواړه تریخی انقباضوي.")),
                v("gb2", "diagram_imaging_compare", "RUQ Ultrasound Choice", "د الټراساونډ غوره والی", "Ultrasound is first-line imaging for gallstones & cholecystitis.", "الټراساونډ د تیږو لومړنی تشخیص دی.", BiText("Zero radiation and high stone sensitivity.", "بې وړانګو او لوړ دقت لري."))
            )
        )
        "esophagus" -> DeepOrganExtra(
            BiText("Collapsible muscular tube (~25 cm) spanning pharynx (C6) to stomach (T11).", "عضلاتي نل (~۲۵ سانتي متره) له ستوني تر معدې."),
            BiText("Non-keratinized stratified squamous epithelium transitioning sharply to gastric columnar at gastroesophageal Z-line.", "طبقه‌داره سکومس اپیتیل چې په Z-line کې ستني حجرو ته بدلېږي."),
            listOf(
                v("es1", "diagram_gi_tract", "Esophagus & Sphincters", "مرۍ او دروازې", "Lower esophageal sphincter (LES) prevents acid reflux.", "لاندېنۍ دروازه د تیزاب بېرته راتللو مخه نیسي.", BiText("Upper 1/3 skeletal muscle; lower 1/3 smooth muscle.", "پورتنۍ درېیمه برخه ارادي او لاندې غیر ارادي ده.")),
                v("es2", "diagram_histology_epithelia", "Squamous Lining", "سکومس مخاطي پوړ", "Multi-layered squamous cells resist food abrasion.", "څو پوړه حجرې د خوړو د ټکر مقاومت کوي.", BiText("Chronic reflux triggers Barrett metaplasia.", "اوږدمهال تیزابیت د حجرو بڼه بدلوي."))
            )
        )
        "trachea" -> DeepOrganExtra(
            BiText("Midline rigid tube (~10–12 cm × 2 cm) reinforced by 16–20 C-shaped hyaline cartilage rings.", "۱۰–۱۲ سانتي متره نل د ۱۶–۲۰ غضروفي حلقو سره."),
            BiText("Pseudostratified ciliated columnar epithelium with mucus-producing goblet cells forming the mucociliary escalator.", "مژک لرونکی ستني اپیتیل او ګوبلټ حجرې (د ګرد پاکوونکي)."),
            listOf(
                v("tr1", "img_anatomy_lungs", "Trachea & Main Bronchi", "قصبة الريه او سږي", "Divides at carina (T4–T5); right bronchus is wider & straighter.", "ښی برونکس پراخ او سیده دی.", BiText("Aspirated foreign bodies most often lodge on the right.", "بهرني جسمونه ډېر ځله ښۍ خوا کې بندېږي.")),
                v("tr2", "diagram_histology_epithelia", "Ciliated Airway Epithelium", "مژک لرونکی تنفسي اپیتیل", "Cilia sweep trapped dust & bacteria upward out of lungs.", "مژک ګرد او باکتریا پورته وباسي.", BiText("Smoking paralyzes cilia causing chronic cough.", "سګرټ څکول مژک فلج کوي."))
            )
        )
        "bladder" -> DeepOrganExtra(
            BiText("Collapsible hollow pelvic organ (~400–600 mL normal adult capacity).", "د غځېدو وړ عضلاتي کڅوړه (~۴۰۰–۶۰۰ mL)."),
            BiText("Urothelium (transitional epithelium with umbrella cells) + thick interwoven detrusor smooth muscle.", "بدلېدونکی یوروټیلیم اپیتیل او پنډه ډیټروسر عضله."),
            listOf(
                v("bl1", "diagram_urinary_tract", "Bladder & Ureters", "مثانه او حالبونه", "Ureters enter obliquely preventing vesicoureteral reflux.", "حالبونه کږه ننوځي تر څو ادرار بېرته ونګرځي.", BiText("Short female urethra increases UTI risk.", "د ښځینه لنډه مجرا د انتان چانس زیاتوي.")),
                v("bl2", "diagram_fluid_compartments", "Output Monitoring", "د ادرار څارنه", "Healthy adult output ≥0.5 mL/kg/hr indicates kidney perfusion.", "کافي ادرار د پښتورګو ښه جریان ښیي.", BiText("Remove catheters promptly to prevent CAUTI.", "کتیتر ژر لرې کړئ چې انتان نشي."))
            )
        )
        "lymph_nodes" -> DeepOrganExtra(
            BiText("Hundreds of bean-shaped filters (normally <1 cm) distributed along cervical, axillary, inguinal, and mesenteric chains.", "په غاړه، تخرګ، ورن او بطن کې واړه لوبیا شکله فلټرونه (<۱ سانتي متره)."),
            BiText("Cortex (B-cell follicles), paracortex (T-cell zone), and medulla (plasma cells & macrophages) bathed in lymph sinuses.", "قشر (B حجرې)، پاراکورټکس (T حجرې) او میډولا (مایکروفاژونه)."),
            listOf(
                v("ln1", "diagram_spleen_lymph", "Lymph Filtration", "د لمف تصفیه", "Filters microbes & tumor cells returning fluid to blood.", "میکروبونه او غیر عادي حجرې فلټر کوي.", BiText("Soft tender nodes = infection; hard fixed = malignancy concern.", "نرمې دردناکې = انتان؛ سختې ثابتې = سرطان شک.")),
                v("ln2", "diagram_immune_response", "Immune Activation", "د معافیت فعالېدل", "Antigen presentation activates targeted T and B clones.", "میکروب ضد ځانګړي انټي باډي دلته جوړېږي.", BiText("TB causes matted painless cervical lymphadenitis.", "TB غاړه کې بې درده نښتې غوټې جوړوي."))
            )
        )
        "spinal_cord" -> DeepOrganExtra(
            BiText("Cylindrical nerve trunk (~45 cm) running from foramen magnum to L1–L2 conus medullaris; 31 spinal nerve pairs.", "۴۵ سانتي متره عصبي رسي تر L1–L2 پورې (۳۱ جوړې اعصاب)."),
            BiText("Inner butterfly gray matter (anterior motor, dorsal sensory horns) surrounded by myelinated white ascending/descending tracts.", "منځ کې خړ نسج (حرکتي/حسي) او بهر سپین عصبي لارې."),
            listOf(
                v("sc1", "diagram_brain_lobes", "CNS & Meningeal Continuity", "د مغز او نخاع اړیکه", "CSF circulates continuously between brain & spinal canal.", "CSF مایع د مغز او نخاع تر منځ ګرځي.", BiText("Safe lumbar puncture enters L3–L4 or L4–L5 below L2.", "د ملا ستنه له L2 لاندې وهل کېږي.")),
                v("sc2", "diagram_cpr_abcde", "C-Spine Trauma Care", "د غاړې ټپ ساتنه", "Immobilize spine immediately after major head/neck trauma.", "د ټپ پر مهال غاړه بې حرکته وساتئ.", BiText("Cauda equina (saddle numbness + retention) = emergency!", "بې حسۍ + ادرار بندښت = جراحي عاجل حالت!"))
            )
        )
        "joints" -> DeepOrganExtra(
            BiText("Freely mobile synovial articulations (knee, hip, shoulder, elbow, ankle, hands).", "خوځنده بندونه (زنګون، ورن، اوږه، څنګل، ښنګری)."),
            BiText("Avascular hyaline articular cartilage, synovial lining (Type A macrophage-like + Type B lubricin/hyaluronate cells), fibrous capsule.", "بې رګه هایالین غضروف، ساینوویل غشا (غوړ مایع) او کلک کپسول."),
            listOf(
                v("jt1", "diagram_bone_joint", "Joint & Cartilage Structure", "د بند او غضروف جوړښت", "Smooth cartilage absorbs shock during load-bearing motion.", "غضروف د حرکت پر مهال ټکان کموي.", BiText("Single hot red swollen joint + fever = rule out septic arthritis!", "تود سور بند + تبه = چرک انتان ژر رد کړئ!")),
                v("jt2", "diagram_muscle_types", "Muscular Stabilization", "د عضلاتو ملاتړ", "Surrounding skeletal muscles protect joint stability.", "شاوخوا عضلې بند ثابت او خوندي ساتي.", BiText("Gout forms uric-acid crystals inside joint fluid.", "نقرس کې د یوریک اسید کرسټالونه راټولېږي."))
            )
        )
        else -> null
    }
}
