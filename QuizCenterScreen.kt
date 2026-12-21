package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.ExamQuestionBank
import com.example.data.content.QuizAndEcgData
import com.example.data.db.QuizAttemptEntity
import com.example.data.model.QuizDifficulty
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.PillBadge
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedCrimsonSoft
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedEmeraldSoft
import kotlinx.coroutines.delay

private data class MissedAnswer(
    val question: QuizQuestion,
    val chosenIndex: Int
)

@Composable
fun QuizCenterScreen(
    lang: AppLanguage,
    attempts: List<QuizAttemptEntity>,
    initialMode: QuizType = QuizType.ALL,
    onBack: (() -> Unit)?,
    onToggleLang: () -> Unit,
    onSaveAttempt: (String, Int, Int) -> Unit,
    onOpenFlashcards: () -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var mode by remember(initialMode) { mutableStateOf(initialMode) }
    var difficulty by remember { mutableStateOf(QuizDifficulty.ALL) }
    var subject by remember { mutableStateOf("All Subjects") }
    var shuffleEnabled by remember { mutableStateOf(false) }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    var timedMode by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(0) }
    var reviewMissedOnly by remember { mutableStateOf(false) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    val missedList = remember { mutableStateListOf<MissedAnswer>() }

    val pool = remember(mode, difficulty, subject, shuffleEnabled, shuffleSeed, reviewMissedOnly, missedList.size) {
        val base = if (reviewMissedOnly && missedList.isNotEmpty()) {
            missedList.map { it.question }
        } else {
            QuizAndEcgData.questions.filter { q ->
                val matchesMode = mode == QuizType.ALL || q.type == mode
                val matchesDiff = difficulty == QuizDifficulty.ALL || q.difficulty == difficulty
                val matchesSubject = subject == "All Subjects" || q.topicTag.en.equals(subject, ignoreCase = true)
                matchesMode && matchesDiff && matchesSubject
            }.ifEmpty {
                QuizAndEcgData.questions.filter {
                    subject == "All Subjects" || it.topicTag.en.equals(subject, ignoreCase = true)
                }.ifEmpty { QuizAndEcgData.questions }
            }
        }
        if (shuffleEnabled && !reviewMissedOnly) base.shuffled(kotlin.random.Random(shuffleSeed)) else base
    }
    val currentQ = pool.getOrNull(currentIndex)

    fun buildAttemptLabel(): String {
        val sub = if (subject == "All Subjects") mode.label.en else subject
        return "$sub (${difficulty.label.en})"
    }

    fun restart(
        newMode: QuizType,
        newDiff: QuizDifficulty = difficulty,
        newSubject: String = subject,
        practiceMissed: Boolean = false
    ) {
        mode = newMode
        difficulty = newDiff
        subject = newSubject
        reviewMissedOnly = practiceMissed
        currentIndex = 0
        selectedOption = null
        score = 0
        finished = false
        shuffleSeed++
        if (timedMode) {
            val expectedSize = if (practiceMissed) missedList.size.coerceAtLeast(1) else {
                QuizAndEcgData.questions.count { q ->
                    (newMode == QuizType.ALL || q.type == newMode) &&
                        (newDiff == QuizDifficulty.ALL || q.difficulty == newDiff) &&
                        (newSubject == "All Subjects" || q.topicTag.en.equals(newSubject, ignoreCase = true))
                }.coerceAtLeast(1)
            }
            secondsLeft = expectedSize * 60
        } else {
            secondsLeft = 0
        }
        if (!practiceMissed) missedList.clear()
    }

    LaunchedEffect(timedMode, finished, pool.size, shuffleSeed) {
        if (timedMode && !finished && pool.isNotEmpty()) {
            if (secondsLeft <= 0) secondsLeft = pool.size * 60
            while (secondsLeft > 0 && !finished) {
                delay(1000L)
                secondsLeft--
            }
            if (secondsLeft == 0 && !finished) {
                onSaveAttempt(buildAttemptLabel(), score, pool.size)
                finished = true
            }
        }
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "د ازموینو مرکز" else "Quiz & Exam Center",
                subtitle = "${QuizAndEcgData.questions.size} ${if (isPs) "پوښتنې • ۷ مضامین" else "questions • 7 subjects"}",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                OutlinedButton(
                    onClick = onOpenFlashcards,
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(8.dp))
                    Text(if (isPs) "۲۰ فلش کارډونه خلاص کړئ" else "Practice 20 Bilingual Flashcards")
                }
            }

            // Timed Exam & Shuffle Toggles
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    FilterChip(
                        selected = timedMode,
                        onClick = {
                            timedMode = !timedMode
                            secondsLeft = if (timedMode) pool.size * 60 else 0
                        },
                        leadingIcon = { Icon(Icons.Filled.Timer, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        label = {
                            val label = if (timedMode && !finished) {
                                val m = secondsLeft / 60
                                val s = secondsLeft % 60
                                String.format(java.util.Locale.US, "%02d:%02d", m, s)
                            } else {
                                if (isPs) "وخت‌لرونکې ازموینه" else "Timed Exam"
                            }
                            Text(label)
                        },
                        modifier = Modifier.testTag("quiz_timed_chip")
                    )
                    FilterChip(
                        selected = shuffleEnabled,
                        onClick = {
                            shuffleEnabled = !shuffleEnabled
                            restart(mode, difficulty, subject, false)
                        },
                        leadingIcon = { Icon(Icons.Filled.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        label = { Text(if (isPs) "ګډوډول" else "Shuffle") },
                        modifier = Modifier.testTag("quiz_shuffle_chip")
                    )
                }
            }

            // 7 Subject Exam Filters
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(ExamQuestionBank.subjectOrder) { sub ->
                        FilterChip(
                            selected = subject == sub && !reviewMissedOnly,
                            onClick = { restart(QuizType.ALL, difficulty, sub, false) },
                            label = { Text(sub) }
                        )
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(QuizType.entries) { t ->
                        FilterChip(
                            selected = mode == t && subject == "All Subjects" && !reviewMissedOnly,
                            onClick = { restart(t, difficulty, "All Subjects", false) },
                            label = { Text(t.label.get(lang)) }
                        )
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(QuizDifficulty.entries) { d ->
                        FilterChip(
                            selected = difficulty == d && !reviewMissedOnly,
                            onClick = { restart(mode, d, subject, false) },
                            label = { Text(d.label.get(lang)) }
                        )
                    }
                }
            }

            if (finished) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp).fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MedEmeraldDark, modifier = Modifier.size(44.dp))
                            Text(if (isPs) "ازموینه بشپړه شوه!" else "Exam Complete!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            Text("$score / ${pool.size}", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { restart(mode, difficulty, subject, false) },
                                    modifier = Modifier.height(48.dp).testTag("quiz_restart_button")
                                ) {
                                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text(if (isPs) "بیا هڅه" else "Retake")
                                }
                                if (missedList.isNotEmpty()) {
                                    OutlinedButton(
                                        onClick = {
                                            val toRetry = missedList.toList()
                                            missedList.clear()
                                            missedList.addAll(toRetry)
                                            restart(mode, difficulty, subject, practiceMissed = true)
                                        },
                                        modifier = Modifier.height(48.dp).testTag("quiz_retry_missed_button")
                                    ) {
                                        Text(if (isPs) "ناسم بیا تمرین (${missedList.size})" else "Retry Missed (${missedList.size})")
                                    }
                                }
                            }
                        }
                    }
                }

                if (missedList.isNotEmpty()) {
                    item {
                        Text(
                            if (isPs) "د ناسمو ځوابونو بیاکتنه (${missedList.size})" else "Review Incorrect Answers (${missedList.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MedCrimson
                        )
                    }
                    items(missedList, key = { it.question.id }) { missed ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MedCrimson.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(missed.question.question.get(lang), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    "${if (isPs) "ستاسو ځواب:" else "Your answer:"} ${missed.question.options[missed.chosenIndex].get(lang)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MedCrimson
                                )
                                Text(
                                    "${if (isPs) "سم ځواب:" else "Correct answer:"} ${missed.question.options[missed.question.correctIndex].get(lang)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MedEmeraldDark,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(missed.question.explanation.get(lang), style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            } else if (currentQ != null) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                PillBadge(currentQ.type.label.get(lang))
                                PillBadge(currentQ.difficulty.label.get(lang))
                            }
                            Text("${currentIndex + 1} / ${pool.size}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                        LinearProgressIndicator(
                            progress = { (currentIndex + 1f) / pool.size },
                            modifier = Modifier.fillMaxWidth().height(6.dp)
                        )
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(currentQ.question.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                            currentQ.options.forEachIndexed { idx, opt ->
                                val chosen = selectedOption == idx
                                val isRight = idx == currentQ.correctIndex
                                val bg = when {
                                    selectedOption == null -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                    isRight -> MedEmeraldSoft
                                    chosen && !isRight -> MedCrimsonSoft
                                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                }
                                val border = when {
                                    selectedOption == null -> MaterialTheme.colorScheme.outlineVariant
                                    isRight -> MedEmeraldDark
                                    chosen && !isRight -> MedCrimson
                                    else -> MaterialTheme.colorScheme.outlineVariant
                                }
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = selectedOption == null) {
                                            selectedOption = idx
                                            if (idx == currentQ.correctIndex) {
                                                score++
                                            } else if (missedList.none { it.question.id == currentQ.id }) {
                                                missedList.add(MissedAnswer(currentQ, idx))
                                            }
                                        }
                                        .testTag("quiz_option_$idx"),
                                    shape = RoundedCornerShape(12.dp),
                                    color = bg,
                                    border = BorderStroke(1.5.dp, border)
                                ) {
                                    Text(
                                        text = opt.get(lang),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (selectedOption != null && (isRight || chosen)) Color(0xFF111827) else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = if (isRight && selectedOption != null) FontWeight.Bold else FontWeight.Normal,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }

                            if (selectedOption != null) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            if (selectedOption == currentQ.correctIndex) (if (isPs) "سم ځواب!" else "Correct!")
                                            else (if (isPs) "ناسم — تشریح:" else "Not quite — Explanation:"),
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (selectedOption == currentQ.correctIndex) MedEmeraldDark else MedCrimson
                                        )
                                        Text(currentQ.explanation.get(lang), style = MaterialTheme.typography.bodySmall)
                                        Text("💡 ${currentQ.revisionHint.get(lang)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                Button(
                                    onClick = {
                                        if (currentIndex + 1 < pool.size) {
                                            currentIndex++
                                            selectedOption = null
                                        } else {
                                            onSaveAttempt(buildAttemptLabel(), score, pool.size)
                                            finished = true
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("quiz_next_button")
                                ) {
                                    Text(
                                        if (currentIndex + 1 < pool.size) (if (isPs) "بله پوښتنه" else "Next Question")
                                        else (if (isPs) "نتیجه وګورئ" else "Finish & Save Score")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (attempts.isNotEmpty()) {
                item {
                    Text(if (isPs) "تېرې نمرې (آفلاین ثبت)" else "Recent Saved Scores", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
                items(attempts.take(6)) { att ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(att.category, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                            Text("${att.score} / ${att.total}", style = MaterialTheme.typography.bodySmall, color = MedEmeraldDark, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

private enum class FlashcardFilter { ALL, NEEDS_REVIEW, MASTERED }

@Composable
fun FlashcardsScreen(
    lang: AppLanguage,
    masteredIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onSetMastered: (String, Boolean) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var filter by remember { mutableStateOf(FlashcardFilter.ALL) }
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    val cards = remember(filter, masteredIds) {
        when (filter) {
            FlashcardFilter.ALL -> QuizAndEcgData.flashcards
            FlashcardFilter.NEEDS_REVIEW -> QuizAndEcgData.flashcards.filterNot { it.id in masteredIds }
                .ifEmpty { QuizAndEcgData.flashcards }
            FlashcardFilter.MASTERED -> QuizAndEcgData.flashcards.filter { it.id in masteredIds }
                .ifEmpty { QuizAndEcgData.flashcards }
        }
    }
    val safeIndex = index.coerceIn(0, cards.lastIndex)
    val card = cards[safeIndex]
    val isMastered = masteredIds.contains(card.id)

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "فلش کارډونه" else "Active-Recall Flashcards",
                subtitle = "${masteredIds.size} / ${QuizAndEcgData.flashcards.size} ${if (isPs) "زده شوي" else "mastered"}",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier.fillMaxSize().padding(pad).padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(selected = filter == FlashcardFilter.ALL, onClick = { filter = FlashcardFilter.ALL; index = 0; flipped = false }, label = { Text(if (isPs) "ټول (${QuizAndEcgData.flashcards.size})" else "All (${QuizAndEcgData.flashcards.size})") })
                    }
                    item {
                        FilterChip(selected = filter == FlashcardFilter.NEEDS_REVIEW, onClick = { filter = FlashcardFilter.NEEDS_REVIEW; index = 0; flipped = false }, label = { Text(if (isPs) "مرور ته اړتیا" else "Needs Review") })
                    }
                    item {
                        FilterChip(selected = filter == FlashcardFilter.MASTERED, onClick = { filter = FlashcardFilter.MASTERED; index = 0; flipped = false }, label = { Text(if (isPs) "زده شوي (${masteredIds.size})" else "Mastered (${masteredIds.size})") })
                    }
                }
                LinearProgressIndicator(
                    progress = { (safeIndex + 1f) / cards.size },
                    modifier = Modifier.fillMaxWidth().height(6.dp)
                )
                Text("${safeIndex + 1} / ${cards.size}", style = MaterialTheme.typography.labelMedium)
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .clickable { flipped = !flipped }
                    .testTag("flashcard_surface"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (flipped) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(1.5.dp, if (flipped) MedEmeraldDark else MaterialTheme.colorScheme.primary)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        PillBadge(card.category.get(lang))
                        if (!flipped) {
                            if (card.termEn.isNotBlank()) {
                                Text(card.termEn, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.primary)
                            }
                            if (card.meaningPs.isNotBlank()) {
                                Text(card.meaningPs, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center, color = MedEmeraldDark)
                            }
                            Text(card.front.get(lang), style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                        } else {
                            Text(card.back.get(lang), style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                            if (card.example.en.isNotBlank()) {
                                Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)) {
                                    Text(
                                        card.example.get(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Filled.TouchApp, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                if (flipped) (if (isPs) "ځواب — د پوښتنې لپاره ټپ کړئ" else "Answer — tap to flip back")
                                else (if (isPs) "د تعریف او بېلګې لپاره ټپ کړئ" else "Tap to reveal definition & example"),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { flipped = false; index = if (safeIndex > 0) safeIndex - 1 else cards.lastIndex }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous card")
                    }
                    OutlinedButton(
                        onClick = {
                            onSetMastered(card.id, false)
                            flipped = false
                            index = (safeIndex + 1) % cards.size
                        },
                        modifier = Modifier.weight(1f).padding(horizontal = 4.dp).height(48.dp)
                    ) { Text(if (isPs) "بیا مرور" else "Needs Review") }
                    Button(
                        onClick = {
                            onSetMastered(card.id, true)
                            flipped = false
                            index = (safeIndex + 1) % cards.size
                        },
                        modifier = Modifier.weight(1f).padding(horizontal = 4.dp).height(48.dp)
                    ) { Text(if (isMastered) (if (isPs) "زده شوی ✓" else "Mastered ✓") else (if (isPs) "زده شو!" else "Got It!")) }
                    IconButton(onClick = { flipped = false; index = (safeIndex + 1) % cards.size }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next card")
                    }
                }
            }
        }
    }
}
