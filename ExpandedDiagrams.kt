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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.ui.theme.MedAzure
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmerald
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedIndigo
import com.example.ui.theme.MedNavy
import com.example.ui.theme.MedPrimaryBlue

/**
 * Renders any expanded educational Canvas diagram by key.
 * Returns true if handled, false to let caller fall back to VisualAssetView.
 */
@Composable
fun ExpandedDiagramView(
    visualKey: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier
): Boolean {
    when (visualKey) {
        "diagram_bacterium" -> BacteriumStructureDiagram(lang, modifier)
        "diagram_virus" -> VirusStructureDiagram(lang, modifier)
        "diagram_fungus" -> FungusStructureDiagram(lang, modifier)
        "diagram_parasite_cycle" -> MalariaCycleDiagram(lang, modifier)
        "diagram_conduction" -> CardiacConductionDiagram(lang, modifier)
        "diagram_alveoli" -> AlveolarGasExchangeDiagram(lang, modifier)
        "diagram_nephron" -> NephronDiagram(lang, modifier)
        "diagram_injection_angles" -> InjectionAnglesDiagram(lang, modifier)
        "diagram_blood_tubes" -> LabTubesDiagram(lang, modifier)
        "diagram_chest_xray" -> ChestXraySchematicDiagram(lang, modifier)
        "diagram_patho_flow" -> PathoProgressionDiagram(lang, modifier)
        else -> return ExpandedDiagramsPack2View(visualKey = visualKey, lang = lang, modifier = modifier)
    }
    return true
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LegendChips(items: List<Pair<Color, String>>) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items.forEach { (color, text) ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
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
private fun BacteriumStructureDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f
            // Flagella
            val flag = Path().apply {
                moveTo(cx + 125f, cy)
                cubicTo(cx + 170f, cy - 42f, cx + 215f, cy + 42f, cx + 255f, cy - 18f)
            }
            drawPath(flag, MedIndigo, style = Stroke(width = 7f, cap = StrokeCap.Round))
            // Pili bristles
            for (angle in -2..2) {
                val dx = angle * 42f
                drawLine(Color(0xFF64748B), Offset(cx + dx, cy - 58f), Offset(cx + dx, cy - 82f), strokeWidth = 3f)
                drawLine(Color(0xFF64748B), Offset(cx + dx, cy + 58f), Offset(cx + dx, cy + 82f), strokeWidth = 3f)
            }
            // Capsule (outer)
            drawRoundRect(Color(0xFF0EA5E9).copy(alpha = 0.25f), Offset(cx - 148f, cy - 68f), Size(296f, 136f), CornerRadius(68f, 68f))
            // Cell Wall
            drawRoundRect(MedEmeraldDark, Offset(cx - 134f, cy - 56f), Size(268f, 112f), CornerRadius(56f, 56f), style = Stroke(width = 10f))
            // Plasma Membrane & Cytoplasm
            drawRoundRect(Color(0xFFD1FAE5), Offset(cx - 122f, cy - 44f), Size(244f, 88f), CornerRadius(44f, 44f))
            // Nucleoid tangled DNA
            val dna = Path().apply {
                moveTo(cx - 65f, cy)
                cubicTo(cx - 40f, cy - 32f, cx - 10f, cy + 32f, cx + 18f, cy - 22f)
                cubicTo(cx + 42f, cy + 26f, cx + 65f, cy - 18f, cx + 78f, cy + 8f)
            }
            drawPath(dna, MedCrimson, style = Stroke(width = 5f, cap = StrokeCap.Round))
            // Ribosomes
            listOf(-95f to -18f, -88f to 22f, -35f to 24f, 35f to -24f, 92f to 16f, 96f to -16f).forEach { (ox, oy) ->
                drawCircle(MedNavy, radius = 5f, center = Offset(cx + ox, cy + oy))
            }
            // Plasmid ring
            drawCircle(MedIndigo, radius = 12f, center = Offset(cx - 95f, cy), style = Stroke(width = 4f))
        }
        LegendChips(
            listOf(
                Color(0xFF0EA5E9) to if (isPs) "کپسول (Capsule)" else "Capsule",
                MedEmeraldDark to if (isPs) "حجروي دیوال" else "Cell Wall",
                MedCrimson to if (isPs) "DNA (Nucleoid)" else "Nucleoid DNA",
                MedIndigo to if (isPs) "فلاجیلم / پلازمید" else "Flagellum / Plasmid",
                MedNavy to if (isPs) "رایبوزومونه" else "Ribosomes"
            )
        )
    }
}

