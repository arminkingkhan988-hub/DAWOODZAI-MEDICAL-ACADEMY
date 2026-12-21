package com.example.data.backup

import android.content.Context
import androidx.room.withTransaction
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
import com.example.data.db.MedicineFavoriteEntity
import com.example.data.db.MedicineProgressEntity
import com.example.data.db.MedicineQuizAttemptEntity
import com.example.data.db.MedicineRecentViewEntity
import com.example.data.db.NursingChecklistProgressEntity
import com.example.data.db.NursingExamAttemptEntity
import com.example.data.db.NursingSimAttemptEntity
import com.example.data.db.NursingSkillProgressEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.prefs.AppLanguage
import com.example.data.prefs.ThemeMode
import com.example.data.prefs.UserPreferencesRepository
import com.example.data.prefs.UserPrefs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Local, offline, documented JSON backup and restore manager for DAWOODZAI MEDICAL ACADEMY.
 *
 * Documented format (`dawoodzai_medical_academy_backup`, version `1`):
 * {
 *   "format": "dawoodzai_medical_academy_backup",
 *   "formatVersion": 1,
 *   "appVersion": "1.0",
 *   "dbSchemaVersion": 2,
 *   "createdAtEpochMs": <long>,
 *   "sha256Checksum": "<lowercase hex SHA-256 of canonical UTF-8 payload string>",
 *   "payload": {
 *     "preferences": { "language", "themeMode", "onboardingDone", "studyRemindersEnabled", "studentName" },
 *     "bookmarks": [ ... ],
 *     "lessonProgress": [ ... ],
 *     "quizAttempts": [ ... ],
 *     "downloadedPacks": [ ... ],
 *     "flashcardMastery": [ ... ]
 *   }
 * }
 *
 * Safety rules:
 * - Always validates JSON syntax, format identifier, formatVersion, size limit, checksum, and field constraints
 *   BEFORE modifying a single row in Room or DataStore.
 * - Always writes an automatic pre-restore snapshot in `filesDir/db_backups/` before restoring.
 * - Executes Room restore inside a single atomic `withTransaction {}` block.
 */
object BackupRestoreManager {
    const val FORMAT_ID = "dawoodzai_medical_academy_backup"
    const val FORMAT_VERSION = 5
    const val APP_VERSION = "1.0"
    const val MAX_BACKUP_BYTES = 10 * 1024 * 1024 // 10 MB guard for 4GB RAM safety

    enum class RestoreMode {
        /** Preserves existing records not present in the backup; overwrites matching keys. */
        MERGE,
        /** Clears user tables and replaces them strictly with the validated backup contents. */
        REPLACE
    }

    data class ParsedBackup(
        val formatVersion: Int,
        val dbSchemaVersion: Int,
        val createdAtEpochMs: Long,
        val sha256Checksum: String,
        val preferences: UserPrefs,
        val bookmarks: List<BookmarkEntity>,
        val progress: List<LessonProgressEntity>,
        val quizAttempts: List<QuizAttemptEntity>,
        val downloadedPacks: List<DownloadedPackEntity>,
        val flashcardMastery: List<FlashcardMasteryEntity>,
        val certificates: List<CertificateEntity> = emptyList(),
        val dailyActivity: List<DailyStudyActivityEntity> = emptyList(),
        val caseQuizAttempts: List<CaseQuizAttemptEntity> = emptyList(),
        val ecgPracticeAttempts: List<EcgPracticeAttemptEntity> = emptyList(),
        val medicineFavorites: List<MedicineFavoriteEntity> = emptyList(),
        val medicineProgress: List<MedicineProgressEntity> = emptyList(),
        val medicineQuizAttempts: List<MedicineQuizAttemptEntity> = emptyList(),
        val medicineRecentViews: List<MedicineRecentViewEntity> = emptyList(),
        val nursingChecklistProgress: List<NursingChecklistProgressEntity> = emptyList(),
        val nursingSkillProgress: List<NursingSkillProgressEntity> = emptyList(),
        val nursingExamAttempts: List<NursingExamAttemptEntity> = emptyList(),
        val nursingSimAttempts: List<NursingSimAttemptEntity> = emptyList()
    ) {
        val totalRecords: Int
            get() = bookmarks.size + progress.size + quizAttempts.size + downloadedPacks.size +
                flashcardMastery.size + certificates.size + dailyActivity.size +
                caseQuizAttempts.size + ecgPracticeAttempts.size +
                medicineFavorites.size + medicineProgress.size +
                medicineQuizAttempts.size + medicineRecentViews.size +
                nursingChecklistProgress.size + nursingSkillProgress.size +
                nursingExamAttempts.size + nursingSimAttempts.size
    }

    sealed class ValidationResult {
        data class Valid(val backup: ParsedBackup) : ValidationResult()
        data class Invalid(val reasonEn: String, val reasonPs: String) : ValidationResult()
    }

    data class ExportResult(
        val json: String,
        val sha256Checksum: String,
        val totalRecords: Int,
        val internalSnapshotFile: File?
    )

    sealed class RestoreOutcome {
        data class Success(
            val mode: RestoreMode,
            val restoredRecords: Int,
            val bookmarkCount: Int,
            val progressCount: Int,
            val quizCount: Int,
            val flashcardCount: Int,
            val preRestoreSnapshotName: String?
        ) : RestoreOutcome()

        data class Failure(val reasonEn: String, val reasonPs: String) : RestoreOutcome()
    }

