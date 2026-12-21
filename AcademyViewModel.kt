package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.backup.BackupRestoreManager
import com.example.data.db.BackupHistoryEntity
import com.example.data.db.BookmarkEntity
import com.example.data.db.CaseQuizAttemptEntity
import com.example.data.db.CertificateEntity
import com.example.data.db.DailyStudyActivityEntity
import com.example.data.db.DatabaseSafetyManager
import com.example.data.db.DownloadedPackEntity
import com.example.data.db.EcgPracticeAttemptEntity
import com.example.data.db.FlashcardMasteryEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.MedicalDatabase
import com.example.data.db.MedicineCategoryEntity
import com.example.data.db.MedicineEntity
import com.example.data.db.MedicineFavoriteEntity
import com.example.data.db.MedicineProgressEntity
import com.example.data.db.MedicineQuizAttemptEntity
import com.example.data.db.MedicineRecentViewEntity
import com.example.data.db.NursingChecklistProgressEntity
import com.example.data.db.NursingExamAttemptEntity
import com.example.data.db.NursingSimAttemptEntity
import com.example.data.db.NursingSkillProgressEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.db.SearchIndexEntity
import com.example.data.prefs.AppLanguage
import com.example.data.prefs.ThemeMode
import com.example.data.prefs.UserPreferencesRepository
import com.example.data.prefs.UserPrefs
import com.example.data.repo.AcademyRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalCoroutinesApi::class)
class AcademyViewModel(application: Application) : AndroidViewModel(application) {
    private val appCtx = application.applicationContext
    private val db = MedicalDatabase.getInstance(appCtx)
    private val repo = AcademyRepository(db.medicalDao())
    private val prefsRepo = UserPreferencesRepository(appCtx)