@Composable
private fun VirusStructureDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFF7ED))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f
            // Spike glycoproteins around rim
            val count = 12
            for (i in 0 until count) {
                val a = (i * 2.0 * Math.PI / count)
                val sx = cx + kotlin.math.cos(a).toFloat() * 72f
                val sy = cy + kotlin.math.sin(a).toFloat() * 72f
                val ex = cx + kotlin.math.cos(a).toFloat() * 102f
                val ey = cy + kotlin.math.sin(a).toFloat() * 102f
                drawLine(Color(0xFFEA580C), Offset(sx, sy), Offset(ex, ey), strokeWidth = 6f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFEA580C), radius = 9f, center = Offset(ex, ey))
            }
            // Lipid envelope
            drawCircle(Color(0xFFFED7AA), radius = 72f, center = Offset(cx, cy))
            drawCircle(Color(0xFFFB923C), radius = 72f, center = Offset(cx, cy), style = Stroke(width = 7f))
            // Capsid hexagon
            val cap = Path().apply {
                for (i in 0..5) {
                    val a = i * Math.PI / 3.0
                    val px = cx + kotlin.math.cos(a).toFloat() * 46f
                    val py = cy + kotlin.math.sin(a).toFloat() * 46f
                    if (i == 0) moveTo(px, py) else lineTo(px, py)
                }
                close()
            }
            drawPath(cap, MedPrimaryBlue.copy(alpha = 0.25f))
            drawPath(cap, MedPrimaryBlue, style = Stroke(width = 5f))
            // RNA helix coil
            val rna = Path().apply {
                moveTo(cx - 26f, cy + 4f)
                cubicTo(cx - 10f, cy - 28f, cx + 10f, cy + 28f, cx + 26f, cy - 4f)
            }
            drawPath(rna, MedCrimson, style = Stroke(width = 5f, cap = StrokeCap.Round))
        }
        LegendChips(
            listOf(
                Color(0xFFEA580C) to if (isPs) "سپایک پروټین" else "Spike Proteins",
                Color(0xFFFB923C) to if (isPs) "لیپیډ پوښ" else "Lipid Envelope",
                MedPrimaryBlue to if (isPs) "کپسید" else "Capsid",
                MedCrimson to if (isPs) "RNA/DNA جینوم" else "RNA/DNA Genome"
            )
        )
    }
}

@Composable
private fun FungusStructureDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF5F3FF))) {
        Canvas(Modifier.fillMaxWidth().height(170.dp)) {
            val w = size.width; val cy = size.height / 2f
            // Left: Budding yeast
            drawOval(Color(0xFFC4B5FD), Offset(w * 0.14f, cy - 36f), Size(68f, 84f))
            drawOval(MedIndigo, Offset(w * 0.14f, cy - 36f), Size(68f, 84f), style = Stroke(width = 5f))
            drawCircle(Color(0xFFDDD6FE), radius = 22f, center = Offset(w * 0.30f, cy - 36f))
            drawCircle(MedIndigo, radius = 22f, center = Offset(w * 0.30f, cy - 36f), style = Stroke(width = 4f))
            drawCircle(MedCrimson, radius = 12f, center = Offset(w * 0.14f + 34f, cy + 6f))
            // Right: Septate branching hyphae (45°)
            drawLine(MedEmeraldDark, Offset(w * 0.50f, cy + 48f), Offset(w * 0.72f, cy - 48f), strokeWidth = 10f, cap = StrokeCap.Round)
            drawLine(MedEmeraldDark, Offset(w * 0.62f, cy - 4f), Offset(w * 0.85f, cy - 38f), strokeWidth = 9f, cap = StrokeCap.Round)
            drawLine(MedEmeraldDark, Offset(w * 0.56f, cy + 20f), Offset(w * 0.82f, cy + 32f), strokeWidth = 9f, cap = StrokeCap.Round)
            // Septa dividers
            drawLine(Color.White, Offset(w * 0.55f, cy + 16f), Offset(w * 0.59f, cy + 24f), strokeWidth = 4f)
            drawLine(Color.White, Offset(w * 0.64f, cy - 18f), Offset(w * 0.69f, cy - 10f), strokeWidth = 4f)
        }
        LegendChips(
            listOf(
                MedIndigo to if (isPs) "خمیره (Budding Yeast)" else "Budding Yeast",
                MedEmeraldDark to if (isPs) "سیپټېټ هایفي (۴۵°)" else "Septate Hyphae",
                MedCrimson to if (isPs) "هسته (Nucleus)" else "Nucleus"
            )
        )
    }
}