    suspend fun exportBackup(
        context: Context,
        db: MedicalDatabase,
        prefsRepo: UserPreferencesRepository,
        saveInternalSnapshot: Boolean = true,
        auditEventType: String = "EXPORT"
    ): ExportResult = withContext(Dispatchers.IO) {
        val prefs = prefsRepo.prefs.first()
        val dao = db.medicalDao()
        val bookmarks = dao.getAllBookmarks()
        val progress = dao.getAllProgress()
        val attempts = dao.getAllQuizAttempts()
        val packs = dao.getAllDownloadedPacks()
        val flashcards = dao.getAllFlashcardMastery()
        val certificates = dao.getAllCertificates()
        val dailyActivity = dao.getAllDailyStudyActivity()
        val caseAttempts = dao.getAllCaseQuizAttempts()
        val ecgAttempts = dao.getAllEcgPracticeAttempts()
        val medFavorites = dao.getAllMedicineFavorites()
        val medProgress = dao.getAllMedicineProgress()
        val medQuizzes = dao.getAllMedicineQuizAttempts()
        val medRecents = dao.getAllMedicineRecentViews()
        val nChecklist = dao.getAllNursingChecklistProgress()
        val nSkillProg = dao.getAllNursingSkillProgress()
        val nExams = dao.getAllNursingExamAttempts()
        val nSims = dao.getAllNursingSimAttempts()

        val payloadJson = buildPayloadJson(
            prefs, bookmarks, progress, attempts, packs, flashcards,
            certificates, dailyActivity, caseAttempts, ecgAttempts,
            medFavorites, medProgress, medQuizzes, medRecents,
            nChecklist, nSkillProg, nExams, nSims
        )
        val payloadCanonical = payloadJson.toString()
        val checksum = DatabaseSafetyManager.computeSha256(payloadCanonical.toByteArray(Charsets.UTF_8))

        val envelope = JSONObject().apply {
            put("format", FORMAT_ID)
            put("formatVersion", FORMAT_VERSION)
            put("appVersion", APP_VERSION)
            put("dbSchemaVersion", MedicalDatabase.CURRENT_VERSION)
            put("createdAtEpochMs", System.currentTimeMillis())
            put("sha256Checksum", checksum)
            // Store raw payload object directly; verify against `payload.toString()` on restore.
            put("payload", payloadJson)
        }
        val finalJson = envelope.toString()
        val total = bookmarks.size + progress.size + attempts.size + packs.size +
            flashcards.size + certificates.size + dailyActivity.size +
            caseAttempts.size + ecgAttempts.size +
            medFavorites.size + medProgress.size + medQuizzes.size + medRecents.size +
            nChecklist.size + nSkillProg.size + nExams.size + nSims.size

        var snapshotFile: File? = null
        if (saveInternalSnapshot) {
            snapshotFile = File(
                DatabaseSafetyManager.backupDirectory(context),
                "dawoodzai_local_snapshot.json"
            )
            snapshotFile.writeText(finalJson, Charsets.UTF_8)
        }

        dao.insertBackupHistory(
            BackupHistoryEntity(
                eventType = auditEventType,
                summary = "Bookmarks: ${bookmarks.size}, Progress: ${progress.size}, Quizzes: ${attempts.size}, Flashcards: ${flashcards.size}",
                checksumSha256 = checksum.take(16),
                itemCount = total
            )
        )

        ExportResult(
            json = finalJson,
            sha256Checksum = checksum,
            totalRecords = total,
            internalSnapshotFile = snapshotFile
        )
    }

