package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicalDao {
    // Bookmarks
    @Query("SELECT * FROM bookmarks ORDER BY savedAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks ORDER BY id ASC")
    suspend fun getAllBookmarks(): List<BookmarkEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmarks(bookmarks: List<BookmarkEntity>)

    @Query("DELETE FROM bookmarks WHERE id = :id")
    suspend fun deleteBookmark(id: String)

    @Query("DELETE FROM bookmarks")
    suspend fun clearBookmarks()

    // Progress & Recently Viewed
    @Query("SELECT * FROM lesson_progress ORDER BY lastViewedAt DESC")
    fun observeProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress ORDER BY id ASC")
    suspend fun getAllProgress(): List<LessonProgressEntity>

    @Query("SELECT * FROM lesson_progress WHERE id = :id LIMIT 1")
    suspend fun getProgressById(id: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: LessonProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgressList(entries: List<LessonProgressEntity>)

    @Query("DELETE FROM lesson_progress")
    suspend fun clearProgress()

    // Quiz Attempts
    @Query("SELECT * FROM quiz_attempts ORDER BY attemptedAt DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Query("SELECT * FROM quiz_attempts ORDER BY attemptedAt ASC, id ASC")
    suspend fun getAllQuizAttempts(): List<QuizAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempts(attempts: List<QuizAttemptEntity>)

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearQuizAttempts()

    // Downloaded Offline Packs
    @Query("SELECT * FROM downloaded_packs")
    fun observeDownloadedPacks(): Flow<List<DownloadedPackEntity>>

    @Query("SELECT * FROM downloaded_packs ORDER BY departmentId ASC")
    suspend fun getAllDownloadedPacks(): List<DownloadedPackEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDownloadedPack(pack: DownloadedPackEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownloadedPacks(packs: List<DownloadedPackEntity>)

    @Query("DELETE FROM downloaded_packs WHERE departmentId = :deptId")
    suspend fun deleteDownloadedPack(deptId: String)

    @Query("DELETE FROM downloaded_packs")
    suspend fun clearDownloadedPacks()

    // Search Index
    @Query("SELECT COUNT(*) FROM search_index")
    suspend fun getSearchIndexCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSearchEntries(entries: List<SearchIndexEntity>)

    @Query(
        """
        SELECT * FROM search_index 
        WHERE titleEn LIKE '%' || :q || '%' 
           OR titlePs LIKE '%' || :q || '%' 
           OR subtitleEn LIKE '%' || :q || '%' 
           OR subtitlePs LIKE '%' || :q || '%'
           OR keywords LIKE '%' || :q || '%'
        ORDER BY titleEn ASC
        LIMIT 80
        """
    )
    fun search(q: String): Flow<List<SearchIndexEntity>>

    @Query("SELECT * FROM search_index ORDER BY titleEn ASC LIMIT 60")
    fun getAllSearchEntries(): Flow<List<SearchIndexEntity>>

    // Flashcard Mastery
    @Query("SELECT * FROM flashcard_mastery")
    fun observeFlashcardMastery(): Flow<List<FlashcardMasteryEntity>>

    @Query("SELECT * FROM flashcard_mastery ORDER BY cardId ASC")
    suspend fun getAllFlashcardMastery(): List<FlashcardMasteryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcardMastery(entity: FlashcardMasteryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlashcardMasteryList(entries: List<FlashcardMasteryEntity>)

    @Query("DELETE FROM flashcard_mastery")
    suspend fun clearFlashcardMastery()

    // Backup & Migration Audit History (added in v2)
    @Query("SELECT * FROM backup_history ORDER BY createdAt DESC LIMIT 20")
    fun observeBackupHistory(): Flow<List<BackupHistoryEntity>>

    @Query("SELECT * FROM backup_history ORDER BY createdAt DESC")
    suspend fun getAllBackupHistory(): List<BackupHistoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBackupHistory(entry: BackupHistoryEntity)

    // Issued Educational Certificates (added in v3)
    @Query("SELECT * FROM issued_certificates ORDER BY issuedAt DESC")
    fun observeCertificates(): Flow<List<CertificateEntity>>

    @Query("SELECT * FROM issued_certificates ORDER BY certificateId ASC")
    suspend fun getAllCertificates(): List<CertificateEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCertificate(certificate: CertificateEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCertificates(certificates: List<CertificateEntity>)

    @Query("DELETE FROM issued_certificates")
    suspend fun clearCertificates()

    // Daily Study Activity for Goals & Streaks (added in v3)
    @Query("SELECT * FROM daily_study_activity ORDER BY dateIso DESC")
    fun observeDailyStudyActivity(): Flow<List<DailyStudyActivityEntity>>

    @Query("SELECT * FROM daily_study_activity ORDER BY dateIso ASC")
    suspend fun getAllDailyStudyActivity(): List<DailyStudyActivityEntity>

    @Query("SELECT * FROM daily_study_activity WHERE dateIso = :dateIso LIMIT 1")
    suspend fun getDailyActivityByDate(dateIso: String): DailyStudyActivityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyActivity(activity: DailyStudyActivityEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyActivities(activities: List<DailyStudyActivityEntity>)

    @Query("DELETE FROM daily_study_activity")
    suspend fun clearDailyStudyActivity()

    // Clinical Case Quiz Attempts (added in v4)
    @Query("SELECT * FROM case_quiz_attempts ORDER BY attemptedAt DESC")
    fun observeCaseQuizAttempts(): Flow<List<CaseQuizAttemptEntity>>

    @Query("SELECT * FROM case_quiz_attempts ORDER BY attemptedAt ASC, id ASC")
    suspend fun getAllCaseQuizAttempts(): List<CaseQuizAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCaseQuizAttempt(attempt: CaseQuizAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCaseQuizAttempts(attempts: List<CaseQuizAttemptEntity>)

    @Query("DELETE FROM case_quiz_attempts")
    suspend fun clearCaseQuizAttempts()

    // ECG Academy Practice Attempts (added in v4)
    @Query("SELECT * FROM ecg_practice_attempts ORDER BY attemptedAt DESC")
    fun observeEcgPracticeAttempts(): Flow<List<EcgPracticeAttemptEntity>>

    @Query("SELECT * FROM ecg_practice_attempts ORDER BY attemptedAt ASC, id ASC")
    suspend fun getAllEcgPracticeAttempts(): List<EcgPracticeAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEcgPracticeAttempt(attempt: EcgPracticeAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEcgPracticeAttempts(attempts: List<EcgPracticeAttemptEntity>)

    @Query("DELETE FROM ecg_practice_attempts")
    suspend fun clearEcgPracticeAttempts()

    // ─────────────────── PHASE 10: ADVANCED PHARMACOLOGY ACADEMY (v5) ───────────────────

    @Query("SELECT COUNT(*) FROM adv_medicines")
    suspend fun getAdvMedicineCount(): Int

    @Query("SELECT COUNT(*) FROM medicine_categories")
    suspend fun getMedicineCategoryCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineCategories(categories: List<MedicineCategoryEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAdvMedicines(medicines: List<MedicineEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineReferences(refs: List<MedicineReferenceEntity>)

    @Query("SELECT * FROM medicine_categories ORDER BY number ASC")
    fun observeMedicineCategories(): Flow<List<MedicineCategoryEntity>>

    @Query("SELECT * FROM medicine_references WHERE categoryCode = :categoryCode LIMIT 5")
    suspend fun getReferencesForCategory(categoryCode: String): List<MedicineReferenceEntity>

    @Query("SELECT * FROM adv_medicines WHERE id = :id LIMIT 1")
    suspend fun getAdvMedicineById(id: String): MedicineEntity?

    @Query(
        """
        SELECT * FROM adv_medicines
        WHERE (:category = 'ALL' OR categoryCode = :category)
          AND (:letter = '' OR UPPER(SUBSTR(genericName, 1, 1)) = :letter)
          AND (:q = '' OR genericName LIKE '%' || :q || '%'
                       OR brandNames LIKE '%' || :q || '%'
                       OR namePs LIKE '%' || :q || '%'
                       OR drugClass LIKE '%' || :q || '%'
                       OR indicationsEn LIKE '%' || :q || '%'
                       OR indicationsPs LIKE '%' || :q || '%'
                       OR atcCode LIKE '%' || :q || '%'
                       OR searchKeywords LIKE '%' || :q || '%')
        ORDER BY isCoreDetailed DESC, genericName ASC
        LIMIT :limit OFFSET :offset
        """
    )
    suspend fun queryAdvMedicines(
        category: String = "ALL",
        letter: String = "",
        q: String = "",
        limit: Int = 80,
        offset: Int = 0
    ): List<MedicineEntity>

    @Query(
        """
        SELECT COUNT(*) FROM adv_medicines
        WHERE (:category = 'ALL' OR categoryCode = :category)
          AND (:letter = '' OR UPPER(SUBSTR(genericName, 1, 1)) = :letter)
          AND (:q = '' OR genericName LIKE '%' || :q || '%'
                       OR brandNames LIKE '%' || :q || '%'
                       OR namePs LIKE '%' || :q || '%'
                       OR drugClass LIKE '%' || :q || '%'
                       OR indicationsEn LIKE '%' || :q || '%'
                       OR indicationsPs LIKE '%' || :q || '%'
                       OR atcCode LIKE '%' || :q || '%'
                       OR searchKeywords LIKE '%' || :q || '%')
        """
    )
    suspend fun countAdvMedicinesFiltered(category: String = "ALL", letter: String = "", q: String = ""): Int

    @Query("SELECT * FROM adv_medicines ORDER BY genericName ASC")
    suspend fun getAllAdvMedicines(): List<MedicineEntity>

    @Query("SELECT categoryCode, COUNT(*) AS cnt FROM adv_medicines GROUP BY categoryCode")
    suspend fun getMedicineCountsByCategory(): List<CategoryMedicineCount>

    // Favorites
    @Query("SELECT * FROM medicine_favorites ORDER BY savedAt DESC")
    fun observeMedicineFavorites(): Flow<List<MedicineFavoriteEntity>>

    @Query("SELECT * FROM medicine_favorites ORDER BY medicineId ASC")
    suspend fun getAllMedicineFavorites(): List<MedicineFavoriteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineFavorite(fav: MedicineFavoriteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineFavorites(favs: List<MedicineFavoriteEntity>)

    @Query("DELETE FROM medicine_favorites WHERE medicineId = :medicineId")
    suspend fun deleteMedicineFavorite(medicineId: String)

    @Query("DELETE FROM medicine_favorites")
    suspend fun clearMedicineFavorites()

    // Progress
    @Query("SELECT * FROM medicine_progress ORDER BY lastViewedAt DESC")
    fun observeMedicineProgress(): Flow<List<MedicineProgressEntity>>

    @Query("SELECT * FROM medicine_progress ORDER BY medicineId ASC")
    suspend fun getAllMedicineProgress(): List<MedicineProgressEntity>

    @Query("SELECT * FROM medicine_progress WHERE medicineId = :medicineId LIMIT 1")
    suspend fun getMedicineProgressById(medicineId: String): MedicineProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMedicineProgress(progress: MedicineProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineProgressList(list: List<MedicineProgressEntity>)

    @Query("DELETE FROM medicine_progress")
    suspend fun clearMedicineProgress()

    // Quiz Attempts
    @Query("SELECT * FROM medicine_quiz_attempts ORDER BY attemptedAt DESC")
    fun observeMedicineQuizAttempts(): Flow<List<MedicineQuizAttemptEntity>>

    @Query("SELECT * FROM medicine_quiz_attempts ORDER BY attemptedAt ASC, id ASC")
    suspend fun getAllMedicineQuizAttempts(): List<MedicineQuizAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineQuizAttempt(attempt: MedicineQuizAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineQuizAttempts(attempts: List<MedicineQuizAttemptEntity>)

    @Query("DELETE FROM medicine_quiz_attempts")
    suspend fun clearMedicineQuizAttempts()

    // Recent Views
    @Query("SELECT * FROM medicine_recent_views ORDER BY viewedAt DESC LIMIT 25")
    fun observeMedicineRecentViews(): Flow<List<MedicineRecentViewEntity>>

    @Query("SELECT * FROM medicine_recent_views ORDER BY viewedAt DESC")
    suspend fun getAllMedicineRecentViews(): List<MedicineRecentViewEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMedicineRecentView(view: MedicineRecentViewEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicineRecentViews(views: List<MedicineRecentViewEntity>)

    @Query("DELETE FROM medicine_recent_views")
    suspend fun clearMedicineRecentViews()

    // ─────────── PHASE 11: ADVANCED PRACTICAL NURSING ACADEMY (v6) ───────────

    // Checklist Progress
    @Query("SELECT * FROM nursing_checklist_progress")
    fun observeNursingChecklistProgress(): Flow<List<NursingChecklistProgressEntity>>

    @Query("SELECT * FROM nursing_checklist_progress ORDER BY skillId ASC, stepIndex ASC")
    suspend fun getAllNursingChecklistProgress(): List<NursingChecklistProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNursingChecklistItem(item: NursingChecklistProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNursingChecklistItems(items: List<NursingChecklistProgressEntity>)

    @Query("DELETE FROM nursing_checklist_progress")
    suspend fun clearNursingChecklistProgress()

    // Skill Progress & Favorites
    @Query("SELECT * FROM nursing_skill_progress ORDER BY lastViewedAt DESC")
    fun observeNursingSkillProgress(): Flow<List<NursingSkillProgressEntity>>

    @Query("SELECT * FROM nursing_skill_progress ORDER BY skillId ASC")
    suspend fun getAllNursingSkillProgress(): List<NursingSkillProgressEntity>

    @Query("SELECT * FROM nursing_skill_progress WHERE skillId = :skillId LIMIT 1")
    suspend fun getNursingSkillProgressById(skillId: String): NursingSkillProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNursingSkillProgress(progress: NursingSkillProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNursingSkillProgressList(list: List<NursingSkillProgressEntity>)

    @Query("DELETE FROM nursing_skill_progress")
    suspend fun clearNursingSkillProgress()

    // Practical Exam & Quiz Attempts
    @Query("SELECT * FROM nursing_exam_attempts ORDER BY attemptedAt DESC")
    fun observeNursingExamAttempts(): Flow<List<NursingExamAttemptEntity>>

    @Query("SELECT * FROM nursing_exam_attempts ORDER BY attemptedAt ASC, id ASC")
    suspend fun getAllNursingExamAttempts(): List<NursingExamAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNursingExamAttempt(attempt: NursingExamAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNursingExamAttempts(attempts: List<NursingExamAttemptEntity>)

    @Query("DELETE FROM nursing_exam_attempts")
    suspend fun clearNursingExamAttempts()

    // Clinical Simulation Attempts
    @Query("SELECT * FROM nursing_sim_attempts ORDER BY attemptedAt DESC")
    fun observeNursingSimAttempts(): Flow<List<NursingSimAttemptEntity>>

    @Query("SELECT * FROM nursing_sim_attempts ORDER BY attemptedAt ASC, id ASC")
    suspend fun getAllNursingSimAttempts(): List<NursingSimAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNursingSimAttempt(attempt: NursingSimAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNursingSimAttempts(attempts: List<NursingSimAttemptEntity>)

    @Query("DELETE FROM nursing_sim_attempts")
    suspend fun clearNursingSimAttempts()
}

data class CategoryMedicineCount(
    val categoryCode: String,
    val cnt: Int
)
