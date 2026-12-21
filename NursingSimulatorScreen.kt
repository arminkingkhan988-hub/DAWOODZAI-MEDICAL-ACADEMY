package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.NursingSimulatorLogic
import com.example.data.model.BiText
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedAmber
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedCrimsonSoft
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedEmeraldSoft
import kotlin.math.roundToInt

private enum class SimModule(val id: String, val label: BiText) {
    BP("sim_bp", BiText("Blood Pressure", "فشار")),
    PULSE("sim_pulse", BiText("Pulse Rate", "نبض")),
    RR("sim_rr", BiText("Resp. Rate", "تنفس")),
    TEMP("sim_temp", BiText("Temperature", "تودوخه")),
    SPO2("sim_spo2", BiText("SpO₂", "اکسیجن")),
    ABCDE("sim_abcde", BiText("ABCDE Assess", "ABCDE ارزونه"))
}

@Composable
fun NursingSimulatorScreen(
    lang: AppLanguage,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onMarkPracticeDone: (String, String, String) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    var active by remember { mutableStateOf(SimModule.BP) }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "د نرسنګ مهارتونو شبیه‌ساز" else "Nursing Skills Simulator",
                subtitle = if (isPs) "۶ تعلیمي عملي تمرینونه" else "6 educational practice labs",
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
                        "یوازې تعلیمي شبیه‌ساز! دا تمرینونه هیڅکله د استاد تر څارنې لاندې ریښتیني کلینیکي تمرین بدیل نه دي."
                    else
                        "EDUCATIONAL SIMULATION ONLY — NOT a diagnostic tool and NOT a substitute for supervised clinical practice."
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(SimModule.entries) { sim ->
                        val isDone = completedIds.contains("SIMULATOR:${sim.id}")
                        FilterChip(
                            selected = active == sim,
                            onClick = { active = sim },
                            leadingIcon = if (isDone) {
                                { Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MedEmeraldDark, modifier = Modifier.size(16.dp)) }
                            } else null,
                            label = { Text(sim.label.get(lang)) },
                            modifier = Modifier.testTag("sim_tab_${sim.id}")
                        )
                    }
                }
            }

            item {
                when (active) {
                    SimModule.BP -> BpSimulatorCard(lang) { onMarkPracticeDone(active.id, "BP Simulation", "د فشار شبیه‌ساز") }
                    SimModule.PULSE -> PulseSimulatorCard(lang) { onMarkPracticeDone(active.id, "Pulse Simulation", "د نبض شبیه‌ساز") }
                    SimModule.RR -> RespSimulatorCard(lang) { onMarkPracticeDone(active.id, "Respiratory Rate Simulation", "د تنفس شبیه‌ساز") }
                    SimModule.TEMP -> TempSimulatorCard(lang) { onMarkPracticeDone(active.id, "Temperature Simulation", "د تودوخې شبیه‌ساز") }
                    SimModule.SPO2 -> Spo2SimulatorCard(lang) { onMarkPracticeDone(active.id, "SpO2 Simulation", "د SpO2 شبیه‌ساز") }
                    SimModule.ABCDE -> AbcdeSimulatorCard(lang) { onMarkPracticeDone(active.id, "ABCDE Patient Assessment", "د ABCDE ارزونه") }
                }
            }
        }
    }
}

@Composable
private fun SimFeedbackBox(result: NursingSimulatorLogic.Classification, lang: AppLanguage) {
    val bg = if (result.isAlert) MedCrimsonSoft else MedEmeraldSoft
    val fg = if (result.isAlert) MedCrimson else MedEmeraldDark
    Surface(shape = RoundedCornerShape(12.dp), color = bg, border = BorderStroke(1.dp, fg.copy(alpha = 0.5f)), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(result.label.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = fg)
            Text(result.feedback.get(lang), style = MaterialTheme.typography.bodySmall, color = Color(0xFF0F172A))
        }
    }
}

@Composable
private fun MarkDoneButton(lang: AppLanguage, onClick: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(48.dp).testTag("sim_mark_done")) {
        Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.size(8.dp))
        Text(if (isPs) "تمرین بشپړ ثبت کړئ" else "Record Practice Completed")
    }
}

