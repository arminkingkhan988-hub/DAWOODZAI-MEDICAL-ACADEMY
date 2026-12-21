package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.QuizAndEcgData
import com.example.data.model.EcgRhythmType
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.AnimatedPatientWave
import com.example.ui.components.EcgGraphStrip
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.MonitorBg
import com.example.ui.theme.MonitorEcgGreen
import com.example.ui.theme.MonitorNibpWhite
import com.example.ui.theme.MonitorRespYellow
import com.example.ui.theme.MonitorSpo2Cyan
import com.example.ui.theme.MonitorTempAmber

private data class MonitorPreset(
    val labelEn: String, val labelPs: String,
    val rhythm: EcgRhythmType, val hr: Float, val spo2: Float, val rr: Float, val nibp: String, val temp: String
)

@Composable
fun VitalSignsMonitorScreen(
    lang: AppLanguage,
    onBack: () -> Unit,
    onToggleLang: () -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val presets = listOf(
        MonitorPreset("Normal Adult", "عادي لوی سړی", EcgRhythmType.NORMAL_SINUS, 76f, 98f, 16f, "118/76", "36.8"),
        MonitorPreset("Tachycardia / Fever", "تبه / چټک زړه", EcgRhythmType.SINUS_TACHY, 124f, 95f, 24f, "108/68", "39.1"),
        MonitorPreset("Bradycardia", "ورو ضربان", EcgRhythmType.SINUS_BRADY, 46f, 97f, 14f, "112/70", "36.4"),
        MonitorPreset("Atrial Fib", "ایټریل فایبریلیشن", EcgRhythmType.AFIB, 112f, 94f, 20f, "104/66", "37.0"),
        MonitorPreset("Hypoxia / Asthma", "اکسیجن کموالی", EcgRhythmType.SINUS_TACHY, 118f, 87f, 29f, "126/82", "37.2")
    )

    var selectedPreset by remember { mutableStateOf(presets.first()) }
    var hr by remember { mutableFloatStateOf(76f) }
    var spo2 by remember { mutableFloatStateOf(98f) }
    var rr by remember { mutableFloatStateOf(16f) }
    var isRunning by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "حیاتي نښې او مانیتور" else "Vital Signs & Monitor",
                subtitle = if (isPs) "تعلیمي شبیه ساز" else "Interactive Educational Simulator",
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
                        "یوازې تعلیمي شبیه ساز دی — دا لوستل د رښتیني ناروغ د څارنې لپاره نه دي!"
                    else
                        "EDUCATIONAL SIMULATION ONLY — NOT FOR REAL PATIENT MONITORING OR DIAGNOSIS.",
                    isEmergency = true
                )
            }

            // Preset Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(presets) { preset ->
                        FilterChip(
                            selected = selectedPreset == preset,
                            onClick = {
                                selectedPreset = preset
                                hr = preset.hr
                                spo2 = preset.spo2
                                rr = preset.rr
                            },
                            label = { Text(if (isPs) preset.labelPs else preset.labelEn) }
                        )
                    }
                }
            }

            // Live Multiparameter Monitor Box
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MonitorBg,
                    border = BorderStroke(1.5.dp, Color(0xFF1E3A4C)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "SIMULATOR • ${selectedPreset.rhythm.label.get(lang).uppercase()}",
                                fontFamily = JetBrainsMono,
                                style = MaterialTheme.typography.labelSmall,
                                color = MonitorEcgGreen,
                                fontWeight = FontWeight.Bold
                            )
                            IconButton(onClick = { isRunning = !isRunning }) {
                                Icon(
                                    if (isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = if (isRunning) "Pause" else "Resume",
                                    tint = Color.White
                                )
                            }
                        }

                        // ECG trace + HR readout
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            EcgGraphStrip(
                                rhythm = selectedPreset.rhythm,
                                heightDp = 82,
                                isLive = isRunning,
                                darkMonitorStyle = true,
                                modifier = Modifier.weight(1f)
                            )
                            Column(horizontalAlignment = Alignment.End) {
                                Text("HR", fontFamily = JetBrainsMono, color = MonitorEcgGreen, fontSize = 11.sp)
                                Text("${hr.toInt()}", fontFamily = JetBrainsMono, color = MonitorEcgGreen, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                Text("bpm", fontFamily = JetBrainsMono, color = MonitorEcgGreen.copy(alpha = 0.7f), fontSize = 10.sp)
                            }
                        }

                        // SpO2 wave + readout
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            AnimatedPatientWave(isSpo2 = true, running = isRunning, rateFactor = (hr / 28f).coerceIn(1.5f, 5f), modifier = Modifier.weight(1f))
                            Column(horizontalAlignment = Alignment.End) {
                                Text("SpO2", fontFamily = JetBrainsMono, color = MonitorSpo2Cyan, fontSize = 11.sp)
                                Text("${spo2.toInt()}%", fontFamily = JetBrainsMono, color = MonitorSpo2Cyan, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        // Resp wave + readout
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            AnimatedPatientWave(isSpo2 = false, running = isRunning, rateFactor = (rr / 8f).coerceIn(1.2f, 4.5f), modifier = Modifier.weight(1f))
                            Column(horizontalAlignment = Alignment.End) {
                                Text("RESP", fontFamily = JetBrainsMono, color = MonitorRespYellow, fontSize = 11.sp)
                                Text("${rr.toInt()}", fontFamily = JetBrainsMono, color = MonitorRespYellow, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        HorizontalDivider(color = Color(0xFF1E3A4C))

                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text("NIBP (mmHg)", fontFamily = JetBrainsMono, color = MonitorNibpWhite.copy(alpha = 0.7f), fontSize = 10.sp)
                                Text(selectedPreset.nibp, fontFamily = JetBrainsMono, color = MonitorNibpWhite, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("TEMP (°C)", fontFamily = JetBrainsMono, color = MonitorTempAmber.copy(alpha = 0.8f), fontSize = 10.sp)
                                Text(selectedPreset.temp, fontFamily = JetBrainsMono, color = MonitorTempAmber, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Interactive Adjustment Controls
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(if (isPs) "د تمرین کنټرولونه" else "Interactive Practice Controls", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Heart Rate: ${hr.toInt()} bpm", style = MaterialTheme.typography.bodySmall)
                        Slider(value = hr, onValueChange = { hr = it }, valueRange = 35f..180f)
                        Text("SpO2: ${spo2.toInt()}%", style = MaterialTheme.typography.bodySmall)
                        Slider(value = spo2, onValueChange = { spo2 = it }, valueRange = 75f..100f)
                        Text("Respiratory Rate: ${rr.toInt()} /min", style = MaterialTheme.typography.bodySmall)
                        Slider(value = rr, onValueChange = { rr = it }, valueRange = 6f..40f)
                    }
                }
            }

            // Normal Reference Table
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(if (isPs) "عادي حیاتي نښې (لویان / ماشومان)" else "Normal Reference Values (Adult / Child / Infant)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        QuizAndEcgData.vitalReferences.forEach { row ->
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(row.parameter.get(lang), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                    Text("${row.adultNormal} ${row.unit}", fontFamily = JetBrainsMono, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                Text(
                                    "${if (isPs) "ماشوم:" else "Child:"} ${row.childNormal}  •  ${if (isPs) "تی خور:" else "Infant:"} ${row.infantNormal} ${row.unit}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                HorizontalDivider(modifier = Modifier.padding(top = 4.dp), color = MaterialTheme.colorScheme.outlineVariant)
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.size(8.dp)) }
        }
    }
}
