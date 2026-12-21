package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.EcgAcademyRhythmId
import com.example.data.model.EcgConductionStep
import com.example.data.model.EcgPaperConcept
import com.example.data.model.EcgPracticeExercise
import com.example.data.model.EcgRhythmLesson
import com.example.data.model.EcgWaveformLesson
import com.example.data.model.ModuleMcq
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * Pure-Kotlin ECG calculation engine for educational strip measurement.
 */
object EcgCalculator {
    const val STANDARD_PAPER_SPEED_MM_PER_SEC = 25.0
    const val STANDARD_GAIN_MM_PER_MV = 10.0
    const val SMALL_BOX_MS = 40.0
    const val LARGE_BOX_MS = 200.0
    const val SMALL_BOX_MV = 0.1

    fun hrFromLargeBoxes(largeBoxes: Double): Int {
        if (largeBoxes <= 0.0) return 0
        return (300.0 / largeBoxes).roundToInt()
    }

    fun hrFromSmallBoxes(smallBoxes: Double): Int {
        if (smallBoxes <= 0.0) return 0
        return (1500.0 / smallBoxes).roundToInt()
    }

    fun hrFromSixSecondStrip(qrsCountInSixSec: Int): Int {
        if (qrsCountInSixSec < 0) return 0
        return qrsCountInSixSec * 10
    }

    fun durationMsFromSmallBoxes(smallBoxes: Double): Double {
        if (smallBoxes < 0.0) return 0.0
        return smallBoxes * SMALL_BOX_MS
    }

    fun voltageMvFromSmallBoxes(smallBoxes: Double): Double {
        return smallBoxes * SMALL_BOX_MV
    }

    /** Bazett QTc = QT (sec) / sqrt(RR (sec)), returned in milliseconds. */
    fun bazettQtcMs(qtMs: Double, rrMs: Double): Int {
        if (qtMs <= 0.0 || rrMs <= 0.0) return 0
        val qtSec = qtMs / 1000.0
        val rrSec = rrMs / 1000.0
        return ((qtSec / sqrt(rrSec)) * 1000.0).roundToInt()
    }

    fun classifyRate(hrBpm: Int): BiText = when {
        hrBpm <= 0 -> BiText("Invalid / No Beat", "ناسم / ضربان نشته")
        hrBpm < 60 -> BiText("Bradycardia (<60 bpm)", "ورو ضربان (براډيکارډیا <60)")
        hrBpm <= 100 -> BiText("Normal Rate (60–100 bpm)", "عادي ضربان (60–100)")
        else -> BiText("Tachycardia (>100 bpm)", "چټک ضربان (ټاکيکارډیا >100)")
    }
}

/**
 * Phase 9 — Module 2: Complete ECG Academy dataset (EN + natural Afghan Pashto).
 * All rhythms are synthetic educational simulations; never replace professional ECG interpretation.
 */
object EcgAcademyData {

    const val DISCLAIMER_EN =
        "ECG interpretation in this application is for educational purposes only. Real patient ECGs must be assessed by qualified healthcare professionals. Suspected life-threatening rhythms require immediate clinical escalation."

    const val DISCLAIMER_PS =
        "په دې اپلیکېشن کې د ECG تفسیر یوازې د زده کړې لپاره دی. د رښتیني ناروغ ECG باید د مسلکي روغتیایي کارکوونکو لخوا وکتل شي. د ژوند ګواښونکو بې نظمیو شک سمدلاسه عاجلې خبرتیا ته اړتیا لري."

    val depolarizationSummary = BiText(
        "Depolarization is the rapid electrical shift (primarily Na+ influx) that triggers heart muscle contraction (mechanical systole). Repolarization restores resting negative charge (K+ efflux) so chambers relax and refill (diastole). The ECG records net electrical voltage across the body surface — never direct pumping strength.",
        "ډیپولرایزیشن هغه برقي بدلون دی چې د زړه عضله انقباض ته هڅوي. ریپولرایزیشن حجره بېرته استراحت ته راولي تر څو خونې له وینې ډکې شي. ECG یوازې برقي فعالیت ښيي، نه د وینې د پمپ اصلي ځواک."
    )

    val conductionSteps: List<EcgConductionStep> = listOf(
        EcgConductionStep(
            1, BiText("SA Node (Sinoatrial Node)", "SA نوډ (اصلي پیسمېکر)"), "60–100 bpm",
            BiText("Located in the upper right atrium near SVC opening. Fires spontaneously to initiate normal sinus rhythm, producing the upright P wave in Lead II.", "د ښي اذین پورتنۍ برخه کې دی. په خپله برقي پیغام پیلوي او په ECG کې P څپه جوړوي.")
        ),
        EcgConductionStep(
            2, BiText("AV Node (Atrioventricular Node)", "AV نوډ"), "40–60 bpm",
            BiText("Sits at the lower interatrial septum. Intentionally delays the impulse ~0.12–0.20 s (PR interval) so atria finish emptying into ventricles before systole.", "پیغام د شاوخوا ۰.۱۲–۰.۲۰ ثانیو لپاره ورو کوي تر څو اذینونه وینه بطنونو ته واچوي.")
        ),
        EcgConductionStep(
            3, BiText("Bundle of His", "د هیس بنډل (Bundle of His)"), "40–60 bpm",
            BiText("The sole normal electrical bridge connecting atria to ventricles across the fibrous cardiac skeleton.", "د اذینونو او بطنونو تر منځ یوازینی عادي برقي پل دی.")
        ),
        EcgConductionStep(
            4, BiText("Right & Left Bundle Branches", "ښي او کیڼ بنډل څانګې"), "30–45 bpm",
            BiText("Run down both sides of the interventricular septum to deliver synchronized impulses simultaneously to RV and LV walls.", "د منځني دیوال دواړو خواوو ته پیغام رسوي تر څو دواړه بطنونه یوځای انقباض وکړي.")
        ),
        EcgConductionStep(
            5, BiText("Purkinje Fibers", "پرکینجي رېښې"), "20–40 bpm",
            BiText("Ultra-fast subendocardial network activating ventricular myocardium from apex upward, producing the narrow QRS complex.", "چټکه برقي شبکه چې بطنونه له څوکې پورته فعالوي او نرۍ QRS څپه جوړوي.")
        )
    )

