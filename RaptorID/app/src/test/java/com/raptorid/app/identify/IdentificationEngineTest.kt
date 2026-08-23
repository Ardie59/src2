package com.raptorid.app.identify

import com.raptorid.app.data.ActivityPeriod
import com.raptorid.app.data.ColorPattern
import com.raptorid.app.data.FlightStyle
import com.raptorid.app.data.Habitat
import com.raptorid.app.data.KeyFeature
import com.raptorid.app.data.Raptor
import com.raptorid.app.data.RaptorFamily
import com.raptorid.app.data.SizeCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IdentificationEngineTest {

    private val eagle = Raptor(
        id = "eagle",
        commonName = "Test Eagle",
        scientificName = "Aquila testus",
        family = RaptorFamily.EAGLE,
        size = SizeCategory.LARGE,
        activityPeriod = ActivityPeriod.DIURNAL,
        habitats = setOf(Habitat.MOUNTAIN_CLIFF),
        flightStyles = setOf(FlightStyle.FLAT_SOARING),
        colorPatterns = setOf(ColorPattern.DARK_OVERALL),
        keyFeatures = setOf(KeyFeature.WHITE_RUMP),
        summary = "",
    )

    private val owl = Raptor(
        id = "owl",
        commonName = "Test Owl",
        scientificName = "Bubo testus",
        family = RaptorFamily.OWL,
        size = SizeCategory.SMALL,
        activityPeriod = ActivityPeriod.NOCTURNAL,
        habitats = setOf(Habitat.URBAN),
        flightStyles = setOf(FlightStyle.SILENT_FOREST_FLIGHT),
        colorPatterns = setOf(ColorPattern.PALE_UNDERSIDE),
        keyFeatures = setOf(KeyFeature.FACIAL_DISC),
        summary = "",
    )

    private val fixture = listOf(eagle, owl)

    @Test
    fun `no answers yields no results`() {
        val results = IdentificationEngine.identify(emptyMap(), fixture)
        assertTrue(results.isEmpty())
    }

    @Test
    fun `unanswered questions are ignored, not penalised`() {
        val answers = mapOf<IdentificationQuestion, Set<Any>>(
            IdentificationQuestion.WhenSeen to setOf(ActivityPeriod.DIURNAL),
        )
        val results = IdentificationEngine.identify(answers, fixture)
        val eagleResult = results.first { it.raptor.id == "eagle" }
        val owlResult = results.first { it.raptor.id == "owl" }
        assertEquals(100, eagleResult.confidencePercent)
        assertEquals(0, owlResult.confidencePercent)
    }

    @Test
    fun `perfect match scores 100 percent and ranks first`() {
        val answers = mapOf<IdentificationQuestion, Set<Any>>(
            IdentificationQuestion.WhenSeen to setOf(ActivityPeriod.NOCTURNAL),
            IdentificationQuestion.Size to setOf(SizeCategory.SMALL),
            IdentificationQuestion.WhereSeen to setOf(Habitat.URBAN),
            IdentificationQuestion.Flight to setOf(FlightStyle.SILENT_FOREST_FLIGHT),
            IdentificationQuestion.Color to setOf(ColorPattern.PALE_UNDERSIDE),
            IdentificationQuestion.Features to setOf(KeyFeature.FACIAL_DISC),
        )
        val results = IdentificationEngine.identify(answers, fixture)
        assertEquals("owl", results.first().raptor.id)
        assertEquals(100, results.first().confidencePercent)
        assertEquals(0, results.last().confidencePercent)
    }

    @Test
    fun `partial multi-select match gives partial credit, not all-or-nothing`() {
        // Eagle only has WHITE_RUMP; user also picks a feature it doesn't have.
        val answers = mapOf<IdentificationQuestion, Set<Any>>(
            IdentificationQuestion.Features to setOf(KeyFeature.WHITE_RUMP, KeyFeature.EAR_TUFTS),
        )
        val results = IdentificationEngine.identify(answers, fixture)
        val eagleResult = results.first { it.raptor.id == "eagle" }
        // 1 of 2 selected features matched -> 50%
        assertEquals(50, eagleResult.confidencePercent)
    }

    @Test
    fun `conflicting answers favour the better overall match`() {
        val answers = mapOf<IdentificationQuestion, Set<Any>>(
            IdentificationQuestion.WhenSeen to setOf(ActivityPeriod.DIURNAL),
            IdentificationQuestion.Size to setOf(SizeCategory.SMALL), // matches owl, not eagle
        )
        val results = IdentificationEngine.identify(answers, fixture)
        val eagleResult = results.first { it.raptor.id == "eagle" }
        val owlResult = results.first { it.raptor.id == "owl" }
        // Each gets 1 of 2 questions right -> tie at 50%
        assertEquals(50, eagleResult.confidencePercent)
        assertEquals(50, owlResult.confidencePercent)
    }

    @Test
    fun `results are always sorted descending by confidence`() {
        val answers = mapOf<IdentificationQuestion, Set<Any>>(
            IdentificationQuestion.WhenSeen to setOf(ActivityPeriod.DIURNAL),
        )
        val results = IdentificationEngine.identify(answers, RaptorRepositoryFixtureLike.fixture)
        for (i in 0 until results.size - 1) {
            assertTrue(results[i].confidencePercent >= results[i + 1].confidencePercent)
        }
    }
}

/** A slightly larger fixture set for the ordering test, independent of the real repository. */
private object RaptorRepositoryFixtureLike {
    val fixture: List<Raptor> = (1..5).map { i ->
        Raptor(
            id = "r$i",
            commonName = "Raptor $i",
            scientificName = "Testus $i",
            family = RaptorFamily.BUZZARD,
            size = SizeCategory.entries[i % SizeCategory.entries.size],
            activityPeriod = if (i % 2 == 0) ActivityPeriod.DIURNAL else ActivityPeriod.NOCTURNAL,
            habitats = setOf(Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.BROWN_MOTTLED),
            keyFeatures = emptySet(),
            summary = "",
        )
    }
}
