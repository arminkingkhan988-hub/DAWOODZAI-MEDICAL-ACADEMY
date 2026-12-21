package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.prefs.AppLanguage
import com.example.ui.theme.MedAmber
import com.example.ui.theme.MedAzure
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmerald
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedIndigo
import com.example.ui.theme.MedPrimaryBlue

/**
 * Pack 4 of original, memory-light Jetpack Compose Canvas educational schematics (15 diagrams).
 * Clearly marked as schematic teaching diagrams (not clinical photographs/patient scans).
 * Covers Histology (connective tissue, neuron/synapse), Microbiology (viral replication, fungal spores,
 * protozoa forms), Pathology (inflammation, shock types), Lab (PCR/ELISA, urinalysis dipstick),
 * Nursing (vital signs NEWS2 chart, O2 delivery devices), ECG arrhythmias, Abdominal X-ray, CT stroke, MRI T1/T2.
 */
@Composable
fun ExpandedDiagramsPack4View(
    visualKey: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier
): Boolean {
    when (visualKey) {
        "diagram_connective_tissue" -> ConnectiveTissueDiagram(lang, modifier)
        "diagram_neuron_synapse" -> NeuronSynapseDiagram(lang, modifier)
        "diagram_viral_replication" -> ViralReplicationDiagram(lang, modifier)
        "diagram_fungal_spores" -> FungalSporesDiagram(lang, modifier)
        "diagram_protozoa_forms" -> ProtozoaFormsDiagram(lang, modifier)
        "diagram_inflammation_cascade" -> InflammationCascadeDiagram(lang, modifier)
        "diagram_shock_types" -> ShockTypesDiagram(lang, modifier)
        "diagram_pcr_elisa" -> PcrElisaDiagram(lang, modifier)
        "diagram_urinalysis_dipstick" -> UrinalysisDipstickDiagram(lang, modifier)
        "diagram_vital_signs_chart" -> VitalSignsChartDiagram(lang, modifier)
        "diagram_oxygen_delivery" -> OxygenDeliveryDiagram(lang, modifier)
        "diagram_ecg_arrhythmias" -> EcgArrhythmiasDiagram(lang, modifier)
        "diagram_xray_abdomen" -> XrayAbdomenDiagram(lang, modifier)
        "diagram_ct_stroke" -> CtStrokeDiagram(lang, modifier)
        "diagram_mri_t1_t2" -> MriT1T2Diagram(lang, modifier)
        else -> return ExpandedDiagramsPack5View(visualKey, lang, modifier)
    }
    return true
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LegendRow4(items: List<Pair<Color, String>>) {
    FlowRow(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items.forEach { (color, text) ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(modifier = Modifier.size(9.dp).clip(CircleShape).background(color))
                Text(text, style = MaterialTheme.typography.labelSmall, color = Color(0xFF1E293B), fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ConnectiveTissueDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFFBEB))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val w = size.width; val h = size.height
            // Thick collagen bundles
            drawLine(Color(0xFFF59E0B).copy(alpha = 0.7f), Offset(20f, h * 0.25f), Offset(w - 20f, h * 0.65f), 14f, StrokeCap.Round)
            drawLine(Color(0xFFF59E0B).copy(alpha = 0.55f), Offset(30f, h * 0.75f), Offset(w - 24f, h * 0.28f), 12f, StrokeCap.Round)
            // Thin wavy elastin fibers
            val elastin = Path().apply {
                moveTo(20f, h * 0.5f)
                cubicTo(w * 0.25f, h * 0.15f, w * 0.5f, h * 0.85f, w - 20f, h * 0.45f)
            }
            drawPath(elastin, MedIndigo, style = Stroke(3.5f))
            // Fibroblasts
            drawOval(MedPrimaryBlue, Offset(w * 0.22f, h * 0.34f), Size(54f, 22f))
            drawOval(MedPrimaryBlue, Offset(w * 0.62f, h * 0.56f), Size(54f, 22f))
            // Mast cell & macrophage
            drawCircle(MedCrimson.copy(alpha = 0.85f), 18f, Offset(w * 0.48f, h * 0.32f))
            drawCircle(Color.White, 5f, Offset(w * 0.46f, h * 0.29f))
            drawCircle(MedEmeraldDark.copy(alpha = 0.85f), 17f, Offset(w * 0.8f, h * 0.72f))
        }
        LegendRow4(listOf(
            MedAmber to if (isPs) "کولاژن ریشې (قوت)" else "Collagen (Strength)",
            MedIndigo to if (isPs) "الاسټین (انعطاف)" else "Elastin (Recoil)",
            MedPrimaryBlue to if (isPs) "فایبروبلاسټ" else "Fibroblast",
            MedCrimson to if (isPs) "ماسټ حجره (هسټامین)" else "Mast Cell"
        ))
    }
}

