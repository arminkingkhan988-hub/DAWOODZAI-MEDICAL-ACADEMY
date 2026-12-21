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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.ClinicalSimulationData
import com.example.data.content.NursingEquipmentData
import com.example.data.content.PracticalSkillsRegistry
import com.example.data.db.NursingChecklistProgressEntity
import com.example.data.db.NursingExamAttemptEntity
import com.example.data.db.NursingSimAttemptEntity
import com.example.data.db.NursingSkillProgressEntity
import com.example.data.model.PracticalModuleCode
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.NursingModuleDiagram
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmeraldDark

/**
 * Phase 11 Hub: Advanced Practical Nursing & Clinical Skills Academy.
 * 7 tabs: Modules (15), All Skills (45), Equipment (16), Simulations (10),
 * Exams & OSCE, Calculations, Progress. Zero video lessons.
 */
@Composable
fun PracticalNursingAcademyScreen(
    lang: AppLanguage,
    initialTabIndex: Int = 0,
    checklistRows: List<NursingChecklistProgressEntity>,
    skillProgressList: List<NursingSkillProgressEntity>,
    examAttempts: List<NursingExamAttemptEntity>,
    simAttempts: List<NursingSimAttemptEntity>,
    onToggleLang: () -> Unit,
    onBack: () -> Unit,
    onOpenSkill: (String) -> Unit,
    onSaveExamAttempt: (examType: String, moduleCode: String, score: Int, total: Int) -> Unit,
    onSaveSimAttempt: (scenarioId: String, score: Int, total: Int, escalationCorrect: Boolean) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var selectedTab by remember(initialTabIndex) { mutableIntStateOf(initialTabIndex.coerceIn(0, 6)) }
    var selectedModuleFilter by remember { mutableStateOf<PracticalModuleCode?>(null) }

    val tabLabels = if (isPs) {
        listOf("۱۵ ماډلونه", "۴۵ مهارتونه", "وسایل", "سیمولیشن", "ازموینې", "محاسبې", "پرمختګ")
    } else {
        listOf("Modules", "All Skills", "Equipment", "Simulations", "Exams & OSCE", "Calculations", "Progress")
    }

    val completedSkillIds = remember(skillProgressList) {
        skillProgressList.filter { it.completed }.map { it.skillId }.toSet()
    }
    val favoriteSkillIds = remember(skillProgressList) {
        skillProgressList.filter { it.favorited }.map { it.skillId }.toSet()
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "عملي نرسنګ اکاډمي" else "Practical Nursing Academy",
                subtitle = if (isPs) "۱۵ ماډلونه • ۴۵ مهارتونه • ۱۰ سیمولیشن"
                else "15 Modules • 45 Skills • 16 Equip • 10 Sims",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        Column(modifier = Modifier.fillMaxSize().padding(pad)) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 12.dp,
                modifier = Modifier.fillMaxWidth().testTag("p11_tab_row")
            ) {
                tabLabels.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(label, maxLines = 1) },
                        modifier = Modifier.height(48.dp)
                    )
                }
            }

            when (selectedTab) {
                0 -> ModulesOverviewTab(
                    isPs = isPs,
                    completedSkillIds = completedSkillIds,
                    onSelectModule = { mod ->
                        selectedModuleFilter = mod
                        selectedTab = 1
                    }
                )
                1 -> AllSkillsTab(
                    isPs = isPs,
                    moduleFilter = selectedModuleFilter,
                    completedSkillIds = completedSkillIds,
                    favoriteSkillIds = favoriteSkillIds,
                    onChangeModuleFilter = { selectedModuleFilter = it },
                    onOpenSkill = onOpenSkill
                )
                2 -> NursingEquipmentTab(
                    isPs = isPs,
                    onSaveEquipmentQuiz = { score, total ->
                        onSaveExamAttempt("EQUIPMENT_ID", "EQUIPMENT", score, total)
                    }
                )
                3 -> VirtualSimulationsTab(
                    isPs = isPs,
                    simAttempts = simAttempts,
                    onSaveSimAttempt = onSaveSimAttempt
                )
                4 -> PracticalExamsTab(
                    isPs = isPs,
                    checklistRows = checklistRows,
                    onSaveExamAttempt = onSaveExamAttempt
                )
                5 -> Column(modifier = Modifier.fillMaxSize()) {
                    SafetyBanner(
                        text = if (isPs)
                            "د خوندیتوب یادونه: دا محاسبه ګر یوازې د تمرین لپاره دی. تل د ناروغ نسخه او وزن د مسلکي کسانو سره دوه ځله چک کړئ."
                        else
                            "Educational Practice Only: Always verify real medication doses, units, and patient weight independently using official orders.",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    DosageCalculatorTab(isPashto = isPs)
                }
                else -> NursingProgressTab(
                    isPs = isPs,
                    completedSkillIds = completedSkillIds,
                    favoriteSkillIds = favoriteSkillIds,
                    checklistRows = checklistRows,
                    examAttempts = examAttempts,
                    simAttempts = simAttempts
                )
            }
        }
    }
}

