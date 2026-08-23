package com.raptorid.app.identify

import com.raptorid.app.data.ActivityPeriod
import com.raptorid.app.data.ColorPattern
import com.raptorid.app.data.FlightStyle
import com.raptorid.app.data.Habitat
import com.raptorid.app.data.KeyFeature
import com.raptorid.app.data.Raptor
import com.raptorid.app.data.SizeCategory

/** One step of the identification wizard. Options are weighted by [pointValue] once picked. */
data class WizardOption<T>(
    val value: T,
    val label: String,
)

sealed class IdentificationQuestion(
    val id: String,
    val prompt: String,
    val allowMultiple: Boolean,
    val pointValue: Int,
) {
    /** Number of the user's selected options for this question that this raptor actually has. */
    abstract fun matchCount(raptor: Raptor, selected: Set<Any>): Int

    data object WhenSeen : IdentificationQuestion(
        id = "activity",
        prompt = "When did you see it?",
        allowMultiple = false,
        pointValue = 3,
    ) {
        val options = ActivityPeriod.entries.map { WizardOption(it, it.label) }
        override fun matchCount(raptor: Raptor, selected: Set<Any>): Int =
            if (selected.contains(raptor.activityPeriod)) 1 else 0
    }

    data object Size : IdentificationQuestion(
        id = "size",
        prompt = "Roughly how big was it?",
        allowMultiple = false,
        pointValue = 3,
    ) {
        val options = SizeCategory.entries.map { WizardOption(it, "${it.label} — ${it.wingspanHint}") }
        override fun matchCount(raptor: Raptor, selected: Set<Any>): Int =
            if (selected.contains(raptor.size)) 1 else 0
    }

    data object WhereSeen : IdentificationQuestion(
        id = "habitat",
        prompt = "Where did you see it? (pick all that apply)",
        allowMultiple = true,
        pointValue = 2,
    ) {
        val options = Habitat.entries.map { WizardOption(it, it.label) }
        override fun matchCount(raptor: Raptor, selected: Set<Any>): Int =
            selected.count { raptor.habitats.contains(it) }
    }

    data object Flight : IdentificationQuestion(
        id = "flight",
        prompt = "How was it flying? (pick all that apply)",
        allowMultiple = true,
        pointValue = 3,
    ) {
        val options = FlightStyle.entries.map { WizardOption(it, it.label) }
        override fun matchCount(raptor: Raptor, selected: Set<Any>): Int =
            selected.count { raptor.flightStyles.contains(it) }
    }

    data object Color : IdentificationQuestion(
        id = "color",
        prompt = "What was its overall colour? (pick all that apply)",
        allowMultiple = true,
        pointValue = 2,
    ) {
        val options = ColorPattern.entries.map { WizardOption(it, it.label) }
        override fun matchCount(raptor: Raptor, selected: Set<Any>): Int =
            selected.count { raptor.colorPatterns.contains(it) }
    }

    data object Features : IdentificationQuestion(
        id = "features",
        prompt = "Any standout features? (pick all that apply)",
        allowMultiple = true,
        pointValue = 4,
    ) {
        val options = KeyFeature.entries.map { WizardOption(it, it.label) }
        override fun matchCount(raptor: Raptor, selected: Set<Any>): Int =
            selected.count { raptor.keyFeatures.contains(it) }
    }

    companion object {
        val all: List<IdentificationQuestion> = listOf(WhenSeen, Size, WhereSeen, Flight, Color, Features)
    }
}
