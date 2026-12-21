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
import androidx.compose.ui.graphics.StrokeJoin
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
 * Pack 3 of original, memory-light Jetpack Compose Canvas medical diagrams (15 diagrams).
 * Covers Histology, ECG patterns, 14 Body Systems overview, Cell Organelles, Gram Stain,
 * Immune Response, Coagulation Cascade, Imaging Modalities, Auscultation Sites, Wound Healing,
 * Fluid Compartments, PPE/Asepsis, Medical Equipment, Muscle Types, and Spleen/Lymph.
 */
@Composable
fun ExpandedDiagramsPack3View(
    visualKey: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier
): Boolean {
    when (visualKey) {
        "diagram_histology_epithelia" -> HistologyEpitheliaDiagram(lang, modifier)
        "diagram_ecg_patterns" -> EcgPatternsDiagram(lang, modifier)
        "diagram_body_systems" -> BodySystemsOverviewDiagram(lang, modifier)
        "diagram_cell_organelles" -> CellOrganellesDiagram(lang, modifier)
        "diagram_gram_stain" -> GramStainCompareDiagram(lang, modifier)
        "diagram_immune_response" -> ImmuneResponseDiagram(lang, modifier)
        "diagram_coagulation" -> CoagulationCascadeDiagram(lang, modifier)
        "diagram_imaging_compare" -> ImagingModalitiesDiagram(lang, modifier)
        "diagram_auscultation_sites" -> AuscultationSitesDiagram(lang, modifier)
        "diagram_wound_healing" -> WoundHealingDiagram(lang, modifier)
        "diagram_fluid_compartments" -> FluidCompartmentsDiagram(lang, modifier)
        "diagram_ppe_asepsis" -> PpeAsepsisDiagram(lang, modifier)
        "diagram_medical_equipment" -> MedicalEquipmentDiagram(lang, modifier)
        "diagram_muscle_types" -> MuscleTypesDiagram(lang, modifier)
        "diagram_spleen_lymph" -> SpleenLymphDiagram(lang, modifier)
        else -> return ExpandedDiagramsPack4View(visualKey, lang, modifier)
    }
    return true
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LegendRow3(items: List<Pair<Color, String>>) {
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
private fun HistologyEpitheliaDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFF7ED))) {
        Canvas(Modifier.fillMaxWidth().height(165.dp)) {
            val w = size.width; val baseY = size.height * 0.72f
            // Basement membrane
            drawLine(Color(0xFF78350F), Offset(16f, baseY), Offset(w - 16f, baseY), strokeWidth = 5f)
            // Squamous (flat cells)
            for (i in 0..2) {
                val x = w * 0.05f + i * (w * 0.08f)
                drawRoundRect(Color(0xFFFED7AA), Offset(x, baseY - 22f), Size(w * 0.072f, 20f), CornerRadius(10f, 10f))
                drawCircle(MedIndigo, 5f, Offset(x + w * 0.036f, baseY - 12f))
            }
            // Cuboidal
            for (i in 0..2) {
                val x = w * 0.36f + i * (w * 0.075f)
                drawRoundRect(Color(0xFFBFDBFE), Offset(x, baseY - 46f), Size(w * 0.068f, 44f), CornerRadius(8f, 8f))
                drawCircle(MedPrimaryBlue, 8f, Offset(x + w * 0.034f, baseY - 24f))
            }
            // Columnar with cilia
            for (i in 0..2) {
                val x = w * 0.67f + i * (w * 0.085f)
                drawRoundRect(Color(0xFFA7F3D0), Offset(x, baseY - 82f), Size(w * 0.075f, 80f), CornerRadius(8f, 8f))
                drawOval(MedEmeraldDark, Offset(x + w * 0.024f, baseY - 34f), Size(14f, 22f))
                for (c in 0..3) {
                    val cx = x + 6f + c * (w * 0.017f)
                    drawLine(MedEmeraldDark, Offset(cx, baseY - 82f), Offset(cx + 3f, baseY - 94f), strokeWidth = 2.5f)
                }
            }
        }
        LegendRow3(
            listOf(
                Color(0xFFEA580C) to if (isPs) "سکومس (الویولي/پوستکی)" else "Squamous (Alveoli)",
                MedPrimaryBlue to if (isPs) "مکعبي (پښتورګي/غدې)" else "Cuboidal (Tubules/Glands)",
                MedEmeraldDark to if (isPs) "مژک لرونکی ستني (سږي)" else "Ciliated Columnar (Airways)"
            )
        )
    }
}

