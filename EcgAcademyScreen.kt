package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.content.EcgAcademyData
import com.example.data.content.EcgCalculator
import com.example.data.model.EcgAcademyRhythmId
import com.example.data.model.EcgRhythmLesson
import com.example.ui.components.EcgAcademyCanvas
import com.example.ui.components.EcgPermanentDisclaimerBanner
import kotlin.math.abs
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcgAcademyScreen(
    isPashto: Boolean,
    initialRhythmName: String?,
    bookmarkedIds: Set<String>,
    completedIds: Set<String>,
    onToggleBookmark: (String, String, String) -> Unit,
    onMarkCompleted: (String, String, Boolean) -> Unit,
    onSaveEcgAttempt: (exerciseId: String, rhythmId: String, correct: Boolean) -> Unit,
    onBack: () -> Unit
) {
    val tabs = listOf(
        if (isPashto) "بنسټونه" else "Fundamentals",
        if (isPashto) "څپې" else "Waveforms",
        if (isPashto) "کاغذ او حساب" else "Paper & Calc",
        if (isPashto) "ریتمونه (۱۶)" else "Rhythms (16)",
        if (isPashto) "سیمولېټر" else "Simulator"
    )
    var selectedTab by remember { mutableIntStateOf(if (initialRhythmName != null) 3 else 0) }
    var selectedRhythm by remember(initialRhythmName) {
        val match = initialRhythmName?.let { name ->
            EcgAcademyData.rhythms.firstOrNull { it.id.name == name }
        }
        mutableStateOf(match ?: EcgAcademyData.rhythms.first())
    }
    var simHr by remember(selectedRhythm.id) { mutableIntStateOf(selectedRhythm.defaultHrBpm) }
    var isPlaying by remember { mutableStateOf(true) }
    var showLabels by remember { mutableStateOf(true) }
    var showCalPulse by remember { mutableStateOf(true) }
    var showCaliper by remember { mutableStateOf(false) }
    var caliperStart by remember { mutableFloatStateOf(20f) }
    var caliperEnd by remember { mutableFloatStateOf(40f) }

    val exerciseAnswers = remember { mutableStateMapOf<String, Int>() }
    val rhythmQuizAnswers = remember { mutableStateMapOf<String, Int>() }

    // Interactive paper calculator state
    var calcLargeBoxes by remember { mutableFloatStateOf(4f) }
    var calcQtMs by remember { mutableFloatStateOf(400f) }
    var calcRrMs by remember { mutableFloatStateOf(800f) }

    LaunchedEffect(initialRhythmName) {
        initialRhythmName?.let { name ->
            EcgAcademyData.rhythms.firstOrNull { it.id.name == name }?.let {
                selectedRhythm = it
                selectedTab = 3
            }
        }
    }

    val bmKey = "ECG_RHYTHM:${selectedRhythm.id.name}"
    val isBookmarked = bmKey in bookmarkedIds

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isPashto) "د ECG اکاډمي او سیمولېټر" else "ECG Academy & Simulator",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isPashto) "۱۶ ریتمونه · تعلیمي کیلیپر" else "16 Rhythms · Interactive Caliper",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("ecg_academy_back")) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = if (isPashto) "شاته" else "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            onToggleBookmark(
                                selectedRhythm.id.name,
                                selectedRhythm.title.en,
                                selectedRhythm.title.ps
                            )
                        },
                        modifier = Modifier.testTag("ecg_academy_bookmark")
                    ) {
                        Icon(
                            if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = if (isPashto) "نښه کول" else "Bookmark"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Permanent disclaimer always visible on every ECG Academy tab
            EcgPermanentDisclaimerBanner(
                isPashto = isPashto,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )

            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                tabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(label, maxLines = 1) },
                        modifier = Modifier.testTag("ecg_tab_$idx")
                    )
                }
            }

            when (selectedTab) {
                0 -> FundamentalsTab(isPashto)
                1 -> WaveformsTab(isPashto)
                2 -> PaperAndCalcTab(
                    isPashto = isPashto,
                    calcLargeBoxes = calcLargeBoxes,
                    onLargeBoxesChange = { calcLargeBoxes = it },
                    calcQtMs = calcQtMs,
                    onQtChange = { calcQtMs = it },
                    calcRrMs = calcRrMs,
                    onRrChange = { calcRrMs = it },
                    exerciseAnswers = exerciseAnswers,
                    onAnswerExercise = { exId, optIdx, correct ->
                        exerciseAnswers[exId] = optIdx
                        onSaveEcgAttempt(exId, "PAPER_CALC", correct)
                    }
                )
                3 -> RhythmsTab(
                    isPashto = isPashto,
                    selectedRhythm = selectedRhythm,
                    completedIds = completedIds,
                    quizAnswers = rhythmQuizAnswers,
                    onSelectRhythm = { selectedRhythm = it },
                    onMarkCompleted = { done ->
                        onMarkCompleted(selectedRhythm.id.name, selectedRhythm.title.en, done)
                    },
                    onAnswerRhythmQuiz = { rId, optIdx, correct ->
                        rhythmQuizAnswers[rId] = optIdx
                        onSaveEcgAttempt("rhythm_$rId", rId, correct)
                    },
                    onOpenInSimulator = { selectedTab = 4 }
                )
                4 -> SimulatorTab(
                    isPashto = isPashto,
                    selectedRhythm = selectedRhythm,
                    onSelectRhythm = { selectedRhythm = it },
                    simHr = simHr,
                    onSimHrChange = { simHr = it },
                    isPlaying = isPlaying,
                    onTogglePlay = { isPlaying = !isPlaying },
                    showLabels = showLabels,
                    onToggleLabels = { showLabels = it },
                    showCalPulse = showCalPulse,
                    onToggleCalPulse = { showCalPulse = it },
                    showCaliper = showCaliper,
                    onToggleCaliper = { showCaliper = it },
                    caliperStart = caliperStart,
                    onCaliperStartChange = { caliperStart = it },
                    caliperEnd = caliperEnd,
                    onCaliperEndChange = { caliperEnd = it }
                )
            }
        }
    }
}