@Composable
private fun NeuronSynapseDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFEEF2FF))) {
        Canvas(Modifier.fillMaxWidth().height(165.dp)) {
            val cy = size.height * 0.5f; val w = size.width
            // Cell body (soma)
            drawCircle(MedIndigo, 34f, Offset(w * 0.14f, cy))
            drawCircle(Color.White, 12f, Offset(w * 0.14f, cy))
            // Dendrites
            for (d in -2..2) {
                drawLine(MedIndigo, Offset(w * 0.1f, cy + d * 8f), Offset(w * 0.03f, cy + d * 24f), 4f, StrokeCap.Round)
            }
            // Axon core
            drawLine(MedPrimaryBlue, Offset(w * 0.2f, cy), Offset(w * 0.72f, cy), 8f)
            // Myelin sheaths + Nodes of Ranvier
            for (i in 0..2) {
                val x = w * 0.24f + i * (w * 0.155f)
                drawRoundRect(MedAzure, Offset(x, cy - 18f), Size(w * 0.125f, 36f), CornerRadius(14f, 14f))
            }
            // Axon terminal -> synapse gap -> postsynaptic dendrite
            drawCircle(MedIndigo, 18f, Offset(w * 0.73f, cy))
            for (v in -1..1) {
                drawCircle(MedAmber, 5f, Offset(w * 0.79f, cy + v * 12f))
            }
            drawRoundRect(MedEmeraldDark.copy(alpha = 0.85f), Offset(w * 0.84f, cy - 30f), Size(28f, 60f), CornerRadius(10f, 10f))
        }
        LegendRow4(listOf(
            MedIndigo to if (isPs) "د عصب حجره (Soma)" else "Soma & Terminal",
            MedAzure to if (isPs) "مایلین پوښ" else "Myelin Sheath",
            MedAmber to if (isPs) "نیوروټرانسمیټر" else "Neurotransmitters",
            MedEmeraldDark to if (isPs) "بل عصب اخیستونکی" else "Post-Synaptic Cell"
        ))
    }
}

@Composable
private fun ViralReplicationDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFDF2F8))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val w = size.width; val cy = size.height * 0.5f
            val cols = listOf(MedPrimaryBlue, MedIndigo, MedAmber, MedCrimson, MedEmeraldDark)
            for (i in 0..4) {
                val cx = w * (0.1f + i * 0.2f)
                drawCircle(cols[i].copy(alpha = 0.2f), 32f, Offset(cx, cy))
                drawCircle(cols[i], 32f, Offset(cx, cy), style = Stroke(3.5f))
                if (i == 0) drawCircle(MedCrimson, 9f, Offset(cx - 26f, cy - 16f))
                if (i == 1) drawCircle(MedCrimson, 10f, Offset(cx, cy))
                if (i == 2) {
                    drawLine(MedCrimson, Offset(cx - 14f, cy - 8f), Offset(cx + 14f, cy - 8f), 4f)
                    drawLine(MedAmber, Offset(cx - 12f, cy + 8f), Offset(cx + 12f, cy + 8f), 4f)
                }
                if (i == 3) {
                    drawCircle(MedCrimson, 7f, Offset(cx - 8f, cy - 6f))
                    drawCircle(MedCrimson, 7f, Offset(cx + 9f, cy + 7f))
                }
                if (i == 4) {
                    drawCircle(MedEmeraldDark, 8f, Offset(cx + 28f, cy - 22f))
                    drawCircle(MedEmeraldDark, 8f, Offset(cx + 32f, cy + 16f))
                }
                if (i < 4) drawLine(Color(0xFF475569), Offset(cx + 36f, cy), Offset(cx + w * 0.2f - 36f, cy), 3.5f, StrokeCap.Round)
            }
        }
        LegendRow4(listOf(
            MedPrimaryBlue to if (isPs) "۱. نښتل" else "1. Attachment",
            MedIndigo to if (isPs) "۲. ننوتل" else "2. Entry",
            MedAmber to if (isPs) "۳. تکثر" else "3. Replication",
            MedCrimson to if (isPs) "۴. یوځای کول" else "4. Assembly",
            MedEmeraldDark to if (isPs) "۵. وتل" else "5. Budding"
        ))
    }
}

