package com.raptorid.app.identify

import com.raptorid.app.data.Raptor
import com.raptorid.app.data.RaptorRepository
import kotlin.math.roundToInt

/** A single ranked result from [IdentificationEngine.identify]. */
data class IdentificationResult(
    val raptor: Raptor,
    val confidencePercent: Int,
)

/**
 * Scores every raptor in the repository against the user's answers from the
 * identification wizard. Unanswered questions are skipped entirely (they neither
 * help nor hurt any species), so a user can answer as few or as many questions as
 * they know the answer to.
 */
object IdentificationEngine {

    fun identify(
        answers: Map<IdentificationQuestion, Set<Any>>,
        raptors: List<Raptor> = RaptorRepository.all,
    ): List<IdentificationResult> {
        val answered = answers.filterValues { it.isNotEmpty() }
        if (answered.isEmpty()) return emptyList()

        val maxPossibleScore = answered.entries.sumOf { (question, selected) ->
            val creditableSelections = if (question.allowMultiple) selected.size else 1
            creditableSelections * question.pointValue
        }
        if (maxPossibleScore == 0) return emptyList()

        return raptors.map { raptor ->
            val score = answered.entries.sumOf { (question, selected) ->
                question.matchCount(raptor, selected) * question.pointValue
            }
            val confidence = ((score.toDouble() / maxPossibleScore) * 100).roundToInt().coerceIn(0, 100)
            IdentificationResult(raptor, confidence)
        }.sortedByDescending { it.confidencePercent }
    }
}
