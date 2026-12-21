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
 * Pack 2 of original, memory-light Jetpack Compose Canvas medical diagrams (15 diagrams).
 * Optimized for 4GB RAM Android devices (zero large bitmap allocations).
 */
@Composable
fun ExpandedDiagramsPack2View(
    visualKey: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier
): Boolean {
    when (visualKey) {
        "diagram_brain_lobes" -> BrainLobesMeningesDiagram(lang, modifier)
        "diagram_liver_biliary" -> LiverBiliaryTreeDiagram(lang, modifier)
        "diagram_coronary_vessels" -> CoronaryVesselsDiagram(lang, modifier)
        "diagram_gi_tract" -> GiTractUlcerDiagram(lang, modifier)
        "diagram_skin_layers" -> SkinLayersDiagram(lang, modifier)
        "diagram_blood_cells" -> BloodCellsDiagram(lang, modifier)
        "diagram_endocrine_axis" -> EndocrineAxisDiagram(lang, modifier)
        "diagram_repro_female" -> FemaleReproDiagram(lang, modifier)
        "diagram_repro_male" -> MaleReproDiagram(lang, modifier)
        "diagram_urinary_tract" -> UrinaryTractDiagram(lang, modifier)
        "diagram_cpr_abcde" -> AbcdeFlowDiagram(lang, modifier)
        "diagram_iv_cannula" -> IvCannulaDiagram(lang, modifier)
        "diagram_bone_joint" -> BoneJointDiagram(lang, modifier)
        "diagram_eye_ear" -> EyeEarDiagram(lang, modifier)
        "diagram_tumor_staging" -> TumorStagingDiagram(lang, modifier)
        else -> return ExpandedDiagramsPack3View(visualKey = visualKey, lang = lang, modifier = modifier)
    }
    return true
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LegendRow2(items: List<Pair<Color, String>>) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 7.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items.forEach { (color, text) ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Box(modifier = Modifier.size(9.dp).clip(CircleShape).background(color))
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF1E293B),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun BrainLobesMeningesDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f - 6f
            // Outer meninges ring (Dura / Arachnoid / Pia)
            drawOval(Color(0xFF64748B), Offset(cx - w * 0.34f, cy - h * 0.38f), Size(w * 0.68f, h * 0.66f), style = Stroke(6f))
            drawOval(Color(0xFF38BDF8), Offset(cx - w * 0.32f, cy - h * 0.35f), Size(w * 0.64f, h * 0.60f), style = Stroke(3f))
            // Frontal lobe
            drawArc(Color(0xFF60A5FA), 160f, 100f, true, Offset(cx - w * 0.30f, cy - h * 0.32f), Size(w * 0.60f, h * 0.54f))
            // Parietal lobe
            drawArc(Color(0xFF34D399), 260f, 65f, true, Offset(cx - w * 0.30f, cy - h * 0.32f), Size(w * 0.60f, h * 0.54f))
            // Occipital lobe
            drawArc(Color(0xFFF59E0B), 325f, 55f, true, Offset(cx - w * 0.30f, cy - h * 0.32f), Size(w * 0.60f, h * 0.54f))
            // Temporal lobe
            drawArc(Color(0xFFA78BFA), 20f, 140f, true, Offset(cx - w * 0.30f, cy - h * 0.32f), Size(w * 0.60f, h * 0.54f))
            // Cerebellum & brainstem
            drawOval(Color(0xFFFB923C), Offset(cx + w * 0.08f, cy + h * 0.14f), Size(w * 0.18f, h * 0.18f))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - w * 0.03f, cy + h * 0.16f), Size(w * 0.07f, h * 0.24f), CornerRadius(14f, 14f))
        }
        LegendRow2(
            listOf(
                Color(0xFF60A5FA) to (if (isPs) "مخکینۍ برخه (Frontal)" else "Frontal Lobe"),
                Color(0xFF34D399) to (if (isPs) "منځنۍ برخه (Parietal)" else "Parietal Lobe"),
                Color(0xFFF59E0B) to (if (isPs) "شاته برخه (Occipital)" else "Occipital"),
                Color(0xFFA78BFA) to (if (isPs) "څنګ برخه (Temporal)" else "Temporal"),
                Color(0xFF64748B) to (if (isPs) "پردې (Meninges)" else "Dura/Pia Meninges")
            )
        )
    }
}

