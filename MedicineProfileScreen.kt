package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.content.MedicineProfileBuilder
import com.example.data.db.MedicineEntity
import com.example.ui.components.MechanismActionDiagram
import com.example.ui.components.MedicationFiveRightsCard
import com.example.ui.components.PharmacokineticsCurveDiagram
import com.example.ui.components.PharmacologyDiagramBadge
import com.example.ui.components.RoutesBioavailabilityDiagram

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MedicineProfileScreen(
    medicineId: String,
    isPashto: Boolean,
    isFavorite: Boolean,
    isCompleted: Boolean,
    loadMedicine: suspend (String) -> MedicineEntity?,
    onMarkViewed: (MedicineEntity) -> Unit,
    onToggleFavorite: (MedicineEntity) -> Unit,
    onToggleCompleted: (MedicineEntity) -> Unit,
    onSaveQuizAttempt: (String, String, Int, Int) -> Unit,
    onOpenToolsTab: (Int) -> Unit,
    onToggleLang: () -> Unit,
    onBack: () -> Unit
) {
    var med by remember(medicineId) { mutableStateOf<MedicineEntity?>(null) }
    var loading by remember(medicineId) { mutableStateOf(true) }

    LaunchedEffect(medicineId) {
        loading = true
        val loaded = loadMedicine(medicineId)
        med = loaded
        if (loaded != null) onMarkViewed(loaded)
        loading = false
    }

    val profile = remember(med) { med?.let { MedicineProfileBuilder.buildProfile(it) } }
    val answers = remember(medicineId) { mutableStateMapOf<String, Int>() }
    var quizSubmitted by remember(medicineId) { mutableStateOf(false) }
    var lastScore by remember(medicineId) { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            med?.genericName ?: if (isPashto) "د درملو پروفایل" else "Medicine Profile",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        if (profile != null) {
                            Text(
                                if (isPashto) profile.category.labelPs else profile.category.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("med_profile_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = if (isPashto) "شاته" else "Back")
                    }
                },
                actions = {
                    if (med != null) {
                        IconButton(onClick = { onToggleFavorite(med!!) }, modifier = Modifier.testTag("med_profile_fav")) {
                            Icon(
                                if (isFavorite) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = if (isPashto) "خوښول" else "Favorite",
                                tint = if (isFavorite) Color(0xFFB45309) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(onClick = { onToggleCompleted(med!!) }, modifier = Modifier.testTag("med_profile_complete")) {
                            Icon(
                                if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                contentDescription = if (isPashto) "بشپړ شو" else "Complete",
                                tint = if (isCompleted) Color(0xFF047857) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    IconButton(onClick = onToggleLang) {
                        Icon(Icons.Filled.Language, contentDescription = if (isPashto) "انګلیسي" else "Pashto")
                    }
                }
            )
        }
    ) { padding ->
        if (loading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }
        val p = profile
        if (p == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text(if (isPashto) "درمل ونه موندل شو." else "Medicine not found.")
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Identity & Badges Header
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(p.genericName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text(p.namePs, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                        Text("${p.drugClass} • ATC: ${p.atcCode.ifBlank { "Verify" }}", style = MaterialTheme.typography.bodySmall)
                        if (p.brandNames.isNotBlank()) {
                            Text(
                                "${if (isPashto) "سوداګریز نومونه:" else "Example Brands:"} ${p.brandNames}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            if (p.isCoreDetailed) {
                                Surface(shape = RoundedCornerShape(50), color = Color(0xFFDCFCE7)) {
                                    Text(if (isPashto) "بنسټیز تفصیلي" else "Core Monograph", style = MaterialTheme.typography.labelSmall, color = Color(0xFF166534), fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                            }
                            Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surface) {
                                Text("30 Sections • 5 Qs", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                        }
                    }
                }
            }

            // High-Alert / Black Box Warning Banners
            if (p.isHighAlert || p.hasBlackBoxWarning) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFFFEF2F2),
                        border = BorderStroke(1.dp, Color(0xFFFCA5A5)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Filled.Warning, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                if (p.isHighAlert) {
                                    Text(
                                        if (isPashto) "لوړ خطر لرونکی درمل (High-Alert) — د دوو مسلکي کسانو خپلواک تایید اړین دی."
                                        else "HIGH-ALERT MEDICATION: Independent double-check required before administration.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF991B1B),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                if (p.hasBlackBoxWarning) {
                                    Text(
                                        if (isPashto) "رسمي تور بکس خبرداری (Boxed Warning) لري — حتما د FDA/رسمي لیبل ولولئ."
                                        else "OFFICIAL BOXED WARNING EXISTS — review regulatory prescribing label prior to use.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF7C2D12)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Quick Tool Links
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = { onOpenToolsTab(3) }, modifier = Modifier.weight(1f)) {
                        Text(if (isPashto) "دوز محاسبه" else "Dosage Calc", maxLines = 1)
                    }
                    OutlinedButton(onClick = { onOpenToolsTab(4) }, modifier = Modifier.weight(1f)) {
                        Text(if (isPashto) "تعاملات" else "Interactions", maxLines = 1)
                    }
                    OutlinedButton(onClick = { onOpenToolsTab(5) }, modifier = Modifier.weight(1f)) {
                        Text(if (isPashto) "پرتله" else "Compare", maxLines = 1)
                    }
                }
            }

            // All 30 Bilingual Sections
            items(p.sections, key = { "sec_${it.number}" }) { sec ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        1.dp,
                        if (sec.requiresSourceVerification) Color(0xFFFCD34D) else MaterialTheme.colorScheme.outlineVariant
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "${sec.number}. ${if (isPashto) sec.titlePs else sec.titleEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f)
                            )
                            if (sec.requiresSourceVerification) {
                                Surface(shape = RoundedCornerShape(50), color = Color(0xFFFEF3C7)) {
                                    Text(
                                        if (isPashto) "سرچینه تایید کړئ" else "Verify Source",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF92400E),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            if (isPashto) sec.contentPs else sec.contentEn,
                            style = MaterialTheme.typography.bodySmall
                        )
                        // Show paired terminology helper for key section
                        if (isPashto && sec.contentEn.isNotBlank() && sec.number in listOf(1, 3, 4)) {
                            Text(
                                sec.contentEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Inline 2D Diagrams right after Section 27
                if (sec.number == 27) {
                    Spacer(Modifier.height(8.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        PharmacologyDiagramBadge(isPashto)
                        MechanismActionDiagram(p.category.diagramMode, p.genericName, isPashto)
                        PharmacokineticsCurveDiagram(p.pkCurveType, isPashto)
                        RoutesBioavailabilityDiagram(isPashto)
                        MedicationFiveRightsCard(isPashto)
                    }
                }

                // Inline English-Pashto Terminology Chips after Section 28
                if (sec.number == 28) {
                    Spacer(Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        p.terminology.forEach { term ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                            ) {
                                Text(
                                    "${term.termEn} — ${term.explanationPs}",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Interactive 5-Question Quiz
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("med_profile_quiz_card")
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                if (isPashto) "د پوهې ارزونه (۵ پوښتنې)" else "Knowledge Check (5 Questions)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        p.quizzes.forEachIndexed { idx, q ->
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("${idx + 1}. ${q.question.get(isPashto)}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                q.options.forEachIndexed { oIdx, opt ->
                                    val chosen = answers[q.id] == oIdx
                                    val bg = when {
                                        quizSubmitted && oIdx == q.correctIndex -> Color(0xFFDCFCE7)
                                        quizSubmitted && chosen -> Color(0xFFFEE2E2)
                                        chosen -> MaterialTheme.colorScheme.primaryContainer
                                        else -> MaterialTheme.colorScheme.surface
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = bg,
                                        border = BorderStroke(1.dp, if (chosen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier.fillMaxWidth().clickable(enabled = !quizSubmitted) { answers[q.id] = oIdx }
                                    ) {
                                        Text(opt.get(isPashto), style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                                    }
                                }
                                if (quizSubmitted) {
                                    Text(q.explanation.get(isPashto), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    val s = p.quizzes.count { answers[it.id] == it.correctIndex }
                                    lastScore = s
                                    quizSubmitted = true
                                    onSaveQuizAttempt(p.medicineId, p.category.name, s, p.quizzes.size)
                                },
                                enabled = answers.size == p.quizzes.size,
                                modifier = Modifier.fillMaxWidth().testTag("med_profile_submit_quiz")
                            ) {
                                Text(if (isPashto) "پایلې وسپارئ (${answers.size}/${p.quizzes.size})" else "Submit Quiz (${answers.size}/${p.quizzes.size})")
                            }
                        } else {
                            Surface(shape = RoundedCornerShape(12.dp), color = Color(0xFFDCFCE7), modifier = Modifier.fillMaxWidth()) {
                                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = Color(0xFF166534))
                                    Text(
                                        if (isPashto) "خوندي شو! ستاسو نمره: $lastScore / ${p.quizzes.size}" else "Saved! Score: $lastScore / ${p.quizzes.size}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color(0xFF166534),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
