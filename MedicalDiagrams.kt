package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.EcgRhythmType
import com.example.data.prefs.AppLanguage
import com.example.ui.theme.MedAzure
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmerald
import com.example.ui.theme.MedPrimaryBlue
import com.example.ui.theme.MonitorBg
import com.example.ui.theme.MonitorEcgGreen
import com.example.ui.theme.MonitorGrid
import com.example.ui.theme.MonitorRespYellow
import com.example.ui.theme.MonitorSpo2Cyan
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

@Composable
fun VisualAssetView(
    visualKey: String,
    contentDescription: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier
) {
    when (visualKey) {
        "img_anatomy_heart" -> Image(
            painter = painterResource(id = R.drawable.img_anatomy_heart),
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = modifier.fillMaxWidth().background(Color.White)
        )
        "img_anatomy_lungs" -> Image(
            painter = painterResource(id = R.drawable.img_anatomy_lungs),
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = modifier.fillMaxWidth().background(Color.White)
        )
        "img_microbiology_cell" -> Image(
            painter = painterResource(id = R.drawable.img_microbiology_cell),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier.fillMaxWidth()
        )
        "canvas_brain" -> BrainSchematicCanvas(lang, modifier)
        "canvas_kidney" -> KidneySchematicCanvas(lang, modifier)
        "canvas_liver" -> LiverPancreasSchematicCanvas(lang, modifier)
        "canvas_digestive" -> DigestiveSchematicCanvas(lang, modifier)
        "canvas_skeleton" -> SkeletonSchematicCanvas(lang, modifier)
        else -> {
            val isSyntheticScan = visualKey in setOf(
                "diagram_chest_xray", "diagram_xray_abdomen", "diagram_ct_stroke",
                "diagram_mri_t1_t2", "diagram_ecg_patterns", "diagram_ecg_arrhythmias",
                "diagram_imaging_compare"
            )
            if (isSyntheticScan) {
                Column(modifier = modifier.fillMaxWidth()) {
                    Text(
                        text = if (lang == AppLanguage.PS)
                            "تعلیمي سکیماټیک ډیاګرام • اصلي X-ray / CT / MRI / ECG نه دی"
                        else
                            "SCHEMATIC DIAGRAM — Not a real patient scan or clinical ECG",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF92400E),
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFEF3C7))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                    if (!ExpandedDiagramView(visualKey = visualKey, lang = lang, modifier = Modifier.fillMaxWidth().weight(1f, fill = false))) {
                        SkinEyeSchematicCanvas(lang, Modifier.fillMaxWidth())
                    }
                }
            } else if (!ExpandedDiagramView(visualKey = visualKey, lang = lang, modifier = modifier)) {
                SkinEyeSchematicCanvas(lang, modifier)
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun DiagramLabelLegend(items: List<Pair<Color, String>>) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items.forEach { (color, text) ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Box(
                    modifier = Modifier
                        .height(9.dp)
                        .background(color, RoundedCornerShape(50))
                        .padding(horizontal = 4.5.dp)
                )
                Text(text = text, style = MaterialTheme.typography.labelSmall, color = Color(0xFF1E293B), fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun BrainSchematicCanvas(lang: AppLanguage, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f - 6f
            // Brainstem
            drawRoundRect(
                color = Color(0xFFCBD5E1),
                topLeft = Offset(cx + w * 0.01f, cy + h * 0.2f),
                size = Size(w * 0.09f, h * 0.3f),
                cornerRadius = CornerRadius(20f, 20f)
            )
            // Cerebellum
            drawOval(
                color = Color(0xFFFDBA74),
                topLeft = Offset(cx + w * 0.06f, cy + h * 0.08f),
                size = Size(w * 0.22f, h * 0.26f)
            )
            // Frontal lobe
            drawOval(
                color = Color(0xFF93C5FD),
                topLeft = Offset(cx - w * 0.30f, cy - h * 0.32f),
                size = Size(w * 0.34f, h * 0.44f)
            )
            // Parietal lobe
            drawOval(
                color = Color(0xFF6EE7B7),
                topLeft = Offset(cx - w * 0.02f, cy - h * 0.36f),
                size = Size(w * 0.26f, h * 0.34f)
            )
            // Temporal lobe
            drawOval(
                color = Color(0xFFFDE68A),
                topLeft = Offset(cx - w * 0.14f, cy - h * 0.02f),
                size = Size(w * 0.32f, h * 0.24f)
            )
            // Occipital lobe
            drawOval(
                color = Color(0xFFC4B5FD),
                topLeft = Offset(cx + w * 0.12f, cy - h * 0.18f),
                size = Size(w * 0.20f, h * 0.30f)
            )
            // Subtle gyri contour lines
            val sulci = Path().apply {
                moveTo(cx - w * 0.22f, cy - h * 0.12f)
                cubicTo(cx - w * 0.10f, cy - h * 0.24f, cx + w * 0.02f, cy - h * 0.08f, cx + w * 0.14f, cy - h * 0.14f)
            }
            drawPath(sulci, color = Color(0xFF334155).copy(alpha = 0.28f), style = Stroke(width = 4f, cap = StrokeCap.Round))
        }
        DiagramLabelLegend(
            listOf(
                Color(0xFF3B82F6) to if (lang == AppLanguage.PS) "مخکینۍ برخه" else "Frontal",
                Color(0xFF10B981) to if (lang == AppLanguage.PS) "پورتنۍ برخه" else "Parietal",
                Color(0xFFF59E0B) to if (lang == AppLanguage.PS) "اړخ برخه" else "Temporal",
                Color(0xFF8B5CF6) to if (lang == AppLanguage.PS) "شاته برخه" else "Occipital"
            )
        )
    }
}

@Composable
fun KidneySchematicCanvas(lang: AppLanguage, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f
            // Left & right kidney silhouettes
            drawOval(Color(0xFFB91C1C).copy(alpha = 0.85f), Offset(cx - 125f, cy - 68f), Size(92f, 136f))
            drawOval(Color(0xFFFCA5A5), Offset(cx - 108f, cy - 48f), Size(58f, 96f))
            drawOval(Color(0xFFDC2626).copy(alpha = 0.9f), Offset(cx + 35f, cy - 58f), Size(92f, 136f))
            drawOval(Color(0xFFFCA5A5), Offset(cx + 52f, cy - 38f), Size(58f, 96f))
            // Aorta & IVC
            drawLine(Color(0xFFEF4444), Offset(cx - 10f, 16f), Offset(cx - 10f, h - 18f), strokeWidth = 14f)
            drawLine(Color(0xFF2563EB), Offset(cx + 12f, 16f), Offset(cx + 12f, h - 18f), strokeWidth = 14f)
            // Renal vessels
            drawLine(Color(0xFFEF4444), Offset(cx - 10f, cy), Offset(cx - 48f, cy), strokeWidth = 8f)
            drawLine(Color(0xFFEF4444), Offset(cx - 10f, cy + 8f), Offset(cx + 42f, cy + 8f), strokeWidth = 8f)
            // Ureters
            drawLine(Color(0xFFF59E0B), Offset(cx - 58f, cy + 28f), Offset(cx - 32f, h - 10f), strokeWidth = 7f, cap = StrokeCap.Round)
            drawLine(Color(0xFFF59E0B), Offset(cx + 58f, cy + 36f), Offset(cx + 32f, h - 10f), strokeWidth = 7f, cap = StrokeCap.Round)
        }
        DiagramLabelLegend(
            listOf(
                MedCrimson to if (lang == AppLanguage.PS) "کورټیکس" else "Cortex",
                Color(0xFF2563EB) to if (lang == AppLanguage.PS) "وینا کاوا" else "IVC",
                Color(0xFFF59E0B) to if (lang == AppLanguage.PS) "یورټر" else "Ureters"
            )
        )
    }
}

