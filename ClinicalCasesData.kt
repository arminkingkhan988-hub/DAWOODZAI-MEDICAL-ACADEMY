package com.example.data.content

import com.example.data.model.ClinicalCaseCategory
import com.example.data.model.ClinicalCaseStudy

/**
 * Pure-Kotlin scoring & decision evaluation engine for Clinical Case Studies Academy.
 */
object ClinicalCaseScorer {

    data class QuizSummary(val score: Int, val total: Int, val percent: Int)

    fun scoreCaseQuiz(caseStudy: ClinicalCaseStudy, selectedAnswers: Map<String, Int>): QuizSummary {
        val total = caseStudy.questions.size
        if (total == 0) return QuizSummary(0, 0, 0)
        val score = caseStudy.questions.count { q -> selectedAnswers[q.id] == q.correctIndex }
        return QuizSummary(score = score, total = total, percent = (score * 100) / total)
    }

    fun evaluateDecision(
        caseStudy: ClinicalCaseStudy,
        selectedWarningIdx: Int,
        choseImmediateEscalation: Boolean
    ): Boolean {
        val warningCorrect = selectedWarningIdx == caseStudy.urgentWarningIndex
        val escalationCorrect = choseImmediateEscalation == caseStudy.isUrgentEscalation
        return warningCorrect && escalationCorrect
    }

    fun countAbnormalVitals(caseStudy: ClinicalCaseStudy): Int =
        caseStudy.vitals.count { it.isAbnormal }

    fun countAbnormalLabs(caseStudy: ClinicalCaseStudy): Int =
        caseStudy.labs.count { it.isAbnormal }
}

/**
 * Phase 9 — Module 3: 60 unique fictional clinical case studies across ALL 12 medical/nursing categories.
 * Total: 60 cases × 5 questions each = 300 bilingual quiz questions (EN + natural Afghan Pashto).
 */
object ClinicalCasesData {

    val allCases: List<ClinicalCaseStudy> = buildList {
        addAll(ClinicalCasesPack1.cases) // 1..15  (Cardiology, Respiratory, Neurology)
        addAll(ClinicalCasesPack2.cases) // 16..30 (GI, Infectious, Pediatrics)
        addAll(ClinicalCasesPack3.cases) // 31..45 (OB/GYN, Emergency, Endocrinology)
        addAll(ClinicalCasesPack4.cases) // 46..60 (Renal, Hematology, General Nursing)
    }

    val totalQuestions: Int
        get() = allCases.sumOf { it.questions.size }

    fun byCategory(category: ClinicalCaseCategory): List<ClinicalCaseStudy> =
        if (category == ClinicalCaseCategory.ALL) allCases
        else allCases.filter { it.category == category }

    fun search(query: String, category: ClinicalCaseCategory = ClinicalCaseCategory.ALL): List<ClinicalCaseStudy> {
        val pool = byCategory(category)
        val q = query.trim().lowercase()
        if (q.isEmpty()) return pool
        return pool.filter { c ->
            c.title.en.lowercase().contains(q) ||
                c.title.ps.contains(q) ||
                c.educationalDiagnosis.en.lowercase().contains(q) ||
                c.educationalDiagnosis.ps.contains(q) ||
                c.presentingComplaint.en.lowercase().contains(q) ||
                c.category.label.en.lowercase().contains(q)
        }
    }
}