@Composable
private fun FungalSporesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0FDF4))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val w = size.width / 3f; val cy = size.height * 0.52f
            // Yeast budding
            drawOval(MedAmber, Offset(w * 0.25f, cy - 24f), Size(46f, 56f))
            drawCircle(MedAmber.copy(alpha = 0.85f), 16f, Offset(w * 0.58f, cy - 26f))
            // Mold hyphae + conidia
            drawLine(MedEmeraldDark, Offset(w * 1.15f, cy + 38f), Offset(w * 1.85f, cy + 38f), 7f, StrokeCap.Round)
            drawLine(MedEmeraldDark, Offset(w * 1.5f, cy + 38f), Offset(w * 1.5f, cy - 20f), 7f, StrokeCap.Round)
            for (a in listOf(-28f, -12f, 0f, 12f, 28f)) {
                drawCircle(MedPrimaryBlue, 9f, Offset(w * 1.5f + a, cy - 30f + kotlin.math.abs(a) * 0.3f))
            }
            // Dimorphic arrow
            drawOval(MedIndigo, Offset(w * 2.18f, cy - 22f), Size(32f, 40f))
            drawLine(Color(0xFF475569), Offset(w * 2.48f, cy), Offset(w * 2.68f, cy), 4f)
            drawLine(MedEmeraldDark, Offset(w * 2.75f, cy + 28f), Offset(w * 2.75f, cy - 24f), 6f)
        }
        LegendRow4(listOf(
            MedAmber to if (isPs) "خمیر (Budding Yeast)" else "Yeast (37°C)",
            MedEmeraldDark to if (isPs) "هایفا او سپور (Mold)" else "Mold Hyphae & Spores",
            MedIndigo to if (isPs) "دوه بڼه‌ییز (Dimorphic)" else "Dimorphic Fungi"
        ))
    }
}

@Composable
private fun ProtozoaFormsDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFECFEFF))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val w = size.width / 3f; val cy = size.height * 0.5f
            // Trophozoite (active)
            drawOval(MedAzure.copy(alpha = 0.7f), Offset(w * 0.25f, cy - 32f), Size(72f, 56f))
            drawCircle(MedIndigo, 9f, Offset(w * 0.42f, cy - 6f))
            drawCircle(MedIndigo, 9f, Offset(w * 0.62f, cy - 6f))
            drawLine(MedPrimaryBlue, Offset(w * 0.3f, cy + 20f), Offset(w * 0.2f, cy + 48f), 3f)
            drawLine(MedPrimaryBlue, Offset(w * 0.65f, cy + 20f), Offset(w * 0.75f, cy + 48f), 3f)
            // Resistant Cyst
            drawCircle(Color(0xFF0F766E).copy(alpha = 0.22f), 36f, Offset(w * 1.5f, cy))
            drawCircle(Color(0xFF0F766E), 36f, Offset(w * 1.5f, cy), style = Stroke(7f))
            drawCircle(MedIndigo, 7f, Offset(w * 1.4f, cy - 8f))
            drawCircle(MedIndigo, 7f, Offset(w * 1.6f, cy - 8f))
            drawCircle(MedIndigo, 7f, Offset(w * 1.5f, cy + 12f))
            // Flagellate / trypomastigote
            val trp = Path().apply {
                moveTo(w * 2.15f, cy + 18f)
                cubicTo(w * 2.35f, cy - 38f, w * 2.65f, cy + 38f, w * 2.88f, cy - 20f)
            }
            drawPath(trp, MedCrimson, style = Stroke(9f, cap = StrokeCap.Round))
        }
        LegendRow4(listOf(
            MedAzure to if (isPs) "ټروفوزوایټ (فعال)" else "Trophozoite (Active)",
            Color(0xFF0F766E) to if (isPs) "کیست (مقاوم شکل)" else "Cyst (Infective)",
            MedCrimson to if (isPs) "لکۍ لرونکی (Flagellate)" else "Flagellate (Blood)"
        ))
    }
}

