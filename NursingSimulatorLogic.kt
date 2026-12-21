package com.example.data.content

import com.example.data.model.BiText

/**
 * Pure, unit-testable educational clinical classification logic for the Nursing Skills Simulator.
 * All outputs are strictly educational teaching references — NOT diagnostic thresholds.
 */
object NursingSimulatorLogic {
    data class Classification(
        val label: BiText,
        val feedback: BiText,
        val isAlert: Boolean
    )

    enum class TempRoute(val label: BiText, val offsetNote: BiText) {
        ORAL(BiText("Oral", "د خولې"), BiText("Standard adult baseline.", "د لویانو معیاري لاره.")),
        AXILLARY(BiText("Axillary", "تر تخرګ"), BiText("Typically ~0.5°C lower than core oral reading.", "معمولاً ~0.5°C کم ښیي.")),
        TYMPANIC(BiText("Tympanic", "د غوږ"), BiText("Fast; aim carefully at tympanic membrane.", "چټک؛ غوږ ته سم برابر کړئ.")),
        RECTAL(BiText("Rectal", "مقعدي"), BiText("Closest to core (~0.5°C higher than oral); avoid in neutropenia.", "مرکز ته نږدې؛ ~0.5°C لوړ."))
    }

    fun classifyBloodPressure(systolic: Int, diastolic: Int, cuffTooSmall: Boolean): Classification {
        val base = when {
            systolic < 90 || diastolic < 60 -> Classification(
                BiText("Hypotension (Low)", "ټیټ فشار"),
                BiText("Evaluate perfusion, dizziness, bleeding, sepsis, or dehydration promptly.", "د سر چکر، خونریزي، سیپسیس او کم اوبۍ و ارزوئ."),
                isAlert = true
            )
            systolic >= 180 || diastolic >= 120 -> Classification(
                BiText("Hypertensive Crisis!", "ډېر خطرناک لوړ فشار!"),
                BiText("Emergency escalation! Re-check calmly and assess chest pain, neuro signs, or dyspnea.", "عاجل! د سینې درد، سر درد او ساه لنډي سمدستي وګورئ."),
                isAlert = true
            )
            systolic >= 140 || diastolic >= 90 -> Classification(
                BiText("Stage 2 Hypertension", "لوړ فشار (درجه ۲)"),
                BiText("Confirm with repeat seated reading after 5 min rest; document accurately.", "له ۵ دقیقو ارام وروسته بیا چک او ثبت کړئ."),
                isAlert = true
            )
            systolic >= 130 || diastolic >= 80 -> Classification(
                BiText("Stage 1 Hypertension", "لوړ فشار (درجه ۱)"),
                BiText("Elevated reading; verify posture, feet flat, arm at heart level.", "د ناستې وضعیت او د مټ سطحه وګورئ."),
                isAlert = false
            )
            systolic in 120..129 && diastolic < 80 -> Classification(
                BiText("Elevated BP", "نږدې لوړ فشار"),
                BiText("Reinforce healthy lifestyle monitoring and periodic checks.", "منظمه څارنه او روغ ژوند."),
                isAlert = false
            )
            else -> Classification(
                BiText("Normal Adult BP", "عادي فشار"),
                BiText("Within standard adult resting range (<120/80 mmHg).", "د لویانو په نورمال حد کې دی."),
                isAlert = false
            )
        }
        return if (cuffTooSmall) {
            base.copy(
                feedback = BiText(
                    "${base.feedback.en} NOTE: A too-small cuff causes FALSELY HIGH readings — re-measure with correct cuff width (≈40% arm circumference)!",
                    "${base.feedback.ps} یادونه: کوچنی کاف فشار په درواغو لوړ ښیي — مناسب کاف وکاروئ!"
                ),
                isAlert = true
            )
        } else base
    }

