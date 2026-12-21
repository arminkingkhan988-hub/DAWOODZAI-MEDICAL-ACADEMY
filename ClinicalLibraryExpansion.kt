package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DrugCategory
import com.example.data.model.DrugEntry
import com.example.data.model.LabGroup
import com.example.data.model.LabTestEntry
import com.example.data.model.MicrobeEntry
import com.example.data.model.MicrobeGroup
import com.example.data.model.NursingSkillEntry
import com.example.data.model.OrganEntry

/**
 * Fully bilingual (English + natural Afghan Pashto) clinical library expansion.
 * Preserves every original record untouched:
 * +8 detailed organs (25 total across 14 systems)
 * +12 distinct pathogens (29 total)
 * +12 essential medicines (26 total — ZERO invented doses)
 * +7 supervised nursing procedures (14 total)
 * +7 laboratory medicine panels (16 total)
 */
object ClinicalLibraryExpansion {
    val extraOrgans: List<OrganEntry> = listOf(
        o(
            "thyroid", "endocrine", "Thyroid Gland", "د تایرایډ غده", "Glandula thyroidea", "diagram_endocrine_axis",
            "Anterior lower neck wrapping around trachea (C5–T1).", "د غاړې مخکینۍ لاندې برخه د قصبة الريه شاوخوا (C5–T1).",
            "Butterfly-shaped; right and left lobes joined by isthmus (~15–25 g).", "پتنګ شکله دوه لوپونه چې په isthmus نښتي (~۱۵–۲۵ ګرامه).",
            "Follicles lined by cuboidal cells filled with colloid (thyroglobulin); C cells make calcitonin.", "فولیکولونه چې کولیډ (Thyroglobulin) لري او C حجرې چې کالسیټونین جوړوي.",
            "Produces T3/T4 regulating basal metabolic rate, growth, heat, and HR; calcitonin lowers calcium.", "T3/T4 هورمونونه تولیدوي چې میټابولیزم، وده، تودوخه او ضربان تنظیموي.",
            "Superior and inferior thyroid arteries.", "پورتني او لاندېني تایرایډ شریانونه (Superior/Inferior Thyroid).",
            "Sympathetic + Vagus (recurrent laryngeal nerve runs directly behind — surgical hazard!).", "سمپاتیک او ویګس اعصاب (Recurrent Laryngeal عصب یې تر شا تېرېږي — د جراحۍ خطر!).",
            "Trachea, parathyroid glands, esophagus, carotid sheath.", "قصبة الريه، پاراتایرایډ غدې، مرۍ او کاروټیډ غلاف.",
            "Goiter, hypothyroidism, hyperthyroidism (Graves), thyroid cancer.", "جاغور (Goiter)، د تایرایډ کمزوري، زیاتوالی (Graves) او سرطان.",
            "Moves UP on swallowing; recurrent laryngeal injury causes hoarseness.", "د تېرولو پر مهال پورته خوځېږي؛ د عصب زیان یې غږ کښېنوي."
        ),
        o(
            "gallbladder", "digestive", "Gallbladder & Bile Ducts", "تریخی او صفراوي نلونه", "Vesica biliaris", "diagram_liver_biliary",
            "Underneath inferior right lobe of liver (RUQ).", "د ځیګر د ښي لوپ لاندې برخه کې (RUQ).",
            "Pear-shaped sac (~7–10 cm, 30–50 mL capacity).", "ناک شکله عضلاتي کڅوړه (~۷–۱۰ سانتي متره، ۳۰–۵۰ mL).",
            "Simple columnar mucosa with Rokitansky-Aschoff crypts, thin smooth muscle, no submucosa.", "ساده ستن شکله مخاطي پوړ، نرۍ ښویه عضله او بې سب‌میوکوسا.",
            "Stores, concentrates, and releases bile upon CCK stimulation after fatty meals.", "صفرا ساتي، غلیظوي او د غوړو خوړو وروسته یې د CCK په اشاره خوشې کوي.",
            "Cystic artery (branch of right hepatic artery).", "سیسټیک شریان (د ښي ځیګر شریان څانګه).",
            "Sympathetic celiac plexus + Vagus nerve.", "سمپاتیک سیلیک جال او ویګس عصب.",
            "Liver, duodenum, pancreas head, hepatic flexure.", "ځیګر، ډیوډینم، د پانکریاس سر او غټې کولمې.",
            "Gallstones, acute cholecystitis, cholangitis, gallstone pancreatitis.", "د تریخي تیږې، التهاب، کولنجایټس او پانکریټایټس.",
            "Positive Murphy sign in inflammation; stone at ampulla causes pancreatitis.", "په التهاب کې مثبت Murphy نښه لري؛ د تیږې بندښت پانکریټایټس رامنځته کوي."
        ),
        o(
            "esophagus", "digestive", "Esophagus", "مرۍ", "Oesophagus", "diagram_gi_tract",
            "Posterior mediastinum connecting pharynx to stomach (~25 cm).", "د سینې شاته برخه کې ستونی له معدې سره نښلوي (~۲۵ سانتي متره).",
            "Muscular tube with upper (skeletal) and lower (smooth) sphincters.", "عضلاتي نل چې پورتنی (اسکلیټي) او لاندېنی (ښویه) سفنکټر لري.",
            "Non-keratinized stratified squamous epithelium transitioning to gastric columnar at Z-line.", "طبقه‌داره سکومس اپیتیل چې په Z-line کې معدې ستن شکله حجرو ته بدلېږي.",
            "Peristaltic propulsion of swallowed food bolus into stomach while preventing reflux.", "خواړه د پیریسټالسیس له لارې معدې ته رسوي او د بېرته راګرځېدو مخه نیسي.",
            "Esophageal branches of thoracic aorta, left gastric artery.", "د سینې ایورټا څانګې او کیڼ معدې شریان.",
            "Vagus nerve (swallowing/peristalsis) and enteric plexus.", "ویګس عصب او د کولمو داخلي عصبي جال.",
            "Trachea, left atrium, aorta, diaphragm.", "قصبة الريه، کیڼ اذین، ایورټا او ډیافراګم.",
            "GERD, varices, achalasia, esophageal cancer, Mallory-Weiss tear.", "تیزابیت (GERD)، واریس، اکالیزیا او سرطان.",
            "Left-sided portal varices bleed catastrophically in cirrhosis.", "د ځیګر په سیروسیز کې د مرۍ واریس خطرناکه وینه بهیدنه کوي."
        ),
        o(
            "trachea", "respiratory", "Trachea & Bronchial Tree", "قصبة الريه او هوا نلونه", "Trachea", "img_anatomy_lungs",
            "Midline anterior neck descending from larynx (C6) to carina (T4–T5).", "د غاړې منځ کې له حنجرې (C6) تر کارینا (T4–T5) پورې.",
            "10–12 cm tube reinforced by 16–20 C-shaped hyaline cartilage rings.", "۱۰–۱۲ سانتي متره نل چې د ۱۶–۲۰ C-شکله غضروفي حلقو په واسطه ساتل کېږي.",
            "Pseudostratified ciliated columnar epithelium with goblet cells (mucociliary escalator!).", "مژک لرونکی مخاطي پوړ او ګوبلټ حجرې (د ګرد پاکولو زینه).",
            "Conducts air into main bronchi while trapping/clearing dust and microbes.", "هوا اصلي برونکای ته رسوي او ګرد او میکروبونه پاکوي.",
            "Inferior thyroid and bronchial arteries.", "لاندېنی تایرایډ او برونکیل شریانونه.",
            "Vagus/recurrent laryngeal + sympathetic fibers.", "ویګس/د غږ عصب او سمپاتیک ریشې.",
            "Esophagus posteriorly, thyroid anteriorly, aortic arch.", "شاته مرۍ، مخکې تایرایډ او د ایورټا قوس.",
            "Foreign body aspiration (right main bronchus!), tracheitis, asthma, COPD.", "د بهرني جسم بندښت (ښي برونکس!)، ټریکیټایټس، استما او COPD.",
            "Right main bronchus is wider/more vertical — common site for aspirated objects!", "ښي برونکس پراخ او سیده دی — بهرني شیان اکثره هلته بندېږي!"
        ),
        o(
            "bladder", "urinary", "Urinary Bladder", "مثانه", "Vesica urinaria", "diagram_urinary_tract",
            "Anterior pelvic cavity directly behind pubic symphysis.", "د حوصلې مخکینۍ برخه کې د شرمګاه هډوکي شاته.",
            "Collapsible muscular hollow organ (~400–600 mL normal capacity).", "د غځېدو وړ عضلاتي کڅوړه (~۴۰۰–۶۰۰ mL عادي ظرفیت).",
            "Transitional epithelium (urothelium) allowing stretch + thick detrusor smooth muscle.", "بدلېدونکی یوروټیلیم اپیتیل او پنډه ډیټروسر عضله.",
            "Temporary low-pressure urine storage and coordinated voluntary voiding.", "په ټیټ فشار ادرار ساتي او په ارادي ډول یې تشوي.",
            "Superior and inferior vesical arteries (internal iliac).", "پورتني او لاندېني ویسیکل شریانونه (داخلي ایلیاک).",
            "Parasympathetic (emptying) + Sympathetic (filling) + Pudendal (voluntary sphincter).", "پاراسمپاتیک (تشول)، سمپاتیک (ډکول) او پوډینډل (ارادي کنټرول).",
            "Ureters, urethra, prostate (male), uterus/vagina (female).", "حالبونه، مجرا، پروسټاټ (نارینه) او رحم (ښځینه).",
            "Cystitis/UTI, urinary retention, bladder stones, bladder cancer.", "د مثانې انتان (UTI)، د ادرار بندښت، تیږې او سرطان.",
            "Palpable above pubis in acute retention; painless hematuria raises cancer concern.", "د ادرار بندښت کې لمس کېږي؛ بې درده وینه لرونکی ادرار د سرطان شک زیاتوي."
        ),
        o(
            "lymph_nodes", "lymphatic", "Lymph Nodes", "لمفاوي غوټې", "Nodi lymphoidei", "diagram_patho_flow",
            "Clustered along cervical, axillary, inguinal, mediastinal, and mesenteric chains.", "په غاړه، تخرګ، ورن، سینې او بطن کې په زنځیري ډول موقعیت لري.",
            "Small bean-shaped encapsulated organs (normally <1 cm).", "لوبیا شکله واړه کپسول لرونکي غړي (عادي <۱ سانتي متره).",
            "Outer B-cell cortex follicles, paracortex T-cell zone, inner medullary sinuses.", "بهرنۍ B-حجرو قشر، منځنۍ T-حجرو برخه او داخلي سینوسونه.",
            "Filter lymph fluid, trap antigens, activate adaptive B- and T-cell immune responses.", "لمف مایع تصفیه کوي، انټيجن نیسي او د B او T دفاعي حجرې فعالوي.",
            "Small regional arterial branches.", "کوچنۍ سیمه‌ییزې شریاني څانګې.",
            "Autonomic capsular innervation.", "اتوماتیک عصبي تامین.",
            "All body organs and draining blood vessels.", "د بدن ټول غړي او رګونه.",
            "Reactive lymphadenitis, TB lymphadenitis (scrofula!), lymphoma, metastasis.", "د غوټو التهاب، د TB غوټې (سکروفولا)، لمفوما او میټاسټازیس.",
            "Hard, fixed, painless nodes raise concern for malignancy; soft tender = infection.", "سختې، ثابتې او بې درده غوټې سرطان ته شکمنې دي؛ نرمې او دردناکې د انتان نښه ده."
        ),
        o(
            "spinal_cord", "nervous", "Spinal Cord", "نخاعي شحام (د ملا مغز)", "Medulla spinalis", "diagram_brain_lobes",
            "Inside vertebral canal extending from foramen magnum to L1–L2 conus medullaris.", "د ملا تیر کانال کې له کوپړۍ سوري تر L1–L2 پورې.",
            "Cylindrical cord (~45 cm) giving rise to 31 pairs of spinal nerves.", "سلنډر شکله ~۴۵ سانتي متره رسي چې ۳۱ جوړې اعصاب ترې وځي.",
            "Central butterfly gray matter (motor anterior horns, sensory dorsal horns) + white tracts.", "منځنۍ پتنګ شکله خړ نسج (حرکتي/حسي) او بهرني سپین عصبي لارې.",
            "Relays sensory/motor signals between brain and body; mediates rapid spinal reflexes.", "د مغز او بدن تر منځ حسي/حرکتي پیغامونه او چټک ریفلیکسونه تنظیموي.",
            "Anterior spinal artery (1) + posterior spinal arteries (2).", "یو مخکینی او دوه شاتني نخاعي شریانونه.",
            "31 spinal nerve pairs (cervical, thoracic, lumbar, sacral, coccygeal).", "۳۱ جوړې نخاعي اعصاب.",
            "Vertebrae, meninges, CSF, intervertebral discs.", "مهرې، پردې (Meninges)، CSF مایع او ډیسکونه.",
            "Polio, cord compression (cauda equina!), transverse myelitis, trauma.", "پولیو، د نخاع فشار (Cauda Equina)، التهاب او ټپ.",
            "Lumbar puncture safely performed below L2 (L3–L4 / L4–L5) to avoid cord injury!", "د ملا ستنه (Lumbar Puncture) له L2 لاندې وهل کېږي تر څو نخاع ژوبل نشي!"
        ),
        o(
            "joints", "skeletal", "Synovial Joints", "د بدن خوځنده بندونه", "Articulationes synoviales", "diagram_bone_joint",
            "High-mobility articulations: knee, hip, shoulder, elbow, ankle, finger joints.", "د زنګون، ورن، اوږې، څنګل، ښنګري او ګوتو خوځنده بندونه.",
            "Articular cartilage caps, fibrous capsule, synovial lining, joint fluid cavity.", "غضروفي پوښ، فایبرس کپسول، ساینوویل غشا او د بند مایع خونه.",
            "Hyaline cartilage absorbs shock; synovial fluid lubricates and nourishes cartilage.", "هایالین غضروف ټکان زغمي او ساینوویل مایع یې غوړوي او تغذیه کوي.",
            "Low-friction smooth locomotion and weight transmission.", "د بې ټکره اسانه حرکت او وزن لېږدونې دنده لري.",
            "Periarticular arterial anastomoses.", "د بند شاوخوا شریاني شبکه.",
            "Hilton's law: nerves supplying muscles over a joint also innervate the joint.", "د Hilton قانون: کوم عصب چې د بند عضله چلوي همغه بند ته حس هم ورکوي.",
            "Bones, ligaments, tendons, bursae, skeletal muscles.", "هډوکي، لګمنټونه، ټنډونونه، بورسا او اسکلیټي عضلې.",
            "Osteoarthritis, rheumatoid arthritis, gout, septic arthritis (emergency!).", "اوسټیو ارترایټس، روماتوئید، نقرس او سیپټیک ارترایټس (عاجل!).",
            "Hot red swollen single joint with fever = rule out SEPTIC ARTHRITIS immediately!", "تود، سور او پړسېدلی بند له تبې سره = ژر تر ژره چرک لرونکی انتان رد کړئ!"
        )
    )