@Composable
private fun InflammationCascadeDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFEF2F2))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val w = size.width; val h = size.height
            // Blood vessel widening
            drawRoundRect(MedCrimson.copy(alpha = 0.22f), Offset(16f, h * 0.56f), Size(w - 32f, 44f), CornerRadius(18f, 18f))
            drawRoundRect(MedCrimson, Offset(16f, h * 0.56f), Size(w - 32f, 44f), CornerRadius(18f, 18f), style = Stroke(3.5f))
            // Tissue injury top
            drawRoundRect(MedAmber.copy(alpha = 0.45f), Offset(w * 0.36f, 14f), Size(w * 0.28f, 36f), CornerRadius(10f, 10f))
            // Neutrophils migrating upward (diapedesis)
            for (x in listOf(0.32f, 0.5f, 0.66f)) {
                drawCircle(MedPrimaryBlue, 12f, Offset(w * x, h * 0.71f))
                drawCircle(MedIndigo, 10f, Offset(w * x, h * 0.42f))
            }
        }
        LegendRow4(listOf(
            MedAmber to if (isPs) "ټپ / میکروب" else "Injury / Trigger",
            MedCrimson to if (isPs) "د رګونو پراخوالی (سور/تود)" else "Vasodilation (Rubor/Calor)",
            MedIndigo to if (isPs) "د سپینو حجرو راتګ" else "Neutrophil Diapedesis"
        ))
    }
}

@Composable
private fun ShockTypesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val colW = size.width / 4f; val cy = size.height * 0.52f
            val cols = listOf(MedAmber, MedCrimson, MedEmeraldDark, MedIndigo)
            cols.forEachIndexed { idx, c ->
                val x = idx * colW + colW * 0.14f; val bw = colW * 0.72f
                drawRoundRect(c.copy(alpha = 0.18f), Offset(x, 22f), Size(bw, size.height - 44f), CornerRadius(16f, 16f))
                drawRoundRect(c, Offset(x, 22f), Size(bw, size.height - 44f), CornerRadius(16f, 16f), style = Stroke(3f))
                when (idx) {
                    0 -> drawRect(c, Offset(x + bw * 0.2f, cy + 16f), Size(bw * 0.6f, 22f)) // low fluid level
                    1 -> drawCircle(c, bw * 0.26f, Offset(x + bw / 2f, cy)) // weak pump
                    2 -> drawCircle(c, bw * 0.34f, Offset(x + bw / 2f, cy), style = Stroke(5f)) // dilated vessel
                    3 -> drawLine(c, Offset(x + 12f, cy - 12f), Offset(x + bw - 12f, cy + 12f), 6f) // obstruction
                }
            }
        }
        LegendRow4(listOf(
            MedAmber to if (isPs) "کم مایع" else "Hypovolemic",
            MedCrimson to if (isPs) "زړه پمپ ناکامي" else "Cardiogenic",
            MedEmeraldDark to if (isPs) "رګونه خلاص (سیپټیک)" else "Distributive",
            MedIndigo to if (isPs) "بندښت (ټیمپونېډ/PE)" else "Obstructive"
        ))
    }
}

@Composable
private fun PcrElisaDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val half = size.width * 0.5f
            // PCR exponential bars (left)
            val heights = listOf(18f, 34f, 62f, 102f)
            heights.forEachIndexed { idx, bh ->
                drawRoundRect(MedPrimaryBlue, Offset(24f + idx * 36f, size.height - 26f - bh), Size(22f, bh), CornerRadius(6f, 6f))
            }
            // ELISA 96-well grid sample (right)
            for (r in 0..2) {
                for (c in 0..3) {
                    val color = if ((r + c) % 3 == 0) MedAmber else Color(0xFFE2E8F0)
                    drawCircle(color, 13f, Offset(half + 32f + c * 36f, 36f + r * 38f))
                    drawCircle(Color(0xFF64748B), 13f, Offset(half + 32f + c * 36f, 36f + r * 38f), style = Stroke(2f))
                }
            }
        }
        LegendRow4(listOf(
            MedPrimaryBlue to if (isPs) "PCR: د DNA میلیونونه کاپيانې" else "PCR (DNA Amplification)",
            MedAmber to if (isPs) "ELISA مثبت څاه (رنګ بدلون)" else "ELISA Positive Well"
        ))
    }
}