@Composable
private fun EcgPatternsDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFF0F172A))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            // Grid lines
            var gx = 0f
            while (gx < w) { drawLine(Color(0xFF1E293B), Offset(gx, 0f), Offset(gx, h), 1f); gx += 24f }
            var gy = 0f
            while (gy < h) { drawLine(Color(0xFF1E293B), Offset(0f, gy), Offset(w, gy), 1f); gy += 24f }
            // Row 1: Normal Sinus
            val y1 = h * 0.25f
            val nPath = Path().apply {
                moveTo(16f, y1)
                for (b in 0..2) {
                    val ox = 16f + b * (w * 0.30f)
                    lineTo(ox + 22f, y1); lineTo(ox + 34f, y1 - 12f); lineTo(ox + 46f, y1)
                    lineTo(ox + 58f, y1); lineTo(ox + 66f, y1 + 10f); lineTo(ox + 76f, y1 - 40f); lineTo(ox + 86f, y1 + 14f); lineTo(ox + 94f, y1)
                    lineTo(ox + 116f, y1); lineTo(ox + 132f, y1 - 16f); lineTo(ox + 148f, y1); lineTo(ox + w * 0.28f, y1)
                }
            }
            drawPath(nPath, MedEmerald, style = Stroke(3.5f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            // Row 2: STEMI ST Elevation
            val y2 = h * 0.72f
            val sPath = Path().apply {
                moveTo(16f, y2)
                for (b in 0..2) {
                    val ox = 16f + b * (w * 0.30f)
                    lineTo(ox + 24f, y2); lineTo(ox + 36f, y2 - 10f); lineTo(ox + 48f, y2)
                    lineTo(ox + 60f, y2 + 10f); lineTo(ox + 72f, y2 - 42f); lineTo(ox + 82f, y2 - 22f)
                    lineTo(ox + 124f, y2 - 20f); lineTo(ox + 142f, y2); lineTo(ox + w * 0.28f, y2)
                }
            }
            drawPath(sPath, MedCrimson, style = Stroke(4f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        Row(Modifier.fillMaxWidth().background(Color(0xFFF1F5F9))) {
            LegendRow3(
                listOf(
                    MedEmeraldDark to if (isPs) "عادي ساینس ریتم (NSR)" else "Normal Sinus Rhythm",
                    MedCrimson to if (isPs) "د زړه سکته (STEMI لوړ ST)" else "STEMI (ST-Segment Elevation)"
                )
            )
        }
    }
}

@Composable
private fun BodySystemsOverviewDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val cols = 7; val pad = 16f; val gap = 10f
            val cardW = (size.width - pad * 2 - gap * (cols - 1)) / cols
            val colors = listOf(MedCrimson, MedAzure, MedIndigo, MedAmber, MedEmeraldDark, Color(0xFF64748B), MedPrimaryBlue)
            for (r in 0..1) {
                for (c in 0 until cols) {
                    val idx = r * cols + c
                    val x = pad + c * (cardW + gap)
                    val y = 18f + r * 76f
                    drawRoundRect(colors[(idx) % colors.size].copy(alpha = 0.2f), Offset(x, y), Size(cardW, 62f), CornerRadius(12f, 12f))
                    drawRoundRect(colors[(idx) % colors.size], Offset(x, y), Size(cardW, 62f), CornerRadius(12f, 12f), style = Stroke(2.5f))
                    drawCircle(colors[(idx) % colors.size], 13f, Offset(x + cardW / 2f, y + 31f))
                }
            }
        }
        LegendRow3(
            listOf(
                MedCrimson to if (isPs) "۱۴ انساني سیستمونه" else "14 Organ Systems",
                MedPrimaryBlue to if (isPs) "۲۵ تفصیلي غړي" else "25 Illustrated Organs",
                MedEmeraldDark to if (isPs) "اناتومي + فزیولوژي + هسټولوژي" else "Anatomy + Physiology + Histology"
            )
        )
    }
}

