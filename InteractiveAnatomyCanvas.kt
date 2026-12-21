package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.RotateLeft
import androidx.compose.material.icons.automirrored.filled.RotateRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AnatomyHotspot
import com.example.data.model.BiText
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Interactive 2D vector schematic viewer for all 14 human body systems.
 * Supports pinch-zoom, drag-pan, two-finger rotation, accessible button controls,
 * and tappable hotspot pins aligned with the transformed coordinate system.
 *
 * Clearly labeled as a 2D educational schematic (NOT a 3D model or clinical scan).
 */
@Composable
fun InteractiveAnatomyCanvas(
    diagramKey: String,
    crossSectionLabel: BiText,
    hotspots: List<AnatomyHotspot>,
    selectedHotspotId: String?,
    onSelectHotspot: (AnatomyHotspot) -> Unit,
    isPashto: Boolean,
    modifier: Modifier = Modifier
) {
    var scale by remember(diagramKey) { mutableFloatStateOf(1f) }
    var rotationDeg by remember(diagramKey) { mutableFloatStateOf(0f) }
    var panOffset by remember(diagramKey) { mutableStateOf(Offset.Zero) }

    LaunchedEffect(diagramKey) {
        scale = 1f
        rotationDeg = 0f
        panOffset = Offset.Zero
    }

    val surfaceVariant = MaterialTheme.colorScheme.surfaceContainerLow
    val primary = MaterialTheme.colorScheme.primary
    val borderColor = MaterialTheme.colorScheme.outlineVariant

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(surfaceVariant)
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Explicit safety & educational clarity banner
        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (isPashto)
                        "متقابل ۲D تعلیمي طرحه — دا ۳D ماډل یا طبي سکن نه دی"
                    else
                        "Interactive 2D Schematic — Not a 3D Model or Clinical Scan",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Cross-section label
        Text(
            text = crossSectionLabel.get(isPashto),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Transformable schematic canvas with overlay hotspot pins
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.12f)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFF6F9FC))
                .border(1.dp, Color(0xFFD5E1EC), RoundedCornerShape(16.dp))
                .clipToBounds()
                .pointerInput(diagramKey) {
                    detectTransformGestures { _, pan, zoom, rotation ->
                        scale = (scale * zoom).coerceIn(1f, 3.5f)
                        rotationDeg = ((rotationDeg + rotation + 180f) % 360f) - 180f
                        val maxPan = 220f * scale
                        panOffset = Offset(
                            x = (panOffset.x + pan.x).coerceIn(-maxPan, maxPan),
                            y = (panOffset.y + pan.y).coerceIn(-maxPan, maxPan)
                        )
                    }
                }
                .testTag("anatomy_canvas_$diagramKey")
        ) {
            val density = LocalDensity.current
            val widthPx = with(density) { maxWidth.toPx() }
            val heightPx = with(density) { maxHeight.toPx() }
            val cx = widthPx / 2f
            val cy = heightPx / 2f
            val rad = (rotationDeg * PI / 180.0)
            val cosR = cos(rad).toFloat()
            val sinR = sin(rad).toFloat()

            // Base vector schematic layer
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        rotationZ = rotationDeg,
                        translationX = panOffset.x,
                        translationY = panOffset.y
                    )
            ) {
                drawMedicalGrid()
                drawSystemSchematic(diagramKey)
            }

            // Crisp, fixed-size tappable hotspot pins tracking transformed positions
            val halfTouchPx = with(density) { 24.dp.toPx() }
            hotspots.forEachIndexed { index, hotspot ->
                val rawX = hotspot.xFraction * widthPx - cx
                val rawY = hotspot.yFraction * heightPx - cy
                val scaledX = rawX * scale
                val scaledY = rawY * scale
                val rotX = scaledX * cosR - scaledY * sinR
                val rotY = scaledX * sinR + scaledY * cosR
                val finalX = cx + rotX + panOffset.x
                val finalY = cy + rotY + panOffset.y
                val isSelected = hotspot.id == selectedHotspotId

                Box(
                    modifier = Modifier
                        .offset {
                            IntOffset(
                                x = (finalX - halfTouchPx).roundToInt(),
                                y = (finalY - halfTouchPx).roundToInt()
                            )
                        }
                        .size(48.dp)
                        .clickable { onSelectHotspot(hotspot) }
                        .testTag("anatomy_pin_${hotspot.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        modifier = Modifier.size(if (isSelected) 32.dp else 26.dp),
                        shape = CircleShape,
                        color = if (isSelected) Color(0xFFD32F2F) else primary,
                        shadowElevation = if (isSelected) 6.dp else 3.dp,
                        border = androidx.compose.foundation.BorderStroke(
                            width = if (isSelected) 2.5.dp else 1.5.dp,
                            color = Color.White
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${index + 1}",
                                color = Color.White,
                                fontSize = if (isSelected) 13.sp else 11.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }

            // Corner zoom indicator
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp),
                shape = RoundedCornerShape(8.dp),
                color = Color.Black.copy(alpha = 0.62f)
            ) {
                Text(
                    text = "${(scale * 100).roundToInt()}% · ${rotationDeg.roundToInt()}°",
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }

        // Accessible 48dp transformation controls toolbar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { scale = (scale + 0.35f).coerceAtMost(3.5f) },
                modifier = Modifier.testTag("anatomy_zoom_in")
            ) {
                Icon(Icons.Default.ZoomIn, contentDescription = if (isPashto) "نږدې کول" else "Zoom in")
            }
            IconButton(
                onClick = {
                    scale = (scale - 0.35f).coerceAtLeast(1f)
                    if (scale == 1f) panOffset = Offset.Zero
                },
                modifier = Modifier.testTag("anatomy_zoom_out")
            ) {
                Icon(Icons.Default.ZoomOut, contentDescription = if (isPashto) "لرې کول" else "Zoom out")
            }
            IconButton(
                onClick = { rotationDeg = ((rotationDeg - 30f + 180f) % 360f) - 180f },
                modifier = Modifier.testTag("anatomy_rotate_left")
            ) {
                Icon(Icons.AutoMirrored.Filled.RotateLeft, contentDescription = if (isPashto) "کیڼ اړول" else "Rotate left")
            }
            IconButton(
                onClick = { rotationDeg = ((rotationDeg + 30f + 180f) % 360f) - 180f },
                modifier = Modifier.testTag("anatomy_rotate_right")
            ) {
                Icon(Icons.AutoMirrored.Filled.RotateRight, contentDescription = if (isPashto) "ښي اړول" else "Rotate right")
            }
            IconButton(
                onClick = {
                    scale = 1f
                    rotationDeg = 0f
                    panOffset = Offset.Zero
                },
                modifier = Modifier.testTag("anatomy_reset_view")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = if (isPashto) "بیا تنظیم" else "Reset view")
            }
        }
    }
}

