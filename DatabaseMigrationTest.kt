package com.example

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.db.BackupHistoryEntity
import com.example.data.db.DatabaseSafetyManager
import com.example.data.db.MedicalDatabase
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DatabaseMigrationTest {

    private lateinit var context: Context
    private val testDbName = "migration_test_dawoodzai.db"

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        DatabaseSafetyManager.resetHealthStateForTesting()
        deleteTestArtifacts()
    }

    @After
    fun tearDown() {
        deleteTestArtifacts()
    }

    private fun deleteTestArtifacts() {
        context.deleteDatabase(testDbName)
        val backupDir = DatabaseSafetyManager.backupDirectory(context)
        backupDir.listFiles()?.forEach { it.delete() }
    }

    /**
     * Builds an exact Room schema v1 SQLite database populated with realistic user data.
     */
    private fun createPopulatedV1Database(dbFile: File) {
        dbFile.parentFile?.mkdirs()
        SQLiteDatabase.openOrCreateDatabase(dbFile, null).use { db ->
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `bookmarks` (
                    `id` TEXT NOT NULL,
                    `itemType` TEXT NOT NULL,
                    `itemId` TEXT NOT NULL,
                    `titleEn` TEXT NOT NULL,
                    `titlePs` TEXT NOT NULL,
                    `subtitleEn` TEXT NOT NULL,
                    `subtitlePs` TEXT NOT NULL,
                    `savedAt` INTEGER NOT NULL,
                    PRIMARY KEY(`id`)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `lesson_progress` (
                    `id` TEXT NOT NULL,
                    `itemType` TEXT NOT NULL,
                    `itemId` TEXT NOT NULL,
                    `titleEn` TEXT NOT NULL,
                    `titlePs` TEXT NOT NULL,
                    `completed` INTEGER NOT NULL,
                    `lastViewedAt` INTEGER NOT NULL,
                    PRIMARY KEY(`id`)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `quiz_attempts` (
                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    `category` TEXT NOT NULL,
                    `score` INTEGER NOT NULL,
                    `total` INTEGER NOT NULL,
                    `attemptedAt` INTEGER NOT NULL
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `downloaded_packs` (
                    `departmentId` TEXT NOT NULL,
                    `sizeMb` REAL NOT NULL,
                    `isDownloaded` INTEGER NOT NULL,
                    `downloadedAt` INTEGER NOT NULL,
                    PRIMARY KEY(`departmentId`)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `search_index` (
                    `id` TEXT NOT NULL,
                    `itemType` TEXT NOT NULL,
                    `itemId` TEXT NOT NULL,
                    `titleEn` TEXT NOT NULL,
                    `titlePs` TEXT NOT NULL,
                    `subtitleEn` TEXT NOT NULL,
                    `subtitlePs` TEXT NOT NULL,
                    `keywords` TEXT NOT NULL,
                    PRIMARY KEY(`id`)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `flashcard_mastery` (
                    `cardId` TEXT NOT NULL,
                    `mastered` INTEGER NOT NULL,
                    `updatedAt` INTEGER NOT NULL,
                    PRIMARY KEY(`cardId`)
                )
                """.trimIndent()
            )

            // Seed realistic user records across ALL v1 tables
            db.execSQL(
                "INSERT INTO bookmarks VALUES ('DISEASE:cholera','DISEASE','cholera','Cholera','کولرا','Vibrio cholerae','ساري',1700000001000)"
            )
            db.execSQL(
                "INSERT INTO bookmarks VALUES ('DRUG:amoxicillin','DRUG','amoxicillin','Amoxicillin','اموکسیسیلین','Antibiotic','انټي بیوتیک',1700000002000)"
            )
            db.execSQL(
                "INSERT INTO lesson_progress VALUES ('DISEASE:tuberculosis','DISEASE','tuberculosis','Tuberculosis','نری رنځ (TB)',1,1700000003000)"
            )
            db.execSQL(
                "INSERT INTO quiz_attempts (category, score, total, attemptedAt) VALUES ('INFECTIOUS', 9, 10, 1700000004000)"
            )
            db.execSQL(
                "INSERT INTO downloaded_packs VALUES ('infectious_diseases', 24.5, 1, 1700000005000)"
            )
            db.execSQL(
                "INSERT INTO search_index VALUES ('DISEASE:cholera','DISEASE','cholera','Cholera','کولرا','Vibrio cholerae','ساري','watery diarrhea')"
            )
            db.execSQL(
                "INSERT INTO flashcard_mastery VALUES ('fc_1', 1, 1700000006000)"
            )
            db.version = 1
        }
    }

    @Test
    fun `migration 1 to 2 preserves all user data creates backup history and indexes`() = runBlocking {
        val dbFile = context.getDatabasePath(testDbName)
        createPopulatedV1Database(dbFile)

        // 1. Pre-migration verified backup must succeed
        val backup = DatabaseSafetyManager.ensurePreMigrationBackup(context, testDbName, MedicalDatabase.CURRENT_VERSION)
        assertNotNull("Expected verified pre-migration backup", backup)
        assertTrue("Backup file should exist", backup!!.file.exists())
        assertTrue("Backup integrity_check should return ok", backup.integrityOk)
        assertEquals(64, backup.sha256Hex.length)
        assertEquals(1, backup.fromVersion)
        assertEquals(6, backup.toVersion)

        // Health state reflects migrated with backup
        assertTrue(DatabaseSafetyManager.lastHealthState is DatabaseSafetyManager.DatabaseHealthState.MigratedWithBackup)

        // 2. Open with Room v6 using explicit non-destructive MIGRATION_1_2 .. MIGRATION_5_6
        val migratedDb = Room.databaseBuilder(context, MedicalDatabase::class.java, testDbName)
            .addMigrations(*MedicalDatabase.ALL_MIGRATIONS)
            .allowMainThreadQueries()
            .build()

        try {
            val dao = migratedDb.medicalDao()

            // Every single v1 record must remain intact
            val bookmarks = dao.getAllBookmarks()
            assertEquals(2, bookmarks.size)
            assertTrue(bookmarks.any { it.id == "DISEASE:cholera" && it.titlePs == "کولرا" })
            assertTrue(bookmarks.any { it.id == "DRUG:amoxicillin" })

            val progress = dao.getAllProgress()
            assertEquals(1, progress.size)
            assertTrue(progress.first().completed)
            assertEquals("DISEASE:tuberculosis", progress.first().id)

            val quizzes = dao.getAllQuizAttempts()
            assertEquals(1, quizzes.size)
            assertEquals(9, quizzes.first().score)
            assertEquals(10, quizzes.first().total)

            val packs = dao.getAllDownloadedPacks()
            assertEquals(1, packs.size)
            assertEquals("infectious_diseases", packs.first().departmentId)

            val flashcards = dao.getAllFlashcardMastery()
            assertEquals(1, flashcards.size)
            assertTrue(flashcards.first().mastered)

            assertEquals(1, dao.getSearchIndexCount())

            // New v2 table `backup_history` must be writable and readable
            dao.insertBackupHistory(
                BackupHistoryEntity(
                    eventType = "PRE_MIGRATION_BACKUP",
                    summary = "Verified v1 -> v3 backup",
                    checksumSha256 = backup.sha256Hex.take(16),
                    itemCount = 6
                )
            )
            assertEquals(1, dao.getAllBackupHistory().size)

            // New v3 tables `issued_certificates` & `daily_study_activity` must be writable and readable
            dao.insertCertificate(
                com.example.data.db.CertificateEntity(
                    certificateId = "DMA-TEST-12345678",
                    courseId = "core_academy",
                    courseTitleEn = "Medical & Nursing Foundations",
                    courseTitlePs = "د طب او نرسنګ بنسټونه",
                    studentName = "Ahmad Learner",
                    achievement = "5 lessons • 2 quizzes",
                    issuedAt = 1700000010000L
                )
            )
            assertEquals(1, dao.getAllCertificates().size)

            dao.upsertDailyActivity(
                com.example.data.db.DailyStudyActivityEntity(
                    dateIso = "2026-12-19",
                    lessonsCompleted = 3,
                    quizzesTaken = 1,
                    minutesStudied = 25
                )
            )
            assertEquals(1, dao.getAllDailyStudyActivity().size)

            // New v4 tables `case_quiz_attempts` & `ecg_practice_attempts` must be writable and readable
            dao.insertCaseQuizAttempt(
                com.example.data.db.CaseQuizAttemptEntity(
                    caseId = "cc_01",
                    category = "CARDIOLOGY",
                    score = 5,
                    total = 5,
                    escalationCorrect = true,
                    attemptedAt = 1700000011000L
                )
            )
            assertEquals(1, dao.getAllCaseQuizAttempts().size)

            dao.insertEcgPracticeAttempt(
                com.example.data.db.EcgPracticeAttemptEntity(
                    exerciseId = "ecg_ex_1",
                    rhythmId = "NORMAL_SINUS",
                    correct = true,
                    attemptedAt = 1700000012000L
                )
            )
            assertEquals(1, dao.getAllEcgPracticeAttempts().size)

            // Verify schema version and performance indexes directly in SQLite
            val sqlite = migratedDb.openHelper.writableDatabase
            assertEquals(6, sqlite.version)
            val indexNames = mutableSetOf<String>()
            sqlite.query("SELECT name FROM sqlite_master WHERE type='index'").use { c ->
                while (c.moveToNext()) indexNames.add(c.getString(0))
            }
            assertTrue(indexNames.contains("index_bookmarks_itemType"))
            assertTrue(indexNames.contains("index_lesson_progress_completed"))
            assertTrue(indexNames.contains("index_search_index_itemType"))
            assertTrue(indexNames.contains("index_case_quiz_attempts_caseId"))
            assertTrue(indexNames.contains("index_ecg_practice_attempts_rhythmId"))
            assertTrue(indexNames.contains("index_adv_medicines_genericName"))
            assertTrue(indexNames.contains("index_adv_medicines_categoryCode"))
            assertTrue(indexNames.contains("index_medicine_progress_completed"))
            assertTrue(indexNames.contains("index_medicine_quiz_attempts_medicineId"))
            assertTrue(indexNames.contains("index_nursing_checklist_progress_skillId"))
            assertTrue(indexNames.contains("index_nursing_skill_progress_moduleCode"))
            assertTrue(indexNames.contains("index_nursing_skill_progress_completed"))
            assertTrue(indexNames.contains("index_nursing_exam_attempts_examType"))
            assertTrue(indexNames.contains("index_nursing_exam_attempts_moduleCode"))
            assertTrue(indexNames.contains("index_nursing_sim_attempts_scenarioId"))
            assertEquals(0, dao.getAdvMedicineCount())
        } finally {
            migratedDb.close()
        }
    }

    @Test
    fun `migration 2 to 3 preserves all v2 records and backup history`() = runBlocking {
        val v2Name = "migration_v2_to_v3.db"
        context.deleteDatabase(v2Name)
        val dbFile = context.getDatabasePath(v2Name)
        createPopulatedV1Database(dbFile)
        // Upgrade file to exact v2 schema
        SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READWRITE).use { db ->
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
            db.execSQL(
                "INSERT INTO backup_history (eventType, summary, checksumSha256, itemCount, createdAt) VALUES ('EXPORT', 'v2 export', 'abcdef1234567890', 6, 1700000009000)"
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_bookmarks_itemType` ON `bookmarks` (`itemType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_lesson_progress_completed` ON `lesson_progress` (`completed`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_search_index_itemType` ON `search_index` (`itemType`)")
            db.version = 2
        }

        val migrated = Room.databaseBuilder(context, MedicalDatabase::class.java, v2Name)
            .addMigrations(*MedicalDatabase.ALL_MIGRATIONS)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = migrated.medicalDao()
            assertEquals(6, migrated.openHelper.writableDatabase.version)
            assertEquals(2, dao.getAllBookmarks().size)
            assertEquals(1, dao.getAllProgress().size)
            assertEquals(1, dao.getAllQuizAttempts().size)
            assertEquals(1, dao.getAllBackupHistory().size)
            assertEquals(0, dao.getAllCertificates().size)
            assertEquals(0, dao.getAllDailyStudyActivity().size)
            assertEquals(0, dao.getAllCaseQuizAttempts().size)
            assertEquals(0, dao.getAllEcgPracticeAttempts().size)
        } finally {
            migrated.close()
            context.deleteDatabase(v2Name)
        }
    }

    @Test
    fun `migration 3 to 4 preserves all v3 records certificates and daily activity`() = runBlocking {
        val v3Name = "migration_v3_to_v4.db"
        context.deleteDatabase(v3Name)
        val dbFile = context.getDatabasePath(v3Name)
        createPopulatedV1Database(dbFile)
        // Upgrade file to exact v3 schema
        SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READWRITE).use { db ->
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
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `issued_certificates` (
                    `certificateId` TEXT NOT NULL,
                    `courseId` TEXT NOT NULL,
                    `courseTitleEn` TEXT NOT NULL,
                    `courseTitlePs` TEXT NOT NULL,
                    `studentName` TEXT NOT NULL,
                    `achievement` TEXT NOT NULL,
                    `issuedAt` INTEGER NOT NULL,
                    PRIMARY KEY(`certificateId`)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `daily_study_activity` (
                    `dateIso` TEXT NOT NULL,
                    `lessonsCompleted` INTEGER NOT NULL,
                    `quizzesTaken` INTEGER NOT NULL,
                    `minutesStudied` INTEGER NOT NULL,
                    PRIMARY KEY(`dateIso`)
                )
                """.trimIndent()
            )
            db.execSQL(
                "INSERT INTO backup_history (eventType, summary, checksumSha256, itemCount, createdAt) VALUES ('EXPORT', 'v3 export', 'abcdef1234567890', 8, 1700000009000)"
            )
            db.execSQL(
                "INSERT INTO issued_certificates VALUES ('DMA-V3-0001', 'core_academy', 'Core Foundations', 'بنسټونه', 'Zainab Learner', '12 lessons', 1700000010000)"
            )
            db.execSQL(
                "INSERT INTO daily_study_activity VALUES ('2026-12-19', 4, 2, 30)"
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_bookmarks_itemType` ON `bookmarks` (`itemType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_lesson_progress_completed` ON `lesson_progress` (`completed`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_search_index_itemType` ON `search_index` (`itemType`)")
            db.version = 3
        }

        val migrated = Room.databaseBuilder(context, MedicalDatabase::class.java, v3Name)
            .addMigrations(*MedicalDatabase.ALL_MIGRATIONS)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = migrated.medicalDao()
            val sqlite = migrated.openHelper.writableDatabase
            assertEquals(6, sqlite.version)
            assertEquals(2, dao.getAllBookmarks().size)
            assertEquals(1, dao.getAllProgress().size)
            assertEquals(1, dao.getAllQuizAttempts().size)
            assertEquals(1, dao.getAllBackupHistory().size)
            assertEquals(1, dao.getAllCertificates().size)
            assertEquals("DMA-V3-0001", dao.getAllCertificates().first().certificateId)
            assertEquals(1, dao.getAllDailyStudyActivity().size)
            assertEquals(4, dao.getAllDailyStudyActivity().first().lessonsCompleted)

            // Verify new v4 tables are empty and writable
            assertEquals(0, dao.getAllCaseQuizAttempts().size)
            assertEquals(0, dao.getAllEcgPracticeAttempts().size)
            dao.insertCaseQuizAttempt(
                com.example.data.db.CaseQuizAttemptEntity(
                    caseId = "cc_02",
                    category = "CARDIOLOGY",
                    score = 4,
                    total = 5,
                    escalationCorrect = true
                )
            )
            dao.insertEcgPracticeAttempt(
                com.example.data.db.EcgPracticeAttemptEntity(
                    exerciseId = "ecg_rhythm_AFIB",
                    rhythmId = "ATRIAL_FIBRILLATION",
                    correct = true
                )
            )
            assertEquals(1, dao.getAllCaseQuizAttempts().size)
            assertEquals(1, dao.getAllEcgPracticeAttempts().size)

            val indexNames = mutableSetOf<String>()
            sqlite.query("SELECT name FROM sqlite_master WHERE type='index'").use { c ->
                while (c.moveToNext()) indexNames.add(c.getString(0))
            }
            assertTrue(indexNames.contains("index_case_quiz_attempts_caseId"))
            assertTrue(indexNames.contains("index_ecg_practice_attempts_rhythmId"))
        } finally {
            migrated.close()
            context.deleteDatabase(v3Name)
        }
    }

    @Test
    fun `migration 4 to 5 preserves all v4 records case and ecg attempts`() = runBlocking {
        val v4Name = "migration_v4_to_v5.db"
        context.deleteDatabase(v4Name)
        val dbFile = context.getDatabasePath(v4Name)
        createPopulatedV1Database(dbFile)
        // Upgrade file to exact v4 schema
        SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READWRITE).use { db ->
            db.execSQL("CREATE TABLE IF NOT EXISTS `backup_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `eventType` TEXT NOT NULL, `summary` TEXT NOT NULL, `checksumSha256` TEXT NOT NULL, `itemCount` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS `issued_certificates` (`certificateId` TEXT NOT NULL, `courseId` TEXT NOT NULL, `courseTitleEn` TEXT NOT NULL, `courseTitlePs` TEXT NOT NULL, `studentName` TEXT NOT NULL, `achievement` TEXT NOT NULL, `issuedAt` INTEGER NOT NULL, PRIMARY KEY(`certificateId`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `daily_study_activity` (`dateIso` TEXT NOT NULL, `lessonsCompleted` INTEGER NOT NULL, `quizzesTaken` INTEGER NOT NULL, `minutesStudied` INTEGER NOT NULL, PRIMARY KEY(`dateIso`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `case_quiz_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `caseId` TEXT NOT NULL, `category` TEXT NOT NULL, `score` INTEGER NOT NULL, `total` INTEGER NOT NULL, `escalationCorrect` INTEGER NOT NULL, `attemptedAt` INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS `ecg_practice_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `exerciseId` TEXT NOT NULL, `rhythmId` TEXT NOT NULL, `correct` INTEGER NOT NULL, `attemptedAt` INTEGER NOT NULL)")
            db.execSQL("INSERT INTO case_quiz_attempts (caseId, category, score, total, escalationCorrect, attemptedAt) VALUES ('cc_05', 'CARDIOLOGY', 5, 5, 1, 1700000020000)")
            db.execSQL("INSERT INTO ecg_practice_attempts (exerciseId, rhythmId, correct, attemptedAt) VALUES ('ecg_ex_2', 'VTACH', 1, 1700000021000)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_bookmarks_itemType` ON `bookmarks` (`itemType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_lesson_progress_completed` ON `lesson_progress` (`completed`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_search_index_itemType` ON `search_index` (`itemType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_case_quiz_attempts_caseId` ON `case_quiz_attempts` (`caseId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ecg_practice_attempts_rhythmId` ON `ecg_practice_attempts` (`rhythmId`)")
            db.version = 4
        }

        val migrated = Room.databaseBuilder(context, MedicalDatabase::class.java, v4Name)
            .addMigrations(*MedicalDatabase.ALL_MIGRATIONS)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = migrated.medicalDao()
            assertEquals(6, migrated.openHelper.writableDatabase.version)
            assertEquals(2, dao.getAllBookmarks().size)
            assertEquals(1, dao.getAllCaseQuizAttempts().size)
            assertEquals("cc_05", dao.getAllCaseQuizAttempts().first().caseId)
            assertEquals(1, dao.getAllEcgPracticeAttempts().size)
            assertEquals("VTACH", dao.getAllEcgPracticeAttempts().first().rhythmId)

            dao.insertMedicineFavorite(
                com.example.data.db.MedicineFavoriteEntity("med_amoxicillin", "Amoxicillin", "ANTIBIOTICS", 1700000030000L)
            )
            assertEquals(1, dao.getAllMedicineFavorites().size)
        } finally {
            migrated.close()
            context.deleteDatabase(v4Name)
        }
    }

    @Test
    fun `migration 5 to 6 preserves all v5 records and medicine data`() = runBlocking {
        val v5Name = "migration_v5_to_v6.db"
        context.deleteDatabase(v5Name)
        val dbFile = context.getDatabasePath(v5Name)
        createPopulatedV1Database(dbFile)
        SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READWRITE).use { db ->
            db.execSQL("CREATE TABLE IF NOT EXISTS `backup_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `eventType` TEXT NOT NULL, `summary` TEXT NOT NULL, `checksumSha256` TEXT NOT NULL, `itemCount` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS `issued_certificates` (`certificateId` TEXT NOT NULL, `courseId` TEXT NOT NULL, `courseTitleEn` TEXT NOT NULL, `courseTitlePs` TEXT NOT NULL, `studentName` TEXT NOT NULL, `achievement` TEXT NOT NULL, `issuedAt` INTEGER NOT NULL, PRIMARY KEY(`certificateId`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `daily_study_activity` (`dateIso` TEXT NOT NULL, `lessonsCompleted` INTEGER NOT NULL, `quizzesTaken` INTEGER NOT NULL, `minutesStudied` INTEGER NOT NULL, PRIMARY KEY(`dateIso`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `case_quiz_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `caseId` TEXT NOT NULL, `category` TEXT NOT NULL, `score` INTEGER NOT NULL, `total` INTEGER NOT NULL, `escalationCorrect` INTEGER NOT NULL, `attemptedAt` INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS `ecg_practice_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `exerciseId` TEXT NOT NULL, `rhythmId` TEXT NOT NULL, `correct` INTEGER NOT NULL, `attemptedAt` INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_categories` (`code` TEXT NOT NULL, `number` INTEGER NOT NULL, `labelEn` TEXT NOT NULL, `labelPs` TEXT NOT NULL, `diagramMode` TEXT NOT NULL, PRIMARY KEY(`code`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `adv_medicines` (`id` TEXT NOT NULL, `genericName` TEXT NOT NULL, `brandNames` TEXT NOT NULL, `namePs` TEXT NOT NULL, `drugClass` TEXT NOT NULL, `categoryCode` TEXT NOT NULL, `atcCode` TEXT NOT NULL, `routes` TEXT NOT NULL, `forms` TEXT NOT NULL, `indicationsEn` TEXT NOT NULL, `indicationsPs` TEXT NOT NULL, `isHighAlert` INTEGER NOT NULL, `hasBlackBoxWarning` INTEGER NOT NULL, `isCoreDetailed` INTEGER NOT NULL, `legacyDrugId` TEXT NOT NULL, `searchKeywords` TEXT NOT NULL, PRIMARY KEY(`id`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_favorites` (`medicineId` TEXT NOT NULL, `genericName` TEXT NOT NULL, `categoryCode` TEXT NOT NULL, `savedAt` INTEGER NOT NULL, PRIMARY KEY(`medicineId`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_progress` (`medicineId` TEXT NOT NULL, `genericName` TEXT NOT NULL, `completed` INTEGER NOT NULL, `viewCount` INTEGER NOT NULL, `lastViewedAt` INTEGER NOT NULL, PRIMARY KEY(`medicineId`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_quiz_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `medicineId` TEXT NOT NULL, `categoryCode` TEXT NOT NULL, `score` INTEGER NOT NULL, `total` INTEGER NOT NULL, `attemptedAt` INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_recent_views` (`medicineId` TEXT NOT NULL, `genericName` TEXT NOT NULL, `categoryCode` TEXT NOT NULL, `viewedAt` INTEGER NOT NULL, PRIMARY KEY(`medicineId`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_references` (`id` TEXT NOT NULL, `categoryCode` TEXT NOT NULL, `sourceName` TEXT NOT NULL, `url` TEXT NOT NULL, `publicationDate` TEXT NOT NULL, `reviewedDate` TEXT NOT NULL, PRIMARY KEY(`id`))")
            db.execSQL("INSERT INTO medicine_favorites VALUES ('med_amoxicillin', 'Amoxicillin', 'ANTIBIOTICS', 1700000040000)")
            db.execSQL("INSERT INTO medicine_progress VALUES ('med_amoxicillin', 'Amoxicillin', 1, 2, 1700000041000)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_bookmarks_itemType` ON `bookmarks` (`itemType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_lesson_progress_completed` ON `lesson_progress` (`completed`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_search_index_itemType` ON `search_index` (`itemType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_case_quiz_attempts_caseId` ON `case_quiz_attempts` (`caseId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ecg_practice_attempts_rhythmId` ON `ecg_practice_attempts` (`rhythmId`)")
            db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_adv_medicines_genericName` ON `adv_medicines` (`genericName`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_adv_medicines_categoryCode` ON `adv_medicines` (`categoryCode`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_adv_medicines_atcCode` ON `adv_medicines` (`atcCode`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_adv_medicines_isHighAlert` ON `adv_medicines` (`isHighAlert`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_progress_completed` ON `medicine_progress` (`completed`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_quiz_attempts_medicineId` ON `medicine_quiz_attempts` (`medicineId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_quiz_attempts_categoryCode` ON `medicine_quiz_attempts` (`categoryCode`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_recent_views_viewedAt` ON `medicine_recent_views` (`viewedAt`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_references_categoryCode` ON `medicine_references` (`categoryCode`)")
            db.version = 5
        }

        val migrated = Room.databaseBuilder(context, MedicalDatabase::class.java, v5Name)
            .addMigrations(*MedicalDatabase.ALL_MIGRATIONS)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = migrated.medicalDao()
            assertEquals(6, migrated.openHelper.writableDatabase.version)
            assertEquals(2, dao.getAllBookmarks().size)
            assertEquals(1, dao.getAllMedicineFavorites().size)
            assertEquals("med_amoxicillin", dao.getAllMedicineFavorites().first().medicineId)
            assertEquals(1, dao.getAllMedicineProgress().size)

            dao.upsertNursingChecklistItem(com.example.data.db.NursingChecklistProgressEntity("sk_bp_manual", 0, true))
            dao.upsertNursingSkillProgress(com.example.data.db.NursingSkillProgressEntity("sk_bp_manual", "VITAL_SIGNS", "BP", "فشار", completed = true, favorited = true))
            dao.insertNursingExamAttempt(com.example.data.db.NursingExamAttemptEntity(examType = "SKILL_QUIZ", moduleCode = "VITAL_SIGNS", score = 3, total = 3))
            dao.insertNursingSimAttempt(com.example.data.db.NursingSimAttemptEntity(scenarioId = "sim_01", score = 1, total = 1, escalationCorrect = true))
            assertEquals(1, dao.getAllNursingChecklistProgress().size)
            assertEquals(1, dao.getAllNursingSkillProgress().size)
            assertEquals(1, dao.getAllNursingExamAttempts().size)
            assertEquals(1, dao.getAllNursingSimAttempts().size)
        } finally {
            migrated.close()
            context.deleteDatabase(v5Name)
        }
    }

    @Test
    fun `unreadable database is preserved without silent deletion`() {
        val dbFile = context.getDatabasePath(testDbName)
        dbFile.parentFile?.mkdirs()
        dbFile.writeText("NOT_A_REAL_SQLITE_DATABASE_HEADER_" + "X".repeat(200), Charsets.UTF_8)

        assertFalse(DatabaseSafetyManager.verifySqliteBackup(dbFile))
        DatabaseSafetyManager.ensurePreMigrationBackup(context, testDbName, MedicalDatabase.CURRENT_VERSION)

        assertTrue("Original damaged DB must NOT be silently deleted", dbFile.exists())
        assertTrue(
            DatabaseSafetyManager.lastHealthState is DatabaseSafetyManager.DatabaseHealthState.MigrationIssuePreserved
        )
        val preserved = DatabaseSafetyManager.listBackupFiles(context)
        assertTrue("Expected preserved copy in db_backups", preserved.any { it.name.startsWith("preserved_") })
    }
}