    val extraMicrobes: List<MicrobeEntry> = listOf(
        mb(
            "h_pylori", MicrobeGroup.BACTERIA, "Helicobacter pylori",
            "H. pylori", "اېچ پایلوري باکتریا",
            "Gram-negative spiral rod", "ګرام منفي تاو شوې لښتۍ باکتریا",
            "Spiral microaerophilic flagellate", "تاو شکله خوځنده فلاجلا لرونکې باکتریا",
            "Urease neutralizes gastric acid", "یوریز انزایم د معدې تیزاب خنثی کوي",
            "Colonizes gastric antral mucosa", "د معدې په لاندېني مخاطي پوړ کې مېشتېږي",
            "Oral-oral / fecal-oral", "د خولې له لارې یا د ناپاکو خوړو او اوبو له لارې",
            "Peptic ulcer, gastritis, gastric cancer", "د معدې زخم، ګیسټرایټس او د معدې سرطان",
            "Urease + CagA/VacA mucosal injury", "د یوریز او CagA/VacA په واسطه د معدې دیوال زیانمنوي",
            "Epigastric burning pain, bloating", "د معدې سر کې سوځېدنه، باد او زړه بدوالی",
            "Urea breath test, stool antigen, biopsy", "د ساه یوریا ټېسټ، د غایطه موادو انټيجن او بایوپسي",
            "Curved Gram-neg rods; urease positive", "کږې ګرام منفي لښتۍ؛ یوریز مثبت",
            "Clean water, avoid unnecessary NSAIDs", "پاکې اوبه، حفظ الصحه او د بې ځایه NSAID مخنیوی",
            "WHO-guided triple/quadruple therapy", "د WHO لارښود له مخې درې ګونې یا څلور ګونې درملنه"
        ),
        mb(
            "shigella", MicrobeGroup.BACTERIA, "Shigella dysenteriae",
            "Dysentery Bacillus", "ډیزینټري باکتریا",
            "Gram-negative rod", "ګرام منفي لښتۍ باکتریا",
            "Non-motile short bacillus", "بې حرکته لنډه لښتۍ",
            "Shiga toxin + LPS envelope", "شیګا توکسین او LPS پوښ",
            "Invades colonic enterocytes directly", "مستقیماً د غټو کولمو حجرو ته ننوځي",
            "Fecal-oral (very low inoculum)", "د غایطه-خولې لاره (ډېر لږ مقدار یې هم ناروغي جوړوي)",
            "Bacillary dysentery, HUS", "وینه لرونکی اسهال (ډیزینټري) او HUS",
            "Toxin-mediated mucosal ulceration", "توکسین د کولمو مخاطي پوړ زخمي کوي",
            "Bloody mucoid diarrhea, tenesmus, fever", "وینه او بلغم لرونکی اسهال، زوروهنه او تبه",
            "Stool culture + PCR", "د غایطه موادو کلچر او PCR",
            "Non-motile, non-lactose fermenter", "بې حرکته او لکټوز نه خمیر کوونکې",
            "Handwashing, safe water, sanitation", "په صابون لاس مینځل، پاکې اوبه او پاک تشنابونه",
            "Fluids + WHO antibiotic guidance", "مایعات (ORS) او د WHO انټي بیوتیک لارښوونه"
        ),
        mb(
            "p_aeruginosa", MicrobeGroup.BACTERIA, "Pseudomonas aeruginosa",
            "Pseudomonas", "سوډوموناس باکتریا",
            "Gram-negative rod", "ګرام منفي لښتۍ باکتریا",
            "Obligate aerobic motile rod", "هوا غوښتونکې خوځنده لښتۍ",
            "Biofilm, exotoxin A, blue-green pigment", "بایوفلم، ایکزوټوکسین A او شین-آبي رنګ",
            "Opportunistic hospital/water growth", "په روغتونونو، اوبو او ضعیف معافیت کې وده کوي",
            "Contaminated water, ventilators, wounds", "ککړې اوبه، وینټیلیټر او خلاص ټپونه",
            "Pneumonia, burn sepsis, otitis externa", "سینه بغل، د سوځېدو سیپسیس او بهرني غوږ التهاب",
            "Exotoxin A halts EF-2 protein synthesis", "ایکزوټوکسین A په حجرو کې پروټین جوړول بندوي",
            "Greenish purulent discharge, sepsis", "شین‌رنګه چرک، تبه او شدید سیپسیس",
            "Culture + antibiotic susceptibility", "کلچر او د مقاومت ټېسټ",
            "Oxidase+, non-lactose fermenter, sweet odor", "اکسیډیز مثبت او ځانګړی خوږ بوی لري",
            "Strict ventilator/wound hygiene", "د وسایلو، وینټیلیټر او ټپ سخت تعقیم",
            "Antipseudomonal therapy per culture", "د کلچر حساسیت له مخې ځانګړې درملنه"
        ),
        mb(
            "c_diphtheriae", MicrobeGroup.BACTERIA, "Corynebacterium diphtheriae",
            "Diphtheria Bacillus", "ډیفټیریا باکتریا",
            "Gram-positive club rod", "ګرام مثبت ګرز شکله لښتۍ",
            "Pleomorphic beaded bacillus", "بېلا بېل شکله دانې لرونکې لښتۍ",
            "Metachromatic granules, diphtheria toxin", "میټاکروماتیک دانې او ډیفټیریا توکسین",
            "Pharyngeal colonization → toxin", "ستوني کې مېشتېږي او وینې ته توکسین خپروي",
            "Respiratory droplets / close contact", "د ټوخي څاڅکي او نږدې تماس",
            "Diphtheria, myocarditis, neuropathy", "ډیفټیریا، د زړه التهاب او عصبي کمزوري",
            "Exotoxin inhibits host EF-2", "زهر یې د حجرو پروټین جوړونه بندوي",
            "Gray pseudomembrane, bull neck, stridor", "په ستوني خړه پرده، غاړې پړسوب او سخت تنفس",
            "Throat culture / Elek toxin test", "د ستوني کلچر او Elek توکسین ټېسټ",
            "Chinese-letter clusters on Tellurite agar", "په مایکروسکوپ کې د چینایي تورو غوندې ښکاري",
            "DTP / Tdap immunization", "د DTP / Tdap منظم واکسین",
            "Urgent DAT antitoxin + antibiotic", "فوري انټي توکسین (DAT) او انټي بیوتیک"
        ),
        mb(
            "bordetella_pertussis", MicrobeGroup.BACTERIA, "Bordetella pertussis",
            "Whooping Cough", "توره ټوخی باکتریا",
            "Gram-negative coccobacillus", "ګرام منفي کوچنۍ لښتۍ",
            "Tiny fastidious aerobic rod", "ډېره کوچنۍ هوا غوښتونکې باکتریا",
            "Pertussis toxin & adhesins", "پرټوسیس توکسین او نښلونکي پروټینونه",
            "Attaches to ciliated tracheal epithelium", "د قصبة الريه په مژکو پورې نښلي",
            "Respiratory droplets", "د تنفسي څاڅکو له لارې",
            "Pertussis (whooping cough), apnea", "توره ټوخی او په ماشومانو کې د ساه بندښت",
            "Paralyzes cilia → severe cough paroxysms", "مژک فلج کوي او سخت پرله پسې ټوخی راولي",
            "Catarrhal → whooping cough, infant apnea", "لومړی زکام، بیا سخت ټوخی او د ساه درېدل",
            "NP swab PCR / culture", "د پوزې-ستوني سویب PCR یا کلچر",
            "Bordet-Gengou / Regan-Lowe agar", "ځانګړی Regan-Lowe کلچر میډیا",
            "DTaP + pregnancy Tdap vaccine", "د DTaP واکسین او په حمل کې Tdap",
            "Early macrolide per WHO guidance", "د WHO لارښود سره سم ژر ماکرولایډ درمل"
        ),
        mb(
            "n_meningitidis", MicrobeGroup.BACTERIA, "Neisseria meningitidis",
            "Meningococcus", "منینګوکوکس باکتریا",
            "Gram-negative diplococcus", "ګرام منفي جوړه ګردي باکتریا",
            "Kidney-bean paired cocci", "د لوبیا دانې غوندې جوړه باکتریا",
            "Polysaccharide capsule, LOS endotoxin", "ساتونکی کپسول او LOS زهرجن پوښ",
            "Nasopharynx → bloodstream → meninges", "له پوزې وینې ته او بیا د مغز پردو ته ځي",
            "Respiratory droplets / saliva", "د تنفسي څاڅکو او لاړو له لارې",
            "Bacterial meningitis, meningococcemia", "د مغز پردو التهاب (منینجایټس) او وینې سیپسیس",
            "Endotoxin shock + meningeal inflammation", "انډوټوکسین شاک او د مغز پردو پړسوب",
            "Fever, stiff neck, petechial rash, shock", "تبه، سخته غاړه، په پوستکي سره داغونه او شاک",
            "CSF Gram/culture/PCR + blood culture", "د CSF معاینه، PCR او د وینې کلچر",
            "Oxidase+, maltose fermenter", "اکسیډیز مثبت او مالټوز خمیر کوي",
            "MenACWY/MenB vaccine + prophylaxis", "منینګوکوکل واکسین او تماس لرونکو ته وقایه",
            "Emergent IV antibiotic per WHO", "فوري رګي انټي بیوتیک (WHO لارښوونه)"
        ),
        mb(
            "measles_virus", MicrobeGroup.VIRUS, "Measles Morbillivirus",
            "Measles", "شری ویروس",
            "ssRNA Paramyxovirus", "د ssRNA پیرامیکسویروس",
            "Enveloped spherical virus", "پوښ لرونکی ګرد ویروس",
            "Fusion & hemagglutinin spikes", "سطحي فیوژن او هماګلوټینین مېخونه",
            "Respiratory → viremia → systemic rash", "لومړی تنفس، بیا وینه او بیا د پوستکي داغونه",
            "Airborne droplets (highly contagious!)", "د هوا له لارې (ډېر ژر خپرېدونکی!)",
            "Measles, pneumonia, encephalitis, SSPE", "شری، سینه بغل، دماغي التهاب او SSPE",
            "Immune-mediated rash + lymphopenia", "معافیتي غبرګون داغونه راولي او لنفوسایټ کموي",
            "3 Cs (cough, coryza, conjunctivitis), Koplik", "ټوخی، زکام، سرې سترګې او د خولې Koplik ټکي",
            "IgM serology / throat RT-PCR", "د IgM سیرولوژي او RT-PCR",
            "Clinical hallmark + serologic confirm", "کلینیکي نښې او لابراتواري تایید",
            "2-dose MR/MMR vaccine", "دوه دوزه MR/MMR واکسین",
            "Supportive + WHO Vitamin A", "حمایوي پاملرنه او د WHO ویټامین A"
        ),
        mb(
            "dengue_virus", MicrobeGroup.VIRUS, "Dengue Virus (DENV 1–4)",
            "Dengue", "ډینګي ویروس",
            "ssRNA Flavivirus", "د ssRNA فلاوی‌ویروس",
            "Enveloped icosahedral virion", "پوښ لرونکی ویروس",
            "NS1 protein + E envelope glycoprotein", "NS1 پروټین او E سطحي ګلایکوپروټین",
            "Aedes mosquito ↔ human viremia", "د ایډیس غوماشي او انسان تر منځ دوران",
            "Day-biting Aedes aegypti mosquito", "د ورځې چیچونکی ایډیس غوماشی",
            "Dengue fever, severe plasma leak", "ډینګي تبه او د پلازما خطرناک لیک",
            "Antibody enhancement → capillary leak", "د رګونو د نفوذ زیاتوالی او پلاټلیټ کمښت",
            "High fever, retro-orbital pain, low Plt", "لوړه تبه، د سترګو شاته درد او ټیټ پلاټلیټ",
            "NS1 (Day 1–5) / IgM / RT-PCR", "لومړۍ ۵ ورځې NS1؛ وروسته IgM یا PCR",
            "CBC hemoconcentration + thrombocytopenia", "CBC کې غلیظه وینه او ټیټ پلاټلیټ",
            "Mosquito control, screens, repellents", "د غوماشو کنټرول، جالۍ او ساتونکي کریمونه",
            "Careful IV fluids; AVOID NSAIDs/aspirin!", "دقیق مایعات؛ له اسپرین او NSAID سخت ډډه!"
        ),
        mb(
            "vzv_virus", MicrobeGroup.VIRUS, "Varicella-Zoster Virus",
            "Chickenpox / Shingles", "چرګګ / زوسټر ویروس",
            "dsDNA Herpesvirus", "د dsDNA هرپیس ویروس",
            "Enveloped icosahedral DNA virus", "پوښ لرونکی DNA ویروس",
            "Latency in dorsal root ganglia", "په عصبي غوټو کې د اوږدمهال لپاره پټ پاتې کېږي",
            "Primary viremia → lifelong ganglion latency", "لومړنی انتان او بیا د عمر په اوږدو کې بیا فعالېدل",
            "Airborne droplets / vesicle fluid", "د هوا څاڅکي او د تڼاکو اوبه",
            "Chickenpox (varicella), shingles (zoster)", "چرګګ (ویریسیلا) او کمربند داغ (زوسټر)",
            "Epidermal vesicle necrosis + reactivation", "د پوستکي تڼاکې او په عصب لاره بیا فعالېدل",
            "Crops of 'dewdrop' vesicles / dermatomal rash", "د پرخې غوندې تڼاکې یا د عصب پر لاره دردناک داغ",
            "Clinical + vesicle PCR / Tzanck", "کلینیکي کتنه، PCR او Tzanck معاینه",
            "Multinucleated giant cells", "څو-هستې لرونکې لویې حجرې",
            "Varicella & zoster vaccines", "د چرګګ او زوسټر واکسین",
            "Supportive / antiviral per guideline", "حمایوي درملنه یا د لارښود له مخې انټي وایرل"
        ),
        mb(
            "hcv", MicrobeGroup.VIRUS, "Hepatitis C Virus",
            "HCV", "هیپاټایټس C ویروس",
            "ssRNA Flavivirus", "د ssRNA فلاوی‌ویروس",
            "Enveloped hypervariable RNA virus", "پوښ لرونکی ډېر بدلېدونکی RNA ویروس",
            "Core & NS3/4A/5B proteins", "Core او NS3/4A/5B پروټینونه",
            "Cytoplasmic replication in hepatocytes", "د ځیګر حجرو دننه تکثر کوي",
            "Blood-to-blood / unsafe injections", "د وینې تماس او ناپاکو ستنو له لارې",
            "Chronic hepatitis, cirrhosis, HCC", "اوږدمهال هیپاټایټس، سیروسیز او د ځیګر سرطان",
            "Immune evasion → progressive fibrosis", "معافیت غولوي او ورو ورو ځیګر سختوي",
            "Usually silent for decades; fatigue/jaundice", "ډېری کلونه بې نښې وي؛ ستړیا او ژېړی",
            "Anti-HCV screen + HCV RNA PCR", "لومړی Anti-HCV او بیا HCV RNA PCR تایید",
            "RNA confirms active infection", "PCR فعاله ناروغي ثابتوي",
            "Safe needles, screened blood products", "تعقیم ستنې او چک شوې خوندي وینه",
            "Oral DAA cures >95% under specialist", "د متخصص تر څارنې لاندې DAA درمل >۹۵٪ علاج کوي"
        ),
        mb(
            "ascaris", MicrobeGroup.PARASITE, "Ascaris lumbricoides",
            "Giant Roundworm", "د کولمو لوی چینجی",
            "Intestinal nematode (helminth)", "د کولمو ګرد چینجی (پرازیت)",
            "Large pink cylindrical worm (15–35 cm)", "لوی ګلابي سلنډري چینجی (۱۵–۳۵ سانتي متره)",
            "Thick cuticle, fertilized bumpy eggs", "پنډ پوټکی او کلک غوټه‌دار هګۍ",
            "Egg → lung migration → small intestine", "هګۍ → سږو ته تګ → کوچنۍ کولمې",
            "Soil/food contaminated with feces", "په غایطه موادو ککړه خاوره او ناوینځلي خواړه",
            "Ascariasis, Loeffler syndrome, obstruction", "د کولمو چینجي، ټوخی او د کولمو بندښت",
            "Mechanical obstruction + larval pneumonitis", "د کولمو بندښت او په سږو کې التهاب",
            "Abdominal pain, cough, worms in stool", "د خیټې درد، ټوخی او په غایطه موادو کې چینجي",
            "Stool microscopy (O&P eggs)", "د غایطه موادو مایکروسکوپي معاینه",
            "Mammillated thick-shelled ova", "پنډ پوټکی لرونکې دانه‌داره هګۍ",
            "Sanitation, cooked food, handwashing", "پاک خواړه، لاس مینځل او پاک تشنابونه",
            "WHO-guided antihelminthic therapy", "د WHO لارښود له مخې د چینجیو ضد درمل"
        ),
        mb(
            "leishmania", MicrobeGroup.PARASITE, "Leishmania tropica / donovani",
            "Saldana Parasite", "سال دانه پرازیت (لیشمانیا)",
            "Intracellular protozoan", "د حجرې دننه پروتوزوا پرازیت",
            "Flagellated promastigote / amastigote", "فلاجلا لرونکی پروماستیګوټ او اماستیګوټ شکل",
            "Kinetoplast DNA inside macrophage", "د مایکروفاژ دننه کینیټوپلاسټ DNA",
            "Female sandfly bite ↔ human macrophages", "ښځینه غوماشی (خاکی پشه) او انساني مایکروفاژ",
            "Phlebotomus sandfly vector", "د فلیبوټومس خاکی پشې چیچل",
            "Cutaneous ulcer & visceral kala-azar", "جلدي سال دانه او داخلي کالا-ازار",
            "Destroys skin dermis or spleen/marrow", "پوستکی زخمي کوي یا توری او هډوکو مغز زیانمنوي",
            "Painless ulcer / chronic fever + splenomegaly", "بې درده زخم یا دوامداره تبه او لوی توری",
            "Giemsa smear / rK39 rapid / PCR", "Giemsa سمییر، چټک rK39 او PCR",
            "LD bodies (amastigotes) in macrophages", "په مایکروفاژ کې LD جسمونه",
            "Fine-mesh nets, evening sleeve cover", "نرۍ جالۍ او ماښام اوږده کالي اغوستل",
            "Specialist WHO antimonial/lipid regimen", "د WHO له مخې د متخصص تر څارنې لاندې درملنه"
        )
    )

