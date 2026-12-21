package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

/**
 * Lightweight native Jetpack Compose 2D vector schematics for Phase 11 Practical Nursing Academy.
 * Optimized for 4GB RAM Android phones. Explicitly labeled as 2D educational diagrams —
 * NOT 3D models or clinical photographs.
 */
@Composable
fun NursingDiagramBadge(isPashto: Boolean, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isPashto)
                    "۲D تعلیمي ډیاګرام — دا ۳D ماډل یا کلینیکي انځور نه دی"
                else
                    "2D Educational Diagram — Not a 3D Model or Clinical Photograph",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

private fun DrawScope.drawLabel(
    text: String,
    x: Float,
    y: Float,
    colorHex: Int = android.graphics.Color.parseColor("#0F172A"),
    textSizePx: Float = 26f,
    bold: Boolean = false,
    center: Boolean = false
) {
    val paint = android.graphics.Paint().apply {
        isAntiAlias = true
        color = colorHex
        textSize = textSizePx
        isFakeBoldText = bold
        textAlign = if (center) android.graphics.Paint.Align.CENTER else android.graphics.Paint.Align.LEFT
    }
    drawContext.canvas.nativeCanvas.drawText(text, x, y, paint)
}

@Composable
fun NursingModuleDiagram(
    diagramType: String,
    isPashto: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            NursingDiagramBadge(isPashto)
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(176.dp)
            ) {
                when (diagramType.uppercase()) {
                    "VITALS" -> drawVitalsDiagram()
                    "INJECTION" -> drawInjectionAnglesDiagram()
                    "IV_THERAPY" -> drawIvTherapyDiagram()
                    "CPR" -> drawCprDiagram()
                    "TEN_RIGHTS" -> drawTenRightsDiagram()
                    "WOUND" -> drawWoundHealingDiagram()
                    "TUBES" -> drawOrderOfDrawDiagram()
                    "ASSESSMENT" -> drawAssessmentDiagram()
                    "EXAM" -> drawExamDiagram()
                    "OXYGEN" -> drawOxygenDiagram()
                    "CATHETER" -> drawCatheterDiagram()
                    "ABO" -> drawAboMatrixDiagram()
                    "ABCDE" -> drawAbcdeDiagram()
                    "PPE" -> drawPpeSequenceDiagram()
                    else -> drawSimulationFlowDiagram()
                }
            }
            Text(
                text = diagramCaption(diagramType, isPashto),
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF475569)
            )
        }
    }
}

private fun diagramCaption(type: String, isPashto: Boolean): String = when (type.uppercase()) {
    "VITALS" -> if (isPashto) "عادي بالغ حدونه: فشار <120/80، نبض 60–100، تنفس 12–20، تودوخه 36.1–37.2°C، SpO2 95–100%" else "Adult baseline reference ranges: BP <120/80, HR 60–100, RR 12–20, Temp 36.1–37.2°C, SpO2 95–100%."
    "INJECTION" -> if (isPashto) "د ستنې زاویې: IM 90°، SC 45°، IV 15–25°، ID 10–15°" else "Standard needle insertion angles: IM 90°, SC 45°, IV 15–25°, ID 10–15°."
    "IV_THERAPY" -> if (isPashto) "د IV سیټ برخې: کڅوړه، څاڅکی چیمبر، کلیمپ او کینولا" else "Peripheral IV flow: fluid bag → drip chamber → roller clamp → sterile cannula."
    "CPR" -> if (isPashto) "بالغ BLS: ژوروالی 5–6 cm، چټکتیا 100–120/min، 30:2 نسبت" else "Adult BLS targets: 5–6 cm depth, 100–120/min rate, 30:2 compressions-to-breaths."
    "TEN_RIGHTS" -> if (isPashto) "د خوندي درملو ۱۰ حقونه — تل مخکې له ورکولو تایید کړئ" else "10 Rights of Medication Safety — verify at bedside prior to administration."
    "WOUND" -> if (isPashto) "د زخم رغېدنې ۴ مرحلې: Hemostasis، Inflammation، Proliferation، Remodeling" else "4 phases of wound healing: Hemostasis → Inflammation → Proliferation → Remodeling."
    "TUBES" -> if (isPashto) "د CLSI وینې اخیستلو ترتیب — ککړتیا کموي" else "CLSI Order of Draw minimizes additive cross-contamination between tubes."
    "ASSESSMENT" -> if (isPashto) "۲ هویته + حساسیت + درد + حیاتي نښې + ثبت" else "Structured intake: 2 IDs → Allergies → Pain → Vitals → SBAR documentation."
    "EXAM" -> if (isPashto) "IPPA طریقه (په خیټه کې: I→A→P→P!)" else "Physical exam order: IPPA (abdomen exception: Inspect → Auscultate → Percuss → Palpate)."
    "OXYGEN" -> if (isPashto) "د اکسیجن وسایل: کنولا (1–6 L/min)، ساده ماسک، وینټوري، NRB" else "Oxygen flow guide: Nasal cannula 1–6 L/min, Simple 5–10, Venturi fixed, NRB 10–15."
    "CATHETER" -> if (isPashto) "کڅوړه تل تر مثانې ټیټه او له ځمکې پورته وساتئ" else "Closed Foley system: sterile water balloon ONLY; bag below bladder, off floor."
    "ABO" -> if (isPashto) "O− د RBC عام ورکوونکی دی؛ تل کراس میچ لازمي دی" else "ABO/Rh RBC safety overview — bedside 2-person crossmatch check always mandatory."
    "ABCDE" -> if (isPashto) "A ساه لار، B تنفس، C جریان، D اعصاب/شکر، E بشپړ لیدل" else "ABCDE Primary Survey order — stabilize life threats before moving to next letter."
    "PPE" -> if (isPashto) "اغوستل: لاس→چپنه→ماسک→عینکې→دستکشې | ایستل: دستکشې→چپنه→لاس→عینکې→ماسک→لاس" else "CDC Donning (Gown→Mask→Eyes→Gloves) vs Doffing (Gloves→Gown→HH→Eyes→Mask→HH)."
    else -> if (isPashto) "د سیمولیشن دوران: ارزونه → لومړیتوب → خوندیتوب → عاجل راپور → ثبت" else "Clinical simulation loop: Assess → Prioritize → Safety → Escalate → Document."
}