@Composable
private fun LiverBiliaryTreeDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFFBEB))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f
            // Right & Left Liver Lobes
            val liver = Path().apply {
                moveTo(cx - w * 0.28f, cy - h * 0.28f)
                cubicTo(cx + w * 0.08f, cy - h * 0.42f, cx + w * 0.34f, cy - h * 0.22f, cx + w * 0.26f, cy + h * 0.06f)
                cubicTo(cx + w * 0.08f, cy + h * 0.16f, cx - w * 0.14f, cy + h * 0.20f, cx - w * 0.28f, cy - h * 0.08f)
                close()
            }
            drawPath(liver, Color(0xFFB45309).copy(alpha = 0.85f))
            // Hepatic & Common Bile Ducts
            drawLine(MedEmeraldDark, Offset(cx - w * 0.04f, cy - h * 0.12f), Offset(cx + w * 0.02f, cy + h * 0.34f), strokeWidth = 10f, cap = StrokeCap.Round)
            drawLine(MedEmeraldDark, Offset(cx + w * 0.12f, cy - h * 0.06f), Offset(cx + w * 0.01f, cy + h * 0.06f), strokeWidth = 8f, cap = StrokeCap.Round)
            // Gallbladder pear sac
            drawOval(MedEmerald, Offset(cx + w * 0.04f, cy + h * 0.10f), Size(w * 0.14f, h * 0.18f))
            // Portal Vein (blue) & Hepatic Artery (red)
            drawLine(MedPrimaryBlue, Offset(cx - w * 0.12f, cy + h * 0.36f), Offset(cx - w * 0.08f, cy + h * 0.06f), strokeWidth = 9f, cap = StrokeCap.Round)
            drawLine(MedCrimson, Offset(cx - w * 0.05f, cy + h * 0.36f), Offset(cx - w * 0.05f, cy + h * 0.08f), strokeWidth = 6f, cap = StrokeCap.Round)
            // Pancreatic duct join
            drawRoundRect(Color(0xFFFDE68A), Offset(cx + w * 0.04f, cy + h * 0.29f), Size(w * 0.28f, h * 0.10f), CornerRadius(18f, 18f))
        }
        LegendRow2(
            listOf(
                Color(0xFFB45309) to (if (isPs) "ځیګر (Liver)" else "Liver Lobes"),
                MedEmerald to (if (isPs) "تراخه (Gallbladder)" else "Gallbladder"),
                MedEmeraldDark to (if (isPs) "صفراوي نل (Bile Duct)" else "Common Bile Duct"),
                MedPrimaryBlue to (if (isPs) "پورټل ورید" else "Portal Vein"),
                MedCrimson to (if (isPs) "شریان" else "Hepatic Artery")
            )
        )
    }
}