@Composable
fun LiverPancreasSchematicCanvas(lang: AppLanguage, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f
            // Liver wedge
            val liver = Path().apply {
                moveTo(cx - 155f, cy - 35f)
                quadraticTo(cx - 10f, cy - 95f, cx + 115f, cy - 52f)
                quadraticTo(cx + 95f, cy + 8f, cx - 20f, cy + 8f)
                quadraticTo(cx - 115f, cy + 38f, cx - 155f, cy - 35f)
                close()
            }
            drawPath(liver, Brush.linearGradient(listOf(Color(0xFF9A3412), Color(0xFFEA580C))))
            // Gallbladder
            drawOval(Color(0xFF10B981), Offset(cx - 48f, cy + 8f), Size(38f, 52f))
            // Pancreas
            drawRoundRect(Color(0xFFFCD34D), Offset(cx - 18f, cy + 32f), Size(148f, 32f), CornerRadius(18f, 18f))
            // Biliary duct
            drawLine(Color(0xFF047857), Offset(cx - 28f, cy + 20f), Offset(cx - 28f, cy + 78f), strokeWidth = 7f, cap = StrokeCap.Round)
        }
        DiagramLabelLegend(
            listOf(
                Color(0xFFEA580C) to if (lang == AppLanguage.PS) "ځیګر" else "Liver",
                MedEmerald to if (lang == AppLanguage.PS) "تریخی" else "Gallbladder",
                Color(0xFFF59E0B) to if (lang == AppLanguage.PS) "پانقراس" else "Pancreas"
            )
        )
    }
}

