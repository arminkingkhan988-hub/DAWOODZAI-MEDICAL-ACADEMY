package com.example.data.db

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "bookmarks",
    indices = [Index(value = ["itemType"])]
)
data class BookmarkEntity(
    @PrimaryKey val id: String, // e.g. "disease:cholera"
    val itemType: String,       // DISEASE, ANATOMY, MICROBE, DRUG, NURSING, LAB, EQUIPMENT, IMAGING, DICTIONARY, DEPARTMENT
    val itemId: String,
    val titleEn: String,
    val titlePs: String,
    val subtitleEn: String,
    val subtitlePs: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "lesson_progress",
    indices = [Index(value = ["completed"])]
)
data class LessonProgressEntity(
    @PrimaryKey val id: String, // e.g. "disease:cholera"
    val itemType: String,
    val itemId: String,
    val titleEn: String,
    val titlePs: String,
    val completed: Boolean = false,
    val lastViewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String,
    val score: Int,
    val total: Int,
    val attemptedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "downloaded_packs")
data class DownloadedPackEntity(
    @PrimaryKey val departmentId: String,
    val sizeMb: Float,
    val isDownloaded: Boolean = true,
    val downloadedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "search_index",
    indices = [Index(value = ["itemType"])]
)
data class SearchIndexEntity(
    @PrimaryKey val id: String, // e.g. "DISEASE:cholera"
    val itemType: String,
    val itemId: String,
    val titleEn: String,
    val titlePs: String,
    val subtitleEn: String,
    val subtitlePs: String,
    val keywords: String
)

@Entity(tableName = "flashcard_mastery")
data class FlashcardMasteryEntity(
    @PrimaryKey val cardId: String,
    val mastered: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

/**
 * Audit log introduced in schema v2 (non-destructive migration from v1).
 * Tracks local backups, restores, and verified pre-migration safety copies.
 */
@Entity(tableName = "backup_history")
data class BackupHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val eventType: String,       // EXPORT, RESTORE_MERGE, RESTORE_REPLACE, PRE_MIGRATION_BACKUP
    val summary: String,
    val checksumSha256: String,
    val itemCount: Int,
    val createdAt: Long = System.currentTimeMillis()
)

/**
 * Educational completion certificates introduced in schema v3 (lossless migration from v2).
 * NOTE: Certificates are educational records only — NOT professional licenses, degrees, or clinical qualifications.
 */
@Entity(tableName = "issued_certificates")
data class CertificateEntity(
    @PrimaryKey val certificateId: String,
    val courseId: String,
    val courseTitleEn: String,
    val courseTitlePs: String,
    val studentName: String,
    val achievement: String,
    val issuedAt: Long = System.currentTimeMillis()
)

/**
 * Daily local study activity tracker introduced in schema v3 (lossless migration from v2).
 * Powers offline daily learning goals and study streaks.
 */
@Entity(tableName = "daily_study_activity")
data class DailyStudyActivityEntity(
    @PrimaryKey val dateIso: String, // YYYY-MM-DD
    val lessonsCompleted: Int = 0,
    val quizzesTaken: Int = 0,
    val minutesStudied: Int = 0
)

/**
 * Clinical case quiz & decision simulator attempts introduced in schema v4 (lossless migration from v3).
 */
@Entity(
    tableName = "case_quiz_attempts",
    indices = [Index(value = ["caseId"])]
)
data class CaseQuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val caseId: String,
    val category: String,
    val score: Int,
    val total: Int,
    val escalationCorrect: Boolean,
    val attemptedAt: Long = System.currentTimeMillis()
)

/**
 * ECG Academy practice & rhythm quiz attempts introduced in schema v4 (lossless migration from v3).
 */
@Entity(
    tableName = "ecg_practice_attempts",
    indices = [Index(value = ["rhythmId"])]
)
data class EcgPracticeAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val exerciseId: String,
    val rhythmId: String,
    val correct: Boolean,
    val attemptedAt: Long = System.currentTimeMillis()
)

// ───────────────────── PHASE 10: ADVANCED PHARMACOLOGY ACADEMY (v5) ─────────────────────

/**
 * Therapeutic category table for the 39 pharmacology classes (introduced in v5).
 */
@Entity(tableName = "medicine_categories")
data class MedicineCategoryEntity(
    @PrimaryKey val code: String,
    val number: Int,
    val labelEn: String,
    val labelPs: String,
    val diagramMode: String
)

/**
 * Master generic medicine catalog (1,000+ unique WHO INN generic medicines) introduced in v5.
 * Never duplicates Phase 1–8 medicines; matching records set `legacyDrugId` to extend the original entry.
 */
