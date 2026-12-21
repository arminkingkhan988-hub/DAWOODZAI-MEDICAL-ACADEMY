package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.DosageSafetyCalculator
import com.example.data.content.DrugInteractionEngine
import com.example.data.content.MedicineProfileBuilder
import com.example.data.db.MedicineEntity
import com.example.data.db.MedicineFavoriteEntity
import com.example.data.db.MedicineProgressEntity
import com.example.data.db.MedicineQuizAttemptEntity
import com.example.data.db.MedicineRecentViewEntity
import com.example.data.model.DosageCalcResult
import com.example.data.model.InteractionSeverity
import com.example.data.model.MedicineCategoryCode
import com.example.ui.components.MechanismActionDiagram
import com.example.ui.components.MedicationFiveRightsCard
import com.example.ui.components.PharmacokineticsCurveDiagram
import com.example.ui.components.PharmacologyDiagramBadge
import com.example.ui.components.RoutesBioavailabilityDiagram

private enum class CalcMode(val labelEn: String, val labelPs: String) {
    MG_TO_MCG("mg → mcg", "mg → mcg"),
    MCG_TO_MG("mcg → mg", "mcg → mg"),
    G_TO_MG("g → mg", "g → mg"),
    MG_TO_ML("mg → mL", "mg → mL"),
    MG_PER_KG("mg/kg", "mg/kg"),
    IV_RATE("IV Rate", "IV سرعت"),
    CONCENTRATION("Conc.", "غلظت")
}

