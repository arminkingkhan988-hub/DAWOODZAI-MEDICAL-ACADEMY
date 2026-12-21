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
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.data.content.PracticalSkillsRegistry
import com.example.data.db.NursingChecklistProgressEntity
import com.example.data.db.NursingSkillProgressEntity
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.NursingModuleDiagram
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmeraldDark

/**
 * Complete 20-section bilingual Practical Nursing Skill viewer.
 * Includes supervision warning for invasive/high-risk procedures, inline 2D Canvas diagrams,
 * Room-persisted interactive 8-step checklist, and interactive assessment quiz.
 */
@Composable
fun PracticalSkillDetailScreen(
    skillId: String,
    lang: AppLanguage,
    checklistRows: List<NursingChecklistProgressEntity>,
    skillProgress: NursingSkillProgressEntity?,
    onToggleLang: () -> Unit,
    onBack: () -> Unit,
    onMarkViewed: () -> Unit,
    onToggleCompleted: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSetChecklistStep: (stepIndex: Int, completed: Boolean) -> Unit,
    onSaveQuizAttempt: (moduleCode: String, score: Int, total: Int) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val skill = remember(skillId) { PracticalSkillsRegistry.findById(skillId) }

    LaunchedEffect(skillId) {
        if (skill != null) onMarkViewed()
    }

    if (skill == null) {
        Scaffold(
            topBar = {
                AcademyTopBar(
                    title = if (isPs) "مهارت ونه موندل شو" else "Skill Not Found",
                    lang = lang,
                    onBack = onBack,
                    onToggleLang = onToggleLang
                )
            }
        ) { pad ->
            Column(
                modifier = Modifier.fillMaxSize().padding(pad).padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(if (isPs) "غوښتل شوی مهارت شتون نه لري." else "The requested practical skill could not be found.")
                Spacer(Modifier.height(12.dp))
                Button(onClick = onBack, modifier = Modifier.height(48.dp)) {
                    Text(if (isPs) "بېرته" else "Go Back")
                }
            }
        }
        return
    }

    val isDone = skillProgress?.completed == true
    val isFav = skillProgress?.favorited == true
    val checkedMap = remember(checklistRows, skillId) {
        checklistRows.filter { it.skillId == skillId }.associate { it.stepIndex to it.completed }
    }
    val sections = remember(skill) { skill.toOrdered20Sections() }

    val selectedAnswers = remember(skillId) { mutableStateMapOf<Int, Int>() }
    var quizSubmitted by remember(skillId) { mutableStateOf(false) }
    val doneChecklistCount = skill.checklistSteps.indices.count { checkedMap[it] == true }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = skill.skillName.get(isPs),
                subtitle = "${skill.module.number}. ${if (isPs) skill.module.titlePs else skill.module.titleEn}",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang,
                isBookmarked = isFav,
                onToggleBookmark = onToggleFavorite,
                isCompleted = isDone,
                onToggleCompleted = onToggleCompleted
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .testTag("skill_detail_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Supervision warning if invasive/high-risk
            if (skill.isInvasiveOrHighRisk) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MedCrimson.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, MedCrimson.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Filled.WarningAmber, contentDescription = null, tint = MedCrimson)
                            Text(
                                text = if (isPs)
                                    "لوړ خطر / مسلکي څارنه اړینه ده: دا مهارت یوازې د جواز لرونکي استاد یا متخصص تر مستقیمې څارنې لاندې تمرین کړئ."
                                else
                                    "Invasive / High-Risk Skill: Perform only under qualified licensed clinical supervision and follow local hospital protocol.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MedCrimson,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // Quick Action Row
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onToggleCompleted,
                        modifier = Modifier.weight(1f).height(48.dp).testTag("skill_mark_complete_btn")
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isDone) {
                                if (isPs) "بشپړ شوی" else "Completed"
                            } else {
                                if (isPs) "بشپړ نښه کړئ" else "Mark Complete"
                            },
                            maxLines = 1
                        )
                    }
                    OutlinedButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.height(48.dp).testTag("skill_favorite_btn")
                    ) {
                        Icon(
                            if (isFav) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = if (isPs) "ساتل" else "Save",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // All 20 Bilingual Ordered Sections
            items(sections, key = { it.first }) { (num, titleBi, bodyBi) ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primary
                            ) {
                                Text(
                                    text = num.toString().padStart(2, '0'),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = "${titleBi.get(isPs)}  (${if (isPs) titleBi.en else titleBi.ps})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = bodyBi.get(isPs),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (num == 6 || num == 10) {
                            NursingModuleDiagram(
                                diagramType = skill.module.diagramType,
                                isPashto = isPs
                            )
                        }
                    }
                }
            }

            // Interactive Room-Persisted Practical Checklist
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MedEmeraldDark.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth().testTag("skill_checklist_card")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isPs) "عملي چک لست (خوندي کېږي)" else "Interactive Practice Checklist",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MedEmeraldDark
                            )
                            Text(
                                text = "$doneChecklistCount / ${skill.checklistSteps.size}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MedEmeraldDark
                            )
                        }
                        skill.checklistSteps.forEachIndexed { idx, stepBi ->
                            val isChecked = checkedMap[idx] == true
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .clickable { onSetChecklistStep(idx, !isChecked) },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { onSetChecklistStep(idx, it) },
                                    modifier = Modifier.size(48.dp)
                                )
                                Text(
                                    text = stepBi.get(isPs),
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Interactive Assessment Quiz (MCQ + True/False)
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth().testTag("skill_quiz_card")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (isPs) "د مهارت ازموینه (${skill.quizQuestions.size} پوښتنې)"
                                else "Skill Assessment Quiz (${skill.quizQuestions.size} Qs)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        skill.quizQuestions.forEachIndexed { qi, q ->
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "${qi + 1}. ${q.question.get(isPs)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                q.options.forEachIndexed { oi, opt ->
                                    val chosen = selectedAnswers[qi] == oi
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                            .clickable(enabled = !quizSubmitted) { selectedAnswers[qi] = oi },
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = chosen,
                                            onClick = if (!quizSubmitted) ({ selectedAnswers[qi] = oi }) else null,
                                            modifier = Modifier.size(48.dp)
                                        )
                                        Text(
                                            text = opt.get(isPs),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = when {
                                                !quizSubmitted -> MaterialTheme.colorScheme.onSurface
                                                oi == q.correctIndex -> MedEmeraldDark
                                                chosen -> MedCrimson
                                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                            fontWeight = if (quizSubmitted && oi == q.correctIndex) FontWeight.Bold else FontWeight.Normal
                                        )
                                    }
                                }
                                if (quizSubmitted) {
                                    Text(
                                        text = q.explanation.get(isPs),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(start = 12.dp)
                                    )
                                }
                            }
                        }

                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    val score = skill.quizQuestions.indices.count { i ->
                                        selectedAnswers[i] == skill.quizQuestions[i].correctIndex
                                    }
                                    quizSubmitted = true
                                    onSaveQuizAttempt(skill.module.name, score, skill.quizQuestions.size)
                                },
                                enabled = selectedAnswers.size == skill.quizQuestions.size,
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("skill_quiz_submit_btn")
                            ) {
                                Text(if (isPs) "ازموینه وسپارئ" else "Submit Assessment")
                            }
                        } else {
                            val score = skill.quizQuestions.indices.count { i ->
                                selectedAnswers[i] == skill.quizQuestions[i].correctIndex
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isPs) "نمره: $score / ${skill.quizQuestions.size} (خوندي شوه)"
                                    else "Score: $score / ${skill.quizQuestions.size} (Saved)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (score == skill.quizQuestions.size) MedEmeraldDark else MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                OutlinedButton(
                                    onClick = {
                                        selectedAnswers.clear()
                                        quizSubmitted = false
                                    },
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Text(if (isPs) "بیا هڅه" else "Retry")
                                }
                            }
                        }
                    }
                }
            }

            item {
                SafetyBanner(
                    text = if (isPs)
                        "داودزی طبي اکاډمي — یوازې تعلیمي سرچینه ده. هېڅ ویډیويي درس نه لري."
                    else
                        "Dawoodzai Medical Academy — Educational reference only. Text & 2D diagram-based learning (no video lessons)."
                )
            }
        }
    }
}