    val extraDrugs: List<DrugEntry> = listOf(
        dr(
            "ceftriaxone", DrugCategory.ANTIBIOTIC, "Ceftriaxone", "Rocephin",
            "3rd-Gen Cephalosporin", "درییم نسل سفالوسپورین انټي بیوتیک",
            "Inhibits bacterial cell wall", "د باکتریا د حجرې دیوال جوړول بندوي",
            "Meningitis, sepsis, typhoid, severe pneumonia, gonorrhea", "منینجایټس، سیپسیس، محرقه، شدیده سینه بغل او سوزاک",
            "Severe cephalosporin anaphylaxis; neonates with IV calcium", "د سفالوسپورین سخت حساسیت؛ نوی زیږېدلي ماشومان له رګي کلسیم سره",
            "Diarrhea, rash", "اسهال او سپک پوستکي داغ",
            "Biliary sludging, anaphylaxis", "د صفرا خټه کېدل او شدید حساسیت",
            "Do NOT co-administer with IV calcium in neonates!", "په نویو زیږېدلو ماشومانو کې له رګي کلسیم سره یوځای مه ورکوئ!",
            "IV / IM", "رګي (IV) یا عضلاتي (IM)",
            "No invented doses — verify WHO/BNF.", "دوز مه اټکل کوئ — د WHO/BNF رسمي سرچینه وګورئ.",
            "Monitor allergy & LFTs", "حساسیت او د ځیګر انزایمونه وڅارئ",
            "Specialist-directed", "د متخصص تر لارښوونې لاندې",
            "Generally safe if indicated", "د اړتیا په صورت کې عموماً خوندي دی",
            "Monitor IV site/allergy", "د رګ ځای او د حساسیت نښې وڅارئ",
            "Report rash/wheezing urgently", "د داغ یا ساه لنډۍ په حالت کې سمدلاسه خبر ورکړئ"
        ),
        dr(
            "metronidazole", DrugCategory.ANTIPARASITIC, "Metronidazole", "Flagyl",
            "Nitroimidazole", "نایټرو امیډازول (د امیبا او بې اکسیجنه باکتریا ضد)",
            "Disrupts anaerobic/protozoal DNA", "د بې اکسیجنه باکتریا او پرازیت DNA له منځه وړي",
            "Amoebiasis, giardiasis, trichomonas, anaerobic infections, C. diff", "امیبیازس، جارډیا، ټریکوموناس، بې اکسیجنه انتانات او C. diff",
            "1st-trimester caution; alcohol intolerance", "د حمل لومړۍ درې میاشتو احتیاط؛ له الکولو سره کلک منع",
            "Metallic taste, nausea, dark urine", "د خولې فلزي خوند، زړه بدوالی او تیاره ادرار",
            "Neuropathy (prolonged), seizures", "د اعصابو بې حسۍ (اوږد استعمال) او تشنج",
            "SEVERE disulfiram reaction with alcohol!", "له الکولو سره ډېر سخت خطرناک غبرګون کوي!",
            "PO / IV", "د خولې له لارې (PO) یا رګي (IV)",
            "Verify regimen via WHO/BNF.", "دوز د WHO/BNF له رسمي لارښود څخه تایید کړئ.",
            "Avoid alcohol during & 48h after", "د درملنې پر مهال او تر ۴۸ ساعتونو وروسته الکول بند",
            "Weight-based official dosing", "د رسمي لارښود له مخې د وزن په اساس",
            "Consult OB guideline", "د ښځینه متخصص لارښود وګورئ",
            "Assess GI tolerance/neuropathy", "معده او د لاس/پښو بې حسۍ وڅارئ",
            "Strictly avoid alcohol", "له الکولو په کلکه ډډه وکړئ"
        ),
        dr(
            "vancomycin", DrugCategory.ANTIBIOTIC, "Vancomycin", "Vancocin",
            "Glycopeptide", "ګلایکوپپټایډ انټي بیوتیک",
            "Binds D-Ala-D-Ala cell wall", "د باکتریا د دیوال D-Ala-D-Ala برخې بندوي",
            "Severe MRSA infections, C. difficile (oral only)", "شدید MRSA انتانات او C. diff (یوازې د خولې له لارې)",
            "Prior severe hypersensitivity", "پخوانی سخت حساسیت",
            "Flushing ('Red Man') if infused too fast", "که ژر ورکړل شي پوستکی سورېږي (Red Man)",
            "Nephrotoxicity, ototoxicity", "د پښتورګو زیان او د اورېدو کمزوري",
            "Additive kidney risk with aminoglycosides/NSAIDs", "له امینوګلایکوسایډ او NSAID سره پښتورګو خطر زیاتېږي",
            "IV (slow!) / PO (C. diff only)", "ورو رګي (IV) یا د خولې له لارې (یوازې C. diff)",
            "Requires therapeutic trough/AUC monitoring!", "د وینې کچې (trough/AUC) رسمي څارنې ته اړتیا لري!",
            "Infuse slowly ≥60 min; check Cr", "لږ تر لږه ۶۰ دقیقو کې ورو ورکړئ؛ کریټینین وګورئ",
            "Specialist renal monitoring", "د متخصص لخوا د پښتورګو دقیق څار",
            "Use only for severe indications", "یوازې په شدیده اړتیا کې وکارول شي",
            "Check troughs, urine, hearing", "د درمل کچه، ادرار او اورېدل وڅارئ",
            "Report ringing ears or rash", "په غوږونو کې غږ یا داغ ژر خبر کړئ"
        ),
        dr(
            "aspirin", DrugCategory.CARDIO, "Aspirin (Low-Dose)", "Acetylsalicylic Acid",
            "Antiplatelet / NSAID", "د وینې لختې ضد (انټي پلیټلیټ)",
            "Irreversibly inhibits COX-1 (TXA2)", "د COX-1 په بندولو د وینې د لختې جوړېدل کموي",
            "Acute MI/STEMI, secondary CAD/stroke prevention", "د زړه عاجله سکته او د CAD/دماغي سکتې وقایه",
            "Active GI bleed, severe allergy, CHILDREN with viral fever (Reye!)", "د معدې وینه بهیدنه، سخت حساسیت او ماشومانو ویروسي تبه (Reye!)",
            "Dyspepsia, mild bruising", "معدې سوځېدنه او سپک شین داغونه",
            "GI bleed, hemorrhagic stroke", "د معدې وینه بهیدنه او دماغي وینه بهیدنه",
            "Bleeding risk with warfarin/NSAIDs/steroids", "له وارفارین، NSAID او سټیرایډ سره د وینې خطر زیاتوي",
            "PO (chewed in acute MI!)", "د خولې له لارې (د زړه سکته کې ژوول کېږي!)",
            "Verify indication via AHA/WHO.", "د AHA/WHO رسمي لارښود وګورئ.",
            "Watch GI bleeding signs", "د تور غایطه یا معدې درد نښې وڅارئ",
            "CONTRAINDICATED in viral fever (Reye!)", "په ویروسي تبه ماشومانو ته کلک منع (د Reye خطر!)",
            "Specialist OB advice only (low-dose preeclampsia)", "یوازې د ښځینه متخصص په مشوره (کم دوز پري ایکلمپسیا)",
            "Check allergy & bleed history", "حساسیت او د وینې بهیدنې سابقه وپوښتئ",
            "Take with food if chronic", "اوږدمهال استعمال کې له خوړو سره واخلئ"
        ),
        dr(
            "atorvastatin", DrugCategory.CARDIO, "Atorvastatin", "Lipitor",
            "HMG-CoA Reductase Inhibitor", "د غوړو کموونکی سټیټین",
            "Lowers hepatic cholesterol synthesis (LDL)", "په ځیګر کې د خراب کولیسټرول (LDL) جوړول کموي",
            "CAD, stroke prevention, diabetes risk reduction, dyslipidemia", "د زړه رګونو ناروغي، د سکتې مخنیوی او لوړ کولیسټرول",
            "Active liver disease, pregnancy", "فعاله د ځیګر ناروغي او حمل",
            "Mild muscle ache, GI upset", "د عضلو سپک درد او معدې نارامي",
            "Myopathy/rhabdomyolysis, elevated LFTs", "د عضلو شدید زیان او د ځیګر انزایمونو لوړېدل",
            "Caution with strong CYP3A4 inhibitors", "د قوي CYP3A4 بندوونکو درملو سره احتیاط",
            "PO daily", "هره ورځ د خولې له لارې",
            "Follow AHA/ESC intensity guidelines.", "د AHA/ESC رسمي شدت لارښود تعقیب کړئ.",
            "Check baseline lipids & LFTs", "لومړني غوړ او د ځیګر انزایمونه وګورئ",
            "Rare pediatric familial use", "په ماشومانو کې ډېر کم (یوازې ارثي لوړ غوړ)",
            "AVOID in pregnancy/breastfeeding", "په حمل او شیدو ورکولو کې ډډه ترې وکړئ",
            "Report dark urine/muscle pain", "تیاره ادرار یا سخت عضلاتي درد ژر خبر کړئ",
            "Adhere daily alongside diet", "له سالم رژیم سره هره ورځ پر وخت وخورئ"
        ),
        dr(
            "enalapril", DrugCategory.CARDIO, "Enalapril", "Vasotec",
            "ACE Inhibitor", "د فشار او زړه ACE بندوونکی",
            "Blocks Angiotensin II formation", "د انجیوټینسین II هورمون مخه نیسي او رګونه پراخوي",
            "Hypertension, heart failure, diabetic kidney protection", "د وینې لوړ فشار، د زړه ضعف او د شکري پښتورګو ساتنه",
            "PREGNANCY (teratogen!), bilateral RAS, prior angioedema", "حمل (جنین ته خطرناک!)، د پښتورګو رګ تنګښت او پخوانی پړسوب",
            "Dry persistent cough", "وچ دوامداره ټوخی",
            "Hyperkalemia, AKI, angioedema", "لوړ پوتاشیم، د پښتورګو زیان او د شونډو/ژبې پړسوب",
            "Caution with K+ supplements, NSAIDs", "له پوتاشیم او NSAID درملو سره احتیاط",
            "PO", "د خولې له لارې (PO)",
            "Titrate via AHA/WHO guidelines.", "دوز د AHA/WHO لارښود له مخې تنظیم کړئ.",
            "Monitor K+, Cr, BP after start", "پیل وروسته پوتاشیم، کریټینین او فشار وګورئ",
            "Specialist only", "یوازې د متخصص په لارښوونه",
            "STRICTLY CONTRAINDICATED in pregnancy", "په حمل کې په کلکه منع دی!",
            "Hold if dehydrated/AKI", "د اوبو کمښت یا AKI کې ودرول شي",
            "Stop immediately for lip/tongue swelling", "د شونډو یا ژبې پړسوب کې سمدستي بند کړئ"
        ),
        dr(
            "furosemide", DrugCategory.CARDIO, "Furosemide", "Lasix",
            "Loop Diuretic", "د اوبو ایستونکی ډایوریټیک (Loop)",
            "Blocks Na-K-2Cl in loop of Henle", "د پښتورګو په هنلي لوپ کې د مالګې او اوبو جذب بندوي",
            "Pulmonary edema, heart failure fluid overload, cirrhosis ascites", "په سږو کې اوبه، د زړه ضعف پړسوب او د بطن اوبه",
            "Anuria, severe hypokalemia/hypovolemia", "د ادرار نه راتګ، ډېر ټیټ پوتاشیم او کمې اوبه",
            "Frequent urination, cramps", "ډېر ادرار او د عضلو درد",
            "Severe hypokalemia, hypotension, ototoxicity", "ډېر ټیټ پوتاشیم، ټیټ فشار او غوږونو زیان",
            "Digoxin toxicity worsened by low K+", "ټیټ پوتاشیم د ډیجوکسین زهرجنیت زیاتوي",
            "PO / IV", "د خولې له لارې (PO) یا رګي (IV)",
            "Titrate to volume status per guideline.", "د بدن د اوبو حالت او لارښود له مخې تنظیم شي.",
            "Monitor daily weight, I/O, K+, Cr", "ورځنی وزن، ادرار، پوتاشیم او کریټینین وڅارئ",
            "Weight-based official", "د رسمي وزن لارښود له مخې",
            "Only when clearly indicated", "یوازې په څرګنده کلینیکي اړتیا کې",
            "Fall risk & orthostatic BP check", "د لوېدو خطر او په ولاړه فشار وګورئ",
            "Report dizziness or muscle cramps", "سرګرځي یا عضلاتي درد ژر خبر کړئ"
        ),
        dr(
            "insulin_regular", DrugCategory.DIABETES, "Regular Human Insulin", "Actrapid / Humulin R",
            "Short-Acting Insulin", "چټک انسولین",
            "Drives cellular glucose & K+ uptake", "شکر او پوتاشیم حجرو ته دننه کوي",
            "Type 1 DM, DKA, hospital hyperglycemia, GDM, severe hyperkalemia", "لومړۍ ډول شکر، DKA، لوړ شکر، حمل شکر او لوړ پوتاشیم",
            "Hypoglycemia (<70 mg/dL)", "ټیټ شکر (<70 mg/dL)",
            "Injection lipohypertrophy", "د ستنې ځای کې د غوړو غوټې",
            "Severe life-threatening hypoglycemia, low K+", "ژوند ګواښونکی ټیټ شکر او ټیټ پوتاشیم",
            "Beta-blockers mask sweating/tachycardia", "بیټا بلاکر درمل د ټیټ شکر نښې پټوي",
            "SC / IV (ICU DKA)", "تر پوستکي لاندې (SC) یا رګي (یوازې ICU/DKA)",
            "HIGH-ALERT drug! Double-check dose with second nurse.", "ډېر حساس درمل! دوز له دویم نرس سره دوه ځله چک کړئ.",
            "Strict glucose & K+ monitoring", "شکر او پوتاشیم په دقیق ډول وڅارئ",
            "Weight/sensitivity tailored", "د وزن او حساسیت له مخې رسمي تنظیم",
            "First-line safe drug in pregnancy", "د حمل شکر کې لومړۍ کرښه خوندي درمل",
            "Rotate sites; double-check units", "د ستنې ځای بدل کړئ؛ یونټ دوه ځله چک کړئ",
            "Recognize shakiness/sweats early", "د لړزې او خولې لومړنۍ نښې وپېژنئ"
        ),
        dr(
            "dexamethasone", DrugCategory.EMERGENCY, "Dexamethasone", "Decadron",
            "Long-Acting Corticosteroid", "د التهاب ضد اوږدمهال سټیرایډ",
            "Suppresses NF-kB cytokines and cerebral/airway edema", "د التهاب سایټوکینونه او د مغز یا هوا لارې پړسوب کموي",
            "Severe COVID-19 oxygen-requiring, croup, bacterial meningitis adjunct, cerebral edema", "شدید COVID-19، کروپ، منینجایټس او دماغي پړسوب",
            "Systemic fungal infection (relative); caution in uncontrolled DM/TB", "سیستمیک فنګل انتان؛ غیر کنټرول شکر او TB کې احتیاط",
            "Hyperglycemia, insomnia, fluid retention", "لوړ شکر، بې خوبي او د اوبو ساتنه",
            "GI ulcer, immunosuppression, adrenal suppression", "د معدې زخم، کمزوری معافیت او د اډرینال ضعف",
            "NSAIDs increase ulcer risk; alters insulin needs", "له NSAID سره د زخم خطر زیاتېږي؛ د انسولین اړتیا بدلوي",
            "PO / IV / IM", "د خولې (PO)، رګي (IV) یا عضلاتي (IM)",
            "No invented doses — follow WHO/NICE indication protocol.", "دوز مه اټکل کوئ — د WHO/NICE رسمي پروټوکول تعقیب کړئ.",
            "Monitor blood glucose & BP", "د وینې شکر او فشار وڅارئ",
            "Weight-based official pediatric chart", "د رسمي ماشومانو وزن جدول له مخې",
            "Specialist OB review (fetal lung maturity)", "د متخصص نظر (د جنین سږو پخوالي لپاره)",
            "Never stop abruptly after long use", "د اوږد استعمال وروسته ناڅاپه مه بندوئ",
            "Take with food; report black stools or fever", "له خوړو سره واخلئ؛ تور غایطه یا تبه خبر کړئ"
        ),
        dr(
            "ondansetron", DrugCategory.GI, "Ondansetron", "Zofran",
            "5-HT3 Receptor Antagonist", "د زړه بدوالي او کانګو ضد (5-HT3)",
            "Blocks vagal and CTZ serotonin 5-HT3 receptors", "په معده او مغز کې د سیروټونین 5-HT3 آخذه بندوي",
            "Nausea/vomiting (post-op, chemo, gastroenteritis severe dehydration)", "د عملیات، کیمو او شدید اسهال کانګې",
            "Long QT syndrome, severe hypersensitivity", "د QT اوږدوالی او سخت حساسیت",
            "Headache, constipation, dizziness", "سر درد، قبضیت او سرګرځي",
            "QT prolongation / torsades (rare)", "د زړه QT اوږدوالی (کم پېښېږي)",
            "Caution with other QT-prolonging drugs", "له نورو QT اوږدوونکو درملو سره احتیاط",
            "PO / ODT / IV", "د خولې (PO/ODT) یا رګي (IV)",
            "Verify age/weight protocol via WHO/BNF.", "د عمر او وزن له مخې WHO/BNF لارښود وګورئ.",
            "Check baseline electrolytes/QT if cardiac risk", "د زړه خطر کې الکترولیتونه او ECG وګورئ",
            "Pediatric weight-based official", "د رسمي ماشومانو وزن جدول له مخې",
            "Discuss benefit/risk with OB physician", "له ښځینه ډاکټر سره ګټه او خطر و ارزوئ",
            "Monitor hydration & bowel regularity", "د اوبو توازن او کولمې وڅارئ",
            "Seek help for fainting or palpitations", "بې هوښۍ یا د زړه ټکان کې ډاکټر ته لاړ شئ"
        ),
        dr(
            "magnesium_sulfate", DrugCategory.EMERGENCY, "Magnesium Sulfate", "MgSO4",
            "Electrolyte / Anticonvulsant", "د اکلمپسیا ضد مګنیزیم (الکترولیت)",
            "Stabilizes neuronal/vascular membrane; blocks NMDA", "عصبي او رګي پرده اراموي او NMDA آخذه بندوي",
            "ECLAMPSIA / severe preeclampsia seizure prevention, torsades de pointes, severe asthma", "اکلمپسیا/پري ایکلمپسیا تشنج مخنیوی، ټورساډز او شدیده استما",
            "Myasthenia gravis, heart block, anuric renal failure (extreme caution)", "مایستینیا ګراویس، د زړه بلاک او د پښتورګو بشپړ بندښت",
            "Warm flushing, nausea, mild drowsiness", "تودوالی، زړه بدوالی او سپک خوب",
            "Loss of reflexes, respiratory depression, arrest!", "د رفلکس ورکېدل، د ساه بندېدل او د زړه درېدل!",
            "Potentiates neuromuscular blockers & CCBs", "د عضلو اراموونکو او CCB اغېز زیاتوي",
            "IV / IM (monitored protocol!)", "رګي (IV) یا عضلاتي (IM) — تر سختې څارنې لاندې!",
            "HIGH-ALERT! Strict WHO eclampsia protocol & calcium gluconate ready!", "ډېر حساس! د WHO اکلمپسیا پروټوکول او کلسیم ګلوکونیټ باید تیار وي!",
            "Monitor RR, DTR reflexes, urine output hourly", "هر ساعت تنفس، د زنګون رفلکس او ادرار وڅارئ",
            "Specialist PICU/neonatal only", "یوازې د PICU متخصص تر څارنې لاندې",
            "WHO drug of choice for eclampsia!", "د اکلمپسیا لپاره د WHO غوره درمل!",
            "Keep IV calcium gluconate antidote at bedside!", "د ناروغ تر څنګ رګي کلسیم ګلوکونیټ (تریاق) تیار وساتئ!",
            "Report weakness, slurred speech, slow breathing", "کمزوري، درنې خبرې او ورو ساه سمدستي خبر کړئ"
        ),
        dr(
            "vitamin_a", DrugCategory.VACCINE, "Vitamin A (Retinol)", "Vitamin A Capsules",
            "Fat-Soluble Vitamin", "په غوړو کې حل کېدونکی ویټامین A",
            "Supports retinal vision, mucosal & immune integrity", "د سترګو لید، مخاطي پوړ او معافیت پیاوړی کوي",
            "Measles child care, xerophthalmia, deficiency prevention", "د شري درملنه، د سترګو وچوالی او د کمښت وقایه",
            "EXCESS chronic dose / pregnancy high-dose (teratogen!)", "ډېر زیات دوز او په حمل کې لوړ دوز (جنین ته خطرناک!)",
            "Mild transient headache", "لنډمهاله سپک سر درد",
            "Teratogenicity, liver toxicity if overdosed", "په زیات دوز کې جنین او ځیګر ته زیان رسوي",
            "Do not duplicate mega-dose supplements", "دوه ځله لوړ دوز مکملونه مه ورکوئ",
            "PO", "د خولې له لارې (PO)",
            "WHO age-specific capsules strictly — NEVER exceed!", "د WHO د عمر کپسول جدول تعقیب کړئ — هیڅکله مه زیاتوئ!",
            "Give measles WHO schedule", "شري کې د WHO جدول له مخې ورکول کېږي",
            "Exact WHO pediatric dose chart", "د ماشومانو دقیق رسمي جدول",
            "Avoid high-dose retinol in pregnancy", "حمل کې له لوړ دوز ویټامین A ډډه وکړئ",
            "Document capsule dose & date", "د کپسول مقدار او نېټه ولیکئ",
            "Eat leafy greens, carrots, liver", "شنه سابه، ګازرې او ځیګر وخورئ"
        )
    )