@Composable
private fun MalariaCycleDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFECFDF5))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            val nodes = listOf(
                Offset(w * 0.20f, h * 0.28f) to Color(0xFF0EA5E9),
                Offset(w * 0.80f, h * 0.28f) to Color(0xFFEA580C),
                Offset(w * 0.80f, h * 0.74f) to MedCrimson,
                Offset(w * 0.20f, h * 0.74f) to MedEmeraldDark
            )
            // Cycle connecting arrows
            drawLine(MedNavy.copy(alpha = 0.4f), nodes[0].first, nodes[1].first, strokeWidth = 6f)
            drawLine(MedNavy.copy(alpha = 0.4f), nodes[1].first, nodes[2].first, strokeWidth = 6f)
            drawLine(MedNavy.copy(alpha = 0.4f), nodes[2].first, nodes[3].first, strokeWidth = 6f)
            drawLine(MedNavy.copy(alpha = 0.4f), nodes[3].first, nodes[0].first, strokeWidth = 6f)
            nodes.forEach { (pt, col) ->
                drawCircle(col.copy(alpha = 0.22f), radius = 38f, center = pt)
                drawCircle(col, radius = 26f, center = pt)
            }
        }
        LegendChips(
            listOf(
                Color(0xFF0EA5E9) to if (isPs) "۱. انوفیلس غوماشی" else "1. Mosquito Bite",
                Color(0xFFEA580C) to if (isPs) "۲. د ځیګر مرحله" else "2. Liver Schizont",
                MedCrimson to if (isPs) "۳. سرې حجرې ماتېدل" else "3. RBC Lysis/Fever",
                MedEmeraldDark to if (isPs) "۴. ګمیټوسایټ" else "4. Gametocytes"
            )
        )
    }
}

@Composable
private fun CardiacConductionDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFFF1F2))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f
            // Heart outline silhouette
            drawOval(Color(0xFFFECDD3), Offset(cx - 95f, cy - 72f), Size(190f, 148f))
            drawOval(MedCrimson.copy(alpha = 0.55f), Offset(cx - 95f, cy - 72f), Size(190f, 148f), style = Stroke(width = 4f))
            // SA node
            val sa = Offset(cx - 48f, cy - 42f)
            val av = Offset(cx - 6f, cy - 6f)
            val his = Offset(cx + 2f, cy + 16f)
            drawLine(Color(0xFFF59E0B), sa, av, strokeWidth = 6f)
            drawLine(Color(0xFFF59E0B), av, his, strokeWidth = 7f)
            // Bundle branches
            val lbb = Path().apply { moveTo(his.x, his.y); lineTo(cx + 38f, cy + 52f); lineTo(cx + 68f, cy + 14f) }
            val rbb = Path().apply { moveTo(his.x, his.y); lineTo(cx - 32f, cy + 54f); lineTo(cx - 62f, cy + 18f) }
            drawPath(lbb, Color(0xFFD97706), style = Stroke(width = 5f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(rbb, Color(0xFFD97706), style = Stroke(width = 5f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawCircle(Color(0xFFEA580C), radius = 14f, center = sa)
            drawCircle(Color(0xFFF59E0B), radius = 11f, center = av)
            drawCircle(MedPrimaryBlue, radius = 8f, center = his)
        }
        LegendChips(
            listOf(
                Color(0xFFEA580C) to if (isPs) "SA Node (60-100)" else "SA Node",
                Color(0xFFF59E0B) to if (isPs) "AV Node (ځنډ)" else "AV Node",
                MedPrimaryBlue to if (isPs) "Bundle of His" else "Bundle of His",
                Color(0xFFD97706) to if (isPs) "Purkinje Fibers" else "Purkinje Fibers"
            )
        )
    }
}

@Composable
private fun AlveolarGasExchangeDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF0F9FF))) {
        Canvas(Modifier.fillMaxWidth().height(170.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f - 10f
            // Alveolar sac
            drawCircle(Color(0xFFE0F2FE), radius = 58f, center = Offset(cx, cy))
            drawCircle(MedAzure, radius = 58f, center = Offset(cx, cy), style = Stroke(width = 5f))
            // Bronchiole neck
            drawLine(MedAzure, Offset(cx - 16f, cy - 54f), Offset(cx - 16f, 12f), strokeWidth = 5f)
            drawLine(MedAzure, Offset(cx + 16f, cy - 54f), Offset(cx + 16f, 12f), strokeWidth = 5f)
            // Capillary curve underneath
            val cap = Path().apply {
                moveTo(24f, cy + 72f)
                quadraticTo(cx, cy + 56f, size.width - 24f, cy + 72f)
            }
            drawPath(cap, MedCrimson, style = Stroke(width = 18f, cap = StrokeCap.Round))
            // O2 down arrow & CO2 up arrow
            drawLine(MedEmeraldDark, Offset(cx - 18f, cy + 16f), Offset(cx - 18f, cy + 62f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(MedPrimaryBlue, Offset(cx + 18f, cy + 62f), Offset(cx + 18f, cy + 16f), strokeWidth = 6f, cap = StrokeCap.Round)
        }
        LegendChips(
            listOf(
                MedAzure to if (isPs) "الویولس (هوای کڅوړه)" else "Alveolus",
                MedEmeraldDark to if (isPs) "O2 → وینې ته" else "O2 into Blood",
                MedPrimaryBlue to if (isPs) "CO2 ← بهر ته" else "CO2 Exhaled",
                MedCrimson to if (isPs) "کیپیلري رګ" else "Capillary"
            )
        )
    }
}

@Composable
private fun NephronDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFFEF2F2))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            // Bowman's capsule & Glomerulus
            drawCircle(Color(0xFFFCA5A5), radius = 34f, center = Offset(w * 0.20f, h * 0.34f))
            drawCircle(MedCrimson, radius = 20f, center = Offset(w * 0.20f, h * 0.34f), style = Stroke(width = 5f))
            // Tubules path: PCT -> Loop of Henle -> DCT -> Collecting duct
            val tub = Path().apply {
                moveTo(w * 0.28f, h * 0.34f)
                lineTo(w * 0.42f, h * 0.26f)
                lineTo(w * 0.46f, h * 0.80f)
                lineTo(w * 0.56f, h * 0.80f)
                lineTo(w * 0.60f, h * 0.28f)
                lineTo(w * 0.78f, h * 0.28f)
            }
            drawPath(tub, Color(0xFFF59E0B), style = Stroke(width = 11f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            // Collecting duct
            drawLine(MedPrimaryBlue, Offset(w * 0.78f, h * 0.14f), Offset(w * 0.78f, h * 0.86f), strokeWidth = 14f, cap = StrokeCap.Round)
        }
        LegendChips(
            listOf(
                MedCrimson to if (isPs) "ګلومیرولس (تصفیه)" else "Glomerulus",
                Color(0xFFF59E0B) to if (isPs) "PCT / هنلي لوپ / DCT" else "Tubules & Loop",
                MedPrimaryBlue to if (isPs) "راټولوونکی نل" else "Collecting Duct"
            )
        )
    }
}