private fun DrawScope.drawVitalsDiagram() {
    val items = listOf(
        Triple("BP", "<120/80", Color(0xFF1D4ED8)),
        Triple("HR", "60–100", Color(0xFFBE123C)),
        Triple("RR", "12–20", Color(0xFF0F766E)),
        Triple("Temp", "36.1–37.2°C", Color(0xFFD97706)),
        Triple("SpO2", "95–100%", Color(0xFF6D28D9))
    )
    val gap = 10f
    val boxW = (size.width - gap * 4) / 5f
    val top = 28f
    val h = size.height - 54f
    items.forEachIndexed { idx, (k, v, c) ->
        val x = idx * (boxW + gap)
        drawRoundRect(c.copy(alpha = 0.14f), Offset(x, top), Size(boxW, h), CornerRadius(18f, 18f))
        drawRoundRect(c, Offset(x, top), Size(boxW, 24f), CornerRadius(12f, 12f))
        drawLabel(k, x + boxW / 2f, top + 18f, android.graphics.Color.WHITE, 21f, bold = true, center = true)
        drawLabel(v, x + boxW / 2f, top + h * 0.56f, android.graphics.Color.parseColor("#0F172A"), 19f, bold = true, center = true)
    }
    drawLabel("Adult Normal Baseline Reference (Educational)", size.width / 2f, size.height - 8f, android.graphics.Color.parseColor("#475569"), 20f, center = true)
}

