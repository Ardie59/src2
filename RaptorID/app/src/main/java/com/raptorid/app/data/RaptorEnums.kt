package com.raptorid.app.data

/** Broad taxonomic/field grouping used to give quick shape context in the wizard. */
enum class RaptorFamily(val label: String) {
    EAGLE("Eagle"),
    BUZZARD("Buzzard"),
    KITE("Kite"),
    HARRIER("Harrier"),
    FALCON("Falcon"),
    ACCIPITER("Sparrowhawk / Goshawk"),
    VULTURE("Vulture"),
    OWL("Owl"),
    OSPREY("Osprey"),
    SECRETARYBIRD("Secretarybird"),
}

enum class SizeCategory(val label: String, val wingspanHint: String) {
    SMALL("Small", "roughly pigeon to crow sized, under 90 cm wingspan"),
    MEDIUM("Medium", "roughly crow to buzzard sized, 90-130 cm wingspan"),
    LARGE("Large", "large raptor, 130-190 cm wingspan"),
    VERY_LARGE("Very large", "vulture or big eagle sized, over 190 cm wingspan"),
}

enum class ActivityPeriod(val label: String) {
    DIURNAL("Active in daytime"),
    NOCTURNAL("Active at night"),
    CREPUSCULAR("Active at dawn/dusk"),
}

enum class Habitat(val label: String) {
    OPEN_GRASSLAND("Open grassland / veld / farmland"),
    WOODLAND("Woodland / savanna"),
    FOREST("Forest / dense bush"),
    WETLAND("Wetland / river / dam"),
    URBAN("Urban / suburban"),
    MOUNTAIN_CLIFF("Mountains / cliffs / escarpment"),
    COASTAL("Coastal"),
}

enum class FlightStyle(val label: String, val description: String) {
    FLAT_SOARING("Soars on flat, board-like wings", "Wings held flat and level while circling on thermals"),
    DIHEDRAL_SOARING("Soars in a shallow V (dihedral)", "Wings raised slightly above horizontal in a shallow V"),
    FAST_FLAP_GLIDE("Fast, powerful flap-flap-glide", "Rapid, direct flight with bursts of speed"),
    HOVERING("Hovers in place", "Holds position in the air while scanning the ground"),
    HEAVY_FLAPPING("Slow, heavy wingbeats", "Laboured, deep wingbeats typical of a heavy-bodied bird"),
    KETTLE_SOARING("Circles in groups (kettles) at height", "Often seen soaring in loose groups very high up"),
    LOW_QUARTERING("Low, slow quartering over ground", "Flies low and slow back and forth scanning the ground, wings raised in a V"),
    SILENT_FOREST_FLIGHT("Fast, agile flight through cover", "Quick, twisting flight through trees or thick bush"),
}

enum class ColorPattern(val label: String) {
    DARK_OVERALL("Mostly dark brown or black"),
    BROWN_MOTTLED("Brown and mottled/streaky"),
    PALE_UNDERSIDE("Pale or white underneath"),
    GREY("Grey overall"),
    RUFOUS_CHESTNUT("Rufous / chestnut tones"),
    BARE_HEAD("Bald or bare-skinned head"),
    BLACK_AND_WHITE("Bold black and white contrast"),
}

enum class KeyFeature(val label: String) {
    CREST("Head crest or crown feathers"),
    BARE_COLOURED_FACE("Bare brightly coloured face/facial skin"),
    LONG_LEGS("Very long legs, often seen walking"),
    FORKED_TAIL("Forked tail"),
    BANDED_TAIL("Strongly banded tail"),
    WHITE_RUMP("White rump patch"),
    DARK_CARPAL_PATCH("Dark patch at the wrist (carpal) on underwing"),
    FACIAL_DISC("Owl-like facial disc"),
    EAR_TUFTS("Ear tufts"),
    WHITE_HEAD_OR_CHEST("Contrasting white head or chest"),
    HOOK_BILL_LARGE("Very large, heavy hooked bill"),
    RED_OR_ORANGE_EYE("Bright red or orange eye"),
    YELLOW_LEGS("Bright yellow legs/feet"),
    BLACK_SHOULDER_PATCH("Black patch on shoulder/wing"),
    RUFOUS_CROWN("Rufous/reddish crown or nape"),
}
