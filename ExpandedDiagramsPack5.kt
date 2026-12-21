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
 * Pack 5 of original, memory-light Jetpack Compose Canvas educational schematics (+12 diagrams).
 * Clearly labeled as SCHEMATIC TEACHING DIAGRAMS — never real patient X-rays, CT/MRI, or photos.
 */
@Composable
fun ExpandedDiagramsPack5View(
    visualKey: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier
): Boolean {
    when (visualKey) {
        "diagram_surface_landmarks" -> SurfaceLandmarksSchematic(lang, modifier)
        "diagram_ecg_12lead_placement" -> EcgLeadPlacementSchematic(lang, modifier)
        "diagram_chest_tube_seal" -> ChestTubeSealSchematic(lang, modifier)
        "diagram_order_of_draw" -> OrderOfDrawSchematic(lang, modifier)
        "diagram_bp_cuff_sizing" -> BpCuffSizingSchematic(lang, modifier)
        "diagram_sbar_framework" -> SbarFrameworkSchematic(lang, modifier)
        "diagram_abcde_triage" -> AbcdeTriageSchematic(lang, modifier)
        "diagram_cardiac_valves_flow" -> CardiacValvesFlowSchematic(lang, modifier)
        "diagram_pancreas_islets" -> PancreasIsletsSchematic(lang, modifier)
        "diagram_csf_lumbar_landmark" -> CsfLumbarLandmarkSchematic(lang, modifier)
        "diagram_acid_base_map" -> AcidBaseMapSchematic(lang, modifier)
        "diagram_sepsis_hour1_bundle" -> SepsisHour1Schematic(lang, modifier)
        else -> return false
    }
    return true
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LegendRow5(items: List<Pair<Color, String>>) {
    FlowRow(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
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
private fun SchematicFrame(
    title: String,
    lang: AppLanguage,
    legend: List<Pair<Color, String>>,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val tag = if (lang == AppLanguage.PS) "تعلیمي سکیماټیک ډیاګرام (حقیقي طبي عکس نه دی)" else "SCHEMATIC DIAGRAM (Not a clinical photo/scan)"
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(androidx.compose.foundation.shape.RoundedCornerShape(12.dp))
            .background(Color(0xFFF8FAFC))
            .padding(vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
            Text(tag, style = MaterialTheme.typography.labelSmall, color = MedPrimaryBlue, fontWeight = FontWeight.Medium)
        }
        content()
        LegendRow5(legend)
    }
}

@Composable
private fun SurfaceLandmarksSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د سینې او ګېډې اناتومیکي نښې" else "Thoraco-Abdominal Surface Landmarks",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "زړه PMI (5L ICS)" else "Apex/PMI (5th L ICS)",
            MedAzure to if (isPs) "د سینې زاویه (2nd rib)" else "Sternal Angle (2nd rib)",
            MedEmerald to if (isPs) "مرفي (تریخی)" else "Murphy Point (RUQ)",
            MedAmber to if (isPs) "مک برني (اپنډیکس)" else "McBurney (RLQ)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(170.dp).padding(12.dp)) {
            val cx = size.width / 2f
            val torsoW = size.width * 0.42f
            // Torso outline
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - torsoW / 2, 6f), Size(torsoW, size.height - 12f), CornerRadius(32f, 32f))
            drawRoundRect(Color(0xFF64748B), Offset(cx - torsoW / 2, 6f), Size(torsoW, size.height - 12f), CornerRadius(32f, 32f), style = Stroke(3f))
            // Midline & costal margin
            drawLine(Color(0xFF94A3B8), Offset(cx, 12f), Offset(cx, size.height - 12f), 2f)
            drawLine(Color(0xFF64748B), Offset(cx - torsoW * 0.45f, size.height * 0.56f), Offset(cx, size.height * 0.46f), 2.5f)
            drawLine(Color(0xFF64748B), Offset(cx + torsoW * 0.45f, size.height * 0.56f), Offset(cx, size.height * 0.46f), 2.5f)
            // Landmarks
            drawCircle(MedAzure, 10f, Offset(cx, size.height * 0.22f))
            drawCircle(MedCrimson, 12f, Offset(cx + torsoW * 0.22f, size.height * 0.40f))
            drawCircle(MedEmerald, 11f, Offset(cx - torsoW * 0.22f, size.height * 0.55f))
            drawCircle(MedAmber, 11f, Offset(cx - torsoW * 0.26f, size.height * 0.78f))
            // Umbilicus
            drawCircle(Color(0xFF334155), 5f, Offset(cx, size.height * 0.70f))
        }
    }
}