private fun DrawScope.drawInjectionAnglesDiagram() {
    val w = size.width
    val h = size.height
    // Skin layers
    drawRect(Color(0xFFFDE68A), Offset(18f, h * 0.54f), Size(w - 36f, h * 0.12f)) // Epidermis/Dermis
    drawRect(Color(0xFFFED7AA), Offset(18f, h * 0.66f), Size(w - 36f, h * 0.14f)) // Subcutaneous
    drawRect(Color(0xFFFECACA), Offset(18f, h * 0.80f), Size(w - 36f, h * 0.16f)) // Muscle
    drawLabel("Skin", 26f, h * 0.62f, android.graphics.Color.parseColor("#92400E"), 18f)
    drawLabel("SC Tissue", 26f, h * 0.75f, android.graphics.Color.parseColor("#9A3412"), 18f)
    drawLabel("Muscle", 26f, h * 0.90f, android.graphics.Color.parseColor("#991B1B"), 18f)

    val specs = listOf(
        Triple("IM 90°", 90.0, w * 0.24f),
        Triple("SC 45°", 45.0, w * 0.48f),
        Triple("IV 15–25°", 22.0, w * 0.71f),
        Triple("ID 10–15°", 12.0, w * 0.90f)
    )
    val colors = listOf(Color(0xFFBE123C), Color(0xFFD97706), Color(0xFF1D4ED8), Color(0xFF0F766E))
    specs.forEachIndexed { i, (label, deg, anchorX) ->
        val rad = Math.toRadians(deg)
        val tipY = h * when (i) { 0 -> 0.86f; 1 -> 0.72f; 2 -> 0.62f; else -> 0.58f }
        val len = h * 0.46f
        val startX = anchorX - (cos(rad) * len).toFloat()
        val startY = tipY - (sin(rad) * len).toFloat()
        drawLine(colors[i], Offset(startX, startY), Offset(anchorX, tipY), strokeWidth = 8f, cap = StrokeCap.Round)
        drawCircle(colors[i], radius = 7f, center = Offset(anchorX, tipY))
        drawLabel(label, startX.coerceIn(48f, w - 58f), (startY - 12f).coerceAtLeast(24f), android.graphics.Color.parseColor("#0F172A"), 20f, bold = true, center = true)
    }
}

private fun DrawScope.drawIvTherapyDiagram() {
    val cx = size.width * 0.26f
    // Bag
    drawRoundRect(Color(0xFFDBEAFE), Offset(cx - 56f, 16f), Size(112f, 92f), CornerRadius(18f, 18f))
    drawRoundRect(Color(0xFF1D4ED8), Offset(cx - 56f, 16f), Size(112f, 92f), CornerRadius(18f, 18f), style = Stroke(4f))
    drawLabel("0.9% NaCl", cx, 58f, android.graphics.Color.parseColor("#1E3A8A"), 19f, bold = true, center = true)
    drawLabel("IV Bag", cx, 84f, android.graphics.Color.parseColor("#1E40AF"), 17f, center = true)
    // Tubing + drip chamber
    drawLine(Color(0xFF334155), Offset(cx, 108f), Offset(cx, 140f), 6f)
    drawRoundRect(Color(0xFFE0F2FE), Offset(cx - 18f, 140f), Size(36f, 44f), CornerRadius(10f, 10f))
    drawCircle(Color(0xFF0284C7), 5f, Offset(cx, 158f))
    val path = Path().apply {
        moveTo(cx, 184f)
        cubicTo(cx, size.height - 20f, size.width * 0.56f, 80f, size.width * 0.72f, 120f)
    }
    drawPath(path, Color(0xFF0284C7), style = Stroke(6f))
    // Clamp
    drawRoundRect(Color(0xFFF59E0B), Offset(size.width * 0.45f, 124f), Size(36f, 22f), CornerRadius(6f, 6f))
    drawLabel("Clamp", size.width * 0.48f, 114f, android.graphics.Color.parseColor("#B45309"), 18f, bold = true, center = true)
    // Cannula / arm
    drawRoundRect(Color(0xFFFDE68A), Offset(size.width * 0.68f, 92f), Size(size.width * 0.28f, 52f), CornerRadius(24f, 24f))
    drawLine(Color(0xFF1D4ED8), Offset(size.width * 0.72f, 118f), Offset(size.width * 0.88f, 118f), 8f, StrokeCap.Round)
    drawLabel("Patent Vein (15–25°)", size.width * 0.82f, 168f, android.graphics.Color.parseColor("#0F172A"), 18f, bold = true, center = true)
    drawLabel("Check site: Phlebitis / Infiltration", size.width * 0.72f, 58f, android.graphics.Color.parseColor("#BE123C"), 19f, bold = true, center = true)
}

private fun DrawScope.drawCprDiagram() {
    val items = listOf(
        Triple("100–120", "per min", Color(0xFFBE123C)),
        Triple("5–6 cm", "Depth (Adult)", Color(0xFF1D4ED8)),
        Triple("30 : 2", "Ratio", Color(0xFF0F766E)),
        Triple("Full Recoil", "No Leaning", Color(0xFFD97706))
    )
    val gap = 14f
    val w = (size.width - gap * 3) / 4f
    items.forEachIndexed { i, (big, sub, col) ->
        val x = i * (w + gap)
        drawRoundRect(col.copy(alpha = 0.14f), Offset(x, 22f), Size(w, size.height - 62f), CornerRadius(20f, 20f))
        drawRoundRect(col, Offset(x, 22f), Size(w, size.height - 62f), CornerRadius(20f, 20f), style = Stroke(3.5f))
        drawLabel(big, x + w / 2f, size.height * 0.44f, android.graphics.Color.parseColor("#0F172A"), 24f, bold = true, center = true)
        drawLabel(sub, x + w / 2f, size.height * 0.63f, android.graphics.Color.parseColor("#334155"), 18f, center = true)
    }
    drawLabel("Minimize pauses < 10 sec  •  Apply AED immediately when available", size.width / 2f, size.height - 12f, android.graphics.Color.parseColor("#BE123C"), 20f, bold = true, center = true)
}