@Composable
private fun CoronaryVesselsDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFEF2F2))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f
            // Heart silhouette
            val heart = Path().apply {
                moveTo(cx, cy + h * 0.36f)
                cubicTo(cx - w * 0.32f, cy + h * 0.06f, cx - w * 0.24f, cy - h * 0.36f, cx, cy - h * 0.14f)
                cubicTo(cx + w * 0.24f, cy - h * 0.36f, cx + w * 0.32f, cy + h * 0.06f, cx, cy + h * 0.36f)
                close()
            }
            drawPath(heart, Color(0xFFFCA5A5))
            drawPath(heart, Color(0xFF991B1B), style = Stroke(4f))
            // Aorta root
            drawRoundRect(Color(0xFFDC2626), Offset(cx - w * 0.04f, cy - h * 0.38f), Size(w * 0.08f, h * 0.22f), CornerRadius(12f, 12f))
            // LAD artery
            drawLine(Color(0xFF7F1D1D), Offset(cx + w * 0.02f, cy - h * 0.16f), Offset(cx + w * 0.04f, cy + h * 0.24f), strokeWidth = 8f, cap = StrokeCap.Round)
            // LCx artery
            drawLine(MedPrimaryBlue, Offset(cx + w * 0.02f, cy - h * 0.16f), Offset(cx + w * 0.18f, cy + h * 0.02f), strokeWidth = 7f, cap = StrokeCap.Round)
            // RCA artery
            drawLine(MedAmber, Offset(cx - w * 0.03f, cy - h * 0.16f), Offset(cx - w * 0.16f, cy + h * 0.14f), strokeWidth = 7f, cap = StrokeCap.Round)
            // Plaque blockage marker on LAD
            drawCircle(Color(0xFFFACC15), radius = 12f, center = Offset(cx + w * 0.03f, cy + h * 0.02f))
            drawCircle(Color.Black, radius = 12f, center = Offset(cx + w * 0.03f, cy + h * 0.02f), style = Stroke(3f))
        }
        LegendRow2(
            listOf(
                Color(0xFF7F1D1D) to (if (isPs) "LAD شریان" else "LAD Artery"),
                MedPrimaryBlue to (if (isPs) "LCx شریان" else "LCx Branch"),
                MedAmber to (if (isPs) "RCA شریان" else "Right Coronary (RCA)"),
                Color(0xFFFACC15) to (if (isPs) "د غوړ بندښت (Plaque)" else "Plaque Blockage Site")
            )
        )
    }
}

@Composable
private fun GiTractUlcerDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f
            // Esophagus
            drawLine(Color(0xFFF472B6), Offset(cx - w * 0.06f, h * 0.06f), Offset(cx - w * 0.06f, h * 0.28f), strokeWidth = 18f, cap = StrokeCap.Round)
            // Stomach J-shape
            val stom = Path().apply {
                moveTo(cx - w * 0.08f, h * 0.25f)
                cubicTo(cx + w * 0.20f, h * 0.22f, cx + w * 0.24f, h * 0.65f, cx - w * 0.02f, h * 0.68f)
                cubicTo(cx - w * 0.24f, h * 0.70f, cx - w * 0.22f, h * 0.34f, cx - w * 0.08f, h * 0.25f)
                close()
            }
            drawPath(stom, Color(0xFFFBCFE8))
            drawPath(stom, Color(0xFFDB2777), style = Stroke(4f))
            // Duodenum C-loop
            drawArc(Color(0xFFF59E0B), 10f, 180f, false, Offset(cx - w * 0.28f, h * 0.56f), Size(w * 0.26f, h * 0.32f), style = Stroke(14f, cap = StrokeCap.Round))
            // Acid pool
            drawCircle(MedCrimson, radius = 10f, center = Offset(cx + w * 0.04f, h * 0.50f))
            drawCircle(MedIndigo, radius = 9f, center = Offset(cx - w * 0.16f, h * 0.66f))
        }
        LegendRow2(
            listOf(
                Color(0xFFF472B6) to (if (isPs) "مرۍ (Esophagus)" else "Esophagus"),
                Color(0xFFDB2777) to (if (isPs) "معده (Stomach)" else "Stomach"),
                MedCrimson to (if (isPs) "د معدې زخم" else "Gastric Ulcer"),
                MedIndigo to (if (isPs) "ډیوډینم زخم" else "Duodenal Ulcer")
            )
        )
    }
}