@Composable
private fun FundamentalsTab(isPashto: Boolean) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (isPashto) "ډیپولرایزیشن او ریپولرایزیشن" else "Depolarization & Repolarization",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = EcgAcademyData.depolarizationSummary.get(isPashto),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
        items(EcgAcademyData.conductionSteps) { step ->
            Card(shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${step.order}. ${step.title.get(isPashto)}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = step.intrinsicRate,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(step.role.get(isPashto), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun WaveformsTab(isPashto: Boolean) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            EcgAcademyCanvas(
                rhythmId = EcgAcademyRhythmId.NORMAL_SINUS,
                heartRateBpm = 70,
                isPlaying = false,
                showWaveLabels = true,
                showCalibrationPulse = true,
                showCaliper = false,
                caliperStartBox = 0f,
                caliperEndBox = 0f
            )
        }
        items(EcgAcademyData.waveforms) { wf ->
            Card(shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "${wf.code} · ${wf.title.get(isPashto)}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(wf.definition.get(isPashto), style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = (if (isPashto) "فزیولوژي: " else "Meaning: ") + wf.physiologicalMeaning.get(isPashto),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = (if (isPashto) "عادي اندازه: " else "Normal Ref: ") + wf.normalReference.get(isPashto),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1B5E20)
                    )
                    Text(
                        text = (if (isPashto) "غیر عادي بڼې: " else "Abnormalities: ") + wf.commonAbnormalities.get(isPashto),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFB71C1C)
                    )
                    Text(
                        text = "ℹ " + wf.contextNote.get(isPashto),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun PaperAndCalcTab(
    isPashto: Boolean,
    calcLargeBoxes: Float,
    onLargeBoxesChange: (Float) -> Unit,
    calcQtMs: Float,
    onQtChange: (Float) -> Unit,
    calcRrMs: Float,
    onRrChange: (Float) -> Unit,
    exerciseAnswers: Map<String, Int>,
    onAnswerExercise: (String, Int, Boolean) -> Unit
) {
    val computedHr = EcgCalculator.hrFromLargeBoxes(calcLargeBoxes.toDouble())
    val computedQtc = EcgCalculator.bazettQtcMs(calcQtMs.toDouble(), calcRrMs.toDouble())
    val rateLabel = EcgCalculator.classifyRate(computedHr).get(isPashto)

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Interactive Calculator Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isPashto) "د ECG چټک محاسبه کوونکی" else "Interactive ECG Calculator",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${if (isPashto) "لویې خانې" else "Large boxes between R peaks"}: ${"%.1f".format(calcLargeBoxes)} → $computedHr bpm ($rateLabel)",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Slider(
                        value = calcLargeBoxes,
                        onValueChange = onLargeBoxesChange,
                        valueRange = 1.5f..8f
                    )
                    Text(
                        text = "QT = ${calcQtMs.roundToInt()} ms · RR = ${calcRrMs.roundToInt()} ms → Bazett QTc = $computedQtc ms",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Slider(value = calcQtMs, onValueChange = onQtChange, valueRange = 280f..540f)
                    Slider(value = calcRrMs, onValueChange = onRrChange, valueRange = 450f..1300f)
                }
            }
        }

        items(EcgAcademyData.paperConcepts) { concept ->
            Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "${concept.title.get(isPashto)} — ${concept.value}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(concept.explanation.get(isPashto), style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        item {
            Text(
                text = if (isPashto) "۸ عملي حسابي تمرینونه" else "8 Interactive Practice Exercises",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(EcgAcademyData.practiceExercises) { ex ->
            val mcq = com.example.data.model.ModuleMcq(ex.id, ex.prompt, ex.options, ex.correctIndex, ex.explanation)
            ModuleMcqCard(
                mcq = mcq,
                selectedOption = exerciseAnswers[ex.id],
                onSelectOption = { idx -> onAnswerExercise(ex.id, idx, idx == ex.correctIndex) },
                isPashto = isPashto
            )
        }
    }
}

