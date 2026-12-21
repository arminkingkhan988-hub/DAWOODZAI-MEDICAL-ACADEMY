package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.db.MedicineCategoryEntity
import com.example.data.db.MedicineEntity
import com.example.data.db.MedicineFavoriteEntity
import com.example.data.db.MedicineProgressEntity
import com.example.data.db.MedicineQuizAttemptEntity
import com.example.data.db.MedicineRecentViewEntity
import com.example.data.model.MedicineCategoryCode
import com.example.ui.components.MedicationFiveRightsCard

private enum class PharmaTab(val labelEn: String, val labelPs: String) {
    OVERVIEW("Overview", "لنډیز"),
    MEDICINES("All Medicines", "ټول درمل"),
    CATEGORIES("39 Categories", "۳۹ ډلې"),
    CALCULATOR("Dosage Calc", "دوز محاسبه"),
    INTERACTIONS("Interactions", "تعاملات"),
    COMPARE("Compare", "پرتله"),
    NURSING("Nursing", "نرسنګ"),
    DIAGRAMS("Diagrams", "ډیاګرامونه"),
    QUIZZES("Quizzes", "ازموینې"),
    PROGRESS("Progress", "پرمختګ")
}

private const val PAGE_SIZE = 80

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedPharmacologyScreen(
    isPashto: Boolean,
    totalMedicines: Int,
    categories: List<MedicineCategoryEntity>,
    categoryCounts: Map<String, Int>,
    favorites: List<MedicineFavoriteEntity>,
    progress: List<MedicineProgressEntity>,
    quizAttempts: List<MedicineQuizAttemptEntity>,
    recentViews: List<MedicineRecentViewEntity>,
    initialTabIndex: Int = 0,
    queryMedicines: suspend (String, String, String, Int, Int) -> List<MedicineEntity>,
    countMedicinesFiltered: suspend (String, String, String) -> Int,
    onToggleFavorite: (MedicineEntity) -> Unit,
    onSaveQuizAttempt: (String, String, Int, Int) -> Unit,
    onOpenMedicine: (String) -> Unit,
    onToggleLang: () -> Unit,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(initialTabIndex.coerceIn(0, PharmaTab.entries.lastIndex)) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("ALL") }
    var selectedLetter by remember { mutableStateOf("") }
    var pageOffset by remember { mutableIntStateOf(0) }
    var filteredCount by remember { mutableIntStateOf(0) }
    var pagedMeds by remember { mutableStateOf<List<MedicineEntity>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    val favoriteIds = remember(favorites) { favorites.map { it.medicineId }.toSet() }
    val completedCount = remember(progress) { progress.count { it.completed } }

    LaunchedEffect(selectedTab, searchQuery, selectedCategory, selectedLetter, pageOffset, totalMedicines) {
        if (selectedTab == PharmaTab.MEDICINES.ordinal) {
            isLoading = true
            filteredCount = countMedicinesFiltered(selectedCategory, selectedLetter, searchQuery)
            val rows = queryMedicines(selectedCategory, selectedLetter, searchQuery, PAGE_SIZE, pageOffset)
            pagedMeds = if (pageOffset == 0) rows else pagedMeds + rows
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            if (isPashto) "پرمختللی فارماکولوژي اکاډمي" else "Pharmacology Academy",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            if (isPashto) "$totalMedicines درمل • ۳۹ ډلې • آفلاین" else "$totalMedicines Generics · 39 Categories · Offline",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("adv_pharma_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = if (isPashto) "شاته" else "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleLang, modifier = Modifier.testTag("adv_pharma_lang")) {
                        Icon(Icons.Filled.Language, contentDescription = if (isPashto) "انګلیسي" else "Pashto")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                PharmaTab.entries.forEachIndexed { idx, tab ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(if (isPashto) tab.labelPs else tab.labelEn, maxLines = 1) },
                        modifier = Modifier.testTag("pharma_tab_${tab.name}")
                    )
                }
            }

            when (PharmaTab.entries[selectedTab]) {
                PharmaTab.OVERVIEW -> OverviewTab(
                    isPashto = isPashto,
                    totalMedicines = totalMedicines,
                    categoryCount = if (categories.isNotEmpty()) categories.size else MedicineCategoryCode.entries.size,
                    favoriteCount = favorites.size,
                    completedCount = completedCount,
                    quizCount = quizAttempts.size,
                    onJumpToTab = { selectedTab = it.ordinal }
                )
                PharmaTab.MEDICINES -> MedicinesCatalogTab(
                    isPashto = isPashto,
                    searchQuery = searchQuery,
                    selectedCategory = selectedCategory,
                    selectedLetter = selectedLetter,
                    filteredCount = filteredCount,
                    medicines = pagedMeds,
                    isLoading = isLoading,
                    favoriteIds = favoriteIds,
                    onSearchChange = { searchQuery = it; pageOffset = 0 },
                    onCategoryChange = { selectedCategory = it; pageOffset = 0 },
                    onLetterChange = { selectedLetter = it; pageOffset = 0 },
                    onLoadMore = { pageOffset += PAGE_SIZE },
                    onToggleFavorite = onToggleFavorite,
                    onOpenMedicine = onOpenMedicine
                )
                PharmaTab.CATEGORIES -> CategoriesGridTab(
                    isPashto = isPashto,
                    categoryCounts = categoryCounts,
                    onSelectCategory = { code ->
                        selectedCategory = code
                        selectedLetter = ""
                        searchQuery = ""
                        pageOffset = 0
                        selectedTab = PharmaTab.MEDICINES.ordinal
                    }
                )
                PharmaTab.CALCULATOR -> DosageCalculatorTab(isPashto)
                PharmaTab.INTERACTIONS -> DrugInteractionsTab(isPashto)
                PharmaTab.COMPARE -> MedicineComparisonTab(isPashto, queryMedicines, onOpenMedicine)
                PharmaTab.NURSING -> NursingSafetyTab(isPashto)
                PharmaTab.DIAGRAMS -> DiagramsGalleryTab(isPashto)
                PharmaTab.QUIZZES -> CategoryQuizTab(isPashto, queryMedicines, onSaveQuizAttempt)
                PharmaTab.PROGRESS -> PharmacologyProgressTab(isPashto, favorites, progress, quizAttempts, recentViews, onOpenMedicine)
            }
        }
    }
}