@Composable
private fun EcgLeadPlacementSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د ۱۲-لیډ ECG سینه الکترودونه (V1–V6)" else "12-Lead ECG Chest Lead Landmarks (V1–V6)",
        lang = lang,
        legend = listOf(
            MedCrimson to "V1–V2 (4th ICS)",
            MedAmber to "V3 (between V2–V4)",
            MedEmerald to "V4 (5th ICS MCL)",
            MedPrimaryBlue to "V5–V6 (5th ICS axilla)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(160.dp).padding(12.dp)) {
            val cx = size.width / 2f
            val w = size.width * 0.62f
            drawRoundRect(Color(0xFFFEF2F2), Offset(cx - w / 2, 10f), Size(w, size.height - 20f), CornerRadius(30f, 30f))
            // Sternum
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - 12f, 16f), Size(24f, size.height - 50f), CornerRadius(8f, 8f))
            // Ribs schematic
            listOf(0.28f, 0.44f, 0.60f, 0.76f).forEach { y ->
                drawLine(Color(0xFFCBD5E1), Offset(cx - w * 0.44f, size.height * y), Offset(cx + w * 0.44f, size.height * y), 2f)
            }
            // V1-V6 electrodes
            drawCircle(MedCrimson, 12f, Offset(cx - 28f, size.height * 0.44f))
            drawCircle(MedCrimson, 12f, Offset(cx + 28f, size.height * 0.44f))
            drawCircle(MedAmber, 12f, Offset(cx + 58f, size.height * 0.54f))
            drawCircle(MedEmerald, 12f, Offset(cx + 88f, size.height * 0.63f))
            drawCircle(MedPrimaryBlue, 12f, Offset(cx + 122f, size.height * 0.63f))
            drawCircle(MedPrimaryBlue, 12f, Offset(cx + 154f, size.height * 0.63f))
        }
    }
}

@Composable
private fun ChestTubeSealSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د سینې ټیوب (اوبو-مهر) سیسټم" else "Closed Water-Seal Chest Tube Schematic",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "مایع راټولولو برخه" else "Drainage Chamber",
            MedAzure to if (isPs) "اوبو مهر (Tidaling!)" else "Water Seal (2 cm)",
            MedEmerald to if (isPs) "سکشن کنټرول" else "Suction Control",
            MedAmber to if (isPs) "تل له سینې ښکته!" else "Always BELOW chest!"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(165.dp).padding(12.dp)) {
            val h = size.height
            val w = size.width
            // Patient chest box top-left
            drawRoundRect(Color(0xFFE0F2FE), Offset(18f, 10f), Size(w * 0.25f, 52f), CornerRadius(14f, 14f))
            // Tube flowing DOWN to box
            val path = Path().apply {
                moveTo(w * 0.22f, 56f)
                cubicTo(w * 0.28f, 100f, w * 0.34f, 20f, w * 0.44f, 54f)
            }
            drawPath(path, MedAmber, style = Stroke(7f, cap = StrokeCap.Round))
            // 3-chamber unit
            val bx = w * 0.36f
            val bw = w * 0.56f
            drawRoundRect(Color.White, Offset(bx, 48f), Size(bw, h - 58f), CornerRadius(14f, 14f))
            drawRoundRect(Color(0xFF475569), Offset(bx, 48f), Size(bw, h - 58f), CornerRadius(14f, 14f), style = Stroke(3f))
            // Chamber 1: drainage
            val cw = bw / 3f
            drawRect(MedCrimson.copy(alpha = 0.28f), Offset(bx + 4f, h - 46f), Size(cw - 8f, 34f))
            drawLine(Color(0xFF94A3B8), Offset(bx + cw, 48f), Offset(bx + cw, h - 10f), 2f)
            // Chamber 2: water seal
            drawRect(MedAzure.copy(alpha = 0.40f), Offset(bx + cw + 4f, h - 38f), Size(cw - 8f, 26f))
            drawLine(Color(0xFF94A3B8), Offset(bx + cw * 2, 48f), Offset(bx + cw * 2, h - 10f), 2f)
            // Chamber 3: suction
            drawRect(MedEmerald.copy(alpha = 0.32f), Offset(bx + cw * 2 + 4f, h - 54f), Size(cw - 8f, 42f))
        }
    }
}

