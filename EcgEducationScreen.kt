package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.MedicalRefs
import com.example.data.content.QuizAndEcgData
import com.example.data.model.EcgRhythmType
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EcgGraphStrip
import com.example.ui.components.LessonSectionCard
import com.example.ui.components.PillBadge
import com.example.ui.components.ReferenceCard
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedCrimsonSoft
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedEmeraldSoft
import kotlin.math.roundToInt

@Composable
fun EcgEducationScreen(
    lang: AppLanguage,
    onBack: () -> Unit,
    onToggleLang: () -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var selectedRhythm by remember { mutableStateOf(EcgRhythmType.NORMAL_SINUS) }
    var largeBoxes by remember { mutableFloatStateOf(4f) }

    val calcHr = (300f / largeBoxes).roundToInt()

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "د ECG زده کړې مرکز" else "ECG Education Lab",
                subtitle = if (isPs) "۷ ریتمونه + HR محاسبه" else "7 Rhythms + Rate Calculator",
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
                SafetyBanner(
                    text = if (isPs)
                        "خبرداری: د ECG تفسیر مسلکي کلینیکي روزنې ته اړتیا لري او د ډاکټر د تشخیص ځای نه نیسي."
                    else
                        "ECG interpretation requires formal clinical training and must never replace professional diagnosis."
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(EcgRhythmType.entries) { rhythm ->
                        FilterChip(
                            selected = selectedRhythm == rhythm,
                            onClick = { selectedRhythm = rhythm },
                            label = { Text(rhythm.label.get(lang)) }
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        val isEmerg = selectedRhythm == EcgRhythmType.VTACH || selectedRhythm == EcgRhythmType.VFIB || selectedRhythm == EcgRhythmType.STEMI
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(selectedRhythm.label.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            PillBadge(
                                selectedRhythm.urgency.get(lang),
                                containerColor = if (isEmerg) MedCrimsonSoft else MedEmeraldSoft,
                                contentColor = if (isEmerg) MedCrimson else MedEmeraldDark
                            )
                        }
                        EcgGraphStrip(rhythm = selectedRhythm, heightDp = 148, isLive = false, darkMonitorStyle = false)
                        Text("Rate: ${selectedRhythm.hrRange}", fontFamily = JetBrainsMono, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Text(selectedRhythm.description.get(lang), style = MaterialTheme.typography.bodyMedium)
                        Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                            Text(
                                selectedRhythm.keyFeatures.get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }

            // Interactive 300/Boxes Heart Rate Calculator
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            if (isPs) "د ضربان محاسبه کوونکی (300 ÷ غټې خانې)" else "Interactive HR Calculator (300 ÷ Large Boxes)",
                            style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            if (isPs) "د دوو R څپو تر منځ غټې خانې: ${largeBoxes.toInt()}  →  ضربان ≈ $calcHr bpm"
                            else "Large 5mm boxes between R–R: ${largeBoxes.toInt()}  →  Rate ≈ $calcHr bpm",
                            fontFamily = JetBrainsMono, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold
                        )
                        Slider(value = largeBoxes, onValueChange = { largeBoxes = it.roundToInt().toFloat() }, valueRange = 1f..10f, steps = 8)
                    }
                }
            }

            // Electrical Conduction Pathway
            item {
                LessonSectionCard(
                    title = if (isPs) "د زړه برقي لاره" else "Electrical Conduction System",
                    body = if (isPs)
                        "۱. SA Node (اصلي ضربان جوړونکی، ۶۰–۱۰۰)\n۲. AV Node (لنډمهاله ځنډ)\n۳. Bundle of His\n۴. Right & Left Bundle Branches\n۵. Purkinje Fibers (بطنونه پمپ کوي)"
                    else
                        "1. SA Node (natural pacemaker, 60–100 bpm)\n2. AV Node (physiological delay)\n3. Bundle of His\n4. Right & Left Bundle Branches\n5. Purkinje Fibers (rapid ventricular contraction)"
                )
            }

            // Wave Breakdown
            items(QuizAndEcgData.ecgWaves) { w ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        PillBadge(w.code)
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text("${w.title.get(lang)}  (${w.normalDuration})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(w.meaning.get(lang), style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            item { ReferenceCard(MedicalRefs.aha, lang) }
        }
    }
}
