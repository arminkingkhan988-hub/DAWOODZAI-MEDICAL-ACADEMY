package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DownloadForOffline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.MedicalInformation
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Vaccines
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.AnatomyData
import com.example.data.content.CurriculumData
import com.example.data.content.DiseaseData
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.content.QuizAndEcgData
import com.example.data.db.LessonProgressEntity
import com.example.data.prefs.AppLanguage
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedAmber
import com.example.ui.theme.MedAzure
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmerald
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedIndigo
import com.example.ui.theme.MedNavy
import com.example.ui.theme.MedPrimaryBlue

private data class CenterTile(
    val id: String,
    val titleEn: String,
    val titlePs: String,
    val countEn: String,
    val countPs: String,
    val icon: ImageVector,
    val accent: Color,
    val route: String
)

@Composable
fun HomeDashboardScreen(
    lang: AppLanguage,
    studentName: String,
    completedCount: Int,
    bookmarkCount: Int,
    recentViews: List<LessonProgressEntity>,
    streakDays: Int = 0,
    todayLessons: Int = 0,
    todayGoal: Int = 3,
    recommendedTopic: String? = null,
    certificateCount: Int = 0,
    onToggleLang: () -> Unit,
    onNavigate: (String) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val totalCoreLessons = DiseaseData.allDiseases.size + AnatomyData.allOrgans.size + MicrobiologyData.allMicrobes.size +
        PharmacologyData.allDrugs.size + NursingLabEquipmentData.allNursingSkills.size
    val progressFrac = if (totalCoreLessons > 0) (completedCount.toFloat() / totalCoreLessons).coerceIn(0f, 1f) else 0f

    val tiles = listOf(
        CenterTile("practical_nursing", "Practical Nursing", "عملي نرسنګ", "15 Modules · 45 Skills · Sims", "۱۵ ماډلونه · ۴۵ مهارتونه · سیمولیشن", Icons.Filled.MedicalServices, Color(0xFF0369A1), "practical_nursing"),
        CenterTile("founder", "About Founder", "بنسټ ایښودونکی", "Toyebullah Arman", "طیب الله ارمان", Icons.Filled.Person, Color(0xFF0F766E), "founder"),
        CenterTile("adv_pharma", "Pharmacology Academy", "پرمختللی فارماکولوژي", "1,736 Generics · 39 Classes", "۱۷۳۶ درمل · ۳۹ ډلې", Icons.Filled.LocalPharmacy, Color(0xFF6D28D9), "adv_pharmacology"),
        CenterTile("anatomy_academy", "Anatomy Academy", "پرمختللی اناتومي", "14 Systems · 2D Interactive", "۱۴ سیستمونه · متقابل ۲D", Icons.Filled.AccessibilityNew, Color(0xFF0F766E), "anatomy_academy"),
        CenterTile("ecg_academy", "ECG Academy", "ECG اکاډمي", "16 Rhythms · Simulator", "۱۶ ریتمونه · سیمولېټر", Icons.Filled.MonitorHeart, Color(0xFFBE123C), "ecg_academy"),
        CenterTile("clinical_cases", "Clinical Cases", "کلینیکي قضیې", "60 Cases · 300 Qs", "۶۰ قضیې · ۳۰۰ پوښتنې", Icons.Filled.MedicalInformation, Color(0xFF1D4ED8), "clinical_cases"),
        CenterTile("paths", "Study Programs", "منظمې لارې", "8 Guided Paths", "۸ تعلیمي لارې", Icons.Filled.School, MedPrimaryBlue, "study_paths"),
        CenterTile("sim", "Skills Simulator", "مهارت شبیه‌ساز", "6 Interactive Labs", "۶ عملي تمرینونه", Icons.Filled.MonitorHeart, MedCrimson, "nursing_sim"),
        CenterTile("depts", "40 Departments", "۴۰ څانګې", "Full Curriculum", "بشپړ نصاب", Icons.Filled.School, MedPrimaryBlue, "departments"),
        CenterTile("anatomy", "Anatomy Atlas", "اناتومي اطلس", "14 Systems • ${AnatomyData.allOrgans.size} Organs", "۱۴ سیستمونه • ${AnatomyData.allOrgans.size} غړي", Icons.Filled.AccessibilityNew, MedCrimson, "anatomy"),
        CenterTile("diseases", "Diseases", "ناروغۍ", "${DiseaseData.allDiseases.size} Complete Lessons", "${DiseaseData.allDiseases.size} بشپړ درسونه", Icons.Filled.LocalHospital, MedAzure, "diseases"),
        CenterTile("micro", "Microbiology", "مایکروبیولوژي", "${MicrobiologyData.allMicrobes.size} Pathogens", "${MicrobiologyData.allMicrobes.size} میکروبونه", Icons.Filled.Biotech, MedEmeraldDark, "microbiology"),
        CenterTile("pharma", "Pharmacology", "فارماکولوژي", "${PharmacologyData.allDrugs.size} Medicines", "${PharmacologyData.allDrugs.size} درمل", Icons.Filled.LocalPharmacy, MedIndigo, "pharmacology"),
        CenterTile("nursing", "Nursing Skills", "نرسنګ مهارتونه", "${NursingLabEquipmentData.allNursingSkills.size} Procedures", "${NursingLabEquipmentData.allNursingSkills.size} مهارتونه", Icons.Filled.MedicalServices, Color(0xFF0284C7), "nursing"),
        CenterTile("vitals", "Vital Monitor", "ژوندی مانیتور", "Waveforms + Refs", "څپې او حدونه", Icons.Filled.MonitorHeart, MedCrimson, "vital_monitor"),
        CenterTile("ecg", "ECG Lab", "د ECG زده کړه", "7 Rhythms", "۷ ریتمونه", Icons.Filled.Favorite, Color(0xFFBE123C), "ecg"),
        CenterTile("lab", "Lab Medicine", "لابراتوار", "${NursingLabEquipmentData.allLabTests.size} Tests", "${NursingLabEquipmentData.allLabTests.size} ټېسټونه", Icons.Filled.Science, Color(0xFF0D9488), "laboratory"),
        CenterTile("equip", "Equipment", "طبي وسایل", "${NursingLabEquipmentData.equipment.size} Devices", "${NursingLabEquipmentData.equipment.size} وسایل", Icons.Filled.Vaccines, MedPrimaryBlue, "equipment"),
        CenterTile("imaging", "Medical Imaging", "انځورګري", "${NursingLabEquipmentData.imaging.size} Modalities", "${NursingLabEquipmentData.imaging.size} طریقې", Icons.Filled.MedicalInformation, Color(0xFF334155), "imaging"),
        CenterTile("dict", "Dictionary", "طبي قاموس", "${NursingLabEquipmentData.dictionary.size} Terms", "${NursingLabEquipmentData.dictionary.size} اصطلاحات", Icons.Filled.MenuBook, MedAmber, "dictionary"),
        CenterTile("quiz", "Quizzes & Exams", "ازموینې", "${QuizAndEcgData.questions.size} Qs • 7 Subjects", "${QuizAndEcgData.questions.size} پوښتنې • ۷ مضامین", Icons.Filled.Quiz, MedEmeraldDark, "quiz"),
        CenterTile("flashcards", "Flashcards", "فلش کارډونه", "20 Clinical Cards", "۲۰ کارډونه", Icons.Filled.Style, MedIndigo, "flashcards"),
        CenterTile("certificates", "Certificates", "تعلیمي سندونه", "$certificateCount PDF Records", "$certificateCount سندونه", Icons.Filled.WorkspacePremium, MedEmeraldDark, "certificates"),
        CenterTile("progress", "Learning Progress", "پرمختګ", "$completedCount Done", "$completedCount بشپړ", Icons.Filled.Psychology, MedEmeraldDark, "progress"),
        CenterTile("bookmarks", "Bookmarks", "نښه شوي", "$bookmarkCount Saved", "$bookmarkCount ساتل شوي", Icons.Filled.Bookmark, MedAmber, "bookmarks"),
        CenterTile("downloads", "Offline Packs", "آفلاین بکسونه", "Manage Storage", "زیرمه", Icons.Filled.DownloadForOffline, MedAzure, "downloads")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Editorial Hero Header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(212.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_academy),
                    contentDescription = "Dawoodzai Medical Academy",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(MedNavy.copy(alpha = 0.90f), MedPrimaryBlue.copy(alpha = 0.62f), Color.Transparent)
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = if (isPs) "داودزی طبي اکاډمي" else "Dawoodzai Medical Academy",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (studentName.isNotBlank()) {
                                    if (isPs) "ښه راغلاست، $studentName" else "Welcome back, $studentName"
                                } else {
                                    if (isPs) "د ساینس او انځورونو له لارې زده کړه" else "Learn Medicine Through Science & Visuals"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.86f)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.White.copy(alpha = 0.18f),
                            modifier = Modifier.clickable(onClick = onToggleLang).testTag("home_lang_toggle")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Filled.Language, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                Text(if (isPs) "EN" else "پښتو", style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    // Search Bar CTA
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .clickable { onNavigate("search") }
                            .testTag("home_search_cta"),
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = MedPrimaryBlue)
                            Text(
                                text = if (isPs) "ناروغي، درمل، اناتومي یا اصطلاح ولټوئ..." else "Search diseases, drugs, organs, microbes...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF64748B),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Progress + Daily Learning Row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1.1f).clickable { onNavigate("progress") },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(
                                progress = { progressFrac },
                                modifier = Modifier.size(48.dp),
                                color = MedEmeraldDark,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                strokeWidth = 5.dp
                            )
                            Text(
                                "${(progressFrac * 100).toInt()}%",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Column {
                            Text(
                                if (isPs) "ستاسو پرمختګ" else "Study Progress",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isPs) "$completedCount / $totalCoreLessons درسونه" else "$completedCount / $totalCoreLessons done",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier.weight(0.9f).clickable { onNavigate("vital_monitor") },
                    colors = CardDefaults.cardColors(containerColor = MedNavy),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Filled.MonitorHeart, contentDescription = null, tint = Color(0xFF22F57A), modifier = Modifier.size(22.dp))
                        Text(
                            if (isPs) "ژوندی مانیتور" else "Live Monitor",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isPs) "ECG • SpO2 • BP" else "ECG • SpO2 • BP",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF94A3B8)
                        )
                    }
                }
            }
        }

        // Daily Goal, Study Streak & Revision Recommendation
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable { onNavigate(if (recommendedTopic != null) "quiz" else "progress") },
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
                        modifier = Modifier.size(40.dp).clip(CircleShape).background(MedAmber.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = MedAmber, modifier = Modifier.size(22.dp))
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            if (isPs) "د مطالعې تسلسل: $streakDays ورځې  •  نن هدف: $todayLessons/$todayGoal"
                            else "Study Streak: $streakDays day(s)  •  Daily Goal: $todayLessons/$todayGoal",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (recommendedTopic != null) {
                                if (isPs) "د بیاکتنې وړاندیز: $recommendedTopic" else "Revision recommended: $recommendedTopic"
                            } else {
                                if (isPs) "د ورځني هدف بشپړولو لپاره درس یا ازموینه بشپړه کړئ." else "Complete a lesson or quiz to grow your offline streak."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Daily Clinical Pearl
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable { onNavigate("disease/stroke") },
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier.size(40.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            if (isPs) "د نن ورځې طبي ټکی" else "Daily Clinical Pearl",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (isPs)
                                "د مغزي سکتې پر مهال لومړی د وینې شکر وګورئ — ډېر ټیټ شکر کټ مټ د سکتې نښې ورکوي!"
                            else
                                "In suspected acute stroke, check bedside blood glucose FIRST — hypoglycemia mimics stroke!",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Recent History Strip
        if (recentViews.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        if (isPs) "تازه لوستل شوي" else "Continue Learning",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(recentViews.take(6)) { item ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .width(170.dp)
                                    .clickable {
                                        val dest = when (item.itemType) {
                                            "DISEASE" -> "disease/${item.itemId}"
                                            "ANATOMY" -> "anatomy"
                                            "DEPARTMENT" -> "departments"
                                            "MICROBE" -> "microbiology"
                                            "DRUG" -> "pharmacology"
                                            "NURSING" -> "nursing"
                                            "LAB" -> "laboratory"
                                            "EQUIPMENT" -> "equipment"
                                            "ADV_ANATOMY" -> "anatomy_academy/${item.itemId}"
                                            "ECG_RHYTHM" -> "ecg_academy/${item.itemId}"
                                            "CLINICAL_CASE" -> "clinical_cases/${item.itemId}"
                                            else -> "home"
                                        }
                                        onNavigate(dest)
                                    }
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        item.itemType,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        if (isPs) item.titlePs else item.titleEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Academy Centers Grid
        item {
            Text(
                if (isPs) "د زده کړې مرکزونه" else "Clinical & Medical Centers",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        items(tiles.chunked(2)) { pair ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { tile ->
                    CenterGridCard(
                        tile = tile,
                        lang = lang,
                        onClick = { onNavigate(tile.route) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }

        // Disclaimer Footer
        item {
            SafetyBanner(
                text = if (isPs)
                    "طبي یادونه: داودزی طبي اکاډمي یوازې د زده کړې او مطالعې لپاره ده، نه د تشخیص یا درملنې د وسیلې په توګه. عملي مهارتونه تل تر استاد لاندې تمرین کړئ."
                else
                    "Medical Disclaimer: Dawoodzai Medical Academy is strictly an educational resource, not a diagnostic or prescribing device. Invasive skills require supervised clinical training.",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun CenterGridCard(
    tile: CenterTile,
    lang: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPs = lang == AppLanguage.PS
    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag("tile_${tile.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tile.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(tile.icon, contentDescription = null, tint = tile.accent, modifier = Modifier.size(22.dp))
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = if (isPs) tile.titlePs else tile.titleEn,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (isPs) tile.countPs else tile.countEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
