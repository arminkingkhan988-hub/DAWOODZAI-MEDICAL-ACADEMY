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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.data.content.AdvancedAnatomyData
import com.example.data.model.AdvancedAnatomyLesson
import com.example.data.model.AnatomyHotspot
import com.example.data.model.BiText
import com.example.data.model.ModuleMcq
import com.example.ui.components.InteractiveAnatomyCanvas

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AdvancedAnatomyAcademyScreen(
    isPashto: Boolean,
    initialLessonId: String?,
    bookmarkedIds: Set<String>,
    completedIds: Set<String>,
    onToggleBookmark: (String, String, String) -> Unit,
    onMarkCompleted: (String, String, Boolean) -> Unit,
    onBack: () -> Unit
) {
    val lessons = AdvancedAnatomyData.allLessons
    var selectedLesson by remember(initialLessonId) {
        mutableStateOf(lessons.firstOrNull { it.id == initialLessonId } ?: lessons.first())
    }
    var selectedHotspot by remember(selectedLesson.id) {
        mutableStateOf<AnatomyHotspot?>(selectedLesson.hotspots.firstOrNull())
    }
    val selectedAnswers = remember(selectedLesson.id) { mutableStateMapOf<String, Int>() }

    LaunchedEffect(initialLessonId) {
        if (initialLessonId != null) {
            lessons.firstOrNull { it.id == initialLessonId }?.let { selectedLesson = it }
        }
    }

    val bmKey = "ADV_ANATOMY:${selectedLesson.id}"
    val isBookmarked = bmKey in bookmarkedIds
    val isCompleted = bmKey in completedIds

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isPashto) "پرمختللی اناتومي اکاډمي" else "Advanced Anatomy Academy",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isPashto) "۱۴ د بدن سیستمونه · متقابل ۲D طرحې" else "14 Body Systems · Interactive 2D Schematics",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("adv_anatomy_back")) {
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
                                selectedLesson.id,
                                selectedLesson.systemName.en,
                                selectedLesson.systemName.ps
                            )
                        },
                        modifier = Modifier.testTag("adv_anatomy_bookmark")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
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
            // 14 Body system selector chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    lessons.forEach { lesson ->
                        val chipKey = "ADV_ANATOMY:${lesson.id}"
                        FilterChip(
                            selected = lesson.id == selectedLesson.id,
                            onClick = { selectedLesson = lesson },
                            label = {
                                Text(
                                    "${lesson.systemNumber}. ${lesson.systemName.get(isPashto)}",
                                    maxLines = 1
                                )
                            },
                            leadingIcon = if (chipKey in completedIds) {
                                {
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = Color(0xFF2E7D32)
                                    )
                                }
                            } else null,
                            modifier = Modifier.testTag("anatomy_system_chip_${lesson.id}")
                        )
                    }
                }
            }

            // Header card + completion toggle
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${selectedLesson.systemNumber}/14 · ${selectedLesson.systemName.en} — ${selectedLesson.systemName.ps}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = selectedLesson.structuresCovered.get(isPashto),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        OutlinedButton(
                            onClick = {
                                onMarkCompleted(selectedLesson.id, selectedLesson.systemName.en, !isCompleted)
                            },
                            modifier = Modifier.testTag("adv_anatomy_complete_btn")
                        ) {
                            Icon(
                                if (isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (isCompleted) {
                                    if (isPashto) "بشپړ شوی" else "Completed"
                                } else {
                                    if (isPashto) "د بشپړ په توګه نښه کړئ" else "Mark Lesson Complete"
                                }
                            )
                        }
                    }
                }
            }

            // Interactive 2D Zoom/Pan/Rotate schematic canvas
            item {
                InteractiveAnatomyCanvas(
                    diagramKey = selectedLesson.diagramKey,
                    crossSectionLabel = selectedLesson.crossSectionLabel,
                    hotspots = selectedLesson.hotspots,
                    selectedHotspotId = selectedHotspot?.id,
                    onSelectHotspot = { selectedHotspot = it },
                    isPashto = isPashto
                )
            }

            // Selected hotspot inspector card
            selectedHotspot?.let { spot ->
                item {
                    HotspotInspectorCard(
                        spot = spot,
                        index = selectedLesson.hotspots.indexOf(spot) + 1,
                        isPashto = isPashto
                    )
                }
            }

            // Selectable structure chips quick jump
            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    selectedLesson.hotspots.forEachIndexed { idx, spot ->
                        AssistChip(
                            onClick = { selectedHotspot = spot },
                            label = { Text("${idx + 1}. ${spot.name.get(isPashto)}") },
                            border = if (spot.id == selectedHotspot?.id)
                                BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                            else null
                        )
                    }
                }
            }

            // 14-section structured medical explanation
            item {
                AnatomyLessonSectionsCard(lesson = selectedLesson, isPashto = isPashto)
            }

            // Knowledge check MCQs
            item {
                Text(
                    text = if (isPashto) "د پوهې ازموینه" else "Knowledge Check Quiz",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            selectedLesson.knowledgeChecks.forEach { mcq ->
                item(key = mcq.id) {
                    ModuleMcqCard(
                        mcq = mcq,
                        selectedOption = selectedAnswers[mcq.id],
                        onSelectOption = { idx -> selectedAnswers[mcq.id] = idx },
                        isPashto = isPashto
                    )
                }
            }

            // Reference footer
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Reference: ${selectedLesson.reference.title} — ${selectedLesson.reference.organization} (Reviewed ${selectedLesson.reference.reviewed})",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HotspotInspectorCard(
    spot: AnatomyHotspot,
    index: Int,
    isPashto: Boolean
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("anatomy_hotspot_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "#$index · ${spot.name.en} / ${spot.name.ps}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Latin / Scientific: ${spot.scientificTerm}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LabelValueRow(if (isPashto) "موقعیت" else "Location", spot.location.get(isPashto))
            LabelValueRow(if (isPashto) "دنده" else "Function", spot.function.get(isPashto))
            LabelValueRow(if (isPashto) "د وینې رسونه" else "Blood Supply", spot.bloodSupply.get(isPashto))
            LabelValueRow(if (isPashto) "عصبي رسونه" else "Nerve Supply", spot.nerveSupply.get(isPashto))
            LabelValueRow(if (isPashto) "اړوند ناروغۍ" else "Related Diseases", spot.relatedDiseases.get(isPashto))
            LabelValueRow(if (isPashto) "کلینیکي ارزښت" else "Clinical Importance", spot.clinicalImportance.get(isPashto))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AnatomyLessonSectionsCard(
    lesson: AdvancedAnatomyLesson,
    isPashto: Boolean
) {
    val rows: List<Pair<BiText, String>> = listOf(
        BiText("1. Definition", "۱. تعریف") to lesson.definition.get(isPashto),
        BiText("2. Location", "۲. موقعیت") to lesson.location.get(isPashto),
        BiText("3. Structure", "۳. جوړښت") to lesson.structure.get(isPashto),
        BiText("4. Main Functions", "۴. اصلي دندې") to lesson.mainFunctions.get(isPashto),
        BiText("5. Blood Supply", "۵. د وینې رسونه") to lesson.bloodSupply.get(isPashto),
        BiText("6. Nerve Supply", "۶. عصبي رسونه") to lesson.nerveSupply.get(isPashto),
        BiText("7. Anatomical Relationships", "۷. اناتومیکي اړیکې") to lesson.anatomicalRelationships.get(isPashto),
        BiText("8. Clinical Importance", "۸. کلینیکي ارزښت") to lesson.clinicalImportance.get(isPashto),
        BiText("9. Common Diseases", "۹. عامې ناروغۍ") to lesson.commonDiseases.get(isPashto),
        BiText("10. Nursing Considerations", "۱۰. د نرسنګ پاملرنه") to lesson.nursingConsiderations.get(isPashto)
    )
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            rows.forEach { (title, body) ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title.get(isPashto),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            // English terminology chips
            Text(
                text = if (isPashto) "۱۱. انګلیسي طبي اصطلاحات" else "11. Key English Medical Terminology",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                lesson.englishTerminology.forEach { term ->
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = term,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
            // Afghan Pashto summary explanation
            Text(
                text = if (isPashto) "۱۲. ساده پښتو تشریح" else "12. Natural Afghan Pashto Explanation",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = lesson.pashtoExplanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
internal fun ModuleMcqCard(
    mcq: ModuleMcq,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit,
    isPashto: Boolean
) {
    val answered = selectedOption != null
    val isCorrect = selectedOption == mcq.correctIndex
    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = mcq.question.get(isPashto),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            mcq.options.forEachIndexed { idx, opt ->
                val bgColor = when {
                    !answered -> MaterialTheme.colorScheme.surfaceContainerLow
                    idx == mcq.correctIndex -> Color(0xFFDFF3E4)
                    idx == selectedOption -> Color(0xFFFDE4E4)
                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                }
                val fgColor = when {
                    answered && idx == mcq.correctIndex -> Color(0xFF1B5E20)
                    answered && idx == selectedOption -> Color(0xFFB71C1C)
                    else -> MaterialTheme.colorScheme.onSurface
                }
                Surface(
                    onClick = { onSelectOption(idx) },
                    shape = RoundedCornerShape(10.dp),
                    color = bgColor,
                    border = BorderStroke(
                        1.dp,
                        if (answered && idx == mcq.correctIndex) Color(0xFF2E7D32)
                        else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mcq_opt_${mcq.id}_$idx")
                ) {
                    Text(
                        text = "${('A' + idx)}. ${opt.get(isPashto)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = fgColor,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
                    )
                }
            }
            if (answered) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isCorrect) Color(0xFFDFF3E4) else Color(0xFFFFF3E0),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = (if (isCorrect) "✓ " else "ℹ ") + mcq.explanation.get(isPashto),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1E293B),
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LabelValueRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
