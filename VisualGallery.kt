package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.LessonVisual
import com.example.data.prefs.AppLanguage
import com.example.ui.theme.MedAmberSoft

@Composable
fun VisualGallerySection(
    visuals: List<LessonVisual>,
    lang: AppLanguage
) {
    if (visuals.isEmpty()) return
    val isPs = lang == AppLanguage.PS
    var zoomedIndex by remember { mutableStateOf<Int?>(null) }

    if (zoomedIndex != null) {
        InteractiveGalleryZoomDialog(
            visuals = visuals,
            initialIndex = zoomedIndex!!.coerceIn(0, visuals.lastIndex),
            lang = lang,
            onDismiss = { zoomedIndex = null }
        )
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isPs) "تعلیمي انځورونه او ډیاګرامونه (${visuals.size})" else "Educational Visual Gallery (${visuals.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = if (isPs) "زوم لپاره فشار ورکړئ" else "Tap any diagram to zoom",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(end = 8.dp)
        ) {
            itemsIndexed(visuals, key = { _, v -> v.id }) { idx, visual ->
                Card(
                    modifier = Modifier
                        .width(292.dp)
                        .testTag("gallery_card_${visual.id}")
                        .clickable { zoomedIndex = idx },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            VisualAssetView(
                                visualKey = visual.visualKey,
                                contentDescription = visual.title.get(lang),
                                lang = lang,
                                modifier = Modifier.fillMaxWidth().height(170.dp)
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.Black.copy(alpha = 0.65f),
                                modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
                            ) {
                                Text(
                                    text = "${idx + 1} / ${visuals.size}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.Black.copy(alpha = 0.65f),
                                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Filled.ZoomIn, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                                    Text(if (isPs) "زوم" else "Zoom", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                }
                            }
                        }
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(visual.title.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(visual.caption.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (visual.partExplanations.isNotEmpty()) {
                                visual.partExplanations.forEach { part ->
                                    Text("• ${part.get(lang)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                            val isRasterIllustration = visual.visualKey in setOf("img_anatomy_heart", "img_anatomy_lungs", "img_microbiology_cell")
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isRasterIllustration) Color(0xFFE0F2FE) else MedAmberSoft
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Filled.Schedule,
                                        contentDescription = null,
                                        tint = if (isRasterIllustration) Color(0xFF0369A1) else Color(0xFF92400E),
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Text(
                                        if (isRasterIllustration) {
                                            if (isPs) "تعلیمي انځور • د ناروغ اصلي عکس نه دی"
                                            else "Educational illustration • Not a patient photo"
                                        } else {
                                            if (isPs) "سکیماټیک ډیاګرام • اصلي X-ray/عکس نه دی"
                                            else "Schematic diagram • Not a real scan or photo"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isRasterIllustration) Color(0xFF0369A1) else Color(0xFF92400E)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveGalleryZoomDialog(
    visuals: List<LessonVisual>,
    initialIndex: Int,
    lang: AppLanguage,
    onDismiss: () -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var index by remember { mutableIntStateOf(initialIndex) }
    var scale by remember(index) { mutableFloatStateOf(1f) }
    var offsetX by remember(index) { mutableFloatStateOf(0f) }
    var offsetY by remember(index) { mutableFloatStateOf(0f) }

    val visual = visuals[index]

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize().padding(14.dp),
            shape = RoundedCornerShape(20.dp),
            color = Color.White
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header bar
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${index + 1} / ${visuals.size}  •  ${if (scale > 1.05f) "${(scale * 100).toInt()}%" else if (isPs) "دوه ځله ټک / زوم" else "Pinch or double-tap"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF334155),
                        fontWeight = FontWeight.Bold
                    )
                    Row {
                        IconButton(
                            onClick = { scale = (scale - 0.5f).coerceAtLeast(1f); if (scale <= 1f) { offsetX = 0f; offsetY = 0f } },
                            modifier = Modifier.testTag("gallery_zoom_out")
                        ) {
                            Icon(Icons.Filled.Remove, contentDescription = "Zoom out", tint = Color(0xFF0F172A))
                        }
                        IconButton(
                            onClick = { scale = (scale + 0.5f).coerceAtMost(3.5f) },
                            modifier = Modifier.testTag("gallery_zoom_in")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = "Zoom in", tint = Color(0xFF0F172A))
                        }
                        IconButton(
                            onClick = { scale = 1f; offsetX = 0f; offsetY = 0f },
                            modifier = Modifier.testTag("gallery_reset_zoom")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = "Reset zoom", tint = Color(0xFF0F172A))
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("gallery_close_zoom")
                        ) {
                            Icon(Icons.Filled.Close, contentDescription = "Close", tint = Color(0xFF0F172A))
                        }
                    }
                }

                // Pinch-to-zoom & pan area
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF8FAFC))
                        .pointerInput(index) {
                            detectTapGestures(
                                onDoubleTap = {
                                    if (scale > 1.2f) { scale = 1f; offsetX = 0f; offsetY = 0f }
                                    else scale = 2.2f
                                }
                            )
                        }
                        .pointerInput(index) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val newScale = (scale * zoom).coerceIn(1f, 3.5f)
                                scale = newScale
                                if (newScale > 1f) {
                                    offsetX += pan.x
                                    offsetY += pan.y
                                } else {
                                    offsetX = 0f
                                    offsetY = 0f
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offsetX,
                                translationY = offsetY
                            )
                    ) {
                        VisualAssetView(
                            visualKey = visual.visualKey,
                            contentDescription = visual.title.get(lang),
                            lang = lang,
                            modifier = Modifier.fillMaxWidth().height(290.dp)
                        )
                    }
                }

                // Details & explanations
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(visual.title.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
                    val isRasterZoom = visual.visualKey in setOf("img_anatomy_heart", "img_anatomy_lungs", "img_microbiology_cell")
                    Text(
                        if (isRasterZoom) {
                            if (isPs) "دا یوازې تعلیمي انځور دی، نه کلینیکي عکس یا سکن."
                            else "Bundled educational illustration — not a real clinical photo or scan."
                        } else {
                            if (isPs) "دا سکیماټیک ویکټور ډیاګرام دی، نه اصلي اکسرې، CT، MRI یا کلینیکي عکس."
                            else "Educational schematic diagram — not a real X-ray, CT, MRI, or clinical photo."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isRasterZoom) Color(0xFF0369A1) else Color(0xFF92400E),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(visual.caption.get(lang), style = MaterialTheme.typography.bodySmall, color = Color(0xFF475569))
                    visual.partExplanations.forEach { p ->
                        Text("• ${p.get(lang)}", style = MaterialTheme.typography.labelSmall, color = Color(0xFF1E293B))
                    }
                }

                // Prev / Dots / Next controls
                if (visuals.size > 1) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = { index = if (index > 0) index - 1 else visuals.lastIndex },
                            modifier = Modifier.testTag("gallery_prev_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous", tint = MaterialTheme.colorScheme.primary)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            visuals.indices.forEach { i ->
                                Box(
                                    modifier = Modifier
                                        .size(if (i == index) 10.dp else 7.dp)
                                        .clip(CircleShape)
                                        .background(if (i == index) MaterialTheme.colorScheme.primary else Color(0xFFCBD5E1))
                                )
                            }
                        }
                        IconButton(
                            onClick = { index = (index + 1) % visuals.size },
                            modifier = Modifier.testTag("gallery_next_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next", tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}