@Composable
private fun SkinLayersDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFF7ED))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            // Epidermis
            drawRect(Color(0xFFFED7AA), Offset(w * 0.08f, h * 0.16f), Size(w * 0.84f, h * 0.18f))
            // Dermis
            drawRect(Color(0xFFFCA5A5), Offset(w * 0.08f, h * 0.34f), Size(w * 0.84f, h * 0.32f))
            // Subcutaneous fat
            drawRect(Color(0xFFFEF08A), Offset(w * 0.08f, h * 0.66f), Size(w * 0.84f, h * 0.24f))
            // Hair shaft & follicle
            drawLine(Color(0xFF451A03), Offset(w * 0.34f, h * 0.04f), Offset(w * 0.34f, h * 0.58f), strokeWidth = 8f, cap = StrokeCap.Round)
            // Sweat gland spiral
            drawLine(MedAzure, Offset(w * 0.66f, h * 0.16f), Offset(w * 0.66f, h * 0.58f), strokeWidth = 6f)
            drawCircle(MedAzure, radius = 14f, center = Offset(w * 0.66f, h * 0.60f), style = Stroke(5f))
            // Blood capillary loop
            drawLine(MedCrimson, Offset(w * 0.18f, h * 0.78f), Offset(w * 0.82f, h * 0.78f), strokeWidth = 6f)
        }
        LegendRow2(
            listOf(
                Color(0xFFFED7AA) to (if (isPs) "بهرنی پوړ (Epidermis)" else "Epidermis"),
                Color(0xFFFCA5A5) to (if (isPs) "منځنی پوړ (Dermis)" else "Dermis"),
                Color(0xFFFEF08A) to (if (isPs) "غوړ پوړ (Subcutis)" else "Subcutaneous Fat"),
                MedAzure to (if (isPs) "خولې غده" else "Sweat Gland"),
                MedCrimson to (if (isPs) "د وینې رګونه" else "Capillary Network")
            )
        )
    }
}

@Composable
private fun BloodCellsDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cy = h / 2f
            // RBCs (biconcave red discs)
            drawCircle(MedCrimson, radius = 28f, center = Offset(w * 0.16f, cy))
            drawCircle(Color(0xFFFCA5A5), radius = 11f, center = Offset(w * 0.16f, cy))
            // Neutrophil (multilobed purple nucleus)
            drawCircle(Color(0xFFE0E7FF), radius = 34f, center = Offset(w * 0.42f, cy))
            drawCircle(MedIndigo, radius = 10f, center = Offset(w * 0.39f, cy - 8f))
            drawCircle(MedIndigo, radius = 10f, center = Offset(w * 0.45f, cy - 4f))
            drawCircle(MedIndigo, radius = 9f, center = Offset(w * 0.42f, cy + 10f))
            // Lymphocyte (large round nucleus)
            drawCircle(Color(0xFFDBEAFE), radius = 29f, center = Offset(w * 0.67f, cy))
            drawCircle(MedPrimaryBlue, radius = 21f, center = Offset(w * 0.67f, cy))
            // Platelets (small fragments)
            drawCircle(MedAmber, radius = 8f, center = Offset(w * 0.85f, cy - 12f))
            drawCircle(MedAmber, radius = 7f, center = Offset(w * 0.88f, cy + 6f))
            drawCircle(MedAmber, radius = 6f, center = Offset(w * 0.82f, cy + 10f))
        }
        LegendRow2(
            listOf(
                MedCrimson to (if (isPs) "سرې حجرې (RBC)" else "RBC (O₂ Carrier)"),
                MedIndigo to (if (isPs) "نیوټروفیل (WBC)" else "Neutrophil"),
                MedPrimaryBlue to (if (isPs) "لمفوسایټ (WBC)" else "Lymphocyte"),
                MedAmber to (if (isPs) "پلاټلیټونه (Clot)" else "Platelets")
            )
        )
    }
}

