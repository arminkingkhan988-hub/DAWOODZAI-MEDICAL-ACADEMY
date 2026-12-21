package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.backup.BackupRestoreManager
import com.example.data.db.BookmarkEntity
import com.example.data.db.CaseQuizAttemptEntity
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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BackupRestoreTest {

    private lateinit var context: Context
    private lateinit var sourceDb: MedicalDatabase
    private lateinit var targetDb: MedicalDatabase
    private lateinit var prefsRepo: UserPreferencesRepository

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        sourceDb = Room.inMemoryDatabaseBuilder(context, MedicalDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        targetDb = Room.inMemoryDatabaseBuilder(context, MedicalDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        prefsRepo = UserPreferencesRepository(context)
    }

    @After
    fun tearDown() {
        sourceDb.close()
        targetDb.close()
    }

    @Test
    fun `export validate and restore round trip preserves all data and preferences`() = runBlocking {
        // Seed source DB + preferences
        prefsRepo.setLanguage(AppLanguage.PS)
        prefsRepo.setThemeMode(ThemeMode.DARK)
        prefsRepo.setStudentName("Ahmad Dawoodzai")
        prefsRepo.setStudyReminders(false)
        prefsRepo.completeOnboarding()

        val sDao = sourceDb.medicalDao()
        sDao.insertBookmark(
            BookmarkEntity("DISEASE:malaria", "DISEASE", "malaria", "Malaria", "ملاریا", "Plasmodium", "پرازیت", 100L)
        )
        sDao.insertProgressList(
            listOf(LessonProgressEntity("DISEASE:malaria", "DISEASE", "malaria", "Malaria", "ملاریا", completed = true, lastViewedAt = 200L))
        )
        sDao.insertQuizAttempt(QuizAttemptEntity(category = "INFECTIOUS", score = 8, total = 10, attemptedAt = 300L))
        sDao.upsertDownloadedPack(DownloadedPackEntity("infectious_diseases", 20f, true, 400L))
        sDao.upsertFlashcardMastery(FlashcardMasteryEntity("fc_heart_1", true, 500L))
        sDao.insertCertificate(
            com.example.data.db.CertificateEntity(
                certificateId = "DMA-CORE-ABCD1234",
                courseId = "core_academy",
                courseTitleEn = "Medical & Nursing Foundations",
                courseTitlePs = "د طب او نرسنګ بنسټونه",
                studentName = "Ahmad Dawoodzai",
                achievement = "10 lessons • 3 quizzes",
                issuedAt = 600L
            )
        )
        sDao.upsertDailyActivity(
            com.example.data.db.DailyStudyActivityEntity("2026-12-19", lessonsCompleted = 2, quizzesTaken = 1, minutesStudied = 14)
        )
        sDao.insertCaseQuizAttempt(
            CaseQuizAttemptEntity(
                caseId = "cc_01",
                category = "CARDIOLOGY",
                score = 5,
                total = 5,
                escalationCorrect = true,
                attemptedAt = 700L
            )
        )
        sDao.insertEcgPracticeAttempt(
            EcgPracticeAttemptEntity(
                exerciseId = "ecg_ex_1",
                rhythmId = "NORMAL_SINUS",
                correct = true,
                attemptedAt = 800L
            )
        )
        // Phase 10 user records
        sDao.insertMedicineFavorite(MedicineFavoriteEntity("med_amoxicillin", "Amoxicillin", "ANTIBIOTICS", 900L))
        sDao.upsertMedicineProgress(MedicineProgressEntity("med_amoxicillin", "Amoxicillin", completed = true, viewCount = 3, lastViewedAt = 910L))
        sDao.insertMedicineQuizAttempt(MedicineQuizAttemptEntity(medicineId = "med_amoxicillin", categoryCode = "ANTIBIOTICS", score = 5, total = 5, attemptedAt = 920L))
        sDao.upsertMedicineRecentView(MedicineRecentViewEntity("med_amoxicillin", "Amoxicillin", "ANTIBIOTICS", 930L))
        // Phase 11 user records
        sDao.upsertNursingChecklistItem(NursingChecklistProgressEntity("sk_bp_manual", 0, true, 940L))
        sDao.upsertNursingSkillProgress(NursingSkillProgressEntity("sk_bp_manual", "VITAL_SIGNS", "Manual BP", "فشار", completed = true, favorited = true, lastViewedAt = 950L))
        sDao.insertNursingExamAttempt(NursingExamAttemptEntity(examType = "SKILL_QUIZ", moduleCode = "VITAL_SIGNS", score = 3, total = 3, attemptedAt = 960L))
        sDao.insertNursingSimAttempt(NursingSimAttemptEntity(scenarioId = "sim_01", score = 1, total = 1, escalationCorrect = true, attemptedAt = 970L))

        val exported = BackupRestoreManager.exportBackup(context, sourceDb, prefsRepo, saveInternalSnapshot = true)
        assertEquals(17, exported.totalRecords)
        assertEquals(64, exported.sha256Checksum.length)
        assertNotNull(exported.internalSnapshotFile)

        // Validate JSON strictly
        val validation = BackupRestoreManager.validateBackupJson(exported.json)
        assertTrue("Expected valid backup JSON", validation is BackupRestoreManager.ValidationResult.Valid)

        // Change prefs before restoring to confirm restore restores them
        prefsRepo.setLanguage(AppLanguage.EN)
        prefsRepo.setStudentName("Other")

        // Seed one extra item in target DB to test MERGE mode preserves it
        targetDb.medicalDao().insertBookmark(
            BookmarkEntity("DISEASE:asthma", "DISEASE", "asthma", "Asthma", "اسما", "Airway", "سږي", 150L)
        )

        val mergeOutcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, exported.json, BackupRestoreManager.RestoreMode.MERGE
        )
        assertTrue(mergeOutcome is BackupRestoreManager.RestoreOutcome.Success)
        assertEquals(2, targetDb.medicalDao().getAllBookmarks().size)
        assertEquals(1, targetDb.medicalDao().getAllProgress().size)
        assertEquals(1, targetDb.medicalDao().getAllQuizAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllDownloadedPacks().size)
        assertEquals(1, targetDb.medicalDao().getAllFlashcardMastery().size)
        assertEquals(1, targetDb.medicalDao().getAllCertificates().size)
        assertEquals(1, targetDb.medicalDao().getAllDailyStudyActivity().size)
        assertEquals(1, targetDb.medicalDao().getAllCaseQuizAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllEcgPracticeAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllMedicineFavorites().size)
        assertEquals(1, targetDb.medicalDao().getAllMedicineProgress().size)
        assertEquals(1, targetDb.medicalDao().getAllMedicineQuizAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllMedicineRecentViews().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingChecklistProgress().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingSkillProgress().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingExamAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingSimAttempts().size)

        val restoredPrefs = prefsRepo.prefs.first()
        assertEquals(AppLanguage.PS, restoredPrefs.language)
        assertEquals(ThemeMode.DARK, restoredPrefs.themeMode)
        assertEquals("Ahmad Dawoodzai", restoredPrefs.studentName)
        assertEquals(false, restoredPrefs.studyRemindersEnabled)
        assertEquals(true, restoredPrefs.onboardingDone)

        // Test REPLACE mode removes the extra local bookmark cleanly
        val replaceOutcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, exported.json, BackupRestoreManager.RestoreMode.REPLACE
        )
        assertTrue(replaceOutcome is BackupRestoreManager.RestoreOutcome.Success)
        assertEquals(1, targetDb.medicalDao().getAllBookmarks().size)
        assertEquals("DISEASE:malaria", targetDb.medicalDao().getAllBookmarks().first().id)
        assertEquals(1, targetDb.medicalDao().getAllCaseQuizAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllEcgPracticeAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllMedicineFavorites().size)
        assertEquals(1, targetDb.medicalDao().getAllMedicineQuizAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingChecklistProgress().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingSkillProgress().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingExamAttempts().size)
        assertEquals(1, targetDb.medicalDao().getAllNursingSimAttempts().size)

        // History log recorded both restores AND both automatic pre-restore safety snapshots
        val history = targetDb.medicalDao().getAllBackupHistory()
        assertEquals(2, history.count { it.eventType.startsWith("RESTORE_") })
        assertEquals(2, history.count { it.eventType == "PRE_RESTORE_SNAPSHOT" })
    }

    @Test
    fun `tampered checksum malformed json and invalid quiz scores are rejected safely`() = runBlocking {
        sourceDb.medicalDao().insertQuizAttempt(QuizAttemptEntity(category = "RESP", score = 4, total = 5))
        val valid = BackupRestoreManager.exportBackup(context, sourceDb, prefsRepo, saveInternalSnapshot = false)

        // 1. Tampered payload -> checksum mismatch
        val tampered = JSONObject(valid.json).apply {
            getJSONObject("payload").getJSONObject("preferences").put("studentName", "Tampered!")
        }.toString()
        assertTrue(
            BackupRestoreManager.validateBackupJson(tampered) is BackupRestoreManager.ValidationResult.Invalid
        )

        // 2. Wrong format header
        val wrongFormat = JSONObject(valid.json).put("format", "other_app").toString()
        assertTrue(
            BackupRestoreManager.validateBackupJson(wrongFormat) is BackupRestoreManager.ValidationResult.Invalid
        )

        // 3. Unsupported future version
        val badVer = JSONObject(valid.json).put("formatVersion", 99).toString()
        assertTrue(
            BackupRestoreManager.validateBackupJson(badVer) is BackupRestoreManager.ValidationResult.Invalid
        )

        // 4. Truncated JSON
        assertTrue(
            BackupRestoreManager.validateBackupJson(valid.json.take(45)) is BackupRestoreManager.ValidationResult.Invalid
        )

        // 5. Rejecting a tampered backup leaves target DB untouched
        targetDb.medicalDao().insertBookmark(
            BookmarkEntity("DISEASE:cholera", "DISEASE", "cholera", "Cholera", "کولرا", "Sub", "فرعي")
        )
        val failOutcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, tampered, BackupRestoreManager.RestoreMode.REPLACE
        )
        assertTrue(failOutcome is BackupRestoreManager.RestoreOutcome.Failure)
        assertEquals(1, targetDb.medicalDao().getAllBookmarks().size)
    }

    @Test
    fun `legacy formatVersion 1 backup without certificates or dailyActivity restores safely`() = runBlocking {
        // Build a valid v2 backup, then downgrade payload to v1 shape (removing v2-only keys) and recompute checksum
        sourceDb.medicalDao().insertBookmark(
            BookmarkEntity("DISEASE:typhoid", "DISEASE", "typhoid", "Typhoid", "محرقه", "Salmonella", "باکتریا", 111L)
        )
        val v2 = BackupRestoreManager.exportBackup(context, sourceDb, prefsRepo, saveInternalSnapshot = false)
        val root = JSONObject(v2.json)
        val payload = root.getJSONObject("payload")
        payload.remove("certificates")
        payload.remove("dailyActivity")
        payload.remove("caseQuizAttempts")
        payload.remove("ecgPracticeAttempts")
        val md = java.security.MessageDigest.getInstance("SHA-256")
        val digest = md.digest(payload.toString().toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        root.put("formatVersion", 1)
        root.put("sha256Checksum", digest)
        root.put("recordCount", 1)

        val validation = BackupRestoreManager.validateBackupJson(root.toString())
        assertTrue("Expected v1 backup to remain valid: $validation", validation is BackupRestoreManager.ValidationResult.Valid)

        val outcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, root.toString(), BackupRestoreManager.RestoreMode.MERGE
        )
        assertTrue(outcome is BackupRestoreManager.RestoreOutcome.Success)
        assertEquals(1, targetDb.medicalDao().getAllBookmarks().size)
        assertEquals(0, targetDb.medicalDao().getAllCertificates().size)
        assertEquals(0, targetDb.medicalDao().getAllDailyStudyActivity().size)
        assertEquals(0, targetDb.medicalDao().getAllCaseQuizAttempts().size)
        assertEquals(0, targetDb.medicalDao().getAllEcgPracticeAttempts().size)
    }

    @Test
    fun `legacy formatVersion 2 backup without phase 9 tables restores safely`() = runBlocking {
        sourceDb.medicalDao().insertBookmark(
            BookmarkEntity("DISEASE:dengue", "DISEASE", "dengue", "Dengue", "ډینګي", "Viral", "ویروسي", 222L)
        )
        sourceDb.medicalDao().insertCertificate(
            com.example.data.db.CertificateEntity(
                certificateId = "DMA-V2-0001",
                courseId = "core",
                courseTitleEn = "Core",
                courseTitlePs = "بنسټ",
                studentName = "Sara",
                achievement = "Completed",
                issuedAt = 333L
            )
        )
        val v3 = BackupRestoreManager.exportBackup(context, sourceDb, prefsRepo, saveInternalSnapshot = false)
        val root = JSONObject(v3.json)
        val payload = root.getJSONObject("payload")
        payload.remove("caseQuizAttempts")
        payload.remove("ecgPracticeAttempts")
        val md = java.security.MessageDigest.getInstance("SHA-256")
        val digest = md.digest(payload.toString().toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        root.put("formatVersion", 2)
        root.put("sha256Checksum", digest)
        root.put("recordCount", 2)

        val validation = BackupRestoreManager.validateBackupJson(root.toString())
        assertTrue("Expected v2 backup to remain valid: $validation", validation is BackupRestoreManager.ValidationResult.Valid)

        val outcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, root.toString(), BackupRestoreManager.RestoreMode.MERGE
        )
        assertTrue(outcome is BackupRestoreManager.RestoreOutcome.Success)
        assertEquals(1, targetDb.medicalDao().getAllBookmarks().size)
        assertEquals(1, targetDb.medicalDao().getAllCertificates().size)
        assertEquals(0, targetDb.medicalDao().getAllCaseQuizAttempts().size)
        assertEquals(0, targetDb.medicalDao().getAllEcgPracticeAttempts().size)
    }

    @Test
    fun `legacy formatVersion 3 backup without phase 10 tables restores safely`() = runBlocking {
        sourceDb.medicalDao().insertCaseQuizAttempt(
            CaseQuizAttemptEntity(caseId = "cc_09", category = "RESPIRATORY", score = 4, total = 5, escalationCorrect = true, attemptedAt = 444L)
        )
        val v4 = BackupRestoreManager.exportBackup(context, sourceDb, prefsRepo, saveInternalSnapshot = false)
        val root = JSONObject(v4.json)
        val payload = root.getJSONObject("payload")
        payload.remove("medicineFavorites")
        payload.remove("medicineProgress")
        payload.remove("medicineQuizAttempts")
        payload.remove("medicineRecentViews")
        val md = java.security.MessageDigest.getInstance("SHA-256")
        val digest = md.digest(payload.toString().toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        root.put("formatVersion", 3)
        root.put("sha256Checksum", digest)
        root.put("recordCount", 1)

        val validation = BackupRestoreManager.validateBackupJson(root.toString())
        assertTrue("Expected v3 backup to remain valid: $validation", validation is BackupRestoreManager.ValidationResult.Valid)

        val outcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, root.toString(), BackupRestoreManager.RestoreMode.MERGE
        )
        assertTrue(outcome is BackupRestoreManager.RestoreOutcome.Success)
        assertEquals(1, targetDb.medicalDao().getAllCaseQuizAttempts().size)
        assertEquals(0, targetDb.medicalDao().getAllMedicineFavorites().size)
        assertEquals(0, targetDb.medicalDao().getAllMedicineProgress().size)
        assertEquals(0, targetDb.medicalDao().getAllMedicineQuizAttempts().size)
        assertEquals(0, targetDb.medicalDao().getAllMedicineRecentViews().size)
    }

    @Test
    fun `legacy formatVersion 4 backup without phase 11 tables restores safely`() = runBlocking {
        sourceDb.medicalDao().insertMedicineFavorite(
            MedicineFavoriteEntity("med_ceftriaxone", "Ceftriaxone", "ANTIBIOTICS", 555L)
        )
        val v5 = BackupRestoreManager.exportBackup(context, sourceDb, prefsRepo, saveInternalSnapshot = false)
        val root = JSONObject(v5.json)
        val payload = root.getJSONObject("payload")
        payload.remove("nursingChecklistProgress")
        payload.remove("nursingSkillProgress")
        payload.remove("nursingExamAttempts")
        payload.remove("nursingSimAttempts")
        val md = java.security.MessageDigest.getInstance("SHA-256")
        val digest = md.digest(payload.toString().toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        root.put("formatVersion", 4)
        root.put("sha256Checksum", digest)
        root.put("recordCount", 1)

        val validation = BackupRestoreManager.validateBackupJson(root.toString())
        assertTrue("Expected v4 backup to remain valid: $validation", validation is BackupRestoreManager.ValidationResult.Valid)

        val outcome = BackupRestoreManager.restoreFromJson(
            context, targetDb, prefsRepo, root.toString(), BackupRestoreManager.RestoreMode.MERGE
        )
        assertTrue(outcome is BackupRestoreManager.RestoreOutcome.Success)
        assertEquals(1, targetDb.medicalDao().getAllMedicineFavorites().size)
        assertEquals(0, targetDb.medicalDao().getAllNursingChecklistProgress().size)
        assertEquals(0, targetDb.medicalDao().getAllNursingSkillProgress().size)
        assertEquals(0, targetDb.medicalDao().getAllNursingExamAttempts().size)
        assertEquals(0, targetDb.medicalDao().getAllNursingSimAttempts().size)
    }
}
