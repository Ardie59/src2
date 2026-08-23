package com.raptorid.app.data

/**
 * A single raptor field-guide entry. The attribute sets below double as the
 * ground truth used by [com.raptorid.app.identify.IdentificationEngine] to
 * score answers given in the identification wizard.
 */
data class Raptor(
    val id: String,
    val commonName: String,
    val scientificName: String,
    val family: RaptorFamily,
    val size: SizeCategory,
    val activityPeriod: ActivityPeriod,
    val habitats: Set<Habitat>,
    val flightStyles: Set<FlightStyle>,
    val colorPatterns: Set<ColorPattern>,
    val keyFeatures: Set<KeyFeature>,
    val summary: String,
    /** Species this one is most often confused with, mapped to the tip that tells them apart. */
    val similarSpecies: Map<String, String> = emptyMap(),
)