@Composable
private fun EndocrineAxisDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF5F3FF))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f
            // Hypothalamus
            drawRoundRect(MedIndigo, Offset(cx - w * 0.22f, h * 0.08f), Size(w * 0.44f, h * 0.16f), CornerRadius(18f, 18f))
            // Pituitary
            drawRoundRect(MedPrimaryBlue, Offset(cx - w * 0.19f, h * 0.36f), Size(w * 0.38f, h * 0.16f), CornerRadius(18f, 18f))
            // Target glands row
            drawRoundRect(MedEmeraldDark, Offset(w * 0.08f, h * 0.68f), Size(w * 0.25f, h * 0.18f), CornerRadius(16f, 16f))
            drawRoundRect(MedAmber, Offset(w * 0.375f, h * 0.68f), Size(w * 0.25f, h * 0.18f), CornerRadius(16f, 16f))
            drawRoundRect(MedCrimson, Offset(w * 0.67f, h * 0.68f), Size(w * 0.25f, h * 0.18f), CornerRadius(16f, 16f))
            // Downward stimulating arrows
            drawLine(Color(0xFF334155), Offset(cx, h * 0.24f), Offset(cx, h * 0.36f), strokeWidth = 6f)
            drawLine(Color(0xFF334155), Offset(cx, h * 0.52f), Offset(w * 0.205f, h * 0.68f), strokeWidth = 5f)
            drawLine(Color(0xFF334155), Offset(cx, h * 0.52f), Offset(w * 0.50f, h * 0.68f), strokeWidth = 5f)
            drawLine(Color(0xFF334155), Offset(cx, h * 0.52f), Offset(w * 0.795f, h * 0.68f), strokeWidth = 5f)
            // Negative feedback curve
            drawLine(MedCrimson, Offset(w * 0.90f, h * 0.68f), Offset(w * 0.90f, h * 0.16f), strokeWidth = 4f)
            drawLine(MedCrimson, Offset(w * 0.90f, h * 0.16f), Offset(cx + w * 0.22f, h * 0.16f), strokeWidth = 4f)
        }
        LegendRow2(
            listOf(
                MedIndigo to (if (isPs) "هایپوتالامس" else "Hypothalamus"),
                MedPrimaryBlue to (if (isPs) "نخامیه (Pituitary)" else "Pituitary Gland"),
                MedEmeraldDark to (if (isPs) "تایرایډ" else "Thyroid"),
                MedAmber to (if (isPs) "اډرینل" else "Adrenal"),
                MedCrimson to (if (isPs) "منفي فیډبک" else "Negative Feedback")
            )
        )
    }
}

@Composable
private fun FemaleReproDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFDF2F8))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f
            // Uterus pear body
            val ut = Path().apply {
                moveTo(cx - w * 0.13f, cy - h * 0.28f)
                quadraticTo(cx, cy - h * 0.36f, cx + w * 0.13f, cy - h * 0.28f)
                lineTo(cx + w * 0.06f, cy + h * 0.22f)
                lineTo(cx - w * 0.06f, cy + h * 0.22f)
                close()
            }
            drawPath(ut, Color(0xFFF472B6))
            // Cervix & canal
            drawRect(Color(0xFFDB2777), Offset(cx - w * 0.045f, cy + h * 0.22f), Size(w * 0.09f, h * 0.22f))
            // Fallopian tubes
            drawLine(Color(0xFFBE185D), Offset(cx - w * 0.12f, cy - h * 0.24f), Offset(cx - w * 0.32f, cy - h * 0.18f), strokeWidth = 10f, cap = StrokeCap.Round)
            drawLine(Color(0xFFBE185D), Offset(cx + w * 0.12f, cy - h * 0.24f), Offset(cx + w * 0.32f, cy - h * 0.18f), strokeWidth = 10f, cap = StrokeCap.Round)
            // Ovaries
            drawOval(MedAmber, Offset(cx - w * 0.36f, cy - h * 0.08f), Size(w * 0.12f, h * 0.16f))
            drawOval(MedAmber, Offset(cx + w * 0.24f, cy - h * 0.08f), Size(w * 0.12f, h * 0.16f))
        }
        LegendRow2(
            listOf(
                Color(0xFFF472B6) to (if (isPs) "رحم (Uterus)" else "Uterus"),
                Color(0xFFBE185D) to (if (isPs) "فلوپین نلونه" else "Fallopian Tubes"),
                MedAmber to (if (isPs) "تخمېدانونه (Ovaries)" else "Ovaries"),
                Color(0xFFDB2777) to (if (isPs) "د رحم غاړه (Cervix)" else "Cervix / Canal")
            )
        )
    }
}

