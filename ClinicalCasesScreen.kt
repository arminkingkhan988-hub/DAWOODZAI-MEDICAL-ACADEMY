package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.ClinicalCaseScorer
import com.example.data.content.ClinicalCasesData
import com.example.data.model.BiText
import com.example.data.model.ClinicalCaseCategory
import com.example.data.model.ClinicalCaseStudy
import com.example.data.model.ModuleMcq

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClinicalCasesScreen(
    isPashto: Boolean,
    initialCaseId: String?,
    bookmarkedIds: Set<String>,
    completedIds: Set<String>,
    onToggleBookmark: (String, String, String) -> Unit,
    onMarkCompleted: (String, String, Boolean) -> Unit,
    onSaveCaseAttempt: (caseId: String, category: String, score: Int, total: Int, escalationCorrect: Boolean) -> Unit,
    onBack: () -> Unit
) {
    var activeCase by remember(initialCaseId) {
        mutableStateOf(initialCaseId?.let { id -> ClinicalCasesData.allCases.firstOrNull { it.id == id } })
    }
    var selectedCategory by remember { mutableStateOf(ClinicalCaseCategory.ALL) }
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(initialCaseId) {
        if (initialCaseId != null) {
            activeCase = ClinicalCasesData.allCases.firstOrNull { it.id == initialCaseId }
        }
    }

    val currentCase = activeCase
    if (currentCase != null) {
        ClinicalCaseDetailView(
            caseStudy = currentCase,
            isPashto = isPashto,
            isBookmarked = "CLINICAL_CASE:${currentCase.id}" in bookmarkedIds,
            isCompleted = "CLINICAL_CASE:${currentCase.id}" in completedIds,
            onToggleBookmark = {
                onToggleBookmark(currentCase.id, currentCase.title.en, currentCase.title.ps)
            },
            onMarkCompleted = { done ->
                onMarkCompleted(currentCase.id, currentCase.title.en, done)
            },
            onSaveCaseAttempt = { score, total, escOk ->
                onSaveCaseAttempt(currentCase.id, currentCase.category.name, score, total, escOk)
            },
            onBack = { activeCase = null }
        )
        return
    }

    val filtered = remember(selectedCategory, searchQuery) {
        ClinicalCasesData.search(searchQuery, selectedCategory)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isPashto) "کلینیکي قضیې (۶۰)" else "Clinical Case Studies (60)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isPashto) "۱۲ برخې · ۳۰۰ دوه ژبې پوښتنې" else "12 Categories · 300 Bilingual Questions",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("clinical_cases_back")) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = if (isPashto) "شاته" else "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Fictional educational disclaimer
            item {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSecondaryContainer)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (isPashto)
                                "ټولې قضیې فرضي تعلیمي سناریوګانې دي — د رښتیني ناروغ شخصي معلومات نشته."
                            else
                                "All cases are 100% fictional educational scenarios — no real patient data.",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Search bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(if (isPashto) "د قضیې نوم ولټوئ..." else "Search 60 clinical cases...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("clinical_case_search")
                )
            }

            // 12 Category chips + All
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ClinicalCaseCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = cat == selectedCategory,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.label.get(isPashto), maxLines = 1) },
                            modifier = Modifier.testTag("case_cat_${cat.name}")
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { item ->
                val done = "CLINICAL_CASE:${item.id}" in completedIds
                Card(
                    onClick = { activeCase = item },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("case_card_${item.id}")
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = if (item.isUrgentEscalation) Color(0xFFFFEBEE) else MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "#${item.caseNumber} · ${item.category.label.get(isPashto)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (item.isUrgentEscalation) Color(0xFFB71C1C) else MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            if (done) {
                                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                            }
                        }
                        Text(
                            text = item.title.get(isPashto),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = item.presentingComplaint.get(isPashto),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${ClinicalCaseScorer.countAbnormalVitals(item)} abnormal vitals · ${item.questions.size} quiz questions",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun ClinicalCaseDetailView(
    caseStudy: ClinicalCaseStudy,
    isPashto: Boolean,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    onToggleBookmark: () -> Unit,
    onMarkCompleted: (Boolean) -> Unit,
    onSaveCaseAttempt: (score: Int, total: Int, escalationCorrect: Boolean) -> Unit,
    onBack: () -> Unit
) {
    androidx.activity.compose.BackHandler(onBack = onBack)

    var selectedWarningIdx by remember(caseStudy.id) { mutableStateOf<Int?>(null) }
    var selectedEscalate by remember(caseStudy.id) { mutableStateOf<Boolean?>(null) }
    var decisionEvaluated by remember(caseStudy.id) { mutableStateOf(false) }

    val quizAnswers = remember(caseStudy.id) { mutableStateMapOf<String, Int>() }
    var quizSaved by remember(caseStudy.id) { mutableStateOf(false) }

    val isDecisionCorrect = if (decisionEvaluated && selectedWarningIdx != null && selectedEscalate != null) {
        ClinicalCaseScorer.evaluateDecision(caseStudy, selectedWarningIdx!!, selectedEscalate!!)
    } else false

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "#${caseStudy.caseNumber} · ${caseStudy.category.label.get(isPashto)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("case_detail_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = if (isPashto) "شاته" else "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleBookmark, modifier = Modifier.testTag("case_detail_bookmark")) {
                        Icon(
                            if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = if (isPashto) "نښه کول" else "Bookmark"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Title & urgency header
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (caseStudy.isUrgentEscalation) Color(0xFFFFEBEE) else MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = if (caseStudy.isUrgentEscalation) {
                                if (isPashto) "⚠ بیړنی تعلیمي حالت — عاجله خبرتیا مهمه ده" else "⚠ Urgent Escalation Educational Case"
                            } else {
                                if (isPashto) "تعلیمي کلینیکي ارزونه" else "Educational Clinical Assessment Case"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (caseStudy.isUrgentEscalation) Color(0xFFB71C1C) else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "${caseStudy.title.en} — ${caseStudy.title.ps}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        OutlinedButton(onClick = { onMarkCompleted(!isCompleted) }) {
                            Text(
                                if (isCompleted) (if (isPashto) "بشپړ شوی" else "Completed")
                                else (if (isPashto) "بشپړ نښه کړئ" else "Mark Case Complete")
                            )
                        }
                    }
                }
            }

            // Vitals Chips (5)
            item {
                Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = if (isPashto) "۵. حیاتي نښې (Vital Signs)" else "5. Vital Signs",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            caseStudy.vitals.forEach { v ->
                                Surface(
                                    color = if (v.isAbnormal) Color(0xFFFFEBEE) else Color(0xFFE8F5E9),
                                    border = BorderStroke(1.dp, if (v.isAbnormal) Color(0xFFD32F2F) else Color(0xFF2E7D32)),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "${v.label}: ${v.value}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (v.isAbnormal) Color(0xFFB71C1C) else Color(0xFF1B5E20),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // All 19 structured clinical sections
            item {
                val sections: List<Pair<BiText, String>> = listOf(
                    BiText("1. Fictional Patient Profile", "۱. د فرضي ناروغ پېژندنه") to caseStudy.patientProfile.get(isPashto),
                    BiText("2. Presenting Complaint", "۲. اصلي شکایت") to caseStudy.presentingComplaint.get(isPashto),
                    BiText("3. History of Present Illness", "۳. د اوسنۍ ناروغۍ تاریخچه") to caseStudy.historyPresentIllness.get(isPashto),
                    BiText("4. Relevant Medical History", "۴. پخوانۍ طبي تاریخچه") to caseStudy.medicalHistory.get(isPashto),
                    BiText("6. Physical Exam Findings", "۶. فزیکي معاینه") to caseStudy.physicalExam.get(isPashto),
                    BiText("8. Diagnostic Investigations", "۸. تشخیصي معاینات") to caseStudy.diagnostics.get(isPashto),
                    BiText("9. Differential Diagnoses", "۹. توپیري تشخیصونه") to caseStudy.differentials.get(isPashto),
                    BiText("10. Most Likely Educational Diagnosis", "۱۰. احتمالي تعلیمي تشخیص") to caseStudy.educationalDiagnosis.get(isPashto),
                    BiText("11. Nursing Assessment", "۱۱. د نرسنګ ارزونه") to caseStudy.nursingAssessment.get(isPashto),
                    BiText("12. Nursing Priorities", "۱۲. د نرسنګ لومړیتوبونه") to caseStudy.nursingPriorities.get(isPashto),
                    BiText("13. Nursing Interventions", "۱۳. د نرسنګ اقدامات") to caseStudy.nursingInterventions.get(isPashto),
                    BiText("14. Monitoring Requirements", "۱۴. د څارنې اړتیاوې") to caseStudy.monitoring.get(isPashto),
                    BiText("15. Potential Complications", "۱۵. احتمالي اختلاطات") to caseStudy.complications.get(isPashto),
                    BiText("16. Patient Education", "۱۶. د ناروغ روزنه") to caseStudy.patientEducation.get(isPashto),
                    BiText("17. Expected Outcomes", "۱۷. تمه شوې پایلې") to caseStudy.expectedOutcomes.get(isPashto),
                    BiText("18. Clinical Reasoning Explanation", "۱۸. د کلینیکي منطق تشریح") to caseStudy.answerExplanation.get(isPashto)
                )
                Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        sections.forEach { (heading, text) ->
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(heading.get(isPashto), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                Text(text, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        // Section 7 — Labs
                        Text(
                            text = if (isPashto) "۷. لابراتواري پایلې" else "7. Laboratory Results",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        caseStudy.labs.forEach { lab ->
                            Surface(
                                color = if (lab.isAbnormal) Color(0xFFFFF3E0) else MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "${lab.test}: ${lab.value}  (Ref: ${lab.reference})",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (lab.isAbnormal) FontWeight.Bold else FontWeight.Normal,
                                    color = if (lab.isAbnormal) Color(0xFFBF360C) else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Interactive Clinical Decision-Making Simulator
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("clinical_decision_simulator")
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (isPashto) "متقابل کلینیکي پرېکړې سیمولېټر" else "Interactive Clinical Decision Simulator",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        Text(
                            text = if (isPashto) "کومه نښه تر ټولو عاجل خبرداری دی؟" else "Step 1: Which finding is the MOST urgent warning sign?",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        caseStudy.warningSignsOptions.forEachIndexed { idx, opt ->
                            Surface(
                                onClick = { selectedWarningIdx = idx; decisionEvaluated = false },
                                color = if (selectedWarningIdx == idx) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(opt.get(isPashto), modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Text(
                            text = if (isPashto) "آیا دا قضیه سمدلاسه عاجلې خبرتیا ته اړتیا لري؟" else "Step 2: Does this require IMMEDIATE medical escalation?",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = selectedEscalate == true,
                                onClick = { selectedEscalate = true; decisionEvaluated = false },
                                label = { Text(if (isPashto) "هو — سمدلاسه خبر" else "Yes — Escalate Now") }
                            )
                            FilterChip(
                                selected = selectedEscalate == false,
                                onClick = { selectedEscalate = false; decisionEvaluated = false },
                                label = { Text(if (isPashto) "عادي څارنه" else "Routine Monitoring") }
                            )
                        }
                        Button(
                            onClick = { decisionEvaluated = true },
                            enabled = selectedWarningIdx != null && selectedEscalate != null,
                            modifier = Modifier.testTag("evaluate_decision_btn")
                        ) {
                            Text(if (isPashto) "پرېکړه وڅېړئ" else "Evaluate My Decision")
                        }
                        if (decisionEvaluated) {
                            Surface(
                                color = if (isDecisionCorrect) Color(0xFFDFF3E4) else Color(0xFFFFEBEE),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = if (isDecisionCorrect) {
                                        if (isPashto) "✓ سمه پرېکړه! تاسو مهم خبرداری او مناسب عاجلتوب سم وپېژندل."
                                        else "✓ Correct clinical judgment! You identified the warning sign and proper escalation level."
                                    } else {
                                        if (isPashto) "ℹ بیا فکر وکړئ: " + caseStudy.answerExplanation.ps
                                        else "ℹ Review reasoning: " + caseStudy.answerExplanation.en
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF1E293B),
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }

            // 5 Interactive Quiz Questions
            item {
                Text(
                    text = if (isPashto) "د قضیې ۵ پوښتنې ازموینه" else "Case Knowledge Quiz (${caseStudy.questions.size} Questions)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            items(caseStudy.questions, key = { it.id }) { q ->
                val mcq = ModuleMcq(
                    id = q.id,
                    question = BiText("[${q.type.label.en}] ${q.prompt.en}", "[${q.type.label.ps}] ${q.prompt.ps}"),
                    options = q.options,
                    correctIndex = q.correctIndex,
                    explanation = q.explanation
                )
                ModuleMcqCard(
                    mcq = mcq,
                    selectedOption = quizAnswers[q.id],
                    onSelectOption = { idx -> quizAnswers[q.id] = idx; quizSaved = false },
                    isPashto = isPashto
                )
            }

            // Save score summary button
            item {
                val summary = ClinicalCaseScorer.scoreCaseQuiz(caseStudy, quizAnswers)
                Button(
                    onClick = {
                        val escOk = selectedWarningIdx == caseStudy.urgentWarningIndex &&
                            selectedEscalate == caseStudy.isUrgentEscalation
                        onSaveCaseAttempt(summary.score, summary.total, escOk)
                        onMarkCompleted(true)
                        quizSaved = true
                    },
                    enabled = quizAnswers.size == caseStudy.questions.size && !quizSaved,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_case_quiz_btn")
                ) {
                    Text(
                        if (quizSaved) {
                            if (isPashto) "✓ نمره ثبت شوه: ${summary.score}/${summary.total} (${summary.percent}%)"
                            else "✓ Saved Score: ${summary.score}/${summary.total} (${summary.percent}%)"
                        } else {
                            if (isPashto) "نتیجه ثبت کړئ (${quizAnswers.size}/${caseStudy.questions.size})"
                            else "Save Case Quiz Result (${quizAnswers.size}/${caseStudy.questions.size})"
                        }
                    )
                }
            }

            // Reference footer (section 19)
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "19. Reference: ${caseStudy.reference.title} — ${caseStudy.reference.organization} (Reviewed ${caseStudy.reference.reviewed})",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}
