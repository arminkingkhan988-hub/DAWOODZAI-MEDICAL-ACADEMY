package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.DeepContentSupplements
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.model.DrugCategory
import com.example.data.model.DrugEntry
import com.example.data.model.EquipmentEntry
import com.example.data.model.LabGroup
import com.example.data.model.LabTestEntry
import com.example.data.model.MicrobeEntry
import com.example.data.model.MicrobeGroup
import com.example.data.model.NursingSkillEntry
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.LessonSectionCard
import com.example.ui.components.PillBadge
import com.example.ui.components.ReferenceCard
import com.example.ui.components.SafetyBanner
import com.example.ui.components.SupervisionBadge
import com.example.ui.components.VisualGallerySection
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.MedAmber
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedEmeraldDark

@Composable
fun MicrobiologyScreen(
    lang: AppLanguage,
    bookmarkedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleBookmark: (MicrobeEntry) -> Unit,
    onViewed: (MicrobeEntry) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var group by remember { mutableStateOf(MicrobeGroup.ALL) }
    var active by remember { mutableStateOf<MicrobeEntry?>(null) }

    if (active != null) {
        BackHandler { active = null }
        val m = active!!
        val extra = remember(m.id) { DeepContentSupplements.microbeExtra(m.id, m.group.name) }
        Scaffold(topBar = {
            AcademyTopBar(
                title = m.scientificName, subtitle = m.commonName.get(lang), lang = lang,
                onBack = { active = null }, onToggleLang = onToggleLang,
                isBookmarked = bookmarkedIds.contains("MICROBE:${m.id}"),
                onToggleBookmark = { onToggleBookmark(m) }
            )
        }) { pad ->
            LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item { PillBadge(m.group.label.get(lang)) }
                item { VisualGallerySection(visuals = extra.visuals, lang = lang) }
                item { LessonSectionCard(if (isPs) "ډلبندي" else "Classification", m.classification.get(lang)) }
                item { LessonSectionCard(if (isPs) "ټاکل شوې اندازه (Size)" else "Established Size Range", extra.sizeRange) }
                item { LessonSectionCard(if (isPs) "شکل او جوړښت" else "Shape & Structure", "${m.shape.get(lang)}\n${m.structure.get(lang)}") }
                item { LessonSectionCard(if (isPs) "ژوند دوره" else "Life Cycle", m.lifeCycle.get(lang)) }
                item { LessonSectionCard(if (isPs) "لېږد" else "Transmission", m.transmission.get(lang)) }
                item { LessonSectionCard(if (isPs) "ناروغۍ" else "Diseases Caused", m.diseasesCaused.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "پاتوجینسیس" else "Pathogenesis", m.pathogenesis.get(lang)) }
                item { LessonSectionCard(if (isPs) "نښې" else "Symptoms", m.symptoms.get(lang)) }
                item { LessonSectionCard(if (isPs) "تشخیص او لابراتوار پېژندنه" else "Diagnosis & Lab Identification", "${m.diagnosis.get(lang)}\n${m.labIdentification.get(lang)}") }
                item { LessonSectionCard(if (isPs) "مخنیوی" else "Prevention", m.prevention.get(lang), accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "درملنې عمومي کتنه" else "Treatment Overview", m.treatmentOverview.get(lang)) }
                item { ReferenceCard(m.reference, lang) }
            }
        }
        return
    }

    val list = MicrobiologyData.allMicrobes.filter { group == MicrobeGroup.ALL || it.group == group }
    Scaffold(topBar = {
        AcademyTopBar(if (isPs) "مایکروبیولوژي کتابتون" else "Microbiology Library", "${list.size} pathogens", lang, onBack, onToggleLang)
    }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad)) {
            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(MicrobeGroup.entries) { g ->
                    FilterChip(selected = group == g, onClick = { group = g }, label = { Text(g.label.get(lang)) })
                }
            }
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Image(
                        painter = painterResource(id = R.drawable.img_microbiology_cell),
                        contentDescription = "Microorganisms illustration",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(16.dp))
                    )
                }
                items(list, key = { it.id }) { m ->
                    Card(
                        Modifier.fillMaxWidth().clickable { active = m; onViewed(m) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            PillBadge(m.group.label.get(lang))
                            Text(m.scientificName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("${m.commonName.get(lang)} • ${m.shape.get(lang)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PharmacologyScreen(
    lang: AppLanguage,
    bookmarkedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleBookmark: (DrugEntry) -> Unit,
    onViewed: (DrugEntry) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var cat by remember { mutableStateOf(DrugCategory.ALL) }
    var active by remember { mutableStateOf<DrugEntry?>(null) }

    if (active != null) {
        BackHandler { active = null }
        val d = active!!
        Scaffold(topBar = {
            AcademyTopBar(d.genericName, d.drugClass.get(lang), lang, { active = null }, onToggleLang,
                isBookmarked = bookmarkedIds.contains("DRUG:${d.id}"), onToggleBookmark = { onToggleBookmark(d) })
        }) { pad ->
            LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    SafetyBanner(
                        if (isPs) "خوندیتوب خبرداری: دقیق دوزونه تل له WHO/BNF یا رسمي طبي مرجع څخه تایید کړئ. هیڅ نسخه په خپله مه ورکوئ."
                        else "SAFETY NOTICE: Always confirm exact prescribing doses using WHO/BNF or official drug labels. Do not self-prescribe."
                    )
                }
                item { LessonSectionCard(if (isPs) "تجارتي نومونه / لاره" else "Brand Names & Routes", "${d.brandNames}\n${d.routes.get(lang)}") }
                item { LessonSectionCard(if (isPs) "د کار میکانیزم" else "Mechanism of Action", d.mechanism.get(lang)) }
                item { LessonSectionCard(if (isPs) "کارونه (Indications)" else "Indications", d.indications.get(lang), accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "ممنوعیتونه" else "Contraindications", d.contraindications.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "جانبي عوارض" else "Side Effects", d.sideEffects.get(lang)) }
                item { LessonSectionCard(if (isPs) "خطرناک عوارض" else "Serious Adverse Effects", d.seriousAdverse.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "د درملو تعاملات" else "Drug Interactions", d.interactions.get(lang)) }
                item { LessonSectionCard(if (isPs) "دوز لارښود" else "Dosage Safety Guidance", d.dosageNote.get(lang)) }
                item { LessonSectionCard(if (isPs) "لویان / ماشومان / حمل" else "Adult / Pediatric / Pregnancy", "Adult: ${d.adultNotes.get(lang)}\nPediatric: ${d.pediatricNotes.get(lang)}\nPregnancy: ${d.pregnancyNotes.get(lang)}") }
                item { LessonSectionCard(if (isPs) "د نرس مسؤلیتونه" else "Nursing Responsibilities", d.nursingResponsibilities.get(lang)) }
                item { LessonSectionCard(if (isPs) "ناروغ ته مشوره" else "Patient Counseling", d.patientCounseling.get(lang), accent = MedEmeraldDark) }
                item { ReferenceCard(d.reference, lang) }
            }
        }
        return
    }

    val list = PharmacologyData.allDrugs.filter { cat == DrugCategory.ALL || it.category == cat }
    Scaffold(topBar = {
        AcademyTopBar(if (isPs) "فارماکولوژي ډیټابیس" else "Pharmacology Library", "${list.size} medicines", lang, onBack, onToggleLang)
    }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad)) {
            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(DrugCategory.entries) { c ->
                    FilterChip(selected = cat == c, onClick = { cat = c }, label = { Text(c.label.get(lang)) })
                }
            }
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    SafetyBanner(if (isPs) "یادونه: پدې کتابتون کې هیڅ جوړ شوی دوز نشته؛ د نسخې لپاره رسمي مرجع وګورئ." else "Zero invented doses: refer to official prescribing guidelines for exact regimens.")
                }
                items(list, key = { it.id }) { d ->
                    Card(
                        Modifier.fillMaxWidth().clickable { active = d; onViewed(d) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            PillBadge(d.category.label.get(lang))
                            Text(d.genericName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("${d.drugClass.get(lang)} • ${d.brandNames}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NursingSkillsScreen(
    lang: AppLanguage,
    bookmarkedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onToggleBookmark: (NursingSkillEntry) -> Unit,
    onViewed: (NursingSkillEntry) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var active by remember { mutableStateOf<NursingSkillEntry?>(null) }

    if (active != null) {
        BackHandler { active = null }
        val s = active!!
        val extra = remember(s.id) { DeepContentSupplements.nursingExtra(s.id) }
        Scaffold(topBar = {
            AcademyTopBar(s.name.get(lang), null, lang, { active = null }, onToggleLang,
                isBookmarked = bookmarkedIds.contains("NURSING:${s.id}"), onToggleBookmark = { onToggleBookmark(s) })
        }) { pad ->
            LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (s.requiresSupervision) {
                    item {
                        SupervisionBadge(lang)
                        SafetyBanner(if (isPs) "دا عملي مهارت باید تل د مسلکي استاد تر څارنې لاندې ترسره شي!" else "This clinical skill requires supervised hands-on training by a qualified instructor.")
                    }
                }
                item { VisualGallerySection(visuals = extra.visuals, lang = lang) }
                item { LessonSectionCard(if (isPs) "تعریف" else "Definition", s.definition.get(lang)) }
                item { LessonSectionCard(if (isPs) "موخه" else "Purpose", s.purpose.get(lang)) }
                item { LessonSectionCard(if (isPs) "استعمال موارد (Indications)" else "Indications", extra.indications.get(lang), accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "ممنوعیتونه (Contraindications)" else "Contraindications", extra.contraindications.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "وسایل" else "Equipment", s.equipment.get(lang)) }
                item { LessonSectionCard(if (isPs) "د ناروغ او نرس چمتووالی" else "Patient & Staff Preparation", "${s.patientPrep.get(lang)}\n${s.staffPrep.get(lang)}") }
                item { LessonSectionCard(if (isPs) "د پروسې ګامونه" else "Procedure Steps", s.steps.joinToString("\n") { it.get(lang) }, accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "خوندیتوب" else "Safety Precautions", s.safetyPrecautions.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "عامې تېروتنې" else "Common Mistakes", s.commonMistakes.get(lang)) }
                item { LessonSectionCard(if (isPs) "اختلاطات" else "Complications", s.complications.get(lang)) }
                item { LessonSectionCard(if (isPs) "ثبتول (Documentation)" else "Documentation", s.documentation.get(lang)) }
                item { LessonSectionCard(if (isPs) "عملي کلینیکي مثال" else "Practical Clinical Case", extra.practicalCase.get(lang)) }
                item { LessonSectionCard(if (isPs) "لنډه پوښتنه" else "Quick Check", "${s.quizQuestion.get(lang)}\n\n→ ${s.quizAnswer.get(lang)}") }
                item { ReferenceCard(s.reference, lang) }
            }
        }
        return
    }

    Scaffold(topBar = {
        AcademyTopBar(if (isPs) "د نرسنګ مهارتونه" else "Nursing Skills Center", "${NursingLabEquipmentData.allNursingSkills.size} procedures", lang, onBack, onToggleLang)
    }) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(NursingLabEquipmentData.allNursingSkills, key = { it.id }) { s ->
                Card(
                    Modifier.fillMaxWidth().clickable { active = s; onViewed(s) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (s.requiresSupervision) SupervisionBadge(lang)
                        Text(s.name.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(s.purpose.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun LabMedicineScreen(lang: AppLanguage, onBack: () -> Unit, onToggleLang: () -> Unit, onViewed: (LabTestEntry) -> Unit) {
    val isPs = lang == AppLanguage.PS
    var group by remember { mutableStateOf(LabGroup.ALL) }
    var active by remember { mutableStateOf<LabTestEntry?>(null) }

    if (active != null) {
        BackHandler { active = null }
        val t = active!!
        val extra = remember(t.id) { DeepContentSupplements.labExtra(t.id) }
        Scaffold(topBar = { AcademyTopBar(t.name.get(lang), t.scientificTerm, lang, { active = null }, onToggleLang) }) { pad ->
            LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(14.dp)) {
                            Text(if (isPs) "عادي مرجع ارزښتونه" else "Reference Range", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(t.referenceRange, fontFamily = JetBrainsMono, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                item {
                    SafetyBanner(
                        if (isPs) "یادونه: نورمال مرجع ارزښتونه د لابراتوار، وسایلو، عمر او د ناروغانو د جمعیت له مخې توپیر کوي."
                        else "Note: Normal reference ranges vary between laboratories, assay methods, age groups, and patient populations."
                    )
                }
                item { VisualGallerySection(visuals = extra.visuals, lang = lang) }
                item { LessonSectionCard(if (isPs) "موخه" else "Purpose", t.purpose.get(lang)) }
                item { LessonSectionCard(if (isPs) "نمونه" else "Specimen & Collection", "${t.specimen.get(lang)}\n${t.collection.get(lang)}") }
                item { LessonSectionCard(if (isPs) "چمتووالی" else "Preparation", t.preparation.get(lang)) }
                item { LessonSectionCard(if (isPs) "تفسیر" else "Interpretation", t.interpretation.get(lang), accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "غیرنورمال پایلې (Abnormal Results)" else "Abnormal Results", extra.abnormalResults.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "اړوند ناروغۍ" else "Related Diseases", extra.relatedDiseases.get(lang)) }
                item { LessonSectionCard(if (isPs) "کلینیکي اهمیت" else "Clinical Significance", t.clinicalSignificance.get(lang)) }
                item { ReferenceCard(t.reference, lang) }
            }
        }
        return
    }

    val list = NursingLabEquipmentData.allLabTests.filter { group == LabGroup.ALL || it.group == group }
    Scaffold(topBar = { AcademyTopBar(if (isPs) "لابراتواري طب" else "Laboratory Center", "${list.size} panels", lang, onBack, onToggleLang) }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad)) {
            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LabGroup.entries) { g -> FilterChip(selected = group == g, onClick = { group = g }, label = { Text(g.label.get(lang)) }) }
            }
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    LessonSectionCard(
                        if (isPs) "مهمه لابراتواري یادونه" else "Reference Range Notice",
                        if (isPs) "نارمل اندازې د لابراتوار، میتود، عمر، جنس او کلینیکي حالت له مخې توپیر لري. تل خپلې پایلې د اړونده لابراتوار له معیار سره پرتله کړئ."
                        else "Reference ranges vary by laboratory, analytical method, patient age, sex, and clinical context. Always interpret results using your local lab's reported limits.",
                        accent = MedAmber
                    )
                }
                items(list, key = { it.id }) { t ->
                    Card(
                        Modifier.fillMaxWidth().clickable { active = t; onViewed(t) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            PillBadge(t.group.label.get(lang))
                            Text(t.name.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(t.referenceRange, fontFamily = JetBrainsMono, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EquipmentScreen(lang: AppLanguage, onBack: () -> Unit, onToggleLang: () -> Unit, onViewed: (EquipmentEntry) -> Unit) {
    val isPs = lang == AppLanguage.PS
    var active by remember { mutableStateOf<EquipmentEntry?>(null) }

    if (active != null) {
        BackHandler { active = null }
        val e = active!!
        Scaffold(topBar = { AcademyTopBar(e.name.get(lang), e.scientificTerm, lang, { active = null }, onToggleLang) }) { pad ->
            LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item { LessonSectionCard(if (isPs) "برخې" else "Labeled Parts", e.parts.get(lang)) }
                item { LessonSectionCard(if (isPs) "موخه" else "Purpose", e.purpose.get(lang)) }
                item { LessonSectionCard(if (isPs) "د کار اصل" else "Working Principle", e.principle.get(lang)) }
                item { LessonSectionCard(if (isPs) "استعمال" else "How to Use", e.howToUse.get(lang), accent = MedEmeraldDark) }
                item { LessonSectionCard(if (isPs) "خوندیتوب" else "Safety Precautions", e.safety.get(lang), accent = MedCrimson) }
                item { LessonSectionCard(if (isPs) "عامې تېروتنې" else "Common Errors", e.commonErrors.get(lang)) }
                item { LessonSectionCard(if (isPs) "ساتنه او پاکوالی" else "Maintenance", e.maintenance.get(lang)) }
                item { ReferenceCard(e.reference, lang) }
            }
        }
        return
    }

    Scaffold(topBar = { AcademyTopBar(if (isPs) "طبي وسایل" else "Medical Equipment", "${NursingLabEquipmentData.equipment.size} devices", lang, onBack, onToggleLang) }) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(NursingLabEquipmentData.equipment, key = { it.id }) { e ->
                Card(
                    Modifier.fillMaxWidth().clickable { active = e; onViewed(e) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(e.name.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(e.purpose.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun ImagingScreen(lang: AppLanguage, onBack: () -> Unit, onToggleLang: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    Scaffold(topBar = { AcademyTopBar(if (isPs) "طبي انځورګري" else "Medical Imaging", "6 modalities", lang, onBack, onToggleLang) }) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(NursingLabEquipmentData.imaging, key = { it.id }) { im ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(im.name.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(im.principle.get(lang), style = MaterialTheme.typography.bodySmall)
                        Text("${if (isPs) "کارونه:" else "Uses:"} ${im.uses.get(lang)}", style = MaterialTheme.typography.bodySmall)
                        Text("${if (isPs) "محدودیت:" else "Limits:"} ${im.limitations.get(lang)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("${if (isPs) "خوندیتوب:" else "Safety:"} ${im.safety.get(lang)}", style = MaterialTheme.typography.bodySmall, color = MedCrimson, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
fun DictionaryScreen(lang: AppLanguage, onBack: () -> Unit, onToggleLang: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    var q by remember { mutableStateOf("") }
    val filtered = NursingLabEquipmentData.dictionary.filter {
        q.isBlank() || it.termEn.contains(q, true) || it.termPs.contains(q, true) || it.definition.en.contains(q, true)
    }
    Scaffold(topBar = { AcademyTopBar(if (isPs) "بایلینګوال طبي قاموس" else "Bilingual Medical Dictionary", "${filtered.size} terms", lang, onBack, onToggleLang) }) { pad ->
        Column(Modifier.fillMaxSize().padding(pad)) {
            OutlinedTextField(
                value = q, onValueChange = { q = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text(if (isPs) "پښتو یا انګلیسي اصطلاح ولټوئ..." else "Search Pashto or English term...") },
                singleLine = true, shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filtered, key = { it.id }) { d ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(if (isPs) d.termPs else d.termEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                PillBadge(d.category.get(lang))
                            }
                            Text("${if (isPs) d.termEn else d.termPs}  •  /${d.pronunciation}/", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Text(d.definition.get(lang), style = MaterialTheme.typography.bodySmall)
                            Text("${if (isPs) "اړوند:" else "Related:"} ${d.relatedTerms}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