    fun classifyPulse(bpm: Int, irregular: Boolean): Classification {
        val base = when {
            bpm < 60 -> Classification(
                BiText("Bradycardia (<60 bpm)", "ورو نبض (<60 bpm)"),
                BiText("Check medications (beta-blockers, digoxin), dizziness, and obtain ECG if symptomatic.", "درمل او چکر وګورئ؛ که نښې وي ECG واخلئ."),
                isAlert = bpm < 50
            )
            bpm > 100 -> Classification(
                BiText("Tachycardia (>100 bpm)", "چټک نبض (>100 bpm)"),
                BiText("Assess fever, pain, anxiety, hypoxia, anemia, dehydration, or early shock.", "تبه، درد، کم اکسیجن، کم اوبۍ یا شاک و ارزوئ."),
                isAlert = bpm >= 120
            )
            else -> Classification(
                BiText("Normal Adult Pulse", "عادي نبض"),
                BiText("60–100 bpm is the typical adult resting range.", "۶۰–۱۰۰ bpm د لویانو عادي حد دی."),
                isAlert = false
            )
        }
        return if (irregular) {
            base.copy(
                label = BiText("${base.label.en} • Irregular", "${base.label.ps} • بې نظمه"),
                feedback = BiText(
                    "${base.feedback.en} Irregular rhythm must be counted for a FULL 60 seconds and escalated (consider AFib/ectopy).",
                    "${base.feedback.ps} بې نظمه نبض پوره ۶۰ ثانیې وشمېرئ او ډاکټر خبر کړئ."
                ),
                isAlert = true
            )
        } else base
    }

    fun classifyRespiratoryRate(breathsPerMin: Int): Classification = when {
        breathsPerMin < 12 -> Classification(
            BiText("Bradypnea (<12/min)", "ورو تنفس"),
            BiText("Red flag! Evaluate opioid toxicity, head injury, or exhaustion immediately.", "خطر! د مخدره درملو اثر یا مغزي ستونزه وګورئ."),
            isAlert = true
        )
        breathsPerMin > 24 -> Classification(
            BiText("Severe Tachypnea (>24/min)", "ډېر چټک تنفس"),
            BiText("Early critical warning sign! Check SpO2, lung sounds, sepsis, asthma, or PE.", "ډېر مهم خطر! SpO2، سږي او سیپسیس وګورئ."),
            isAlert = true
        )
        breathsPerMin > 20 -> Classification(
            BiText("Mild Tachypnea (21–24/min)", "لږ چټک تنفس"),
            BiText("Monitor closely for work of breathing, fever, pain, or worsening trend.", "نږدې څارنه وکړئ او تبه/درد وګورئ."),
            isAlert = false
        )
        else -> Classification(
            BiText("Normal Adult RR (12–20/min)", "عادي تنفس"),
            BiText("Normal quiet adult resting breathing rate.", "د لویانو نورمال تنفس دی."),
            isAlert = false
        )
    }

    fun classifyTemperature(tempC: Float, route: TempRoute): Classification {
        val coreEquivalent = when (route) {
            TempRoute.AXILLARY -> tempC + 0.5f
            TempRoute.RECTAL -> tempC - 0.5f
            else -> tempC
        }
        return when {
            coreEquivalent < 35.0f -> Classification(
                BiText("Hypothermia (<35°C)", "ډېره ټیټه تودوخه"),
                BiText("Emergency warming and sepsis/exposure check required!", "فوري تودول او د سیپسیس چک اړین دی!"),
                isAlert = true
            )
            coreEquivalent >= 39.5f -> Classification(
                BiText("High Fever (≥39.5°C)", "ډېره لوړه تبه"),
                BiText("Evaluate urgently for severe infection, heat stroke, or meningitis signs.", "د شدید انتان یا منینجایټس نښې سمدستي وګورئ."),
                isAlert = true
            )
            coreEquivalent >= 38.0f -> Classification(
                BiText("Fever (≥38.0°C eq.)", "تبه"),
                BiText("Look for source of infection and record exact route used (${route.label.en}).", "د انتان لامل ولټوئ او لاره خامخا ثبت کړئ."),
                isAlert = false
            )
            coreEquivalent >= 37.6f -> Classification(
                BiText("Low-Grade Elevation", "سپکه لوړه تودوخه"),
                BiText("Re-check trend and correlate with symptoms.", "بیا چک کړئ او نښې وڅارئ."),
                isAlert = false
            )
            else -> Classification(
                BiText("Afebrile / Normal Range", "عادي تودوخه"),
                BiText("Adjusted estimate normal via ${route.label.en} route.", "د ${route.label.ps} لارې عادي حد دی."),
                isAlert = false
            )
        }
    }