@Composable
private fun OrderOfDrawSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د وینې ټیوبونو سم ترتیب (Order of Draw)" else "Venipuncture Order of Draw Sequence",
        lang = lang,
        legend = listOf(
            Color(0xFFD97706) to if (isPs) "۱. کلچر" else "1. Culture",
            Color(0xFF38BDF8) to if (isPs) "۲. نیلي (PT/INR)" else "2. Blue (Citrate)",
            MedCrimson to if (isPs) "۳. سور/ژیړ (سیرم)" else "3. Red/Gold (Serum)",
            MedEmerald to if (isPs) "۴. شین (هیپرین)" else "4. Green (Heparin)",
            MedIndigo to if (isPs) "۵. ارغواني (CBC)" else "5. Lavender (EDTA)",
            Color(0xFF64748B) to if (isPs) "۶. خړ (ګلوکوز)" else "6. Gray (Fluoride)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(140.dp).padding(12.dp)) {
            val colors = listOf(
                Color(0xFFD97706), Color(0xFF38BDF8), MedCrimson,
                MedEmerald, MedIndigo, Color(0xFF64748B)
            )
            val gap = size.width / (colors.size + 1)
            colors.forEachIndexed { idx, cap ->
                val x = gap * (idx + 1)
                // Tube glass
                drawRoundRect(Color.White, Offset(x - 16f, 34f), Size(32f, size.height - 46f), CornerRadius(12f, 12f))
                drawRoundRect(Color(0xFF94A3B8), Offset(x - 16f, 34f), Size(32f, size.height - 46f), CornerRadius(12f, 12f), style = Stroke(2.5f))
                // Cap
                drawRoundRect(cap, Offset(x - 18f, 14f), Size(36f, 24f), CornerRadius(6f, 6f))
                // Blood level
                drawRoundRect(MedCrimson.copy(alpha = 0.72f), Offset(x - 13f, size.height * 0.56f), Size(26f, size.height * 0.34f), CornerRadius(8f, 8f))
                if (idx < colors.lastIndex) {
                    drawLine(Color(0xFF94A3B8), Offset(x + 22f, 52f), Offset(gap * (idx + 2) - 22f, 52f), 2.5f)
                }
            }
        }
    }
}

@Composable
private fun BpCuffSizingSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د فشار کاف سمه اندازه او د زړه کچه" else "Proper BP Cuff Sizing & Heart-Level Landmark",
        lang = lang,
        legend = listOf(
            MedPrimaryBlue to if (isPs) "بلډر عرض = ۴۰٪ مټ" else "Bladder Width = ~40% arm",
            MedEmerald to if (isPs) "اوږدوالی = ۸۰٪ چاپېریال" else "Length = ~80% circumference",
            MedCrimson to if (isPs) "۲–۳ سانتي متره له زنګون پورته" else "2–3 cm above antecubital"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(150.dp).padding(16.dp)) {
            val cy = size.height / 2f
            // Arm
            drawRoundRect(Color(0xFFFDE68A), Offset(24f, cy - 26f), Size(size.width - 48f, 52f), CornerRadius(24f, 24f))
            // Cuff band
            drawRoundRect(MedPrimaryBlue.copy(alpha = 0.85f), Offset(size.width * 0.22f, cy - 36f), Size(size.width * 0.38f, 72f), CornerRadius(10f, 10f))
            // Artery marker
            drawCircle(MedCrimson, 10f, Offset(size.width * 0.68f, cy + 4f))
            // Bracket showing 2-3cm gap
            drawLine(MedCrimson, Offset(size.width * 0.60f, cy - 44f), Offset(size.width * 0.68f, cy - 44f), 3f)
            // Heart level dotted line
            drawLine(MedEmerald, Offset(12f, cy), Offset(size.width - 12f, cy), 2f)
        }
    }
}

@Composable
private fun SbarFrameworkSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د SBAR کلینیکي سپارنې چوکاټ" else "SBAR Structured Handover Flow",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "S: حالت" else "S: Situation",
            MedAzure to if (isPs) "B: سابقه" else "B: Background",
            MedAmber to if (isPs) "A: ارزونه" else "A: Assessment",
            MedEmerald to if (isPs) "R: وړاندیز + تکرار" else "R: Recommendation + Read-back"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(120.dp).padding(14.dp)) {
            val steps = listOf(MedCrimson, MedAzure, MedAmber, MedEmerald)
            val bw = (size.width - 48f) / 4f
            steps.forEachIndexed { i, col ->
                val x = i * (bw + 16f)
                drawRoundRect(col.copy(alpha = 0.88f), Offset(x, 18f), Size(bw, size.height - 36f), CornerRadius(18f, 18f))
                if (i < 3) {
                    drawLine(Color(0xFF334155), Offset(x + bw + 2f, size.height / 2f), Offset(x + bw + 14f, size.height / 2f), 5f)
                }
            }
        }
    }
}