@Composable
private fun CellOrganellesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFEEF2FF))) {
        Canvas(Modifier.fillMaxWidth().height(170.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f
            drawOval(Color(0xFFC7D2FE), Offset(cx - 150f, cy - 68f), Size(300f, 136f))
            drawOval(MedIndigo, Offset(cx - 150f, cy - 68f), Size(300f, 136f), style = Stroke(6f))
            // Nucleus & nucleolus
            drawCircle(MedPrimaryBlue.copy(alpha = 0.3f), 36f, Offset(cx - 32f, cy))
            drawCircle(MedPrimaryBlue, 36f, Offset(cx - 32f, cy), style = Stroke(4f))
            drawCircle(Color(0xFF1E3A8A), 14f, Offset(cx - 32f, cy))
            // Mitochondria
            drawOval(MedCrimson, Offset(cx + 42f, cy - 38f), Size(54f, 26f))
            drawOval(MedCrimson, Offset(cx + 30f, cy + 16f), Size(50f, 24f))
            // Golgi & ER wavy lines
            val er = Path().apply {
                moveTo(cx - 95f, cy - 28f); cubicTo(cx - 115f, cy - 10f, cx - 95f, cy + 10f, cx - 112f, cy + 28f)
            }
            drawPath(er, MedEmeraldDark, style = Stroke(5f, cap = StrokeCap.Round))
            // Ribosomes dots
            listOf(Offset(cx - 6f, cy - 42f), Offset(cx + 12f, cy + 38f), Offset(cx - 72f, cy + 32f), Offset(cx + 98f, cy + 2f)).forEach {
                drawCircle(MedAmber, 5f, it)
            }
        }
        LegendRow3(
            listOf(
                MedPrimaryBlue to if (isPs) "هسته (DNA)" else "Nucleus (DNA)",
                MedCrimson to if (isPs) "مایتوکونډریا (ATP)" else "Mitochondria (ATP)",
                MedEmeraldDark to if (isPs) "ER / ګولجي" else "ER & Golgi",
                MedAmber to if (isPs) "رایبوزومونه (پروټین)" else "Ribosomes"
            )
        )
    }
}

@Composable
private fun GramStainCompareDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val mid = size.width / 2f
            // Gram Positive (Thick purple peptidoglycan)
            drawRoundRect(Color(0xFF7E22CE), Offset(mid * 0.2f, 28f), Size(mid * 0.6f, 44f), CornerRadius(8f, 8f))
            drawRoundRect(Color(0xFF10B981), Offset(mid * 0.2f, 84f), Size(mid * 0.6f, 18f), CornerRadius(6f, 6f))
            // Gram Negative (Outer LPS + Thin pink wall + Plasma)
            drawRoundRect(Color(0xFFDB2777), Offset(mid + mid * 0.2f, 28f), Size(mid * 0.6f, 20f), CornerRadius(6f, 6f))
            drawRoundRect(Color(0xFFC084FC), Offset(mid + mid * 0.2f, 56f), Size(mid * 0.6f, 12f), CornerRadius(4f, 4f))
            drawRoundRect(Color(0xFF10B981), Offset(mid + mid * 0.2f, 84f), Size(mid * 0.6f, 18f), CornerRadius(6f, 6f))
            // Divider
            drawLine(Color(0xFFCBD5E1), Offset(mid, 16f), Offset(mid, 130f), strokeWidth = 2f)
        }
        LegendRow3(
            listOf(
                Color(0xFF7E22CE) to if (isPs) "ګرام مثبت (بنفش، پنډ دیوال)" else "Gram+ (Purple, Thick PG)",
                Color(0xFFDB2777) to if (isPs) "ګرام منفي (ګلابي، LPS پوښ)" else "Gram− (Pink, Outer LPS)",
                Color(0xFF10B981) to if (isPs) "د پلازما غشا" else "Plasma Membrane"
            )
        )
    }
}

@Composable
private fun ImmuneResponseDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFECFDF5))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val y = size.height / 2f; val step = size.width / 4f
            val cols = listOf(MedCrimson, MedAmber, MedPrimaryBlue, MedEmeraldDark)
            for (i in 0..3) {
                val x = step * i + step * 0.5f
                drawCircle(cols[i].copy(alpha = 0.22f), 36f, Offset(x, y))
                drawCircle(cols[i], 36f, Offset(x, y), style = Stroke(4f))
                drawCircle(cols[i], 12f, Offset(x, y))
                if (i < 3) drawLine(Color(0xFF475569), Offset(x + 40f, y), Offset(x + step - 40f, y), strokeWidth = 4f)
            }
        }
        LegendRow3(
            listOf(
                MedCrimson to if (isPs) "میکروب / انټيجن" else "Pathogen / Antigen",
                MedAmber to if (isPs) "مایکروفاژ" else "Macrophage (APC)",
                MedPrimaryBlue to if (isPs) "T / B حجرې" else "T & B Lymphocytes",
                MedEmeraldDark to if (isPs) "انټي باډي / حافظه" else "Antibodies & Memory"
            )
        )
    }
}

