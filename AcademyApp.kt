package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.content.ExamQuestionBank
import com.example.data.prefs.AppLanguage
import com.example.ui.AcademyViewModel
import com.example.ui.screens.AdvancedAnatomyAcademyScreen
import com.example.ui.screens.AdvancedPharmacologyScreen
import com.example.ui.screens.AnatomyScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.CertificatesScreen
import com.example.ui.screens.MedicineProfileScreen
import com.example.ui.screens.ClinicalCasesScreen
import com.example.ui.screens.DepartmentsScreen
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.DiseaseDetailScreen
import com.example.ui.screens.DiseaseListScreen
import com.example.ui.screens.DownloadManagerScreen
import com.example.ui.screens.EcgAcademyScreen
import com.example.ui.screens.EcgEducationScreen
import com.example.ui.screens.EquipmentScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.ImagingScreen
import com.example.ui.screens.LabMedicineScreen
import com.example.ui.screens.MicrobiologyScreen
import com.example.data.model.QuizType
import com.example.ui.screens.NursingSimulatorScreen
import com.example.ui.screens.NursingSkillsScreen
import com.example.ui.screens.PharmacologyScreen
import com.example.ui.screens.ProgressAndCertificateScreen
import com.example.ui.screens.QuizCenterScreen
import com.example.ui.screens.SettingsAndAboutScreen
import com.example.ui.screens.StudyPathsScreen
import com.example.data.content.PracticalSkillsRegistry
import com.example.ui.screens.FounderScreen
import com.example.ui.screens.PracticalNursingAcademyScreen
import com.example.ui.screens.PracticalSkillDetailScreen
import com.example.ui.screens.VitalSignsMonitorScreen
import com.example.ui.screens.WelcomeOnboardingScreen