@Composable
private fun AbcdeTriageSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د ABCDE چټکه بیړنۍ ارزونه" else "ABCDE Rapid Primary Survey Order",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "A: هوا لار" else "A: Airway",
            MedPrimaryBlue to if (isPs) "B: تنفس" else "B: Breathing",
            MedAmber to if (isPs) "C: دوران" else "C: Circulation",
            MedIndigo to if (isPs) "D: عصبي/شکر!" else "D: Disability + Glucose!",
            MedEmerald to if (isPs) "E: معاینه/تودوخه" else "E: Exposure + Warmth"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(120.dp).padding(12.dp)) {
            val cols = listOf(MedCrimson, MedPrimaryBlue, MedAmber, MedIndigo, MedEmerald)
            val bw = (size.width - 48f) / 5f
            cols.forEachIndexed { i, c ->
                val x = i * (bw + 12f)
                val barTop = 16f + (4 - i) * 6f
                drawRoundRect(c, Offset(x, barTop), Size(bw, size.height - barTop - 16f), CornerRadius(16f, 16f))
            }
        }
    }
}

@Composable
private fun CardiacValvesFlowSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د زړه ۴ والوونه او وینې جریان" else "4 Heart Valves & Directional Flow Schematic",
        lang = lang,
        legend = listOf(
            MedPrimaryBlue to if (isPs) "ښی اړخ (بې اکسیجن)" else "Right Side (RA → TV → RV → PV)",
            MedCrimson to if (isPs) "کیڼ اړخ (اکسیجن لرونکی)" else "Left Side (LA → MV → LV → AV)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(155.dp).padding(14.dp)) {
            val cx = size.width / 2f
            val h = size.height
            // Right chambers (blue)
            drawRoundRect(MedPrimaryBlue.copy(alpha = 0.25f), Offset(cx - 120f, 12f), Size(108f, h / 2 - 18f), CornerRadius(16f, 16f))
            drawRoundRect(MedPrimaryBlue.copy(alpha = 0.45f), Offset(cx - 120f, h / 2 + 6f), Size(108f, h / 2 - 18f), CornerRadius(16f, 16f))
            // Left chambers (red)
            drawRoundRect(MedCrimson.copy(alpha = 0.25f), Offset(cx + 12f, 12f), Size(108f, h / 2 - 18f), CornerRadius(16f, 16f))
            drawRoundRect(MedCrimson.copy(alpha = 0.45f), Offset(cx + 12f, h / 2 + 6f), Size(108f, h / 2 - 18f), CornerRadius(16f, 16f))
            // Valves (bars)
            drawLine(Color.White, Offset(cx - 95f, h / 2), Offset(cx - 35f, h / 2), 9f)
            drawLine(Color.White, Offset(cx + 35f, h / 2), Offset(cx + 95f, h / 2), 9f)
            // Flow arrows
            drawLine(MedPrimaryBlue, Offset(cx - 66f, 26f), Offset(cx - 66f, h - 26f), 5f, cap = StrokeCap.Round)
            drawLine(MedCrimson, Offset(cx + 66f, 26f), Offset(cx + 66f, h - 26f), 5f, cap = StrokeCap.Round)
        }
    }
}

@Composable
private fun PancreasIsletsSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د پانکریاس انزایمي او هورموني برخې" else "Pancreas: Exocrine Acini vs Endocrine Islets",
        lang = lang,
        legend = listOf(
            MedAmber to if (isPs) "اکسوکراین (انزایمونه)" else "Exocrine Acini (Amylase/Lipase)",
            MedPrimaryBlue to if (isPs) "بیټا حجرې (انسولین)" else "Beta Cells (Insulin)",
            MedCrimson to if (isPs) "الفا حجرې (ګلوکاګون)" else "Alpha Cells (Glucagon)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(150.dp).padding(16.dp)) {
            val cy = size.height / 2f
            drawRoundRect(MedAmber.copy(alpha = 0.30f), Offset(24f, cy - 38f), Size(size.width - 48f, 76f), CornerRadius(38f, 38f))
            // Duct
            drawLine(MedEmeraldDark, Offset(36f, cy), Offset(size.width - 46f, cy), 6f)
            // Islet clusters
            listOf(0.32f, 0.56f, 0.78f).forEach { fx ->
                val ix = size.width * fx
                drawCircle(Color.White, 26f, Offset(ix, cy - 10f))
                drawCircle(MedPrimaryBlue, 9f, Offset(ix - 8f, cy - 12f))
                drawCircle(MedCrimson, 8f, Offset(ix + 10f, cy - 16f))
                drawCircle(MedPrimaryBlue, 7f, Offset(ix + 2f, cy - 2f))
            }
        }
    }
}

