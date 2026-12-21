package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.content.AnatomyData
import com.example.data.content.DiseaseData
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.content.QuizAndEcgData
import com.example.data.db.MedicalDatabase
import com.example.data.repo.AcademyRepository
import kotlinx.coroutines.flow.first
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
class OfflineFunctionalityTest {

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
    fun `offline content integrity search bookmarks progress quizzes and flashcards work without network`() = runBlocking {
        // Verify full bundled Phase 8 curriculum counts and uniqueness offline
        assertEquals(500, DiseaseData.allDiseases.size)
        assertEquals(500, DiseaseData.allDiseases.map { it.id }.toSet().size)
        assertEquals(14, AnatomyData.bodySystems.size)
        assertEquals(25, AnatomyData.allOrgans.size)
        assertEquals(100, MicrobiologyData.allMicrobes.size)
        assertEquals(100, MicrobiologyData.allMicrobes.map { it.id }.toSet().size)
        assertEquals(100, PharmacologyData.allDrugs.size)
        assertEquals(100, PharmacologyData.allDrugs.map { it.id }.toSet().size)
        assertEquals(50, NursingLabEquipmentData.allNursingSkills.size)
        assertEquals(50, NursingLabEquipmentData.allNursingSkills.map { it.id }.toSet().size)
        assertEquals(24, NursingLabEquipmentData.allLabTests.size)
        assertEquals(60, QuizAndEcgData.questions.size)
        assertEquals(60, QuizAndEcgData.questions.map { it.id }.toSet().size)
        assertEquals(20, QuizAndEcgData.flashcards.size)

        // Seed SQLite search index offline and confirm fast lookup
        val seedStart = System.currentTimeMillis()
        repo.ensureSearchIndexSeeded()
        val seedElapsed = System.currentTimeMillis() - seedStart
        assertEquals(repo.expectedSearchIndexCount(), db.medicalDao().getSearchIndexCount())
        assertTrue("Expected offline index seed under 5s, took ${seedElapsed}ms", seedElapsed < 5000L)

        // Second launch skips full rebuild quickly
        val warmStart = System.currentTimeMillis()
        repo.ensureSearchIndexSeeded()
        val warmElapsed = System.currentTimeMillis() - warmStart
        assertTrue("Expected warm seed check under 1s, took ${warmElapsed}ms", warmElapsed < 1000L)

        // English & Pashto offline search
        val enDisease = repo.search("Cholera").first()
        assertTrue("EN search should locate Cholera", enDisease.any { it.itemId == "cholera" })

        val psDisease = repo.search("کولرا").first()
        assertTrue("PS search should locate کولرا", psDisease.any { it.itemId == "cholera" })

        val drugHit = repo.search("Digoxin").first()
        assertTrue("Drug search should locate Digoxin", drugHit.any { it.itemId == "digoxin" })

        val labHit = repo.search("Urinalysis").first()
        assertTrue("Lab search should locate Urinalysis", labHit.any { it.itemId == "urinalysis" })

        // Offline bookmarks, progress, quiz attempt, and flashcard mastery
        repo.toggleBookmark("DISEASE", "cholera", "Cholera", "کولرا", "Vibrio", "ساري", false)
        assertEquals(1, repo.bookmarks.first().size)

        repo.toggleCompleted("DISEASE", "cholera", "Cholera", "کولرا", true)
        assertTrue(repo.progress.first().any { it.id == "DISEASE:cholera" && it.completed })

        repo.saveQuizAttempt("ALL", 8, 10)
        assertEquals(1, repo.quizAttempts.first().size)

        repo.setFlashcardMastered("fc_1", true)
        assertTrue(repo.flashcardMastery.first().any { it.cardId == "fc_1" && it.mastered })

        // Removing bookmark works cleanly
        repo.toggleBookmark("DISEASE", "cholera", "Cholera", "کولرا", "Vibrio", "ساري", true)
        assertEquals(0, repo.bookmarks.first().size)
    }

    @Test
    fun `all 500 diseases have bilingual sections and non-empty trusted references`() {
        assertEquals(500, DiseaseData.allDiseases.size)
        val ids = mutableSetOf<String>()
        DiseaseData.allDiseases.forEach { d ->
            assertTrue("Duplicate disease id: ${d.id}", ids.add(d.id))
            assertTrue("Empty EN name: ${d.id}", d.name.en.isNotBlank())
            assertTrue("Empty PS name: ${d.id}", d.name.ps.isNotBlank())
            assertTrue("Empty definition EN: ${d.id}", d.definition.en.isNotBlank())
            assertTrue("Empty definition PS: ${d.id}", d.definition.ps.isNotBlank())
            assertTrue("Empty pathophysiology EN: ${d.id}", d.pathophysiology.en.isNotBlank())
            assertTrue("Empty pathophysiology PS: ${d.id}", d.pathophysiology.ps.isNotBlank())
            assertTrue("Empty treatment EN: ${d.id}", d.treatment.en.isNotBlank())
            assertTrue("Empty treatment PS: ${d.id}", d.treatment.ps.isNotBlank())
            assertTrue("Empty reference: ${d.id}", d.reference.organization.isNotBlank())
        }
    }
}
