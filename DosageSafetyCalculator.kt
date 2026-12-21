package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DosageCalcResult
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Pure-Kotlin educational dosage & medication safety calculator.
 * Always shows formula, step-by-step math, units, validation, suspicious-value warnings,
 * and an explicit educational-only safety disclaimer (never an independent prescribing order).
 */
object DosageSafetyCalculator {

    private val EDU_DISCLAIMER = BiText(
        "EDUCATIONAL ONLY: Verify every dose, concentration, and maximum limit against an authoritative reference (WHO EML, FDA DailyMed, BNF/NHS) and prescriber order before patient administration.",
        "یوازې د زده کړې لپاره: د ناروغ تر ورکولو مخکې هر دوز، غلظت او ورځنی حد له معتبرې سرچینې (WHO/FDA/BNF) او د ډاکټر له نسخې سره تایید کړئ."
    )

    private fun fmt(v: Double, decimals: Int = 2): String =
        String.format(Locale.US, "%.${decimals}f", v).trimEnd('0').trimEnd('.')

    private fun invalid(title: BiText, formula: String, msgEn: String, msgPs: String) = DosageCalcResult(
        isValid = false,
        title = title,
        formula = formula,
        resultFormatted = "—",
        unit = "",
        steps = emptyList(),
        warnings = listOf(BiText(msgEn, msgPs)),
        disclaimer = EDU_DISCLAIMER
    )