@Composable
private fun MaleReproDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f; val cy = h / 2f
            // Bladder
            drawOval(Color(0xFFFDE68A), Offset(cx - w * 0.14f, cy - h * 0.38f), Size(w * 0.28f, h * 0.28f))
            // Prostate
            drawOval(MedPrimaryBlue, Offset(cx - w * 0.08f, cy - h * 0.10f), Size(w * 0.16f, h * 0.16f))
            // Urethra
            drawLine(MedAzure, Offset(cx, cy - h * 0.10f), Offset(cx, cy + h * 0.40f), strokeWidth = 10f, cap = StrokeCap.Round)
            // Testes & Epididymis
            drawOval(Color(0xFF34D399), Offset(cx - w * 0.24f, cy + h * 0.12f), Size(w * 0.12f, h * 0.20f))
            drawOval(Color(0xFF34D399), Offset(cx + w * 0.12f, cy + h * 0.12f), Size(w * 0.12f, h * 0.20f))
            // Vas deferens arcs
            drawLine(MedIndigo, Offset(cx - w * 0.18f, cy + h * 0.12f), Offset(cx - w * 0.06f, cy - h * 0.06f), strokeWidth = 6f)
            drawLine(MedIndigo, Offset(cx + w * 0.18f, cy + h * 0.12f), Offset(cx + w * 0.06f, cy - h * 0.06f), strokeWidth = 6f)
        }
        LegendRow2(
            listOf(
                Color(0xFFFDE68A) to (if (isPs) "مثانه (Bladder)" else "Urinary Bladder"),
                MedPrimaryBlue to (if (isPs) "پروسټاټ" else "Prostate Gland"),
                Color(0xFF34D399) to (if (isPs) "خصیې (Testes)" else "Testes"),
                MedIndigo to (if (isPs) "سپرم نل (Vas Deferens)" else "Vas Deferens")
            )
        )
    }
}

@Composable
private fun UrinaryTractDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0FDFA))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f
            // Left & right kidneys
            drawOval(Color(0xFFB45309), Offset(cx - w * 0.28f, h * 0.10f), Size(w * 0.16f, h * 0.30f))
            drawOval(Color(0xFFB45309), Offset(cx + w * 0.12f, h * 0.12f), Size(w * 0.16f, h * 0.30f))
            // Ureters
            drawLine(MedEmeraldDark, Offset(cx - w * 0.16f, h * 0.34f), Offset(cx - w * 0.08f, h * 0.68f), strokeWidth = 8f, cap = StrokeCap.Round)
            drawLine(MedEmeraldDark, Offset(cx + w * 0.16f, h * 0.36f), Offset(cx + w * 0.08f, h * 0.68f), strokeWidth = 8f, cap = StrokeCap.Round)
            // Bladder
            drawOval(Color(0xFFFCD34D), Offset(cx - w * 0.14f, h * 0.60f), Size(w * 0.28f, h * 0.24f))
            // Urethra
            drawLine(MedAzure, Offset(cx, h * 0.84f), Offset(cx, h * 0.96f), strokeWidth = 9f, cap = StrokeCap.Round)
            // Ascending bacteria arrow
            drawLine(MedCrimson, Offset(cx + w * 0.06f, h * 0.93f), Offset(cx + w * 0.18f, h * 0.36f), strokeWidth = 4f)
        }
        LegendRow2(
            listOf(
                Color(0xFFB45309) to (if (isPs) "پښتورګي" else "Kidneys"),
                MedEmeraldDark to (if (isPs) "حالب (Ureters)" else "Ureters"),
                Color(0xFFFCD34D) to (if (isPs) "مثانه" else "Bladder"),
                MedCrimson to (if (isPs) "پورته انتان لاره (UTI)" else "Ascending UTI Path")
            )
        )
    }
}

