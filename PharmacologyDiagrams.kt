package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.exp

/**
 * Bilingual 2D educational pharmacology vector schematics (lightweight, 4GB RAM friendly).
 * Explicitly labeled as 2D educational diagrams — NOT 3D models or clinical photographs.
 */
@Composable
fun PharmacologyDiagramBadge(isPashto: Boolean) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSecondaryContainer)
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isPashto)
                    "۲D تعلیمي فارماکولوژي ډیاګرام — دا ۳D ماډل یا کلینیکي انځور نه دی"
                else
                    "2D Educational Pharmacology Diagram — Not a 3D Model or Clinical Photograph",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@Composable
fun MechanismActionDiagram(
    diagramMode: String,
    genericName: String,
    isPashto: Boolean,
    modifier: Modifier = Modifier
) {
    val label = when (diagramMode) {
        "CELL_WALL" -> if (isPashto) "د حجروي دیوال/غشا بندول" else "Cell Wall / Membrane Target"
        "DNA_RNA" -> if (isPashto) "د DNA / RNA تکثر بندول" else "DNA / RNA / Replication Block"
        "ENZYME" -> if (isPashto) "د انزایم فعالیت بندول" else "Enzyme Inhibition Pathway"
        "ION_CHANNEL" -> if (isPashto) "د آیون کانال کنټرول (Na+/K+/Ca2+)" else "Ion Channel Modulation"
        "HORMONE" -> if (isPashto) "هورموني / هستوي ریسپټر" else "Hormone / Nuclear Receptor"
        "IMMUNE" -> if (isPashto) "معافیتي او انټي باډي غبرګون" else "Immune / Antibody Response"
        "METABOLIC" -> if (isPashto) "میتابولیک لار تنظیم" else "Metabolic / Biochemical Pathway"
        else -> if (isPashto) "د ریسپټر اغېز (Agonist/Antagonist)" else "Receptor Binding (Agonist / Antagonist)"
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "${if (isPashto) "د عمل میکانیزم:" else "Mechanism:"} $label",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Canvas(modifier = Modifier.fillMaxWidth().height(126.dp)) {
            val w = size.width
            val h = size.height
            val paint = android.graphics.Paint().apply {
                isAntiAlias = true
                textSize = 26f
                textAlign = android.graphics.Paint.Align.CENTER
                color = android.graphics.Color.WHITE
                isFakeBoldText = true
            }
            // Box 1: Drug molecule
            drawRoundRect(Color(0xFF0F766E), Offset(w * 0.04f, h * 0.25f), Size(w * 0.24f, h * 0.48f), CornerRadius(18f, 18f))
            drawContext.canvas.nativeCanvas.drawText(
                genericName.take(11), w * 0.16f, h * 0.54f, paint
            )
            // Arrow 1 -> 2
            drawLine(Color(0xFF0F766E), Offset(w * 0.29f, h * 0.49f), Offset(w * 0.37f, h * 0.49f), strokeWidth = 5f, cap = StrokeCap.Round)
            // Box 2: Target
            drawRoundRect(Color(0xFF1D4ED8), Offset(w * 0.38f, h * 0.18f), Size(w * 0.24f, h * 0.62f), CornerRadius(24f, 24f))
            drawContext.canvas.nativeCanvas.drawText(diagramMode.take(10), w * 0.50f, h * 0.53f, paint)
            // Arrow 2 -> 3
            drawLine(Color(0xFF1D4ED8), Offset(w * 0.63f, h * 0.49f), Offset(w * 0.71f, h * 0.49f), strokeWidth = 5f, cap = StrokeCap.Round)
            // Box 3: Effect
            drawRoundRect(Color(0xFF047857), Offset(w * 0.72f, h * 0.25f), Size(w * 0.24f, h * 0.48f), CornerRadius(18f, 18f))
            drawContext.canvas.nativeCanvas.drawText("Effect", w * 0.84f, h * 0.53f, paint)
        }
    }
}