    fun mgToMcg(mg: Double): DosageCalcResult {
        val title = BiText("Milligrams (mg) → Micrograms (mcg)", "ملي ګرام (mg) → مایکروګرام (mcg)")
        val formula = "mcg = mg × 1,000"
        if (!mg.isFinite() || mg < 0.0) return invalid(title, formula, "Enter a non-negative finite number.", "مهرباني وکړئ مثبت یا صفر عدد ولیکئ.")
        val result = mg * 1000.0
        val warnings = mutableListOf<BiText>()
        if (mg > 10_000.0) warnings.add(BiText("Unusually large dose (>10 g). Double-check decimal point & units!", "ډېر لوړ مقدار (>۱۰ ګرامه). اعشار او واحد بیا وګورئ!"))
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = fmt(result, 2), unit = "mcg",
            steps = listOf("1. Start with: ${fmt(mg, 4)} mg", "2. Multiply by 1,000 (1 mg = 1,000 mcg)", "3. Result: ${fmt(mg, 4)} × 1,000 = ${fmt(result, 2)} mcg"),
            warnings = warnings, disclaimer = EDU_DISCLAIMER
        )
    }

    fun mcgToMg(mcg: Double): DosageCalcResult {
        val title = BiText("Micrograms (mcg) → Milligrams (mg)", "مایکروګرام (mcg) → ملي ګرام (mg)")
        val formula = "mg = mcg ÷ 1,000"
        if (!mcg.isFinite() || mcg < 0.0) return invalid(title, formula, "Enter a non-negative finite number.", "مثبت یا صفر عدد ولیکئ.")
        val result = mcg / 1000.0
        val warnings = mutableListOf<BiText>()
        warnings.add(BiText("NEVER write 'µg' sloppily in charts (looks like 'mg' = 1,000× overdose risk). Spell out 'mcg'.", "هېڅکله 'µg' ناڅرګند مه لیکئ (۱۰۰۰ ځله غلطۍ خطر). 'mcg' بشپړ ولیکئ."))
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = fmt(result, 4), unit = "mg",
            steps = listOf("1. Start with: ${fmt(mcg, 2)} mcg", "2. Divide by 1,000 (1,000 mcg = 1 mg)", "3. Result: ${fmt(mcg, 2)} ÷ 1,000 = ${fmt(result, 4)} mg"),
            warnings = warnings, disclaimer = EDU_DISCLAIMER
        )
    }

    fun gToMg(grams: Double): DosageCalcResult {
        val title = BiText("Grams (g) → Milligrams (mg)", "ګرام (g) → ملي ګرام (mg)")
        val formula = "mg = g × 1,000"
        if (!grams.isFinite() || grams < 0.0) return invalid(title, formula, "Enter a non-negative finite number.", "مثبت یا صفر عدد ولیکئ.")
        val result = grams * 1000.0
        val warnings = mutableListOf<BiText>()
        if (grams > 50.0) warnings.add(BiText("Extremely high mass (>50 g). Confirm unit is grams, not milligrams!", "ډېر لوړ وزن (>۵۰ ګرامه). واحد بیا تایید کړئ!"))
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = fmt(result, 2), unit = "mg",
            steps = listOf("1. Start with: ${fmt(grams, 4)} g", "2. Multiply by 1,000 (1 g = 1,000 mg)", "3. Result: ${fmt(grams, 4)} × 1,000 = ${fmt(result, 2)} mg"),
            warnings = warnings, disclaimer = EDU_DISCLAIMER
        )
    }

    fun mgToMl(orderedDoseMg: Double, stockMg: Double, stockMl: Double): DosageCalcResult {
        val title = BiText("Liquid Dose Volume (mg → mL)", "مایع دوز حجم (mg → mL)")
        val formula = "Volume (mL) = (Ordered mg ÷ Stock mg) × Stock mL"
        if (!orderedDoseMg.isFinite() || orderedDoseMg <= 0.0 || !stockMg.isFinite() || stockMg <= 0.0 || !stockMl.isFinite() || stockMl <= 0.0) {
            return invalid(title, formula, "All values must be positive numbers greater than zero.", "ټول عددونه باید له صفر څخه لوی وي.")
        }
        val conc = stockMg / stockMl
        val volume = (orderedDoseMg / stockMg) * stockMl
        val warnings = mutableListOf<BiText>()
        if (volume > 60.0) warnings.add(BiText("Large volume (${fmt(volume)} mL)! Double-check ordered dose vs. bottle concentration.", "حجم ډېر لوی دی (${fmt(volume)} mL)! غلظت او دوز بیا وګورئ."))
        if (volume < 0.05) warnings.add(BiText("Tiny volume (<0.05 mL)! Hard to measure safely — confirm concentration & syringe.", "حجم ډېر کوچنی دی (<0.05 mL)! د اندازه کولو خطر."))
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = fmt(volume, 2), unit = "mL",
            steps = listOf(
                "1. Stock concentration: ${fmt(stockMg)} mg ÷ ${fmt(stockMl)} mL = ${fmt(conc, 3)} mg/mL",
                "2. Required volume: ${fmt(orderedDoseMg)} mg ÷ ${fmt(conc, 3)} mg/mL = ${fmt(volume, 2)} mL"
            ),
            warnings = warnings, disclaimer = EDU_DISCLAIMER
        )
    }

    fun weightBasedDose(
        weightKg: Double,
        mgPerKg: Double,
        dosesPerDay: Int,
        isHighAlert: Boolean = false
    ): DosageCalcResult {
        val title = BiText("Weight-Based Calculation (mg/kg)", "د وزن پر اساس محاسبه (mg/kg)")
        val formula = "Single Dose (mg) = Weight (kg) × Dose (mg/kg)"
        if (!weightKg.isFinite() || weightKg <= 0.0 || !mgPerKg.isFinite() || mgPerKg <= 0.0 || dosesPerDay !in 1..12) {
            return invalid(title, formula, "Enter positive weight, positive mg/kg, and 1–12 doses/day.", "سم وزن، مثبت mg/kg، او د ورځې ۱–۱۲ ځله ولیکئ.")
        }
        val singleDose = weightKg * mgPerKg
        val dailyDose = singleDose * dosesPerDay
        val warnings = mutableListOf<BiText>()
        if (weightKg > 250.0) warnings.add(BiText("Suspicious weight (>250 kg). Confirm kg vs. lbs!", "وزن غير عادي دی (>۲۵۰ کیلو). کیلوګرام تایید کړئ!"))
        if (weightKg < 0.5) warnings.add(BiText("Neonatal weight (<0.5 kg). Specialist NICU verification required!", "د نوزاد ډېر کم وزن. د متخصصې څانګې تایید اړین دی!"))
        if (mgPerKg > 150.0) warnings.add(BiText("Very high mg/kg (>150). Verify units (mcg/kg vs. mg/kg)!", "ډېر لوړ mg/kg. واحد بیا وګورئ (mcg نه وي)!"))
        if (isHighAlert) warnings.add(BiText("HIGH-ALERT MEDICATION: Independent double-check by 2 licensed professionals required.", "لوړ خطر لرونکی درمل: د دوو مسلکي کسانو خپلواک تایید اړین دی."))
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = "${fmt(singleDose, 2)} mg/dose", unit = "(${fmt(dailyDose, 2)} mg/day)",
            steps = listOf(
                "1. Single dose: ${fmt(weightKg, 2)} kg × ${fmt(mgPerKg, 2)} mg/kg = ${fmt(singleDose, 2)} mg",
                "2. Total daily dose ($dosesPerDay×/day): ${fmt(singleDose, 2)} × $dosesPerDay = ${fmt(dailyDose, 2)} mg/day",
                "3. Always cap against the official maximum adult/pediatric daily dose."
            ),
            warnings = warnings, disclaimer = EDU_DISCLAIMER
        )
    }

    fun ivInfusionRate(volumeMl: Double, timeMinutes: Double, dropFactorGttPerMl: Int): DosageCalcResult {
        val title = BiText("IV Infusion Rate (mL/hr & gtt/min)", "د سیروم سرعت (mL/hr او څاڅکي/دقیقه)")
        val formula = "mL/hr = Volume ÷ (Minutes ÷ 60)  |  gtt/min = (Volume × Drop Factor) ÷ Minutes"
        if (!volumeMl.isFinite() || volumeMl <= 0.0 || !timeMinutes.isFinite() || timeMinutes <= 0.0 || dropFactorGttPerMl !in listOf(10, 15, 20, 60)) {
            return invalid(title, formula, "Volume & time must be > 0; drop factor must be 10, 15, 20, or 60 gtt/mL.", "حجم او وخت باید له صفر لوی وي؛ Drop factor باید 10, 15, 20 یا 60 وي.")
        }
        val hours = timeMinutes / 60.0
        val mlPerHr = volumeMl / hours
        val gttPerMin = (volumeMl * dropFactorGttPerMl) / timeMinutes
        val warnings = mutableListOf<BiText>()
        if (mlPerHr > 1000.0) warnings.add(BiText("Very fast IV rate (>1,000 mL/hr)! Verify fluid overload risk & pump setting.", "ډېر چټک IV سرعت (>۱۰۰۰ mL/hr)! د زړه/سږو خطر تایید کړئ."))
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = "${fmt(mlPerHr, 1)} mL/hr", unit = "(${gttPerMin.roundToInt()} gtt/min)",
            steps = listOf(
                "1. Time in hours: ${fmt(timeMinutes, 0)} min ÷ 60 = ${fmt(hours, 2)} hr",
                "2. Pump rate: ${fmt(volumeMl, 0)} mL ÷ ${fmt(hours, 2)} hr = ${fmt(mlPerHr, 1)} mL/hr",
                "3. Gravity drip ($dropFactorGttPerMl gtt/mL): (${fmt(volumeMl, 0)} × $dropFactorGttPerMl) ÷ ${fmt(timeMinutes, 0)} = ${fmt(gttPerMin, 1)} ≈ ${gttPerMin.roundToInt()} drops/min"
            ),
            warnings = warnings, disclaimer = EDU_DISCLAIMER
        )
    }

    fun concentrationCalc(massMg: Double, volumeMl: Double): DosageCalcResult {
        val title = BiText("Solution Concentration (mg/mL & % w/v)", "د محلول غلظت (mg/mL او % w/v)")
        val formula = "mg/mL = Mass (mg) ÷ Volume (mL)  |  % w/v = g per 100 mL"
        if (!massMg.isFinite() || massMg <= 0.0 || !volumeMl.isFinite() || volumeMl <= 0.0) {
            return invalid(title, formula, "Mass and volume must be positive numbers.", "وزن او حجم باید مثبت عددونه وي.")
        }
        val mgPerMl = massMg / volumeMl
        val percentWv = (massMg / 1000.0) / volumeMl * 100.0
        return DosageCalcResult(
            isValid = true, title = title, formula = formula,
            resultFormatted = "${fmt(mgPerMl, 3)} mg/mL", unit = "(${fmt(percentWv, 3)}% w/v)",
            steps = listOf(
                "1. ${fmt(massMg)} mg ÷ ${fmt(volumeMl)} mL = ${fmt(mgPerMl, 3)} mg/mL",
                "2. Convert to g/100 mL: (${fmt(massMg / 1000.0, 4)} g ÷ ${fmt(volumeMl)} mL) × 100 = ${fmt(percentWv, 3)}% w/v"
            ),
            warnings = emptyList(), disclaimer = EDU_DISCLAIMER
        )
    }
}