private fun DrawScope.drawTenRightsDiagram() {
    val rights = listOf(
        "1.Patient", "2.Drug", "3.Dose", "4.Route", "5.Time",
        "6.Document", "7.Reason", "8.Response", "9.Education", "10.Refuse"
    )
    val cols = 5
    val gap = 10f
    val cellW = (size.width - gap * (cols - 1)) / cols
    val cellH = (size.height - 34f) / 2f
    rights.forEachIndexed { i, label ->
        val c = i % cols
        val r = i / cols
        val x = c * (cellW + gap)
        val y = 10f + r * (cellH + 12f)
        val col = if (i < 5) Color(0xFF1D4ED8) else Color(0xFF0F766E)
        drawRoundRect(col.copy(alpha = 0.14f), Offset(x, y), Size(cellW, cellH), CornerRadius(14f, 14f))
        drawRoundRect(col, Offset(x, y), Size(cellW, cellH), CornerRadius(14f, 14f), style = Stroke(2.5f))
        drawLabel(label, x + cellW / 2f, y + cellH / 2f + 7f, android.graphics.Color.parseColor("#0F172A"), 19f, bold = true, center = true)
    }
}

private fun DrawScope.drawWoundHealingDiagram() {
    val phases = listOf(
        Triple("1. Hemostasis", "Minutes", Color(0xFFBE123C)),
        Triple("2. Inflammation", "Days 1–5", Color(0xFFD97706)),
        Triple("3. Proliferation", "Days 4–21", Color(0xFF1D4ED8)),
        Triple("4. Remodeling", "Months–1yr", Color(0xFF0F766E))
    )
    val gap = 12f
    val w = (size.width - gap * 3) / 4f
    phases.forEachIndexed { i, (title, time, col) ->
        val x = i * (w + gap)
        drawRoundRect(col.copy(alpha = 0.15f), Offset(x, 34f), Size(w, size.height - 70f), CornerRadius(16f, 16f))
        drawCircle(col, 18f, Offset(x + w / 2f, 66f))
        drawLabel("${i + 1}", x + w / 2f, 74f, android.graphics.Color.WHITE, 20f, bold = true, center = true)
        drawLabel(title.substringAfter(". "), x + w / 2f, 114f, android.graphics.Color.parseColor("#0F172A"), 18f, bold = true, center = true)
        drawLabel(time, x + w / 2f, 142f, android.graphics.Color.parseColor("#475569"), 17f, center = true)
        if (i < 3) {
            drawLine(Color(0xFF64748B), Offset(x + w + 2f, 95f), Offset(x + w + gap - 2f, 95f), 4f)
        }
    }
}

private fun DrawScope.drawOrderOfDrawDiagram() {
    val tubes = listOf(
        Triple("1", "Culture", Color(0xFFCA8A04)),
        Triple("2", "Lt Blue", Color(0xFF38BDF8)),
        Triple("3", "Red/Gold", Color(0xFFDC2626)),
        Triple("4", "Green", Color(0xFF16A34A)),
        Triple("5", "Lavender", Color(0xFF7C3AED)),
        Triple("6", "Gray", Color(0xFF64748B))
    )
    val gap = 12f
    val w = (size.width - gap * 5) / 6f
    tubes.forEachIndexed { i, (num, label, cap) ->
        val x = i * (w + gap)
        drawRoundRect(cap, Offset(x + w * 0.16f, 20f), Size(w * 0.68f, 32f), CornerRadius(10f, 10f))
        drawRoundRect(Color(0xFFE2E8F0), Offset(x + w * 0.22f, 52f), Size(w * 0.56f, 90f), CornerRadius(16f, 16f))
        drawRoundRect(Color(0xFF94A3B8), Offset(x + w * 0.22f, 52f), Size(w * 0.56f, 90f), CornerRadius(16f, 16f), style = Stroke(2.5f))
        drawLabel(num, x + w / 2f, 105f, android.graphics.Color.parseColor("#0F172A"), 24f, bold = true, center = true)
        drawLabel(label, x + w / 2f, size.height - 10f, android.graphics.Color.parseColor("#334155"), 17f, bold = true, center = true)
    }
}