@Composable
fun DigestiveSchematicCanvas(lang: AppLanguage, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f
            // Esophagus
            drawLine(Color(0xFFFB7185), Offset(cx - 10f, 12f), Offset(cx - 10f, 52f), strokeWidth = 14f, cap = StrokeCap.Round)
            // Stomach J
            val stomach = Path().apply {
                moveTo(cx - 10f, 50f)
                cubicTo(cx + 55f, 38f, cx + 68f, 108f, cx - 22f, 92f)
                quadraticTo(cx - 58f, 82f, cx - 35f, 56f)
                close()
            }
            drawPath(stomach, Color(0xFFF43F5E))
            // Colon frame
            val colon = Path().apply {
                moveTo(cx - 90f, h - 22f)
                lineTo(cx - 90f, 110f)
                lineTo(cx + 90f, 110f)
                lineTo(cx + 90f, h - 24f)
                lineTo(cx, h - 24f)
            }
            drawPath(colon, Color(0xFFD97706), style = Stroke(width = 18f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            // Small bowel coils
            for (row in 0..2) {
                val y = 128f + row * 12f
                drawLine(Color(0xFFFDA4AF), Offset(cx - 58f, y), Offset(cx + 58f, y), strokeWidth = 9f, cap = StrokeCap.Round)
            }
        }
        DiagramLabelLegend(
            listOf(
                Color(0xFFF43F5E) to if (lang == AppLanguage.PS) "معده" else "Stomach",
                Color(0xFFD97706) to if (lang == AppLanguage.PS) "لویه کولمه" else "Colon",
                Color(0xFFFDA4AF) to if (lang == AppLanguage.PS) "وړې کولمې" else "Small Bowel"
            )
        )
    }
}