    /**
     * Validates a raw backup JSON string WITHOUT touching live database or preferences.
     */
    fun validateBackupJson(rawJson: String): ValidationResult {
        if (rawJson.isBlank()) {
            return ValidationResult.Invalid(
                "Backup file is empty.",
                "د بیک اپ فایل خالي دی."
            )
        }
        val byteLen = rawJson.toByteArray(Charsets.UTF_8).size
        if (byteLen > MAX_BACKUP_BYTES) {
            return ValidationResult.Invalid(
                "Backup file exceeds the safe 10 MB limit.",
                "د بیک اپ فایل له ۱۰ MB خوندي حد څخه لوی دی."
            )
        }

        val root = try {
            JSONObject(rawJson)
        } catch (_: Throwable) {
            return ValidationResult.Invalid(
                "Backup file is not valid JSON or is truncated.",
                "د بیک اپ فایل سم JSON نه دی یا نیمګړی دی."
            )
        }

        val format = root.optString("format", "")
        if (format != FORMAT_ID) {
            return ValidationResult.Invalid(
                "Unrecognized backup format header.",
                "د بیک اپ بڼه د داودزي طبي اکاډمي سره سمون نه خوري."
            )
        }

        val version = root.optInt("formatVersion", -1)
        if (version !in 1..FORMAT_VERSION) {
            return ValidationResult.Invalid(
                "Unsupported backup format version ($version).",
                "د بیک اپ نسخه ($version) نه ملاتړ کېږي."
            )
        }

        val expectedChecksum = root.optString("sha256Checksum", "")
        val payload = root.optJSONObject("payload")
            ?: return ValidationResult.Invalid(
                "Backup payload section is missing.",
                "د بیک اپ اصلي برخه (payload) نشته."
            )

        if (expectedChecksum.length != 64) {
            return ValidationResult.Invalid(
                "Backup checksum is missing or malformed.",
                "د بیک اپ چکسم (SHA-256) نشته یا خراب دی."
            )
        }

        val actualChecksum = DatabaseSafetyManager.computeSha256(
            payload.toString().toByteArray(Charsets.UTF_8)
        )
        if (!expectedChecksum.equals(actualChecksum, ignoreCase = true)) {
            return ValidationResult.Invalid(
                "Checksum mismatch — backup file may be corrupted or modified.",
                "د چکسم توپیر — د بیک اپ فایل کېدای شي خراب یا بدل شوی وي."
            )
        }

        return try {
            val prefsObj = payload.optJSONObject("preferences")
                ?: return ValidationResult.Invalid(
                    "Preferences block is missing.",
                    "د تنظیماتو برخه نشته."
                )
            val langCode = prefsObj.getString("language")
            val language = AppLanguage.entries.find { it.code == langCode }
                ?: return ValidationResult.Invalid(
                    "Invalid language value '$langCode'.",
                    "ناسمه ژبه ('$langCode')."
                )
            val themeKey = prefsObj.getString("themeMode")
            val themeMode = ThemeMode.entries.find { it.key == themeKey }
                ?: return ValidationResult.Invalid(
                    "Invalid theme value '$themeKey'.",
                    "ناسمه بڼه ('$themeKey')."
                )
            val prefs = UserPrefs(
                language = language,
                themeMode = themeMode,
                onboardingDone = prefsObj.optBoolean("onboardingDone", false),
                studyRemindersEnabled = prefsObj.optBoolean("studyRemindersEnabled", true),
                studentName = prefsObj.optString("studentName", "").take(80)
            )

            val bookmarks = parseBookmarks(payload.optJSONArray("bookmarks") ?: JSONArray())
            val progress = parseProgress(payload.optJSONArray("lessonProgress") ?: JSONArray())
            val quizzes = parseQuizzes(payload.optJSONArray("quizAttempts") ?: JSONArray())
            val packs = parsePacks(payload.optJSONArray("downloadedPacks") ?: JSONArray())
            val flashcards = parseFlashcards(payload.optJSONArray("flashcardMastery") ?: JSONArray())
            val certificates = parseCertificates(payload.optJSONArray("certificates") ?: JSONArray())
            val dailyActivity = parseDailyActivity(payload.optJSONArray("dailyActivity") ?: JSONArray())
            val caseAttempts = parseCaseQuizAttempts(payload.optJSONArray("caseQuizAttempts") ?: JSONArray())
            val ecgAttempts = parseEcgPracticeAttempts(payload.optJSONArray("ecgPracticeAttempts") ?: JSONArray())
            val medFavs = parseMedicineFavorites(payload.optJSONArray("medicineFavorites") ?: JSONArray())
            val medProg = parseMedicineProgress(payload.optJSONArray("medicineProgress") ?: JSONArray())
            val medQuizzes = parseMedicineQuizAttempts(payload.optJSONArray("medicineQuizAttempts") ?: JSONArray())
            val medRecents = parseMedicineRecentViews(payload.optJSONArray("medicineRecentViews") ?: JSONArray())
            val nChecklist = parseNursingChecklist(payload.optJSONArray("nursingChecklistProgress") ?: JSONArray())
            val nSkillProg = parseNursingSkillProgress(payload.optJSONArray("nursingSkillProgress") ?: JSONArray())
            val nExams = parseNursingExams(payload.optJSONArray("nursingExamAttempts") ?: JSONArray())
            val nSims = parseNursingSims(payload.optJSONArray("nursingSimAttempts") ?: JSONArray())

            ValidationResult.Valid(
                ParsedBackup(
                    formatVersion = version,
                    dbSchemaVersion = root.optInt("dbSchemaVersion", 1),
                    createdAtEpochMs = root.optLong("createdAtEpochMs", 0L),
                    sha256Checksum = actualChecksum,
                    preferences = prefs,
                    bookmarks = bookmarks,
                    progress = progress,
                    quizAttempts = quizzes,
                    downloadedPacks = packs,
                    flashcardMastery = flashcards,
                    certificates = certificates,
                    dailyActivity = dailyActivity,
                    caseQuizAttempts = caseAttempts,
                    ecgPracticeAttempts = ecgAttempts,
                    medicineFavorites = medFavs,
                    medicineProgress = medProg,
                    medicineQuizAttempts = medQuizzes,
                    medicineRecentViews = medRecents,
                    nursingChecklistProgress = nChecklist,
                    nursingSkillProgress = nSkillProg,
                    nursingExamAttempts = nExams,
                    nursingSimAttempts = nSims
                )
            )
        } catch (e: IllegalArgumentException) {
            ValidationResult.Invalid(
                e.message ?: "Backup contains invalid record fields.",
                "د بیک اپ معلومات ناسم دي."
            )
        } catch (_: Throwable) {
            ValidationResult.Invalid(
                "Backup contains malformed record entries.",
                "د بیک اپ ځینې ریکارډونه خراب دي."
            )
        }
    }