    val extraNursing: List<NursingSkillEntry> = listOf(
        ns(
            "bls_cpr", true, "Adult BLS / CPR Overview", "د زړه او سږو بیړنۍ احیا (CPR)",
            "Immediate life-saving chest compressions + rescue breathing for cardiac arrest.", "د زړه درېدو پر مهال د ژوند ژغورنې لپاره فوري د سینې فشار او ساه ورکول.",
            "Sustain brain/coronary blood flow until defibrillation/ROSC.", "مغز او زړه ته د وینې جریان ساتل تر څو AED راشي یا زړه بېرته پیل شي.",
            "AED, barrier mask, gloves, firm surface.", "د AED ماشین، د تنفس ماسک، دستکشې او کلکه سطحه.",
            "Confirm unresponsiveness & NO normal breathing.", "بې هوښي او د عادي تنفس نه شتون تایید کړئ.",
            "Clear scene safety, call emergency help.", "د ځای خوندیتوب وګورئ او عاجل مرستې ته غږ وکړئ.",
            listOf(
                BiText("Check scene safety & responsiveness.", "د ځای خوندیتوب او د ناروغ هوښیاري وګورئ."),
                BiText("Call emergency team & request AED immediately.", "بیړنی ټیم او AED ژر تر ژره وغواړئ."),
                BiText("Feel carotid pulse ≤10 seconds; look for breathing.", "تر ۱۰ ثانیو د غاړې نبض او ساه وګورئ."),
                BiText("Start hard fast compressions (center of chest, 100–120/min, 5–6 cm).", "سینه کې کلک او چټک فشار پیل کړئ (۱۰۰–۱۲۰/دقیقه، ۵–۶ سانتي متره)."),
                BiText("Allow full recoil; minimize pauses; apply AED pads early.", "سینه پوره پرېږدئ چې راپورته شي او ژر AED ولګوئ.")
            ),
            "Never stop compressions >10s; follow AHA certified training.", "فشار له ۱۰ ثانیو ډېر مه بندوئ؛ د AHA تصدیق شوې روزنه تعقیب کړئ.",
            "Shallow/slow compressions, leaning on chest.", "سست یا کم ژور فشار او پر سینه وزن اچول.",
            "Rib fractures (acceptable over death).", "د پښتیو ماتېدل (د مرګ په نسبت د منلو وړ خطر).",
            "Rotate compressors every 2 minutes.", "هر دوه دقیقې فشار ورکوونکی بدل کړئ.",
            "Record arrest time, AED shocks, meds.", "د زړه درېدو وخت، AED شاکونه او درمل ولیکئ.",
            "What is target adult CPR compression rate?", "په لویانو کې د CPR مناسب فشار سرعت څو دی؟",
            "100–120 compressions per minute.", "په دقیقه کې ۱۰۰ تر ۱۲۰ فشارونه."
        ),
        ns(
            "ecg_leads", false, "12-Lead ECG Placement", "د ECG لیډونو سم لګول",
            "Non-invasive standardized recording of cardiac electrical vectors.", "د زړه د برقي څپو معیاري او بې درده ثبتول.",
            "Detect MI, arrhythmias, ischemia, hypertrophy.", "د زړه سکته، بې نظمي، کم ویني او لویوالی تشخیصوي.",
            "ECG machine, 10 electrodes, alcohol wipes, paper.", "د ECG ماشین، ۱۰ الیکټروډونه، الکولي دستمال او کاغذ.",
            "Explain painless test, ensure privacy & relaxed supine pose.", "ناروغ ته ډاډ ورکړئ چې بې درده ده؛ پرده وساتئ او ستوني ملاست یې کړئ.",
            "Hand hygiene, gloves, inspect cable integrity.", "لاسونه ومینځئ، دستکشې واغوندئ او کیبلونه وګورئ.",
            listOf(
                BiText("Prepare clean dry chest skin (shave only if heavy hair).", "د سینې پوستکی پاک او وچ کړئ (که ډېر ویښته وي و یې خریئ)."),
                BiText("Place limb leads RA, LA, RL, LL away from bone.", "د لاس او پښو لیډونه (RA, LA, RL, LL) ولګوئ."),
                BiText("V1/V2: 4th ICS right/left sternal border.", "V1 او V2 په څلورم پښتۍ تشه د سینې هډوکي دواړو غاړو ته."),
                BiText("V4: 5th ICS mid-clavicular line; V3 halfway V2–V4.", "V4 پنځمه تشه منځنی کلاویکل؛ V3 د V2 او V4 منځ کې."),
                BiText("V5 anterior axillary, V6 mid-axillary at V4 level.", "V5 او V6 د V4 پر افقي کرښه تخرګ لور ته."),
                BiText("Ask patient to lie still; print & label with name/time/BP.", "ناروغ ثابت وي؛ پر کاغذ نوم، وخت او فشار ولیکئ.")
            ),
            "Check lead reversal if inverted P/QRS in Lead I.", "که لیډ I کې څپې سرچپه وې، د تارونو ځای وګورئ.",
            "Swapping RA/LA or placing V1/V2 too high.", "د RA/LA بدلول یا د V1/V2 ډېر پورته لګول.",
            "Misdiagnosis if wrong placement.", "غلط ځای لګول د غلط تشخیص سبب کېږي.",
            "Compare with prior ECG; flag STEMI immediately!", "له پخواني ECG سره یې پرتله کړئ؛ STEMI سمدستي خبر کړئ!",
            "Date, time, chest pain status, interpreter.", "نېټه، وخت، د سینې درد حالت او د ډاکټر یادونه.",
            "Where is lead V4 placed?", "د ECG ليډ V4 چیرته لګول کېږي؟",
            "5th intercostal space, left mid-clavicular line.", "پنځمه پښتۍ تشه، د کیڼ کلاویکل منځنۍ کرښه."
        ),
        ns(
            "sterile_gloving", true, "Open Sterile Gloving", "تعقیم دستکشې اغوستل",
            "Aseptic method keeping outer glove surface sterile for invasive procedures.", "داسې تعقیم طریقه چې د دستکشې بهرنۍ برخه پاکه ساتي.",
            "Prevent surgical/catheter-associated infections.", "د جراحي او کتیتر اړوند انتاناتو مخنیوی کوي.",
            "Sterile glove packet (correct size), clean dry table.", "د مناسبې اندازې تعقیم دستکشې او پاک وچ مېز.",
            "Explain procedure briefly.", "ناروغ ته لنډ معلومات ورکړئ.",
            "Surgical hand scrub/wash, dry thoroughly, remove rings.", "لاسونه جراحي ومینځئ، ښه یې وچ کړئ او ګوتمۍ وباسئ.",
            listOf(
                BiText("Open outer wrapper away from body without touching inner pack.", "بهرنی پاکټ خلاص کړئ بې له دې چې داخلي برخه لمس کړئ."),
                BiText("Open inner flaps by touching ONLY outer 1-inch margin.", "داخلي پوښ یوازې له بهرنیو څنډو خلاص کړئ."),
                BiText("Pick dominant glove by folded inner cuff with non-dominant hand.", "لومړۍ دستکشه له داخلي تاو شوې څنډې پورته کړئ."),
                BiText("Insert dominant hand carefully without touching outside.", "اصلي لاس دننه کړئ بې له بهرني لمس څخه."),
                BiText("Slide gloved fingers under second glove's outer cuff & don.", "په دستکش لرونکي لاس دویمه دستکشه له بهرني کڅ لاندې ونیسئ."),
                BiText("Keep gloved hands above waist and inside sterile field.", "تعقیم لاسونه تل له ملا پورته وساتئ.")
            ),
            "Drop and restart immediately if ANY accidental touch occurs!", "که هر ډول ناپاک لمس وشو، سمدستي یې بدل کړئ!",
            "Touching sterile exterior with bare skin.", "د تعقیم بهرنۍ برخې لمس کول په لوڅ لاس.",
            "Surgical site / line infection.", "د عملیات یا رګي لاین انتان.",
            "Zero compromise on sterility.", "په تعقیم کې هیڅ نرمښت نشته.",
            "Record aseptic technique compliance.", "د تعقیم طریقې تطبیق ثبت کړئ.",
            "What makes a sterile glove contaminated?", "څه شی یوه تعقیم دستکشه ککړوي؟",
            "Touching anything non-sterile or dropping hands below waist.", "هر غیر تعقیم شي ته لاس وروړل یا لاسونه له ملا ښکته کول."
        ),
        ns(
            "ng_tube", true, "Nasogastric (NG) Tube Overview", "د پوزې-معدې نل (NG Tube)",
            "Insertion of tube via nostril into stomach for decompression or feeding.", "له پوزې څخه معدې ته د نل تېرول د تشولو یا تغذیې لپاره.",
            "Relieve bowel obstruction or give enteral nutrition/meds.", "د کولمو بندښت کمول یا خواړه او درمل ورکول.",
            "NG tube, water-soluble lube, tape, pH strips, syringe, gloves.", "NG نل، غوړوونکی جیل، ټیپ، pH کاغذ، سرنج او دستکشې.",
            "Upright high-Fowler position, check nostril patency, agree stop-signal.", "ناروغ ناست وي، پوزه وګورئ او د درولو اشاره وټاکئ.",
            "Supervised skill! Hand hygiene, PPE.", "دا مهارت تر څارنې لاندې دی! لاس مینځل او PPE.",
            listOf(
                BiText("Measure NEX: Nose → Earlobe → Xiphoid + mark length.", "اندازه واخلئ: پوزه → د غوږ نرمه برخه → د سینې هډوکی."),
                BiText("Lubricate tip generously; curve smoothly along floor of nose.", "څوکه ښه غوړه کړئ او د پوزې لاندېنۍ لارې ته یې ورو تېره کړئ."),
                BiText("When in pharynx, tilt chin down & ask patient to sip/swallow.", "ستوني کې زنه ښکته کړئ او ناروغ اوبه تېرې کړي."),
                BiText("Stop immediately for severe coughing, cyanosis, or gasping!", "د سخت ټوخي یا نیلي کېدو پر مهال سمدستي ودروئ!"),
                BiText("Confirm placement via gastric pH (<5.5) and/or X-ray per policy!", "موقعیت د معدې pH (<۵.۵) او/یا اکسرې سره تایید کړئ!"),
                BiText("Secure cleanly to nose without skin pressure necrosis.", "په ارامه پوزې پورې ټیپ کړئ چې پوستکی ژوبل نشي.")
            ),
            "NEVER use air-auscultation alone to confirm feeding tube placement!", "د تغذیې نل تایید لپاره یوازې په هوا غږ هیڅکله تکیه مه کوئ!",
            "Coiling in airway/lung, skipping X-ray before feeds.", "سږو ته تلل او له خوړو مخکې اکسرې نه کول.",
            "FATAL aspiration pneumonia, nasal necrosis.", "خطرناکه سینه بغل او د پوزې پوستکي زیان.",
            "Verify placement BEFORE every feed/med.", "له هر ځل خوړو یا درملو مخکې ځای بیا تایید کړئ.",
            "Size, depth mark, confirm method, aspirate.", "اندازه، ژوروالی، د تایید طریقه او مایع ولیکئ.",
            "How is NG placement reliably confirmed?", "د NG نل سم ځای څنګه په باوري ډول تاییدېږي؟",
            "Gastric aspirate pH and/or chest X-ray (NOT sound alone).", "د معدې مایع pH او یا د سینې اکسرې (نه یوازې غږ)."
        ),
        ns(
            "foley_catheter", true, "Indwelling Urinary Catheter Overview", "د ادرار نل (فولي کتیتر)",
            "Sterile insertion of Foley catheter into bladder for drainage/monitoring.", "مثانې ته د ادرار ویستلو او څارنې لپاره تعقیم نل تېرول.",
            "Acute urinary retention, critical hourly urine output, surgery.", "د ادرار بندښت، هر ساعت څارنه او جراحي عملیات.",
            "Sterile catheter kit, antiseptic, sterile lube, balloon water, bag.", "تعقیم کتیتر بکس، ضد عفوني محلول، جیل، اوبه او کڅوړه.",
            "Privacy, supine/frog-leg position, explain gently.", "پرده وساتئ، مناسب موقعیت ورکړئ او په ارامه یې وپوهوئ.",
            "Strict sterile technique; supervisor present.", "سخت تعقیم او د استاد/څارونکي شتون.",
            listOf(
                BiText("Open sterile kit & don sterile gloves.", "تعقیم بکس خلاص کړئ او تعقیم دستکشې واغوندئ."),
                BiText("Clean urethral meatus systematically with antiseptic.", "د ادرار خوله په ضد عفوني محلول پاکه کړئ."),
                BiText("Insert lubricated catheter gently until urine returns.", "غوړ شوی کتیتر ورو دننه کړئ تر ادرار راتلو پورې."),
                BiText("Advance slightly further BEFORE inflating balloon with sterile water.", "له ادرار وروسته لږ مخکې یې کړئ بیا بالون پړسوئ."),
                BiText("Gently tug to seat; connect closed bag BELOW bladder level.", "تړلې کڅوړه تل له مثانې ښکته وځړوئ.")
            ),
            "NEVER inflate balloon in urethra (causes severe tear/bleeding!).", "په مجرا کې هیڅکله بالون مه پړسوئ (سخته وینه بهیدنه کوي!).",
            "Breaking sterility, elevating bag above bladder (reflux!).", "تعقیم ماتول او کڅوړه له مثانې پورته پورته کول.",
            "CAUTI (bladder infection!), urethral trauma.", "د مثانې انتان (CAUTI) او د مجرا ژوبل کېدل.",
            "Remove catheter AS SOON AS no longer clinically indicated!", "چې څومره ژر اړتیا ختمه شي، کتیتر لرې کړئ!",
            "Size, balloon mL, urine color/volume, time.", "اندازه، د بالون اوبه، د ادرار رنګ/مقدار او وخت.",
            "Where must the urinary drainage bag always hang?", "د ادرار کڅوړه باید تل چیرته ځوړنده وي؟",
            "Below the level of the bladder (never on the floor).", "د مثانې له کچې ښکته (نه پر ځمکه)."
        ),
        ns(
            "blood_transfusion", true, "Blood Transfusion Safety Protocol", "د وینې انتقال خوندیتوب پروټوکول",
            "Strict two-person verified administration of blood products.", "د دوو تنو متخصصینو تر تایید وروسته د وینې ورکول.",
            "Treat severe anemia, shock, hemorrhage, thrombocytopenia.", "شدیده کم‌خوني، شاک، وینه بهیدنه او ټیټ پلاټلیټ درملنه.",
            "Blood product, Y-tubing filter, normal saline, vitals gear.", "د وینې کڅوړه، فلټر لرونکی پایپ، نارمل سلین او حیاتي نښو وسایل.",
            "Confirm signed consent, patent IV, baseline vitals.", "امضا شوې اجازه، خلاص IV رګ او لومړنۍ حیاتي نښې تایید کړئ.",
            "TWO licensed staff independently verify patient ID & blood bag!", "دوه مجاز کارکوونکي باید جلا جلا د ناروغ نوم او وینه وڅېړي!",
            listOf(
                BiText("TWO-person bedside check: name, DOB, MRN, ABO/Rh, unit #, expiry.", "دوه کسه دقیق نوم، تاریخ، ګروپ (ABO/Rh)، نمبر او نېټه تایید کړي."),
                BiText("Use ONLY 0.9% Normal Saline to prime tubing (NO dextrose/RL!).", "یوازې ۰.۹٪ نارمل سلین وکاروئ (نه ډیکسټروز/RL!)."),
                BiText("Start SLOWLY first 15 minutes; STAY at bedside watching closely!", "لومړۍ ۱۵ دقیقې ورو پیل کړئ او د ناروغ تر څنګ پاتې شئ!"),
                BiText("Recheck vitals at 15 min, then q30–60m until finished ≤4 hrs.", "په ۱۵ دقیقو او بیا هر ۳۰–۶۰ دقیقو کې حیاتي نښې وګورئ (≤۴ ساعته)."),
                BiText("STOP immediately for fever, chills, flank pain, hives, or dyspnea!", "د تبې، لړزې، ملا درد، داغ یا ساه لنډۍ پر مهال سمدستي بند کړئ!")
            ),
            "Wrong ABO transfusion can be FATAL within minutes!", "غلط ABO ګروپ ورکول په څو دقیقو کې مرګونی تمامېږي!",
            "Starting without two-person check or using dextrose line.", "بې له دوه-کسي چک پیلول یا ډیکسټروز لاین کارول.",
            "Acute hemolytic reaction, TACO, TRALI, sepsis.", "همولیټیک غبرګون، سږو ډکېدل (TACO/TRALI) او سیپسیس.",
            "Keep saline bag ready; notify physician & lab immediately on reaction.", "سلین تیار وساتئ؛ غبرګون کې ډاکټر او بلډ بنک سمدستي خبر کړئ.",
            "Unit #, start/stop times, vitals, reactions.", "د کڅوړې نمبر، د پیل/پای وخت، حیاتي نښې او غبرګون ولیکئ.",
            "Which IV fluid is safe to run with blood products?", "له وینې سره یوازې کوم رګي مایع خوندي دی؟",
            "0.9% Normal Saline ONLY.", "یوازې ۰.۹٪ نارمل سلین."
        ),
        ns(
            "nebulization", false, "Nebulizer Inhalation Therapy", "نیبولایزر (بخار درملنه)",
            "Delivers aerosolized bronchodilator droplets directly into lower airways.", "د درملو بخار مستقیماً د سږو لاندېنۍ هوا لارو ته رسوي.",
            "Acute asthma, COPD flare, croup relief.", "د استما حمله، د COPD شدیدېدل او کروپ درملنه.",
            "Compressor, mask/mouthpiece, tubing, ordered med + saline.", "کمپریسر، ماسک، پایپ، ټاکل شوي درمل او سلین.",
            "Upright sitting position (best lung expansion!).", "ناروغ سیده کېنوئ تر څو سږي ښه خلاص شي!",
            "Hand hygiene, verify right patient/right drug/dose.", "لاس مینځل، سم ناروغ، سم درمل او سم دوز چک کړئ.",
            listOf(
                BiText("Place ordered medication cleanly into nebulizer cup.", "ټاکل شوي درمل په پاک ډول په کپ کې واچوئ."),
                BiText("Attach tubing to compressor; ensure steady fine mist.", "پایپ کمپریسر ته وصل کړئ او نری بخار وګورئ."),
                BiText("Position patient upright; coach slow calm deep breaths.", "ناروغ سیده کښېني او ارامه ژوره ساه واخلي."),
                BiText("Continue 5–10 min until mist stops / cup empties.", "۵ تر ۱۰ دقیقې دوام ورکړئ تر څو کپ خالي شي."),
                BiText("Reassess SpO2, RR, HR, wheezing; rinse mouth after steroids.", "SpO2، ساه او نبض بیا وګورئ؛ له سټیرایډ وروسته خوله ومینځئ.")
            ),
            "Monitor tachycardia/tremor; note TB/airborne risk if coughing!", "چټک نبض او لړزه وڅارئ؛ ټوخي کې د TB هوا خطر په پام کې ونیسئ!",
            "Giving nebulizer lying flat or without reassessing SpO2.", "په ملاست حالت ورکول یا وروسته اکسیجن نه کتل.",
            "Tachycardia, mild tremor, cross-infection if unclean.", "چټک ضربان، لړزه او د ناپاک ماسک له امله انتان.",
            "Clean & dry mask/cup per patient to prevent bacterial growth.", "ماسک او کپ د هر ناروغ وروسته پاک او وچ کړئ.",
            "Drug, pre/post SpO2 & breath sounds, tolerance.", "درمل، د مخکې/وروسته اکسیجن او د ساه غږونه ثبت کړئ.",
            "What posture maximizes nebulizer effectiveness?", "نیبولایزر په کوم حالت کې ډېر مؤثر دی؟",
            "Upright sitting (High-Fowler) position.", "سیده ناست حالت (High-Fowler)."
        )
    )