private fun DrawScope.drawMedicalGrid() {
    val step = size.minDimension / 12f
    val gridColor = Color(0xFFE3EDF5)
    var x = step
    while (x < size.width) {
        drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
        x += step
    }
    var y = step
    while (y < size.height) {
        drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
        y += step
    }
}

private fun DrawScope.drawSystemSchematic(diagramKey: String) {
    val w = size.width
    val h = size.height
    when (diagramKey) {
        "adv_skel" -> drawSkeletalSchematic(w, h)
        "adv_musc" -> drawMuscularSchematic(w, h)
        "adv_neuro" -> drawNervousSchematic(w, h)
        "adv_cardio" -> drawCardioSchematic(w, h)
        "adv_resp" -> drawRespSchematic(w, h)
        "adv_gi" -> drawDigestiveSchematic(w, h)
        "adv_urinary" -> drawUrinarySchematic(w, h)
        "adv_repro" -> drawReproductiveSchematic(w, h)
        "adv_endo" -> drawEndocrineSchematic(w, h)
        "adv_lymph" -> drawLymphaticSchematic(w, h)
        "adv_immune" -> drawImmuneSchematic(w, h)
        "adv_skin" -> drawSkinSchematic(w, h)
        "adv_senses" -> drawSensesSchematic(w, h)
        "adv_heme" -> drawHemeSchematic(w, h)
        else -> drawCardioSchematic(w, h)
    }
}

