package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.content.AdvancedAnatomyData
import com.example.data.content.ClinicalCaseScorer
import com.example.data.content.ClinicalCasesData
import com.example.data.content.DiseaseData
import com.example.data.content.EcgAcademyData
import com.example.data.content.EcgCalculator
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.db.MedicalDatabase
import com.example.data.model.ClinicalCaseCategory
import com.example.data.model.EcgAcademyRhythmId
import com.example.data.repo.AcademyRepository
import com.example.ui.components.sampleEcgMv
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Phase9ModulesTest {

    private lateinit var context: Context
    private lateinit var db: MedicalDatabase
    private lateinit var repo: AcademyRepository

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, MedicalDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repo = AcademyRepository(db.medicalDao())
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `module 1 advanced anatomy has 14 bilingual systems hotspots and 28 mcqs`() {
        val lessons = AdvancedAnatomyData.allLessons
        assertEquals(14, lessons.size)
        assertEquals(14, lessons.map { it.id }.toSet().size)
        assertEquals((1..14).toSet(), lessons.map { it.systemNumber }.toSet())

        var totalHotspots = 0
        var totalMcqs = 0
        lessons.forEach { lesson ->
            assertTrue("EN system name blank: ${lesson.id}", lesson.systemName.en.isNotBlank())
            assertTrue("PS system name blank: ${lesson.id}", lesson.systemName.ps.isNotBlank())
            assertTrue("EN definition blank: ${lesson.id}", lesson.definition.en.isNotBlank())
            assertTrue("PS definition blank: ${lesson.id}", lesson.definition.ps.isNotBlank())
            assertTrue("EN structure blank: ${lesson.id}", lesson.structure.en.isNotBlank())
            assertTrue("PS structure blank: ${lesson.id}", lesson.structure.ps.isNotBlank())
            assertTrue("EN bloodSupply blank: ${lesson.id}", lesson.bloodSupply.en.isNotBlank())
            assertTrue("PS bloodSupply blank: ${lesson.id}", lesson.bloodSupply.ps.isNotBlank())
            assertTrue("EN nerveSupply blank: ${lesson.id}", lesson.nerveSupply.en.isNotBlank())
            assertTrue("PS nerveSupply blank: ${lesson.id}", lesson.nerveSupply.ps.isNotBlank())
            assertTrue("EN nursingConsiderations blank: ${lesson.id}", lesson.nursingConsiderations.en.isNotBlank())
            assertTrue("PS nursingConsiderations blank: ${lesson.id}", lesson.nursingConsiderations.ps.isNotBlank())
            assertTrue("EN terminology empty: ${lesson.id}", lesson.englishTerminology.isNotEmpty())
            assertTrue("PS explanation blank: ${lesson.id}", lesson.pashtoExplanation.isNotBlank())
            assertTrue("Hotspots out of range for ${lesson.id}: ${lesson.hotspots.size}", lesson.hotspots.size in 3..5)

            lesson.hotspots.forEach { h ->
                assertTrue(h.xFraction in 0f..1f && h.yFraction in 0f..1f)
                assertTrue(h.name.en.isNotBlank() && h.name.ps.isNotBlank())
                assertTrue(h.scientificTerm.isNotBlank())
                assertTrue(h.function.en.isNotBlank() && h.function.ps.isNotBlank())
                totalHotspots++
            }

            assertEquals("Expected 2 MCQs for ${lesson.id}", 2, lesson.knowledgeChecks.size)
            lesson.knowledgeChecks.forEach { mcq ->
                assertTrue(mcq.question.en.isNotBlank() && mcq.question.ps.isNotBlank())
                assertTrue(mcq.options.size >= 3)
                assertTrue(mcq.correctIndex in mcq.options.indices)
                assertTrue(mcq.explanation.en.isNotBlank() && mcq.explanation.ps.isNotBlank())
                totalMcqs++
            }
        }
        assertEquals(28, totalMcqs)
        println("PHASE9_COUNTS: anatomyLessons=${lessons.size}, anatomyHotspots=$totalHotspots, anatomyMcqs=$totalMcqs")
    }

    @Test
    fun `module 2 ecg academy has full curriculum calculator math and finite waveforms`() {
        assertEquals(5, EcgAcademyData.conductionSteps.size)
        assertEquals(7, EcgAcademyData.waveforms.size)
        assertEquals(8, EcgAcademyData.paperConcepts.size)
        assertEquals(16, EcgAcademyData.rhythms.size)
        assertEquals(16, EcgAcademyData.rhythms.map { it.id }.toSet().size)
        assertEquals(EcgAcademyRhythmId.entries.toSet(), EcgAcademyData.rhythms.map { it.id }.toSet())
        assertEquals(8, EcgAcademyData.practiceExercises.size)

        assertTrue(EcgAcademyData.DISCLAIMER_EN.contains("educational purposes only"))
        assertTrue(EcgAcademyData.DISCLAIMER_PS.isNotBlank())

        EcgAcademyData.rhythms.forEach { r ->
            assertTrue(r.title.en.isNotBlank() && r.title.ps.isNotBlank())
            assertTrue(r.characteristics.en.isNotBlank() && r.characteristics.ps.isNotBlank())
            assertTrue(r.quiz.options.size >= 3)
            assertTrue(r.quiz.correctIndex in r.quiz.options.indices)
            assertTrue(r.quiz.explanation.en.isNotBlank() && r.quiz.explanation.ps.isNotBlank())

            // Ensure waveform synthesizer never produces NaN or Infinity across 5 seconds
            for (step in 0..250) {
                val t = step * 0.02f
                val mv = sampleEcgMv(r.id, t, r.defaultHrBpm)
                assertTrue("Non-finite ECG sample for ${r.id} at t=$t: $mv", mv.isFinite())
            }
        }

        EcgAcademyData.practiceExercises.forEach { ex ->
            assertTrue(ex.prompt.en.isNotBlank() && ex.prompt.ps.isNotBlank())
            assertTrue(ex.correctIndex in ex.options.indices)
        }

        // Pure-Kotlin ECG calculator verification
        assertEquals(75, EcgCalculator.hrFromLargeBoxes(4.0))
        assertEquals(60, EcgCalculator.hrFromSmallBoxes(25.0))
        assertEquals(80, EcgCalculator.hrFromSixSecondStrip(8))
        assertEquals(0, EcgCalculator.hrFromLargeBoxes(0.0))
        assertEquals(160.0, EcgCalculator.durationMsFromSmallBoxes(4.0), 0.01)
        assertEquals(1.0, EcgCalculator.voltageMvFromSmallBoxes(10.0), 0.01)
        assertEquals(400, EcgCalculator.bazettQtcMs(qtMs = 400.0, rrMs = 1000.0))
        assertTrue(EcgCalculator.classifyRate(50).en.contains("Bradycardia"))
        assertTrue(EcgCalculator.classifyRate(75).en.contains("Normal"))
        assertTrue(EcgCalculator.classifyRate(125).en.contains("Tachycardia"))

        println("PHASE9_COUNTS: ecgSteps=${EcgAcademyData.conductionSteps.size}, ecgWaveforms=${EcgAcademyData.waveforms.size}, ecgPaperConcepts=${EcgAcademyData.paperConcepts.size}, ecgRhythms=${EcgAcademyData.rhythms.size}, ecgExercises=${EcgAcademyData.practiceExercises.size}")
    }

    @Test
    fun `module 3 clinical cases has 60 unique cases across 12 categories and 300 bilingual questions`() {
        val cases = ClinicalCasesData.allCases
        assertEquals(60, cases.size)
        assertEquals(60, cases.map { it.id }.toSet().size)
        assertEquals(60, cases.map { it.caseNumber }.toSet().size)
        assertEquals(300, ClinicalCasesData.totalQuestions)

        val expectedCategories = ClinicalCaseCategory.entries.filter { it != ClinicalCaseCategory.ALL }
        assertEquals(12, expectedCategories.size)
        expectedCategories.forEach { cat ->
            val count = ClinicalCasesData.byCategory(cat).size
            assertEquals("Expected 5 cases in $cat", 5, count)
        }

        cases.forEach { c ->
            assertTrue("EN title blank: ${c.id}", c.title.en.isNotBlank())
            assertTrue("PS title blank: ${c.id}", c.title.ps.isNotBlank())
            assertTrue(c.patientProfile.en.isNotBlank() && c.patientProfile.ps.isNotBlank())
            assertTrue(c.presentingComplaint.en.isNotBlank() && c.presentingComplaint.ps.isNotBlank())
            assertTrue(c.historyPresentIllness.en.isNotBlank() && c.historyPresentIllness.ps.isNotBlank())
            assertTrue(c.medicalHistory.en.isNotBlank() && c.medicalHistory.ps.isNotBlank())
            assertTrue(c.vitals.isNotEmpty())
            assertTrue(c.physicalExam.en.isNotBlank() && c.physicalExam.ps.isNotBlank())
            assertTrue(c.labs.isNotEmpty())
            assertTrue(c.diagnostics.en.isNotBlank() && c.diagnostics.ps.isNotBlank())
            assertTrue(c.differentials.en.isNotBlank() && c.differentials.ps.isNotBlank())
            assertTrue(c.educationalDiagnosis.en.isNotBlank() && c.educationalDiagnosis.ps.isNotBlank())
            assertTrue(c.nursingAssessment.en.isNotBlank() && c.nursingAssessment.ps.isNotBlank())
            assertTrue(c.nursingPriorities.en.isNotBlank() && c.nursingPriorities.ps.isNotBlank())
            assertTrue(c.nursingInterventions.en.isNotBlank() && c.nursingInterventions.ps.isNotBlank())
            assertTrue(c.monitoring.en.isNotBlank() && c.monitoring.ps.isNotBlank())
            assertTrue(c.complications.en.isNotBlank() && c.complications.ps.isNotBlank())
            assertTrue(c.patientEducation.en.isNotBlank() && c.patientEducation.ps.isNotBlank())
            assertTrue(c.expectedOutcomes.en.isNotBlank() && c.expectedOutcomes.ps.isNotBlank())
            assertTrue(c.answerExplanation.en.isNotBlank() && c.answerExplanation.ps.isNotBlank())
            assertTrue(c.reference.title.isNotBlank())
            assertTrue(c.urgentWarningIndex in c.warningSignsOptions.indices)
            assertEquals("Expected 5 questions for ${c.id}", 5, c.questions.size)

            c.questions.forEach { q ->
                assertTrue(q.prompt.en.isNotBlank() && q.prompt.ps.isNotBlank())
                assertTrue(q.options.size >= 2)
                assertTrue(q.correctIndex in q.options.indices)
                assertTrue(q.explanation.en.isNotBlank() && q.explanation.ps.isNotBlank())
            }
        }

        // Scorer verification on first case
        val first = cases.first()
        val allRight = first.questions.associate { it.id to it.correctIndex }
        val summary = ClinicalCaseScorer.scoreCaseQuiz(first, allRight)
        assertEquals(5, summary.score)
        assertEquals(5, summary.total)
        assertEquals(100, summary.percent)
        assertTrue(ClinicalCaseScorer.evaluateDecision(first, first.urgentWarningIndex, first.isUrgentEscalation))
        assertFalse(ClinicalCaseScorer.evaluateDecision(first, first.urgentWarningIndex, !first.isUrgentEscalation))
        assertTrue(ClinicalCasesData.search(first.title.en.take(6)).isNotEmpty())

        println("PHASE9_COUNTS: clinicalCases=${cases.size}, clinicalCategories=${expectedCategories.size}, clinicalQuestions=${ClinicalCasesData.totalQuestions}")
    }

    @Test
    fun `search index persists phase 9 entries attempts increment daily activity and phase 1 to 8 data preserved`() = runBlocking {
        // Verify Phase 1-8 preservation counts
        assertEquals(500, DiseaseData.allDiseases.size)
        assertEquals(100, PharmacologyData.allDrugs.size)
        assertEquals(100, MicrobiologyData.allMicrobes.size)
        assertEquals(50, NursingLabEquipmentData.allNursingSkills.size)

        // Seed unified offline search index (getAllSearchEntries intentionally uses LIMIT 60 for 4GB RAM efficiency)
        repo.ensureSearchIndexSeeded()
        assertEquals(repo.expectedSearchIndexCount(), db.medicalDao().getSearchIndexCount())
        val countsByType = mutableMapOf<String, Int>()
        db.openHelper.readableDatabase.query("SELECT itemType, COUNT(*) FROM search_index GROUP BY itemType").use { c ->
            while (c.moveToNext()) countsByType[c.getString(0)] = c.getInt(1)
        }
        assertEquals(14, countsByType["ADV_ANATOMY"])
        assertEquals(16, countsByType["ECG_RHYTHM"])
        assertEquals(60, countsByType["CLINICAL_CASE"])

        // Verify EN and PS search queries return Phase 9 items
        assertTrue(repo.search("Ventricular Fibrillation").first().any { it.itemType == "ECG_RHYTHM" })
        assertTrue(repo.search("قضیه").first().any { it.itemType == "CLINICAL_CASE" })

        // Persist attempts and verify daily_study_activity updates
        repo.saveCaseQuizAttempt("cc_01", "CARDIOLOGY", 5, 5, escalationCorrect = true)
        repo.saveEcgPracticeAttempt("ecg_ex_1", "NORMAL_SINUS", correct = true)

        assertEquals(1, db.medicalDao().getAllCaseQuizAttempts().size)
        assertEquals(1, db.medicalDao().getAllEcgPracticeAttempts().size)
        val activity = db.medicalDao().getAllDailyStudyActivity()
        assertEquals(1, activity.size)
        assertEquals(2, activity.first().quizzesTaken)
        assertEquals(8, activity.first().minutesStudied)
    }
}
