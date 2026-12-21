package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        BookmarkEntity::class,
        LessonProgressEntity::class,
        QuizAttemptEntity::class,
        DownloadedPackEntity::class,
        SearchIndexEntity::class,
        FlashcardMasteryEntity::class,
        BackupHistoryEntity::class,
        CertificateEntity::class,
        DailyStudyActivityEntity::class,
        CaseQuizAttemptEntity::class,
        EcgPracticeAttemptEntity::class,
        MedicineCategoryEntity::class,
        MedicineEntity::class,
        MedicineFavoriteEntity::class,
        MedicineProgressEntity::class,
        MedicineQuizAttemptEntity::class,
        MedicineRecentViewEntity::class,
        MedicineReferenceEntity::class,
        NursingChecklistProgressEntity::class,
        NursingSkillProgressEntity::class,
        NursingExamAttemptEntity::class,
        NursingSimAttemptEntity::class
    ],
    version = MedicalDatabase.CURRENT_VERSION,
    exportSchema = true
)
abstract class MedicalDatabase : RoomDatabase() {
    abstract fun medicalDao(): MedicalDao

    companion object {
        const val DB_NAME = "dawoodzai_medical.db"
        const val CURRENT_VERSION = 6

        /**
         * Lossless migration v1 -> v2:
         * - Adds `backup_history` audit table for local backup/restore tracking.
         * - Adds read-performance indexes on `bookmarks.itemType`, `lesson_progress.completed`,
         *   and `search_index.itemType` for low-end 4GB RAM smartphones.
         * - Preserves 100% of existing bookmarks, progress, quiz attempts, packs, search index, and flashcards.
         */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `backup_history` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `eventType` TEXT NOT NULL,
                        `summary` TEXT NOT NULL,
                        `checksumSha256` TEXT NOT NULL,
                        `itemCount` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_bookmarks_itemType` ON `bookmarks` (`itemType`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_lesson_progress_completed` ON `lesson_progress` (`completed`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_search_index_itemType` ON `search_index` (`itemType`)")
            }
        }

        /**
         * Lossless migration v2 -> v3:
         * - Adds `issued_certificates` for offline educational completion records (with PDF export).
         * - Adds `daily_study_activity` for offline daily learning goals and study streaks.
         * - Preserves 100% of existing bookmarks, progress, quiz attempts, packs, search index,
         *   flashcard mastery, and backup history.
         */
        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `issued_certificates` (
                        `certificateId` TEXT NOT NULL PRIMARY KEY,
                        `courseId` TEXT NOT NULL,
                        `courseTitleEn` TEXT NOT NULL,
                        `courseTitlePs` TEXT NOT NULL,
                        `studentName` TEXT NOT NULL,
                        `achievement` TEXT NOT NULL,
                        `issuedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `daily_study_activity` (
                        `dateIso` TEXT NOT NULL PRIMARY KEY,
                        `lessonsCompleted` INTEGER NOT NULL,
                        `quizzesTaken` INTEGER NOT NULL,
                        `minutesStudied` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        /**
         * Lossless migration v3 -> v4 (Phase 9):
         * - Adds `case_quiz_attempts` for Clinical Case Studies Academy quiz & decision simulator tracking.
         * - Adds `ecg_practice_attempts` for ECG Academy calculation & rhythm quiz tracking.
         * - Preserves 100% of all v1–v3 data without destructive reset.
         */
        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `case_quiz_attempts` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `caseId` TEXT NOT NULL,
                        `category` TEXT NOT NULL,
                        `score` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `escalationCorrect` INTEGER NOT NULL,
                        `attemptedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_case_quiz_attempts_caseId` ON `case_quiz_attempts` (`caseId`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `ecg_practice_attempts` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `exerciseId` TEXT NOT NULL,
                        `rhythmId` TEXT NOT NULL,
                        `correct` INTEGER NOT NULL,
                        `attemptedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_ecg_practice_attempts_rhythmId` ON `ecg_practice_attempts` (`rhythmId`)")
            }
        }

        /**
         * Lossless migration v4 -> v5 (Phase 10 — Advanced Pharmacology Academy):
         * - Adds normalized tables for 1,000+ unique generic medicines, 39 categories,
         *   favorites, progress, quiz attempts, recent views, and authoritative references.
         * - Preserves 100% of all v1–v4 user records without destructive reset.
         */
        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medicine_categories` (
                        `code` TEXT NOT NULL PRIMARY KEY,
                        `number` INTEGER NOT NULL,
                        `labelEn` TEXT NOT NULL,
                        `labelPs` TEXT NOT NULL,
                        `diagramMode` TEXT NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `adv_medicines` (
                        `id` TEXT NOT NULL PRIMARY KEY,
                        `genericName` TEXT NOT NULL,
                        `brandNames` TEXT NOT NULL,
                        `namePs` TEXT NOT NULL,
                        `drugClass` TEXT NOT NULL,
                        `categoryCode` TEXT NOT NULL,
                        `atcCode` TEXT NOT NULL,
                        `routes` TEXT NOT NULL,
                        `forms` TEXT NOT NULL,
                        `indicationsEn` TEXT NOT NULL,
                        `indicationsPs` TEXT NOT NULL,
                        `isHighAlert` INTEGER NOT NULL,
                        `hasBlackBoxWarning` INTEGER NOT NULL,
                        `isCoreDetailed` INTEGER NOT NULL,
                        `legacyDrugId` TEXT NOT NULL,
                        `searchKeywords` TEXT NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_adv_medicines_genericName` ON `adv_medicines` (`genericName`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_adv_medicines_categoryCode` ON `adv_medicines` (`categoryCode`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_adv_medicines_atcCode` ON `adv_medicines` (`atcCode`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_adv_medicines_isHighAlert` ON `adv_medicines` (`isHighAlert`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medicine_favorites` (
                        `medicineId` TEXT NOT NULL PRIMARY KEY,
                        `genericName` TEXT NOT NULL,
                        `categoryCode` TEXT NOT NULL,
                        `savedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medicine_progress` (
                        `medicineId` TEXT NOT NULL PRIMARY KEY,
                        `genericName` TEXT NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `viewCount` INTEGER NOT NULL,
                        `lastViewedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_progress_completed` ON `medicine_progress` (`completed`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medicine_quiz_attempts` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `medicineId` TEXT NOT NULL,
                        `categoryCode` TEXT NOT NULL,
                        `score` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `attemptedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_quiz_attempts_medicineId` ON `medicine_quiz_attempts` (`medicineId`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_quiz_attempts_categoryCode` ON `medicine_quiz_attempts` (`categoryCode`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medicine_recent_views` (
                        `medicineId` TEXT NOT NULL PRIMARY KEY,
                        `genericName` TEXT NOT NULL,
                        `categoryCode` TEXT NOT NULL,
                        `viewedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_recent_views_viewedAt` ON `medicine_recent_views` (`viewedAt`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medicine_references` (
                        `id` TEXT NOT NULL PRIMARY KEY,
                        `categoryCode` TEXT NOT NULL,
                        `sourceName` TEXT NOT NULL,
                        `url` TEXT NOT NULL,
                        `publicationDate` TEXT NOT NULL,
                        `reviewedDate` TEXT NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_references_categoryCode` ON `medicine_references` (`categoryCode`)")
            }
        }

        /**
         * Lossless migration v5 -> v6 (Phase 11 — Advanced Practical Nursing & Clinical Skills Academy):
         * - Adds `nursing_checklist_progress`, `nursing_skill_progress`, `nursing_exam_attempts`,
         *   and `nursing_sim_attempts`.
         * - Preserves 100% of all v1–v5 records without destructive reset.
         */
        val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `nursing_checklist_progress` (
                        `skillId` TEXT NOT NULL,
                        `stepIndex` INTEGER NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `updatedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`skillId`, `stepIndex`)
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_nursing_checklist_progress_skillId` ON `nursing_checklist_progress` (`skillId`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `nursing_skill_progress` (
                        `skillId` TEXT NOT NULL PRIMARY KEY,
                        `moduleCode` TEXT NOT NULL,
                        `titleEn` TEXT NOT NULL,
                        `titlePs` TEXT NOT NULL,
                        `completed` INTEGER NOT NULL,
                        `favorited` INTEGER NOT NULL,
                        `lastViewedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_nursing_skill_progress_moduleCode` ON `nursing_skill_progress` (`moduleCode`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_nursing_skill_progress_completed` ON `nursing_skill_progress` (`completed`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `nursing_exam_attempts` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `examType` TEXT NOT NULL,
                        `moduleCode` TEXT NOT NULL,
                        `score` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `attemptedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_nursing_exam_attempts_examType` ON `nursing_exam_attempts` (`examType`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_nursing_exam_attempts_moduleCode` ON `nursing_exam_attempts` (`moduleCode`)")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `nursing_sim_attempts` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `scenarioId` TEXT NOT NULL,
                        `score` INTEGER NOT NULL,
                        `total` INTEGER NOT NULL,
                        `escalationCorrect` INTEGER NOT NULL,
                        `attemptedAt` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_nursing_sim_attempts_scenarioId` ON `nursing_sim_attempts` (`scenarioId`)")
            }
        }

        val ALL_MIGRATIONS: Array<Migration> = arrayOf(
            MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6
        )

        @Volatile
        private var INSTANCE: MedicalDatabase? = null

        fun getInstance(context: Context): MedicalDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildSafeDatabase(context.applicationContext).also { INSTANCE = it }
            }
        }

        private fun buildSafeDatabase(context: Context): MedicalDatabase {
            // Create and verify a pre-migration backup before opening an older schema.
            DatabaseSafetyManager.ensurePreMigrationBackup(context, DB_NAME, CURRENT_VERSION)

            // NO fallbackToDestructiveMigration() — user data must never be silently erased.
            return Room.databaseBuilder(
                context,
                MedicalDatabase::class.java,
                DB_NAME
            )
                .addMigrations(*ALL_MIGRATIONS)
                .build()
        }
    }
}