    val waveforms: List<EcgWaveformLesson> = listOf(
        EcgWaveformLesson(
            "wf_p", "P", BiText("P Wave", "P څپه"),
            BiText("Small rounded deflection preceding QRS.", "له QRS مخکې کوچنۍ ګرده څپه."),
            BiText("Atrial depolarization originating from SA node.", "د اذینونو برقي فعالېدل."),
            BiText("Upright in Lead II, duration <0.12 s (<3 small boxes), amplitude <2.5 mm.", "په Lead II کې پورته، موده <۰.۱۲ ثانیې."),
            BiText("Absent/sawtooth in AFib/Flutter; peaked in RA enlargement; notched in LA enlargement.", "په AFib کې نشته، په فلوټر کې اره‌يي شکل."),
            BiText("Always verify P-to-QRS 1:1 relationship and consistent morphology.", "تل د P او QRS اړیکه وګورئ."), "P"
        ),
        EcgWaveformLesson(
            "wf_pr", "PR", BiText("PR Interval", "PR واټن"),
            BiText("Measured from start of P wave to start of Q (or R) wave.", "د P له پیله د QRS تر پیله واټن."),
            BiText("Atrial activation plus AV node physiological delay.", "د اذین فعالېدل + د AV نوډ ځنډ."),
            BiText("0.12–0.20 s (3–5 small boxes) in healthy adults at resting rates.", "۰.۱۲–۰.۲۰ ثانیې (۳–۵ کوچنۍ خانې)."),
            BiText("Prolonged (>0.20 s) in 1st-degree AV block; progressively lengthens in Mobitz I; short (<0.12 s) in pre-excitation.", "اوږد په AV بلاک کې، لنډ په WPW کې."),
            BiText("Normal intervals vary slightly with heart rate and patient age.", "د ضربان سرعت او عمر له مخې لږ بدلون عادي دی."), "PR"
        ),
        EcgWaveformLesson(
            "wf_qrs", "QRS", BiText("QRS Complex", "QRS کمپلېکس"),
            BiText("Sharp prominent triad representing rapid ventricular activation.", "تېزه لوړه څپه چې د بطن انقباض پیلوي."),
            BiText("Ventricular depolarization (atrial repolarization is hidden inside).", "د بطنونو برقي فعالېدل."),
            BiText("Narrow: 0.06–0.10 s (<0.12 s, <3 small boxes).", "نرۍ: ۰.۰۶–۰.۱۰ ثانیې (<۳ کوچنۍ خانې)."),
            BiText("Wide (≥0.12 s) suggests bundle branch block, PVC, VT, hyperkalemia, or pacing.", "پراخه QRS د BBB، VT یا لوړ پوټاشیم نښه کېدای شي."),
            BiText("Width is a critical discriminator between supraventricular and ventricular origins.", "پراخوالی یې د خطر پېژندلو مهم کلید دی."), "QRS"
        ),
        EcgWaveformLesson(
            "wf_st", "ST", BiText("ST Segment", "ST برخه"),
            BiText("Flat isoelectric line from J-point (end of QRS) to start of T wave.", "د QRS له پایه د T تر پیله همواره کرښه."),
            BiText("Early ventricular repolarization plateau phase.", "د بطن لومړنی برقي استراحت."),
            BiText("Isoelectric (within ±0.5–1 mm of baseline, varies slightly by lead/sex).", "له اصلي کرښې سره برابر."),
            BiText("Elevation suggests acute transmural ischemia/STEMI or pericarditis; depression suggests ischemia/strain.", "پورته کېدل د سکتې/پیریکارډایټس، ښکته کېدل د اسکیمیا نښه."),
            BiText("Interpret ST shifts ONLY alongside symptoms, serial ECGs, troponins & physician review.", "ST بدلون تل له علایمو او ډاکټر سره وڅېړئ."), "ST"
        ),
        EcgWaveformLesson(
            "wf_t", "T", BiText("T Wave", "T څپه"),
            BiText("Broad asymmetric wave following the ST segment.", "د ST وروسته پراخه څپه."),
            BiText("Ventricular repolarization (recovery phase).", "د بطنونو برقي استراحت او رغېدل."),
            BiText("Usually upright in Lead II, concordant with QRS.", "زیاتره په Lead II کې پورته وي."),
            BiText("Tall peaked T = hyperkalemia risk; inverted = ischemia/strain; flat = hypokalemia.", "تېزه پورته T = لوړ پوټاشیم، سرچپه = اسکیمیا."),
            BiText("T-wave changes must be correlated with electrolytes and clinical history.", "له الکترولایتونو سره یې پرتله کړئ."), "T"
        ),
        EcgWaveformLesson(
            "wf_qt", "QT", BiText("QT / QTc Interval", "QT / QTc واټن"),
            BiText("Start of Q wave to end of T wave (QTc corrects for heart rate).", "د Q له پیله د T تر پایه ټول واټن."),
            BiText("Total ventricular depolarization + repolarization cycle.", "د بطن ټوله برقي دوره."),
            BiText("Approximate QTc upper threshold: <450 ms (males), <460 ms (females); >500 ms raises Torsades risk.", "نږدې <۴۵۰/۴۶۰ ملي ثانیې؛ >۵۰۰ ډېر خطر."),
            BiText("Prolonged by hypokalemia, hypomagnesemia, macrolides, antipsychotics, congenital syndromes.", "کم پوټاشیم/مګنیزیم او ځینې درمل یې اوږدوي."),
            BiText("QT varies with HR, sex, age & medications — automated QTc still needs clinician verification.", "ضربان، جنس او درمل پرې اغېز کوي."), "QT"
        ),
        EcgWaveformLesson(
            "wf_rr", "RR", BiText("RR Interval", "RR واټن"),
            BiText("Horizontal distance between two consecutive R-wave peaks.", "د دوو پرله‌پسې R څوکو تر منځ واټن."),
            BiText("Measures cycle length & rhythm regularity (regular vs irregular).", "د ضربان سرعت او نظم ښيي."),
            BiText("Regular rhythm keeps consistent RR spacing (adult HR 60–100 bpm = 3–5 large boxes).", "په منظم نبض کې واټن برابر وي (۳–۵ لویې خانې)."),
            BiText("Irregularly irregular in AFib; regular pauses in Mobitz I/II; premature beat in PVC.", "په AFib کې بشپړ بې نظمه وي."),
            BiText("Always verify across at least 6 seconds — mild sinus arrhythmia with breathing can be normal.", "لږ تر لږه ۶ ثانیې وګورئ؛ د ساه سره لږ بدلون عادي کېدای شي."), "RR"
        )
    )