    fun classifySpo2(spo2: Int, copdTarget: Boolean, coldHandsOrPolish: Boolean): Classification {
        val base = when {
            spo2 < 88 -> Classification(
                BiText("Critical Hypoxemia (<88%)", "ډېر خطرناک کم اکسیجن!"),
                BiText("Emergency! Open airway, apply high-flow O2 per protocol, call rapid response!", "عاجل! هوايي لاره خلاصه کړئ او اکسیجن ورکړئ!"),
                isAlert = true
            )
            spo2 < 92 && !copdTarget -> Classification(
                BiText("Significant Hypoxemia", "کم اکسیجن"),
                BiText("Initiate supplemental oxygen and assess work of breathing immediately.", "اکسیجن پیل کړئ او تنفس وڅارئ."),
                isAlert = true
            )
            copdTarget && spo2 in 88..92 -> Classification(
                BiText("On COPD Target (88–92%)", "د COPD هدف (۸۸–۹۲٪)"),
                BiText("Acceptable target for chronic CO2 retainers per clinical protocol.", "د COPD ناروغانو لپاره د منلو وړ هدف دی."),
                isAlert = false
            )
            spo2 in 92..94 -> Classification(
                BiText("Borderline Low (92–94%)", "نږدې ټیټ اکسیجن"),
                BiText("Verify probe waveform, sit patient upright, monitor trend closely.", "پروب چک کړئ او نږدې څارنه وکړئ."),
                isAlert = false
            )
            else -> Classification(
                BiText("Normal SpO2 (95–100%)", "عادي اکسیجن"),
                BiText("Normal resting oxygen saturation in healthy lungs.", "په عادي سږو کې نورمال اکسیجن دی."),
                isAlert = false
            )
        }
        return if (coldHandsOrPolish) {
            base.copy(
                feedback = BiText(
                    "${base.feedback.en} ARTIFACT ALERT: Poor perfusion, cold fingers, motion, or dark nail polish can cause falsely low readings — warm hand or move probe to earlobe/forehead!",
                    "${base.feedback.ps} د تېروتنې خبرداری: یخ لاس یا نوک رنګ غلطه ټیټه کچه ښیي — بلې ګوتې یا غوږ ته واړوئ!"
                ),
                isAlert = true
            )
        } else base
    }

    fun scoreAbcdeChecklist(checkedCount: Int, totalCount: Int): Classification {
        val ratio = if (totalCount > 0) checkedCount.toFloat() / totalCount else 0f
        return when {
            ratio >= 0.99f -> Classification(
                BiText("Complete ABCDE Assessment!", "بشپړه ABCDE ارزونه!"),
                BiText("Excellent structured bedside sequence: Airway → Breathing → Circulation → Disability → Exposure.", "عالي منظم ترتیب مو بشپړ کړ!"),
                isAlert = false
            )
            ratio >= 0.6f -> Classification(
                BiText("Good Progress ($checkedCount/$totalCount)", "ښه پرمختګ ($checkedCount/$totalCount)"),
                BiText("Finish remaining safety steps (especially glucose check in Disability and hidden bleeding in Exposure).", "پاتې مهم ګامونه بشپړ کړئ (په ځانګړې توګه شکر او پټه خونریزي)."),
                isAlert = false
            )
            else -> Classification(
                BiText("Incomplete Assessment ($checkedCount/$totalCount)", "نیمګړې ارزونه ($checkedCount/$totalCount)"),
                BiText("Always proceed sequentially from A (Airway) through E (Exposure) before moving on.", "تل له A څخه تر E پورې په ترتیب ارزونه وکړئ."),
                isAlert = true
            )
        }
    }
}