@Composable
private fun CoagulationCascadeDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFEF2F2))) {
        Canvas(Modifier.fillMaxWidth().height(165.dp)) {
            val w = size.width; val cx = w / 2f
            drawRoundRect(MedPrimaryBlue.copy(alpha = 0.2f), Offset(w * 0.1f, 20f), Size(w * 0.3f, 36f), CornerRadius(10f, 10f))
            drawRoundRect(MedIndigo.copy(alpha = 0.2f), Offset(w * 0.6f, 20f), Size(w * 0.3f, 36f), CornerRadius(10f, 10f))
            drawLine(MedPrimaryBlue, Offset(w * 0.25f, 56f), Offset(cx - 20f, 88f), 4f)
            drawLine(MedIndigo, Offset(w * 0.75f, 56f), Offset(cx + 20f, 88f), 4f)
            drawRoundRect(MedAmber.copy(alpha = 0.3f), Offset(cx - 75f, 84f), Size(150f, 30f), CornerRadius(10f, 10f))
            drawLine(MedCrimson, Offset(cx, 114f), Offset(cx, 128f), 4f)
            drawRoundRect(MedCrimson, Offset(cx - 88f, 128f), Size(176f, 26f), CornerRadius(10f, 10f))
        }
        LegendRow3(
            listOf(
                MedPrimaryBlue to if (isPs) "داخلي (aPTT — هیپارین)" else "Intrinsic (aPTT)",
                MedIndigo to if (isPs) "خارجي (PT/INR — وارفارین)" else "Extrinsic (PT/INR)",
                MedAmber to if (isPs) "ګډه لاره (فکټر X)" else "Common (Factor Xa → IIa)",
                MedCrimson to if (isPs) "فایبرین لخته" else "Stable Fibrin Clot"
            )
        )
    }
}

@Composable
private fun ImagingModalitiesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF1F5F9))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val w = size.width / 4f
            val palette = listOf(Color(0xFF334155), Color(0xFF0EA5E9), Color(0xFF10B981), Color(0xFF6366F1))
            for (i in 0..3) {
                val x = i * w + 16f
                drawRoundRect(palette[i].copy(alpha = 0.16f), Offset(x, 18f), Size(w - 32f, 118f), CornerRadius(14f, 14f))
                drawCircle(palette[i], 24f, Offset(x + (w - 32f) / 2f, 74f), style = Stroke(5f))
                drawCircle(palette[i], 8f, Offset(x + (w - 32f) / 2f, 74f))
            }
        }
        LegendRow3(
            listOf(
                Color(0xFF334155) to if (isPs) "اکسرې (هډوکي/سږي)" else "X-Ray (Bone/Chest)",
                MedAzure to if (isPs) "CT سکین (وړانګې)" else "CT (Rapid Slices)",
                MedEmeraldDark to if (isPs) "الټراساونډ (بې وړانګو)" else "Ultrasound (Zero Rad)",
                MedIndigo to if (isPs) "MRI (مغز/نرم نسج)" else "MRI (Soft Tissue)"
            )
        )
    }
}

@Composable
private fun AuscultationSitesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(165.dp)) {
            val cx = size.width / 2f
            // Torso outline
            drawRoundRect(Color(0xFFE0F2FE), Offset(cx - 88f, 16f), Size(176f, 134f), CornerRadius(32f, 32f))
            drawRoundRect(MedPrimaryBlue, Offset(cx - 88f, 16f), Size(176f, 134f), CornerRadius(32f, 32f), style = Stroke(3f))
            // Aortic, Pulmonic, Erb, Tricuspid, Mitral
            listOf(
                Offset(cx - 26f, 44f) to MedCrimson,
                Offset(cx + 26f, 44f) to MedAzure,
                Offset(cx + 28f, 72f) to MedIndigo,
                Offset(cx + 12f, 102f) to MedEmeraldDark,
                Offset(cx + 50f, 118f) to MedAmber
            ).forEach { (pt, col) ->
                drawCircle(col, 12f, pt)
                drawCircle(Color.White, 4f, pt)
            }
        }
        LegendRow3(
            listOf(
                MedCrimson to if (isPs) "ایورټیک (ښي ۲ ICS)" else "Aortic (R 2nd ICS)",
                MedAzure to if (isPs) "پلمونیک (کیڼ ۲ ICS)" else "Pulmonic (L 2nd)",
                MedEmeraldDark to if (isPs) "ټرای کسپډ" else "Tricuspid (L 4th)",
                MedAmber to if (isPs) "میټرل (اپیکس ۵ ICS)" else "Mitral (Apex 5th)"
            )
        )
    }
}