@Composable
private fun InjectionAnglesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(175.dp)) {
            val w = size.width; val h = size.height
            // 4 tissue layers
            drawRect(Color(0xFFFDE68A), Offset(16f, h * 0.46f), Size(w - 32f, h * 0.10f)) // Epidermis/Dermis
            drawRect(Color(0xFFFED7AA), Offset(16f, h * 0.56f), Size(w - 32f, h * 0.15f)) // SC fat
            drawRect(Color(0xFFFCA5A5), Offset(16f, h * 0.71f), Size(w - 32f, h * 0.22f)) // Muscle
            // Needles: IM 90°, SC 45°, IV 25°, ID 15°
            drawLine(MedCrimson, Offset(w * 0.16f, h * 0.14f), Offset(w * 0.16f, h * 0.82f), strokeWidth = 6f, cap = StrokeCap.Round) // IM
            drawLine(MedPrimaryBlue, Offset(w * 0.34f, h * 0.24f), Offset(w * 0.44f, h * 0.64f), strokeWidth = 6f, cap = StrokeCap.Round) // SC
            drawLine(MedAzure, Offset(w * 0.56f, h * 0.36f), Offset(w * 0.70f, h * 0.58f), strokeWidth = 5f, cap = StrokeCap.Round) // IV
            drawLine(MedEmeraldDark, Offset(w * 0.76f, h * 0.40f), Offset(w * 0.91f, h * 0.49f), strokeWidth = 5f, cap = StrokeCap.Round) // ID
        }
        LegendChips(
            listOf(
                MedCrimson to "IM 90°",
                MedPrimaryBlue to "SC 45°",
                MedAzure to "IV 15–30°",
                MedEmeraldDark to "ID 10–15°"
            )
        )
    }
}

