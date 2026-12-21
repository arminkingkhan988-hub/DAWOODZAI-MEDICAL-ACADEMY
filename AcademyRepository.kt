package com.example.data.repo

import com.example.data.content.AdvancedAnatomyData
import com.example.data.content.AnatomyData
import com.example.data.content.ClinicalCasesData
import com.example.data.content.CurriculumData
import com.example.data.content.DiseaseData
import com.example.data.content.EcgAcademyData
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.content.ExamQuestionBank
import com.example.data.content.PharmacologyCatalogLoader
import com.example.data.db.BookmarkEntity
import com.example.data.db.CaseQuizAttemptEntity
import com.example.data.db.CategoryMedicineCount
import com.example.data.db.CertificateEntity
import com.example.data.db.DailyStudyActivityEntity
import com.example.data.db.DownloadedPackEntity
import com.example.data.db.EcgPracticeAttemptEntity
import com.example.data.db.FlashcardMasteryEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.MedicalDao
import com.example.data.db.MedicineCategoryEntity
import com.example.data.db.MedicineEntity
import com.example.data.db.MedicineFavoriteEntity
import com.example.data.db.MedicineProgressEntity
import com.example.data.db.MedicineQuizAttemptEntity
import com.example.data.db.MedicineRecentViewEntity
import com.example.data.db.MedicineReferenceEntity
import com.example.data.db.NursingChecklistProgressEntity
import com.example.data.db.NursingExamAttemptEntity
import com.example.data.db.NursingSimAttemptEntity
import com.example.data.db.NursingSkillProgressEntity
import com.example.data.db.QuizAttemptEntity
import com.example.data.db.SearchIndexEntity
import com.example.data.backup.CertificatePdfExporter
import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class AcademyRepository(private val dao: MedicalDao) {
    val bookmarks: Flow<List<BookmarkEntity>> = dao.observeBookmarks()
    val progress: Flow<List<LessonProgressEntity>> = dao.observeProgress()
    val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
    val downloadedPacks: Flow<List<DownloadedPackEntity>> = dao.observeDownloadedPacks()
    val flashcardMastery: Flow<List<FlashcardMasteryEntity>> = dao.observeFlashcardMastery()
    val backupHistory = dao.observeBackupHistory()
    val certificates: Flow<List<CertificateEntity>> = dao.observeCertificates()
    val dailyStudyActivity: Flow<List<DailyStudyActivityEntity>> = dao.observeDailyStudyActivity()
    val caseQuizAttempts: Flow<List<CaseQuizAttemptEntity>> = dao.observeCaseQuizAttempts()
    val ecgPracticeAttempts: Flow<List<EcgPracticeAttemptEntity>> = dao.observeEcgPracticeAttempts()

    // Phase 10: Advanced Pharmacology Academy flows
    val medicineCategories: Flow<List<MedicineCategoryEntity>> = dao.observeMedicineCategories()
    val medicineFavorites: Flow<List<MedicineFavoriteEntity>> = dao.observeMedicineFavorites()
    val medicineProgress: Flow<List<MedicineProgressEntity>> = dao.observeMedicineProgress()
    val medicineQuizAttempts: Flow<List<MedicineQuizAttemptEntity>> = dao.observeMedicineQuizAttempts()
    val medicineRecentViews: Flow<List<MedicineRecentViewEntity>> = dao.observeMedicineRecentViews()

    // Phase 11: Advanced Practical Nursing & Clinical Skills Academy flows
    val nursingChecklistProgress: Flow<List<NursingChecklistProgressEntity>> = dao.observeNursingChecklistProgress()
    val nursingSkillProgress: Flow<List<NursingSkillProgressEntity>> = dao.observeNursingSkillProgress()
    val nursingExamAttempts: Flow<List<NursingExamAttemptEntity>> = dao.observeNursingExamAttempts()
    val nursingSimAttempts: Flow<List<NursingSimAttemptEntity>> = dao.observeNursingSimAttempts()

    fun expectedSearchIndexCount(): Int =
        CurriculumData.allDepartments.size +
            AnatomyData.allOrgans.size +
            DiseaseData.allDiseases.size +
            MicrobiologyData.allMicrobes.size +
            PharmacologyData.allDrugs.size +
            NursingLabEquipmentData.allNursingSkills.size +
            NursingLabEquipmentData.allLabTests.size +
            NursingLabEquipmentData.equipment.size +
            NursingLabEquipmentData.imaging.size +
            NursingLabEquipmentData.dictionary.size +
            AdvancedAnatomyData.allLessons.size +
            EcgAcademyData.rhythms.size +
            ClinicalCasesData.allCases.size

    suspend fun ensureSearchIndexSeeded() = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
        val expectedCount = expectedSearchIndexCount()
        if (dao.getSearchIndexCount() != expectedCount) {
            val index = buildList(expectedCount) {
                CurriculumData.allDepartments.forEach { d ->
                    add(
                        SearchIndexEntity(
                            id = "DEPARTMENT:${d.id}", itemType = "DEPARTMENT", itemId = d.id,
                            titleEn = d.title.en, titlePs = d.title.ps,
                            subtitleEn = d.scientificTerm, subtitlePs = d.cluster.label.ps,
                            keywords = (d.keyTerms + listOf(d.intro.en, d.intro.ps)).joinToString(" ")
                        )
                    )
                }
                AnatomyData.allOrgans.forEach { o ->
                    add(
                        SearchIndexEntity(
                            id = "ANATOMY:${o.id}", itemType = "ANATOMY", itemId = o.id,
                            titleEn = o.name.en, titlePs = o.name.ps,
                            subtitleEn = o.scientificTerm, subtitlePs = o.commonDiseases.ps,
                            keywords = "${o.location.en} ${o.functions.en} ${o.commonDiseases.en}"
                        )
                    )
                }
                DiseaseData.allDiseases.forEach { dis ->
                    add(
                        SearchIndexEntity(
                            id = "DISEASE:${dis.id}", itemType = "DISEASE", itemId = dis.id,
                            titleEn = dis.name.en, titlePs = dis.name.ps,
                            subtitleEn = dis.scientificTerm, subtitlePs = dis.category.label.ps,
                            keywords = "${dis.symptoms.en} ${dis.causativeAgent.en} ${dis.definition.en} ${dis.category.label.en}"
                        )
                    )
                }
                MicrobiologyData.allMicrobes.forEach { m ->
                    add(
                        SearchIndexEntity(
                            id = "MICROBE:${m.id}", itemType = "MICROBE", itemId = m.id,
                            titleEn = m.scientificName, titlePs = m.commonName.ps,
                            subtitleEn = m.commonName.en, subtitlePs = m.group.label.ps,
                            keywords = "${m.diseasesCaused.en} ${m.shape.en} ${m.classification.en}"
                        )
                    )
                }
                PharmacologyData.allDrugs.forEach { dr ->
                    add(
                        SearchIndexEntity(
                            id = "DRUG:${dr.id}", itemType = "DRUG", itemId = dr.id,
                            titleEn = dr.genericName, titlePs = "${dr.genericName} (${dr.drugClass.ps})",
                            subtitleEn = "${dr.drugClass.en} • ${dr.brandNames}", subtitlePs = dr.indications.ps,
                            keywords = "${dr.brandNames} ${dr.indications.en} ${dr.category.label.en}"
                        )
                    )
                }
                NursingLabEquipmentData.allNursingSkills.forEach { s ->
                    add(
                        SearchIndexEntity(
                            id = "NURSING:${s.id}", itemType = "NURSING", itemId = s.id,
                            titleEn = s.name.en, titlePs = s.name.ps,
                            subtitleEn = if (s.requiresSupervision) "Nursing Skill • Supervised" else "Nursing Skill",
                            subtitlePs = if (s.requiresSupervision) "نرسنګ مهارت • تر څارنې لاندې" else "نرسنګ مهارت",
                            keywords = "${s.purpose.en} ${s.equipment.en}"
                        )
                    )
                }
                NursingLabEquipmentData.allLabTests.forEach { t ->
                    add(
                        SearchIndexEntity(
                            id = "LAB:${t.id}", itemType = "LAB", itemId = t.id,
                            titleEn = t.name.en, titlePs = t.name.ps,
                            subtitleEn = t.scientificTerm, subtitlePs = t.group.label.ps,
                            keywords = "${t.purpose.en} ${t.referenceRange} ${t.interpretation.en}"
                        )
                    )
                }
                NursingLabEquipmentData.equipment.forEach { e ->
                    add(
                        SearchIndexEntity(
                            id = "EQUIPMENT:${e.id}", itemType = "EQUIPMENT", itemId = e.id,
                            titleEn = e.name.en, titlePs = e.name.ps,
                            subtitleEn = e.scientificTerm, subtitlePs = e.purpose.ps,
                            keywords = "${e.purpose.en} ${e.parts.en}"
                        )
                    )
                }
                NursingLabEquipmentData.imaging.forEach { i ->
                    add(
                        SearchIndexEntity(
                            id = "IMAGING:${i.id}", itemType = "IMAGING", itemId = i.id,
                            titleEn = i.name.en, titlePs = i.name.ps,
                            subtitleEn = i.scientificTerm, subtitlePs = i.uses.ps,
                            keywords = "${i.uses.en} ${i.principle.en}"
                        )
                    )
                }
                NursingLabEquipmentData.dictionary.forEach { dict ->
                    add(
                        SearchIndexEntity(
                            id = "DICTIONARY:${dict.id}", itemType = "DICTIONARY", itemId = dict.id,
                            titleEn = dict.termEn, titlePs = dict.termPs,
                            subtitleEn = dict.category.en, subtitlePs = dict.category.ps,
                            keywords = "${dict.definition.en} ${dict.definition.ps} ${dict.relatedTerms}"
                        )
                    )
                }
                AdvancedAnatomyData.allLessons.forEach { lesson ->
                    add(
                        SearchIndexEntity(
                            id = "ADV_ANATOMY:${lesson.id}", itemType = "ADV_ANATOMY", itemId = lesson.id,
                            titleEn = "${lesson.systemName.en} (Advanced)", titlePs = "${lesson.systemName.ps} (پرمختللی)",
                            subtitleEn = lesson.structuresCovered.en, subtitlePs = lesson.structuresCovered.ps,
                            keywords = "${lesson.englishTerminology.joinToString(" ")} ${lesson.commonDiseases.en} ${lesson.pashtoExplanation}"
                        )
                    )
                }
                EcgAcademyData.rhythms.forEach { r ->
                    add(
                        SearchIndexEntity(
                            id = "ECG_RHYTHM:${r.id.name}", itemType = "ECG_RHYTHM", itemId = r.id.name,
                            titleEn = r.title.en, titlePs = r.title.ps,
                            subtitleEn = "ECG Rhythm · ${r.rateRange}", subtitlePs = "ECG ریتم · ${r.urgency.ps}",
                            keywords = "${r.characteristics.en} ${r.clinicalSignificance.en} ${r.characteristics.ps}"
                        )
                    )
                }
                ClinicalCasesData.allCases.forEach { c ->
                    add(
                        SearchIndexEntity(
                            id = "CLINICAL_CASE:${c.id}", itemType = "CLINICAL_CASE", itemId = c.id,
                            titleEn = "Case #${c.caseNumber}: ${c.title.en}", titlePs = "قضیه #${c.caseNumber}: ${c.title.ps}",
                            subtitleEn = c.category.label.en, subtitlePs = c.category.label.ps,
                            keywords = "${c.presentingComplaint.en} ${c.educationalDiagnosis.en} ${c.educationalDiagnosis.ps}"
                        )
                    )
                }
            }
            dao.insertSearchEntries(index)
        }
        // Core offline starter packs always marked bundled on first run without overwriting existing dates
        val existingPacks = dao.getAllDownloadedPacks().map { it.departmentId }.toSet()
        listOf("human_anatomy", "infectious_diseases", "nursing_fundamentals", "pharmacology", "laboratory_medicine").forEach { deptId ->
            if (deptId !in existingPacks) {
                val size = CurriculumData.allDepartments.find { it.id == deptId }?.packSizeMb ?: 20f
                dao.upsertDownloadedPack(DownloadedPackEntity(deptId, size, isDownloaded = true))
            }
        }
    }

    fun search(query: String): Flow<List<SearchIndexEntity>> {
        val trimmed = query.trim()
        return if (trimmed.isEmpty()) dao.getAllSearchEntries() else dao.search(trimmed)
    }

    suspend fun toggleBookmark(
        itemType: String, itemId: String,
        titleEn: String, titlePs: String,
        subtitleEn: String, subtitlePs: String,
        isCurrentlyBookmarked: Boolean
    ) {
        val id = "$itemType:$itemId"
        if (isCurrentlyBookmarked) {
            dao.deleteBookmark(id)
        } else {
            dao.insertBookmark(BookmarkEntity(id, itemType, itemId, titleEn, titlePs, subtitleEn, subtitlePs))
        }
    }

    suspend fun markViewed(itemType: String, itemId: String, titleEn: String, titlePs: String) {
        val id = "$itemType:$itemId"
        val existing = dao.getProgressById(id)
        dao.upsertProgress(
            LessonProgressEntity(
                id = id, itemType = itemType, itemId = itemId,
                titleEn = titleEn, titlePs = titlePs,
                completed = existing?.completed ?: false,
                lastViewedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleCompleted(itemType: String, itemId: String, titleEn: String, titlePs: String, completed: Boolean) {
        val id = "$itemType:$itemId"
        val prev = dao.getProgressById(id)
        dao.upsertProgress(
            LessonProgressEntity(
                id = id, itemType = itemType, itemId = itemId,
                titleEn = titleEn, titlePs = titlePs,
                completed = completed,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        if (completed && prev?.completed != true) {
            recordDailyStudy(lessonDelta = 1, quizDelta = 0, minutesDelta = 5)
        }
    }

    suspend fun saveQuizAttempt(category: String, score: Int, total: Int) {
        dao.insertQuizAttempt(QuizAttemptEntity(category = category, score = score, total = total))
        recordDailyStudy(lessonDelta = 0, quizDelta = 1, minutesDelta = 4)
    }

    suspend fun saveCaseQuizAttempt(
        caseId: String,
        category: String,
        score: Int,
        total: Int,
        escalationCorrect: Boolean
    ) {
        dao.insertCaseQuizAttempt(
            CaseQuizAttemptEntity(
                caseId = caseId,
                category = category,
                score = score,
                total = total,
                escalationCorrect = escalationCorrect
            )
        )
        recordDailyStudy(lessonDelta = 0, quizDelta = 1, minutesDelta = 6)
    }

    suspend fun saveEcgPracticeAttempt(exerciseId: String, rhythmId: String, correct: Boolean) {
        dao.insertEcgPracticeAttempt(
            EcgPracticeAttemptEntity(
                exerciseId = exerciseId,
                rhythmId = rhythmId,
                correct = correct
            )
        )
        recordDailyStudy(lessonDelta = 0, quizDelta = 1, minutesDelta = 2)
    }

    suspend fun recordDailyStudy(
        lessonDelta: Int = 0,
        quizDelta: Int = 0,
        minutesDelta: Int = 0,
        dateIso: String = ExamQuestionBank.todayIso()
    ) {
        val existing = dao.getDailyActivityByDate(dateIso)
        dao.upsertDailyActivity(
            DailyStudyActivityEntity(
                dateIso = dateIso,
                lessonsCompleted = (existing?.lessonsCompleted ?: 0) + lessonDelta,
                quizzesTaken = (existing?.quizzesTaken ?: 0) + quizDelta,
                minutesStudied = (existing?.minutesStudied ?: 0) + minutesDelta
            )
        )
    }

    suspend fun issueCertificate(
        courseId: String,
        courseTitleEn: String,
        courseTitlePs: String,
        studentName: String,
        achievement: String
    ): CertificateEntity {
        val entity = CertificateEntity(
            certificateId = CertificatePdfExporter.generateCertificateId(courseId),
            courseId = courseId,
            courseTitleEn = courseTitleEn,
            courseTitlePs = courseTitlePs,
            studentName = studentName.trim().ifBlank { "Dawoodzai Academy Learner" },
            achievement = achievement,
            issuedAt = System.currentTimeMillis()
        )
        dao.insertCertificate(entity)
        return entity
    }

    suspend fun togglePackDownload(deptId: String, sizeMb: Float, currentlyDownloaded: Boolean) {
        if (currentlyDownloaded) {
            dao.deleteDownloadedPack(deptId)
        } else {
            dao.upsertDownloadedPack(DownloadedPackEntity(deptId, sizeMb, isDownloaded = true))
        }
    }

    suspend fun setFlashcardMastered(cardId: String, mastered: Boolean) {
        dao.upsertFlashcardMastery(FlashcardMasteryEntity(cardId, mastered))
    }

    suspend fun resetProgress() {
        dao.clearProgress()
    }

    // ─────────────────── PHASE 10: ADVANCED PHARMACOLOGY ACADEMY ───────────────────

    suspend fun ensurePharmacologyCatalogSeeded(context: Context): Int = withContext(Dispatchers.IO) {
        val categories = PharmacologyCatalogLoader.buildCategories()
        if (dao.getMedicineCategoryCount() != categories.size) {
            dao.insertMedicineCategories(categories)
        }
        val currentCount = dao.getAdvMedicineCount()
        if (currentCount < 1000) {
            val medicines = PharmacologyCatalogLoader.loadMedicinesFromAssets(context)
            // Chunk inserts to stay light on 4GB RAM Android phones
            medicines.chunked(250).forEach { batch ->
                dao.insertAdvMedicines(batch)
            }
            val refs = PharmacologyCatalogLoader.buildAuthoritativeReferences()
            dao.insertMedicineReferences(refs)
            return@withContext medicines.size
        }
        return@withContext currentCount
    }

    suspend fun queryMedicines(
        category: String = "ALL",
        letter: String = "",
        query: String = "",
        limit: Int = 80,
        offset: Int = 0
    ): List<MedicineEntity> = withContext(Dispatchers.IO) {
        dao.queryAdvMedicines(
            category = category,
            letter = letter.uppercase(),
            q = query.trim(),
            limit = limit,
            offset = offset
        )
    }

    suspend fun countMedicinesFiltered(
        category: String = "ALL",
        letter: String = "",
        query: String = ""
    ): Int = withContext(Dispatchers.IO) {
        dao.countAdvMedicinesFiltered(category = category, letter = letter.uppercase(), q = query.trim())
    }

    suspend fun getMedicineById(id: String): MedicineEntity? = withContext(Dispatchers.IO) {
        dao.getAdvMedicineById(id)
    }

    suspend fun getMedicineCountsByCategory(): Map<String, Int> = withContext(Dispatchers.IO) {
        dao.getMedicineCountsByCategory().associate { it.categoryCode to it.cnt }
    }

    suspend fun getReferencesForCategory(categoryCode: String): List<MedicineReferenceEntity> =
        withContext(Dispatchers.IO) { dao.getReferencesForCategory(categoryCode) }

    suspend fun toggleMedicineFavorite(med: MedicineEntity, isCurrentlyFav: Boolean) = withContext(Dispatchers.IO) {
        if (isCurrentlyFav) {
            dao.deleteMedicineFavorite(med.id)
        } else {
            dao.insertMedicineFavorite(
                MedicineFavoriteEntity(
                    medicineId = med.id,
                    genericName = med.genericName,
                    categoryCode = med.categoryCode
                )
            )
        }
    }

    suspend fun markMedicineViewed(med: MedicineEntity) = withContext(Dispatchers.IO) {
        val now = System.currentTimeMillis()
        val prev = dao.getMedicineProgressById(med.id)
        dao.upsertMedicineProgress(
            MedicineProgressEntity(
                medicineId = med.id,
                genericName = med.genericName,
                completed = prev?.completed ?: false,
                viewCount = (prev?.viewCount ?: 0) + 1,
                lastViewedAt = now
            )
        )
        dao.upsertMedicineRecentView(
            MedicineRecentViewEntity(
                medicineId = med.id,
                genericName = med.genericName,
                categoryCode = med.categoryCode,
                viewedAt = now
            )
        )
    }

    suspend fun toggleMedicineCompleted(med: MedicineEntity, completed: Boolean) = withContext(Dispatchers.IO) {
        val prev = dao.getMedicineProgressById(med.id)
        dao.upsertMedicineProgress(
            MedicineProgressEntity(
                medicineId = med.id,
                genericName = med.genericName,
                completed = completed,
                viewCount = prev?.viewCount ?: 1,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        if (completed && prev?.completed != true) {
            recordDailyStudy(lessonDelta = 1, quizDelta = 0, minutesDelta = 5)
        }
    }

    suspend fun saveMedicineQuizAttempt(
        medicineId: String,
        categoryCode: String,
        score: Int,
        total: Int
    ) = withContext(Dispatchers.IO) {
        dao.insertMedicineQuizAttempt(
            MedicineQuizAttemptEntity(
                medicineId = medicineId,
                categoryCode = categoryCode,
                score = score,
                total = total
            )
        )
        recordDailyStudy(lessonDelta = 0, quizDelta = 1, minutesDelta = 3)
    }

    // ─────────────── PHASE 11: PRACTICAL NURSING & CLINICAL SKILLS ACADEMY ───────────────

    suspend fun setChecklistStep(skillId: String, stepIndex: Int, completed: Boolean) = withContext(Dispatchers.IO) {
        dao.upsertNursingChecklistItem(
            NursingChecklistProgressEntity(
                skillId = skillId,
                stepIndex = stepIndex,
                completed = completed,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun markNursingSkillViewed(
        skillId: String,
        moduleCode: String,
        titleEn: String,
        titlePs: String
    ) = withContext(Dispatchers.IO) {
        val prev = dao.getNursingSkillProgressById(skillId)
        dao.upsertNursingSkillProgress(
            NursingSkillProgressEntity(
                skillId = skillId,
                moduleCode = moduleCode,
                titleEn = titleEn,
                titlePs = titlePs,
                completed = prev?.completed ?: false,
                favorited = prev?.favorited ?: false,
                lastViewedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleNursingSkillCompleted(
        skillId: String,
        moduleCode: String,
        titleEn: String,
        titlePs: String
    ) = withContext(Dispatchers.IO) {
        val prev = dao.getNursingSkillProgressById(skillId)
        val nextDone = !(prev?.completed ?: false)
        dao.upsertNursingSkillProgress(
            NursingSkillProgressEntity(
                skillId = skillId,
                moduleCode = moduleCode,
                titleEn = titleEn,
                titlePs = titlePs,
                completed = nextDone,
                favorited = prev?.favorited ?: false,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        if (nextDone) {
            recordDailyStudy(lessonDelta = 1, quizDelta = 0, minutesDelta = 6)
        }
    }

    suspend fun toggleNursingSkillFavorite(
        skillId: String,
        moduleCode: String,
        titleEn: String,
        titlePs: String
    ) = withContext(Dispatchers.IO) {
        val prev = dao.getNursingSkillProgressById(skillId)
        val nextFav = !(prev?.favorited ?: false)
        dao.upsertNursingSkillProgress(
            NursingSkillProgressEntity(
                skillId = skillId,
                moduleCode = moduleCode,
                titleEn = titleEn,
                titlePs = titlePs,
                completed = prev?.completed ?: false,
                favorited = nextFav,
                lastViewedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun saveNursingExamAttempt(
        examType: String,
        moduleCode: String,
        score: Int,
        total: Int
    ) = withContext(Dispatchers.IO) {
        dao.insertNursingExamAttempt(
            NursingExamAttemptEntity(
                examType = examType,
                moduleCode = moduleCode,
                score = score,
                total = total
            )
        )
        recordDailyStudy(lessonDelta = 0, quizDelta = 1, minutesDelta = 5)
    }

    suspend fun saveNursingSimAttempt(
        scenarioId: String,
        score: Int,
        total: Int,
        escalationCorrect: Boolean
    ) = withContext(Dispatchers.IO) {
        dao.insertNursingSimAttempt(
            NursingSimAttemptEntity(
                scenarioId = scenarioId,
                score = score,
                total = total,
                escalationCorrect = escalationCorrect
            )
        )
        recordDailyStudy(lessonDelta = 0, quizDelta = 1, minutesDelta = 7)
    }
}