@Composable
private fun WoundHealingDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFFBEB))) {
        Canvas(Modifier.fillMaxWidth().height(145.dp)) {
            val w = size.width / 4f; val y = size.height / 2f
            listOf(MedCrimson, MedAmber, MedAzure, MedEmeraldDark).forEachIndexed { i, col ->
                val x = i * w + w * 0.5f
                drawRoundRect(col.copy(alpha = 0.22f), Offset(x - 42f, y - 34f), Size(84f, 68f), CornerRadius(14f, 14f))
                drawRoundRect(col, Offset(x - 42f, y - 34f), Size(84f, 68f), CornerRadius(14f, 14f), style = Stroke(3f))
                if (i < 3) drawLine(Color(0xFF64748B), Offset(x + 44f, y), Offset(x + w - 44f, y), strokeWidth = 3f)
            }
        }
        LegendRow3(
            listOf(
                MedCrimson to if (isPs) "۱. د وینې بندښت" else "1. Hemostasis",
                MedAmber to if (isPs) "۲. التهاب" else "2. Inflammation",
                MedAzure to if (isPs) "۳. بیا جوړښت" else "3. Proliferation",
                MedEmeraldDark to if (isPs) "۴. کلکېدل" else "4. Remodeling"
            )
        )
    }
}

@Composable
private fun FluidCompartmentsDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFE0F2FE))) {
        Canvas(Modifier.fillMaxWidth().height(145.dp)) {
            val pad = 20f; val totalW = size.width - pad * 2
            val icfW = totalW * 0.65f; val isfW = totalW * 0.26f; val plsW = totalW * 0.09f
            drawRoundRect(MedPrimaryBlue, Offset(pad, 36f), Size(icfW, 74f), CornerRadius(12f, 12f))
            drawRoundRect(MedAzure, Offset(pad + icfW + 4f, 36f), Size(isfW - 4f, 74f), CornerRadius(10f, 10f))
            drawRoundRect(MedCrimson, Offset(pad + icfW + isfW + 4f, 36f), Size(plsW - 4f, 74f), CornerRadius(8f, 8f))
        }
        LegendRow3(
            listOf(
                MedPrimaryBlue to if (isPs) "د حجرو دننه (~۲/۳)" else "ICF (~67% / 28 L)",
                MedAzure to if (isPs) "د حجرو منځ کې (~۲۵٪)" else "Interstitial (~25%)",
                MedCrimson to if (isPs) "پلازما (~۸٪)" else "Plasma (~8% / 3 L)"
            )
        )
    }
}

@Composable
private fun PpeAsepsisDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFECFDF5))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val step = size.width / 4f
            listOf(MedPrimaryBlue, MedAzure, MedAmber, MedEmeraldDark).forEachIndexed { i, col ->
                val cx = step * i + step * 0.5f
                drawCircle(col, 28f, Offset(cx, 62f), style = Stroke(5f))
                drawCircle(col.copy(alpha = 0.25f), 20f, Offset(cx, 62f))
                drawLine(col, Offset(cx - 16f, 112f), Offset(cx + 16f, 112f), strokeWidth = 6f, cap = StrokeCap.Round)
            }
        }
        LegendRow3(
            listOf(
                MedPrimaryBlue to if (isPs) "۱. چپن (Gown)" else "1. Gown",
                MedAzure to if (isPs) "۲. ماسک / N95" else "2. Mask / N95",
                MedAmber to if (isPs) "۳. عینکې" else "3. Eye Protection",
                MedEmeraldDark to if (isPs) "۴. دستکشې" else "4. Gloves"
            )
        )
    }
}