    val userPrefs: StateFlow<UserPrefs> = prefsRepo.prefs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPrefs())

    val bookmarks: StateFlow<List<BookmarkEntity>> = repo.bookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val progress: StateFlow<List<LessonProgressEntity>> = repo.progress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizAttempts: StateFlow<List<QuizAttemptEntity>> = repo.quizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val downloadedPacks: StateFlow<List<DownloadedPackEntity>> = repo.downloadedPacks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val flashcardMastery: StateFlow<List<FlashcardMasteryEntity>> = repo.flashcardMastery
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val backupHistory: StateFlow<List<BackupHistoryEntity>> = repo.backupHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val certificates: StateFlow<List<CertificateEntity>> = repo.certificates
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dailyActivity: StateFlow<List<DailyStudyActivityEntity>> = repo.dailyStudyActivity
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val caseQuizAttempts: StateFlow<List<CaseQuizAttemptEntity>> = repo.caseQuizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val ecgPracticeAttempts: StateFlow<List<EcgPracticeAttemptEntity>> = repo.ecgPracticeAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Phase 10: Advanced Pharmacology Academy
    val medicineCategories: StateFlow<List<MedicineCategoryEntity>> = repo.medicineCategories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val medicineFavorites: StateFlow<List<MedicineFavoriteEntity>> = repo.medicineFavorites
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val medicineProgress: StateFlow<List<MedicineProgressEntity>> = repo.medicineProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val medicineQuizAttempts: StateFlow<List<MedicineQuizAttemptEntity>> = repo.medicineQuizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val medicineRecentViews: StateFlow<List<MedicineRecentViewEntity>> = repo.medicineRecentViews
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Phase 11: Advanced Practical Nursing & Clinical Skills Academy
    val nursingChecklistProgress: StateFlow<List<NursingChecklistProgressEntity>> = repo.nursingChecklistProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val nursingSkillProgress: StateFlow<List<NursingSkillProgressEntity>> = repo.nursingSkillProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val nursingExamAttempts: StateFlow<List<NursingExamAttemptEntity>> = repo.nursingExamAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val nursingSimAttempts: StateFlow<List<NursingSimAttemptEntity>> = repo.nursingSimAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _totalAdvMedicines = MutableStateFlow(0)
    val totalAdvMedicines: StateFlow<Int> = _totalAdvMedicines.asStateFlow()

    private val _categoryMedicineCounts = MutableStateFlow<Map<String, Int>>(emptyMap())
    val categoryMedicineCounts: StateFlow<Map<String, Int>> = _categoryMedicineCounts.asStateFlow()

    val dbHealthState: DatabaseSafetyManager.DatabaseHealthState
        get() = DatabaseSafetyManager.lastHealthState

    private val _backupStatusMessage = MutableStateFlow<Pair<String, String>?>(null)
    val backupStatusMessage: StateFlow<Pair<String, String>?> = _backupStatusMessage.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<List<SearchIndexEntity>> = _searchQuery
        .flatMapLatest { q -> repo.search(q) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isDbReady = MutableStateFlow(false)
    val isDbReady: StateFlow<Boolean> = _isDbReady.asStateFlow()

    init {
        viewModelScope.launch {
            repo.ensureSearchIndexSeeded()
            _isDbReady.value = true
            val count = repo.ensurePharmacologyCatalogSeeded(appCtx)
            _totalAdvMedicines.value = count
            _categoryMedicineCounts.value = repo.getMedicineCountsByCategory()
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setLanguage(lang: AppLanguage) {
        viewModelScope.launch { prefsRepo.setLanguage(lang) }
    }

    fun toggleLanguage() {
        val next = if (userPrefs.value.language == AppLanguage.EN) AppLanguage.PS else AppLanguage.EN
        setLanguage(next)
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { prefsRepo.setThemeMode(mode) }
    }

    fun completeOnboarding() {
        viewModelScope.launch { prefsRepo.completeOnboarding() }
    }

    fun setStudyReminders(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setStudyReminders(enabled) }
    }

    fun setStudentName(name: String) {
        viewModelScope.launch { prefsRepo.setStudentName(name) }
    }

    fun toggleBookmark(
        itemType: String, itemId: String,
        titleEn: String, titlePs: String,
        subtitleEn: String, subtitlePs: String
    ) {
        val key = "$itemType:$itemId"
        val isSaved = bookmarks.value.any { it.id == key }
        viewModelScope.launch {
            repo.toggleBookmark(itemType, itemId, titleEn, titlePs, subtitleEn, subtitlePs, isSaved)
        }
    }

    fun markViewed(itemType: String, itemId: String, titleEn: String, titlePs: String) {
        viewModelScope.launch { repo.markViewed(itemType, itemId, titleEn, titlePs) }
    }

    fun toggleCompleted(itemType: String, itemId: String, titleEn: String, titlePs: String) {
        val key = "$itemType:$itemId"
        val current = progress.value.find { it.id == key }?.completed ?: false
        viewModelScope.launch { repo.toggleCompleted(itemType, itemId, titleEn, titlePs, !current) }
    }

    fun saveQuizAttempt(category: String, score: Int, total: Int) {
        viewModelScope.launch { repo.saveQuizAttempt(category, score, total) }
    }

    fun saveCaseQuizAttempt(
        caseId: String,
        category: String,
        score: Int,
        total: Int,
        escalationCorrect: Boolean
    ) {
        viewModelScope.launch { repo.saveCaseQuizAttempt(caseId, category, score, total, escalationCorrect) }
    }

    fun saveEcgPracticeAttempt(exerciseId: String, rhythmId: String, correct: Boolean) {
        viewModelScope.launch { repo.saveEcgPracticeAttempt(exerciseId, rhythmId, correct) }
    }

    // ─────────────────── PHASE 10: ADVANCED PHARMACOLOGY ACADEMY ───────────────────

    suspend fun queryMedicines(
        category: String = "ALL",
        letter: String = "",
        query: String = "",
        limit: Int = 80,
        offset: Int = 0
    ): List<MedicineEntity> = repo.queryMedicines(category, letter, query, limit, offset)

    suspend fun countMedicinesFiltered(
        category: String = "ALL",
        letter: String = "",
        query: String = ""
    ): Int = repo.countMedicinesFiltered(category, letter, query)

    suspend fun getMedicineById(id: String): MedicineEntity? = repo.getMedicineById(id)

    fun toggleMedicineFavorite(med: MedicineEntity) {
        val isFav = medicineFavorites.value.any { it.medicineId == med.id }
        viewModelScope.launch { repo.toggleMedicineFavorite(med, isFav) }
    }

    fun markMedicineViewed(med: MedicineEntity) {
        viewModelScope.launch { repo.markMedicineViewed(med) }
    }

    fun toggleMedicineCompleted(med: MedicineEntity) {
        val currentlyDone = medicineProgress.value.find { it.medicineId == med.id }?.completed ?: false
        viewModelScope.launch { repo.toggleMedicineCompleted(med, !currentlyDone) }
    }

    fun saveMedicineQuizAttempt(medicineId: String, categoryCode: String, score: Int, total: Int) {
        viewModelScope.launch { repo.saveMedicineQuizAttempt(medicineId, categoryCode, score, total) }
    }

    // ─────────────── PHASE 11: PRACTICAL NURSING ACADEMY ACTIONS ───────────────

    fun setNursingChecklistStep(skillId: String, stepIndex: Int, completed: Boolean) {
        viewModelScope.launch { repo.setChecklistStep(skillId, stepIndex, completed) }
    }

    fun markNursingSkillViewed(skillId: String, moduleCode: String, titleEn: String, titlePs: String) {
        viewModelScope.launch { repo.markNursingSkillViewed(skillId, moduleCode, titleEn, titlePs) }
    }

    fun toggleNursingSkillCompleted(skillId: String, moduleCode: String, titleEn: String, titlePs: String) {
        viewModelScope.launch { repo.toggleNursingSkillCompleted(skillId, moduleCode, titleEn, titlePs) }
    }

    fun toggleNursingSkillFavorite(skillId: String, moduleCode: String, titleEn: String, titlePs: String) {
        viewModelScope.launch { repo.toggleNursingSkillFavorite(skillId, moduleCode, titleEn, titlePs) }
    }

    fun saveNursingExamAttempt(examType: String, moduleCode: String, score: Int, total: Int) {
        viewModelScope.launch { repo.saveNursingExamAttempt(examType, moduleCode, score, total) }
    }

    fun saveNursingSimAttempt(scenarioId: String, score: Int, total: Int, escalationCorrect: Boolean) {
        viewModelScope.launch { repo.saveNursingSimAttempt(scenarioId, score, total, escalationCorrect) }
    }

    fun issueCertificate(
        courseId: String,
        titleEn: String,
        titlePs: String,
        studentName: String,
        achievement: String
    ) {
        viewModelScope.launch {
            repo.issueCertificate(courseId, titleEn, titlePs, studentName, achievement)
        }
    }

    fun togglePackDownload(deptId: String, sizeMb: Float) {
        val isDown = downloadedPacks.value.any { it.departmentId == deptId && it.isDownloaded }
        viewModelScope.launch { repo.togglePackDownload(deptId, sizeMb, isDown) }
    }

    fun setFlashcardMastered(cardId: String, mastered: Boolean) {
        viewModelScope.launch { repo.setFlashcardMastered(cardId, mastered) }
    }

    fun resetProgress() {
        viewModelScope.launch { repo.resetProgress() }
    }

    fun clearBackupStatusMessage() {
        _backupStatusMessage.value = null
    }

    fun saveLocalBackupSnapshot() {
        viewModelScope.launch {
            try {
                val res = BackupRestoreManager.exportBackup(appCtx, db, prefsRepo, saveInternalSnapshot = true)
                _backupStatusMessage.value =
                    "Local snapshot saved (${res.totalRecords} records, SHA-256: ${res.sha256Checksum.take(10)})." to
                        "محلي بیک اپ خوندي شو (${res.totalRecords} ریکارډونه، چکسم: ${res.sha256Checksum.take(10)})."
            } catch (e: Throwable) {
                _backupStatusMessage.value =
                    "Backup failed: ${e.message ?: "unknown error"}" to
                        "بیک اپ ناکام شو: ${e.message ?: "تېروتنه"}"
            }
        }
    }

    fun exportBackupToUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val res = BackupRestoreManager.exportBackup(appCtx, db, prefsRepo, saveInternalSnapshot = true)
                withContext(Dispatchers.IO) {
                    appCtx.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(res.json.toByteArray(Charsets.UTF_8))
                        out.flush()
                    } ?: throw IllegalStateException("Could not open selected output file.")
                }
                _backupStatusMessage.value =
                    "Exported verified backup (${res.totalRecords} records)." to
                        "تایید شوی بیک اپ فایل خوندي شو (${res.totalRecords} ریکارډونه)."
            } catch (e: Throwable) {
                _backupStatusMessage.value =
                    "Export failed: ${e.message ?: "unknown error"}" to
                        "صادرول ناکام شول: ${e.message ?: "تېروتنه"}"
            }
        }
    }

    suspend fun readBackupFromUri(uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            appCtx.contentResolver.openInputStream(uri)?.use { input ->
                val bytes = input.readBytes()
                if (bytes.size > BackupRestoreManager.MAX_BACKUP_BYTES) null
                else bytes.toString(Charsets.UTF_8)
            }
        } catch (_: Throwable) {
            null
        }
    }

    fun readLatestLocalSnapshotJson(): String? {
        return try {
            BackupRestoreManager.getLatestLocalSnapshot(appCtx)?.readText(Charsets.UTF_8)
        } catch (_: Throwable) {
            null
        }
    }

    fun hasLocalSnapshot(): Boolean = BackupRestoreManager.getLatestLocalSnapshot(appCtx) != null

    fun restoreFromValidatedJson(rawJson: String, mode: BackupRestoreManager.RestoreMode) {
        viewModelScope.launch {
            when (val out = BackupRestoreManager.restoreFromJson(appCtx, db, prefsRepo, rawJson, mode)) {
                is BackupRestoreManager.RestoreOutcome.Success -> {
                    _backupStatusMessage.value =
                        "Restored ${out.restoredRecords} records (${out.mode.name}). Safety snapshot saved." to
                            "${out.restoredRecords} ریکارډونه بېرته راوګرځول شول. خوندي بیک اپ هم واخیستل شو."
                }
                is BackupRestoreManager.RestoreOutcome.Failure -> {
                    _backupStatusMessage.value = out.reasonEn to out.reasonPs
                }
            }
        }
    }
}