private fun DrawScope.drawSkeletalSchematic(w: Float, h: Float) {
    val bone = Color(0xFFEFE8D8)
    val outline = Color(0xFF7B6B54)
    val marrow = Color(0xFFC95A5A)
    // Skull
    drawCircle(bone, radius = w * 0.09f, center = Offset(w * 0.50f, h * 0.14f))
    drawCircle(outline, radius = w * 0.09f, center = Offset(w * 0.50f, h * 0.14f), style = Stroke(3.5f))
    // Spine
    drawLine(outline, Offset(w * 0.50f, h * 0.23f), Offset(w * 0.50f, h * 0.58f), strokeWidth = 10f, cap = StrokeCap.Round)
    drawLine(bone, Offset(w * 0.50f, h * 0.23f), Offset(w * 0.50f, h * 0.58f), strokeWidth = 6f, cap = StrokeCap.Round)
    // Ribcage
    for (i in 0..4) {
        val ry = h * (0.28f + i * 0.042f)
        val rw = w * (0.14f + (if (i < 3) i else 4 - i) * 0.02f)
        drawOval(outline, Offset(w * 0.50f - rw, ry - 8f), Size(rw * 2, 22f), style = Stroke(3.5f))
    }
    // Pelvis
    drawRoundRect(bone, Offset(w * 0.36f, h * 0.54f), Size(w * 0.28f, h * 0.08f), CornerRadius(24f, 24f))
    drawRoundRect(outline, Offset(w * 0.36f, h * 0.54f), Size(w * 0.28f, h * 0.08f), CornerRadius(24f, 24f), style = Stroke(3.5f))
    // Femur & marrow cross-section highlight
    drawLine(outline, Offset(w * 0.42f, h * 0.62f), Offset(w * 0.42f, h * 0.86f), strokeWidth = 18f, cap = StrokeCap.Round)
    drawLine(bone, Offset(w * 0.42f, h * 0.62f), Offset(w * 0.42f, h * 0.86f), strokeWidth = 12f, cap = StrokeCap.Round)
    drawLine(marrow, Offset(w * 0.42f, h * 0.68f), Offset(w * 0.42f, h * 0.78f), strokeWidth = 5f, cap = StrokeCap.Round)
    // Second leg & knee capsule
    drawLine(outline, Offset(w * 0.58f, h * 0.62f), Offset(w * 0.58f, h * 0.88f), strokeWidth = 16f, cap = StrokeCap.Round)
    drawLine(bone, Offset(w * 0.58f, h * 0.62f), Offset(w * 0.58f, h * 0.88f), strokeWidth = 10f, cap = StrokeCap.Round)
    drawCircle(Color(0xFF90CAF9), radius = w * 0.045f, center = Offset(w * 0.58f, h * 0.86f))
    drawCircle(Color(0xFF1565C0), radius = w * 0.045f, center = Offset(w * 0.58f, h * 0.86f), style = Stroke(2.5f))
}

private fun DrawScope.drawMuscularSchematic(w: Float, h: Float) {
    val muscle = Color(0xFFD96459)
    val deep = Color(0xFFA63A32)
    val tendon = Color(0xFFEBE4D3)
    // Torso outline
    drawRoundRect(Color(0xFFF3DDD9), Offset(w * 0.31f, h * 0.22f), Size(w * 0.38f, h * 0.36f), CornerRadius(32f, 32f))
    // Deltoid
    drawOval(muscle, Offset(w * 0.21f, h * 0.19f), Size(w * 0.18f, h * 0.14f))
    drawOval(deep, Offset(w * 0.21f, h * 0.19f), Size(w * 0.18f, h * 0.14f), style = Stroke(3f))
    // Biceps & tendon
    drawOval(muscle, Offset(w * 0.64f, h * 0.27f), Size(w * 0.16f, h * 0.20f))
    drawLine(tendon, Offset(w * 0.72f, h * 0.45f), Offset(w * 0.72f, h * 0.54f), strokeWidth = 10f, cap = StrokeCap.Round)
    // Diaphragm dome
    val path = Path().apply {
        moveTo(w * 0.33f, h * 0.46f)
        quadraticTo(w * 0.50f, h * 0.36f, w * 0.67f, h * 0.46f)
    }
    drawPath(path, Color(0xFF8D2828), style = Stroke(12f, cap = StrokeCap.Round))
    // Vastus lateralis
    drawOval(muscle, Offset(w * 0.30f, h * 0.59f), Size(w * 0.16f, h * 0.25f))
    drawOval(deep, Offset(w * 0.30f, h * 0.59f), Size(w * 0.16f, h * 0.25f), style = Stroke(3f))
    // Calf + Achilles tendon
    drawOval(muscle, Offset(w * 0.53f, h * 0.62f), Size(w * 0.14f, h * 0.19f))
    drawLine(tendon, Offset(w * 0.60f, h * 0.80f), Offset(w * 0.60f, h * 0.91f), strokeWidth = 11f, cap = StrokeCap.Round)
}