@Composable
private fun RhythmsTab(
    isPashto: Boolean,
    selectedRhythm: EcgRhythmLesson,
    completedIds: Set<String>,
    quizAnswers: Map<String, Int>,
    onSelectRhythm: (EcgRhythmLesson) -> Unit,
    onMarkCompleted: (Boolean) -> Unit,
    onAnswerRhythmQuiz: (String, Int, Boolean) -> Unit,
    onOpenInSimulator: () -> Unit
) {
    val isDone = "ECG_RHYTHM:${selectedRhythm.id.name}" in completedIds
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                EcgAcademyData.rhythms.forEach { rhythm ->
                    FilterChip(
                        selected = rhythm.id == selectedRhythm.id,
                        onClick = { onSelectRhythm(rhythm) },
                        label = { Text(rhythm.title.get(isPashto), maxLines = 1) },
                        leadingIcon = if ("ECG_RHYTHM:${rhythm.id.name}" in completedIds) {
                            {
                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = Color(0xFF2E7D32)
                                )
                            }
                        } else null,
                        modifier = Modifier.testTag("ecg_rhythm_chip_${rhythm.id.name}")
                    )
                }
            }
        }

        item {
            EcgAcademyCanvas(
                rhythmId = selectedRhythm.id,
                heartRateBpm = selectedRhythm.defaultHrBpm,
                isPlaying = true,
                showWaveLabels = true,
                showCalibrationPulse = true,
                showCaliper = false,
                caliperStartBox = 0f,
                caliperEndBox = 0f
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                border = if (selectedRhythm.isLifeThreatening) BorderStroke(2.dp, Color(0xFFD32F2F)) else null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        color = if (selectedRhythm.isLifeThreatening) Color(0xFFFFEBEE) else MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = selectedRhythm.urgency.get(isPashto),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedRhythm.isLifeThreatening) Color(0xFFB71C1C) else MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "${selectedRhythm.title.en} / ${selectedRhythm.title.ps}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text("Rate: ${selectedRhythm.rateRange} · PR: ${selectedRhythm.prIntervalText} · QRS: ${selectedRhythm.qrsDurationText}", style = MaterialTheme.typography.labelMedium)
                    Text(selectedRhythm.characteristics.get(isPashto), style = MaterialTheme.typography.bodyMedium)
                    Text(
                        text = (if (isPashto) "برقي مفهوم: " else "Electrical Concept: ") + selectedRhythm.electricalConcept.get(isPashto),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = (if (isPashto) "کلینیکي ارزښت: " else "Significance: ") + selectedRhythm.clinicalSignificance.get(isPashto),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = (if (isPashto) "د نرسنګ عمل: " else "Nursing Action: ") + selectedRhythm.nursingAction.get(isPashto),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                        OutlinedButton(onClick = { onMarkCompleted(!isDone) }) {
                            Text(if (isDone) (if (isPashto) "بشپړ" else "Done") else (if (isPashto) "بشپړ کړئ" else "Mark Complete"))
                        }
                        OutlinedButton(onClick = onOpenInSimulator) {
                            Text(if (isPashto) "سیمولېټر کې وګورئ" else "Open Simulator")
                        }
                    }
                }
            }
        }

        item {
            ModuleMcqCard(
                mcq = selectedRhythm.quiz,
                selectedOption = quizAnswers[selectedRhythm.id.name],
                onSelectOption = { idx ->
                    onAnswerRhythmQuiz(
                        selectedRhythm.id.name,
                        idx,
                        idx == selectedRhythm.quiz.correctIndex
                    )
                },
                isPashto = isPashto
            )
        }
    }
}