    val extraLabs: List<LabTestEntry> = listOf(
        lb(
            "coag_ptinr", LabGroup.HEMATOLOGY, "PT / INR & aPTT", "د وینې پرنډېدو ټېسټ (PT/INR او aPTT)", "Coagulation Panel",
            "Assess extrinsic & intrinsic clotting pathways and anticoagulant therapy.", "د وینې لخته کېدو خارجي او داخلي لارې او د درملو اغېز ارزوي.",
            "Light-blue citrate tube (fill EXACTLY to line!).", "آبي رنګ سیټریټ ټیوب (دقیق تر کرښې پورې ډک شي!).",
            "Avoid traumatic draw or underfilled tube.", "له سختې وینې اخیستو یا کم ډک ټیوب ډډه وکړئ.",
            "Gentle invert 3–4×.", "ټیوب ۳ تر ۴ ځله ورو سرچپه کړئ.",
            "Automated clot detection.", "اتوماتیک کلټ کشف کونکی.",
            "PT: 11–13.5 s • INR: 0.8–1.2 (2–3 on warfarin) • aPTT: 25–35 s",
            "High INR = bleeding risk; high aPTT = heparin/hemophilia.", "لوړ INR = د وینې بهیدنې خطر؛ لوړ aPTT = هیپارین یا هموفیلیا.",
            "Essential in liver failure, DIC, bleeding, anticoagulant monitoring.", "د ځیګر ضعف، DIC، وینه بهیدنه او وارفارین څارنه کې اړین دی."
        ),
        lb(
            "abg_panel", LabGroup.BIOCHEMISTRY, "Arterial Blood Gas (ABG)", "د شريان وینې ګازونه (ABG)", "ABG Panel",
            "Direct measure of pH, oxygenation (PaO2), ventilation (PaCO2), and HCO3.", "د وینې pH، اکسیجن (PaO2)، کاربن ډای اکسایډ (PaCO2) او HCO3 اندازه کوي.",
            "Heparinized arterial syringe (keep iced/prompt).", "هیپارین لرونکی شریاني سرنج (ژر یا په یخ کې لېږل).",
            "Perform Allen test before radial draw.", "له راډیل اخیستو مخکې Allen ټېسټ وکړئ.",
            "Trained provider draw; expel air bubbles immediately!", "یوازې روزل شوی کس یې اخلي؛ هوا پوکڼۍ سمدستي وباسئ!",
            "Blood gas analyzer.", "د وینې ګازونو ماشین.",
            "pH: 7.35–7.45 • PaCO2: 35–45 • PaO2: 80–100 mmHg • HCO3: 22–26 mEq/L",
            "pH <7.35 acidemia; >7.45 alkalemia. Compare PaCO2 & HCO3.", "pH <۷.۳۵ اسیدیمیا او >۷.۴۵ الکلیمیا ده؛ له PaCO2 او HCO3 سره یې پرتله کړئ.",
            "Gold standard for respiratory failure, DKA, sepsis shock.", "د تنفسي ناکامۍ، DKA او سیپټیک شاک طلایي معیار دی."
        ),
        lb(
            "cardiac_troponin", LabGroup.BIOCHEMISTRY, "High-Sensitivity Troponin & BNP", "د زړه بایومارکرونه (Troponin او BNP)", "Cardiac Biomarkers",
            "Detect acute myocardial injury (troponin) and ventricular stretch/HF (BNP).", "د زړه عضلې زیان (Troponin) او د زړه ضعف (BNP) معلوموي.",
            "Serum / heparin plasma.", "سیرم یا هیپارین پلازما.",
            "None.", "ځانګړی چمتووالی نشته.",
            "Serial draws (0h & 1–3h) for troponin rise/fall!", "د ټروپونین لوړېدل/ټیټېدل لیدو لپاره پرله پسې وینه (0h او 1–3h)!",
            "Immunoassay.", "ایمیونواسي طریقه.",
            "hs-Troponin: assay-specific <99th percentile • BNP <100 pg/mL",
            "Rising/falling troponin = acute MI; normal BNP makes acute HF unlikely.", "د ټروپونین لوړېدل = عاجله د زړه سکته؛ عادي BNP عاجل ضعف لرې کوي.",
            "Cornerstone chest pain & dyspnea triage.", "د سینې درد او ساه لنډۍ په تشخیص کې بنسټیز رول لري."
        ),
        lb(
            "dengue_ns1", LabGroup.MICROBIOLOGY, "Dengue NS1, IgM & IgG", "د ډینګي ټېسټونه (NS1، IgM، IgG)", "Dengue Serology",
            "Rapid stage-specific dengue confirmation.", "د ناروغۍ د ورځو له مخې د ډینګي چټک تایید.",
            "Serum / whole blood.", "سیرم یا بشپړه وینه.",
            "Note exact DAY of illness onset!", "د تبې د پیل دقیق ورځ باید ولیکل شي!",
            "Routine venipuncture.", "عادي رګي وینه اخیستل.",
            "Rapid immunochromatography / ELISA.", "چټک ټېسټ یا ELISA.",
            "Negative = no antigen/antibody detected",
            "Day 1–5: NS1 / PCR positive. After Day 5: IgM rises. Secondary: early IgG.", "ورځ ۱–۵: NS1/PCR مثبت. له ۵مې ورځې وروسته IgM لوړېږي. دویم ځل: ژر IgG.",
            "Always interpret alongside CBC hematocrit & platelets!", "تل د CBC هماټوکریټ او پلاټلیټ سره یوځای تعبیر کړئ!"
        ),
        lb(
            "blood_culture", LabGroup.MICROBIOLOGY, "Blood Cultures (×2 Sets)", "د وینې کلچر (۲ جوړې)", "Bacteremia Culture",
            "Identify bloodstream bacteria/fungi and guide targeted antibiotics.", "په وینه کې باکتریا/فنجي پیدا کوي او دقیق انټي بیوتیک ټاکي.",
            "Aerobic + anaerobic culture bottles.", "هوا لرونکې او بې هوا کلچر بوتلونه.",
            "Draw BEFORE first antibiotic dose (without delaying urgent care!).", "له لومړي انټي بیوتیک مخکې یې واخلئ (بې عاجل ځنډ څخه!).",
            "Strict 2% chlorhexidine skin prep, let dry, two separate sites.", "دوه جلا ځایونه په کلورهیکسیډین پاک او وچ کړئ.",
            "Automated incubation + Gram + susceptibility.", "اتوماتیک انکیوبیشن، ګرام رنګول او مقاومت ټېسټ.",
            "No growth after 5 days",
            "True pathogen vs skin contaminant (single coag-neg staph).", "د ریښتیني میکروب او د پوستکي ککړتیا تر منځ توپیر مهم دی.",
            "Life-saving sepsis & endocarditis diagnostic.", "د سیپسیس او زړه پردو انتان کې ژوند ژغورونکی معاینه ده."
        ),
        lb(
            "iron_ferritin", LabGroup.HEMATOLOGY, "Serum Ferritin, Iron & TIBC", "د اوسپنې معاینات (Ferritin او TIBC)", "Iron Studies",
            "Differentiate iron-deficiency anemia from thalassemia or chronic disease.", "د اوسپنې کمښت کم‌خوني له تلاسیمیا یا اوږدمهال ناروغۍ بېلوي.",
            "Serum.", "سیرم.",
            "Morning draw preferred.", "سهار وختي وینه اخیستل غوره دي.",
            "Routine venipuncture.", "عادي رګي وینه اخیستل.",
            "Immunoassay / colorimetric.", "ایمیونواسي یا رنګ‌سنجۍ طریقه.",
            "Ferritin: M 30–400 • F 15–150 ng/mL (lab-dependent)",
            "LOW ferritin = iron deficiency! Normal/high in thalassemia trait!", "ټیټ فیریټین = د اوسپنې کمښت! تلاسیمیا کې عادي یا لوړ وي!",
            "Prevents dangerous unnecessary iron in thalassemia.", "په تلاسیمیا کې د بې ځایه خطرناک اوسپنې ورکولو مخه نیسي."
        ),
        lb(
            "csf_analysis", LabGroup.MICROBIOLOGY, "CSF Analysis (Lumbar Puncture)", "د ملا مایع معاینه (CSF)", "Cerebrospinal Fluid",
            "Diagnose meningitis, subarachnoid hemorrhage, GBS, or encephalitis.", "د منینجایټس، دماغي وینې بهیدنې، GBS او دماغي التهاب تشخیص.",
            "Sterile numbered tubes (1–4) via physician LP.", "تعقیم شمېرل شوي ټیوبونه (۱–۴) د ډاکټر لخوا.",
            "Check raised ICP / coagulopathy before LP.", "له LP مخکې د دماغي فشار یا وینې پرنډېدو ستونزه وګورئ.",
            "Strict sterile physician procedure.", "سخت تعقیم او د متخصص ډاکټر لخوا اجرا.",
            "Cell count, protein, glucose, Gram, culture, PCR.", "حجرې، پروټین، شکر، ګرام رنګ، کلچر او PCR.",
            "WBC: 0–5 cells/µL • Protein: 15–45 mg/dL • Glucose: ~60% serum",
            "Bacterial: high PMNs/protein, LOW glucose. Viral: lymphocytes, normal glucose.", "باکتریایي: لوړ PMN/پروټین، ټیټ شکر. ویروسي: لنفوسایټ، عادي شکر.",
            "Critical emergency CNS diagnostic.", "د مغزو او نخاع د بیړنیو ناروغیو مهم معاینه ده."
        )
    )