private fun DrawScope.drawNervousSchematic(w: Float, h: Float) {
    val brain = Color(0xFFF3C6C6)
    val brainEdge = Color(0xFF8E4A56)
    val nerve = Color(0xFFF5B700)
    // Cerebrum lobes
    drawOval(brain, Offset(w * 0.29f, h * 0.08f), Size(w * 0.42f, h * 0.22f))
    drawOval(brainEdge, Offset(w * 0.29f, h * 0.08f), Size(w * 0.42f, h * 0.22f), style = Stroke(3.5f))
    drawLine(brainEdge, Offset(w * 0.50f, h * 0.09f), Offset(w * 0.50f, h * 0.29f), strokeWidth = 2.5f)
    // Brainstem
    drawRoundRect(Color(0xFFE9A8A8), Offset(w * 0.45f, h * 0.29f), Size(w * 0.10f, h * 0.13f), CornerRadius(12f, 12f))
    // Spinal cord (ending L1-L2)
    drawLine(Color(0xFFD48806), Offset(w * 0.50f, h * 0.42f), Offset(w * 0.50f, h * 0.68f), strokeWidth = 12f, cap = StrokeCap.Round)
    drawLine(Color(0xFFFFE082), Offset(w * 0.50f, h * 0.42f), Offset(w * 0.50f, h * 0.68f), strokeWidth = 6f, cap = StrokeCap.Round)
    // Peripheral nerves branching out
    for (i in 0..4) {
        val y = h * (0.45f + i * 0.06f)
        drawLine(nerve, Offset(w * 0.50f, y), Offset(w * 0.24f, y + h * 0.10f), strokeWidth = 3f)
        drawLine(nerve, Offset(w * 0.50f, y), Offset(w * 0.76f, y + h * 0.08f), strokeWidth = 3f)
    }
    // Vagus path
    val vagus = Path().apply {
        moveTo(w * 0.55f, h * 0.36f)
        cubicTo(w * 0.76f, h * 0.40f, w * 0.78f, h * 0.55f, w * 0.68f, h * 0.65f)
    }
    drawPath(vagus, Color(0xFF00897B), style = Stroke(4.5f, cap = StrokeCap.Round))
}