@Composable
fun DosageCalculatorTab(isPashto: Boolean) {
    var mode by remember { mutableStateOf(CalcMode.MG_TO_ML) }
    var v1 by remember { mutableStateOf("250") }
    var v2 by remember { mutableStateOf("125") }
    var v3 by remember { mutableStateOf("5") }
    var isHighAlert by remember { mutableStateOf(false) }

    val result: DosageCalcResult = remember(mode, v1, v2, v3, isHighAlert) {
        val n1 = v1.toDoubleOrNull() ?: -1.0
        val n2 = v2.toDoubleOrNull() ?: -1.0
        val n3 = v3.toDoubleOrNull() ?: -1.0
        when (mode) {
            CalcMode.MG_TO_MCG -> DosageSafetyCalculator.mgToMcg(n1)
            CalcMode.MCG_TO_MG -> DosageSafetyCalculator.mcgToMg(n1)
            CalcMode.G_TO_MG -> DosageSafetyCalculator.gToMg(n1)
            CalcMode.MG_TO_ML -> DosageSafetyCalculator.mgToMl(n1, n2, n3)
            CalcMode.MG_PER_KG -> DosageSafetyCalculator.weightBasedDose(n1, n2, n3.toInt().coerceIn(0, 20), isHighAlert)
            CalcMode.IV_RATE -> DosageSafetyCalculator.ivInfusionRate(n1, n2, n3.toInt())
            CalcMode.CONCENTRATION -> DosageSafetyCalculator.concentrationCalc(n1, n2)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            MedicationFiveRightsCard(isPashto = isPashto)
        }
        item {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalcMode.entries.forEach { m ->
                    FilterChip(
                        selected = mode == m,
                        onClick = {
                            mode = m
                            when (m) {
                                CalcMode.MG_TO_MCG -> { v1 = "0.5" }
                                CalcMode.MCG_TO_MG -> { v1 = "500" }
                                CalcMode.G_TO_MG -> { v1 = "1" }
                                CalcMode.MG_TO_ML -> { v1 = "250"; v2 = "125"; v3 = "5" }
                                CalcMode.MG_PER_KG -> { v1 = "20"; v2 = "15"; v3 = "3" }
                                CalcMode.IV_RATE -> { v1 = "1000"; v2 = "480"; v3 = "20" }
                                CalcMode.CONCENTRATION -> { v1 = "500"; v2 = "10" }
                            }
                        },
                        label = { Text(if (isPashto) m.labelPs else m.labelEn) },
                        modifier = Modifier.testTag("calc_mode_${m.name}")
                    )
                }
            }
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(result.title.get(isPashto), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(result.formula, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)

                    val (l1, l2, l3) = when (mode) {
                        CalcMode.MG_TO_MCG -> Triple("Dose (mg)", null, null)
                        CalcMode.MCG_TO_MG -> Triple("Dose (mcg)", null, null)
                        CalcMode.G_TO_MG -> Triple("Mass (g)", null, null)
                        CalcMode.MG_TO_ML -> Triple("Ordered dose (mg)", "Stock strength (mg)", "Stock volume (mL)")
                        CalcMode.MG_PER_KG -> Triple("Weight (kg)", "Dose (mg/kg)", "Doses per day (1–12)")
                        CalcMode.IV_RATE -> Triple("Volume (mL)", "Time (minutes)", "Drop factor (10/15/20/60)")
                        CalcMode.CONCENTRATION -> Triple("Mass (mg)", "Volume (mL)", null)
                    }

                    OutlinedTextField(
                        value = v1, onValueChange = { v1 = it },
                        label = { Text(l1) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("calc_input_1")
                    )
                    if (l2 != null) {
                        OutlinedTextField(
                            value = v2, onValueChange = { v2 = it },
                            label = { Text(l2) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("calc_input_2")
                        )
                    }
                    if (l3 != null) {
                        OutlinedTextField(
                            value = v3, onValueChange = { v3 = it },
                            label = { Text(l3) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("calc_input_3")
                        )
                    }
                    if (mode == CalcMode.MG_PER_KG) {
                        FilterChip(
                            selected = isHighAlert,
                            onClick = { isHighAlert = !isHighAlert },
                            label = { Text(if (isPashto) "لوړ خطر لرونکی درمل (High-Alert)" else "High-Alert Medication Double-Check") },
                            leadingIcon = { Icon(Icons.Filled.Warning, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        )
                    }
                }
            }
        }
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (result.isValid) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f)
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().testTag("calc_result_card")
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "${result.resultFormatted} ${result.unit}".trim(),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    result.steps.forEach { step ->
                        Text(step, style = MaterialTheme.typography.bodySmall)
                    }
                    result.warnings.forEach { w ->
                        Surface(
                            color = Color(0xFFFEF2F2),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Color(0xFFFCA5A5))
                        ) {
                            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Filled.Warning, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(w.get(isPashto), style = MaterialTheme.typography.bodySmall, color = Color(0xFF991B1B))
                            }
                        }
                    }
                    HorizontalDivider()
                    Text(result.disclaimer.get(isPashto), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun DrugInteractionsTab(isPashto: Boolean, initialDrugA: String = "") {
    var drugA by remember { mutableStateOf(initialDrugA) }
    var drugB by remember { mutableStateOf("") }
    var libraryQuery by remember { mutableStateOf("") }

    val pairMatches = remember(drugA, drugB) {
        if (drugA.isNotBlank() && drugB.isNotBlank()) DrugInteractionEngine.checkPair(drugA, drugB)
        else emptyList()
    }
    val rules = remember(libraryQuery) { DrugInteractionEngine.searchRules(libraryQuery) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        if (isPashto) "د دوو درملو تعامل وګورئ" else "Check Two Medicines / Food / Alcohol",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedTextField(
                        value = drugA, onValueChange = { drugA = it },
                        label = { Text(if (isPashto) "لومړی درمل (مثال: warfarin)" else "First agent (e.g., warfarin)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("interaction_drug_a")
                    )
                    OutlinedTextField(
                        value = drugB, onValueChange = { drugB = it },
                        label = { Text(if (isPashto) "دویم درمل/خواړه (مثال: ibuprofen, alcohol)" else "Second agent / food (e.g., ibuprofen, grapefruit)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("interaction_drug_b")
                    )
                    if (drugA.isNotBlank() && drugB.isNotBlank()) {
                        if (pairMatches.isEmpty()) {
                            Text(
                                if (isPashto) "په آفلاین ۳۰ قواعدو کې تعامل ونه موندل شو — د نسخې مخکې تل FDA/BNF وګورئ."
                                else "No match in the 30 offline curated rules. Absence of match does NOT guarantee safety — always verify via FDA DailyMed / BNF.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            pairMatches.forEach { r -> InteractionRuleCard(r, isPashto) }
                        }
                    }
                }
            }
        }
        item {
            OutlinedTextField(
                value = libraryQuery, onValueChange = { libraryQuery = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                label = { Text(if (isPashto) "په تعاملاتو کې لټون (${rules.size})" else "Search curated rules (${rules.size})") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("interaction_search")
            )
        }
        items(rules, key = { it.id }) { rule ->
            InteractionRuleCard(rule, isPashto)
        }
    }
}

@Composable
private fun InteractionRuleCard(rule: com.example.data.model.DrugInteractionRule, isPashto: Boolean) {
    val (bg, fg) = when (rule.severity) {
        InteractionSeverity.CONTRAINDICATED -> Color(0xFFFEF2F2) to Color(0xFFB91C1C)
        InteractionSeverity.MAJOR -> Color(0xFFFFF7ED) to Color(0xFFC2410C)
        InteractionSeverity.MODERATE -> Color(0xFFFEFCE8) to Color(0xFFA16207)
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = bg),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.35f)),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("${rule.drugADisplay} + ${rule.drugBDisplay}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = fg, modifier = Modifier.weight(1f))
                Surface(shape = RoundedCornerShape(50), color = fg.copy(alpha = 0.14f)) {
                    Text(if (isPashto) rule.severity.labelPs else rule.severity.labelEn, style = MaterialTheme.typography.labelSmall, color = fg, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                }
            }
            Text("${if (isPashto) "میکانیزم:" else "Mechanism:"} ${rule.mechanism.get(isPashto)}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF1F2937))
            Text("${if (isPashto) "خطر:" else "Risk:"} ${rule.clinicalRisk.get(isPashto)}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = fg)
            Text("${if (isPashto) "لارښوونه:" else "Action:"} ${rule.recommendation.get(isPashto)}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF1F2937))
            Text("Source: ${rule.referenceOrg}", style = MaterialTheme.typography.labelSmall, color = Color(0xFF475569))
        }
    }
}

@Composable
fun MedicineComparisonTab(
    isPashto: Boolean,
    queryMedicines: suspend (String, String, String, Int, Int) -> List<MedicineEntity>,
    onOpenMedicine: (String) -> Unit
) {
    var searchA by remember { mutableStateOf("amoxicillin") }
    var searchB by remember { mutableStateOf("azithromycin") }
    var medA by remember { mutableStateOf<MedicineEntity?>(null) }
    var medB by remember { mutableStateOf<MedicineEntity?>(null) }
    var hitsA by remember { mutableStateOf<List<MedicineEntity>>(emptyList()) }
    var hitsB by remember { mutableStateOf<List<MedicineEntity>>(emptyList()) }

    LaunchedEffect(searchA) {
        hitsA = queryMedicines("ALL", "", searchA, 6, 0)
        if (medA == null && hitsA.isNotEmpty()) medA = hitsA.first()
    }
    LaunchedEffect(searchB) {
        hitsB = queryMedicines("ALL", "", searchB, 6, 0)
        if (medB == null && hitsB.isNotEmpty()) medB = hitsB.first()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.CompareArrows, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(if (isPashto) "د دوو درملو مخامخ پرتله" else "Side-by-Side Medicine Comparison", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(value = searchA, onValueChange = { searchA = it }, label = { Text("Medicine A") }, singleLine = true)
                    hitsA.take(3).forEach { m ->
                        Surface(
                            color = if (medA?.id == m.id) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth().clickable { medA = m }
                        ) {
                            Text(m.genericName, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp))
                        }
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(value = searchB, onValueChange = { searchB = it }, label = { Text("Medicine B") }, singleLine = true)
                    hitsB.take(3).forEach { m ->
                        Surface(
                            color = if (medB?.id == m.id) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth().clickable { medB = m }
                        ) {
                            Text(m.genericName, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp))
                        }
                    }
                }
            }
        }
        if (medA != null && medB != null) {
            val a = medA!!
            val b = medB!!
            val rows = listOf(
                Triple(if (isPashto) "نوم" else "Generic Name", a.genericName, b.genericName),
                Triple(if (isPashto) "ډله" else "Category", MedicineCategoryCode.fromCode(a.categoryCode).let { if (isPashto) it.labelPs else it.labelEn }, MedicineCategoryCode.fromCode(b.categoryCode).let { if (isPashto) it.labelPs else it.labelEn }),
                Triple(if (isPashto) "کلاس" else "Drug Class", a.drugClass, b.drugClass),
                Triple("ATC", a.atcCode.ifBlank { "—" }, b.atcCode.ifBlank { "—" }),
                Triple(if (isPashto) "لارې" else "Routes", a.routes.ifBlank { "Verify" }, b.routes.ifBlank { "Verify" }),
                Triple(if (isPashto) "شکلونه" else "Forms", a.forms.ifBlank { "Verify" }, b.forms.ifBlank { "Verify" }),
                Triple("High-Alert", if (a.isHighAlert) "YES ⚠️" else "Standard", if (b.isHighAlert) "YES ⚠️" else "Standard"),
                Triple("Boxed Warning", if (a.hasBlackBoxWarning) "YES" else "Verify label", if (b.hasBlackBoxWarning) "YES" else "Verify label"),
                Triple(if (isPashto) "موارد" else "Indications", if (isPashto) a.indicationsPs else a.indicationsEn, if (isPashto) b.indicationsPs else b.indicationsEn)
            )
            items(rows) { (label, valA, valB) ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(valA, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                            Text(valB, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = { onOpenMedicine(a.id) }, modifier = Modifier.weight(1f)) {
                        Text(if (isPashto) "A پرانیزئ" else "Open A", maxLines = 1)
                    }
                    OutlinedButton(onClick = { onOpenMedicine(b.id) }, modifier = Modifier.weight(1f)) {
                        Text(if (isPashto) "B پرانیزئ" else "Open B", maxLines = 1)
                    }
                }
            }
        }
    }
}

@Composable
fun NursingSafetyTab(isPashto: Boolean) {
    val checklists = listOf(
        Triple(
            if (isPashto) "د ورکولو مخکې چک (Pre-Administration)" else "Pre-Administration Safety Checks",
            if (isPashto) "د ناروغ ۲ هویت تایید • د حساسیت تاریخچه • حیاتي نښې (BP, HR, SpO2, RR) • اړین لابراتوار (eGFR, K+, INR, Glucose) • د حمل حالت • د ۵ حقونو تطبیق."
            else "Verify 2 patient identifiers • Screen drug/food allergies • Check baseline vitals (BP, HR, RR, SpO2, Temp) • Review key labs (eGFR, LFTs, K+, INR, Glucose) • Pregnancy/lactation screen • Execute all 5 Rights.",
            Color(0xFF1D4ED8)
        ),
        Triple(
            if (isPashto) "د ورکولو پر مهال (During Administration)" else "During Administration Vigilance",
            if (isPashto) "د لوړ خطر درملو (انسولین، هیپارین، اپیویډ، KCl) خپلواک ۲ ځله چک • د IV رګ پاکوالی او سرعت چک • د نوم/غلظت لوړ لوستل (LASA مخنیوی)."
            else "Independent 2-nurse double-check for High-Alert drugs (insulins, heparin, opioids, IV electrolytes, chemo) • Inspect IV patency/extravasation & pump rate • Read generic name + concentration aloud (LASA prevention).",
            Color(0xFFBE123C)
        ),
        Triple(
            if (isPashto) "د ورکولو وروسته څارنه (Post-Administration)" else "Post-Administration Monitoring & Escalation",
            if (isPashto) "سمدلاسه ثبت (نوم، دوز، لاره، وخت) • د فوري حساسیت څارنه (۱۵–۳۰ دقیقې) • د درد/تبه/فشار/شکر ځواب • د خطرناکو نښو ژر راپور ورکول."
            else "Document immediately (drug, dose, route, time, site) • Watch 15–30 min for anaphylaxis/infusion reactions • Reassess target symptom (pain, BP, glucose, fever) • Escalate red flags immediately.",
            Color(0xFF047857)
        ),
        Triple(
            if (isPashto) "د پښتورګو، ځیګر او ماشومانو خوندیتوب" else "Renal, Hepatic & Pediatric Safeguards",
            if (isPashto) "هېڅکله د ماشومانو دوز مه اټکلوئ — وزن (kg) او اعظمي ورځنی حد وګورئ. په CKD/ځیګر ناکامۍ کې د دوز تنظیم له معتبرې سرچینې تایید کړئ."
            else "Never guess pediatric doses — verify accurate kg weight, mg/kg calculation, and hard max adult cap. Always adjust renally/hepatically cleared drugs using authoritative eGFR/Child-Pugh references.",
            Color(0xFFB45309)
        )
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { MedicationFiveRightsCard(isPashto) }
        items(checklists) { (title, body, col) ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, col.copy(alpha = 0.35f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Filled.Shield, contentDescription = null, tint = col, modifier = Modifier.size(22.dp))
                    Spacer(Modifier.width(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = col)
                        Text(body, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
fun DiagramsGalleryTab(isPashto: Boolean) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { PharmacologyDiagramBadge(isPashto) }
        item { MechanismActionDiagram("CELL_WALL", "Beta-Lactam", isPashto) }
        item { MechanismActionDiagram("RECEPTOR", "Agonist/Blocker", isPashto) }
        item { MechanismActionDiagram("ION_CHANNEL", "Ca2+/Na+ Drug", isPashto) }
        item { PharmacokineticsCurveDiagram("ORAL_STANDARD", isPashto) }
        item { PharmacokineticsCurveDiagram("IV_BOLUS", isPashto) }
        item { RoutesBioavailabilityDiagram(isPashto) }
        item { MedicationFiveRightsCard(isPashto) }
    }
}

@Composable
fun CategoryQuizTab(
    isPashto: Boolean,
    queryMedicines: suspend (String, String, String, Int, Int) -> List<MedicineEntity>,
    onSaveQuizAttempt: (String, String, Int, Int) -> Unit
) {
    var selectedCat by remember { mutableStateOf(MedicineCategoryCode.ANTIBIOTICS) }
    var activeMed by remember { mutableStateOf<MedicineEntity?>(null) }
    var qIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOpt by remember { mutableIntStateOf(-1) }
    var finished by remember { mutableStateOf(false) }

    LaunchedEffect(selectedCat) {
        activeMed = queryMedicines(selectedCat.name, "", "", 1, 0).firstOrNull()
        qIndex = 0; score = 0; selectedOpt = -1; finished = false
    }

    val profile = remember(activeMed) { activeMed?.let { MedicineProfileBuilder.buildProfile(it) } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(if (isPashto) "د ډلې له مخې فارماکولوژي ازموینه" else "Category Pharmacology Practice Quiz", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MedicineCategoryCode.entries.take(12).forEach { cat ->
                    FilterChip(
                        selected = selectedCat == cat,
                        onClick = { selectedCat = cat },
                        label = { Text(if (isPashto) cat.labelPs else cat.labelEn, maxLines = 1) }
                    )
                }
            }
        }
        if (profile != null && !finished) {
            val q = profile.quizzes[qIndex]
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("${profile.genericName} • Q${qIndex + 1}/${profile.quizzes.size} (${q.categoryTag})", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text(q.question.get(isPashto), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        q.options.forEachIndexed { idx, opt ->
                            val isSelected = selectedOpt == idx
                            val isCorrect = idx == q.correctIndex
                            val bg = when {
                                selectedOpt == -1 -> MaterialTheme.colorScheme.surfaceContainerLow
                                isCorrect -> Color(0xFFDCFCE7)
                                isSelected -> Color(0xFFFEE2E2)
                                else -> MaterialTheme.colorScheme.surfaceContainerLow
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = bg,
                                border = BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth().clickable(enabled = selectedOpt == -1) {
                                    selectedOpt = idx
                                    if (idx == q.correctIndex) score++
                                }
                            ) {
                                Text(opt.get(isPashto), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                            }
                        }
                        if (selectedOpt != -1) {
                            Text(q.explanation.get(isPashto), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            Button(
                                onClick = {
                                    if (qIndex + 1 < profile.quizzes.size) {
                                        qIndex++; selectedOpt = -1
                                    } else {
                                        finished = true
                                        onSaveQuizAttempt(profile.medicineId, selectedCat.name, score, profile.quizzes.size)
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().testTag("pharma_quiz_next_btn")
                            ) {
                                Text(if (qIndex + 1 < profile.quizzes.size) (if (isPashto) "بله پوښتنه" else "Next Question") else (if (isPashto) "پایلې خوندي کړئ" else "Finish & Save Score"))
                            }
                        }
                    }
                }
            }
        } else if (profile != null && finished) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(36.dp))
                        Text(if (isPashto) "ستاسو نمره: $score / ${profile.quizzes.size}" else "Score Saved: $score / ${profile.quizzes.size}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Button(onClick = { qIndex = 0; score = 0; selectedOpt = -1; finished = false }) {
                            Text(if (isPashto) "بیا هڅه وکړئ" else "Practice Again")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PharmacologyProgressTab(
    isPashto: Boolean,
    favorites: List<MedicineFavoriteEntity>,
    progress: List<MedicineProgressEntity>,
    quizAttempts: List<MedicineQuizAttemptEntity>,
    recentViews: List<MedicineRecentViewEntity>,
    onOpenMedicine: (String) -> Unit
) {
    val completed = remember(progress) { progress.filter { it.completed } }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatChipCard(if (isPashto) "بشپړ شوي" else "Completed", "${completed.size}", Icons.Filled.CheckCircle, Color(0xFF047857), Modifier.weight(1f))
                StatChipCard(if (isPashto) "خوښ شوي" else "Favorites", "${favorites.size}", Icons.Filled.Bookmark, Color(0xFFB45309), Modifier.weight(1f))
                StatChipCard(if (isPashto) "ازموینې" else "Quizzes", "${quizAttempts.size}", Icons.Filled.Quiz, Color(0xFF1D4ED8), Modifier.weight(1f))
            }
        }
        if (favorites.isNotEmpty()) {
            item { Text(if (isPashto) "خوښ شوي درمل" else "Favorite Medicines", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold) }
            items(favorites.take(15), key = { it.medicineId }) { f ->
                SimpleMedLinkRow(f.genericName, f.categoryCode, isPashto) { onOpenMedicine(f.medicineId) }
            }
        }
        if (recentViews.isNotEmpty()) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Filled.History, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text(if (isPashto) "تازه لوستل شوي" else "Recently Viewed", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
            }
            items(recentViews.take(15), key = { "rv_${it.medicineId}" }) { rv ->
                SimpleMedLinkRow(rv.genericName, rv.categoryCode, isPashto) { onOpenMedicine(rv.medicineId) }
            }
        }
        if (quizAttempts.isNotEmpty()) {
            item { Text(if (isPashto) "د ازموینو تاریخچه" else "Quiz Attempt History", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold) }
            items(quizAttempts.take(15), key = { "qa_${it.id}" }) { qa ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(qa.medicineId.replace("med_", "").replaceFirstChar { it.uppercase() }, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Text("${qa.score}/${qa.total}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatChipCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}

@Composable
private fun SimpleMedLinkRow(genericName: String, categoryCode: String, isPashto: Boolean, onClick: () -> Unit) {
    val cat = MedicineCategoryCode.fromCode(categoryCode)
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    ) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(genericName, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Text(if (isPashto) cat.labelPs else cat.labelEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}