@Composable
fun SkeletonSchematicCanvas(lang: AppLanguage, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(175.dp)) {
            val cx = size.width / 2f
            val bone = Color(0xFF475569)
            drawCircle(bone, radius = 22f, center = Offset(cx, 32f), style = Stroke(width = 6f))
            drawLine(bone, Offset(cx, 54f), Offset(cx, 116f), strokeWidth = 9f, cap = StrokeCap.Round)
            // Rib cage arcs
            for (i in 0..3) {
                drawOval(bone, Offset(cx - 34f + i * 2f, 60f + i * 11f), Size(68f - i * 4f, 12f), style = Stroke(width = 3.5f))
            }
            // Shoulders & arms
            drawLine(bone, Offset(cx - 48f, 62f), Offset(cx + 48f, 62f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(bone, Offset(cx - 48f, 62f), Offset(cx - 64f, 124f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(bone, Offset(cx + 48f, 62f), Offset(cx + 64f, 124f), strokeWidth = 6f, cap = StrokeCap.Round)
            // Pelvis & legs
            drawOval(bone, Offset(cx - 28f, 108f), Size(56f, 20f), style = Stroke(width = 5f))
            drawLine(bone, Offset(cx - 22f, 124f), Offset(cx - 28f, 165f), strokeWidth = 7f, cap = StrokeCap.Round)
            drawLine(bone, Offset(cx + 22f, 124f), Offset(cx + 28f, 165f), strokeWidth = 7f, cap = StrokeCap.Round)
        }
        DiagramLabelLegend(
            listOf(
                Color(0xFF475569) to if (lang == AppLanguage.PS) "محوري (۸۰ هډوکي)" else "Axial (80)",
                MedPrimaryBlue to if (lang == AppLanguage.PS) "اړخیز (۱۲۶ هډوکي)" else "Appendicular (126)"
            )
        )
    }
}

@Composable
fun SkinEyeSchematicCanvas(lang: AppLanguage, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(modifier = Modifier.fillMaxWidth().height(165.dp)) {
            val w = size.width; val h = size.height
            drawRect(Color(0xFFFDE68A), Offset(24f, 24f), Size(w - 48f, 34f))
            drawRect(Color(0xFFFCA5A5), Offset(24f, 58f), Size(w - 48f, 52f))
            drawRect(Color(0xFFFECACA), Offset(24f, 110f), Size(w - 48f, h - 128f))
            // Subtle vessel in dermis
            drawLine(MedCrimson, Offset(40f, 84f), Offset(w - 40f, 84f), strokeWidth = 4f)
            drawLine(MedAzure, Offset(40f, 94f), Offset(w - 40f, 94f), strokeWidth = 4f)
        }
        DiagramLabelLegend(
            listOf(
                Color(0xFFF59E0B) to if (lang == AppLanguage.PS) "ایپیډرمس" else "Epidermis",
                MedCrimson to if (lang == AppLanguage.PS) "ډرمس" else "Dermis",
                Color(0xFFFCA5A5) to if (lang == AppLanguage.PS) "هایپوډرمس" else "Hypodermis"
            )
        )
    }
}

/**
 * Generates mathematically realistic ECG waveform voltage at phase t in [0..1)
 */
fun ecgSample(t: Float, rhythm: EcgRhythmType): Float {
    val x = ((t % 1f) + 1f) % 1f
    fun gauss(mu: Float, sigma: Float, amp: Float): Float {
        val d = x - mu
        return (amp * exp(-(d * d) / (2f * sigma * sigma)))
    }
    return when (rhythm) {
        EcgRhythmType.NORMAL_SINUS, EcgRhythmType.SINUS_BRADY, EcgRhythmType.SINUS_TACHY -> {
            gauss(0.18f, 0.028f, 0.18f) +      // P wave
                gauss(0.32f, 0.010f, -0.15f) + // Q
                gauss(0.35f, 0.012f, 1.05f) +  // R
                gauss(0.38f, 0.011f, -0.28f) + // S
                gauss(0.58f, 0.048f, 0.28f)    // T
        }
        EcgRhythmType.AFIB -> {
            val fib = 0.06f * sin(x * 26f * PI.toFloat()) + 0.04f * sin(x * 41f * PI.toFloat())
            val beat = if (x < 0.7f) {
                gauss(0.28f, 0.012f, 1.0f) + gauss(0.31f, 0.011f, -0.24f) + gauss(0.50f, 0.045f, 0.24f)
            } else 0f
            fib + beat
        }
        EcgRhythmType.VTACH -> {
            (sin(x * 6f * PI.toFloat()) * 0.78f) + (sin(x * 12f * PI.toFloat()) * 0.14f)
        }
        EcgRhythmType.VFIB -> {
            0.38f * sin(x * 15f * PI.toFloat()) +
                0.28f * sin(x * 23f * PI.toFloat() + 1.2f) +
                0.18f * sin(x * 37f * PI.toFloat() + 0.4f)
        }
        EcgRhythmType.STEMI -> {
            gauss(0.16f, 0.026f, 0.16f) +
                gauss(0.30f, 0.012f, -0.18f) +
                gauss(0.33f, 0.014f, 0.95f) +
                gauss(0.45f, 0.065f, 0.56f) + // Marked ST elevation + hyperacute T
                gauss(0.56f, 0.048f, 0.34f)
        }
    }
}

@Composable
fun EcgGraphStrip(
    rhythm: EcgRhythmType,
    heightDp: Int = 150,
    isLive: Boolean = false,
    darkMonitorStyle: Boolean = false,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "ecg_scroll")
    val scrollPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ecg_phase"
    )
    val phase = if (isLive) scrollPhase else 0f
    val bg = if (darkMonitorStyle) MonitorBg else Color(0xFFFFF5F5)
    val minorGrid = if (darkMonitorStyle) MonitorGrid else Color(0xFFFECACA)
    val majorGrid = if (darkMonitorStyle) MonitorGrid.copy(alpha = 0.95f) else Color(0xFFFCA5A5)
    val waveColor = if (darkMonitorStyle) MonitorEcgGreen else Color(0xFF0F172A)

    val cycles = when (rhythm) {
        EcgRhythmType.SINUS_BRADY -> 2.1f
        EcgRhythmType.SINUS_TACHY -> 4.6f
        EcgRhythmType.VTACH -> 3.0f
        else -> 3.1f
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
            .background(bg, RoundedCornerShape(14.dp))
    ) {
        val w = size.width
        val h = size.height
        val minorStep = 18f
        var gx = 0f
        var idx = 0
        while (gx < w) {
            drawLine(if (idx % 5 == 0) majorGrid else minorGrid, Offset(gx, 0f), Offset(gx, h), strokeWidth = if (idx % 5 == 0) 1.6f else 0.8f)
            gx += minorStep; idx++
        }
        var gy = 0f
        idx = 0
        while (gy < h) {
            drawLine(if (idx % 5 == 0) majorGrid else minorGrid, Offset(0f, gy), Offset(w, gy), strokeWidth = if (idx % 5 == 0) 1.6f else 0.8f)
            gy += minorStep; idx++
        }

        val midY = h * 0.62f
        val amp = h * 0.38f
        val path = Path()
        val samples = 220
        for (i in 0..samples) {
            val frac = i.toFloat() / samples
            val x = frac * w
            val y = midY - ecgSample(frac * cycles + phase * cycles, rhythm) * amp
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, color = waveColor, style = Stroke(width = 3.5f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun AnimatedPatientWave(
    isSpo2: Boolean,
    running: Boolean,
    rateFactor: Float,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "vitals_wave")
    val scroll by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(4000, easing = LinearEasing), RepeatMode.Restart),
        label = "vital_scroll"
    )
    val phase = if (running) scroll else 0f
    val color = if (isSpo2) MonitorSpo2Cyan else MonitorRespYellow

    Canvas(modifier = modifier.fillMaxWidth().height(54.dp)) {
        val w = size.width; val h = size.height
        val midY = h * 0.55f
        val path = Path()
        val samples = 140
        for (i in 0..samples) {
            val f = i.toFloat() / samples
            val t = f * rateFactor + phase * rateFactor
            val valY = if (isSpo2) {
                val u = t % 1f
                (sin(u * 2f * PI.toFloat()) * 0.5f + sin(u * 4f * PI.toFloat() - 0.8f) * 0.25f) * 0.72f
            } else {
                sin(t * 2f * PI.toFloat()) * 0.65f
            }
            val x = f * w
            val y = midY - valY * (h * 0.42f)
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, color = color, style = Stroke(width = 3f, cap = StrokeCap.Round))
    }
}

@Composable
fun BrandEmblem(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 6.dp
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_dawoodzai_emblem),
            contentDescription = "Dawoodzai Medical Academy Logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}