    private fun o(
        id: String, sys: String, en: String, ps: String, sci: String, vis: String,
        loc: String, locPs: String, ext: String, extPs: String, intl: String, intlPs: String,
        fn: String, fnPs: String, bld: String, bldPs: String, nrv: String, nrvPs: String,
        rel: String, relPs: String, dis: String, disPs: String, imp: String, impPs: String
    ) = OrganEntry(
        id, sys, BiText(en, ps), sci, vis,
        BiText(loc, locPs), BiText(ext, extPs), BiText(intl, intlPs),
        BiText(fn, fnPs), BiText(bld, bldPs), BiText(nrv, nrvPs),
        BiText(rel, relPs), BiText(dis, disPs), BiText(imp, impPs),
        BiText("$en — educational anatomical diagram", "$ps — تعلیمي اناتومیکي ډیاګرام"),
        emptyList(), MedicalRefs.openStaxAnatomy
    )

    private fun mb(
        id: String, grp: MicrobeGroup, sci: String, en: String, ps: String,
        clsEn: String, clsPs: String, shpEn: String, shpPs: String,
        strEn: String, strPs: String, lifeEn: String, lifePs: String,
        trEn: String, trPs: String, disEn: String, disPs: String,
        pathoEn: String, pathoPs: String, sympEn: String, sympPs: String,
        dxEn: String, dxPs: String, labEn: String, labPs: String,
        prevEn: String, prevPs: String, txEn: String, txPs: String
    ) = MicrobeEntry(
        id, grp, sci, BiText(en, ps), BiText(clsEn, clsPs), BiText(shpEn, shpPs),
        BiText(strEn, strPs), BiText(lifeEn, lifePs), BiText(trEn, trPs), BiText(disEn, disPs),
        BiText(pathoEn, pathoPs), BiText(sympEn, sympPs), BiText(dxEn, dxPs), BiText(labEn, labPs),
        BiText(prevEn, prevPs), BiText(txEn, txPs), MedicalRefs.cdc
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