@Composable
private fun SimulatorTab(
    isPashto: Boolean,
    selectedRhythm: EcgRhythmLesson,
    onSelectRhythm: (EcgRhythmLesson) -> Unit,
    simHr: Int,
    onSimHrChange: (Int) -> Unit,
    isPlaying: Boolean,
    onTogglePlay: () -> Unit,
    showLabels: Boolean,
    onToggleLabels: (Boolean) -> Unit,
    showCalPulse: Boolean,
    onToggleCalPulse: (Boolean) -> Unit,
    showCaliper: Boolean,
    onToggleCaliper: (Boolean) -> Unit,
    caliperStart: Float,
    onCaliperStartChange: (Float) -> Unit,
    caliperEnd: Float,
    onCaliperEndChange: (Float) -> Unit
) {
    val calBoxes = abs(caliperEnd - caliperStart)
    val calMs = EcgCalculator.durationMsFromSmallBoxes(calBoxes.toDouble()).roundToInt()
    val impliedHr = EcgCalculator.hrFromSmallBoxes(calBoxes.toDouble())

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                EcgAcademyData.rhythms.forEach { rhythm ->
                    FilterChip(
                        selected = rhythm.id == selectedRhythm.id,
                        onClick = { onSelectRhythm(rhythm) },
                        label = { Text(rhythm.title.get(isPashto), maxLines = 1) }
                    )
                }
            }
        }

        item {
            EcgAcademyCanvas(
                rhythmId = selectedRhythm.id,
                heartRateBpm = simHr,
                isPlaying = isPlaying,
                showWaveLabels = showLabels,
                showCalibrationPulse = showCalPulse,
                showCaliper = showCaliper,
                caliperStartBox = caliperStart,
                caliperEndBox = caliperEnd
            )
        }

        item {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${selectedRhythm.title.get(isPashto)} · ${if (selectedRhythm.hrAdjustable) "$simHr bpm" else "No HR"}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedButton(
                            onClick = onTogglePlay,
                            modifier = Modifier.testTag("ecg_sim_play_pause")
                        ) {
                            Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isPlaying) (if (isPashto) "درول" else "Pause") else (if (isPashto) "پیل" else "Resume"))
                        }
                    }

                    if (selectedRhythm.hrAdjustable) {
                        Text(
                            text = if (isPashto) "د ضربان سرعت تنظیم: $simHr bpm" else "Adjust Heart Rate: $simHr bpm",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Slider(
                            value = simHr.toFloat(),
                            onValueChange = { onSimHrChange(it.roundToInt()) },
                            valueRange = selectedRhythm.minSimHr.toFloat()..selectedRhythm.maxSimHr.toFloat()
                        )
                    }

                    ToggleRow(if (isPashto) "د P / QRS / T نومونه" else "Show P / QRS / T Labels", showLabels, onToggleLabels)
                    ToggleRow(if (isPashto) "معیاري کالیبریشن پلس (1 mV)" else "Show Calibration Pulse (1 mV)", showCalPulse, onToggleCalPulse)
                    ToggleRow(if (isPashto) "کیلیپر اندازه کوونکی" else "Caliper Measurement Mode", showCaliper, onToggleCaliper)

                    if (showCaliper) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Straighten, null, Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "${"%.1f".format(calBoxes)} small boxes · $calMs ms · Implied HR: $impliedHr bpm",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Slider(value = caliperStart, onValueChange = onCaliperStartChange, valueRange = 10f..115f)
                        Slider(value = caliperEnd, onValueChange = onCaliperEndChange, valueRange = 10f..115f)
                    }
                }
            }
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
