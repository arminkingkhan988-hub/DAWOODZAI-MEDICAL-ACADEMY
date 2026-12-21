package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.AnatomyData
import com.example.data.content.CurriculumData
import com.example.data.content.DiseaseData
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.db.BookmarkEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.db.SearchIndexEntity
import com.example.data.prefs.AppLanguage
import com.example.data.prefs.ThemeMode
import com.example.data.prefs.UserPrefs
import com.example.data.backup.BackupRestoreManager
import com.example.data.db.BackupHistoryEntity
import com.example.data.db.DatabaseSafetyManager
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.BackupAndSafetyCard
import com.example.ui.components.BrandEmblem
import com.example.ui.components.PillBadge
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedNavy

@Composable
fun GlobalSearchScreen(
    lang: AppLanguage,
    query: String,
    results: List<SearchIndexEntity>,
    onQueryChange: (String) -> Unit,
    onBack: (() -> Unit)?,
    onToggleLang: () -> Unit,
    onOpenResult: (SearchIndexEntity) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "بشپړه آفلاین پلټنه" else "Global Search",
                subtitle = if (isPs) "پښتو او انګلیسي SQLite پلټنه" else "Pashto & English offline SQLite index",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        Column(Modifier.fillMaxSize().padding(pad)) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text(if (isPs) "ناروغي، درمل، اناتومي، میکروب، اصطلاح..." else "Search disease, drug, organ, microbe, lab...") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).testTag("global_search_input")
            )
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(results, key = { it.id }) { item ->
                    Card(
                        Modifier.fillMaxWidth().clickable { onOpenResult(item) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            PillBadge(item.itemType)
                            Text(if (isPs) item.titlePs else item.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(if (isPs) item.subtitlePs else item.subtitleEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookmarksScreen(
    lang: AppLanguage,
    bookmarks: List<BookmarkEntity>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onOpenBookmark: (BookmarkEntity) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    Scaffold(
        topBar = {
            AcademyTopBar(if (isPs) "نښه شوي درسونه" else "Bookmarks", "${bookmarks.size} saved", lang, onBack, onToggleLang)
        }
    ) { pad ->
        if (bookmarks.isEmpty()) {
            Column(
                Modifier.fillMaxSize().padding(pad).padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Filled.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.outline, modifier = Modifier.size(48.dp))
                Spacer(Modifier.height(10.dp))
                Text(if (isPs) "تراوسه کوم درس نه دی نښه شوی." else "No bookmarks yet.", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    if (isPs) "په هر درس کې د نښې تڼۍ ووهئ ترڅو دلته خوندي شي." else "Tap the bookmark icon on any lesson to save it offline.",
                    style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(bookmarks, key = { it.id }) { bm ->
                    Card(
                        Modifier.fillMaxWidth().clickable { onOpenBookmark(bm) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            PillBadge(bm.itemType)
                            Text(if (isPs) bm.titlePs else bm.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(if (isPs) bm.subtitlePs else bm.subtitleEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProgressAndCertificateScreen(
    lang: AppLanguage,
    studentName: String,
    progress: List<LessonProgressEntity>,
    attempts: List<QuizAttemptEntity>,
    streakDays: Int = 0,
    todayLessons: Int = 0,
    recommendedTopic: String? = null,
    onOpenCertificates: () -> Unit = {},
    onBack: () -> Unit,
    onToggleLang: () -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val completed = progress.count { it.completed }
    val total = DiseaseData.allDiseases.size + AnatomyData.allOrgans.size + MicrobiologyData.allMicrobes.size +
        PharmacologyData.allDrugs.size + NursingLabEquipmentData.allNursingSkills.size
    val pct = if (total > 0) (completed.toFloat() / total).coerceIn(0f, 1f) else 0f

    Scaffold(
        topBar = {
            AcademyTopBar(if (isPs) "د زده کړې پرمختګ" else "Learning Progress", "$completed / $total", lang, onBack, onToggleLang)
        }
    ) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(if (isPs) "ټولیز پرمختګ" else "Overall Core Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        LinearProgressIndicator(progress = { pct }, modifier = Modifier.fillMaxWidth().height(8.dp), color = MedEmeraldDark)
                        Text("${(pct * 100).toInt()}% • $completed / $total ${if (isPs) "بشپړ شوي" else "completed"}", style = MaterialTheme.typography.bodySmall)
                        Text("${if (isPs) "ټولې ازموینې:" else "Quizzes taken:"} ${attempts.size}  •  ${if (isPs) "تسلسل:" else "Streak:"} $streakDays d  •  ${if (isPs) "نن:" else "Today:"} $todayLessons/3", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        if (recommendedTopic != null) {
                            Text(
                                if (isPs) "د بیاکتنې سپارښتنه: $recommendedTopic" else "Recommended revision topic: $recommendedTopic",
                                style = MaterialTheme.typography.labelSmall,
                                color = MedEmeraldDark,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
            // In-App Certificate Card
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MedNavy,
                    border = BorderStroke(2.dp, MedEmeraldDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = MedEmeraldDark, modifier = Modifier.size(40.dp))
                        Text(
                            if (isPs) "تعلیمي سند (جواز یا ډګري نه ده)" else "EDUCATIONAL COMPLETION CERTIFICATE ONLY",
                            style = MaterialTheme.typography.labelMedium, color = MedEmeraldDark, fontWeight = FontWeight.Bold
                        )
                        Text(
                            studentName.ifBlank { if (isPs) "د داودزي طبي اکاډمي زده کوونکی" else "Dawoodzai Academy Learner" },
                            style = MaterialTheme.typography.titleLarge, color = androidx.compose.ui.graphics.Color.White, fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isPs) "داودزی طبي اکاډمي — $completed درسونه بشپړ، ${attempts.size} ازموینې. دا مسلکي جواز نه دی."
                            else "Dawoodzai Medical Academy • $completed lessons • ${attempts.size} quizzes recorded offline. Not a license or degree.",
                            style = MaterialTheme.typography.bodySmall, color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(6.dp))
                        Button(
                            onClick = onOpenCertificates,
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("open_pdf_certificates_button")
                        ) {
                            Text(if (isPs) "PDF سندونه جوړ / صادر کړئ" else "Issue & Export PDF Certificates")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DownloadManagerScreen(
    lang: AppLanguage,
    downloadedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleDownload: (String, Float) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val totalMb = CurriculumData.allDepartments.filter { downloadedIds.contains(it.id) }.sumOf { it.packSizeMb.toDouble() }.toInt()

    Scaffold(
        topBar = {
            AcademyTopBar(if (isPs) "د آفلاین بکسونو مدیر" else "Offline Download Manager", "$totalMb MB active", lang, onBack, onToggleLang)
        }
    ) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        if (isPs) "ټول اصلي درسونه، قاموس او ازموینې اوس بې انټرنیټ کار کوي. (${downloadedIds.size} بکسونه، ~$totalMb MB)"
                        else "Core lessons, images, dictionary & quizzes work fully offline. (${downloadedIds.size} packs active, ~$totalMb MB planned size).",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
            items(CurriculumData.allDepartments, key = { it.id }) { dept ->
                val isDown = downloadedIds.contains(dept.id)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text("${dept.number}. ${dept.title.get(lang)}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("${dept.packSizeMb.toInt()} MB • ${dept.cluster.label.get(lang)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (isDown) {
                            OutlinedButton(onClick = { onToggleDownload(dept.id, dept.packSizeMb) }, modifier = Modifier.height(48.dp)) {
                                Icon(Icons.Filled.CloudDone, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.size(4.dp))
                                Text(if (isPs) "خوندي" else "Saved")
                            }
                        } else {
                            Button(onClick = { onToggleDownload(dept.id, dept.packSizeMb) }, modifier = Modifier.height(48.dp)) {
                                Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.size(4.dp))
                                Text(if (isPs) "خوندي کول" else "Save")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsAndAboutScreen(
    prefs: UserPrefs,
    dbHealthState: DatabaseSafetyManager.DatabaseHealthState = DatabaseSafetyManager.DatabaseHealthState.Healthy,
    backupHistory: List<BackupHistoryEntity> = emptyList(),
    backupStatusMessage: Pair<String, String>? = null,
    hasLocalSnapshot: Boolean = false,
    onBack: (() -> Unit)?,
    onSetLang: (AppLanguage) -> Unit,
    onSetTheme: (ThemeMode) -> Unit,
    onSetReminders: (Boolean) -> Unit,
    onSetName: (String) -> Unit,
    onSaveSnapshot: () -> Unit = {},
    onExportBackupToUri: (android.net.Uri) -> Unit = {},
    onReadBackupUri: suspend (android.net.Uri) -> String? = { null },
    onReadLocalSnapshot: () -> String? = { null },
    onConfirmRestore: (String, BackupRestoreManager.RestoreMode) -> Unit = { _, _ -> },
    onDismissBackupStatus: () -> Unit = {},
    onNavigate: (String) -> Unit
) {
    val lang = prefs.language
    val isPs = lang == AppLanguage.PS
    var nameDraft by remember(prefs.studentName) { mutableStateOf(prefs.studentName) }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "تنظیمات او د اکاډمي په اړه" else "Settings & Academy",
                subtitle = "Dawoodzai Medical Academy v1.0",
                lang = lang,
                onBack = onBack,
                onToggleLang = { onSetLang(if (isPs) AppLanguage.EN else AppLanguage.PS) }
            )
        }
    ) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        BrandEmblem(Modifier.size(56.dp))
                        Column {
                            Text("Dawoodzai Medical Academy", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("داودزی طبي اکاډمي", style = MaterialTheme.typography.bodySmall, color = MedEmeraldDark, fontWeight = FontWeight.SemiBold)
                            Text("Learn Medicine Through Science & Visuals.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onNavigate("founder") }.testTag("settings_founder_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                if (isPs) "د بنسټ ایښودونکي په اړه — Toyebullah Arman" else "About the Founder — Toyebullah Arman",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isPs) "پوهه ژوند ژغوري. • Knowledge Saves Lives." else "Knowledge Saves Lives. • پوهه ژوند ژغوري.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        OutlinedButton(onClick = { onNavigate("founder") }, modifier = Modifier.height(48.dp)) {
                            Text(if (isPs) "کتل" else "View")
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(if (isPs) "د زده کوونکي نوم (د سند لپاره)" else "Student Name (for Certificate)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        OutlinedTextField(
                            value = nameDraft,
                            onValueChange = { nameDraft = it },
                            singleLine = true,
                            placeholder = { Text(if (isPs) "خپل نوم ولیکئ" else "Enter your name") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(onClick = { onSetName(nameDraft) }, modifier = Modifier.height(48.dp)) {
                            Text(if (isPs) "نوم خوندي کړئ" else "Save Name")
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(if (isPs) "ژبه (Language)" else "Language / ژبه", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = lang == AppLanguage.EN,
                                onClick = { onSetLang(AppLanguage.EN) },
                                shape = SegmentedButtonDefaults.itemShape(0, 2)
                            ) { Text("English (LTR)") }
                            SegmentedButton(
                                selected = lang == AppLanguage.PS,
                                onClick = { onSetLang(AppLanguage.PS) },
                                shape = SegmentedButtonDefaults.itemShape(1, 2)
                            ) { Text("پښتو (RTL)") }
                        }

                        Text(if (isPs) "بڼه (Theme)" else "Appearance", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                            ThemeMode.entries.forEachIndexed { i, mode ->
                                SegmentedButton(
                                    selected = prefs.themeMode == mode,
                                    onClick = { onSetTheme(mode) },
                                    shape = SegmentedButtonDefaults.itemShape(i, ThemeMode.entries.size)
                                ) {
                                    Text(when (mode) {
                                        ThemeMode.LIGHT -> if (isPs) "روښانه" else "Light"
                                        ThemeMode.DARK -> if (isPs) "تیاره" else "Dark"
                                        ThemeMode.SYSTEM -> if (isPs) "سیستم" else "Auto"
                                    })
                                }
                            }
                        }

                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(if (isPs) "د مطالعې یادونې" else "Study Reminders", style = MaterialTheme.typography.bodyMedium)
                            Switch(checked = prefs.studyRemindersEnabled, onCheckedChange = onSetReminders)
                        }
                    }
                }
            }

            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = { onNavigate("bookmarks") }, modifier = Modifier.weight(1f).height(48.dp)) {
                        Text(if (isPs) "نښه شوي" else "Bookmarks")
                    }
                    OutlinedButton(onClick = { onNavigate("progress") }, modifier = Modifier.weight(1f).height(48.dp)) {
                        Text(if (isPs) "پرمختګ" else "Progress")
                    }
                    OutlinedButton(onClick = { onNavigate("downloads") }, modifier = Modifier.weight(1f).height(48.dp)) {
                        Text(if (isPs) "آفلاین" else "Offline")
                    }
                }
            }

            item {
                BackupAndSafetyCard(
                    lang = lang,
                    dbHealthState = dbHealthState,
                    backupHistory = backupHistory,
                    statusMessage = backupStatusMessage,
                    hasLocalSnapshot = hasLocalSnapshot,
                    onSaveSnapshot = onSaveSnapshot,
                    onExportToUri = onExportBackupToUri,
                    onReadUri = onReadBackupUri,
                    onReadLocalSnapshot = onReadLocalSnapshot,
                    onConfirmRestore = onConfirmRestore,
                    onDismissStatus = onDismissBackupStatus
                )
            }

            item {
                Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(if (isPs) "تایید شوې طبي سرچینې" else "Trusted Medical References", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("WHO • CDC • NIH / MedlinePlus • OpenStax Anatomy & Physiology 2e • Merck/MSD Manual • AHA", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                SafetyBanner(
                    text = if (isPs)
                        "دا اپلیکیشن یوازې د طبي او نرسنګ زده کړې سرچینه ده، نه د تشخیص یا نسخې وسیله."
                    else
                        "Educational resource only — not a medical diagnostic or prescribing device. Always seek qualified clinical supervision and official guidelines."
                )
            }
        }
    }
}
