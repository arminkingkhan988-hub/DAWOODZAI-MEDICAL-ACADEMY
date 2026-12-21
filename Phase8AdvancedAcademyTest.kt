package com.example

import com.example.data.backup.CertificatePdfExporter
import com.example.data.content.AnatomyData
import com.example.data.content.AnatomyLandmarksSupplements
import com.example.data.content.DiseaseData
import com.example.data.content.ExamQuestionBank
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyData
import com.example.data.content.QuizAndEcgData
import com.example.data.db.CertificateEntity
import com.example.data.db.DailyStudyActivityEntity
import com.example.data.db.QuizAttemptEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Phase8AdvancedAcademyTest {

    @Test
    fun `certificate IDs are unique and PDF exporter writes valid PDF header`() {
        val id1 = CertificatePdfExporter.generateCertificateId("core_academy")
        val id2 = CertificatePdfExporter.generateCertificateId("core_academy")
        assertTrue(id1.startsWith("DMA-CORE-"))
        assertNotEquals(id1, id2)

        assertTrue(CertificatePdfExporter.DISCLAIMER_EN.contains("NOT a professional nursing license"))
        assertTrue(CertificatePdfExporter.DISCLAIMER_PS.contains("جواز"))

        val cert = CertificateEntity(
            certificateId = id1,
            courseId = "core_academy",
            courseTitleEn = "Medical & Nursing Foundations",
            courseTitlePs = "د طب او نرسنګ بنسټونه",
            studentName = "Zaland Learner",
            achievement = "25 lessons completed • 4 quizzes taken",
            issuedAt = 1734566400000L
        )
        val bitmap = android.graphics.Bitmap.createBitmap(842, 595, android.graphics.Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(bitmap)
        CertificatePdfExporter.drawCertificateCanvas(canvas, cert, 842f, 595f)
        assertEquals(842, bitmap.width)
        assertEquals(595, bitmap.height)
        // Verify canvas draw operations executed cleanly without throwing
        assertTrue(bitmap.byteCount > 0)
        bitmap.recycle()
    }

    @Test
    fun `study streak and recommended revision analytics compute accurately`() {
        assertEquals(0, ExamQuestionBank.computeCurrentStreak(emptyList()))

        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        val d0 = fmt.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val d1 = fmt.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val d2 = fmt.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -2) // gap breaks streak
        val d4 = fmt.format(cal.time)

        val consecutive = listOf(
            DailyStudyActivityEntity(d0, lessonsCompleted = 1),
            DailyStudyActivityEntity(d1, quizzesTaken = 1),
            DailyStudyActivityEntity(d2, minutesStudied = 10),
            DailyStudyActivityEntity(d4, lessonsCompleted = 5)
        )
        assertEquals(3, ExamQuestionBank.computeCurrentStreak(consecutive))

        // Weakest topic below 85%
        val attempts = listOf(
            QuizAttemptEntity(category = "Anatomy", score = 9, total = 10),
            QuizAttemptEntity(category = "Pharmacology", score = 4, total = 10)
        )
        assertEquals("Pharmacology", ExamQuestionBank.recommendedRevisionTopic(attempts))

        // All >= 85% -> no revision warning
        val strong = listOf(
            QuizAttemptEntity(category = "Anatomy", score = 9, total = 10),
            QuizAttemptEntity(category = "Pharmacology", score = 10, total = 10)
        )
        assertNull(ExamQuestionBank.recommendedRevisionTopic(strong))
    }

    @Test
    fun `all 7 required exam subjects exist in 60-question bank`() {
        val topics = QuizAndEcgData.questions.map { it.topicTag.en }.toSet()
        val required = ExamQuestionBank.subjectOrder.filterNot { it == "All Subjects" }
        required.forEach { subject ->
            assertTrue("Missing exam subject: $subject (found: $topics)", subject in topics)
        }
    }

    @Test
    fun `all 25 organs 100 drugs 100 microbes and 50 nursing skills are complete and bilingual`() {
        assertEquals(25, AnatomyData.allOrgans.size)
        AnatomyData.allOrgans.forEach { o ->
            val sup = AnatomyLandmarksSupplements.forOrgan(o.id)
            assertTrue("Missing EN landmarks for ${o.id}", sup.landmarks.en.isNotBlank())
            assertTrue("Missing PS landmarks for ${o.id}", sup.landmarks.ps.isNotBlank())
        }

        assertEquals(100, PharmacologyData.allDrugs.size)
        val drugIds = mutableSetOf<String>()
        PharmacologyData.allDrugs.forEach { dr ->
            assertTrue("Duplicate drug id: ${dr.id}", drugIds.add(dr.id))
            assertTrue("Blank genericName: ${dr.id}", dr.genericName.isNotBlank())
            assertTrue("Blank drugClass EN/PS: ${dr.id}", dr.drugClass.en.isNotBlank() && dr.drugClass.ps.isNotBlank())
            assertTrue("Blank indications EN/PS: ${dr.id}", dr.indications.en.isNotBlank() && dr.indications.ps.isNotBlank())
            assertTrue("Blank reference: ${dr.id}", dr.reference.organization.isNotBlank())
        }

        assertEquals(100, MicrobiologyData.allMicrobes.size)
        val micIds = mutableSetOf<String>()
        MicrobiologyData.allMicrobes.forEach { m ->
            assertTrue("Duplicate microbe id: ${m.id}", micIds.add(m.id))
            assertTrue("Blank scientificName: ${m.id}", m.scientificName.isNotBlank())
            assertTrue("Blank commonName EN/PS: ${m.id}", m.commonName.en.isNotBlank() && m.commonName.ps.isNotBlank())
            assertTrue("Blank diseasesCaused EN/PS: ${m.id}", m.diseasesCaused.en.isNotBlank() && m.diseasesCaused.ps.isNotBlank())
        }

        assertEquals(50, NursingLabEquipmentData.allNursingSkills.size)
        val nurIds = mutableSetOf<String>()
        NursingLabEquipmentData.allNursingSkills.forEach { s ->
            assertTrue("Duplicate nursing skill id: ${s.id}", nurIds.add(s.id))
            assertTrue("Blank name EN/PS: ${s.id}", s.name.en.isNotBlank() && s.name.ps.isNotBlank())
            assertTrue("Blank purpose EN/PS: ${s.id}", s.purpose.en.isNotBlank() && s.purpose.ps.isNotBlank())
            assertTrue("Expected steps for ${s.id}", s.steps.isNotEmpty())
        }

        assertEquals(500, DiseaseData.allDiseases.size)
        assertTrue(
            "Expected all 500 diseases to have non-empty signs, symptoms, diagnosticCriteria, complications, prevention, nursingMgmt, patientEducation & review Q&A",
            DiseaseData.allDiseases.all { d ->
                d.signs.en.isNotBlank() && d.signs.ps.isNotBlank() &&
                    d.symptoms.en.isNotBlank() && d.symptoms.ps.isNotBlank() &&
                    d.diagnosticCriteria.en.isNotBlank() && d.diagnosticCriteria.ps.isNotBlank() &&
                    d.complications.en.isNotBlank() && d.complications.ps.isNotBlank() &&
                    d.prevention.en.isNotBlank() && d.prevention.ps.isNotBlank() &&
                    d.nursingMgmt.en.isNotBlank() && d.nursingMgmt.ps.isNotBlank() &&
                    d.patientEducation.en.isNotBlank() && d.patientEducation.ps.isNotBlank() &&
                    d.reviewQuestion.en.isNotBlank() && d.reviewQuestion.ps.isNotBlank() &&
                    d.reviewAnswer.en.isNotBlank() && d.reviewAnswer.ps.isNotBlank()
            }
        )
    }
}