@Composable
private fun ModulesOverviewTab(
    isPs: Boolean,
    completedSkillIds: Set<String>,
    onSelectModule: (PracticalModuleCode) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("p11_modules_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SafetyBanner(
                text = if (isPs)
                    "مرحله ۱۱ (Stage 1 بشپړ): ۱۵ عملي ماډلونه، ۴۵ شل-برخه ییز مهارتونه، ۱۶ وسایل او ۱۰ فرضي ناروغان — آفلاین، بې ویډیو."
                else
                    "Phase 11 Stage 1: 15 core modules, 45 complete 20-section bilingual skills, 16 equipment cards, and 10 fictional simulations (offline, no video lessons)."
            )
        }
        items(PracticalModuleCode.entries, key = { it.name }) { mod ->
            val modSkills = PracticalSkillsRegistry.skillsForModule(mod)
            val done = modSkills.count { it.id in completedSkillIds }
            val frac = if (modSkills.isEmpty()) 0f else done.toFloat() / modSkills.size
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectModule(mod) }
                    .testTag("p11_mod_${mod.name.lowercase()}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${mod.number}. ${if (isPs) mod.titlePs else mod.titleEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isPs) mod.summaryPs else mod.summaryEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "$done/${modSkills.size}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { frac },
                        modifier = Modifier.fillMaxWidth().height(6.dp),
                        color = MedEmeraldDark
                    )
                    NursingModuleDiagram(diagramType = mod.diagramType, isPashto = isPs)
                }
            }
        }
    }
}