private fun DrawScope.drawAssessmentDiagram() {
    val steps = listOf("2 IDs", "Allergies", "History", "Pain 0–10", "Document")
    val gap = 12f
    val w = (size.width - gap * 4) / 5f
    steps.forEachIndexed { i, s ->
        val x = i * (w + gap)
        drawRoundRect(Color(0xFF0F766E).copy(alpha = 0.16f), Offset(x, 42f), Size(w, 86f), CornerRadius(16f, 16f))
        drawRoundRect(Color(0xFF0F766E), Offset(x, 42f), Size(w, 86f), CornerRadius(16f, 16f), style = Stroke(3f))
        drawLabel("${i + 1}. $s", x + w / 2f, 92f, android.graphics.Color.parseColor("#0F172A"), 18f, bold = true, center = true)
    }
    drawLabel("Repeat reassessment after EVERY change in patient condition", size.width / 2f, size.height - 12f, android.graphics.Color.parseColor("#0F766E"), 19f, bold = true, center = true)
}

private fun DrawScope.drawExamDiagram() {
    val top = listOf("Inspect", "Palpate", "Percuss", "Auscultate")
    val gap = 14f
    val w = (size.width - gap * 3) / 4f
    drawLabel("General IPPA Order:", 14f, 26f, android.graphics.Color.parseColor("#1D4ED8"), 19f, bold = true)
    top.forEachIndexed { i, t ->
        val x = i * (w + gap)
        drawRoundRect(Color(0xFFDBEAFE), Offset(x, 38f), Size(w, 46f), CornerRadius(12f, 12f))
        drawLabel("${i + 1}. $t", x + w / 2f, 68f, android.graphics.Color.parseColor("#1E3A8A"), 19f, bold = true, center = true)
    }
    val abd = listOf("Inspect", "Auscultate!", "Percuss", "Palpate")
    drawLabel("ABDOMEN Exception:", 14f, 114f, android.graphics.Color.parseColor("#BE123C"), 19f, bold = true)
    abd.forEachIndexed { i, t ->
        val x = i * (w + gap)
        drawRoundRect(if (i == 1) Color(0xFFFECDD3) else Color(0xFFF1F5F9), Offset(x, 124f), Size(w, 46f), CornerRadius(12f, 12f))
        drawLabel("${i + 1}. $t", x + w / 2f, 154f, android.graphics.Color.parseColor("#881337"), 19f, bold = true, center = true)
    }
}

private fun DrawScope.drawOxygenDiagram() {
    val bars = listOf(
        Triple("Nasal Cannula", "1–6 L/min", 0.35f),
        Triple("Simple Mask", "5–10 L/min", 0.58f),
        Triple("Venturi Mask", "Fixed FiO2", 0.72f),
        Triple("NRB Mask", "10–15 L/min", 0.96f)
    )
    val rowH = 34f
    val colors = listOf(Color(0xFF0EA5E9), Color(0xFF0284C7), Color(0xFF1D4ED8), Color(0xFF0F766E))
    bars.forEachIndexed { i, (label, flow, frac) ->
        val y = 16f + i * 40f
        drawLabel(label, 8f, y + 23f, android.graphics.Color.parseColor("#0F172A"), 19f, bold = true)
        val barX = size.width * 0.36f
        val maxW = size.width * 0.43f
        drawRoundRect(Color(0xFFE2E8F0), Offset(barX, y + 6f), Size(maxW, 20f), CornerRadius(10f, 10f))
        drawRoundRect(colors[i], Offset(barX, y + 6f), Size(maxW * frac, 20f), CornerRadius(10f, 10f))
        drawLabel(flow, size.width * 0.81f, y + 23f, android.graphics.Color.parseColor("#334155"), 18f, bold = true)
    }
}