@Composable
private fun AbcdeFlowDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    val colors = listOf(MedCrimson, MedPrimaryBlue, MedAzure, MedIndigo, MedEmeraldDark)
    val labels = if (isPs) listOf("A هوايي", "B ساه", "C دوران", "D اعصاب", "E معاینه")
    else listOf("A Airway", "B Breath", "C Circul.", "D Disab.", "E Exposure")
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(128.dp)) {
            val w = size.width; val h = size.height
            val stepW = (w - 32f) / 5f
            colors.forEachIndexed { idx, col ->
                val x = 16f + idx * stepW
                drawRoundRect(col, Offset(x + 4f, h * 0.22f), Size(stepW - 8f, h * 0.56f), CornerRadius(18f, 18f))
            }
        }
        LegendRow2(colors.zip(labels))
    }
}

@Composable
private fun IvCannulaDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            // Skin line
            drawRect(Color(0xFFFED7AA), Offset(w * 0.06f, h * 0.44f), Size(w * 0.88f, h * 0.14f))
            // Vein tube
            drawRect(Color(0xFF93C5FD), Offset(w * 0.06f, h * 0.64f), Size(w * 0.88f, h * 0.20f))
            // Catheter hub & angled shaft entering vein (~15–30 deg)
            drawRoundRect(MedEmerald, Offset(w * 0.12f, h * 0.20f), Size(w * 0.18f, h * 0.16f), CornerRadius(12f, 12f))
            drawLine(Color(0xFF334155), Offset(w * 0.30f, h * 0.28f), Offset(w * 0.72f, h * 0.72f), strokeWidth = 9f, cap = StrokeCap.Round)
            // Flashback chamber
            drawRoundRect(MedCrimson, Offset(w * 0.04f, h * 0.22f), Size(w * 0.08f, h * 0.12f), CornerRadius(8f, 8f))
        }
        LegendRow2(
            listOf(
                Color(0xFFFED7AA) to (if (isPs) "پوستکی" else "Skin Layer"),
                Color(0xFF93C5FD) to (if (isPs) "ورید (Vein)" else "Target Vein (15–30°)"),
                MedEmerald to (if (isPs) "کنولا هب" else "Cannula Hub"),
                MedCrimson to (if (isPs) "د وینې نښه (Flashback)" else "Blood Flashback")
            )
        )
    }
}

@Composable
private fun BoneJointDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cx = w / 2f
            // Proximal & distal epiphyses
            drawOval(Color(0xFFE2E8F0), Offset(cx - w * 0.14f, h * 0.08f), Size(w * 0.28f, h * 0.22f))
            drawOval(Color(0xFFE2E8F0), Offset(cx - w * 0.14f, h * 0.70f), Size(w * 0.28f, h * 0.22f))
            // Diaphysis shaft
            drawRect(Color(0xFFF1F5F9), Offset(cx - w * 0.07f, h * 0.22f), Size(w * 0.14f, h * 0.56f))
            drawRect(Color(0xFF64748B), Offset(cx - w * 0.07f, h * 0.22f), Size(w * 0.14f, h * 0.56f), style = Stroke(4f))
            // Marrow cavity
            drawRect(MedCrimson.copy(alpha = 0.75f), Offset(cx - w * 0.03f, h * 0.28f), Size(w * 0.06f, h * 0.44f))
            // Articular cartilage caps
            drawArc(MedAzure, 180f, 180f, false, Offset(cx - w * 0.13f, h * 0.06f), Size(w * 0.26f, h * 0.16f), style = Stroke(8f, cap = StrokeCap.Round))
            // Fracture line marker
            val fx = Path().apply {
                moveTo(cx - w * 0.09f, h * 0.48f); lineTo(cx, h * 0.52f); lineTo(cx + w * 0.09f, h * 0.45f)
            }
            drawPath(fx, MedAmber, style = Stroke(6f, join = StrokeJoin.Round))
        }
        LegendRow2(
            listOf(
                Color(0xFF64748B) to (if (isPs) "سخت هډوکی (Cortex)" else "Compact Bone"),
                MedCrimson to (if (isPs) "هډوکي مغز (Marrow)" else "Bone Marrow"),
                MedAzure to (if (isPs) "غضروف (Cartilage)" else "Articular Cartilage"),
                MedAmber to (if (isPs) "ماتېدنه (Fracture)" else "Fracture Line")
            )
        )
    }
}