@Composable
private fun UrinalysisDipstickDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFEFCE8))) {
        Canvas(Modifier.fillMaxWidth().height(145.dp)) {
            val w = size.width; val cy = size.height * 0.52f
            drawRoundRect(Color(0xFFE2E8F0), Offset(20f, cy - 22f), Size(w - 40f, 44f), CornerRadius(12f, 12f))
            val padCols = listOf(Color(0xFF8B5CF6), Color(0xFFEC4899), Color(0xFF10B981), Color(0xFFF59E0B), Color(0xFFEF4444), Color(0xFF0EA5E9))
            val step = (w - 84f) / padCols.size
            padCols.forEachIndexed { idx, col ->
                drawRoundRect(col, Offset(42f + idx * step, cy - 16f), Size(step - 12f, 32f), CornerRadius(6f, 6f))
            }
        }
        LegendRow4(listOf(
            Color(0xFF8B5CF6) to if (isPs) "لیکوسایټ" else "Leuk",
            Color(0xFFEC4899) to if (isPs) "نایټرایټ" else "Nitrite",
            MedEmeraldDark to if (isPs) "پروټین" else "Protein",
            MedAmber to if (isPs) "شکر/کیټون" else "Glucose/Ket",
            MedCrimson to if (isPs) "وینه" else "Blood",
            MedAzure to if (isPs) "pH / وزن" else "pH / SG"
        ))
    }
}

@Composable
private fun VitalSignsChartDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val w = size.width; val h = size.height
            // Grid lines
            for (i in 1..3) drawLine(Color(0xFFE2E8F0), Offset(18f, h * i / 4f), Offset(w - 18f, h * i / 4f), 2f)
            // HR trend rising (deterioration warning)
            val hr = Path().apply {
                moveTo(24f, h * 0.65f); lineTo(w * 0.35f, h * 0.58f); lineTo(w * 0.65f, h * 0.36f); lineTo(w - 24f, h * 0.22f)
            }
            drawPath(hr, MedCrimson, style = Stroke(5f, cap = StrokeCap.Round))
            // SpO2 trend falling
            val spo2 = Path().apply {
                moveTo(24f, h * 0.28f); lineTo(w * 0.35f, h * 0.34f); lineTo(w * 0.65f, h * 0.54f); lineTo(w - 24f, h * 0.72f)
            }
            drawPath(spo2, MedPrimaryBlue, style = Stroke(5f, cap = StrokeCap.Round))
        }
        LegendRow4(listOf(
            MedCrimson to if (isPs) "نبض لوړېږي (خطر نښه!)" else "Rising HR (Early Warning)",
            MedPrimaryBlue to if (isPs) "اکسیجن کمېږي (مرسته!)" else "Falling SpO2 (Escalate!)"
        ))
    }
}

@Composable
private fun OxygenDeliveryDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(150.dp)) {
            val bars = listOf(0.28f to MedAzure, 0.45f to MedPrimaryBlue, 0.8f to MedAmber, 0.96f to MedCrimson)
            val step = size.width / 4f
            bars.forEachIndexed { idx, (pct, col) ->
                val maxH = size.height - 40f
                val bh = maxH * pct
                drawRoundRect(col, Offset(idx * step + 22f, size.height - 20f - bh), Size(step - 44f, bh), CornerRadius(12f, 12f))
            }
        }
        LegendRow4(listOf(
            MedAzure to if (isPs) "پوزې نل (~۲۴–۴۰٪)" else "Nasal (~24–40%)",
            MedPrimaryBlue to if (isPs) "ساده ماسک (~۴۰–۶۰٪)" else "Simple (~40–60%)",
            MedAmber to if (isPs) "نان-ریبريدر (~۸۰–۹۵٪)" else "NRB (~80–95%)",
            MedCrimson to if (isPs) "BVM (~۱۰۰٪)" else "BVM (~100%)"
        ))
    }
}