@Composable
private fun BpSimulatorCard(lang: AppLanguage, onComplete: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    var sbp by remember { mutableFloatStateOf(118f) }
    var dbp by remember { mutableFloatStateOf(76f) }
    var smallCuff by remember { mutableStateOf(false) }
    val result = NursingSimulatorLogic.classifyBloodPressure(sbp.roundToInt(), dbp.roundToInt(), smallCuff)

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (isPs) "د وینې فشار اندازه کولو شبیه‌ساز" else "Blood Pressure Measurement Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${sbp.roundToInt()} / ${dbp.roundToInt()} mmHg", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(if (isPs) "سیسټولیک (Korotkoff Phase I — لومړی غږ)" else "Systolic (Korotkoff Phase I — first sound)", style = MaterialTheme.typography.labelSmall)
            Slider(value = sbp, onValueChange = { sbp = it.coerceAtLeast(dbp + 10f) }, valueRange = 70f..210f)
            Text(if (isPs) "ډایسټولیک (Korotkoff Phase V — غږ ورکېدل)" else "Diastolic (Korotkoff Phase V — silence)", style = MaterialTheme.typography.labelSmall)
            Slider(value = dbp, onValueChange = { dbp = it.coerceAtMost(sbp - 10f) }, valueRange = 40f..140f)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text(if (isPs) "د تېروتنې ازموینه: کاف ډېر کوچنی دی" else "Error sim: Cuff too small for arm", style = MaterialTheme.typography.bodySmall)
                Switch(checked = smallCuff, onCheckedChange = { smallCuff = it })
            }
            SimFeedbackBox(result, lang)
            MarkDoneButton(lang, onComplete)
        }
    }
}

@Composable
private fun PulseSimulatorCard(lang: AppLanguage, onComplete: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    var bpm by remember { mutableFloatStateOf(78f) }
    var irregular by remember { mutableStateOf(false) }
    var tapCount by remember { mutableIntStateOf(0) }
    var firstTapMs by remember { mutableLongStateOf(0L) }
    var tappedBpm by remember { mutableStateOf<Int?>(null) }

    val activeBpm = tappedBpm ?: bpm.roundToInt()
    val result = NursingSimulatorLogic.classifyPulse(activeBpm, irregular)

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (isPs) "د نبض شمېرلو شبیه‌ساز" else "Radial Pulse Counter Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("$activeBpm bpm", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MedCrimson)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        val now = System.currentTimeMillis()
                        if (tapCount == 0 || now - firstTapMs > 15000L) {
                            firstTapMs = now; tapCount = 1; tappedBpm = null
                        } else {
                            tapCount++
                            val elapsedMin = (now - firstTapMs) / 60000.0
                            if (elapsedMin > 0.015) tappedBpm = ((tapCount - 1) / elapsedMin).roundToInt().coerceIn(30, 220)
                        }
                    },
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Filled.Favorite, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(6.dp))
                    Text(if (isPs) "ټپ کړئ ($tapCount)" else "Tap Beat ($tapCount)")
                }
                OutlinedButton(
                    onClick = { tapCount = 0; firstTapMs = 0L; tappedBpm = null },
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Reset")
                }
            }
            Text(if (isPs) "یا مستقیم سلایډر وکاروئ:" else "Or adjust simulated rate directly:", style = MaterialTheme.typography.labelSmall)
            Slider(value = bpm, onValueChange = { tappedBpm = null; bpm = it }, valueRange = 35f..170f)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text(if (isPs) "بې نظمه رېتم (پوره ۶۰ ثانیې وشمېرئ!)" else "Irregular rhythm (count full 60 sec!)", style = MaterialTheme.typography.bodySmall)
                Switch(checked = irregular, onCheckedChange = { irregular = it })
            }
            SimFeedbackBox(result, lang)
            MarkDoneButton(lang, onComplete)
        }
    }
}

@Composable
private fun RespSimulatorCard(lang: AppLanguage, onComplete: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    var rr by remember { mutableFloatStateOf(16f) }
    val result = NursingSimulatorLogic.classifyRespiratoryRate(rr.roundToInt())

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (isPs) "د تنفس کچې شبیه‌ساز" else "Respiratory Rate Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${rr.roundToInt()} / min", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(
                if (isPs) "لارښوونه: د ناروغ سینه له خبرولو پرته د ۳۰ ثانیو لپاره وشمېرئ × ۲ (که بې نظمه وي پوره ۶۰ ثانیې)."
                else "Tip: Count chest rises discreetly for 30 sec × 2 (or full 60 sec if irregular/abnormal).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Slider(value = rr, onValueChange = { rr = it }, valueRange = 6f..40f)
            SimFeedbackBox(result, lang)
            MarkDoneButton(lang, onComplete)
        }
    }
}