    val paperConcepts: List<EcgPaperConcept> = listOf(
        EcgPaperConcept("pc_small", BiText("Small Square (1 mm × 1 mm)", "کوچنۍ خانه (۱ ملي متر)"), "0.04 s (40 ms) · 0.1 mV", BiText("Standard horizontal unit for timing PR, QRS, and QT intervals; vertical unit for small amplitudes.", "په افقي توګه ۰.۰۴ ثانیه او عمودي ۰.۱ ملي ولټ.")),
        EcgPaperConcept("pc_large", BiText("Large Square (5 mm × 5 mm)", "لویه خانه (۵ ملي متر)"), "0.20 s (200 ms) · 0.5 mV", BiText("Contains 5 × 5 small squares. 5 large boxes = 1 second; 30 large boxes = 6 seconds.", "۵ لویې خانې = ۱ ثانیه؛ ۳۰ لویې خانې = ۶ ثانیې.")),
        EcgPaperConcept("pc_speed", BiText("Standard Paper Speed", "د کاغذ معیاري سرعت"), "25 mm/s", BiText("Verify speed printed on the strip! Changing to 50 mm/s halves apparent HR if not adjusted.", "که سرعت بدل وي، د ضربان حساب هم بدلېږي.")),
        EcgPaperConcept("pc_gain", BiText("Standard Calibration Pulse", "معیاري کالیبریشن"), "10 mm = 1 mV", BiText("Look for the square box pulse (2 large boxes tall, 1 large box wide) at the start of standard strips.", "۲ لویې خانې لوړ = ۱ ملي ولټ.")),
        EcgPaperConcept("pc_hr_reg", BiText("Regular Rhythm HR Rule", "د منظم ضربان حساب"), "300 ÷ Large Boxes (or 1500 ÷ Small)", BiText("Count boxes between two consecutive R peaks. Sequence shortcut: 300 – 150 – 100 – 75 – 60 – 50.", "د دوو R تر منځ خانې وشمېرئ: ۳۰۰ ÷ لویې خانې.")),
        EcgPaperConcept("pc_hr_irreg", BiText("Irregular Rhythm HR Rule", "د بې نظمه ضربان حساب"), "R-peaks in 6 sec × 10", BiText("For AFib or irregular rhythms, count QRS complexes across 30 large boxes (6 seconds) and multiply by 10.", "په ۳۰ لویو خانو کې د QRS شمېر × ۱۰.")),
        EcgPaperConcept("pc_pr_qrs", BiText("Interval Rules (PR & QRS)", "د PR او QRS واټن"), "PR: 120–200 ms · QRS: <120 ms", BiText("Multiply small boxes by 40 ms: 3 small = 120 ms, 5 small = 200 ms.", "کوچنۍ خانې × ۴۰ = ملي ثانیې.")),
        EcgPaperConcept("pc_qtc", BiText("Corrected QT (Bazett)", "تصحیح شوی QT"), "QTc = QT(s) ÷ √RR(s)", BiText("Adjusts QT length for faster or slower heart rates. Values vary across individuals; clinical confirmation required.", "QT د ضربان د سرعت سره برابروي."))
    )