@Composable
private fun MedicalEquipmentDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val w = size.width / 3f
            // Stethoscope icon
            val s1 = w * 0.5f
            drawCircle(MedPrimaryBlue, 22f, Offset(s1, 96f), style = Stroke(6f))
            drawArc(MedPrimaryBlue, 180f, 180f, false, Offset(s1 - 24f, 34f), Size(48f, 40f), style = Stroke(6f))
            // Pulse oximeter
            val s2 = w * 1.5f
            drawRoundRect(MedIndigo, Offset(s2 - 28f, 44f), Size(56f, 68f), CornerRadius(12f, 12f), style = Stroke(5f))
            drawRoundRect(Color(0xFF0F172A), Offset(s2 - 20f, 54f), Size(40f, 26f), CornerRadius(6f, 6f))
            // BP Cuff
            val s3 = w * 2.5f
            drawCircle(MedCrimson, 28f, Offset(s3, 78f), style = Stroke(6f))
            drawLine(MedCrimson, Offset(s3, 78f), Offset(s3 + 16f, 62f), strokeWidth = 4f, cap = StrokeCap.Round)
        }
        LegendRow3(
            listOf(
                MedPrimaryBlue to if (isPs) "سټیټوسکوپ" else "Stethoscope",
                MedIndigo to if (isPs) "پلس اکسیمیټر (SpO2)" else "Pulse Oximeter",
                MedCrimson to if (isPs) "فشار اله (BP Cuff)" else "Sphygmomanometer"
            )
        )
    }
}

@Composable
private fun MuscleTypesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFEF2F2))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val w = size.width / 3f
            // Skeletal (striated parallel)
            for (r in 0..2) {
                drawRoundRect(MedCrimson.copy(alpha = 0.7f), Offset(18f, 26f + r * 36f), Size(w - 36f, 24f), CornerRadius(6f, 6f))
                for (s in 0..5) drawLine(Color.White.copy(alpha = 0.55f), Offset(28f + s * 16f, 26f + r * 36f), Offset(28f + s * 16f, 50f + r * 36f), 2f)
            }
            // Cardiac (branched)
            drawRoundRect(MedPrimaryBlue.copy(alpha = 0.7f), Offset(w + 18f, 36f), Size(w - 36f, 24f), CornerRadius(8f, 8f))
            drawRoundRect(MedPrimaryBlue.copy(alpha = 0.7f), Offset(w + 18f, 84f), Size(w - 36f, 24f), CornerRadius(8f, 8f))
            drawLine(MedPrimaryBlue, Offset(w * 1.5f, 56f), Offset(w * 1.5f + 18f, 88f), 14f)
            // Smooth (spindle)
            for (r in 0..2) drawOval(MedEmeraldDark.copy(alpha = 0.75f), Offset(w * 2 + 22f, 26f + r * 36f), Size(w - 44f, 24f))
        }
        LegendRow3(
            listOf(
                MedCrimson to if (isPs) "اسکلیټي (ارادي)" else "Skeletal (Voluntary)",
                MedPrimaryBlue to if (isPs) "قلبي (څانګه‌لرونکی)" else "Cardiac (Intercalated)",
                MedEmeraldDark to if (isPs) "ښویه (غیر ارادي)" else "Smooth (Involuntary)"
            )
        )
    }
}

@Composable
private fun SpleenLymphDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF5F3FF))) {
        Canvas(Modifier.fillMaxWidth().height(160.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f
            drawOval(MedIndigo.copy(alpha = 0.25f), Offset(cx - 105f, cy - 52f), Size(210f, 104f))
            drawOval(MedIndigo, Offset(cx - 105f, cy - 52f), Size(210f, 104f), style = Stroke(6f))
            // Red & white pulp
            drawCircle(MedCrimson.copy(alpha = 0.65f), 26f, Offset(cx - 42f, cy - 8f))
            drawCircle(Color.White, 16f, Offset(cx + 30f, cy + 8f))
            drawCircle(MedPrimaryBlue, 16f, Offset(cx + 30f, cy + 8f), style = Stroke(3f))
            // Vessels
            drawLine(MedCrimson, Offset(cx - 155f, cy), Offset(cx - 100f, cy), strokeWidth = 8f, cap = StrokeCap.Round)
            drawLine(MedAzure, Offset(cx - 155f, cy + 20f), Offset(cx - 100f, cy + 20f), strokeWidth = 8f, cap = StrokeCap.Round)
        }
        LegendRow3(
            listOf(
                MedCrimson to if (isPs) "سور پالپ (زړې RBC پاکوي)" else "Red Pulp (RBC Filter)",
                MedPrimaryBlue to if (isPs) "سپین پالپ (معافیت)" else "White Pulp (Immune)",
                MedIndigo to if (isPs) "د لمف تصفیه" else "Lymphatic Filtration"
            )
        )
    }
}
