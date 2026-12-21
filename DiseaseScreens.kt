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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.DeepDiseaseSupplementData
import com.example.data.content.DiseaseData
import com.example.data.model.DiseaseCategory
import com.example.data.model.DiseaseEntry
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.LessonSectionCard
import com.example.ui.components.PillBadge
import com.example.ui.components.ReferenceCard
import com.example.ui.components.SafetyBanner
import com.example.ui.components.VerifiedBadge
import com.example.ui.components.VisualGallerySection
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedCrimsonSoft
import com.example.ui.theme.MedEmeraldDark

@Composable
fun DiseaseListScreen(
    lang: AppLanguage,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onOpenDisease: (String) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var selectedCat by remember { mutableStateOf(DiseaseCategory.ALL) }
    var query by remember { mutableStateOf("") }

    val filtered = DiseaseData.allDiseases.filter { d ->
        (selectedCat == DiseaseCategory.ALL || d.category == selectedCat) &&
            (query.isBlank() ||
                d.name.en.contains(query, true) ||
                d.name.ps.contains(query, true) ||
                d.scientificTerm.contains(query, true) ||
                d.symptoms.en.contains(query, true))
    }

    val roadmapFiltered = DiseaseData.plannedRoadmapTopics.filter {
        selectedCat == DiseaseCategory.ALL || it.first == selectedCat
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "د ناروغیو دایرةالمعارف" else "Disease Encyclopedia",
                subtitle = if (isPs)
                    "${DiseaseData.allDiseases.size} بشپړ تایید شوي / ${DiseaseData.plannedCurriculumTotal} هدف"
                else
                    "${DiseaseData.allDiseases.size} verified lessons / ${DiseaseData.plannedCurriculumTotal} planned",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        Column(modifier = Modifier.fillMaxSize().padding(pad)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text(if (isPs) "ناروغي یا نښه ولټوئ..." else "Search disease or symptom...") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(DiseaseCategory.entries) { cat ->
                    FilterChip(
                        selected = selectedCat == cat,
                        onClick = { selectedCat = cat },
                        label = { Text(cat.label.get(lang)) }
                    )
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Honest Verified Progress Card
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                if (isPs) "شفاف تعلیمي پرمختګ (خالي پاڼې نه حسابېږي)" else "Verified Curriculum Status (No Empty Templates)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                if (isPs)
                                    "${DiseaseData.allDiseases.size} بشپړ ۲۵-برخېز تایید شوي درسونه اوس آفلاین چمتو دي. پاتې موضوعات لاندې د پلان په توګه ښودل شوي."
                                else
                                    "${DiseaseData.allDiseases.size} fully documented 25-section lessons are verified offline today. Upcoming entries are clearly listed below as curriculum roadmap topics.",
                                style = MaterialTheme.typography.bodySmall
                            )
                            LinearProgressIndicator(
                                progress = { (DiseaseData.allDiseases.size.toFloat() / DiseaseData.plannedCurriculumTotal).coerceIn(0.03f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(6.dp),
                                color = MedEmeraldDark,
                                trackColor = Color.White
                            )
                        }
                    }
                }

                items(filtered, key = { it.id }) { dis ->
                    val isDone = completedIds.contains("DISEASE:${dis.id}")
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onOpenDisease(dis.id) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                if (dis.isEmergency) Icons.Filled.WarningAmber else Icons.Filled.LocalHospital,
                                contentDescription = null,
                                tint = if (dis.isEmergency) MedCrimson else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    PillBadge(dis.category.label.get(lang))
                                    if (dis.isEmergency) {
                                        PillBadge(
                                            if (isPs) "عاجل" else "Emergency",
                                            containerColor = MedCrimsonSoft,
                                            contentColor = MedCrimson
                                        )
                                    }
                                }
                                Text(dis.name.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(dis.scientificTerm, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(
                                    dis.definition.get(lang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (isDone) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Done", tint = MedEmeraldDark)
                            }
                        }
                    }
                }

                // Upcoming Roadmap Index
                if (roadmapFiltered.isNotEmpty() && query.isBlank()) {
                    item {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            if (isPs) "راتلونکې تایید کېدونکې موضوعات (تر چمتووالي لاندې)" else "Upcoming Curriculum Roadmap (Pending Verification)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    items(roadmapFiltered) { (cat, list) ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(cat.label.get(lang), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Text(list.joinToString("  •  "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DiseaseDetailScreen(
    diseaseId: String,
    lang: AppLanguage,
    bookmarkedIds: Set<String>,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleBookmark: (DiseaseEntry) -> Unit,
    onToggleComplete: (DiseaseEntry) -> Unit,
    onViewed: (DiseaseEntry) -> Unit,
    onNavigate: (String) -> Unit = {}
) {
    val isPs = lang == AppLanguage.PS
    val disease = DiseaseData.allDiseases.find { it.id == diseaseId } ?: DiseaseData.allDiseases.first()
    val extra = remember(disease.id) { DeepDiseaseSupplementData.getExtra(disease) }
    var showAnswer by remember { mutableStateOf(false) }

    LaunchedEffect(disease.id) { onViewed(disease) }

    val key = "DISEASE:${disease.id}"
    val causesCombined = buildString {
        append(disease.etiology.get(lang))
        append("\n\n")
        append(if (isPs) "اصلي عامل (Causative Agent): " else "Causative Agent: ")
        append(disease.causativeAgent.get(lang))
        append("\n\n")
        append(if (isPs) "د لېږد لاره (Transmission): " else "Transmission: ")
        append(disease.transmission.get(lang))
    }

    val sections: List<Pair<String, String>> = listOf(
        (if (isPs) "۱. تعریف (Definition)" else "1. Definition") to disease.definition.get(lang),
        (if (isPs) "۲. پېژندنه (Introduction)" else "2. Introduction") to disease.introduction.get(lang),
        (if (isPs) "۳. تاریخچه (History)" else "3. History") to disease.history.get(lang),
        (if (isPs) "۴. ډولونه (Classification)" else "4. Classification") to extra.classification.get(lang),
        (if (isPs) "۵. لاملونه (Causes)" else "5. Causes") to causesCombined,
        (if (isPs) "۶. د خطر عوامل (Risk Factors)" else "6. Risk Factors") to disease.riskFactors.get(lang),
        (if (isPs) "۷. اړوند اناتومي (Anatomy)" else "7. Anatomy") to extra.relatedAnatomy.get(lang),
        (if (isPs) "۸. فزیولوژي (Physiology)" else "8. Physiology") to extra.physiology.get(lang),
        (if (isPs) "۹. د ناروغۍ د رامنځته کېدو میکانېزم (Pathophysiology)" else "9. Pathophysiology") to disease.pathophysiology.get(lang),
        (if (isPs) "۱۰. نښې (Signs)" else "10. Signs") to disease.signs.get(lang),
        (if (isPs) "۱۱. علایم (Symptoms)" else "11. Symptoms") to disease.symptoms.get(lang),
        (if (isPs) "۱۲. کلینیکي څرګندونې (Clinical Manifestations)" else "12. Clinical Manifestations") to disease.manifestations.get(lang),
        (if (isPs) "۱۳. اختلاطات (Complications)" else "13. Complications") to disease.complications.get(lang),
        (if (isPs) "۱۴. تشخیص (Diagnosis)" else "14. Diagnosis") to disease.diagnosticCriteria.get(lang),
        (if (isPs) "۱۵. لابراتواري معاینات (Laboratory Tests)" else "15. Laboratory Tests") to disease.labTests.get(lang),
        (if (isPs) "۱۶. تصویري معاینات (Imaging)" else "16. Imaging") to disease.imaging.get(lang),
        (if (isPs) "۱۷. تفریقي تشخیص (Differential Diagnosis)" else "17. Differential Diagnosis") to disease.differentialDx.get(lang),
        (if (isPs) "۱۸. درملنه (Treatment)" else "18. Treatment") to disease.treatment.get(lang),
        (if (isPs) "۱۹. درملیز مدیریت (Pharmacological Management)" else "19. Pharmacological Management") to disease.pharmacologicalMgmt.get(lang),
        (if (isPs) "۲۰. د نرسنګ پاملرنه (Nursing Management)" else "20. Nursing Management") to disease.nursingMgmt.get(lang),
        (if (isPs) "۲۱. مخنیوی (Prevention)" else "21. Prevention") to disease.prevention.get(lang),
        (if (isPs) "۲۲. ناروغ ته لارښوونې (Patient Education)" else "22. Patient Education") to disease.patientEducation.get(lang),
        (if (isPs) "۲۳. د ناروغۍ راتلونکی حالت (Prognosis)" else "23. Prognosis") to disease.prognosis.get(lang),
        (if (isPs) "۲۴. عملي کلینیکي مثال (Clinical Case)" else "24. Clinical Case") to extra.clinicalCase.get(lang)
    )

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = disease.name.get(lang),
                subtitle = disease.scientificTerm,
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang,
                isBookmarked = bookmarkedIds.contains(key),
                onToggleBookmark = { onToggleBookmark(disease) },
                isCompleted = completedIds.contains(key),
                onToggleCompleted = { onToggleComplete(disease) }
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    VerifiedBadge(lang)
                    PillBadge(disease.category.label.get(lang))
                    if (disease.isEmergency) {
                        PillBadge(if (isPs) "عاجل حالت" else "Emergency", MedCrimsonSoft, MedCrimson)
                    }
                }
            }
            if (disease.isEmergency) {
                item {
                    SafetyBanner(
                        text = if (isPs)
                            "عاجل طبي خبرداری: دا ناروغي د ژوند لپاره خطرناکه کیدای شي. فوري مسلکي طبي ارزونه اړینه ده."
                        else
                            "EMERGENCY ALERT: Potentially life-threatening condition requiring urgent professional clinical evaluation.",
                        isEmergency = true
                    )
                }
            }
            item {
                VisualGallerySection(visuals = extra.visuals, lang = lang)
            }
            items(sections) { (title, body) ->
                LessonSectionCard(title = title, body = body)
            }
            item {
                Text(
                    if (isPs) "۲۵. باوري علمي سرچینې (References)" else "25. References",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            item { ReferenceCard(disease.reference, lang) }
            if (extra.relatedLinks.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            if (isPs) "اړوند تعلیمي درسونه" else "Related Academy Lessons",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(extra.relatedLinks) { (route, label) ->
                                AssistChip(
                                    onClick = { onNavigate(route) },
                                    label = { Text(label.get(lang)) },
                                    leadingIcon = {
                                        Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                    }
                                )
                            }
                        }
                    }
                }
            }
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Filled.HelpOutline, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(if (isPs) "د پوهې ازموینه (Self-Check)" else "Knowledge Assessment (Self-Check)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                        Text(disease.reviewQuestion.get(lang), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                        if (showAnswer) {
                            Surface(color = Color.White, shape = RoundedCornerShape(10.dp)) {
                                Text(
                                    disease.reviewAnswer.get(lang),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MedEmeraldDark,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        } else {
                            Button(onClick = { showAnswer = true }, modifier = Modifier.height(48.dp)) {
                                Icon(Icons.Filled.Visibility, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.size(6.dp))
                                Text(if (isPs) "سم ځواب وښایاست" else "Reveal Answer")
                            }
                        }
                    }
                }
            }
            item {
                SafetyBanner(
                    text = if (isPs)
                        "یوازې ښوونیزه سرچینه — د درملو دقیق دوزونه تل له رسمي WHO/BNF یا ډاکټر سره تایید کړئ."
                    else
                        "Educational content only. Always verify clinical decisions and exact prescribing doses using official guidelines."
                )
            }
        }
    }
}
