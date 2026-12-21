package com.example

import com.example.data.content.NursingSimulatorLogic
import com.example.data.content.QuizAndEcgData
import com.example.data.content.StudyPathsData
import com.example.data.model.QuizDifficulty
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Phase7LearningExperienceTest {

    @Test
    fun `all 8 structured study paths have unique ids bilingual objectives and lessons`() {
        val paths = StudyPathsData.allPaths
        assertEquals(8, paths.size)
        assertEquals(8, paths.map { it.id }.toSet().size)

        val validRoutes = setOf(
            "departments", "anatomy", "diseases", "microbiology", "pharmacology",
            "nursing", "nursing_sim", "vital_monitor", "ecg", "laboratory",
            "equipment", "imaging", "dictionary", "quiz", "flashcards"
        )
        val lessonIds = mutableSetOf<String>()
        paths.forEach { p ->
            assertTrue("Missing EN title for ${p.id}", p.title.en.isNotBlank())
            assertTrue("Missing PS title for ${p.id}", p.title.ps.isNotBlank())
            assertTrue("Expected objectives for ${p.id}", p.objectives.size >= 3)
            assertTrue("Expected lessons for ${p.id}", p.lessons.size >= 4)
            p.objectives.forEach {
                assertTrue(it.en.isNotBlank())
                assertTrue(it.ps.isNotBlank())
            }
            p.lessons.forEach { l ->
                assertTrue("Duplicate study lesson id: ${l.id}", lessonIds.add(l.id))
                assertTrue("Invalid target route '${l.targetRoute}' in ${l.id}", l.targetRoute in validRoutes)
                assertTrue(l.title.en.isNotBlank() && l.title.ps.isNotBlank())
            }
        }
    }

    @Test
    fun `expanded 60 quiz questions cover all 3 difficulty levels with valid bilingual data`() {
        val qs = QuizAndEcgData.questions
        assertEquals(60, qs.size)
        assertEquals(60, qs.map { it.id }.toSet().size)

        val difficulties = qs.map { it.difficulty }.toSet()
        assertTrue(QuizDifficulty.BEGINNER in difficulties)
        assertTrue(QuizDifficulty.INTERMEDIATE in difficulties)
        assertTrue(QuizDifficulty.ADVANCED in difficulties)

        qs.forEach { q ->
            assertTrue("Invalid correctIndex for ${q.id}", q.correctIndex in q.options.indices)
            assertTrue("Expected at least 2 options for ${q.id}", q.options.size >= 2)
            assertTrue(q.question.en.isNotBlank() && q.question.ps.isNotBlank())
            assertTrue(q.explanation.en.isNotBlank() && q.explanation.ps.isNotBlank())
        }
    }

    @Test
    fun `expanded 20 clinical flashcards include english term pashto meaning definition and example`() {
        val cards = QuizAndEcgData.flashcards
        assertEquals(20, cards.size)
        assertEquals(20, cards.map { it.id }.toSet().size)

        cards.forEach { c ->
            assertTrue("Empty termEn on ${c.id}", c.termEn.isNotBlank())
            assertTrue("Empty meaningPs on ${c.id}", c.meaningPs.isNotBlank())
            assertTrue("Empty definition EN/PS on ${c.id}", c.back.en.isNotBlank() && c.back.ps.isNotBlank())
            assertTrue("Empty example EN/PS on ${c.id}", c.example.en.isNotBlank() && c.example.ps.isNotBlank())
        }
    }

    @Test
    fun `nursing skills simulator classifies all 6 bedside modules accurately`() {
        // 1. Blood pressure + small cuff artifact
        val bpNorm = NursingSimulatorLogic.classifyBloodPressure(116, 74, cuffTooSmall = false)
        assertFalse(bpNorm.isAlert)
        val bpSmallCuff = NursingSimulatorLogic.classifyBloodPressure(116, 74, cuffTooSmall = true)
        assertTrue(bpSmallCuff.isAlert)
        assertTrue(bpSmallCuff.feedback.en.contains("FALSELY HIGH"))
        assertTrue(NursingSimulatorLogic.classifyBloodPressure(188, 122, false).isAlert)
        assertTrue(NursingSimulatorLogic.classifyBloodPressure(82, 52, false).isAlert)

        // 2. Pulse + irregular rhythm
        assertFalse(NursingSimulatorLogic.classifyPulse(76, irregular = false).isAlert)
        assertTrue(NursingSimulatorLogic.classifyPulse(76, irregular = true).isAlert)
        assertTrue(NursingSimulatorLogic.classifyPulse(132, irregular = false).isAlert)
        assertTrue(NursingSimulatorLogic.classifyPulse(44, irregular = false).isAlert)

        // 3. Respiratory rate
        assertFalse(NursingSimulatorLogic.classifyRespiratoryRate(16).isAlert)
        assertTrue(NursingSimulatorLogic.classifyRespiratoryRate(8).isAlert)
        assertTrue(NursingSimulatorLogic.classifyRespiratoryRate(28).isAlert)

        // 4. Temperature route adjustments
        assertFalse(NursingSimulatorLogic.classifyTemperature(36.8f, NursingSimulatorLogic.TempRoute.ORAL).isAlert)
        assertTrue(NursingSimulatorLogic.classifyTemperature(34.2f, NursingSimulatorLogic.TempRoute.ORAL).isAlert)
        assertTrue(NursingSimulatorLogic.classifyTemperature(39.6f, NursingSimulatorLogic.TempRoute.ORAL).isAlert)

        // 5. SpO2 + COPD target + artifact
        assertFalse(NursingSimulatorLogic.classifySpo2(98, copdTarget = false, coldHandsOrPolish = false).isAlert)
        assertFalse(NursingSimulatorLogic.classifySpo2(90, copdTarget = true, coldHandsOrPolish = false).isAlert)
        assertTrue(NursingSimulatorLogic.classifySpo2(90, copdTarget = false, coldHandsOrPolish = false).isAlert)
        assertTrue(NursingSimulatorLogic.classifySpo2(98, copdTarget = false, coldHandsOrPolish = true).isAlert)

        // 6. ABCDE assessment scoring
        assertTrue(NursingSimulatorLogic.scoreAbcdeChecklist(2, 5).isAlert)
        assertFalse(NursingSimulatorLogic.scoreAbcdeChecklist(5, 5).isAlert)
    }
}