private data class BottomTab(
    val route: String,
    val labelEn: String,
    val labelPs: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val primaryTabs = listOf(
    BottomTab("home", "Home", "کور", Icons.Filled.Home, Icons.Outlined.Home),
    BottomTab("departments", "Depts", "څانګې", Icons.Filled.School, Icons.Outlined.School),
    BottomTab("search", "Search", "پلټنه", Icons.Filled.Search, Icons.Outlined.Search),
    BottomTab("quiz", "Quiz", "ازموینه", Icons.Filled.Quiz, Icons.Outlined.Quiz),
    BottomTab("settings", "More", "نور", Icons.Filled.Settings, Icons.Outlined.Settings)
)

@Composable
fun AcademyApp(viewModel: AcademyViewModel) {
    val prefs by viewModel.userPrefs.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val attempts by viewModel.quizAttempts.collectAsStateWithLifecycle()
    val packs by viewModel.downloadedPacks.collectAsStateWithLifecycle()
    val flashcardMastery by viewModel.flashcardMastery.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val certificates by viewModel.certificates.collectAsStateWithLifecycle()
    val dailyActivity by viewModel.dailyActivity.collectAsStateWithLifecycle()
    val medCategories by viewModel.medicineCategories.collectAsStateWithLifecycle()
    val medFavorites by viewModel.medicineFavorites.collectAsStateWithLifecycle()
    val medProgress by viewModel.medicineProgress.collectAsStateWithLifecycle()
    val medQuizAttempts by viewModel.medicineQuizAttempts.collectAsStateWithLifecycle()
    val medRecentViews by viewModel.medicineRecentViews.collectAsStateWithLifecycle()
    val totalAdvMedicines by viewModel.totalAdvMedicines.collectAsStateWithLifecycle()
    val categoryMedCounts by viewModel.categoryMedicineCounts.collectAsStateWithLifecycle()
    val nursingChecklist by viewModel.nursingChecklistProgress.collectAsStateWithLifecycle()
    val nursingSkillProgress by viewModel.nursingSkillProgress.collectAsStateWithLifecycle()
    val nursingExamAttempts by viewModel.nursingExamAttempts.collectAsStateWithLifecycle()
    val nursingSimAttempts by viewModel.nursingSimAttempts.collectAsStateWithLifecycle()

    val streakDays = ExamQuestionBank.computeCurrentStreak(dailyActivity)
    val todayIso = ExamQuestionBank.todayIso()
    val todayLessons = dailyActivity.find { it.dateIso == todayIso }?.lessonsCompleted ?: 0
    val recommendedTopic = ExamQuestionBank.recommendedRevisionTopic(attempts)

    val lang = prefs.language
    val isPs = lang == AppLanguage.PS

    if (!prefs.onboardingDone) {
        WelcomeOnboardingScreen(
            selectedLang = lang,
            onSelectLang = { viewModel.setLanguage(it) },
            onContinue = { viewModel.completeOnboarding() }
        )
        return
    }

    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "home"
    val showChrome = currentRoute in primaryTabs.map { it.route }

    val bookmarkedIds = bookmarks.map { it.id }.toSet()
    val completedIds = progress.filter { it.completed }.map { it.id }.toSet()
    val downloadedIds = packs.filter { it.isDownloaded }.map { it.departmentId }.toSet()
    val masteredIds = flashcardMastery.filter { it.mastered }.map { it.cardId }.toSet()

    fun navigateSingleTop(route: String) {
        navController.navigate(route) {
            popUpTo("home") { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 600.dp

        Scaffold(
            bottomBar = {
                if (showChrome && !isWide) {
                    NavigationBar {
                        primaryTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateSingleTop(tab.route) },
                                icon = {
                                    Icon(
                                        if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = if (isPs) tab.labelPs else tab.labelEn
                                    )
                                },
                                label = { Text(if (isPs) tab.labelPs else tab.labelEn) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                if (showChrome && isWide) {
                    NavigationRail {
                        primaryTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateSingleTop(tab.route) },
                                icon = {
                                    Icon(
                                        if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = if (isPs) tab.labelPs else tab.labelEn
                                    )
                                },
                                label = { Text(if (isPs) tab.labelPs else tab.labelEn) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.weight(1f)
                ) {
                    composable("home") {
                        HomeDashboardScreen(
                            lang = lang,
                            studentName = prefs.studentName,
                            completedCount = completedIds.size,
                            bookmarkCount = bookmarks.size,
                            recentViews = progress,
                            streakDays = streakDays,
                            todayLessons = todayLessons,
                            recommendedTopic = recommendedTopic,
                            certificateCount = certificates.size,
                            onToggleLang = { viewModel.toggleLanguage() },
                            onNavigate = { route ->
                                if (route in primaryTabs.map { it.route }) navigateSingleTop(route)
                                else navController.navigate(route)
                            }
                        )
                    }
                    composable("departments") {
                        DepartmentsScreen(
                            lang = lang,
                            downloadedIds = downloadedIds,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleDownload = { id, size -> viewModel.togglePackDownload(id, size) },
                            onToggleBookmark = { d ->
                                viewModel.toggleBookmark("DEPARTMENT", d.id, d.title.en, d.title.ps, d.scientificTerm, d.cluster.label.ps)
                            },
                            onToggleComplete = { d ->
                                viewModel.toggleCompleted("DEPARTMENT", d.id, d.title.en, d.title.ps)
                            },
                            onViewed = { d ->
                                viewModel.markViewed("DEPARTMENT", d.id, d.title.en, d.title.ps)
                            }
                        )
                    }
                    composable("anatomy") {
                        AnatomyScreen(
                            lang = lang,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleBookmark = { o ->
                                viewModel.toggleBookmark("ANATOMY", o.id, o.name.en, o.name.ps, o.scientificTerm, o.commonDiseases.ps)
                            },
                            onToggleComplete = { o ->
                                viewModel.toggleCompleted("ANATOMY", o.id, o.name.en, o.name.ps)
                            },
                            onViewed = { o ->
                                viewModel.markViewed("ANATOMY", o.id, o.name.en, o.name.ps)
                            }
                        )
                    }
                    composable("anatomy_academy") {
                        AdvancedAnatomyAcademyScreen(
                            isPashto = isPs,
                            initialLessonId = null,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onToggleBookmark = { id, en, ps ->
                                viewModel.toggleBookmark("ADV_ANATOMY", id, en, ps, "Advanced Anatomy", "پرمختللی اناتومي")
                            },
                            onMarkCompleted = { id, en, done ->
                                if (done != ("ADV_ANATOMY:$id" in completedIds)) {
                                    viewModel.toggleCompleted("ADV_ANATOMY", id, en, en)
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        "anatomy_academy/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { entry ->
                        val lessonId = entry.arguments?.getString("id")
                        AdvancedAnatomyAcademyScreen(
                            isPashto = isPs,
                            initialLessonId = lessonId,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onToggleBookmark = { id, en, ps ->
                                viewModel.toggleBookmark("ADV_ANATOMY", id, en, ps, "Advanced Anatomy", "پرمختللی اناتومي")
                            },
                            onMarkCompleted = { id, en, done ->
                                if (done != ("ADV_ANATOMY:$id" in completedIds)) {
                                    viewModel.toggleCompleted("ADV_ANATOMY", id, en, en)
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("ecg_academy") {
                        EcgAcademyScreen(
                            isPashto = isPs,
                            initialRhythmName = null,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onToggleBookmark = { id, en, ps ->
                                viewModel.toggleBookmark("ECG_RHYTHM", id, en, ps, "ECG Academy", "د ECG اکاډمي")
                            },
                            onMarkCompleted = { id, en, done ->
                                if (done != ("ECG_RHYTHM:$id" in completedIds)) {
                                    viewModel.toggleCompleted("ECG_RHYTHM", id, en, en)
                                }
                            },
                            onSaveEcgAttempt = { exId, rId, ok ->
                                viewModel.saveEcgPracticeAttempt(exId, rId, ok)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        "ecg_academy/{rhythm}",
                        arguments = listOf(navArgument("rhythm") { type = NavType.StringType })
                    ) { entry ->
                        val rName = entry.arguments?.getString("rhythm")
                        EcgAcademyScreen(
                            isPashto = isPs,
                            initialRhythmName = rName,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onToggleBookmark = { id, en, ps ->
                                viewModel.toggleBookmark("ECG_RHYTHM", id, en, ps, "ECG Academy", "د ECG اکاډمي")
                            },
                            onMarkCompleted = { id, en, done ->
                                if (done != ("ECG_RHYTHM:$id" in completedIds)) {
                                    viewModel.toggleCompleted("ECG_RHYTHM", id, en, en)
                                }
                            },
                            onSaveEcgAttempt = { exId, rId, ok ->
                                viewModel.saveEcgPracticeAttempt(exId, rId, ok)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("clinical_cases") {
                        ClinicalCasesScreen(
                            isPashto = isPs,
                            initialCaseId = null,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onToggleBookmark = { id, en, ps ->
                                viewModel.toggleBookmark("CLINICAL_CASE", id, en, ps, "Clinical Case", "کلینیکي قضیه")
                            },
                            onMarkCompleted = { id, en, done ->
                                if (done != ("CLINICAL_CASE:$id" in completedIds)) {
                                    viewModel.toggleCompleted("CLINICAL_CASE", id, en, en)
                                }
                            },
                            onSaveCaseAttempt = { caseId, cat, score, total, escOk ->
                                viewModel.saveCaseQuizAttempt(caseId, cat, score, total, escOk)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        "clinical_cases/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { entry ->
                        val caseId = entry.arguments?.getString("id")
                        ClinicalCasesScreen(
                            isPashto = isPs,
                            initialCaseId = caseId,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onToggleBookmark = { id, en, ps ->
                                viewModel.toggleBookmark("CLINICAL_CASE", id, en, ps, "Clinical Case", "کلینیکي قضیه")
                            },
                            onMarkCompleted = { id, en, done ->
                                if (done != ("CLINICAL_CASE:$id" in completedIds)) {
                                    viewModel.toggleCompleted("CLINICAL_CASE", id, en, en)
                                }
                            },
                            onSaveCaseAttempt = { cId, cat, score, total, escOk ->
                                viewModel.saveCaseQuizAttempt(cId, cat, score, total, escOk)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("diseases") {
                        DiseaseListScreen(
                            lang = lang,
                            completedIds = completedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onOpenDisease = { id -> navController.navigate("disease/$id") }
                        )
                    }
                    composable(
                        "disease/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { entry ->
                        val id = entry.arguments?.getString("id") ?: "cholera"
                        DiseaseDetailScreen(
                            diseaseId = id,
                            lang = lang,
                            bookmarkedIds = bookmarkedIds,
                            completedIds = completedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleBookmark = { dis ->
                                viewModel.toggleBookmark("DISEASE", dis.id, dis.name.en, dis.name.ps, dis.scientificTerm, dis.category.label.ps)
                            },
                            onToggleComplete = { dis ->
                                viewModel.toggleCompleted("DISEASE", dis.id, dis.name.en, dis.name.ps)
                            },
                            onViewed = { dis ->
                                viewModel.markViewed("DISEASE", dis.id, dis.name.en, dis.name.ps)
                            },
                            onNavigate = { route ->
                                if (route in primaryTabs.map { it.route }) navigateSingleTop(route)
                                else navController.navigate(route)
                            }
                        )
                    }
                    composable("microbiology") {
                        MicrobiologyScreen(
                            lang = lang,
                            bookmarkedIds = bookmarkedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleBookmark = { m ->
                                viewModel.toggleBookmark("MICROBE", m.id, m.scientificName, m.commonName.ps, m.commonName.en, m.group.label.ps)
                            },
                            onViewed = { m -> viewModel.markViewed("MICROBE", m.id, m.scientificName, m.commonName.ps) }
                        )
                    }
                    composable("pharmacology") {
                        PharmacologyScreen(
                            lang = lang,
                            bookmarkedIds = bookmarkedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleBookmark = { dr ->
                                viewModel.toggleBookmark("DRUG", dr.id, dr.genericName, dr.genericName, dr.drugClass.en, dr.drugClass.ps)
                            },
                            onViewed = { dr -> viewModel.markViewed("DRUG", dr.id, dr.genericName, dr.genericName) }
                        )
                    }
                    composable(
                        "adv_pharmacology?tab={tab}",
                        arguments = listOf(navArgument("tab") { type = NavType.IntType; defaultValue = 0 })
                    ) { entry ->
                        val tabIdx = entry.arguments?.getInt("tab") ?: 0
                        AdvancedPharmacologyScreen(
                            isPashto = isPs,
                            totalMedicines = if (totalAdvMedicines > 0) totalAdvMedicines else 1736,
                            categories = medCategories,
                            categoryCounts = categoryMedCounts,
                            favorites = medFavorites,
                            progress = medProgress,
                            quizAttempts = medQuizAttempts,
                            recentViews = medRecentViews,
                            initialTabIndex = tabIdx,
                            queryMedicines = { c, l, q, lim, off -> viewModel.queryMedicines(c, l, q, lim, off) },
                            countMedicinesFiltered = { c, l, q -> viewModel.countMedicinesFiltered(c, l, q) },
                            onToggleFavorite = { viewModel.toggleMedicineFavorite(it) },
                            onSaveQuizAttempt = { mId, cCode, s, t -> viewModel.saveMedicineQuizAttempt(mId, cCode, s, t) },
                            onOpenMedicine = { id -> navController.navigate("adv_pharmacology/medicine/$id") },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        "adv_pharmacology/medicine/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { entry ->
                        val medId = entry.arguments?.getString("id") ?: ""
                        MedicineProfileScreen(
                            medicineId = medId,
                            isPashto = isPs,
                            isFavorite = medFavorites.any { it.medicineId == medId },
                            isCompleted = medProgress.any { it.medicineId == medId && it.completed },
                            loadMedicine = { id -> viewModel.getMedicineById(id) },
                            onMarkViewed = { viewModel.markMedicineViewed(it) },
                            onToggleFavorite = { viewModel.toggleMedicineFavorite(it) },
                            onToggleCompleted = { viewModel.toggleMedicineCompleted(it) },
                            onSaveQuizAttempt = { mId, cCode, s, t -> viewModel.saveMedicineQuizAttempt(mId, cCode, s, t) },
                            onOpenToolsTab = { tab -> navController.navigate("adv_pharmacology?tab=$tab") },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("nursing") {
                        NursingSkillsScreen(
                            lang = lang,
                            bookmarkedIds = bookmarkedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleBookmark = { s ->
                                viewModel.toggleBookmark("NURSING", s.id, s.name.en, s.name.ps, "Nursing Skill", "نرسنګ مهارت")
                            },
                            onViewed = { s -> viewModel.markViewed("NURSING", s.id, s.name.en, s.name.ps) }
                        )
                    }
                    composable("founder") {
                        FounderScreen(
                            lang = lang,
                            onToggleLang = { viewModel.toggleLanguage() },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        "practical_nursing?tab={tab}",
                        arguments = listOf(navArgument("tab") { type = NavType.IntType; defaultValue = 0 })
                    ) { entry ->
                        val tabIdx = entry.arguments?.getInt("tab") ?: 0
                        PracticalNursingAcademyScreen(
                            lang = lang,
                            initialTabIndex = tabIdx,
                            checklistRows = nursingChecklist,
                            skillProgressList = nursingSkillProgress,
                            examAttempts = nursingExamAttempts,
                            simAttempts = nursingSimAttempts,
                            onToggleLang = { viewModel.toggleLanguage() },
                            onBack = { navController.popBackStack() },
                            onOpenSkill = { id -> navController.navigate("practical_nursing/skill/$id") },
                            onSaveExamAttempt = { examType, modCode, score, total ->
                                viewModel.saveNursingExamAttempt(examType, modCode, score, total)
                            },
                            onSaveSimAttempt = { scId, score, total, escOk ->
                                viewModel.saveNursingSimAttempt(scId, score, total, escOk)
                            }
                        )
                    }
                    composable(
                        "practical_nursing/skill/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { entry ->
                        val sId = entry.arguments?.getString("id") ?: ""
                        val skill = PracticalSkillsRegistry.findById(sId)
                        PracticalSkillDetailScreen(
                            skillId = sId,
                            lang = lang,
                            checklistRows = nursingChecklist,
                            skillProgress = nursingSkillProgress.find { it.skillId == sId },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onBack = { navController.popBackStack() },
                            onMarkViewed = {
                                if (skill != null) {
                                    viewModel.markNursingSkillViewed(skill.id, skill.module.name, skill.skillName.en, skill.skillName.ps)
                                }
                            },
                            onToggleCompleted = {
                                if (skill != null) {
                                    viewModel.toggleNursingSkillCompleted(skill.id, skill.module.name, skill.skillName.en, skill.skillName.ps)
                                }
                            },
                            onToggleFavorite = {
                                if (skill != null) {
                                    viewModel.toggleNursingSkillFavorite(skill.id, skill.module.name, skill.skillName.en, skill.skillName.ps)
                                }
                            },
                            onSetChecklistStep = { stepIdx, done ->
                                viewModel.setNursingChecklistStep(sId, stepIdx, done)
                            },
                            onSaveQuizAttempt = { modCode, score, total ->
                                viewModel.saveNursingExamAttempt("SKILL_QUIZ", modCode, score, total)
                            }
                        )
                    }
                    composable("vital_monitor") {
                        VitalSignsMonitorScreen(
                            lang = lang,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() }
                        )
                    }
                    composable("ecg") {
                        EcgEducationScreen(
                            lang = lang,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() }
                        )
                    }
                    composable("laboratory") {
                        LabMedicineScreen(
                            lang = lang,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onViewed = { t -> viewModel.markViewed("LAB", t.id, t.name.en, t.name.ps) }
                        )
                    }
                    composable("equipment") {
                        EquipmentScreen(
                            lang = lang,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onViewed = { e -> viewModel.markViewed("EQUIPMENT", e.id, e.name.en, e.name.ps) }
                        )
                    }
                    composable("imaging") {
                        ImagingScreen(
                            lang = lang,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() }
                        )
                    }
                    composable("dictionary") {
                        DictionaryScreen(
                            lang = lang,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() }
                        )
                    }
                    composable("study_paths") {
                        StudyPathsScreen(
                            lang = lang,
                            completedIds = completedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleLessonComplete = { id, en, ps ->
                                viewModel.toggleCompleted("STUDY_LESSON", id, en, ps)
                            },
                            onOpenRoute = { route ->
                                if (route in primaryTabs.map { it.route }) navigateSingleTop(route)
                                else navController.navigate(route)
                            },
                            onOpenQuiz = { quizType -> navController.navigate("quiz/${quizType.name}") }
                        )
                    }
                    composable("nursing_sim") {
                        NursingSimulatorScreen(
                            lang = lang,
                            completedIds = completedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onMarkPracticeDone = { id, en, ps ->
                                viewModel.toggleCompleted("SIMULATOR", id, en, ps)
                            }
                        )
                    }
                    composable("quiz") {
                        QuizCenterScreen(
                            lang = lang,
                            attempts = attempts,
                            initialMode = QuizType.ALL,
                            onBack = null,
                            onToggleLang = { viewModel.toggleLanguage() },
                            onSaveAttempt = { cat, s, t -> viewModel.saveQuizAttempt(cat, s, t) },
                            onOpenFlashcards = { navController.navigate("flashcards") }
                        )
                    }
                    composable(
                        "quiz/{mode}",
                        arguments = listOf(navArgument("mode") { type = NavType.StringType })
                    ) { entry ->
                        val modeName = entry.arguments?.getString("mode") ?: "ALL"
                        val initial = QuizType.entries.find { it.name == modeName } ?: QuizType.ALL
                        QuizCenterScreen(
                            lang = lang,
                            attempts = attempts,
                            initialMode = initial,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onSaveAttempt = { cat, s, t -> viewModel.saveQuizAttempt(cat, s, t) },
                            onOpenFlashcards = { navController.navigate("flashcards") }
                        )
                    }
                    composable("flashcards") {
                        FlashcardsScreen(
                            lang = lang,
                            masteredIds = masteredIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onSetMastered = { id, m -> viewModel.setFlashcardMastered(id, m) }
                        )
                    }
                    composable("search") {
                        GlobalSearchScreen(
                            lang = lang,
                            query = searchQuery,
                            results = searchResults,
                            onQueryChange = { viewModel.updateSearchQuery(it) },
                            onBack = null,
                            onToggleLang = { viewModel.toggleLanguage() },
                            onOpenResult = { res ->
                                val dest = when (res.itemType) {
                                    "DISEASE" -> "disease/${res.itemId}"
                                    "ANATOMY" -> "anatomy"
                                    "DEPARTMENT" -> "departments"
                                    "MICROBE" -> "microbiology"
                                    "DRUG" -> "pharmacology"
                                    "NURSING" -> "nursing"
                                    "LAB" -> "laboratory"
                                    "EQUIPMENT" -> "equipment"
                                    "IMAGING" -> "imaging"
                                    "DICTIONARY" -> "dictionary"
                                    "ADV_ANATOMY" -> "anatomy_academy/${res.itemId}"
                                    "ECG_RHYTHM" -> "ecg_academy/${res.itemId}"
                                    "CLINICAL_CASE" -> "clinical_cases/${res.itemId}"
                                    else -> "home"
                                }
                                navController.navigate(dest)
                            }
                        )
                    }
                    composable("bookmarks") {
                        BookmarksScreen(
                            lang = lang,
                            bookmarks = bookmarks,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onOpenBookmark = { bm ->
                                val dest = when (bm.itemType) {
                                    "DISEASE" -> "disease/${bm.itemId}"
                                    "ANATOMY" -> "anatomy"
                                    "DEPARTMENT" -> "departments"
                                    "MICROBE" -> "microbiology"
                                    "DRUG" -> "pharmacology"
                                    "NURSING" -> "nursing"
                                    "ADV_ANATOMY" -> "anatomy_academy/${bm.itemId}"
                                    "ECG_RHYTHM" -> "ecg_academy/${bm.itemId}"
                                    "CLINICAL_CASE" -> "clinical_cases/${bm.itemId}"
                                    else -> "home"
                                }
                                navController.navigate(dest)
                            }
                        )
                    }
                    composable("progress") {
                        ProgressAndCertificateScreen(
                            lang = lang,
                            studentName = prefs.studentName,
                            progress = progress,
                            attempts = attempts,
                            streakDays = streakDays,
                            todayLessons = todayLessons,
                            recommendedTopic = recommendedTopic,
                            onOpenCertificates = { navController.navigate("certificates") },
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() }
                        )
                    }
                    composable("certificates") {
                        CertificatesScreen(
                            lang = lang,
                            defaultStudentName = prefs.studentName,
                            completedCount = completedIds.size,
                            quizCount = attempts.size,
                            certificates = certificates,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onIssueCertificate = { courseId, titleEn, titlePs, studentName, achievement ->
                                viewModel.issueCertificate(courseId, titleEn, titlePs, studentName, achievement)
                            }
                        )
                    }
                    composable("downloads") {
                        DownloadManagerScreen(
                            lang = lang,
                            downloadedIds = downloadedIds,
                            onBack = { navController.popBackStack() },
                            onToggleLang = { viewModel.toggleLanguage() },
                            onToggleDownload = { id, size -> viewModel.togglePackDownload(id, size) }
                        )
                    }
                    composable("settings") {
                        val backupHistory by viewModel.backupHistory.collectAsStateWithLifecycle()
                        val backupStatus by viewModel.backupStatusMessage.collectAsStateWithLifecycle()
                        SettingsAndAboutScreen(
                            prefs = prefs,
                            dbHealthState = viewModel.dbHealthState,
                            backupHistory = backupHistory,
                            backupStatusMessage = backupStatus,
                            hasLocalSnapshot = viewModel.hasLocalSnapshot(),
                            onBack = null,
                            onSetLang = { viewModel.setLanguage(it) },
                            onSetTheme = { viewModel.setThemeMode(it) },
                            onSetReminders = { viewModel.setStudyReminders(it) },
                            onSetName = { viewModel.setStudentName(it) },
                            onSaveSnapshot = { viewModel.saveLocalBackupSnapshot() },
                            onExportBackupToUri = { uri -> viewModel.exportBackupToUri(uri) },
                            onReadBackupUri = { uri -> viewModel.readBackupFromUri(uri) },
                            onReadLocalSnapshot = { viewModel.readLatestLocalSnapshotJson() },
                            onConfirmRestore = { json, mode -> viewModel.restoreFromValidatedJson(json, mode) },
                            onDismissBackupStatus = { viewModel.clearBackupStatusMessage() },
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                }
            }
        }
    }
}