@Composable
fun PharmacokineticsCurveDiagram(
    curveType: String,
    isPashto: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = if (isPashto) "د وینې غلظت گراف (PK Curve)" else "Pharmacokinetic Plasma Curve (Conceptual)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Canvas(modifier = Modifier.fillMaxWidth().height(150.dp)) {
            val w = size.width
            val h = size.height
            val padL = 26f
            val padB = 26f
            val pw = w - padL - 16f
            val ph = h - padB - 18f

            // Axes
            drawLine(Color(0xFF64748B), Offset(padL, 12f), Offset(padL, h - padB), 3f)
            drawLine(Color(0xFF64748B), Offset(padL, h - padB), Offset(w - 12f, h - padB), 3f)

            // Therapeutic window band
            drawRect(
                color = Color(0x2810B981),
                topLeft = Offset(padL, 18f + ph * 0.24f),
                size = Size(pw, ph * 0.42f)
            )
            // MTC dashed line
            drawLine(
                Color(0xFFDC2626), Offset(padL, 18f + ph * 0.24f), Offset(w - 12f, 18f + ph * 0.24f),
                strokeWidth = 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
            )
            // MEC dashed line
            drawLine(
                Color(0xFF059669), Offset(padL, 18f + ph * 0.66f), Offset(w - 12f, 18f + ph * 0.66f),
                strokeWidth = 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
            )

            // Plasma curve
            val path = Path()
            val samples = 90
            for (i in 0..samples) {
                val u = i.toFloat() / samples
                val normY = when (curveType) {
                    "IV_BOLUS" -> exp((-u * 3.4).toDouble()).toFloat() * 0.88f
                    "EXTENDED_RELEASE" -> (1f - exp((-u * 5.0).toDouble()).toFloat()) * exp((-u * 1.1).toDouble()).toFloat() * 1.1f
                    "TOPICAL" -> (1f - exp((-u * 3.5).toDouble()).toFloat()) * exp((-u * 1.8).toDouble()).toFloat() * 0.35f
                    else -> (1f - exp((-u * 9.0).toDouble()).toFloat()) * exp((-u * 2.2).toDouble()).toFloat() * 1.15f
                }.coerceIn(0f, 0.96f)
                val x = padL + u * pw
                val y = (h - padB) - normY * ph
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, Color(0xFF1D4ED8), style = Stroke(width = 5f, cap = StrokeCap.Round))

            val p = android.graphics.Paint().apply {
                isAntiAlias = true
                textSize = 22f
                color = android.graphics.Color.rgb(51, 65, 85)
            }
            drawContext.canvas.nativeCanvas.drawText("Toxicity", padL + 8f, 14f + ph * 0.22f, p)
            drawContext.canvas.nativeCanvas.drawText("Therapeutic Window", padL + 8f, 18f + ph * 0.48f, p)
            drawContext.canvas.nativeCanvas.drawText("Time →", w - 90f, h - 6f, p)
        }
        Text(
            text = if (isPashto)
                "شنه برخه = اغېزمن خوندي حد • سره کرښه = زهریت حد (MTC)"
            else
                "Green band = Therapeutic Window • Red dashed = Toxic threshold (MTC)",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun RoutesBioavailabilityDiagram(isPashto: Boolean, modifier: Modifier = Modifier) {
    val rows = listOf(
        Triple("IV", 1.00f, Color(0xFFDC2626)),
        Triple("IM", 0.85f, Color(0xFFEA580C)),
        Triple("SC", 0.78f, Color(0xFFD97706)),
        Triple("PO", 0.55f, Color(0xFF2563EB)),
        Triple("Inhaled", 0.30f, Color(0xFF0D9488)),
        Triple("Topical", 0.12f, Color(0xFF64748B))
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = if (isPashto) "د ورکولو لارې او چټک جذب (عمومي مفهوم)" else "Administration Routes — Typical Relative Onset/Bioavailability",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        rows.forEach { (route, frac, col) ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(route, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.width(58.dp))
                Canvas(modifier = Modifier.weight(1f).height(14.dp)) {
                    drawRoundRect(Color(0x2264748B), Offset.Zero, size, CornerRadius(10f, 10f))
                    drawRoundRect(col, Offset.Zero, Size(size.width * frac, size.height), CornerRadius(10f, 10f))
                }
                Spacer(Modifier.width(8.dp))
                Text("${(frac * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, modifier = Modifier.width(36.dp))
            }
        }
        Text(
            text = if (isPashto) "یوازې تعلیمي پرتله؛ حقیقي جذب د هر درمل لپاره توپیر لري." else "Conceptual illustration only; actual bioavailability varies per drug.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun MedicationFiveRightsCard(isPashto: Boolean) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFEFF6FF),
        modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFF93C5FD), RoundedCornerShape(14.dp))
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
            Icon(Icons.Default.Shield, contentDescription = null, tint = Color(0xFF1D4ED8), modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    if (isPashto) "د درملو د خوندیتوب ۵ حقونه + ۲ ځله چک" else "Medication Safety — 5 Rights + Double Check",
                    style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A)
                )
                Text(
                    if (isPashto)
                        "۱. سم ناروغ • ۲. سم درمل • ۳. سم دوز • ۴. سمه لاره • ۵. سم وخت (+ حساسیت او ثبت)"
                    else
                        "1. Right Patient • 2. Right Drug • 3. Right Dose • 4. Right Route • 5. Right Time (+ Allergy & Documentation)",
                    style = MaterialTheme.typography.bodySmall, color = Color(0xFF1E3A8A)
                )
            }
        }
    }
}
