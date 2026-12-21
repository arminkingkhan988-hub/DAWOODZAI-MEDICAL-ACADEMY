package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.content.ClinicalCasesData
import com.example.data.content.DiseaseData
import com.example.data.content.DosageSafetyCalculator
import com.example.data.content.DrugInteractionEngine
import com.example.data.content.MedicineProfileBuilder
import com.example.data.content.MicrobiologyData
import com.example.data.content.NursingLabEquipmentData
import com.example.data.content.PharmacologyCatalogLoader
import com.example.data.content.PharmacologyData
import com.example.data.db.MedicalDatabase
import com.example.data.model.InteractionSeverity
import com.example.data.model.MedicineCategoryCode
import com.example.data.model.UNVERIFIED_DATA_PS
import com.example.data.repo.AcademyRepository
import kotlinx.coroutines.flow.first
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

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Phase10PharmacologyTest {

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
    fun `asset catalog has over 1000 unique generics across 39 categories and links all 100 legacy drugs`() {
        val meds = PharmacologyCatalogLoader.loadMedicinesFromAssets(context)
        assertTrue("Expected >=1000 unique medicines, got ${meds.size}", meds.size >= 1000)

        val uniqueNames = meds.map { it.genericName.lowercase() }.toSet()
        assertEquals("Duplicate generic names found!", meds.size, uniqueNames.size)

        val uniqueIds = meds.map { it.id }.toSet()
        assertEquals("Duplicate medicine IDs found!", meds.size, uniqueIds.size)

        val countsByCat = meds.groupingBy { it.categoryCode }.eachCount()
        assertEquals("All 39 categories must be populated", 39, countsByCat.size)
        MedicineCategoryCode.entries.forEach { cat ->
            assertTrue("Category ${cat.name} must have >=1 medicine", (countsByCat[cat.name] ?: 0) > 0)
        }

        val linkedLegacy = meds.map { it.legacyDrugId }.filter { it.isNotBlank() }.toSet()
        val expectedLegacy = PharmacologyData.allDrugs.map { it.id }.toSet()
        assertEquals("All 100 Phase 1-8 drugs must link without duplication", expectedLegacy, linkedLegacy)

        val refs = PharmacologyCatalogLoader.buildAuthoritativeReferences()
        assertEquals(78, refs.size)

        println("PHASE10_COUNTS: generics=${meds.size} categories=${countsByCat.size} coreLinked=${linkedLegacy.size} highAlert=${meds.count { it.isHighAlert }} blackBox=${meds.count { it.hasBlackBoxWarning }} refs=${refs.size}")
    }

    @Test
    fun `every generated medicine profile has 30 bilingual sections 5 MCQs and honest unverified warnings`() {
        val meds = PharmacologyCatalogLoader.loadMedicinesFromAssets(context)
        // Verify a linked core drug + 39 category representatives (fast + thorough)
        val coreSample = meds.first { it.legacyDrugId.isNotBlank() }
        val nonCoreSamples = MedicineCategoryCode.entries.map { cat ->
            meds.first { it.categoryCode == cat.name && it.legacyDrugId.isBlank() }
        }

        (listOf(coreSample) + nonCoreSamples).forEach { med ->
            val p = MedicineProfileBuilder.buildProfile(med)
            assertEquals("Expected 30 sections for ${med.genericName}", 30, p.sections.size)
            p.sections.forEachIndexed { idx, s ->
                assertEquals(idx + 1, s.number)
                assertTrue("Empty EN in sec ${s.number} of ${med.genericName}", s.contentEn.isNotBlank())
                assertTrue("Empty PS in sec ${s.number} of ${med.genericName}", s.contentPs.isNotBlank())
            }
            assertTrue("Expected >=5 quizzes for ${med.genericName}", p.quizzes.size >= 5)
            p.quizzes.forEach { q ->
                assertTrue(q.options.size >= 2)
                assertTrue(q.correctIndex in q.options.indices)
                assertTrue(q.question.en.isNotBlank() && q.question.ps.isNotBlank())
            }
            assertEquals(8, p.terminology.size)
        }

        // Non-core catalog drug MUST display honest offline Pashto verification notice on dose section #8
        val catalogProfile = MedicineProfileBuilder.buildProfile(nonCoreSamples.first())
        val adultDoseSec = catalogProfile.sections.first { it.number == 8 }
        assertTrue(adultDoseSec.requiresSourceVerification)
        assertTrue(adultDoseSec.contentPs.contains(UNVERIFIED_DATA_PS))
    }

    @Test
    fun `dosage safety calculator validates all 7 modes and emits high-alert warnings`() {
        assertEquals("500", DosageSafetyCalculator.mgToMcg(0.5).resultFormatted)
        assertEquals("0.5", DosageSafetyCalculator.mcgToMg(500.0).resultFormatted)
        assertEquals("1000", DosageSafetyCalculator.gToMg(1.0).resultFormatted)
        assertEquals("10", DosageSafetyCalculator.mgToMl(250.0, 125.0, 5.0).resultFormatted)
        assertFalse(DosageSafetyCalculator.mgToMl(-1.0, 125.0, 5.0).isValid)

        val wt = DosageSafetyCalculator.weightBasedDose(20.0, 15.0, 3, isHighAlert = true)
        assertTrue(wt.isValid)
        assertTrue(wt.resultFormatted.startsWith("300"))
        assertTrue(wt.warnings.any { it.en.contains("HIGH-ALERT") })

        val iv = DosageSafetyCalculator.ivInfusionRate(1000.0, 480.0, 20)
        assertTrue(iv.isValid)
        assertTrue(iv.resultFormatted.startsWith("125"))
        assertTrue(iv.unit.contains("42 gtt/min"))

        val conc = DosageSafetyCalculator.concentrationCalc(500.0, 10.0)
        assertTrue(conc.isValid)
        assertTrue(conc.resultFormatted.startsWith("50"))
        assertTrue(conc.unit.contains("5% w/v"))
    }

    @Test
    fun `drug interaction engine detects bidirectional pairs and covers all severities`() {
        assertEquals(30, DrugInteractionEngine.rules.size)
        val ab = DrugInteractionEngine.checkPair("nitroglycerin", "sildenafil")
        val ba = DrugInteractionEngine.checkPair("Sildenafil", "Nitroglycerin")
        assertEquals(1, ab.size)
        assertEquals(InteractionSeverity.CONTRAINDICATED, ab.first().severity)
        assertEquals(ab.first().id, ba.first().id)

        assertTrue(DrugInteractionEngine.findForDrug("warfarin").size >= 5)
        assertTrue(DrugInteractionEngine.searchRules("grapefruit").isNotEmpty())
        assertTrue(DrugInteractionEngine.rules.any { it.severity == InteractionSeverity.MAJOR })
        assertTrue(DrugInteractionEngine.rules.any { it.severity == InteractionSeverity.MODERATE })
    }

    @Test
    fun `repository seeds Room v5 catalog supports search favorites progress quizzes and preserves phase 1-9 counts`() = runBlocking {
        val seeded = repo.ensurePharmacologyCatalogSeeded(context)
        assertTrue(seeded >= 1000)

        // Category, A-Z, brand, ATC, and generic searches
        val allAbx = repo.queryMedicines(category = "ANTIBIOTICS", limit = 250)
        assertTrue(allAbx.isNotEmpty())
        val letterA = repo.queryMedicines(letter = "A", limit = 500)
        assertTrue(letterA.all { it.genericName.uppercase().startsWith("A") })
        val byQuery = repo.queryMedicines(query = "amoxicillin", limit = 20)
        assertTrue(byQuery.any { it.genericName.equals("Amoxicillin", ignoreCase = true) })

        val sample = byQuery.first()
        assertNotNull(repo.getMedicineById(sample.id))
        assertTrue(repo.getReferencesForCategory(sample.categoryCode).size == 2)

        // Favorites, recent views, completion, quiz attempt + daily study activity
        repo.toggleMedicineFavorite(sample, isCurrentlyFav = false)
        assertEquals(1, repo.medicineFavorites.first().size)

        repo.markMedicineViewed(sample)
        assertEquals(1, repo.medicineRecentViews.first().size)

        repo.toggleMedicineCompleted(sample, completed = true)
        assertEquals(1, repo.medicineProgress.first().count { it.completed })

        repo.saveMedicineQuizAttempt(sample.id, sample.categoryCode, 5, 5)
        assertEquals(1, repo.medicineQuizAttempts.first().size)
        val activity = repo.dailyStudyActivity.first()
        assertTrue(activity.isNotEmpty())
        assertEquals(1, activity.first().lessonsCompleted)
        assertEquals(1, activity.first().quizzesTaken)

        // Verify ALL Phase 1-9 baseline counts remain untouched
        assertEquals(500, DiseaseData.allDiseases.size)
        assertEquals(100, PharmacologyData.allDrugs.size)
        assertEquals(100, MicrobiologyData.allMicrobes.size)
        assertEquals(50, NursingLabEquipmentData.allNursingSkills.size)
        assertEquals(60, ClinicalCasesData.allCases.size)
    }
}