private fun DrawScope.drawCatheterDiagram() {
    val w = size.width
    // Bladder
    drawOval(Color(0xFFFEF3C7), Offset(w * 0.14f, 18f), Size(130f, 74f))
    drawOval(Color(0xFFD97706), Offset(w * 0.14f, 18f), Size(130f, 74f), style = Stroke(3.5f))
    drawCircle(Color(0xFF38BDF8), 16f, Offset(w * 0.14f + 65f, 74f)) // Balloon
    drawLabel("Bladder + Water Balloon", w * 0.14f + 65f, 48f, android.graphics.Color.parseColor("#92400E"), 16f, bold = true, center = true)
    // Tubing sloping DOWN
    drawLine(Color(0xFF0284C7), Offset(w * 0.14f + 65f, 90f), Offset(w * 0.62f, 118f), 7f, StrokeCap.Round)
    // Bag BELOW bladder, OFF floor
    drawRoundRect(Color(0xFFE0F2FE), Offset(w * 0.62f, 84f), Size(126f, 68f), CornerRadius(14f, 14f))
    drawRoundRect(Color(0xFF0284C7), Offset(w * 0.62f, 84f), Size(126f, 68f), CornerRadius(14f, 14f), style = Stroke(3.5f))
    drawLabel("Drainage Bag", w * 0.62f + 63f, 114f, android.graphics.Color.parseColor("#075985"), 18f, bold = true, center = true)
    drawLabel("BELOW bladder", w * 0.62f + 63f, 138f, android.graphics.Color.parseColor("#0F766E"), 16f, bold = true, center = true)
    // Floor line
    drawLine(Color(0xFF94A3B8), Offset(20f, size.height - 14f), Offset(w - 20f, size.height - 14f), 4f)
    drawLabel("FLOOR — Keep bag OFF floor!", w * 0.62f + 63f, size.height - 20f, android.graphics.Color.parseColor("#BE123C"), 16f, bold = true, center = true)
}

private fun DrawScope.drawAboMatrixDiagram() {
    val cols = listOf("Donor→", "O−", "A", "B", "AB")
    val rows = listOf(
        listOf("Recip O−", "✓", "✗", "✗", "✗"),
        listOf("Recip A", "✓", "✓", "✗", "✗"),
        listOf("Recip B", "✓", "✗", "✓", "✗"),
        listOf("Recip AB", "✓", "✓", "✓", "✓")
    )
    val cw = size.width / 5f
    val rh = (size.height - 16f) / 5f
    cols.forEachIndexed { c, txt ->
        drawRect(Color(0xFF1E3A8A), Offset(c * cw, 6f), Size(cw - 2f, rh - 2f))
        drawLabel(txt, c * cw + cw / 2f, 6f + rh * 0.65f, android.graphics.Color.WHITE, 19f, bold = true, center = true)
    }
    rows.forEachIndexed { r, row ->
        row.forEachIndexed { c, txt ->
            val y = 6f + (r + 1) * rh
            val bg = when (txt) {
                "✓" -> Color(0xFFDCFCE7)
                "✗" -> Color(0xFFFEE2E2)
                else -> Color(0xFFE2E8F0)
            }
            drawRect(bg, Offset(c * cw, y), Size(cw - 2f, rh - 2f))
            val col = when (txt) {
                "✓" -> android.graphics.Color.parseColor("#166534")
                "✗" -> android.graphics.Color.parseColor("#991B1B")
                else -> android.graphics.Color.parseColor("#0F172A")
            }
            drawLabel(txt, c * cw + cw / 2f, y + rh * 0.66f, col, 21f, bold = true, center = true)
        }
    }
}

private fun DrawScope.drawAbcdeDiagram() {
    val items = listOf(
        Triple("A", "Airway", Color(0xFFBE123C)),
        Triple("B", "Breathing", Color(0xFF1D4ED8)),
        Triple("C", "Circulation", Color(0xFFDC2626)),
        Triple("D", "Disability/BG", Color(0xFF7C3AED)),
        Triple("E", "Exposure", Color(0xFF0F766E))
    )
    val gap = 10f
    val w = (size.width - gap * 4) / 5f
    items.forEachIndexed { i, (letter, desc, col) ->
        val x = i * (w + gap)
        drawRoundRect(col.copy(alpha = 0.14f), Offset(x, 22f), Size(w, size.height - 46f), CornerRadius(18f, 18f))
        drawCircle(col, 24f, Offset(x + w / 2f, 64f))
        drawLabel(letter, x + w / 2f, 73f, android.graphics.Color.WHITE, 26f, bold = true, center = true)
        drawLabel(desc, x + w / 2f, 122f, android.graphics.Color.parseColor("#0F172A"), 17f, bold = true, center = true)
    }
}