@Composable
private fun EcgArrhythmiasDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFF0F172A))) {
        Canvas(Modifier.fillMaxWidth().height(165.dp)) {
            val w = size.width
            // Top trace: Regular wide VTach
            val vt = Path().apply {
                moveTo(14f, 48f)
                var x = 14f; var up = true
                while (x < w - 18f) {
                    lineTo(x + 18f, if (up) 20f else 74f)
                    x += 18f; up = !up
                }
            }
            drawPath(vt, MedAmber, style = Stroke(4f, cap = StrokeCap.Round))
            // Bottom trace: Chaotic VFib
            val vf = Path().apply {
                moveTo(14f, 126f)
                var x = 14f; var i = 0
                while (x < w - 18f) {
                    val y = 126f + listOf(-26f, 22f, -12f, 30f, -18f, 10f)[i % 6]
                    lineTo(x + 14f, y)
                    x += 14f; i++
                }
            }
            drawPath(vf, MedCrimson, style = Stroke(3.5f, cap = StrokeCap.Round))
        }
        Row(Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(if (isPs) "VTach: منظم پراخ څپې" else "VTach (Wide Regular)", color = MedAmber, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            Text(if (isPs) "VFib: بې نظمه (سمدلاسه شاک!)" else "VFib (Chaotic — Defib!)", color = MedCrimson, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun XrayAbdomenDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFF1E293B))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val w = size.width; val h = size.height
            // Silhouette box
            drawRoundRect(Color(0xFF334155), Offset(28f, 14f), Size(w - 56f, h - 28f), CornerRadius(24f, 24f))
            // Diaphragm arch + free air pocket underneath
            drawArc(Color(0xFFCBD5E1), 180f, 180f, false, Offset(46f, 24f), Size(w - 92f, 64f), style = Stroke(5f))
            drawRoundRect(Color.Black, Offset(w * 0.2f, 34f), Size(w * 0.18f, 16f), CornerRadius(8f, 8f))
            // Dilated bowel air-fluid levels
            for (i in 0..2) {
                val bx = w * 0.2f + i * (w * 0.22f)
                drawRoundRect(Color.Black, Offset(bx, h * 0.45f), Size(w * 0.17f, 44f), CornerRadius(12f, 12f))
                drawRect(Color(0xFF64748B), Offset(bx + 2f, h * 0.45f + 22f), Size(w * 0.17f - 4f, 20f))
            }
        }
        Row(Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(if (isPs) "ډیافراګم لاندې هوا = سوری" else "Free Air = Perforation", color = Color(0xFFFCA5A5), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            Text(if (isPs) "هوا-مایع کرښې = بندښت" else "Air-Fluid = Obstruction", color = Color(0xFFE2E8F0), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun CtStrokeDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFF0F172A))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val h = size.height; val r = 56f
            // Left: Ischemic (dark hypodense wedge)
            val lx = size.width * 0.28f; val cy = h * 0.5f
            drawCircle(Color(0xFF475569), r, Offset(lx, cy))
            drawCircle(Color(0xFF0F172A), 22f, Offset(lx + 18f, cy - 8f))
            // Right: Hemorrhagic (bright white hyperdense)
            val rx = size.width * 0.72f
            drawCircle(Color(0xFF475569), r, Offset(rx, cy))
            drawCircle(Color.White, 22f, Offset(rx - 14f, cy - 8f))
        }
        Row(Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(if (isPs) "توره برخه = کم وینه سکته" else "Dark = Ischemic Stroke", color = Color(0xFF93C5FD), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            Text(if (isPs) "سپینه برخه = خونریزي" else "Bright White = Hemorrhage", color = Color(0xFFFCA5A5), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun MriT1T2Diagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFF1E293B))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val cy = size.height * 0.5f; val r = 56f
            // Left: T1 (CSF dark)
            val lx = size.width * 0.28f
            drawCircle(Color(0xFF94A3B8), r, Offset(lx, cy))
            drawOval(Color(0xFF0F172A), Offset(lx - 18f, cy - 22f), Size(36f, 44f))
            // Right: T2 (CSF bright white!)
            val rx = size.width * 0.72f
            drawCircle(Color(0xFF64748B), r, Offset(rx, cy))
            drawOval(Color.White, Offset(rx - 18f, cy - 22f), Size(36f, 44f))
        }
        Row(Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(if (isPs) "T1: مغزي مایع (CSF) توره" else "T1 MRI: CSF is DARK", color = Color(0xFFCBD5E1), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            Text(if (isPs) "T2: اوبه او پړسوب سپین!" else "T2 MRI: CSF/Edema BRIGHT", color = Color(0xFF7DD3FC), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        }
    }
}