@Composable
private fun CsfLumbarLandmarkSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د ملا اوبو (LP) خوندي ځای (L3–L4 / L4–L5)" else "Lumbar Puncture Iliac-Crest Landmark (L3–L4 / L4–L5)",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "د ملا تیر پای (L1–L2)" else "Conus Medullaris Ends (L1–L2)",
            MedPrimaryBlue to if (isPs) "ایلیاک کرښه (L4)" else "Tuffier Line / Iliac Crests (L4)",
            MedEmerald to if (isPs) "خوندي LP ځای" else "Safe LP Zone (L3–L4 / L4–L5)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(155.dp).padding(16.dp)) {
            val cx = size.width / 2f
            // Spine vertebrae L1-L5
            repeat(5) { idx ->
                val y = 14f + idx * (size.height - 28f) / 5f
                val isSafe = idx == 2 || idx == 3
                drawRoundRect(
                    if (isSafe) MedEmerald.copy(alpha = 0.45f) else Color(0xFFCBD5E1),
                    Offset(cx - 26f, y), Size(52f, 20f), CornerRadius(6f, 6f)
                )
            }
            // Conus ending L1-L2
            drawLine(MedCrimson, Offset(cx, 10f), Offset(cx, size.height * 0.36f), 10f, cap = StrokeCap.Round)
            // Iliac crests horizontal line at L4
            val l4y = size.height * 0.68f
            drawLine(MedPrimaryBlue, Offset(24f, l4y), Offset(size.width - 24f, l4y), 4f)
            drawCircle(MedEmeraldDark, 9f, Offset(cx + 50f, l4y - 10f))
        }
    }
}

@Composable
private fun AcidBaseMapSchematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د تیزاب-بیس (ABG) ارزونې چوکاټ" else "Acid-Base Disorder Map (pH 7.35–7.45)",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "تیزابي (pH < 7.35)" else "Acidemia (pH < 7.35)",
            MedPrimaryBlue to if (isPs) "القلي (pH > 7.45)" else "Alkalemia (pH > 7.45)",
            MedAmber to "PaCO₂ (35–45 mmHg)",
            MedEmerald to "HCO₃⁻ (22–26 mEq/L)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(150.dp).padding(16.dp)) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            drawRect(MedCrimson.copy(alpha = 0.16f), Offset(0f, 0f), Size(cx, cy))
            drawRect(MedAmber.copy(alpha = 0.16f), Offset(cx, 0f), Size(cx, cy))
            drawRect(MedPrimaryBlue.copy(alpha = 0.16f), Offset(0f, cy), Size(cx, cy))
            drawRect(MedEmerald.copy(alpha = 0.16f), Offset(cx, cy), Size(cx, cy))
            drawLine(Color(0xFF334155), Offset(0f, cy), Offset(size.width, cy), 3f)
            drawLine(Color(0xFF334155), Offset(cx, 0f), Offset(cx, size.height), 3f)
            // Normal center box
            drawRoundRect(Color.White, Offset(cx - 28f, cy - 18f), Size(56f, 36f), CornerRadius(8f, 8f))
            drawRoundRect(MedEmeraldDark, Offset(cx - 28f, cy - 18f), Size(56f, 36f), CornerRadius(8f, 8f), style = Stroke(3f))
        }
    }
}

@Composable
private fun SepsisHour1Schematic(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    SchematicFrame(
        title = if (isPs) "د سیپسیس د لومړي ساعت بیړني ګامونه" else "Sepsis Hour-1 Bundle Schematic",
        lang = lang,
        legend = listOf(
            MedCrimson to if (isPs) "۱. لکټېټ چک" else "1. Measure Lactate",
            MedPrimaryBlue to if (isPs) "۲. کلچر" else "2. Blood Cultures",
            MedIndigo to if (isPs) "۳. انټي بیوتیک" else "3. Broad-Spectrum Abx",
            MedEmerald to if (isPs) "۴. IV مایعات" else "4. Crystalloid Fluids",
            MedAmber to if (isPs) "۵. واسوپریسر (MAP≥65)" else "5. Vasopressors (MAP≥65)"
        ),
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(125.dp).padding(12.dp)) {
            val cols = listOf(MedCrimson, MedPrimaryBlue, MedIndigo, MedEmerald, MedAmber)
            val bw = (size.width - 40f) / 5f
            cols.forEachIndexed { idx, col ->
                val x = idx * (bw + 10f)
                drawRoundRect(col, Offset(x, 18f), Size(bw, size.height - 36f), CornerRadius(14f, 14f))
            }
        }
    }
}