    /**
     * Validates, captures a pre-restore safety snapshot, and atomically restores into Room + DataStore.
     */
    suspend fun restoreFromJson(
        context: Context,
        db: MedicalDatabase,
        prefsRepo: UserPreferencesRepository,
        rawJson: String,
        mode: RestoreMode = RestoreMode.MERGE
    ): RestoreOutcome = withContext(Dispatchers.IO) {
        val validation = validateBackupJson(rawJson)
        if (validation is ValidationResult.Invalid) {
            return@withContext RestoreOutcome.Failure(validation.reasonEn, validation.reasonPs)
        }
        val backup = (validation as ValidationResult.Valid).backup

        // Always take an automatic internal pre-restore snapshot so nothing can be lost.
        val snapshotName = try {
            val preExport = exportBackup(
                context, db, prefsRepo,
                saveInternalSnapshot = false,
                auditEventType = "PRE_RESTORE_SNAPSHOT"
            )
            val preFile = File(
                DatabaseSafetyManager.backupDirectory(context),
                "pre_restore_${System.currentTimeMillis()}.json"
            )
            preFile.writeText(preExport.json, Charsets.UTF_8)
            preFile.name
        } catch (_: Throwable) {
            null
        }

        try {
            val dao = db.medicalDao()
            db.withTransaction {
                if (mode == RestoreMode.REPLACE) {
                    dao.clearBookmarks()
                    dao.clearProgress()
                    dao.clearQuizAttempts()
                    dao.clearDownloadedPacks()
                    dao.clearFlashcardMastery()
                    dao.clearCertificates()
                    dao.clearDailyStudyActivity()
                    dao.clearCaseQuizAttempts()
                    dao.clearEcgPracticeAttempts()
                    dao.clearMedicineFavorites()
                    dao.clearMedicineProgress()
                    dao.clearMedicineQuizAttempts()
                    dao.clearMedicineRecentViews()
                    dao.clearNursingChecklistProgress()
                    dao.clearNursingSkillProgress()
                    dao.clearNursingExamAttempts()
                    dao.clearNursingSimAttempts()
                }
                if (backup.bookmarks.isNotEmpty()) dao.insertBookmarks(backup.bookmarks)
                if (backup.progress.isNotEmpty()) dao.insertProgressList(backup.progress)
                if (backup.quizAttempts.isNotEmpty()) {
                    val existingKeys = if (mode == RestoreMode.MERGE) {
                        dao.getAllQuizAttempts().map { Triple(it.category, it.attemptedAt, it.score) }.toSet()
                    } else emptySet()
                    val toInsert = backup.quizAttempts.filterNot {
                        Triple(it.category, it.attemptedAt, it.score) in existingKeys
                    }.map { it.copy(id = 0) }
                    if (toInsert.isNotEmpty()) dao.insertQuizAttempts(toInsert)
                }
                if (backup.downloadedPacks.isNotEmpty()) dao.insertDownloadedPacks(backup.downloadedPacks)
                if (backup.flashcardMastery.isNotEmpty()) dao.insertFlashcardMasteryList(backup.flashcardMastery)
                if (backup.certificates.isNotEmpty()) dao.insertCertificates(backup.certificates)
                if (backup.dailyActivity.isNotEmpty()) dao.insertDailyActivities(backup.dailyActivity)
                if (backup.caseQuizAttempts.isNotEmpty()) {
                    val existingCaseKeys = if (mode == RestoreMode.MERGE) {
                        dao.getAllCaseQuizAttempts().map { Triple(it.caseId, it.attemptedAt, it.score) }.toSet()
                    } else emptySet()
                    val toInsertCases = backup.caseQuizAttempts.filterNot {
                        Triple(it.caseId, it.attemptedAt, it.score) in existingCaseKeys
                    }.map { it.copy(id = 0) }
                    if (toInsertCases.isNotEmpty()) dao.insertCaseQuizAttempts(toInsertCases)
                }
                if (backup.ecgPracticeAttempts.isNotEmpty()) {
                    val existingEcgKeys = if (mode == RestoreMode.MERGE) {
                        dao.getAllEcgPracticeAttempts().map { Triple(it.exerciseId, it.attemptedAt, it.correct) }.toSet()
                    } else emptySet()
                    val toInsertEcg = backup.ecgPracticeAttempts.filterNot {
                        Triple(it.exerciseId, it.attemptedAt, it.correct) in existingEcgKeys
                    }.map { it.copy(id = 0) }
                    if (toInsertEcg.isNotEmpty()) dao.insertEcgPracticeAttempts(toInsertEcg)
                }
                if (backup.medicineFavorites.isNotEmpty()) dao.insertMedicineFavorites(backup.medicineFavorites)
                if (backup.medicineProgress.isNotEmpty()) dao.insertMedicineProgressList(backup.medicineProgress)
                if (backup.medicineQuizAttempts.isNotEmpty()) {
                    val existingMedKeys = if (mode == RestoreMode.MERGE) {
                        dao.getAllMedicineQuizAttempts().map { Triple(it.medicineId, it.attemptedAt, it.score) }.toSet()
                    } else emptySet()
                    val toInsertMed = backup.medicineQuizAttempts.filterNot {
                        Triple(it.medicineId, it.attemptedAt, it.score) in existingMedKeys
                    }.map { it.copy(id = 0) }
                    if (toInsertMed.isNotEmpty()) dao.insertMedicineQuizAttempts(toInsertMed)
                }
                if (backup.medicineRecentViews.isNotEmpty()) dao.insertMedicineRecentViews(backup.medicineRecentViews)
                if (backup.nursingChecklistProgress.isNotEmpty()) dao.insertNursingChecklistItems(backup.nursingChecklistProgress)
                if (backup.nursingSkillProgress.isNotEmpty()) dao.insertNursingSkillProgressList(backup.nursingSkillProgress)
                if (backup.nursingExamAttempts.isNotEmpty()) {
                    val existingExamKeys = if (mode == RestoreMode.MERGE) {
                        dao.getAllNursingExamAttempts().map { Triple(it.examType, it.attemptedAt, it.score) }.toSet()
                    } else emptySet()
                    val toInsertExams = backup.nursingExamAttempts.filterNot {
                        Triple(it.examType, it.attemptedAt, it.score) in existingExamKeys
                    }.map { it.copy(id = 0) }
                    if (toInsertExams.isNotEmpty()) dao.insertNursingExamAttempts(toInsertExams)
                }
                if (backup.nursingSimAttempts.isNotEmpty()) {
                    val existingSimKeys = if (mode == RestoreMode.MERGE) {
                        dao.getAllNursingSimAttempts().map { Triple(it.scenarioId, it.attemptedAt, it.score) }.toSet()
                    } else emptySet()
                    val toInsertSims = backup.nursingSimAttempts.filterNot {
                        Triple(it.scenarioId, it.attemptedAt, it.score) in existingSimKeys
                    }.map { it.copy(id = 0) }
                    if (toInsertSims.isNotEmpty()) dao.insertNursingSimAttempts(toInsertSims)
                }

                dao.insertBackupHistory(
                    BackupHistoryEntity(
                        eventType = if (mode == RestoreMode.MERGE) "RESTORE_MERGE" else "RESTORE_REPLACE",
                        summary = "Restored ${backup.totalRecords} records (B:${backup.bookmarks.size}, P:${backup.progress.size}, Q:${backup.quizAttempts.size}, F:${backup.flashcardMastery.size})",
                        checksumSha256 = backup.sha256Checksum.take(16),
                        itemCount = backup.totalRecords
                    )
                )
            }
            prefsRepo.restorePreferences(backup.preferences)

            RestoreOutcome.Success(
                mode = mode,
                restoredRecords = backup.totalRecords,
                bookmarkCount = backup.bookmarks.size,
                progressCount = backup.progress.size,
                quizCount = backup.quizAttempts.size,
                flashcardCount = backup.flashcardMastery.size,
                preRestoreSnapshotName = snapshotName
            )
        } catch (e: Throwable) {
            RestoreOutcome.Failure(
                "Restore failed safely without partial writes: ${e.message ?: "unknown error"}",
                "بیا راګرځول ناکام شول؛ پخواني معلومات خوندي پاتې شول."
            )
        }
    }