private fun DrawScope.drawCardioSchematic(w: Float, h: Float) {
    // Aorta arch
    val aorta = Path().apply {
        moveTo(w * 0.52f, h * 0.38f)
        lineTo(w * 0.52f, h * 0.17f)
        quadraticTo(w * 0.58f, h * 0.08f, w * 0.66f, h * 0.20f)
        lineTo(w * 0.66f, h * 0.40f)
    }
    drawPath(aorta, Color(0xFFD32F2F), style = Stroke(18f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    // SVC
    drawLine(Color(0xFF1976D2), Offset(w * 0.33f, h * 0.12f), Offset(w * 0.33f, h * 0.35f), strokeWidth = 14f, cap = StrokeCap.Round)
    // Heart silhouette
    val heart = Path().apply {
        moveTo(w * 0.50f, h * 0.30f)
        cubicTo(w * 0.22f, h * 0.24f, w * 0.18f, h * 0.62f, w * 0.52f, h * 0.80f)
        cubicTo(w * 0.80f, h * 0.62f, w * 0.78f, h * 0.26f, w * 0.50f, h * 0.30f)
    }
    drawPath(heart, Color(0xFFEF9A9A))
    drawPath(heart, Color(0xFFB71C1C), style = Stroke(4f))
    // Right atrium/ventricle tint (deoxygenated blue)
    drawOval(Color(0xFF64B5F6).copy(alpha = 0.65f), Offset(w * 0.27f, h * 0.30f), Size(w * 0.21f, h * 0.20f))
    drawOval(Color(0xFF42A5F5).copy(alpha = 0.65f), Offset(w * 0.30f, h * 0.50f), Size(w * 0.19f, h * 0.22f))
    // Left atrium/ventricle tint (oxygenated red)
    drawOval(Color(0xFFE57373).copy(alpha = 0.8f), Offset(w * 0.52f, h * 0.30f), Size(w * 0.19f, h * 0.20f))
    drawOval(Color(0xFFD32F2F).copy(alpha = 0.85f), Offset(w * 0.51f, h * 0.50f), Size(w * 0.21f, h * 0.24f))
    // Septum & AV valves
    drawLine(Color(0xFF7F0000), Offset(w * 0.50f, h * 0.30f), Offset(w * 0.51f, h * 0.77f), strokeWidth = 5f)
    drawLine(Color.White, Offset(w * 0.30f, h * 0.49f), Offset(w * 0.47f, h * 0.49f), strokeWidth = 5f)
    drawLine(Color.White, Offset(w * 0.53f, h * 0.49f), Offset(w * 0.70f, h * 0.49f), strokeWidth = 5f)
    // Capillary bed corner
    drawOval(Color(0xFFCE93D8).copy(alpha = 0.55f), Offset(w * 0.72f, h * 0.72f), Size(w * 0.18f, h * 0.14f))
    drawOval(Color(0xFF6A1B9A), Offset(w * 0.72f, h * 0.72f), Size(w * 0.18f, h * 0.14f), style = Stroke(2.5f))
}

private fun DrawScope.drawRespSchematic(w: Float, h: Float) {
    // Trachea
    drawRoundRect(Color(0xFFCFD8DC), Offset(w * 0.46f, h * 0.08f), Size(w * 0.08f, h * 0.26f), CornerRadius(10f, 10f))
    for (i in 0..5) {
        val y = h * (0.11f + i * 0.036f)
        drawLine(Color(0xFF546E7A), Offset(w * 0.46f, y), Offset(w * 0.54f, y), strokeWidth = 2.5f)
    }
    // Right & left lungs
    drawOval(Color(0xFFF8BBD0), Offset(w * 0.16f, h * 0.34f), Size(w * 0.28f, h * 0.44f))
    drawOval(Color(0xFFC2185B), Offset(w * 0.16f, h * 0.34f), Size(w * 0.28f, h * 0.44f), style = Stroke(3.5f))
    drawOval(Color(0xFFF48FB1), Offset(w * 0.56f, h * 0.34f), Size(w * 0.26f, h * 0.42f))
    drawOval(Color(0xFFC2185B), Offset(w * 0.56f, h * 0.34f), Size(w * 0.26f, h * 0.42f), style = Stroke(3.5f))
    // Right lung 3 lobes fissures
    drawLine(Color(0xFFAD1457), Offset(w * 0.17f, h * 0.52f), Offset(w * 0.43f, h * 0.56f), strokeWidth = 2.5f)
    drawLine(Color(0xFFAD1457), Offset(w * 0.19f, h * 0.64f), Offset(w * 0.42f, h * 0.66f), strokeWidth = 2.5f)
    // Left lung 2 lobes fissure
    drawLine(Color(0xFFAD1457), Offset(w * 0.57f, h * 0.54f), Offset(w * 0.81f, h * 0.60f), strokeWidth = 2.5f)
    // Main bronchi
    drawLine(Color(0xFF607D8B), Offset(w * 0.50f, h * 0.32f), Offset(w * 0.33f, h * 0.42f), strokeWidth = 10f, cap = StrokeCap.Round)
    drawLine(Color(0xFF607D8B), Offset(w * 0.50f, h * 0.32f), Offset(w * 0.67f, h * 0.42f), strokeWidth = 8f, cap = StrokeCap.Round)
    // Alveolar zoom cluster
    val cx = w * 0.72f
    val cy = h * 0.80f
    drawCircle(Color(0xFFE1F5FE), radius = 34f, center = Offset(cx, cy))
    drawCircle(Color(0xFF0277BD), radius = 34f, center = Offset(cx, cy), style = Stroke(2.5f))
    for (angle in listOf(0, 120, 240)) {
        val r = angle * PI / 180.0
        drawCircle(Color(0xFF81D4FA), radius = 12f, center = Offset(cx + (cos(r) * 14).toFloat(), cy + (sin(r) * 14).toFloat()))
    }
}

private fun DrawScope.drawDigestiveSchematic(w: Float, h: Float) {
    // Esophagus
    drawLine(Color(0xFFE5989B), Offset(w * 0.50f, h * 0.08f), Offset(w * 0.50f, h * 0.28f), strokeWidth = 12f, cap = StrokeCap.Round)
    // Liver (RUQ)
    val liver = Path().apply {
        moveTo(w * 0.20f, h * 0.30f)
        quadraticTo(w * 0.42f, h * 0.24f, w * 0.52f, h * 0.34f)
        quadraticTo(w * 0.38f, h * 0.46f, w * 0.20f, h * 0.44f)
        close()
    }
    drawPath(liver, Color(0xFF8D493A))
    // Gallbladder
    drawOval(Color(0xFF2E7D32), Offset(w * 0.34f, h * 0.43f), Size(w * 0.08f, h * 0.06f))
    // Stomach (LUQ)
    drawOval(Color(0xFFF2B5A7), Offset(w * 0.48f, h * 0.28f), Size(w * 0.26f, h * 0.20f))
    drawOval(Color(0xFFB56576), Offset(w * 0.48f, h * 0.28f), Size(w * 0.26f, h * 0.20f), style = Stroke(3.5f))
    // Pancreas
    drawRoundRect(Color(0xFFF9DC5C), Offset(w * 0.44f, h * 0.47f), Size(w * 0.26f, h * 0.07f), CornerRadius(18f, 18f))
    // Large intestine frame
    drawRoundRect(Color(0xFFC8A98E), Offset(w * 0.23f, h * 0.57f), Size(w * 0.54f, h * 0.30f), CornerRadius(32f, 32f), style = Stroke(18f))
    // Small intestine coils
    drawRoundRect(Color(0xFFF4A261), Offset(w * 0.32f, h * 0.64f), Size(w * 0.36f, h * 0.17f), CornerRadius(24f, 24f))
}

private fun DrawScope.drawUrinarySchematic(w: Float, h: Float) {
    val kidney = Color(0xFFA44A3F)
    // Left & right kidneys
    drawOval(kidney, Offset(w * 0.22f, h * 0.20f), Size(w * 0.18f, h * 0.25f))
    drawOval(kidney, Offset(w * 0.60f, h * 0.20f), Size(w * 0.18f, h * 0.25f))
    // Central vessels
    drawLine(Color(0xFFD32F2F), Offset(w * 0.47f, h * 0.10f), Offset(w * 0.47f, h * 0.65f), strokeWidth = 10f)
    drawLine(Color(0xFF1976D2), Offset(w * 0.53f, h * 0.10f), Offset(w * 0.53f, h * 0.65f), strokeWidth = 10f)
    // Ureters
    drawLine(Color(0xFFFBC02D), Offset(w * 0.36f, h * 0.38f), Offset(w * 0.45f, h * 0.72f), strokeWidth = 5f)
    drawLine(Color(0xFFFBC02D), Offset(w * 0.64f, h * 0.38f), Offset(w * 0.55f, h * 0.72f), strokeWidth = 5f)
    // Bladder
    drawOval(Color(0xFFFFD54F), Offset(w * 0.38f, h * 0.68f), Size(w * 0.24f, h * 0.18f))
    drawOval(Color(0xFF8D6E63), Offset(w * 0.38f, h * 0.68f), Size(w * 0.24f, h * 0.18f), style = Stroke(3.5f))
    drawLine(Color(0xFF8D6E63), Offset(w * 0.50f, h * 0.86f), Offset(w * 0.50f, h * 0.94f), strokeWidth = 8f, cap = StrokeCap.Round)
}

private fun DrawScope.drawReproductiveSchematic(w: Float, h: Float) {
    // Uterus schematic (neutral educational cross-section)
    val uterus = Path().apply {
        moveTo(w * 0.36f, h * 0.26f)
        quadraticTo(w * 0.50f, h * 0.16f, w * 0.64f, h * 0.26f)
        lineTo(w * 0.56f, h * 0.64f)
        lineTo(w * 0.44f, h * 0.64f)
        close()
    }
    drawPath(uterus, Color(0xFFF48FB1))
    drawPath(uterus, Color(0xFFAD1457), style = Stroke(3.5f))
    // Tubes & ovaries
    drawLine(Color(0xFFAD1457), Offset(w * 0.37f, h * 0.29f), Offset(w * 0.18f, h * 0.24f), strokeWidth = 7f, cap = StrokeCap.Round)
    drawLine(Color(0xFFAD1457), Offset(w * 0.63f, h * 0.29f), Offset(w * 0.82f, h * 0.24f), strokeWidth = 7f, cap = StrokeCap.Round)
    drawOval(Color(0xFFFFCC80), Offset(w * 0.14f, h * 0.29f), Size(w * 0.12f, h * 0.08f))
    drawOval(Color(0xFFFFCC80), Offset(w * 0.74f, h * 0.29f), Size(w * 0.12f, h * 0.08f))
    // Cervix & canal
    drawRoundRect(Color(0xFFF8BBD0), Offset(w * 0.44f, h * 0.64f), Size(w * 0.12f, h * 0.24f), CornerRadius(12f, 12f))
    drawRoundRect(Color(0xFFAD1457), Offset(w * 0.44f, h * 0.64f), Size(w * 0.12f, h * 0.24f), CornerRadius(12f, 12f), style = Stroke(3f))
}

private fun DrawScope.drawEndocrineSchematic(w: Float, h: Float) {
    // Axis body silhouette
    drawLine(Color(0xFFB0BEC5), Offset(w * 0.50f, h * 0.12f), Offset(w * 0.50f, h * 0.88f), strokeWidth = 6f)
    // Pituitary
    drawCircle(Color(0xFF7E57C2), radius = 18f, center = Offset(w * 0.50f, h * 0.16f))
    // Thyroid butterfly
    drawOval(Color(0xFF26A69A), Offset(w * 0.36f, h * 0.28f), Size(w * 0.13f, h * 0.11f))
    drawOval(Color(0xFF26A69A), Offset(w * 0.51f, h * 0.28f), Size(w * 0.13f, h * 0.11f))
    // Adrenals
    drawCircle(Color(0xFFFFB300), radius = 20f, center = Offset(w * 0.36f, h * 0.52f))
    drawCircle(Color(0xFFFFB300), radius = 20f, center = Offset(w * 0.64f, h * 0.52f))
    // Pancreas
    drawRoundRect(Color(0xFFFF7043), Offset(w * 0.34f, h * 0.65f), Size(w * 0.32f, h * 0.08f), CornerRadius(18f, 18f))
    // Gonads
    drawCircle(Color(0xFFEC407A), radius = 16f, center = Offset(w * 0.40f, h * 0.84f))
    drawCircle(Color(0xFFEC407A), radius = 16f, center = Offset(w * 0.60f, h * 0.84f))
}

private fun DrawScope.drawLymphaticSchematic(w: Float, h: Float) {
    val vessel = Color(0xFF43A047)
    val node = Color(0xFF1B5E20)
    // Main lymph trunk
    drawLine(vessel, Offset(w * 0.50f, h * 0.15f), Offset(w * 0.50f, h * 0.85f), strokeWidth = 6f)
    drawLine(vessel, Offset(w * 0.22f, h * 0.34f), Offset(w * 0.78f, h * 0.34f), strokeWidth = 5f)
    drawLine(vessel, Offset(w * 0.34f, h * 0.68f), Offset(w * 0.66f, h * 0.68f), strokeWidth = 5f)
    // Spleen
    drawOval(Color(0xFF8E24AA), Offset(w * 0.62f, h * 0.44f), Size(w * 0.18f, h * 0.13f))
    // Thymus
    drawOval(Color(0xFF66BB6A), Offset(w * 0.43f, h * 0.28f), Size(w * 0.14f, h * 0.09f))
    // Node clusters
    val nodePts = listOf(
        Offset(w * 0.44f, h * 0.18f), Offset(w * 0.56f, h * 0.18f),
        Offset(w * 0.26f, h * 0.34f), Offset(w * 0.74f, h * 0.34f),
        Offset(w * 0.36f, h * 0.68f), Offset(w * 0.64f, h * 0.68f)
    )
    nodePts.forEach { pt -> drawCircle(node, radius = 12f, center = pt) }
}

private fun DrawScope.drawImmuneSchematic(w: Float, h: Float) {
    // Antibody Y-shape
    drawLine(Color(0xFF1E88E5), Offset(w * 0.50f, h * 0.38f), Offset(w * 0.50f, h * 0.18f), strokeWidth = 10f, cap = StrokeCap.Round)
    drawLine(Color(0xFF1E88E5), Offset(w * 0.50f, h * 0.26f), Offset(w * 0.38f, h * 0.14f), strokeWidth = 8f, cap = StrokeCap.Round)
    drawLine(Color(0xFF1E88E5), Offset(w * 0.50f, h * 0.26f), Offset(w * 0.62f, h * 0.14f), strokeWidth = 8f, cap = StrokeCap.Round)
    // Macrophage/Neutrophil/B/T cell schematic bubbles
    drawCircle(Color(0xFF81C784), radius = 38f, center = Offset(w * 0.28f, h * 0.54f))
    drawCircle(Color(0xFF2E7D32), radius = 38f, center = Offset(w * 0.28f, h * 0.54f), style = Stroke(3.5f))
    drawCircle(Color(0xFFFFB74D), radius = 38f, center = Offset(w * 0.72f, h * 0.54f))
    drawCircle(Color(0xFFE65100), radius = 38f, center = Offset(w * 0.72f, h * 0.54f), style = Stroke(3.5f))
    drawCircle(Color(0xFF9575CD), radius = 36f, center = Offset(w * 0.50f, h * 0.78f))
    drawCircle(Color(0xFF4527A0), radius = 36f, center = Offset(w * 0.50f, h * 0.78f), style = Stroke(3.5f))
}

private fun DrawScope.drawSkinSchematic(w: Float, h: Float) {
    // Epidermis
    drawRect(Color(0xFFF3C6A5), Offset(w * 0.10f, h * 0.16f), Size(w * 0.80f, h * 0.14f))
    // Dermis
    drawRect(Color(0xFFE5989B), Offset(w * 0.10f, h * 0.30f), Size(w * 0.80f, h * 0.36f))
    // Subcutaneous hypodermis fat
    drawRect(Color(0xFFFFE082), Offset(w * 0.10f, h * 0.66f), Size(w * 0.80f, h * 0.22f))
    // Hair shaft & follicle
    drawLine(Color(0xFF4E342E), Offset(w * 0.34f, h * 0.06f), Offset(w * 0.32f, h * 0.56f), strokeWidth = 8f, cap = StrokeCap.Round)
    // Sweat gland coil
    drawCircle(Color(0xFF29B6F6), radius = 20f, center = Offset(w * 0.68f, h * 0.52f))
    drawLine(Color(0xFF29B6F6), Offset(w * 0.68f, h * 0.44f), Offset(w * 0.68f, h * 0.16f), strokeWidth = 4.5f)
    // Dermal capillaries
    drawLine(Color(0xFFD32F2F), Offset(w * 0.12f, h * 0.72f), Offset(w * 0.88f, h * 0.72f), strokeWidth = 4f)
    drawLine(Color(0xFF1976D2), Offset(w * 0.12f, h * 0.77f), Offset(w * 0.88f, h * 0.77f), strokeWidth = 4f)
}

private fun DrawScope.drawSensesSchematic(w: Float, h: Float) {
    // Eye cross-section (upper)
    drawCircle(Color.White, radius = w * 0.20f, center = Offset(w * 0.40f, h * 0.34f))
    drawCircle(Color(0xFF37474F), radius = w * 0.20f, center = Offset(w * 0.40f, h * 0.34f), style = Stroke(4f))
    drawOval(Color(0xFF81D4FA), Offset(w * 0.20f, h * 0.24f), Size(w * 0.06f, h * 0.20f))
    drawCircle(Color(0xFF1565C0), radius = 14f, center = Offset(w * 0.28f, h * 0.34f))
    drawLine(Color(0xFFFFA000), Offset(w * 0.58f, h * 0.34f), Offset(w * 0.76f, h * 0.34f), strokeWidth = 10f, cap = StrokeCap.Round)
    // Ear cochlea schematic (lower)
    drawLine(Color(0xFFD7A86E), Offset(w * 0.18f, h * 0.74f), Offset(w * 0.46f, h * 0.74f), strokeWidth = 14f, cap = StrokeCap.Round)
    drawCircle(Color(0xFFEF6C00), radius = 16f, center = Offset(w * 0.48f, h * 0.74f))
    drawCircle(Color(0xFF7E57C2), radius = 34f, center = Offset(w * 0.68f, h * 0.74f), style = Stroke(8f))
    drawCircle(Color(0xFF7E57C2), radius = 18f, center = Offset(w * 0.68f, h * 0.74f), style = Stroke(6f))
}

private fun DrawScope.drawHemeSchematic(w: Float, h: Float) {
    // Plasma backdrop
    drawRoundRect(Color(0xFFFFF8E1), Offset(w * 0.08f, h * 0.12f), Size(w * 0.84f, h * 0.76f), CornerRadius(32f, 32f))
    drawRoundRect(Color(0xFFFBC02D), Offset(w * 0.08f, h * 0.12f), Size(w * 0.84f, h * 0.76f), CornerRadius(32f, 32f), style = Stroke(3.5f))
    // RBCs
    listOf(Offset(0.28f, 0.36f), Offset(0.42f, 0.60f), Offset(0.68f, 0.34f)).forEach { p ->
        val c = Offset(w * p.x, h * p.y)
        drawCircle(Color(0xFFD32F2F), radius = 34f, center = c)
        drawCircle(Color(0xFFEF9A9A), radius = 16f, center = c)
    }
    // WBC
    drawCircle(Color.White, radius = 36f, center = Offset(w * 0.68f, h * 0.64f))
    drawCircle(Color(0xFF5C6BC0), radius = 36f, center = Offset(w * 0.68f, h * 0.64f), style = Stroke(4f))
    drawCircle(Color(0xFF3949AB), radius = 16f, center = Offset(w * 0.68f, h * 0.64f))
    // Platelets
    listOf(Offset(0.50f, 0.42f), Offset(0.54f, 0.45f), Offset(0.24f, 0.70f)).forEach { p ->
        drawCircle(Color(0xFF8E24AA), radius = 10f, center = Offset(w * p.x, h * p.y))
    }
}