    val rhythms: List<EcgRhythmLesson> = listOf(
        EcgRhythmLesson(
            EcgAcademyRhythmId.NORMAL_SINUS, BiText("Normal Sinus Rhythm (NSR)", "عادي ساینس ریتم (NSR)"),
            BiText("Routine / Normal", "عادي"), false, true, 72, 60, 100, true, "60–100 bpm", "0.12–0.20 s", "0.06–0.10 s",
            BiText("Regular R-R spacing; uniform upright P wave precedes every narrow QRS; consistent PR interval.", "منظم واټن، د هر QRS مخکې یو شان P څپه، نرۍ QRS."),
            BiText("SA node paces normally down intact AV/His/Purkinje pathways.", "SA نوډ په عادي ډول برقي سیګنال لېږي."),
            BiText("Expected baseline adult resting rhythm; still assess perfusion and vitals.", "په آرامه کې د بالغ عادي ریتم دی."),
            BiText("Continue routine monitoring; correlate clinically with BP, SpO2 & symptoms.", "عادي څارنه جاري وساتئ."),
            ModuleMcq("eq_nsr", BiText("Which feature confirms Normal Sinus Rhythm?", "کومه نښه عادي ساینس ریتم ثابتوي؟"),
                listOf(BiText("No P waves", "P څپه نشته"), BiText("Upright P before every narrow QRS, 60–100 bpm", "د هر نرۍ QRS مخکې P، ۶۰–۱۰۰ ضربان"), BiText("Wide QRS >0.16 s", "پراخه QRS"), BiText("Sawtooth baseline", "اره‌يي کرښه")),
                1, BiText("NSR requires regular rate 60–100, consistent P waves 1:1 with narrow QRS, and normal PR.", "په NSR کې ۶۰–۱۰۰ منظم نبض او 1:1 P-QRS وي.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.SINUS_BRADYCARDIA, BiText("Sinus Bradycardia", "ساینس براډيکارډیا"),
            BiText("Assess Stability", "ثبات وڅېړئ"), false, true, 48, 35, 59, true, "<60 bpm", "0.12–0.20 s", "0.06–0.10 s",
            BiText("All NSR criteria except rate <60 bpm; regular, upright P waves, normal PR & narrow QRS.", "د NSR په څېر خو سرعت تر ۶۰ کم وي."),
            BiText("Slowed SA node firing (high vagal tone, sleep, athletes, meds, hypoxia, ischemia).", "د SA نوډ ورو فعالیت (خوب، سپورټ، درمل، کم اکسیجن)."),
            BiText("Can be benign in athletes OR dangerous if symptomatic (dizziness, syncope, hypotension, chest pain).", "په ورزشکارانو کې عادي خو که سرګرځی یا ټیټ فشار وي خطرناک دی."),
            BiText("Assess symptoms & BP immediately; check O2 and medications; escalate promptly if unstable.", "فشار او علایم وګورئ؛ د ناثباتۍ پر مهال عاجل خبر ورکړئ."),
            ModuleMcq("eq_sb", BiText("When does Sinus Bradycardia require urgent escalation?", "ساینس براډيکارډیا کله عاجله پاملرنه غواړي؟"),
                listOf(BiText("Asymptomatic during deep sleep", "په خوب کې بې علامې"), BiText("Hypotension, confusion, or syncope", "ټیټ فشار، ګډوډي یا بې هوښي"), BiText("Resting trained athlete", "آرام ورزشکار"), BiText("HR 58, alert, BP 118/76", "هوښیار او عادي فشار")),
                1, BiText("Treat the patient, not just the number — instability signs mandate immediate escalation.", "ناروغ وګورئ نه یوازې شمېره.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.SINUS_TACHYCARDIA, BiText("Sinus Tachycardia", "ساینس ټاکيکارډیا"),
            BiText("Find Underlying Cause", "اصلي علت ومومئ"), false, true, 124, 101, 150, true, ">100 bpm (typically 101–150)", "0.12–0.20 s", "0.06–0.10 s",
            BiText("Regular narrow-QRS rhythm >100 bpm with visible upright P waves preceding each QRS.", "منظم، تر ۱۰۰ چټک نبض، P څپې موجودې دي."),
            BiText("Accelerated SA node firing responding to physiological demand.", "د بدن اړتیا ته د SA نوډ چټک غبرګون."),
            BiText("A SIGN, not a primary diagnosis: fever, pain, anxiety, dehydration, anemia, sepsis, PE, hypoxia, shock.", "تبه، درد، کم اوبه، وینه کموالی، سیپسس یا شاک یې علت کېدای شي."),
            BiText("Check full vitals, temperature, hydration, pain & O2 saturation; treat underlying cause per clinician orders.", "تبه، اکسیجن، اوبه او درد وڅېړئ."),
            ModuleMcq("eq_st", BiText("What is the FIRST nursing mindset for Sinus Tachycardia?", "د ساینس ټاکيکارډیا پر مهال لومړنی فکر څه دی؟"),
                listOf(BiText("Ignore it", "پام مه کوئ"), BiText("Investigate the underlying cause (fever, sepsis, pain, hypovolemia)", "اصلي علت ومومئ"), BiText("Defibrillate immediately", "سمدلاسه شاک ورکړئ"), BiText("Assume pacemaker failure", "پیسمېکر خراب دی")),
                1, BiText("Sinus tachycardia is usually a compensatory signal demanding assessment for fever, shock, pain, or hypoxia.", "تل یې اصلي علت وپلټئ.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.ATRIAL_FIBRILLATION, BiText("Atrial Fibrillation (AFib)", "اذیني فایبریلیشن (AFib)"),
            BiText("High Priority / Stroke Risk", "لوړ لومړیتوب"), false, false, 118, 60, 160, true, "Variable (often rapid >100)", "Not measurable", "0.06–0.10 s",
            BiText("Irregularly irregular R-R intervals with NO distinct P waves; chaotic wavy fibrillatory baseline.", "په بشپړ ډول بې نظمه R-R واټن، P څپه نشته."),
            BiText("Multiple erratic atrial micro-reentry circuits fire 350–600/min; AV node conducts randomly.", "اذینونه بې نظمه رېږدي؛ AV نوډ تصادفي پیغام تېروي."),
            BiText("Blood pooling in atria risks clot formation → ischemic stroke; rapid rate drops cardiac output.", "د وینې ټوټې (مغزي سکتې) خطر ډېروي."),
            BiText("Check hemodynamic stability, calculate 6-sec HR, report new-onset AFib urgently; educate on anticoagulation safety if prescribed.", "ثبات او ۶ ثانیې نبض وګورئ؛ نوی AFib ژر راپور کړئ."),
            ModuleMcq("eq_af", BiText("Which pair of findings is classic for Atrial Fibrillation?", "د AFib کلاسیکې نښې کومې دي؟"),
                listOf(BiText("Regular rhythm + wide QRS", "منظم + پراخه QRS"), BiText("Irregularly irregular R-R + absent P waves", "بې نظمه R-R + P څپه نشته"), BiText("Sawtooth waves", "اره‌يي څپې"), BiText("PR >0.24 s fixed", "اوږد ثابت PR")),
                1, BiText("Irregularly irregular ventricular response without discrete P waves defines AFib.", "بې نظمه واټن او د P نشتوالی د AFib نښه ده.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.ATRIAL_FLUTTER, BiText("Atrial Flutter", "اذیني فلوټر"),
            BiText("High Priority", "لوړ لومړیتوب"), false, true, 100, 75, 150, true, "Ventricular ~75–150 (atrial ~300)", "Not measurable", "0.06–0.10 s",
            BiText("Classic regular 'sawtooth' flutter (F) waves replacing P waves; ventricular rhythm often regular (2:1, 3:1, 4:1).", "اره‌يي (Sawtooth) څپې د P پر ځای."),
            BiText("Single macro-reentrant circuit circling the right atrium ~250–350/min.", "په ښي اذین کې یوه برقي حلقه."),
            BiText("Carries stroke risk similar to AFib and may compromise perfusion if conduction is rapid.", "د مغزي سکتې خطر لري."),
            BiText("Assess BP/perfusion, document conduction ratio with clinician review, report immediately if rapid or symptomatic.", "فشار او علایم وڅارئ."),
            ModuleMcq("eq_afl", BiText("Which baseline shape classically identifies Atrial Flutter?", "اذیني فلوټر په کومه بڼه پېژندل کېږي؟"),
                listOf(BiText("Flat asystole line", "همواره کرښه"), BiText("Regular sawtooth 'F' waves", "منظمې اره‌يي څپې"), BiText("Chaotic VF spikes", "ګډوډې څپې"), BiText("Tall peaked T only", "یوازې تېزه T")),
                1, BiText("Sawtooth atrial flutter waves around ~300/min are the hallmark pattern.", "اره‌يي څپې د فلوټر اصلي نښه ده.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.SVT, BiText("Supraventricular Tachycardia (SVT)", "SVT (چټک پورتنی ضربان)"),
            BiText("Urgent Evaluation", "عاجلې ارزونې اړتیا"), false, true, 178, 150, 220, true, "150–250 bpm", "Often hidden", "0.06–0.10 s",
            BiText("Very rapid, strictly regular narrow-QRS tachycardia where P waves are usually buried inside T waves.", "ډېر چټک (۱۵۰–۲۵۰)، منظم، نرۍ QRS، P څپې پټې."),
            BiText("Re-entry loop above ventricles (commonly AVNRT/AVRT).", "د بطن پورته برقي حلقه."),
            BiText("Shortened ventricular filling lowers cardiac output, causing palpitations, dyspnea, chest pressure, or shock.", "کم ډکېدل فشار ټیټوي."),
            BiText("Call physician/rapid response immediately, attach monitor, obtain 12-lead ECG & prepare per protocol; never attempt unsupervised maneuvers.", "سمدلاسه ډاکټر خبر کړئ او ۱۲-ليډ ECG واخلئ."),
            ModuleMcq("eq_svt", BiText("Typical heart rate range for acute SVT is:", "د SVT عادي ضربان څومره وي؟"),
                listOf(BiText("30–45 bpm", "۳۰–۴۵"), BiText("60–80 bpm", "۶۰–۸۰"), BiText("150–250 bpm regular narrow QRS", "۱۵۰–۲۵۰ منظم نرۍ QRS"), BiText("Irregular 70 bpm", "بې نظمه ۷۰")),
                2, BiText("Sustained regular narrow-complex rates 150–250 bpm strongly suggest SVT.", "۱۵۰–۲۵۰ منظم نرۍ QRS د SVT نښه ده.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.PVC, BiText("Premature Ventricular Contraction (PVC)", "PVC (وخت مخکې بطني ضربان)"),
            BiText("Monitor Frequency", "شمېر یې وڅارئ"), false, false, 78, 60, 110, true, "Depends on underlying rhythm", "Absent before PVC", "Wide ≥0.12 s (bizarre)",
            BiText("Early wide, bizarre QRS complex with NO preceding P wave and an opposite-direction T wave followed by pause.", "وخت مخکې پراخه عجیبه QRS بې P څپې."),
            BiText("Irritable ectopic focus inside ventricles fires early.", "د بطن له دننه اضافي برقي څرک."),
            BiText("Occasional PVCs can be benign (caffeine/stress); frequent, multifocal, paired or R-on-T PVCs warn of VT/VF.", "پرله‌پسې PVCs د VT/VF خبرداری کېدای شي."),
            BiText("Check electrolytes (K+, Mg2+), hypoxia, ischemia symptoms; escalate frequent/multifocal PVCs or couplets.", "پوټاشیم، مګنیزیم او اکسیجن وڅېړئ."),
            ModuleMcq("eq_pvc", BiText("What makes a PVC stand out from surrounding normal beats?", "PVC څنګه پېژندل کېږي؟"),
                listOf(BiText("Early wide QRS with no preceding P wave", "وخت مخکې پراخه QRS بې P"), BiText("Extra tall normal P wave", "اوږده P"), BiText("Regular 4-box pause only", "یوازې وقفه"), BiText("Missing baseline", "بې کرښې")),
                0, BiText("Ventricular origin produces early, wide (≥0.12 s), bizarre QRS complexes without P waves.", "پراخه عجیبه QRS یې نښه ده.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.VENTRICULAR_TACHYCARDIA, BiText("Ventricular Tachycardia (VT)", "بطني ټاکيکارډیا (VT)"),
            BiText("CRITICAL EMERGENCY", "ژوند ګواښونکی بیړنی حالت"), true, true, 175, 140, 220, true, "100–250+ bpm", "None / Dissociated", "Wide ≥0.12 s",
            BiText("Fast succession of ≥3 wide, bizarre, monomorphic or polymorphic QRS complexes without P waves.", "۳ یا ډېرې پرله‌پسې پراخې، تېزې QRS څپې."),
            BiText("Rapid ectopic focus or re-entry inside ischemic/scarred ventricular myocardium.", "د بطن چټک غیر عادي برقي فعالیت."),
            BiText("LIFE-THREATENING: can rapidly degenerate to VF/cardiac arrest; may be WITH a pulse or PULSELESS.", "سمدلاسه د زړه د درېدو خطر لري."),
            BiText("IMMEDIATE ESCALATION: check responsiveness & pulse (<10 s), activate emergency team/code, follow ACLS protocol with qualified team.", "سمدلاسه بیړني ټیم ته زنګ ووهئ او نبض وګورئ."),
            ModuleMcq("eq_vt", BiText("What is the MOST urgent immediate action on seeing sustained wide-complex VT?", "د VT لیدو پر مهال تر ټولو عاجل ګام څه دی؟"),
                listOf(BiText("Recheck next shift", "بله نوبت ته انتظار"), BiText("Check responsiveness/pulse & activate emergency response immediately", "نبض وګورئ او عاجل ټیم خبر کړئ"), BiText("Offer warm tea", "چای ورکړئ"), BiText("Discharge home", "کور ته واستوئ")),
                1, BiText("VT can be pulseless arrest — check patient immediately and escalate right away.", "سمدلاسه ناروغ وګورئ او بیړنی ټیم راوغواړئ.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.VENTRICULAR_FIBRILLATION, BiText("Ventricular Fibrillation (VF)", "بطني فایبریلیشن (VF)"),
            BiText("CARDIAC ARREST — CALL CODE", "د زړه درېدل — سمدلاسه کوډ"), true, false, 0, 0, 0, false, "No measurable HR", "None", "No organized QRS",
            BiText("Completely chaotic, irregular fibrillatory undulations with NO P, QRS, or T waves.", "بشپړ ګډوډ، بې نظمه برقي کرښې؛ هیڅ منظمه څپه نشته."),
            BiText("Multiple chaotic electrical sites quiver ventricles — ZERO effective blood pumping.", "بطنونه یوازې رېږدي او هیڅ وینه نه پمپ کوي."),
            BiText("FATAL within minutes without immediate CPR & defibrillation (cardiac arrest).", "بې له CPR او شاک څخه مرګونی دی."),
            BiText("Confirm unresponsiveness/no pulse, CALL EMERGENCY CODE, start high-quality CPR immediately & retrieve defibrillator/AED.", "سمدلاسه کوډ، CPR او ډیفیبریلېټر!"),
            ModuleMcq("eq_vf", BiText("Ventricular Fibrillation produces how much cardiac output?", "په VF کې د زړه د وینې پمپ څومره دی؟"),
                listOf(BiText("Normal 5 L/min", "عادي ۵ لیتره"), BiText("Virtually ZERO — cardiac arrest", "صفر — د زړه درېدل"), BiText("Slightly elevated", "لږ لوړ"), BiText("10 L/min", "۱۰ لیتره")),
                1, BiText("Quivering ventricles eject no blood — immediate CPR & defibrillation save lives.", "بطنونه هیڅ وینه نه پمپ کوي.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.FIRST_DEGREE_AV_BLOCK, BiText("First-Degree AV Block", "لومړۍ درجې AV بلاک"),
            BiText("Monitor & Review Meds", "څارنه او درمل کتل"), false, true, 68, 50, 95, true, "60–100 (or slower)", "Prolonged >0.20 s (>5 small boxes)", "0.06–0.10 s",
            BiText("Every P wave conducts 1:1 to a QRS, BUT the PR interval is consistently prolonged >0.20 s.", "هر P وروسته QRS شته خو PR له ۰.۲۰ ثانیو اوږد ثابت وي."),
            BiText("Slowed conduction through the AV node without dropped beats.", "په AV نوډ کې پیغام لږ ځنډېږي خو نه غورځېږي."),
            BiText("Often benign/medication-related (beta-blockers, CCBs, digoxin), though may herald progression.", "ځینې وخت د درملو اغېز وي؛ د پرمختګ څارنه اړینه ده."),
            BiText("Compare with prior ECGs, check AV-nodal blocking medications & monitor for progression to higher-grade block.", "پخوانۍ ECG او درمل وګورئ."),
            ModuleMcq("eq_av1", BiText("What defines First-Degree AV Block?", "لومړۍ درجې AV بلاک څنګه پېژندل کېږي؟"),
                listOf(BiText("Constant prolonged PR >0.20 s with no dropped QRS", "ثابت اوږد PR >0.20 بې له غورځېدو"), BiText("No P waves", "P نشته"), BiText("Wide bizarre QRS", "پراخه QRS"), BiText("HR >180", "ضربان >۱۸۰")),
                0, BiText("Fixed PR prolongation (>5 small boxes) with 1:1 conduction characterizes 1st-degree block.", "په ۱مه درجه کې هر P تېرېږي خو ورو.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.SECOND_DEGREE_MOBITZ_I, BiText("2nd-Degree AV Block (Mobitz I / Wenckebach)", "دوهمه درجه AV بلاک (Mobitz I)"),
            BiText("Monitor Closely", "نږدې څارنه"), false, false, 60, 42, 85, true, "Often slower/irregular", "Progressively lengthens → dropped QRS", "0.06–0.10 s",
            BiText("Classic pattern: 'Longer, longer, longer, DROP — then you have a Wenckebach!'", "PR په پرله‌پسې اوږدېږي بیا یو QRS غورځېږي."),
            BiText("Fatiguing AV node delays sequentially until one impulse fails to conduct.", "AV نوډ ستړی کېږي تر څو یو ضربان بند شي."),
            BiText("Often transient (inferior MI, excess vagal tone, meds) and usually better tolerated than Mobitz II.", "زیاتره وخت لنډمهاله وي خو څارنه غواړي."),
            BiText("Assess symptoms/BP, notify provider of new block, check medications & monitor for worsening block.", "علایم وڅارئ او ډاکټر خبر کړئ."),
            ModuleMcq("eq_av21", BiText("Classic hallmark of Mobitz Type I (Wenckebach)?", "د Mobitz I نښه کومه ده؟"),
                listOf(BiText("Constant PR before dropped QRS", "ثابت PR"), BiText("Progressive PR lengthening until a QRS drops", "PR اوږدېږي بیا یو QRS غورځېږي"), BiText("No P waves", "P نشته"), BiText("Chaotic line", "ګډوډه کرښه")),
                1, BiText("Grouped beating with lengthening PR intervals ending in a non-conducted P wave defines Mobitz I.", "اوږدېدونکی PR د Mobitz I نښه ده.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.SECOND_DEGREE_MOBITZ_II, BiText("2nd-Degree AV Block (Mobitz II)", "دوهمه درجه AV بلاک (Mobitz II)"),
            BiText("HIGH RISK — Escalate", "لوړ خطر — عاجل خبر"), true, false, 48, 32, 70, true, "Slow / Intermittent pauses", "Constant (normal/prolonged)", "Often wide ≥0.12 s",
            BiText("PR interval stays CONSTANT for conducted beats, then P waves suddenly FAIL to conduct (dropped QRS).", "ثابت PR مګر ناڅاپه یو یا ډېر QRS غورځېږي."),
            BiText("Structural block below AV node (His-Purkinje system).", "د AV نوډ لاندې خطرناک بندښت."),
            BiText("UNSTABLE: high risk of sudden progression to 3rd-degree complete heart block & syncope/asystole.", "ناڅاپه بشپړ بلاک او د زړه درېدو ته اوښتلی شي."),
            BiText("Notify clinician immediately, maintain continuous telemetry, prepare pacing capability per emergency team orders.", "سمدلاسه ډاکټر خبر کړئ او دوامداره مانیټور وصل کړئ."),
            ModuleMcq("eq_av22", BiText("Why is Mobitz II generally more dangerous than Mobitz I?", "ولې Mobitz II له Mobitz I ډېر خطرناک دی؟"),
                listOf(BiText("It has a constant PR & risks sudden complete heart block", "بشپړ بلاک او درېدو ته ناڅاپه اوړي"), BiText("It only happens in athletes", "یوازې سپورټ کې"), BiText("HR is always 100", "ضربان تل ۱۰۰ وي"), BiText("It has no P waves", "P نلري")),
                0, BiText("Infranodal His-Purkinje block can abruptly shut down ventricular conduction.", "کولای شي ناڅاپه بشپړ بلاک راولي.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.THIRD_DEGREE_AV_BLOCK, BiText("Third-Degree (Complete) AV Block", "دریمه درجه (بشپړ) AV بلاک"),
            BiText("CRITICAL EMERGENCY", "عاجل ژوند ګواښونکی"), true, true, 36, 25, 45, true, "Escape 25–45 bpm", "Completely dissociated", "Often wide (escape)",
            BiText("Atria (P waves) march regularly at ~75/min while ventricles (QRS) march independently at ~30–40/min.", "P څپې او QRS یو له بله بشپړ بېل روان وي."),
            BiText("ZERO electrical impulses cross between atria and ventricles.", "د اذین او بطن تر منځ برقي اړیکه صفر ده."),
            BiText("Severe bradycardia can precipitate syncope, shock, pulmonary edema, or cardiac arrest.", "شدید ورو ضربان د شاک یا بې هوښۍ لامل کېږي."),
            BiText("Immediate escalation & emergency team activation; continuous monitoring, assess perfusion/BP, prepare pacing per ACLS.", "سمدلاسه عاجل ټیم خبر کړئ."),
            ModuleMcq("eq_av3", BiText("Key ECG clue for Complete (3rd-Degree) Heart Block?", "د بشپړ بلاک اصلي نښه څه ده؟"),
                listOf(BiText("Every P followed by QRS", "هر P سره QRS"), BiText("Complete AV dissociation (independent P & QRS rates)", "P او QRS بشپړ جلا روان وي"), BiText("Fast HR 180", "چټک ضربان ۱۸۰"), BiText("Sawtooth F waves", "اره‌يي څپې")),
                1, BiText("Atria and ventricles beat completely independently — urgent pacemaker evaluation is required.", "اذینونه او بطنونه جلا درزا کوي.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.BUNDLE_BRANCH_BLOCK, BiText("Bundle Branch Block (BBB Pattern)", "بنډل برانچ بلاک (BBB)"),
            BiText("Correlate Clinically", "کلینیکي ارزونه"), false, true, 74, 50, 110, true, "Follows underlying rhythm", "0.12–0.20 s", "Wide ≥0.12 s (notched)",
            BiText("Regular sinus-like P waves with 1:1 conduction, BUT QRS is widened ≥0.12 s with notched/M-shaped peak.", "عادي P څپې مګر پراخه/غبرګه (M-شکل) QRS ≥0.12 ثانیې."),
            BiText("Delay in right or left bundle branch causes sequential rather than simultaneous ventricular activation.", "په ښي یا کیڼ برقي څانګه کې ځنډ."),
            BiText("Chronic BBB can be stable, whereas NEW LBBB with chest pain may signal acute MI/ischemia.", "نوی BBB له سینې درد سره د سکتې خطرناک شک دی."),
            BiText("Compare with baseline ECG; escalate NEW BBB accompanied by chest pain, dyspnea, or dizziness immediately.", "له پخوانۍ ECG سره یې پرتله کړئ."),
            ModuleMcq("eq_bbb", BiText("Minimum QRS duration defining a complete Bundle Branch Block?", "د بشپړ BBB لپاره QRS څومره پراخه وي؟"),
                listOf(BiText("0.04 s", "۰.۰۴"), BiText("0.08 s", "۰.۰۸"), BiText("≥0.12 s (≥3 small boxes)", "≥۰.۱۲ ثانیې (≥۳ کوچنۍ خانې)"), BiText("0.40 s", "۰.۴۰")),
                2, BiText("Delayed ventricular conduction widens QRS to 0.12 seconds or more.", "په BBB کې QRS ≥۳ کوچنۍ خانې وي.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.ST_ELEVATION_PATTERN, BiText("ST-Segment Elevation Pattern", "د ST پورته کېدو بڼه"),
            BiText("EMERGENCY — Activate MI Protocol", "بیړنی — د سکتې پروتوکول"), true, true, 92, 60, 130, true, "Variable", "0.12–0.20 s", "0.06–0.12 s",
            BiText("Convex/tombstone ST segment elevated ≥1 mm above baseline after the J-point in contiguous leads (educational single-lead view).", "د QRS وروسته ST برخه د اصلي کرښې نه پورته شوې وي."),
            BiText("Acute full-thickness myocardial injury current (also seen in pericarditis/other mimics — clinician must differentiate).", "د زړه د عضلې د حاد اکسیجن کمښت/ټپ نښه."),
            BiText("Suspected STEMI requires rapid emergency reperfusion — 'Time is Muscle'.", "د وخت ضایع کول د زړه عضلې ته زیان رسوي."),
            BiText("IMMEDIATE escalation: notify physician, obtain full 12-lead ECG, monitor vitals/oxygen & prepare emergency protocol.", "سمدلاسه ډاکټر خبر کړئ او ۱۲-ليډ ECG واخلئ."),
            ModuleMcq("eq_ste", BiText("ST-segment elevation in a patient with crushing chest pain requires:", "د سینې درد سره ST پورته کېدل څه غواړي؟"),
                listOf(BiText("Wait 6 hours", "۶ ساعته انتظار"), BiText("Immediate physician escalation & 12-lead ECG", "سمدلاسه بیړنۍ خبرتیا او ۱۲-ليډ ECG"), BiText("Send home with antacid", "کور ته ولېږئ"), BiText("Ignore single lead", "مه یې ګورئ")),
                1, BiText("Time is muscle — suspected STEMI needs immediate medical emergency evaluation.", "سمدلاسه عاجله ارزونه حتمي ده.")),
            MedicalRefs.aha
        ),
        EcgRhythmLesson(
            EcgAcademyRhythmId.ST_DEPRESSION_PATTERN, BiText("ST-Segment Depression Pattern", "د ST ښکته کېدو بڼه"),
            BiText("Urgent Evaluation", "عاجله ارزونه"), false, true, 96, 65, 135, true, "Variable", "0.12–0.20 s", "0.06–0.10 s",
            BiText("Horizontal or downsloping ST segment ≥1 mm below the isoelectric baseline after QRS.", "د QRS وروسته ST برخه تر اصلي کرښې لاندې شوې وي."),
            BiText("Subendocardial myocardial ischemia, strain, digoxin effect, or electrolyte shifts.", "د زړه د دننۍ طبقې د اکسیجن کموالی."),
            BiText("Warns of active ischemia (unstable angina/NSTEMI) when paired with chest pressure, dyspnea, or diaphoresis.", "د اسکیمیا یا NSTEMI خبرداری ورکوي."),
            BiText("Stop exertion, place on monitor, check vitals/SpO2, obtain 12-lead ECG & escalate urgently to physician.", "ناروغ استراحت ته پریږدئ او ډاکټر خبر کړئ."),
            ModuleMcq("eq_std", BiText("Horizontal ST-segment depression commonly suggests:", "افقي ST ښکته کېدل معمولا څه ښيي؟"),
                listOf(BiText("Healthy athlete rest", "سالم ورزشکار"), BiText("Myocardial ischemia requiring clinical assessment", "د زړه اسکیمیا / کم اکسیجن"), BiText("Normal calibration pulse", "عادي کالیبریشن"), BiText("Lead battery empty", "بیټرۍ خالي")),
                1, BiText("Correlate ST depression immediately with chest pain, troponin, and full 12-lead review.", "سمدلاسه کلینیکي ارزونه غواړي.")),
            MedicalRefs.aha
        )
    )

    val practiceExercises: List<EcgPracticeExercise> = listOf(
        EcgPracticeExercise(
            "ep_1", BiText("Regular HR — Large Box Rule", "منظم نبض — لویې خانې"),
            BiText("A regular rhythm has exactly 4 large boxes between R-wave peaks. What is the heart rate?", "د دوو R څوکو تر منځ ۴ لویې خانې دي. ضربان څومره دی؟"),
            listOf(BiText("60 bpm", "۶۰"), BiText("75 bpm", "۷۵"), BiText("100 bpm", "۱۰۰"), BiText("150 bpm", "۱۵۰")),
            1, BiText("300 ÷ 4 large boxes = 75 bpm (normal resting rate).", "۳۰۰ ÷ ۴ = ۷۵ ضربان/دقیقه.")
        ),
        EcgPracticeExercise(
            "ep_2", BiText("Fast Regular HR — 2 Large Boxes", "چټک نبض — ۲ لویې خانې"),
            BiText("R-peaks occur strictly every 2 large boxes apart. Calculate HR & classify:", "د R تر منځ ۲ لویې خانې دي. ضربان څومره دی؟"),
            listOf(BiText("150 bpm (Tachycardia)", "۱۵۰ (چټک)"), BiText("100 bpm (Normal)", "۱۰۰ (عادي)"), BiText("75 bpm (Normal)", "۷۵ (عادي)"), BiText("50 bpm (Bradycardia)", "۵۰ (ورو)")),
            0, BiText("300 ÷ 2 = 150 bpm — clearly tachycardia (>100 bpm).", "۳۰۰ ÷ ۲ = ۱۵۰ ضربان/دقیقه.")
        ),
        EcgPracticeExercise(
            "ep_3", BiText("Irregular Strip — 6-Second Method", "بې نظمه نبض — ۶ ثانیو طریقه"),
            BiText("Across 30 large boxes (6 seconds) on an AFib strip, you count 11 QRS complexes. Estimated HR?", "په ۳۰ لویو خانو کې ۱۱ QRS دي. اټکلي نبض؟"),
            listOf(BiText("55 bpm", "۵۵"), BiText("88 bpm", "۸۸"), BiText("110 bpm", "۱۱۰"), BiText("165 bpm", "۱۶۵")),
            2, BiText("Irregular rhythm: 11 × 10 = 110 bpm average rate.", "۱۱ × ۱۰ = ۱۱۰ ضربان/دقیقه.")
        ),
        EcgPracticeExercise(
            "ep_4", BiText("PR Interval Timing", "د PR واټن اندازه کول"),
            BiText("A PR interval spans 6 small boxes. What is its duration and interpretation?", "PR شپږ کوچنۍ خانې دی. موده او مانا یې؟"),
            listOf(BiText("0.12 s (Normal)", "۰.۱۲ (عادي)"), BiText("0.20 s (Upper normal)", "۰.۲۰ (پورتنۍ عادي)"), BiText("0.24 s (Prolonged — 1st-deg block)", "۰.۲۴ (اوږد)"), BiText("0.60 s (Normal)", "۰.۶۰")),
            2, BiText("6 × 0.04 s = 0.24 s (>0.20 s prolonged PR).", "۶ × ۰.۰۴ = ۰.۲۴ ثانیې (اوږد).")
        ),
        EcgPracticeExercise(
            "ep_5", BiText("QRS Width Check", "د QRS پراخوالی"),
            BiText("A QRS measures 2 small boxes wide. Normal or wide?", "QRS دوه کوچنۍ خانې پراخ دی. عادي که پراخه؟"),
            listOf(BiText("0.08 s — Normal narrow", "۰.۰۸ — عادي نرۍ"), BiText("0.16 s — Wide BBB", "۰.۱۶ — پراخه"), BiText("0.20 s — VT", "۰.۲۰ — VT"), BiText("0.02 s — Artifact", "۰.۰۲")),
            0, BiText("2 × 0.04 s = 0.08 s, within normal 0.06–0.10 s.", "۲ × ۰.۰۴ = ۰.۰۸ ثانیې (عادي).")
        ),
        EcgPracticeExercise(
            "ep_6", BiText("Standard Calibration Height", "د ولټېج اندازه"),
            BiText("On a standard 10 mm/mV ECG strip, a wave rises 5 small boxes (1 large box). Voltage?", "په معیاري ۱۰ mm/mV کې ۵ کوچنۍ خانې لوړوالی څو ولټه دی؟"),
            listOf(BiText("0.1 mV", "۰.۱"), BiText("0.5 mV", "۰.۵"), BiText("1.0 mV", "۱.۰"), BiText("5.0 mV", "۵.۰")),
            1, BiText("5 × 0.1 mV = 0.5 mV (10 small boxes = 1.0 mV).", "۵ × ۰.۱ = ۰.۵ ملي ولټ.")
        ),
        EcgPracticeExercise(
            "ep_7", BiText("Small-Box HR Formula", "د کوچنیو خانو فورمول"),
            BiText("A regular rhythm shows 20 small boxes between R peaks. Calculate HR:", "د R تر منځ ۲۰ کوچنۍ خانې دي. نبض؟"),
            listOf(BiText("60 bpm", "۶۰"), BiText("75 bpm", "۷۵"), BiText("100 bpm", "۱۰۰"), BiText("125 bpm", "۱۲۵")),
            1, BiText("1500 ÷ 20 = 75 bpm (same as 4 large boxes).", "۱۵۰۰ ÷ ۲۰ = ۷۵ ضربان/دقیقه.")
        ),
        EcgPracticeExercise(
            "ep_8", BiText("Bazett QTc Concept", "د Bazett QTc حساب"),
            BiText("If QT = 400 ms and RR = 1000 ms (HR 60 bpm), what is QTc?", "که QT=۴۰۰ms او RR=۱۰۰۰ms وي، QTc څومره دی؟"),
            listOf(BiText("300 ms", "۳۰۰"), BiText("400 ms", "۴۰۰"), BiText("500 ms", "۵۰۰"), BiText("800 ms", "۸۰۰")),
            1, BiText("0.40 ÷ √1.00 = 0.40 s = 400 ms (QT equals QTc at HR 60).", "په ۶۰ نبض کې QTc له QT سره برابر دی.")
        )
    )
}