private fun DrawScope.drawPpeSequenceDiagram() {
    val w = size.width
    drawRoundRect(Color(0xFFDCFCE7), Offset(8f, 12f), Size(w - 16f, 68f), CornerRadius(16f, 16f))
    drawLabel("DONNING (PUT ON):", 24f, 38f, android.graphics.Color.parseColor("#166534"), 19f, bold = true)
    drawLabel("Hand Hygiene → Gown → Mask/N95 → Eyes → Gloves", 24f, 64f, android.graphics.Color.parseColor("#0F172A"), 19f, bold = true)

    drawRoundRect(Color(0xFFFEE2E2), Offset(8f, 96f), Size(w - 16f, 68f), CornerRadius(16f, 16f))
    drawLabel("DOFFING (REMOVE SAFELY):", 24f, 122f, android.graphics.Color.parseColor("#991B1B"), 19f, bold = true)
    drawLabel("Gloves → Gown → HH → Eyes → Mask (Out) → HH", 24f, 148f, android.graphics.Color.parseColor("#0F172A"), 19f, bold = true)
}

private fun DrawScope.drawSimulationFlowDiagram() {
    val steps = listOf("Assess", "Prioritize", "Safety", "Escalate", "Document")
    val colors = listOf(Color(0xFF1D4ED8), Color(0xFF0F766E), Color(0xFFD97706), Color(0xFFBE123C), Color(0xFF6D28D9))
    val gap = 10f
    val w = (size.width - gap * 4) / 5f
    steps.forEachIndexed { i, label ->
        val x = i * (w + gap)
        drawRoundRect(colors[i], Offset(x, 54f), Size(w, 68f), CornerRadius(16f, 16f))
        drawLabel(label, x + w / 2f, 96f, android.graphics.Color.WHITE, 18f, bold = true, center = true)
    }
    drawLabel("Fictional Teaching Simulation Workflow", size.width / 2f, 152f, android.graphics.Color.parseColor("#334155"), 19f, center = true)
}

