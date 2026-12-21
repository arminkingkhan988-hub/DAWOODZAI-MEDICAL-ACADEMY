package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.CurriculumData
import com.example.data.model.Department
import com.example.data.model.DeptCluster
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.LessonSectionCard
import com.example.ui.components.PillBadge
import com.example.ui.components.ReferenceCard
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedEmeraldSoft

@Composable
fun DepartmentsScreen(
    lang: AppLanguage,
    downloadedIds: Set<String>,
    bookmarkedIds: Set<String>,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleDownload: (String, Float) -> Unit,
    onToggleBookmark: (Department) -> Unit,
    onToggleComplete: (Department) -> Unit,
    onViewed: (Department) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var selectedCluster by remember { mutableStateOf<DeptCluster?>(null) }
    var filterQuery by remember { mutableStateOf("") }
    var activeDept by remember { mutableStateOf<Department?>(null) }

    if (activeDept != null) {
        BackHandler { activeDept = null }
        val dept = activeDept!!
        val key = "DEPARTMENT:${dept.id}"
        val isDownloaded = downloadedIds.contains(dept.id)
        Scaffold(
            topBar = {
                AcademyTopBar(
                    title = "${dept.number}. ${dept.title.get(lang)}",
                    subtitle = dept.scientificTerm,
                    lang = lang,
                    onBack = { activeDept = null },
                    onToggleLang = onToggleLang,
                    isBookmarked = bookmarkedIds.contains(key),
                    onToggleBookmark = { onToggleBookmark(dept) },
                    isCompleted = completedIds.contains(key),
                    onToggleCompleted = { onToggleComplete(dept) }
                )
            }
        ) { pad ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(pad),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PillBadge(dept.cluster.label.get(lang))
                        PillBadge(
                            if (isDownloaded) (if (isPs) "آفلاین چمتو (${dept.packSizeMb.toInt()} MB)" else "Offline Ready (${dept.packSizeMb.toInt()} MB)")
                            else "${dept.packSizeMb.toInt()} MB Pack",
                            containerColor = if (isDownloaded) MedEmeraldSoft else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (isDownloaded) Color(0xFF065F46) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                item {
                    LessonSectionCard(
                        title = if (isPs) "پېژندنه" else "Department Introduction",
                        body = dept.intro.get(lang),
                        icon = Icons.Filled.MenuBook
                    )
                }
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                if (isPs) "د څانګې درسونه" else "Core Curriculum Lessons",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            dept.lessons.forEachIndexed { idx, lesson ->
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Box(
                                        modifier = Modifier.size(26.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("${idx + 1}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                    }
                                    Text(lesson.get(lang), style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
                item {
                    LessonSectionCard(
                        title = if (isPs) "مهمې علمي اصطلاحات" else "Scientific Terminology",
                        body = dept.keyTerms.joinToString("  •  "),
                        accent = MaterialTheme.colorScheme.tertiary
                    )
                }
                item {
                    LessonSectionCard(
                        title = if (isPs) "کلینیکي اهمیت" else "Clinical Importance",
                        body = dept.clinicalImportance.get(lang),
                        icon = Icons.Filled.Lightbulb,
                        accent = MedEmeraldDark
                    )
                }
                item {
                    LessonSectionCard(
                        title = if (isPs) "د بیاکتنې پوښتنه" else "Review Question",
                        body = dept.reviewQuestion.get(lang),
                        icon = Icons.Filled.HelpOutline
                    )
                }
                item {
                    if (isDownloaded) {
                        OutlinedButton(
                            onClick = { onToggleDownload(dept.id, dept.packSizeMb) },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Icon(Icons.Filled.CloudDone, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.size(8.dp))
                            Text(if (isPs) "آفلاین خوندي شوی (لرې کول)" else "Saved Offline — Tap to Remove")
                        }
                    } else {
                        Button(
                            onClick = { onToggleDownload(dept.id, dept.packSizeMb) },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.size(8.dp))
                            Text(if (isPs) "آفلاین بکس خوندي کړئ (${dept.packSizeMb.toInt()} MB)" else "Save Offline Pack (${dept.packSizeMb.toInt()} MB)")
                        }
                    }
                }
                item { ReferenceCard(dept.reference, lang) }
            }
        }
        return
    }

    val filtered = CurriculumData.allDepartments.filter { d ->
        (selectedCluster == null || d.cluster == selectedCluster) &&
            (filterQuery.isBlank() ||
                d.title.en.contains(filterQuery, true) ||
                d.title.ps.contains(filterQuery, true) ||
                d.scientificTerm.contains(filterQuery, true))
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "۴۰ طبي څانګې" else "40 Medical Departments",
                subtitle = if (isPs) "${filtered.size} څانګې" else "${filtered.size} departments",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        Column(modifier = Modifier.fillMaxSize().padding(pad)) {
            OutlinedTextField(
                value = filterQuery,
                onValueChange = { filterQuery = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text(if (isPs) "څانګه ولټوئ..." else "Filter departments...") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedCluster == null,
                        onClick = { selectedCluster = null },
                        label = { Text(if (isPs) "ټول (۴۰)" else "All (40)") }
                    )
                }
                items(DeptCluster.entries) { c ->
                    FilterChip(
                        selected = selectedCluster == c,
                        onClick = { selectedCluster = if (selectedCluster == c) null else c },
                        label = { Text(c.label.get(lang)) }
                    )
                }
            }
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered, key = { it.id }) { dept ->
                    val isDone = completedIds.contains("DEPARTMENT:${dept.id}")
                    val isDown = downloadedIds.contains(dept.id)
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable {
                            activeDept = dept
                            onViewed(dept)
                        },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "${dept.number}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    dept.title.get(lang),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    "${dept.scientificTerm} • ${dept.cluster.label.get(lang)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (isDone) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Completed", tint = MedEmeraldDark, modifier = Modifier.size(20.dp))
                            } else if (isDown) {
                                Icon(Icons.Filled.CloudDone, contentDescription = "Offline ready", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