@Entity(
    tableName = "adv_medicines",
    indices = [
        Index(value = ["genericName"], unique = true),
        Index(value = ["categoryCode"]),
        Index(value = ["atcCode"]),
        Index(value = ["isHighAlert"])
    ]
)
data class MedicineEntity(
    @PrimaryKey val id: String,
    val genericName: String,
    val brandNames: String,
    val namePs: String,
    val drugClass: String,
    val categoryCode: String,
    val atcCode: String,
    val routes: String,
    val forms: String,
    val indicationsEn: String,
    val indicationsPs: String,
    val isHighAlert: Boolean,
    val hasBlackBoxWarning: Boolean,
    val isCoreDetailed: Boolean,
    val legacyDrugId: String,
    val searchKeywords: String
)

/**
 * User-bookmarked/favorite generic medicines in Advanced Pharmacology Academy (v5).
 */
@Entity(tableName = "medicine_favorites")
data class MedicineFavoriteEntity(
    @PrimaryKey val medicineId: String,
    val genericName: String,
    val categoryCode: String,
    val savedAt: Long = System.currentTimeMillis()
)

/**
 * Per-medicine study progress & completion tracker (v5).
 */
@Entity(
    tableName = "medicine_progress",
    indices = [Index(value = ["completed"])]
)
data class MedicineProgressEntity(
    @PrimaryKey val medicineId: String,
    val genericName: String,
    val completed: Boolean = false,
    val viewCount: Int = 1,
    val lastViewedAt: Long = System.currentTimeMillis()
)

/**
 * Pharmacology quiz attempts (per medicine or category quiz) introduced in v5.
 */
@Entity(
    tableName = "medicine_quiz_attempts",
    indices = [Index(value = ["medicineId"]), Index(value = ["categoryCode"])]
)
data class MedicineQuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val medicineId: String,
    val categoryCode: String,
    val score: Int,
    val total: Int,
    val attemptedAt: Long = System.currentTimeMillis()
)

/**
 * Recently viewed medicines for quick offline resume (v5).
 */
@Entity(
    tableName = "medicine_recent_views",
    indices = [Index(value = ["viewedAt"])]
)
data class MedicineRecentViewEntity(
    @PrimaryKey val medicineId: String,
    val genericName: String,
    val categoryCode: String,
    val viewedAt: Long = System.currentTimeMillis()
)

/**
 * Authoritative clinical pharmacology source references mapped by category (v5).
 */
@Entity(
    tableName = "medicine_references",
    indices = [Index(value = ["categoryCode"])]
)
data class MedicineReferenceEntity(
    @PrimaryKey val id: String,
    val categoryCode: String,
    val sourceName: String,
    val url: String,
    val publicationDate: String,
    val reviewedDate: String
)

// ─────────── PHASE 11: ADVANCED PRACTICAL NURSING & CLINICAL SKILLS ACADEMY (v6) ───────────

/**
 * Persists interactive step-by-step practical checklist completion per nursing skill (v6).
 */
@Entity(
    tableName = "nursing_checklist_progress",
    primaryKeys = ["skillId", "stepIndex"],
    indices = [Index(value = ["skillId"])]
)
data class NursingChecklistProgressEntity(
    val skillId: String,
    val stepIndex: Int,
    val completed: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

/**
 * Tracks completion, favorite state, and last viewed timestamp per practical skill (v6).
 */
@Entity(
    tableName = "nursing_skill_progress",
    indices = [Index(value = ["moduleCode"]), Index(value = ["completed"])]
)
data class NursingSkillProgressEntity(
    @PrimaryKey val skillId: String,
    val moduleCode: String,
    val titleEn: String,
    val titlePs: String,
    val completed: Boolean = false,
    val favorited: Boolean = false,
    val lastViewedAt: Long = System.currentTimeMillis()
)

/**
 * Stores practical nursing quiz, OSCE-style, equipment-ID, and module exam attempts (v6).
 */
@Entity(
    tableName = "nursing_exam_attempts",
    indices = [Index(value = ["examType"]), Index(value = ["moduleCode"])]
)
data class NursingExamAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val examType: String, // "SKILL_QUIZ", "OSCE", "EQUIPMENT_ID", "CALC_DRILL", "MODULE_EXAM"
    val moduleCode: String,
    val score: Int,
    val total: Int,
    val attemptedAt: Long = System.currentTimeMillis()
)

/**
 * Stores fictional virtual-patient clinical simulation attempts and escalation outcomes (v6).
 */
@Entity(
    tableName = "nursing_sim_attempts",
    indices = [Index(value = ["scenarioId"])]
)
data class NursingSimAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val scenarioId: String,
    val score: Int,
    val total: Int,
    val escalationCorrect: Boolean,
    val attemptedAt: Long = System.currentTimeMillis()
)