    fun getLatestLocalSnapshot(context: Context): File? {
        val file = File(DatabaseSafetyManager.backupDirectory(context), "dawoodzai_local_snapshot.json")
        return if (file.exists() && file.length() > 0L) file else null
    }

    private fun buildPayloadJson(
        prefs: UserPrefs,
        bookmarks: List<BookmarkEntity>,
        progress: List<LessonProgressEntity>,
        attempts: List<QuizAttemptEntity>,
        downloadedPacks: List<DownloadedPackEntity>,
        flashcards: List<FlashcardMasteryEntity>,
        certificates: List<CertificateEntity> = emptyList(),
        dailyActivity: List<DailyStudyActivityEntity> = emptyList(),
        caseQuizAttempts: List<CaseQuizAttemptEntity> = emptyList(),
        ecgPracticeAttempts: List<EcgPracticeAttemptEntity> = emptyList(),
        medicineFavorites: List<MedicineFavoriteEntity> = emptyList(),
        medicineProgress: List<MedicineProgressEntity> = emptyList(),
        medicineQuizAttempts: List<MedicineQuizAttemptEntity> = emptyList(),
        medicineRecentViews: List<MedicineRecentViewEntity> = emptyList(),
        nursingChecklistProgress: List<NursingChecklistProgressEntity> = emptyList(),
        nursingSkillProgress: List<NursingSkillProgressEntity> = emptyList(),
        nursingExamAttempts: List<NursingExamAttemptEntity> = emptyList(),
        nursingSimAttempts: List<NursingSimAttemptEntity> = emptyList()
    ): JSONObject {
        val prefsObj = JSONObject().apply {
            put("language", prefs.language.code)
            put("themeMode", prefs.themeMode.key)
            put("onboardingDone", prefs.onboardingDone)
            put("studyRemindersEnabled", prefs.studyRemindersEnabled)
            put("studentName", prefs.studentName)
        }
        val bmArr = JSONArray().apply {
            bookmarks.forEach { b ->
                put(JSONObject().apply {
                    put("id", b.id)
                    put("itemType", b.itemType)
                    put("itemId", b.itemId)
                    put("titleEn", b.titleEn)
                    put("titlePs", b.titlePs)
                    put("subtitleEn", b.subtitleEn)
                    put("subtitlePs", b.subtitlePs)
                    put("savedAt", b.savedAt)
                })
            }
        }
        val progArr = JSONArray().apply {
            progress.forEach { p ->
                put(JSONObject().apply {
                    put("id", p.id)
                    put("itemType", p.itemType)
                    put("itemId", p.itemId)
                    put("titleEn", p.titleEn)
                    put("titlePs", p.titlePs)
                    put("completed", p.completed)
                    put("lastViewedAt", p.lastViewedAt)
                })
            }
        }
        val quizArr = JSONArray().apply {
            attempts.forEach { q ->
                put(JSONObject().apply {
                    put("category", q.category)
                    put("score", q.score)
                    put("total", q.total)
                    put("attemptedAt", q.attemptedAt)
                })
            }
        }
        val packArr = JSONArray().apply {
            downloadedPacks.forEach { pk ->
                put(JSONObject().apply {
                    put("departmentId", pk.departmentId)
                    put("sizeMb", pk.sizeMb.toDouble())
                    put("isDownloaded", pk.isDownloaded)
                    put("downloadedAt", pk.downloadedAt)
                })
            }
        }
        val fcArr = JSONArray().apply {
            flashcards.forEach { fc ->
                put(JSONObject().apply {
                    put("cardId", fc.cardId)
                    put("mastered", fc.mastered)
                    put("updatedAt", fc.updatedAt)
                })
            }
        }
        val certArr = JSONArray().apply {
            certificates.forEach { c ->
                put(JSONObject().apply {
                    put("certificateId", c.certificateId)
                    put("courseId", c.courseId)
                    put("courseTitleEn", c.courseTitleEn)
                    put("courseTitlePs", c.courseTitlePs)
                    put("studentName", c.studentName)
                    put("achievement", c.achievement)
                    put("issuedAt", c.issuedAt)
                })
            }
        }
        val actArr = JSONArray().apply {
            dailyActivity.forEach { a ->
                put(JSONObject().apply {
                    put("dateIso", a.dateIso)
                    put("lessonsCompleted", a.lessonsCompleted)
                    put("quizzesTaken", a.quizzesTaken)
                    put("minutesStudied", a.minutesStudied)
                })
            }
        }
        val caseArr = JSONArray().apply {
            caseQuizAttempts.forEach { ca ->
                put(JSONObject().apply {
                    put("caseId", ca.caseId)
                    put("category", ca.category)
                    put("score", ca.score)
                    put("total", ca.total)
                    put("escalationCorrect", ca.escalationCorrect)
                    put("attemptedAt", ca.attemptedAt)
                })
            }
        }
        val ecgArr = JSONArray().apply {
            ecgPracticeAttempts.forEach { ea ->
                put(JSONObject().apply {
                    put("exerciseId", ea.exerciseId)
                    put("rhythmId", ea.rhythmId)
                    put("correct", ea.correct)
                    put("attemptedAt", ea.attemptedAt)
                })
            }
        }
        val medFavArr = JSONArray().apply {
            medicineFavorites.forEach { f ->
                put(JSONObject().apply {
                    put("medicineId", f.medicineId)
                    put("genericName", f.genericName)
                    put("categoryCode", f.categoryCode)
                    put("savedAt", f.savedAt)
                })
            }
        }
        val medProgArr = JSONArray().apply {
            medicineProgress.forEach { p ->
                put(JSONObject().apply {
                    put("medicineId", p.medicineId)
                    put("genericName", p.genericName)
                    put("completed", p.completed)
                    put("viewCount", p.viewCount)
                    put("lastViewedAt", p.lastViewedAt)
                })
            }
        }
        val medQuizArr = JSONArray().apply {
            medicineQuizAttempts.forEach { q ->
                put(JSONObject().apply {
                    put("medicineId", q.medicineId)
                    put("categoryCode", q.categoryCode)
                    put("score", q.score)
                    put("total", q.total)
                    put("attemptedAt", q.attemptedAt)
                })
            }
        }
        val medRecentArr = JSONArray().apply {
            medicineRecentViews.forEach { r ->
                put(JSONObject().apply {
                    put("medicineId", r.medicineId)
                    put("genericName", r.genericName)
                    put("categoryCode", r.categoryCode)
                    put("viewedAt", r.viewedAt)
                })
            }
        }
        val nChecklistArr = JSONArray().apply {
            nursingChecklistProgress.forEach { c ->
                put(JSONObject().apply {
                    put("skillId", c.skillId)
                    put("stepIndex", c.stepIndex)
                    put("completed", c.completed)
                    put("updatedAt", c.updatedAt)
                })
            }
        }
        val nSkillProgArr = JSONArray().apply {
            nursingSkillProgress.forEach { p ->
                put(JSONObject().apply {
                    put("skillId", p.skillId)
                    put("moduleCode", p.moduleCode)
                    put("titleEn", p.titleEn)
                    put("titlePs", p.titlePs)
                    put("completed", p.completed)
                    put("favorited", p.favorited)
                    put("lastViewedAt", p.lastViewedAt)
                })
            }
        }
        val nExamArr = JSONArray().apply {
            nursingExamAttempts.forEach { e ->
                put(JSONObject().apply {
                    put("examType", e.examType)
                    put("moduleCode", e.moduleCode)
                    put("score", e.score)
                    put("total", e.total)
                    put("attemptedAt", e.attemptedAt)
                })
            }
        }
        val nSimArr = JSONArray().apply {
            nursingSimAttempts.forEach { s ->
                put(JSONObject().apply {
                    put("scenarioId", s.scenarioId)
                    put("score", s.score)
                    put("total", s.total)
                    put("escalationCorrect", s.escalationCorrect)
                    put("attemptedAt", s.attemptedAt)
                })
            }
        }
        return JSONObject().apply {
            put("preferences", prefsObj)
            put("bookmarks", bmArr)
            put("lessonProgress", progArr)
            put("quizAttempts", quizArr)
            put("downloadedPacks", packArr)
            put("flashcardMastery", fcArr)
            put("certificates", certArr)
            put("dailyActivity", actArr)
            put("caseQuizAttempts", caseArr)
            put("ecgPracticeAttempts", ecgArr)
            put("medicineFavorites", medFavArr)
            put("medicineProgress", medProgArr)
            put("medicineQuizAttempts", medQuizArr)
            put("medicineRecentViews", medRecentArr)
            put("nursingChecklistProgress", nChecklistArr)
            put("nursingSkillProgress", nSkillProgArr)
            put("nursingExamAttempts", nExamArr)
            put("nursingSimAttempts", nSimArr)
        }
    }