@Composable
private fun TempSimulatorCard(lang: AppLanguage, onComplete: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    var temp by remember { mutableFloatStateOf(36.9f) }
    var route by remember { mutableStateOf(NursingSimulatorLogic.TempRoute.ORAL) }
    val result = NursingSimulatorLogic.classifyTemperature(temp, route)

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (isPs) "د تودوخې اندازه کولو شبیه‌ساز" else "Temperature & Route Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${"%.1f".format(temp)} °C", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MedAmber)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(NursingSimulatorLogic.TempRoute.entries) { r ->
                    FilterChip(selected = route == r, onClick = { route = r }, label = { Text(r.label.get(lang)) })
                }
            }
            Text(route.offsetNote.get(lang), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Slider(value = temp, onValueChange = { temp = it }, valueRange = 33.5f..41.5f)
            SimFeedbackBox(result, lang)
            MarkDoneButton(lang, onComplete)
        }
    }
}

@Composable
private fun Spo2SimulatorCard(lang: AppLanguage, onComplete: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    var spo2 by remember { mutableFloatStateOf(97f) }
    var copd by remember { mutableStateOf(false) }
    var artifact by remember { mutableStateOf(false) }
    val result = NursingSimulatorLogic.classifySpo2(spo2.roundToInt(), copd, artifact)

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (isPs) "د اکسیجن (SpO₂) شبیه‌ساز" else "Pulse Oximetry (SpO₂) Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${spo2.roundToInt()}%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color(0xFF0284C7))
            Slider(value = spo2, onValueChange = { spo2 = it }, valueRange = 75f..100f)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text(if (isPs) "د COPD هدف (۸۸–۹۲٪)" else "Known COPD CO₂-retainer target (88–92%)", style = MaterialTheme.typography.bodySmall)
                Switch(checked = copd, onCheckedChange = { copd = it })
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text(if (isPs) "د تېروتنې ازموینه: یخې ګوتې / نوک رنګ" else "Artifact sim: cold hands / dark nail polish", style = MaterialTheme.typography.bodySmall)
                Switch(checked = artifact, onCheckedChange = { artifact = it })
            }
            SimFeedbackBox(result, lang)
            MarkDoneButton(lang, onComplete)
        }
    }
}

@Composable
private fun AbcdeSimulatorCard(lang: AppLanguage, onComplete: () -> Unit) {
    val isPs = lang == AppLanguage.PS
    val items = remember {
        listOf(
            "A" to BiText("Airway: Check speech, obstruction, stridor & C-spine", "هوايي لاره: خبرې، بندښت، غږ او غاړه وګورئ"),
            "B" to BiText("Breathing: Count RR, SpO2, symmetry & auscultate lungs", "تنفس: کچه، SpO2، او سږو غږونه وګورئ"),
            "C" to BiText("Circulation: Pulse, BP, cap refill, bleeding & IV access", "دوران: نبض، فشار، خونریزي او IV چک کړئ"),
            "D" to BiText("Disability: AVPU/GCS, pupils & bedside BLOOD GLUCOSE", "عصبي: هوښ، سترګو کسو او د وینې شکر وګورئ"),
            "E" to BiText("Exposure: Temperature, rashes/injury while preventing hypothermia", "مکمل کتل: تودوخه، داغونه/ټپونه او ګرم ساتل")
        )
    }
    var checked by remember { mutableStateOf(setOf<String>()) }
    val result = NursingSimulatorLogic.scoreAbcdeChecklist(checked.size, items.size)

    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(if (isPs) "د ناروغ منظم ABCDE ارزونې تمرین" else "Structured ABCDE Patient Assessment", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            items.forEach { (key, text) ->
                val isChecked = key in checked
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = { c -> checked = if (c) checked + key else checked - key }
                    )
                    Text("$key — ${text.get(lang)}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                }
            }
            SimFeedbackBox(result, lang)
            MarkDoneButton(lang, onComplete)
        }
    }
}