@Composable
private fun OverviewTab(
    isPashto: Boolean,
    totalMedicines: Int,
    categoryCount: Int,
    favoriteCount: Int,
    completedCount: Int,
    quizCount: Int,
    onJumpToTab: (PharmaTab) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.LocalPharmacy, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                        Text(
                            if (isPashto) "د $totalMedicines عمومي درملو ډېټابېس" else "$totalMedicines Unique Generic Medicines",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        if (isPashto)
                            "په $categoryCount درملنې ډلو کې بې له تکراره تنظیم شوي، ۱۰۰ مخکني تفصیلي درمل ورسره نښلول شوي، ۳۰ برخې تعلیمي پروفایلونه، ۵ پوښتنې د هر درمل لپاره، ۲D ډیاګرامونه، د دوز محاسبه کوونکی او د تعاملاتو انجن."
                        else
                            "Zero-duplicate offline WHO INN database spanning $categoryCount categories, linking all 100 Phase 1–8 core monographs. Includes 30-section bilingual profiles, 5 MCQs per medicine, 2D schematics, dosage calculator & drug interaction checker.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)) {
                        Text(
                            if (isPashto)
                                "علمي امانت: که د ځانګړي درمل دقیق دوز په آفلاین فایل کې نه وي، سیستم په څرګند ډول د متخصصې سرچینې تایید ته اشاره کوي."
                            else
                                "Scientific Integrity: Quantitative medicine-specific doses not bundled offline are explicitly flagged for verification against WHO EML / FDA DailyMed / BNF.",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                MiniStat(if (isPashto) "عمومي درمل" else "Generics", "$totalMedicines", Color(0xFF0F766E), Modifier.weight(1f))
                MiniStat(if (isPashto) "بشپړ شوي" else "Completed", "$completedCount", Color(0xFF1D4ED8), Modifier.weight(1f))
                MiniStat(if (isPashto) "خوښ / ازموینه" else "Fav / Quiz", "$favoriteCount/$quizCount", Color(0xFFB45309), Modifier.weight(1f))
            }
        }
        item { MedicationFiveRightsCard(isPashto) }
        item {
            Text(if (isPashto) "ژر لاسرسی" else "Quick Launch Tools", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        val links = listOf(
            Triple(PharmaTab.MEDICINES, if (isPashto) "ټول $totalMedicines درمل (A–Z لټون)" else "Browse All $totalMedicines Medicines (A–Z)", Color(0xFF0F766E)),
            Triple(PharmaTab.CATEGORIES, if (isPashto) "۳۹ درملنې ډلې" else "Explore 39 Therapeutic Categories", Color(0xFF1D4ED8)),
            Triple(PharmaTab.CALCULATOR, if (isPashto) "د دوز او خوندیتوب محاسبه" else "Dosage & IV Safety Calculator", Color(0xFF7C3AED)),
            Triple(PharmaTab.INTERACTIONS, if (isPashto) "د درملو تعاملاتو انجن (۳۰ قواعد)" else "Drug Interaction Checker (30 Curated Rules)", Color(0xFFBE123C)),
            Triple(PharmaTab.COMPARE, if (isPashto) "د دوو درملو پرتله" else "Side-by-Side Medicine Comparison", Color(0xFF0284C7)),
            Triple(PharmaTab.DIAGRAMS, if (isPashto) "۲D تعلیمي ډیاګرامونه" else "2D Pharmacology Diagrams Gallery", Color(0xFF047857)),
            Triple(PharmaTab.QUIZZES, if (isPashto) "فارماکولوژي ازموینې" else "Category Practice Quizzes", Color(0xFFB45309))
        )
        items(links) { (tab, title, col) ->
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, col.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth().clickable { onJumpToTab(tab) }.testTag("overview_jump_${tab.name}")
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = col)
                    Text("→", color = col, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun MiniStat(label: String, valText: String, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(valText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}

@Composable
private fun MedicinesCatalogTab(
    isPashto: Boolean,
    searchQuery: String,
    selectedCategory: String,
    selectedLetter: String,
    filteredCount: Int,
    medicines: List<MedicineEntity>,
    isLoading: Boolean,
    favoriteIds: Set<String>,
    onSearchChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onLetterChange: (String) -> Unit,
    onLoadMore: () -> Unit,
    onToggleFavorite: (MedicineEntity) -> Unit,
    onOpenMedicine: (String) -> Unit
) {
    val letters = listOf("") + ('A'..'Z').map { it.toString() }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                label = {
                    Text(
                        if (isPashto) "عمومي نوم، برانډ، کلاس، ATC یا پښتو لټون..."
                        else "Search generic, brand, class, indication, ATC..."
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("adv_pharma_search_input")
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(letters) { lt ->
                    FilterChip(
                        selected = selectedLetter == lt,
                        onClick = { onLetterChange(lt) },
                        label = { Text(if (lt.isEmpty()) "All" else lt) }
                    )
                }
            }
            if (selectedCategory != "ALL") {
                val catObj = MedicineCategoryCode.fromCode(selectedCategory)
                FilterChip(
                    selected = true,
                    onClick = { onCategoryChange("ALL") },
                    label = { Text("${if (isPashto) catObj.labelPs else catObj.labelEn}  ✕") }
                )
            }
            Text(
                if (isPashto) "موندل شوي: $filteredCount درمل" else "Showing ${medicines.size} of $filteredCount medicines",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (isLoading && medicines.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(medicines, key = { it.id }) { med ->
                    MedicineRowCard(
                        med = med,
                        isPashto = isPashto,
                        isFavorite = med.id in favoriteIds,
                        onToggleFavorite = { onToggleFavorite(med) },
                        onClick = { onOpenMedicine(med.id) }
                    )
                }
                if (medicines.size < filteredCount) {
                    item {
                        OutlinedButton(
                            onClick = onLoadMore,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).testTag("pharma_load_more_btn")
                        ) {
                            Text(if (isPashto) "نور درمل وګورئ (+$PAGE_SIZE)" else "Load More Medicines (+$PAGE_SIZE)")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MedicineRowCard(
    med: MedicineEntity,
    isPashto: Boolean,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit
) {
    val cat = MedicineCategoryCode.fromCode(med.categoryCode)
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).testTag("med_card_${med.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, if (med.isHighAlert) Color(0xFFFCA5A5) else MaterialTheme.colorScheme.outlineVariant),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(start = 14.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        med.genericName,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (med.isCoreDetailed) {
                        Surface(shape = RoundedCornerShape(6.dp), color = Color(0xFFDCFCE7)) {
                            Text("CORE", style = MaterialTheme.typography.labelSmall, color = Color(0xFF166534), fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp))
                        }
                    }
                }
                Text(
                    if (isPashto) "${cat.labelPs} • ${med.namePs}" else "${cat.labelEn} • ${med.drugClass}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (med.atcCode.isNotBlank()) {
                        Text(med.atcCode, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                    if (med.isHighAlert) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Warning, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(12.dp))
                            Spacer(Modifier.width(2.dp))
                            Text("High-Alert", style = MaterialTheme.typography.labelSmall, color = Color(0xFFDC2626), fontWeight = FontWeight.Bold)
                        }
                    }
                    if (med.hasBlackBoxWarning) {
                        Text("Boxed Warning", style = MaterialTheme.typography.labelSmall, color = Color(0xFF7C2D12), fontWeight = FontWeight.Bold)
                    }
                }
            }
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    if (isFavorite) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                    contentDescription = if (isPashto) "خوښول" else "Favorite",
                    tint = if (isFavorite) Color(0xFFB45309) else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun CategoriesGridTab(
    isPashto: Boolean,
    categoryCounts: Map<String, Int>,
    onSelectCategory: (String) -> Unit
) {
    val list = MedicineCategoryCode.entries
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(list.chunked(2)) { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { cat ->
                    val cnt = categoryCounts[cat.name] ?: 0
                    Card(
                        modifier = Modifier.weight(1f).clickable { onSelectCategory(cat.name) }.testTag("cat_card_${cat.name}"),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("#${cat.number}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Box(
                                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text("$cnt", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                }
                            }
                            Text(
                                if (isPashto) cat.labelPs else cat.labelEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}