@Composable
fun EquipmentDiagramCanvas(
    diagramKey: String,
    name: String,
    isPashto: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFF1F5F9),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Canvas(modifier = Modifier.fillMaxWidth().height(92.dp)) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                when (diagramKey.uppercase()) {
                    "STETHOSCOPE" -> {
                        drawCircle(Color(0xFF1D4ED8), 18f, Offset(cx - 56f, cy + 8f))
                        drawCircle(Color(0xFF93C5FD), 10f, Offset(cx - 56f, cy + 8f))
                        val p = Path().apply {
                            moveTo(cx - 38f, cy + 8f)
                            quadraticTo(cx, cy + 36f, cx + 38f, cy - 18f)
                        }
                        drawPath(p, Color(0xFF334155), style = Stroke(7f, cap = StrokeCap.Round))
                        drawCircle(Color(0xFF0F172A), 6f, Offset(cx + 38f, cy - 18f))
                        drawCircle(Color(0xFF0F172A), 6f, Offset(cx + 58f, cy - 18f))
                    }
                    "BP_CUFF" -> {
                        drawRoundRect(Color(0xFF1D4ED8), Offset(cx - 95f, cy - 22f), Size(110f, 44f), CornerRadius(10f, 10f))
                        drawLine(Color(0xFF334155), Offset(cx + 15f, cy), Offset(cx + 48f, cy), 5f)
                        drawCircle(Color.White, 22f, Offset(cx + 70f, cy))
                        drawCircle(Color(0xFF0F172A), 22f, Offset(cx + 70f, cy), style = Stroke(3.5f))
                        drawLine(Color(0xFFBE123C), Offset(cx + 70f, cy), Offset(cx + 80f, cy - 12f), 4f)
                    }
                    "THERMOMETER" -> {
                        drawRoundRect(Color(0xFFE2E8F0), Offset(cx - 90f, cy - 14f), Size(165f, 28f), CornerRadius(14f, 14f))
                        drawRoundRect(Color(0xFF0F766E), Offset(cx - 48f, cy - 8f), Size(68f, 16f), CornerRadius(4f, 4f))
                        drawLabel("37.0°", cx - 14f, cy + 5f, android.graphics.Color.WHITE, 16f, bold = true, center = true)
                        drawRoundRect(Color(0xFF94A3B8), Offset(cx + 72f, cy - 6f), Size(28f, 12f), CornerRadius(6f, 6f))
                    }
                    "OXIMETER" -> {
                        drawRoundRect(Color(0xFF1E293B), Offset(cx - 46f, cy - 28f), Size(92f, 56f), CornerRadius(14f, 14f))
                        drawLabel("98%", cx, cy + 2f, android.graphics.Color.parseColor("#22F57A"), 24f, bold = true, center = true)
                        drawLabel("SpO2", cx, cy + 20f, android.graphics.Color.parseColor("#94A3B8"), 14f, center = true)
                    }
                    "GLUCOMETER" -> {
                        drawRoundRect(Color(0xFF0F172A), Offset(cx - 32f, cy - 34f), Size(64f, 68f), CornerRadius(14f, 14f))
                        drawRect(Color(0xFFBAE6FD), Offset(cx - 22f, cy - 22f), Size(44f, 26f))
                        drawLabel("104", cx, cy - 2f, android.graphics.Color.parseColor("#0F172A"), 18f, bold = true, center = true)
                        drawRect(Color(0xFFF59E0B), Offset(cx - 6f, cy + 28f), Size(12f, 14f))
                    }
                    "SYRINGE", "NEEDLE", "IV_CANNULA" -> {
                        drawRoundRect(Color(0xFFDBEAFE), Offset(cx - 65f, cy - 14f), Size(100f, 28f), CornerRadius(6f, 6f))
                        drawRoundRect(Color(0xFF1D4ED8), Offset(cx - 65f, cy - 14f), Size(100f, 28f), CornerRadius(6f, 6f), style = Stroke(3f))
                        drawLine(Color(0xFF64748B), Offset(cx - 95f, cy), Offset(cx - 65f, cy), 6f)
                        drawLine(Color(0xFF0F172A), Offset(cx + 35f, cy), Offset(cx + 95f, cy), 4f)
                        drawLabel(diagramKey.replace('_', ' '), cx - 15f, cy + 6f, android.graphics.Color.parseColor("#1E3A8A"), 15f, bold = true, center = true)
                    }
                    "INFUSION_SET", "OXYGEN", "NEBULIZER" -> {
                        drawRoundRect(Color(0xFFBAE6FD), Offset(cx - 26f, cy - 32f), Size(52f, 64f), CornerRadius(12f, 12f))
                        drawRoundRect(Color(0xFF0284C7), Offset(cx - 26f, cy - 32f), Size(52f, 64f), CornerRadius(12f, 12f), style = Stroke(3f))
                        drawLabel(if (diagramKey == "OXYGEN") "O2" else "FLOW", cx, cy + 6f, android.graphics.Color.parseColor("#075985"), 18f, bold = true, center = true)
                    }
                    "ECG_MACHINE" -> {
                        drawRoundRect(Color(0xFF0F172A), Offset(cx - 72f, cy - 28f), Size(144f, 56f), CornerRadius(12f, 12f))
                        val ecg = Path().apply {
                            moveTo(cx - 58f, cy + 4f)
                            lineTo(cx - 28f, cy + 4f)
                            lineTo(cx - 16f, cy - 20f)
                            lineTo(cx - 4f, cy + 16f)
                            lineTo(cx + 10f, cy + 4f)
                            lineTo(cx + 58f, cy + 4f)
                        }
                        drawPath(ecg, Color(0xFF22F57A), style = Stroke(4f, cap = StrokeCap.Round))
                    }
                    "EMERGENCY_KIT" -> {
                        drawRoundRect(Color(0xFFBE123C), Offset(cx - 44f, cy - 28f), Size(88f, 56f), CornerRadius(12f, 12f))
                        drawRect(Color.White, Offset(cx - 6f, cy - 18f), Size(12f, 36f))
                        drawRect(Color.White, Offset(cx - 18f, cy - 6f), Size(36f, 12f))
                    }
                    else -> {
                        drawRoundRect(Color(0xFF0F766E).copy(alpha = 0.2f), Offset(cx - 70f, cy - 26f), Size(140f, 52f), CornerRadius(14f, 14f))
                        drawRoundRect(Color(0xFF0F766E), Offset(cx - 70f, cy - 26f), Size(140f, 52f), CornerRadius(14f, 14f), style = Stroke(3f))
                        drawLabel(diagramKey.replace('_', ' '), cx, cy + 7f, android.graphics.Color.parseColor("#0F766E"), 19f, bold = true, center = true)
                    }
                }
            }
            Text(
                text = if (isPashto) "۲D تعلیمي انځور: $name" else "2D Schematic Illustration: $name",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF475569),
                fontWeight = FontWeight.Medium
            )
        }
    }
}