@Composable
private fun AllSkillsTab(
    isPs: Boolean,
    moduleFilter: PracticalModuleCode?,
    completedSkillIds: Set<String>,
    favoriteSkillIds: Set<String>,
    onChangeModuleFilter: (PracticalModuleCode?) -> Unit,
    onOpenSkill: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var favOnly by remember { mutableStateOf(false) }

    val filtered = remember(query, moduleFilter, favOnly, favoriteSkillIds) {
        val q = query.trim().lowercase()
        PracticalSkillsRegistry.allSkills.filter { s ->
            val modOk = moduleFilter == null || s.module == moduleFilter
            val favOk = !favOnly || s.id in favoriteSkillIds
            val qOk = q.isEmpty() ||
                s.skillName.en.lowercase().contains(q) ||
                s.skillName.ps.lowercase().contains(q) ||
                s.definition.en.lowercase().contains(q) ||
                s.module.titleEn.lowercase().contains(q)
            modOk && favOk && qOk
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                singleLine = true,
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text(if (isPs) "مهارت ولټوئ (پښتو یا انګلیسي)..." else "Search 45 bilingual skills...") },
                modifier = Modifier.fillMaxWidth().testTag("p11_skill_search")
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                FilterChip(
                    selected = moduleFilter == null,
                    onClick = { onChangeModuleFilter(null) },
                    label = { Text(if (isPs) "ټول (${PracticalSkillsRegistry.allSkills.size})" else "All (${PracticalSkillsRegistry.allSkills.size})") },
                    modifier = Modifier.height(48.dp)
                )
                if (moduleFilter != null) {
                    FilterChip(
                        selected = true,
                        onClick = { onChangeModuleFilter(null) },
                        label = { Text("#${moduleFilter.number} ${if (isPs) moduleFilter.titlePs else moduleFilter.titleEn}", maxLines = 1) },
                        modifier = Modifier.height(48.dp)
                    )
                }
                FilterChip(
                    selected = favOnly,
                    onClick = { favOnly = !favOnly },
                    label = { Text(if (isPs) "نښه شوي" else "Saved") },
                    modifier = Modifier.height(48.dp)
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filtered, key = { it.id }) { skill ->
                val done = skill.id in completedSkillIds
                val fav = skill.id in favoriteSkillIds
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenSkill(skill.id) }
                        .testTag("p11_skill_${skill.id}"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = skill.skillName.get(isPs),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${skill.module.number}. ${if (isPs) skill.module.titlePs else skill.module.titleEn} • 20 Sections",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = skill.definition.get(isPs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            if (skill.isInvasiveOrHighRisk) {
                                Icon(Icons.Filled.WarningAmber, contentDescription = "Supervised", tint = MedCrimson, modifier = Modifier.size(18.dp))
                            }
                            if (done) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Completed", tint = MedEmeraldDark, modifier = Modifier.size(18.dp))
                            }
                            if (fav) {
                                Icon(Icons.Filled.Bookmark, contentDescription = "Saved", tint = Color(0xFFD97706), modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NursingProgressTab(
    isPs: Boolean,
    completedSkillIds: Set<String>,
    favoriteSkillIds: Set<String>,
    checklistRows: List<NursingChecklistProgressEntity>,
    examAttempts: List<NursingExamAttemptEntity>,
    simAttempts: List<NursingSimAttemptEntity>
) {
    val totalSkills = PracticalSkillsRegistry.allSkills.size
    val totalSteps = PracticalSkillsRegistry.totalChecklistSteps()
    val doneSteps = checklistRows.count { it.completed }
    val totalEquip = NursingEquipmentData.items.size
    val totalSims = ClinicalSimulationData.scenarios.size

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("p11_progress_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        if (isPs) "ستاسو د عملي نرسنګ پرمختګ" else "Your Practical Nursing Progress",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    StatLine(if (isPs) "بشپړ شوي مهارتونه" else "Completed Skills", "${completedSkillIds.size} / $totalSkills")
                    StatLine(if (isPs) "نښه شوي مهارتونه" else "Saved Favorites", "${favoriteSkillIds.size}")
                    StatLine(if (isPs) "د چک لست ګامونه" else "Checklist Steps Checked", "$doneSteps / $totalSteps")
                    StatLine(if (isPs) "وسایل او سیمولیشنونه" else "Equipment & Virtual Cases", "$totalEquip / $totalSims")
                    StatLine(if (isPs) "د ازموینې هڅې" else "Quiz & Exam Attempts", "${examAttempts.size}")
                    StatLine(if (isPs) "د سیمولیشن هڅې" else "Simulation Attempts", "${simAttempts.size}")
                }
            }
        }
        if (examAttempts.isNotEmpty()) {
            item {
                Text(
                    if (isPs) "وروستۍ ازموینې" else "Recent Exam Attempts",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            items(examAttempts.take(10), key = { it.id }) { a ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${a.examType} • ${a.moduleCode}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        Text("${a.score} / ${a.total}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MedEmeraldDark)
                    }
                }
            }
        }
        if (simAttempts.isNotEmpty()) {
            item {
                Text(
                    if (isPs) "وروستي سیمولیشنونه" else "Recent Simulation Attempts",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            items(simAttempts.take(10), key = { it.id }) { s ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(s.scenarioId, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        Text(
                            "${s.score}/${s.total} • ${if (s.escalationCorrect) "Esc ✓" else "Esc ✗"}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = if (s.escalationCorrect) MedEmeraldDark else MedCrimson
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatLine(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
    }
}
