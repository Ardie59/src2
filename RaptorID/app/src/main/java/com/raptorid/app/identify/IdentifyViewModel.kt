package com.raptorid.app.identify

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class IdentifyViewModel : ViewModel() {

    private val answers = mutableMapOf<IdentificationQuestion, Set<Any>>()

    var currentStep by mutableStateOf(0)
        private set

    var results by mutableStateOf<List<IdentificationResult>?>(null)
        private set

    val questions: List<IdentificationQuestion> = IdentificationQuestion.all
    val totalSteps: Int = questions.size

    fun selectionsFor(question: IdentificationQuestion): Set<Any> = answers[question].orEmpty()

    fun toggleOption(question: IdentificationQuestion, value: Any) {
        val current = answers[question].orEmpty()
        answers[question] = if (question.allowMultiple) {
            if (current.contains(value)) current - value else current + value
        } else {
            if (current.contains(value)) emptySet() else setOf(value)
        }
    }

    fun goNext() {
        if (currentStep < totalSteps - 1) {
            currentStep += 1
        } else {
            results = IdentificationEngine.identify(answers)
        }
    }

    fun goBack(): Boolean {
        if (results != null) {
            results = null
            return true
        }
        if (currentStep > 0) {
            currentStep -= 1
            return true
        }
        return false
    }

    fun restart() {
        answers.clear()
        currentStep = 0
        results = null
    }
}
