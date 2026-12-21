package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.ClinicalSimulationData
import com.example.data.content.NursingEquipmentData
import com.example.data.content.PracticalSkillsRegistry
import com.example.data.db.NursingChecklistProgressEntity
import com.example.data.db.NursingSimAttemptEntity
import com.example.data.model.NursingEquipmentItem
import com.example.data.model.VirtualPatientScenario
import com.example.ui.components.EquipmentDiagramCanvas
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmeraldDark

@Composable
internal fun NursingEquipmentTab(
    isPs: Boolean,
    onSaveEquipmentQuiz: (score: Int, total: Int) -> Unit
) {
    var expandedId by remember { mutableStateOf<String?>(NursingEquipmentData.items.firstOrNull()?.id) }
    var showQuiz by remember { mutableStateOf(false) }
    val answers = remember { mutableStateMapOf<Int, Int>() }
    var quizDone by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("p11_equipment_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = !showQuiz,
                    onClick = { showQuiz = false },
                    label = { Text(if (isPs) "وسایل (${NursingEquipmentData.items.size})" else "Catalog (${NursingEquipmentData.items.size})") },
                    modifier = Modifier.height(48.dp)
                )
                FilterChip(
                    selected = showQuiz,
                    onClick = { showQuiz = true },
                    label = { Text(if (isPs) "پېژندنې ازموینه" else "Equipment Quiz") },
                    modifier = Modifier.height(48.dp)
                )
            }
        }

        if (!showQuiz) {
            items(NursingEquipmentData.items, key = { it.id }) { item ->
                val expanded = expandedId == item.id
                EquipmentCard(item, isPs, expanded) { expandedId = if (expanded) null else item.id }
            }
        } else {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            if (isPs) "د طبي وسایلو ازموینه (${NursingEquipmentData.items.size} پوښتنې)"
                            else "Equipment Identification Quiz (${NursingEquipmentData.items.size} Qs)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        NursingEquipmentData.items.forEachIndexed { i, item ->
                            val q = item.quizQuestion
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("${i + 1}. ${q.question.get(isPs)}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                q.options.forEachIndexed { oi, opt ->
                                    val chosen = answers[i] == oi
                                    Row(
                                        modifier = Modifier.fillMaxWidth().height(48.dp).clickable(enabled = !quizDone) { answers[i] = oi },
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(selected = chosen, onClick = if (!quizDone) ({ answers[i] = oi }) else null, modifier = Modifier.size(48.dp))
                                        Text(
                                            opt.get(isPs),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = when {
                                                !quizDone -> MaterialTheme.colorScheme.onSurface
                                                oi == q.correctIndex -> MedEmeraldDark
                                                chosen -> MedCrimson
                                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        if (!quizDone) {
                            Button(
                                onClick = {
                                    val score = NursingEquipmentData.items.indices.count { answers[it] == NursingEquipmentData.items[it].quizQuestion.correctIndex }
                                    quizDone = true
                                    onSaveEquipmentQuiz(score, NursingEquipmentData.items.size)
                                },
                                enabled = answers.isNotEmpty(),
                                modifier = Modifier.fillMaxWidth().height(48.dp)
                            ) { Text(if (isPs) "نمره خوندي کړئ" else "Submit & Save Score") }
                        } else {
                            val score = NursingEquipmentData.items.indices.count { answers[it] == NursingEquipmentData.items[it].quizQuestion.correctIndex }
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    if (isPs) "نمره: $score / ${NursingEquipmentData.items.size}" else "Score: $score / ${NursingEquipmentData.items.size}",
                                    color = MedEmeraldDark,
                                    fontWeight = FontWeight.Bold
                                )
                                OutlinedButton(onClick = { answers.clear(); quizDone = false }, modifier = Modifier.height(48.dp)) {
                                    Text(if (isPs) "بیا" else "Retry")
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
private fun EquipmentCard(
    item: NursingEquipmentItem,
    isPs: Boolean,
    expanded: Boolean,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onToggle),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.name.get(isPs), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(item.definition.get(isPs), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Icon(if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, contentDescription = null)
            }
            EquipmentDiagramCanvas(item.diagramKey, item.name.get(isPs), isPs)
            if (expanded) {
                EquipField(if (isPs) "اصلي موخه" else "Main Purpose", item.mainPurpose.get(isPs))
                EquipField(if (isPs) "برخې" else "Components", item.components.get(isPs))
                EquipField(if (isPs) "څنګه کار کوي" else "How It Works", item.howItWorks.get(isPs))
                EquipField(if (isPs) "کلینیکي استعمال" else "Clinical Uses", item.clinicalUses.get(isPs))
                EquipField(if (isPs) "خوندیتوب" else "Safety Precautions", item.safetyPrecautions.get(isPs))
                EquipField(if (isPs) "پاکوالی او ساتنه" else "Cleaning & Maintenance", item.cleaningMaintenance.get(isPs))
                EquipField(if (isPs) "عامې تېروتنې" else "Common Mistakes", item.commonMistakes.get(isPs))
            }
        }
    }
}

@Composable
private fun EquipField(label: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text(body, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
internal fun VirtualSimulationsTab(
    isPs: Boolean,
    simAttempts: List<NursingSimAttemptEntity>,
    onSaveSimAttempt: (scenarioId: String, score: Int, total: Int, escalationCorrect: Boolean) -> Unit
) {
    var activeId by remember { mutableStateOf<String?>(null) }
    val active = ClinicalSimulationData.scenarios.find { it.id == activeId }

    if (active != null) {
        SimulationRunner(
            scenario = active,
            isPs = isPs,
            onBackToList = { activeId = null },
            onSaveAttempt = { s, t, escOk -> onSaveSimAttempt(active.id, s, t, escOk) }
        )
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("p11_sim_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SafetyBanner(
                text = if (isPs)
                    "دا ټول ۱۰ مجازی ناروغان فرضي تعلیمي قضیې دي — ریښتینی طبي تشخیص نه دی."
                else
                    "All 10 virtual patients are explicitly FICTIONAL educational scenarios — never real diagnoses or prescribing advice."
            )
        }
        items(ClinicalSimulationData.scenarios, key = { it.id }) { sc ->
            val attempts = simAttempts.count { it.scenarioId == sc.id }
            Card(
                modifier = Modifier.fillMaxWidth().clickable { activeId = sc.id }.testTag("p11_sim_${sc.id}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(sc.conditionTag.get(isPs), style = MaterialTheme.typography.labelSmall, color = MedCrimson, fontWeight = FontWeight.Bold)
                        if (attempts > 0) {
                            Text(if (isPs) "$attempts تمرینونه" else "$attempts run(s)", style = MaterialTheme.typography.labelSmall, color = MedEmeraldDark, fontWeight = FontWeight.Bold)
                        }
                    }
                    Text(sc.patientProfile.get(isPs), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(sc.chiefComplaint.get(isPs), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun SimulationRunner(
    scenario: VirtualPatientScenario,
    isPs: Boolean,
    onBackToList: () -> Unit,
    onSaveAttempt: (score: Int, total: Int, escalationCorrect: Boolean) -> Unit
) {
    val selected = remember(scenario.id) { mutableStateMapOf<Int, Int>() }
    var submitted by remember(scenario.id) { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            OutlinedButton(onClick = onBackToList, modifier = Modifier.height(48.dp)) {
                Text(if (isPs) "← ټولې قضیې" else "← Back to All Cases")
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MedCrimson.copy(alpha = 0.4f))
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        if (isPs) "فرضي تعلیمي قضیه • ${scenario.conditionTag.ps}" else "FICTIONAL CASE • ${scenario.conditionTag.en}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MedCrimson,
                        fontWeight = FontWeight.Bold
                    )
                    EquipField(if (isPs) "ناروغ" else "Profile", scenario.patientProfile.get(isPs))
                    EquipField(if (isPs) "اصلي شکایت" else "Chief Complaint", scenario.chiefComplaint.get(isPs))
                    EquipField(if (isPs) "تاریخچه" else "History", scenario.patientHistory.get(isPs))
                    EquipField(if (isPs) "حیاتي نښې" else "Vital Signs", scenario.vitalSigns.get(isPs))
                    EquipField(if (isPs) "علایم" else "Symptoms", scenario.symptoms.get(isPs))
                    EquipField(if (isPs) "معاینه" else "Assessment Findings", scenario.assessmentFindings.get(isPs))
                    EquipField(if (isPs) "لابراتوار" else "Relevant Labs", scenario.relevantLabs.get(isPs))
                }
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    scenario.questions.forEachIndexed { qi, q ->
                        Text("${qi + 1}. ${q.question.get(isPs)}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        q.options.forEachIndexed { oi, opt ->
                            val chosen = selected[qi] == oi
                            Row(
                                modifier = Modifier.fillMaxWidth().height(48.dp).clickable(enabled = !submitted) { selected[qi] = oi },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(selected = chosen, onClick = if (!submitted) ({ selected[qi] = oi }) else null, modifier = Modifier.size(48.dp))
                                Text(
                                    opt.get(isPs),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = when {
                                        !submitted -> MaterialTheme.colorScheme.onSurface
                                        oi == q.correctIndex -> MedEmeraldDark
                                        chosen -> MedCrimson
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                        if (submitted) {
                            Text(q.explanation.get(isPs), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    if (!submitted) {
                        Button(
                            onClick = {
                                val score = scenario.questions.indices.count { selected[it] == scenario.questions[it].correctIndex }
                                val escIdx = scenario.escalationQuestionIndex.coerceIn(0, scenario.questions.lastIndex)
                                val escOk = selected[escIdx] == scenario.questions[escIdx].correctIndex
                                submitted = true
                                onSaveAttempt(score, scenario.questions.size, escOk)
                            },
                            enabled = selected.size == scenario.questions.size,
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) { Text(if (isPs) "پرېکړه تایید کړئ" else "Submit Decision") }
                    } else {
                        EquipField(if (isPs) "نرسنګ لومړیتوبونه" else "Nursing Priorities", scenario.nursingPriorities.get(isPs))
                        EquipField(if (isPs) "د ناروغ خوندیتوب" else "Patient Safety", scenario.patientSafety.get(isPs))
                        EquipField(if (isPs) "عاجل راپور ورکول" else "Appropriate Escalation", scenario.appropriateEscalation.get(isPs))
                        EquipField(if (isPs) "ثبت" else "Documentation", scenario.documentation.get(isPs))
                        EquipField(if (isPs) "سرچینه" else "Reference", scenario.referenceSource)
                    }
                }
            }
        }
    }
}

@Composable
internal fun PracticalExamsTab(
    isPs: Boolean,
    checklistRows: List<NursingChecklistProgressEntity>,
    onSaveExamAttempt: (examType: String, moduleCode: String, score: Int, total: Int) -> Unit
) {
    val allQuestions = remember {
        PracticalSkillsRegistry.allSkills.flatMap { sk -> sk.quizQuestions.take(1).map { sk.module.name to it } }.take(15)
    }
    var started by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }
    var currentIdx by remember { mutableIntStateOf(0) }
    val picks = remember { mutableStateMapOf<Int, Int>() }
    val doneChecklist = checklistRows.count { it.completed }
    val totalChecklist = PracticalSkillsRegistry.totalChecklistSteps()

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("p11_exams_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        if (isPs) "د OSCE چمتووالی" else "OSCE Practical Readiness",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (isPs) "چک شوي عملي ګامونه: $doneChecklist / $totalChecklist (${if (totalChecklist > 0) doneChecklist * 100 / totalChecklist else 0}%)"
                        else "Checked practical steps across 45 skills: $doneChecklist / $totalChecklist (${if (totalChecklist > 0) doneChecklist * 100 / totalChecklist else 0}%)",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        if (isPs) "د ۱۵ ماډلونو ګډه عملي ازموینه (${allQuestions.size} پوښتنې)"
                        else "15-Module Combined Practical Exam (${allQuestions.size} Qs)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    if (!started) {
                        Button(
                            onClick = { started = true; submitted = false; picks.clear(); currentIdx = 0 },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) { Text(if (isPs) "ازموینه پیل کړئ" else "Start Exam") }
                    } else if (!submitted) {
                        val (_, q) = allQuestions[currentIdx]
                        Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                            Text(
                                "${currentIdx + 1} / ${allQuestions.size}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(q.question.get(isPs), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        q.options.forEachIndexed { oi, opt ->
                            val chosen = picks[currentIdx] == oi
                            Row(
                                modifier = Modifier.fillMaxWidth().height(48.dp).clickable { picks[currentIdx] = oi },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(selected = chosen, onClick = { picks[currentIdx] = oi }, modifier = Modifier.size(48.dp))
                                Text(opt.get(isPs), style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { if (currentIdx > 0) currentIdx-- },
                                enabled = currentIdx > 0,
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) { Text(if (isPs) "مخکې" else "Prev") }
                            if (currentIdx < allQuestions.lastIndex) {
                                Button(
                                    onClick = { currentIdx++ },
                                    modifier = Modifier.weight(1f).height(48.dp)
                                ) { Text(if (isPs) "بل" else "Next") }
                            } else {
                                Button(
                                    onClick = {
                                        val score = allQuestions.indices.count { picks[it] == allQuestions[it].second.correctIndex }
                                        submitted = true
                                        onSaveExamAttempt("MODULE_EXAM", "ALL_15_MODULES", score, allQuestions.size)
                                    },
                                    modifier = Modifier.weight(1f).height(48.dp)
                                ) { Text(if (isPs) "سپارل" else "Finish") }
                            }
                        }
                    } else {
                        val score = allQuestions.indices.count { picks[it] == allQuestions[it].second.correctIndex }
                        Text(
                            if (isPs) "پایله: $score / ${allQuestions.size} (په ډېټابیس کې خوندي شوه)"
                            else "Result: $score / ${allQuestions.size} (Saved Offline)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MedEmeraldDark
                        )
                        Button(
                            onClick = { started = false; submitted = false; picks.clear(); currentIdx = 0 },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) { Text(if (isPs) "بیا هڅه" else "Retake Exam") }
                    }
                }
            }
        }
    }
}
