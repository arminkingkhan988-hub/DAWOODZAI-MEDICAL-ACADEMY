package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.StudyPath
import com.example.data.content.StudyPathsData
import com.example.data.model.QuizType
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.PillBadge
import com.example.ui.theme.MedEmeraldDark

@Composable
fun StudyPathsScreen(
    lang: AppLanguage,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleLessonComplete: (String, String, String) -> Unit,
    onOpenRoute: (String) -> Unit,
    onOpenQuiz: (QuizType) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var expandedId by remember { mutableStateOf<String?>(StudyPathsData.allPaths.first().id) }

    val totalSteps = StudyPathsData.allPaths.sumOf { it.lessons.size }
    val doneSteps = StudyPathsData.allPaths.sumOf { p ->
        p.lessons.count { completedIds.contains("STUDY_LESSON:${it.id}") }
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "منظمې زده کړې لارې" else "Structured Study Programs",
                subtitle = "$doneSteps / $totalSteps ${if (isPs) "درسونه بشپړ" else "lessons completed"}",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            if (isPs) "۸ مسلکي آفلاین تعلیمي لارې" else "8 Guided Offline Study Paths",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            if (isPs)
                                "د هرې لارې موخې وګورئ، اړوند درسونه خلاص کړئ، خپل پرمختګ نښه کړئ او په پای کې اړونده ازموینه ورکړئ."
                            else
                                "Follow clear learning objectives, open linked offline lessons, check off progress, and finish each path with a targeted quiz.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        LinearProgressIndicator(
                            progress = { if (totalSteps > 0) doneSteps.toFloat() / totalSteps else 0f },
                            modifier = Modifier.fillMaxWidth().height(7.dp),
                            color = MedEmeraldDark
                        )
                    }
                }
            }

            items(StudyPathsData.allPaths, key = { it.id }) { path ->
                StudyPathCard(
                    path = path,
                    lang = lang,
                    expanded = expandedId == path.id,
                    completedIds = completedIds,
                    onToggleExpand = { expandedId = if (expandedId == path.id) null else path.id },
                    onToggleLessonComplete = onToggleLessonComplete,
                    onOpenRoute = onOpenRoute,
                    onOpenQuiz = onOpenQuiz
                )
            }
        }
    }
}

@Composable
private fun StudyPathCard(
    path: StudyPath,
    lang: AppLanguage,
    expanded: Boolean,
    completedIds: Set<String>,
    onToggleExpand: () -> Unit,
    onToggleLessonComplete: (String, String, String) -> Unit,
    onOpenRoute: (String) -> Unit,
    onOpenQuiz: (QuizType) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val accent = Color(path.accentHex)
    val done = path.lessons.count { completedIds.contains("STUDY_LESSON:${it.id}") }
    val frac = if (path.lessons.isNotEmpty()) done.toFloat() / path.lessons.size else 0f

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, if (expanded) accent.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().testTag("study_path_${path.id}")
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.School, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    PillBadge(path.audience.get(lang), containerColor = accent.copy(alpha = 0.12f), contentColor = accent)
                    Text(path.title.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    LinearProgressIndicator(
                        progress = { frac },
                        modifier = Modifier.fillMaxWidth().height(5.dp),
                        color = accent
                    )
                    Text(
                        "$done / ${path.lessons.size} ${if (isPs) "درسونه" else "lessons"} • ${path.lessons.sumOf { it.estMinutes }} ${if (isPs) "دقیقې" else "min"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (expanded) {
                Column(
                    modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(path.description.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                if (isPs) "د زده کړې موخې" else "Learning Objectives",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            path.objectives.forEach { obj ->
                                Text("• ${obj.get(lang)}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }

                    path.lessons.forEach { step ->
                        val isDone = completedIds.contains("STUDY_LESSON:${step.id}")
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDone) MedEmeraldDark.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, if (isDone) MedEmeraldDark.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { onToggleLessonComplete(step.id, step.title.en, step.title.ps) },
                                    modifier = Modifier.testTag("study_check_${step.id}")
                                ) {
                                    Icon(
                                        if (isDone) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                                        contentDescription = if (isDone) "Mark incomplete" else "Mark complete",
                                        tint = if (isDone) MedEmeraldDark else MaterialTheme.colorScheme.outline
                                    )
                                }
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { onOpenRoute(step.targetRoute) }
                                        .padding(vertical = 4.dp)
                                ) {
                                    Text(step.title.get(lang), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        "${step.summary.get(lang)} (${step.estMinutes}m)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(onClick = { onOpenRoute(step.targetRoute) }) {
                                    Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = "Open lesson", tint = accent)
                                }
                            }
                        }
                    }

                    Button(
                        onClick = { onOpenQuiz(path.quizType) },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("study_quiz_${path.id}")
                    ) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(8.dp))
                        Text(
                            if (isPs) "د ${path.quizType.label.ps} ازموینه پیل کړئ"
                            else "Take ${path.quizType.label.en} Quiz"
                        )
                    }
                }
            }
        }
    }
}