@Composable
private fun EyeEarDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(168.dp)) {
            val w = size.width; val h = size.height
            val cy = h / 2f
            // Eye cross-section (left)
            drawCircle(Color.White, radius = 48f, center = Offset(w * 0.28f, cy))
            drawCircle(MedPrimaryBlue, radius = 48f, center = Offset(w * 0.28f, cy), style = Stroke(6f))
            // Lens & optic nerve
            drawOval(Color(0xFF93C5FD), Offset(w * 0.28f - 42f, cy - 16f), Size(18f, 32f))
            drawArc(MedAmber, -65f, 130f, false, Offset(w * 0.28f - 42f, cy - 42f), Size(84f, 84f), style = Stroke(5f))
            drawLine(MedIndigo, Offset(w * 0.28f + 46f, cy), Offset(w * 0.46f, cy), strokeWidth = 10f)
            // Ear canal & cochlea schematic (right)
            drawLine(Color(0xFFF59E0B), Offset(w * 0.56f, cy), Offset(w * 0.72f, cy), strokeWidth = 14f, cap = StrokeCap.Round)
            drawCircle(MedCrimson, radius = 16f, center = Offset(w * 0.74f, cy), style = Stroke(5f))
            drawCircle(MedEmeraldDark, radius = 22f, center = Offset(w * 0.84f, cy), style = Stroke(6f))
        }
        LegendRow2(
            listOf(
                MedPrimaryBlue to (if (isPs) "قرنیه/سترګه" else "Cornea & Lens"),
                MedAmber to (if (isPs) "شبکیه (Retina)" else "Retina"),
                MedIndigo to (if (isPs) "بصري عصب" else "Optic Nerve"),
                MedCrimson to (if (isPs) "پرده (Tympanic)" else "Tympanic Membrane"),
                MedEmeraldDark to (if (isPs) "کوکلیا (Cochlea)" else "Cochlea")
            )
        )
    }
}

@Composable
private fun TumorStagingDiagram(lang: AppLanguage, modifier: Modifier) {
    val isPs = lang == AppLanguage.PS
    val colors = listOf(MedEmeraldDark, MedAmber, Color(0xFFF97316), MedCrimson)
    val labels = if (isPs) listOf("پړاو I (محدود)", "پړاو II (لوی)", "پړاو III (لمفاوي)", "پړاو IV (خپور)")
    else listOf("Stage I Local", "Stage II Larger", "Stage III Nodes", "Stage IV Distant")
    Column(modifier.fillMaxWidth().background(Color(0xFFFEF2F2))) {
        Canvas(Modifier.fillMaxWidth().height(152.dp)) {
            val w = size.width; val h = size.height
            val step = w / 4f
            colors.forEachIndexed { i, col ->
                val cx = step * i + step / 2f
                val cy = h / 2f
                // Organ box
                drawRoundRect(Color(0xFFE2E8F0), Offset(cx - step * 0.36f, cy - 42f), Size(step * 0.72f, 84f), CornerRadius(14f, 14f))
                // Tumor mass growing by stage
                drawCircle(col, radius = 10f + i * 7f, center = Offset(cx, cy))
                if (i >= 2) drawCircle(col.copy(alpha = 0.85f), radius = 7f, center = Offset(cx + 22f, cy - 28f))
                if (i == 3) drawCircle(col, radius = 8f, center = Offset(cx - 24f, cy + 32f))
            }
        }
        LegendRow2(colors.zip(labels))
    }
}