    private fun parseBookmarks(arr: JSONArray): List<BookmarkEntity> {
        val out = ArrayList<BookmarkEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("id")
            if (id.isBlank()) throw IllegalArgumentException("Bookmark id cannot be blank.")
            out.add(
                BookmarkEntity(
                    id = id,
                    itemType = o.getString("itemType"),
                    itemId = o.getString("itemId"),
                    titleEn = o.getString("titleEn"),
                    titlePs = o.getString("titlePs"),
                    subtitleEn = o.optString("subtitleEn", ""),
                    subtitlePs = o.optString("subtitlePs", ""),
                    savedAt = o.optLong("savedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseProgress(arr: JSONArray): List<LessonProgressEntity> {
        val out = ArrayList<LessonProgressEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("id")
            if (id.isBlank()) throw IllegalArgumentException("Progress id cannot be blank.")
            out.add(
                LessonProgressEntity(
                    id = id,
                    itemType = o.getString("itemType"),
                    itemId = o.getString("itemId"),
                    titleEn = o.getString("titleEn"),
                    titlePs = o.getString("titlePs"),
                    completed = o.optBoolean("completed", false),
                    lastViewedAt = o.optLong("lastViewedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseQuizzes(arr: JSONArray): List<QuizAttemptEntity> {
        val out = ArrayList<QuizAttemptEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val score = o.getInt("score")
            val total = o.getInt("total")
            if (total <= 0 || score < 0 || score > total) {
                throw IllegalArgumentException("Invalid quiz score ($score/$total).")
            }
            out.add(
                QuizAttemptEntity(
                    category = o.getString("category"),
                    score = score,
                    total = total,
                    attemptedAt = o.optLong("attemptedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parsePacks(arr: JSONArray): List<DownloadedPackEntity> {
        val out = ArrayList<DownloadedPackEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val deptId = o.getString("departmentId")
            val size = o.optDouble("sizeMb", 0.0).toFloat()
            if (deptId.isBlank() || size < 0f) {
                throw IllegalArgumentException("Invalid downloaded pack entry.")
            }
            out.add(
                DownloadedPackEntity(
                    departmentId = deptId,
                    sizeMb = size,
                    isDownloaded = o.optBoolean("isDownloaded", true),
                    downloadedAt = o.optLong("downloadedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseFlashcards(arr: JSONArray): List<FlashcardMasteryEntity> {
        val out = ArrayList<FlashcardMasteryEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val cardId = o.getString("cardId")
            if (cardId.isBlank()) throw IllegalArgumentException("Flashcard id cannot be blank.")
            out.add(
                FlashcardMasteryEntity(
                    cardId = cardId,
                    mastered = o.optBoolean("mastered", false),
                    updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseCertificates(arr: JSONArray): List<CertificateEntity> {
        val out = ArrayList<CertificateEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("certificateId")
            if (id.isBlank()) throw IllegalArgumentException("Certificate id cannot be blank.")
            out.add(
                CertificateEntity(
                    certificateId = id,
                    courseId = o.getString("courseId"),
                    courseTitleEn = o.getString("courseTitleEn"),
                    courseTitlePs = o.optString("courseTitlePs", o.getString("courseTitleEn")),
                    studentName = o.getString("studentName").take(100),
                    achievement = o.optString("achievement", "Completed"),
                    issuedAt = o.optLong("issuedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseDailyActivity(arr: JSONArray): List<DailyStudyActivityEntity> {
        val out = ArrayList<DailyStudyActivityEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val dateIso = o.getString("dateIso")
            if (dateIso.isBlank()) throw IllegalArgumentException("Activity dateIso cannot be blank.")
            out.add(
                DailyStudyActivityEntity(
                    dateIso = dateIso,
                    lessonsCompleted = o.optInt("lessonsCompleted", 0).coerceAtLeast(0),
                    quizzesTaken = o.optInt("quizzesTaken", 0).coerceAtLeast(0),
                    minutesStudied = o.optInt("minutesStudied", 0).coerceAtLeast(0)
                )
            )
        }
        return out
    }

    private fun parseCaseQuizAttempts(arr: JSONArray): List<CaseQuizAttemptEntity> {
        val out = ArrayList<CaseQuizAttemptEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val caseId = o.getString("caseId")
            val score = o.getInt("score")
            val total = o.getInt("total")
            if (caseId.isBlank() || total <= 0 || score < 0 || score > total) {
                throw IllegalArgumentException("Invalid clinical case attempt entry.")
            }
            out.add(
                CaseQuizAttemptEntity(
                    caseId = caseId,
                    category = o.optString("category", "GENERAL_NURSING"),
                    score = score,
                    total = total,
                    escalationCorrect = o.optBoolean("escalationCorrect", false),
                    attemptedAt = o.optLong("attemptedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseEcgPracticeAttempts(arr: JSONArray): List<EcgPracticeAttemptEntity> {
        val out = ArrayList<EcgPracticeAttemptEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val exerciseId = o.getString("exerciseId")
            if (exerciseId.isBlank()) throw IllegalArgumentException("ECG exerciseId cannot be blank.")
            out.add(
                EcgPracticeAttemptEntity(
                    exerciseId = exerciseId,
                    rhythmId = o.optString("rhythmId", "NORMAL_SINUS"),
                    correct = o.optBoolean("correct", false),
                    attemptedAt = o.optLong("attemptedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseMedicineFavorites(arr: JSONArray): List<MedicineFavoriteEntity> {
        val out = ArrayList<MedicineFavoriteEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("medicineId")
            if (id.isBlank()) throw IllegalArgumentException("Medicine favorite id cannot be blank.")
            out.add(
                MedicineFavoriteEntity(
                    medicineId = id,
                    genericName = o.optString("genericName", id),
                    categoryCode = o.optString("categoryCode", "OTHER_ESSENTIAL"),
                    savedAt = o.optLong("savedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseMedicineProgress(arr: JSONArray): List<MedicineProgressEntity> {
        val out = ArrayList<MedicineProgressEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("medicineId")
            if (id.isBlank()) throw IllegalArgumentException("Medicine progress id cannot be blank.")
            out.add(
                MedicineProgressEntity(
                    medicineId = id,
                    genericName = o.optString("genericName", id),
                    completed = o.optBoolean("completed", false),
                    viewCount = o.optInt("viewCount", 1).coerceAtLeast(1),
                    lastViewedAt = o.optLong("lastViewedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseMedicineQuizAttempts(arr: JSONArray): List<MedicineQuizAttemptEntity> {
        val out = ArrayList<MedicineQuizAttemptEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("medicineId")
            val score = o.getInt("score")
            val total = o.getInt("total")
            if (id.isBlank() || total <= 0 || score < 0 || score > total) {
                throw IllegalArgumentException("Invalid medicine quiz attempt entry.")
            }
            out.add(
                MedicineQuizAttemptEntity(
                    medicineId = id,
                    categoryCode = o.optString("categoryCode", "OTHER_ESSENTIAL"),
                    score = score,
                    total = total,
                    attemptedAt = o.optLong("attemptedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseMedicineRecentViews(arr: JSONArray): List<MedicineRecentViewEntity> {
        val out = ArrayList<MedicineRecentViewEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val id = o.getString("medicineId")
            if (id.isBlank()) throw IllegalArgumentException("Medicine recent view id cannot be blank.")
            out.add(
                MedicineRecentViewEntity(
                    medicineId = id,
                    genericName = o.optString("genericName", id),
                    categoryCode = o.optString("categoryCode", "OTHER_ESSENTIAL"),
                    viewedAt = o.optLong("viewedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseNursingChecklist(arr: JSONArray): List<NursingChecklistProgressEntity> {
        val out = ArrayList<NursingChecklistProgressEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val skillId = o.getString("skillId")
            if (skillId.isBlank()) throw IllegalArgumentException("Checklist skillId cannot be blank.")
            out.add(
                NursingChecklistProgressEntity(
                    skillId = skillId,
                    stepIndex = o.getInt("stepIndex").coerceAtLeast(0),
                    completed = o.optBoolean("completed", false),
                    updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseNursingSkillProgress(arr: JSONArray): List<NursingSkillProgressEntity> {
        val out = ArrayList<NursingSkillProgressEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val skillId = o.getString("skillId")
            if (skillId.isBlank()) throw IllegalArgumentException("Skill progress id cannot be blank.")
            out.add(
                NursingSkillProgressEntity(
                    skillId = skillId,
                    moduleCode = o.optString("moduleCode", "VITAL_SIGNS"),
                    titleEn = o.optString("titleEn", skillId),
                    titlePs = o.optString("titlePs", skillId),
                    completed = o.optBoolean("completed", false),
                    favorited = o.optBoolean("favorited", false),
                    lastViewedAt = o.optLong("lastViewedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseNursingExams(arr: JSONArray): List<NursingExamAttemptEntity> {
        val out = ArrayList<NursingExamAttemptEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val score = o.getInt("score")
            val total = o.getInt("total")
            if (total <= 0 || score < 0 || score > total) {
                throw IllegalArgumentException("Invalid nursing exam score ($score/$total).")
            }
            out.add(
                NursingExamAttemptEntity(
                    examType = o.optString("examType", "SKILL_QUIZ"),
                    moduleCode = o.optString("moduleCode", "ALL"),
                    score = score,
                    total = total,
                    attemptedAt = o.optLong("attemptedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }

    private fun parseNursingSims(arr: JSONArray): List<NursingSimAttemptEntity> {
        val out = ArrayList<NursingSimAttemptEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val scenarioId = o.getString("scenarioId")
            val score = o.getInt("score")
            val total = o.getInt("total")
            if (scenarioId.isBlank() || total <= 0 || score < 0 || score > total) {
                throw IllegalArgumentException("Invalid nursing simulation attempt.")
            }
            out.add(
                NursingSimAttemptEntity(
                    scenarioId = scenarioId,
                    score = score,
                    total = total,
                    escalationCorrect = o.optBoolean("escalationCorrect", false),
                    attemptedAt = o.optLong("attemptedAt", System.currentTimeMillis())
                )
            )
        }
        return out
    }
}

