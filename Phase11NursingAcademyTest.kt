package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.content.ClinicalCasesData
import com.example.data.content.ClinicalSimulationData
import com.example.data.content.DiseaseData
import com.example.data.content.FounderProfileData
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingEquipmentData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyCatalogLoader
import com.example.data.content.PharmacologyData
import com.example.data.content.PracticalSkillsRegistry
import com.example.data.db.MedicalDatabase
import com.example.data.model.PracticalModuleCode
import com.example.data.repo.AcademyRepository
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Phase11NursingAcademyTest {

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
    fun `all 15 modules and 45 skills have 20 complete bilingual sections checklists and quizzes`() {
        val allSkills = PracticalSkillsRegistry.allSkills
        assertEquals("Expected all 15 modules", 15, PracticalModuleCode.entries.size)
        assertEquals("Expected 45 unique Phase 11 Stage 1 skills", 45, allSkills.size)
        assertEquals("Skill IDs must be unique", 45, allSkills.map { it.id }.toSet().size)

        PracticalModuleCode.entries.forEach { mod ->
            val modSkills = PracticalSkillsRegistry.skillsForModule(mod)
            assertTrue("Module $mod should have at least 3 skills", modSkills.size >= 3)
        }

        allSkills.forEach { skill ->
            val sections = skill.toOrdered20Sections()
            assertEquals("Skill ${skill.id} must have 20 ordered sections", 20, sections.size)
            sections.forEachIndexed { idx, (num, title, body) ->
                assertEquals(idx + 1, num)
                assertTrue("Empty EN title in ${skill.id} #$num", title.en.isNotBlank())
                assertTrue("Empty PS title in ${skill.id} #$num", title.ps.isNotBlank())
                assertTrue("Empty EN body in ${skill.id} #$num", body.en.isNotBlank())
                assertTrue("Empty PS body in ${skill.id} #$num", body.ps.isNotBlank())
            }
            assertEquals("Expected 8 checklist steps for ${skill.id}", 8, skill.checklistSteps.size)
            assertTrue("Expected >=3 quiz Qs for ${skill.id}", skill.quizQuestions.size >= 3)
            skill.quizQuestions.forEach { q ->
                assertTrue("Valid answer index for ${q.id}", q.correctIndex in q.options.indices)
                assertTrue(q.question.en.isNotBlank() && q.question.ps.isNotBlank())
                assertTrue(q.explanation.en.isNotBlank() && q.explanation.ps.isNotBlank())
            }
            assertTrue("Reference source missing for ${skill.id}", skill.referenceSource.isNotBlank())
            assertTrue("Reviewed date missing for ${skill.id}", skill.reviewedDate.isNotBlank())
        }
    }

    @Test
    fun `equipment catalog simulations and founder profile are complete and faithful`() {
        val equip = NursingEquipmentData.items
        assertEquals(16, equip.size)
        assertEquals(16, equip.map { it.id }.toSet().size)
        equip.forEach { e ->
            assertTrue(e.name.en.isNotBlank() && e.name.ps.isNotBlank())
            assertTrue(e.definition.en.isNotBlank() && e.definition.ps.isNotBlank())
            assertTrue(e.safetyPrecautions.en.isNotBlank() && e.safetyPrecautions.ps.isNotBlank())
            assertTrue(e.quizQuestion.correctIndex in e.quizQuestion.options.indices)
        }

        val sims = ClinicalSimulationData.scenarios
        assertEquals(10, sims.size)
        assertEquals(10, sims.map { it.id }.toSet().size)
        sims.forEach { s ->
            assertTrue(s.patientProfile.en.isNotBlank() && s.patientProfile.ps.isNotBlank())
            assertTrue(s.vitalSigns.en.isNotBlank() && s.vitalSigns.ps.isNotBlank())
            assertTrue(s.appropriateEscalation.en.isNotBlank() && s.appropriateEscalation.ps.isNotBlank())
            assertTrue(s.questions.isNotEmpty())
            assertTrue(s.escalationQuestionIndex in s.questions.indices)
            assertTrue(s.referenceSource.isNotBlank())
        }

        // Exact Founder details — zero invented credentials
        assertEquals("Toyebullah Arman", FounderProfileData.FOUNDER_NAME)
        assertEquals("Knowledge Saves Lives.", FounderProfileData.MOTTO_EN)
        assertEquals("پوهه ژوند ژغوري.", FounderProfileData.MOTTO_PS)
        assertEquals(9, FounderProfileData.personalValues.size)
        assertTrue(FounderProfileData.mission.en.isNotBlank() && FounderProfileData.mission.ps.isNotBlank())
        assertTrue(FounderProfileData.familyValues.en.isNotBlank() && FounderProfileData.familyValues.ps.isNotBlank())
    }

    @Test
    fun `room v6 persistence and phase 1 to 10 content counts remain intact`() = runBlocking {
        val sample = PracticalSkillsRegistry.allSkills.first()
        repo.setChecklistStep(sample.id, 0, true)
        repo.setChecklistStep(sample.id, 1, true)
        repo.toggleNursingSkillCompleted(sample.id, sample.module.name, sample.skillName.en, sample.skillName.ps)
        repo.toggleNursingSkillFavorite(sample.id, sample.module.name, sample.skillName.en, sample.skillName.ps)
        repo.saveNursingExamAttempt("SKILL_QUIZ", sample.module.name, 3, 3)
        repo.saveNursingSimAttempt("sim_01", 1, 1, true)

        val dao = db.medicalDao()
        assertEquals(2, dao.getAllNursingChecklistProgress().size)
        val prog = dao.getNursingSkillProgressById(sample.id)
        assertTrue(prog?.completed == true && prog.favorited)
        assertEquals(1, dao.getAllNursingExamAttempts().size)
        assertEquals(1, dao.getAllNursingSimAttempts().size)
        assertEquals(1, dao.getAllDailyStudyActivity().size)
        assertEquals(1, dao.getAllDailyStudyActivity().first().lessonsCompleted)
        assertEquals(2, dao.getAllDailyStudyActivity().first().quizzesTaken)

        // Confirm zero Phase 1-10 regressions
        assertEquals(500, DiseaseData.allDiseases.size)
        assertEquals(100, PharmacologyData.allDrugs.size)
        assertEquals(100, MicrobiologyData.allMicrobes.size)
        assertEquals(50, NursingLabEquipmentData.allNursingSkills.size)
        assertEquals(60, ClinicalCasesData.allCases.size)
        val advCount = PharmacologyCatalogLoader.loadMedicinesFromAssets(context).size
        assertEquals(1736, advCount)

        println(
            "PHASE11_COUNTS: modules=${PracticalModuleCode.entries.size}, " +
                "skills=${PracticalSkillsRegistry.allSkills.size}, " +
                "sections=${PracticalSkillsRegistry.allSkills.size * 20}, " +
                "checklistSteps=${PracticalSkillsRegistry.totalChecklistSteps()}, " +
                "equipment=${NursingEquipmentData.items.size}, " +
                "simulations=${ClinicalSimulationData.scenarios.size}, " +
                "quizQuestions=${PracticalSkillsRegistry.totalQuizQuestions()}, " +
                "legacyDrugs=${PharmacologyData.allDrugs.size}, " +
                "advGenerics=$advCount, diseases=${DiseaseData.allDiseases.size}, " +
                "pathogens=${MicrobiologyData.allMicrobes.size}, " +
                "legacyNursing=${NursingLabEquipmentData.allNursingSkills.size}, " +
                "clinicalCases=${ClinicalCasesData.allCases.size}"
        )
    }
}