@Composable
private fun LabTubesDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(155.dp)) {
            val tubes = listOf(
                Color(0xFF7C3AED), // EDTA Purple
                Color(0xFFDC2626), // Serum Red
                Color(0xFF2563EB), // Citrate Blue
                Color(0xFF475569), // Glucose Gray
                Color(0xFF10B981)  // Heparin Green
            )
            val step = size.width / (tubes.size + 1)
            tubes.forEachIndexed { idx, col ->
                val cx = step * (idx + 1)
                // Glass body
                drawRoundRect(Color.White, Offset(cx - 18f, 38f), Size(36f, 98f), CornerRadius(18f, 18f))
                drawRoundRect(Color(0xFF94A3B8), Offset(cx - 18f, 38f), Size(36f, 98f), CornerRadius(18f, 18f), style = Stroke(width = 3f))
                // Sample fluid
                drawRoundRect(Color(0xFFB91C1C).copy(alpha = 0.72f), Offset(cx - 14f, 82f), Size(28f, 48f), CornerRadius(14f, 14f))
                // Cap
                drawRoundRect(col, Offset(cx - 21f, 22f), Size(42f, 22f), CornerRadius(8f, 8f))
            }
        }
        LegendChips(
            listOf(
                Color(0xFF7C3AED) to if (isPs) "EDTA (CBC)" else "EDTA: CBC",
                Color(0xFFDC2626) to if (isPs) "سیرم (کیمیا)" else "Red: Serum",
                Color(0xFF2563EB) to if (isPs) "سیټریټ (INR)" else "Blue: Coag",
                Color(0xFF475569) to if (isPs) "شکر (NaF)" else "Gray: Glucose",
                Color(0xFF10B981) to if (isPs) "هپارین" else "Green: Plasma"
            )
        )
    }
}

@Composable
private fun ChestXraySchematicDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFF0F172A))) {
        Canvas(Modifier.fillMaxWidth().height(165.dp)) {
            val cx = size.width / 2f; val cy = size.height / 2f
            // Air-filled lung fields (dark)
            drawOval(Color(0xFF1E293B), Offset(cx - 110f, 18f), Size(88f, 128f))
            drawOval(Color(0xFF1E293B), Offset(cx + 22f, 18f), Size(88f, 128f))
            // Cardiac silhouette (radiopaque white)
            drawOval(Color(0xFFE2E8F0).copy(alpha = 0.85f), Offset(cx - 32f, 66f), Size(80f, 76f))
            // Spine column
            drawRoundRect(Color(0xFFF1F5F9).copy(alpha = 0.7f), Offset(cx - 12f, 12f), Size(24f, 140f), CornerRadius(8f, 8f))
            // Right-lower consolidation patch
            drawCircle(Color(0xFFFFFFFF).copy(alpha = 0.55f), radius = 26f, center = Offset(cx - 64f, 108f))
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            Text(if (isPs) "■ هوا (تور)" else "■ Air (Dark)", style = MaterialTheme.typography.labelSmall, color = Color(0xFF94A3B8))
            Text(if (isPs) "■ هډوکی/زړه (سپین)" else "■ Bone/Heart (White)", style = MaterialTheme.typography.labelSmall, color = Color.White)
            Text(if (isPs) "● سینه بغل داغ" else "● Consolidation", style = MaterialTheme.typography.labelSmall, color = MedEmerald)
        }
    }
}

@Composable
private fun PathoProgressionDiagram(lang: AppLanguage, modifier: Modifier = Modifier) {
    val isPs = lang == AppLanguage.PS
    Column(modifier.fillMaxWidth().background(Color(0xFFF8FAFC))) {
        Canvas(Modifier.fillMaxWidth().height(110.dp)) {
            val cols = listOf(MedPrimaryBlue, Color(0xFFD97706), MedCrimson, MedEmeraldDark)
            val step = size.width / 4f
            cols.forEachIndexed { i, col ->
                val cx = step * i + step / 2f
                val cy = size.height / 2f
                if (i < cols.lastIndex) {
                    drawLine(Color(0xFFCBD5E1), Offset(cx + 26f, cy), Offset(cx + step - 26f, cy), strokeWidth = 6f)
                }
                drawCircle(col.copy(alpha = 0.16f), radius = 30f, center = Offset(cx, cy))
                drawCircle(col, radius = 20f, center = Offset(cx, cy))
            }
        }
        LegendChips(
            listOf(
                MedPrimaryBlue to if (isPs) "۱. لامل" else "1. Etiology",
                Color(0xFFD97706) to if (isPs) "۲. نسجي زیان" else "2. Injury",
                MedCrimson to if (isPs) "۳. نښې/علایم" else "3. Signs/Symptoms",
                MedEmeraldDark to if (isPs) "۴. درملنه" else "4. Intervention"
            )
        )
    }
}
