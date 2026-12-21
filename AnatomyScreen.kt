package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AnatomyData
import com.example.data.content.DeepContentSupplements
import com.example.data.model.OrganEntry
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.LessonSectionCard
import com.example.ui.components.PillBadge
import com.example.ui.components.ReferenceCard
import com.example.ui.components.VisualAssetView
import com.example.ui.components.VisualGallerySection
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmeraldDark

@Composable
fun AnatomyScreen(
    lang: AppLanguage,
    bookmarkedIds: Set<String>,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleBookmark: (OrganEntry) -> Unit,
    onToggleComplete: (OrganEntry) -> Unit,
    onViewed: (OrganEntry) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var selectedSystemId by remember { mutableStateOf<String?>(null) }
    var activeOrgan by remember { mutableStateOf<OrganEntry?>(null) }

    if (activeOrgan != null) {
        BackHandler { activeOrgan = null }
        val organ = activeOrgan!!
        val extra = remember(organ.id) { DeepContentSupplements.organExtra(organ.id) }
        val key = "ANATOMY:${organ.id}"

        Scaffold(
            topBar = {
                AcademyTopBar(
                    title = organ.name.get(lang),
                    subtitle = organ.scientificTerm,
                    lang = lang,
                    onBack = { activeOrgan = null },
                    onToggleLang = onToggleLang,
                    isBookmarked = bookmarkedIds.contains(key),
                    onToggleBookmark = { onToggleBookmark(organ) },
                    isCompleted = completedIds.contains(key),
                    onToggleCompleted = { onToggleComplete(organ) }
                )
            }
        ) { pad ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(pad),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    VisualGallerySection(visuals = extra.visuals, lang = lang)
                }

                if (organ.keyLabels.isNotEmpty()) {
                    item {
                        LessonSectionCard(
                            title = if (isPs) "بایلینګوال اناتومیکي نښې" else "Key Bilingual Labels",
                            body = organ.keyLabels.joinToString("\n") { "• ${it.get(lang)}" },
                            icon = Icons.Filled.Layers
                        )
                    }
                }

                item { LessonSectionCard(if (isPs) "موقعیت" else "Anatomical Location", organ.location.get(lang), Icons.Filled.LocationOn) }
                item { LessonSectionCard(if (isPs) "بڼه او اندازه (Shape & Size)" else "Shape & Size", extra.shapeAndSize.get(lang)) }
                item { LessonSectionCard(if (isPs) "بهرنی جوړښت" else "External Structure", organ.externalStructure.get(lang)) }
                item { LessonSectionCard(if (isPs) "داخلي جوړښت" else "Internal Structure", organ.internalStructure.get(lang)) }
                item { LessonSectionCard(if (isPs) "نسجي جوړښت (Histology)" else "Tissue & Histology Structure", extra.tissueStructure.get(lang), Icons.Filled.Layers) }
                item { LessonSectionCard(if (isPs) "اصلي دندې" else "Main Functions", organ.functions.get(lang), accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "د وینې رسونه" else "Blood Supply", organ.bloodSupply.get(lang), Icons.Filled.Bloodtype, MedCrimson) }
                item { LessonSectionCard(if (isPs) "عصبي رسونه" else "Nerve Supply", organ.nerveSupply.get(lang), Icons.Filled.ElectricBolt) }
                item { LessonSectionCard(if (isPs) "اړوند غړي" else "Related Organs", organ.relatedOrgans.get(lang)) }
                item { LessonSectionCard(if (isPs) "عامې ناروغۍ" else "Common Diseases", organ.commonDiseases.get(lang), Icons.Filled.HealthAndSafety, MedCrimson) }
                item { LessonSectionCard(if (isPs) "کلینیکي اهمیت" else "Clinical Importance", organ.clinicalImportance.get(lang), accent = MedEmeraldDark) }
                val landmark = com.example.data.content.AnatomyLandmarksSupplements.forOrgan(organ.id)
                item { LessonSectionCard(if (isPs) "سطحي او جراحي نښې (Landmarks)" else "Surface & Surgical Landmarks", landmark.landmarks.get(lang), Icons.Filled.LocationOn) }
                item { LessonSectionCard(if (isPs) "ژوره فزیولوژي" else "Physiology Deep Dive", landmark.physiologyDeepDive.get(lang), Icons.Filled.ElectricBolt) }
                item { LessonSectionCard(if (isPs) "د بستر کلینیکي ټکی (Bedside Pearl)" else "Bedside Clinical Pearl", landmark.bedsidePearl.get(lang), Icons.Filled.HealthAndSafety, MedEmeraldDark) }
                item { ReferenceCard(organ.reference, lang) }
            }
        }
        return
    }

    val filtered = AnatomyData.allOrgans.filter { selectedSystemId == null || it.systemId == selectedSystemId }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "اناتومي اطلس (۱۴ سیستمونه)" else "Anatomy Explorer (14 Systems)",
                subtitle = if (isPs) "${filtered.size} غړي" else "${filtered.size} illustrated organs",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        Column(modifier = Modifier.fillMaxSize().padding(pad)) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedSystemId == null,
                        onClick = { selectedSystemId = null },
                        label = { Text(if (isPs) "ټول سیستمونه" else "All 14 Systems") }
                    )
                }
                items(AnatomyData.bodySystems) { sys ->
                    FilterChip(
                        selected = selectedSystemId == sys.id,
                        onClick = { selectedSystemId = if (selectedSystemId == sys.id) null else sys.id },
                        label = { Text(sys.name.get(lang)) }
                    )
                }
            }

            if (selectedSystemId != null) {
                val activeSys = AnatomyData.bodySystems.find { it.id == selectedSystemId }
                if (activeSys != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)
                    ) {
                        Text(
                            activeSys.summary.get(lang),
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { organ ->
                    val sysName = AnatomyData.bodySystems.find { it.id == organ.systemId }?.name?.get(lang) ?: ""
                    val isDone = completedIds.contains("ANATOMY:${organ.id}")
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable {
                            activeOrgan = organ
                            onViewed(organ)
                        },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column {
                            Box(modifier = Modifier.fillMaxWidth().height(155.dp).clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))) {
                                VisualAssetView(
                                    visualKey = organ.visualKey,
                                    contentDescription = organ.name.get(lang),
                                    lang = lang,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    PillBadge(sysName)
                                    Text(organ.name.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(organ.scientificTerm, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (isDone) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "Done", tint = MedEmeraldDark)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
