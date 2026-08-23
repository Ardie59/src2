package com.raptorid.app.data

/**
 * Static field-guide database of Southern African raptors (birds of prey and owls).
 * This is a curated reference set, not exhaustive — [RaptorFamily] and the other
 * attribute enums are designed so more species/regions can be added later without
 * changing the identification engine.
 */
object RaptorRepository {

    val all: List<Raptor> = listOf(
        Raptor(
            id = "secretarybird",
            commonName = "Secretarybird",
            scientificName = "Sagittarius serpentarius",
            family = RaptorFamily.SECRETARYBIRD,
            size = SizeCategory.VERY_LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.HEAVY_FLAPPING, FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.PALE_UNDERSIDE, ColorPattern.DARK_OVERALL),
            keyFeatures = setOf(KeyFeature.LONG_LEGS, KeyFeature.CREST, KeyFeature.BARE_COLOURED_FACE),
            summary = "Unmistakable: a huge, long-legged raptor that stalks grassland on foot hunting snakes " +
                "and other prey, with long crane-like legs and loose crest feathers on the head.",
        ),
        Raptor(
            id = "african_fish_eagle",
            commonName = "African Fish Eagle",
            scientificName = "Haliaeetus vocifer",
            family = RaptorFamily.EAGLE,
            size = SizeCategory.LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.WETLAND, Habitat.COASTAL),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.HEAVY_FLAPPING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(KeyFeature.WHITE_HEAD_OR_CHEST, KeyFeature.HOOK_BILL_LARGE),
            summary = "Always near water. Adults have a gleaming white head and chest, chestnut body, black wings, " +
                "and a loud, far-carrying yodelling call. Perches prominently on waterside trees.",
            similarSpecies = mapOf(
                "black_chested_snake_eagle" to "Snake Eagle has a white belly but a dark hood/breast, not white " +
                    "head and chest, and is found away from water too.",
            ),
        ),
        Raptor(
            id = "martial_eagle",
            commonName = "Martial Eagle",
            scientificName = "Polemaetus bellicosus",
            family = RaptorFamily.EAGLE,
            size = SizeCategory.VERY_LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.KETTLE_SOARING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(KeyFeature.CREST, KeyFeature.HOOK_BILL_LARGE),
            summary = "Africa's largest eagle. Dark brown above with a white, dark-spotted belly, a short shaggy " +
                "crest, and feathered legs. Soars very high on long, broad wings.",
            similarSpecies = mapOf(
                "tawny_eagle" to "Tawny Eagle is smaller, plainer tawny-brown overall without heavy dark spotting " +
                    "on a white belly.",
            ),
        ),
        Raptor(
            id = "verreauxs_eagle",
            commonName = "Verreaux's Eagle (Black Eagle)",
            scientificName = "Aquila verreauxii",
            family = RaptorFamily.EAGLE,
            size = SizeCategory.VERY_LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.MOUNTAIN_CLIFF),
            flightStyles = setOf(FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.BLACK_AND_WHITE),
            keyFeatures = setOf(KeyFeature.WHITE_RUMP),
            summary = "Almost entirely glossy black with a bold white rump/back patch and white 'windows' at the " +
                "base of the flight feathers. Tied closely to cliffs and mountains, often seen in pairs.",
        ),
        Raptor(
            id = "long_crested_eagle",
            commonName = "Long-crested Eagle",
            scientificName = "Lophaetus occipitalis",
            family = RaptorFamily.EAGLE,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.WOODLAND, Habitat.FOREST),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.HEAVY_FLAPPING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL),
            keyFeatures = setOf(KeyFeature.CREST, KeyFeature.WHITE_RUMP),
            summary = "A compact, all-dark eagle with a very long, floppy crest that is diagnostic. Often perches " +
                "upright on roadside poles and forest edges; flashes bold white wing patches in flight.",
        ),
        Raptor(
            id = "black_chested_snake_eagle",
            commonName = "Black-chested Snake Eagle",
            scientificName = "Circaetus pectoralis",
            family = RaptorFamily.EAGLE,
            size = SizeCategory.LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.HOVERING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(KeyFeature.RED_OR_ORANGE_EYE),
            summary = "A big-headed, owl-faced eagle with a dark chocolate hood/chest sharply cut off from a " +
                "gleaming white belly and underwings. Often hovers heavily while hunting snakes.",
        ),
        Raptor(
            id = "tawny_eagle",
            commonName = "Tawny Eagle",
            scientificName = "Aquila rapax",
            family = RaptorFamily.EAGLE,
            size = SizeCategory.LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.KETTLE_SOARING),
            colorPatterns = setOf(ColorPattern.RUFOUS_CHESTNUT, ColorPattern.BROWN_MOTTLED),
            keyFeatures = setOf(KeyFeature.HOOK_BILL_LARGE),
            summary = "A variably tawny-to-dark brown, plain-looking large eagle of open country. Often seen " +
                "scavenging at carcasses alongside vultures as well as hunting live prey.",
        ),
        Raptor(
            id = "jackal_buzzard",
            commonName = "Jackal Buzzard",
            scientificName = "Buteo rufofuscus",
            family = RaptorFamily.BUZZARD,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.MOUNTAIN_CLIFF, Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.DIHEDRAL_SOARING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.RUFOUS_CHESTNUT),
            keyFeatures = setOf(),
            summary = "A dark-backed buzzard with a rufous-red chest band and belly and a rufous tail, giving a " +
                "strikingly patterned underside in flight. Common on hills, escarpments and roadside poles.",
            similarSpecies = mapOf(
                "steppe_buzzard" to "Steppe Buzzard is a plainer, variable brown overall without the bold rufous " +
                    "chest band and tail, and is a non-breeding migrant (summer visitor).",
            ),
        ),
        Raptor(
            id = "steppe_buzzard",
            commonName = "Steppe Buzzard",
            scientificName = "Buteo buteo vulpinus",
            family = RaptorFamily.BUZZARD,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.DIHEDRAL_SOARING, FlightStyle.HOVERING),
            colorPatterns = setOf(ColorPattern.BROWN_MOTTLED),
            keyFeatures = setOf(KeyFeature.BANDED_TAIL),
            summary = "A stocky, broad-winged buzzard, highly variable in colour from pale to dark brown, with a " +
                "finely barred tail. A common non-breeding summer migrant, often perched on poles over open veld.",
        ),
        Raptor(
            id = "yellow_billed_kite",
            commonName = "Yellow-billed Kite",
            scientificName = "Milvus aegyptius",
            family = RaptorFamily.KITE,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.URBAN, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.FAST_FLAP_GLIDE),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL),
            keyFeatures = setOf(KeyFeature.FORKED_TAIL),
            summary = "An all-dark, buoyant flier with a distinctly forked, constantly twisting tail used for " +
                "steering. Common over towns, roads and open country, often scavenging.",
        ),
        Raptor(
            id = "black_shouldered_kite",
            commonName = "Black-shouldered Kite",
            scientificName = "Elanus caeruleus",
            family = RaptorFamily.KITE,
            size = SizeCategory.SMALL,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.HOVERING),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(KeyFeature.BLACK_SHOULDER_PATCH, KeyFeature.RED_OR_ORANGE_EYE),
            summary = "A small, pale grey-and-white kite with black shoulder patches and a red eye. Habitually " +
                "hovers on flickering wings over grass verges while hunting rodents, then drops straight down.",
        ),
        Raptor(
            id = "african_harrier_hawk",
            commonName = "African Harrier-Hawk (Gymnogene)",
            scientificName = "Polyboroides typus",
            family = RaptorFamily.ACCIPITER,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.WOODLAND, Habitat.FOREST, Habitat.URBAN),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.HEAVY_FLAPPING),
            colorPatterns = setOf(ColorPattern.GREY),
            keyFeatures = setOf(KeyFeature.BARE_COLOURED_FACE, KeyFeature.BANDED_TAIL),
            summary = "Grey overall with a bare yellow/pink face that flushes when excited, and double-jointed " +
                "legs used to reach into holes and weaver nests for chicks and insects. Broad wings, banded tail.",
        ),
        Raptor(
            id = "lanner_falcon",
            commonName = "Lanner Falcon",
            scientificName = "Falco biarmicus",
            family = RaptorFamily.FALCON,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.MOUNTAIN_CLIFF),
            flightStyles = setOf(FlightStyle.FAST_FLAP_GLIDE),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.RUFOUS_CHESTNUT),
            keyFeatures = setOf(KeyFeature.RUFOUS_CROWN),
            summary = "A powerful open-country falcon with a rufous crown and nape contrasting with a grey back " +
                "and pale, lightly marked underparts. Fast, direct flight; often hunts in pairs.",
            similarSpecies = mapOf(
                "peregrine_falcon" to "Peregrine has a full dark hood/moustache and a blue-grey (not rufous) " +
                    "crown, and heavier dark barring below.",
            ),
        ),
        Raptor(
            id = "peregrine_falcon",
            commonName = "Peregrine Falcon",
            scientificName = "Falco peregrinus",
            family = RaptorFamily.FALCON,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.MOUNTAIN_CLIFF, Habitat.URBAN, Habitat.COASTAL),
            flightStyles = setOf(FlightStyle.FAST_FLAP_GLIDE),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(),
            summary = "Blue-grey above with a bold dark hood and moustache stripe against a pale throat, and " +
                "fine dark barring below. The fastest bird in a hunting stoop; nests on cliffs and tall buildings.",
        ),
        Raptor(
            id = "rock_kestrel",
            commonName = "Rock Kestrel",
            scientificName = "Falco rupicolus",
            family = RaptorFamily.FALCON,
            size = SizeCategory.SMALL,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.MOUNTAIN_CLIFF, Habitat.URBAN),
            flightStyles = setOf(FlightStyle.HOVERING),
            colorPatterns = setOf(ColorPattern.RUFOUS_CHESTNUT, ColorPattern.BROWN_MOTTLED),
            keyFeatures = setOf(),
            summary = "A small, rufous, dark-spotted falcon that hunts by hovering on rapidly beating wings over " +
                "open ground before dropping onto insects and small rodents. Common on roadsides and cliffs.",
        ),
        Raptor(
            id = "black_sparrowhawk",
            commonName = "Black Sparrowhawk",
            scientificName = "Accipiter melanoleucus",
            family = RaptorFamily.ACCIPITER,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.FOREST, Habitat.WOODLAND, Habitat.URBAN),
            flightStyles = setOf(FlightStyle.SILENT_FOREST_FLIGHT, FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.BLACK_AND_WHITE),
            keyFeatures = setOf(KeyFeature.YELLOW_LEGS),
            summary = "A large accipiter that is either boldly black above and white below, or an all-black " +
                "morph. Short rounded wings and long tail for fast, agile pursuit through trees and gardens.",
            similarSpecies = mapOf(
                "african_goshawk" to "African Goshawk is smaller and grey-and-white/barred rather than sharply " +
                    "black-and-white, with a distinctive rising 'weeek weeek' call.",
            ),
        ),
        Raptor(
            id = "african_goshawk",
            commonName = "African Goshawk",
            scientificName = "Accipiter tachiro",
            family = RaptorFamily.ACCIPITER,
            size = SizeCategory.SMALL,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.FOREST, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.SILENT_FOREST_FLIGHT),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.BROWN_MOTTLED),
            keyFeatures = setOf(KeyFeature.RED_OR_ORANGE_EYE),
            summary = "A secretive, forest-dwelling hawk with short rounded wings and a long barred tail for " +
                "threading through cover. Males are grey above and finely barred below; often heard, not seen.",
        ),
        Raptor(
            id = "pale_chanting_goshawk",
            commonName = "Pale Chanting Goshawk",
            scientificName = "Melierax canorus",
            family = RaptorFamily.ACCIPITER,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.HEAVY_FLAPPING),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(KeyFeature.YELLOW_LEGS),
            summary = "A pale grey, long-legged hawk of arid open country, often seen perched upright on poles " +
                "or bushes, or running on the ground after prey flushed by vehicles. Bright orange-red legs.",
        ),
        Raptor(
            id = "african_marsh_harrier",
            commonName = "African Marsh Harrier",
            scientificName = "Circus ranivorus",
            family = RaptorFamily.HARRIER,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.WETLAND),
            flightStyles = setOf(FlightStyle.LOW_QUARTERING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.BROWN_MOTTLED),
            keyFeatures = setOf(),
            summary = "A slim, long-winged, long-tailed raptor of reedbeds and wetlands, seen flying low and slow " +
                "back and forth over reeds with wings raised in a shallow V while hunting.",
        ),
        Raptor(
            id = "osprey",
            commonName = "Osprey",
            scientificName = "Pandion haliaetus",
            family = RaptorFamily.OSPREY,
            size = SizeCategory.LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.WETLAND, Habitat.COASTAL),
            flightStyles = setOf(FlightStyle.HOVERING, FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.PALE_UNDERSIDE, ColorPattern.DARK_OVERALL),
            keyFeatures = setOf(KeyFeature.DARK_CARPAL_PATCH, KeyFeature.WHITE_HEAD_OR_CHEST),
            summary = "A white-headed fish specialist with a dark eye-stripe, white underparts and bent, gull-like " +
                "wings with dark carpal patches. Hovers over water before plunging feet-first for fish.",
        ),
        Raptor(
            id = "cape_vulture",
            commonName = "Cape Vulture",
            scientificName = "Gyps coprotheres",
            family = RaptorFamily.VULTURE,
            size = SizeCategory.VERY_LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.MOUNTAIN_CLIFF, Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.KETTLE_SOARING, FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.PALE_UNDERSIDE, ColorPattern.BARE_HEAD),
            keyFeatures = setOf(KeyFeature.BARE_COLOURED_FACE),
            summary = "A huge, pale creamy-buff vulture with darker flight feathers, a bare bluish head/neck, and " +
                "an orange eye. Breeds colonially on cliffs; endangered and a Southern African near-endemic.",
            similarSpecies = mapOf(
                "white_backed_vulture" to "White-backed Vulture is darker brown overall with a contrasting white " +
                    "back/rump visible in flight, and nests in trees rather than on cliffs.",
            ),
        ),
        Raptor(
            id = "white_backed_vulture",
            commonName = "White-backed Vulture",
            scientificName = "Gyps africanus",
            family = RaptorFamily.VULTURE,
            size = SizeCategory.VERY_LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.WOODLAND, Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.KETTLE_SOARING, FlightStyle.FLAT_SOARING),
            colorPatterns = setOf(ColorPattern.BROWN_MOTTLED, ColorPattern.BARE_HEAD),
            keyFeatures = setOf(KeyFeature.WHITE_RUMP, KeyFeature.BARE_COLOURED_FACE),
            summary = "A dark brown vulture with a whitish back/rump patch visible from above and a pale downy " +
                "ruff, nesting in large trees. The most widespread African Gyps vulture, now endangered.",
        ),
        Raptor(
            id = "lappet_faced_vulture",
            commonName = "Lappet-faced Vulture",
            scientificName = "Torgos tracheliotos",
            family = RaptorFamily.VULTURE,
            size = SizeCategory.VERY_LARGE,
            activityPeriod = ActivityPeriod.DIURNAL,
            habitats = setOf(Habitat.OPEN_GRASSLAND, Habitat.WOODLAND),
            flightStyles = setOf(FlightStyle.FLAT_SOARING, FlightStyle.KETTLE_SOARING),
            colorPatterns = setOf(ColorPattern.DARK_OVERALL, ColorPattern.BARE_HEAD),
            keyFeatures = setOf(KeyFeature.BARE_COLOURED_FACE, KeyFeature.HOOK_BILL_LARGE),
            summary = "The largest African vulture: dark overall with a massive pale bill and a bare, deeply " +
                "wrinkled pinkish-red head with folds ('lappets') of skin on the neck. Dominant at carcasses.",
        ),
        Raptor(
            id = "spotted_eagle_owl",
            commonName = "Spotted Eagle-Owl",
            scientificName = "Bubo africanus",
            family = RaptorFamily.OWL,
            size = SizeCategory.MEDIUM,
            activityPeriod = ActivityPeriod.NOCTURNAL,
            habitats = setOf(Habitat.URBAN, Habitat.WOODLAND, Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.SILENT_FOREST_FLIGHT),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.BROWN_MOTTLED),
            keyFeatures = setOf(KeyFeature.FACIAL_DISC, KeyFeature.EAR_TUFTS),
            summary = "The common medium-sized eagle-owl of gardens and open country, grey-brown and finely " +
                "vermiculated, with small ear tufts and yellow eyes. Frequently seen at dusk on roadsides.",
            similarSpecies = mapOf(
                "verreauxs_eagle_owl" to "Verreaux's Eagle-Owl is much larger with dark brown (not yellow) eyes " +
                    "and diagnostic bare pink eyelids.",
            ),
        ),
        Raptor(
            id = "verreauxs_eagle_owl",
            commonName = "Verreaux's Eagle-Owl (Giant Eagle-Owl)",
            scientificName = "Bubo lacteus",
            family = RaptorFamily.OWL,
            size = SizeCategory.LARGE,
            activityPeriod = ActivityPeriod.NOCTURNAL,
            habitats = setOf(Habitat.WOODLAND, Habitat.FOREST),
            flightStyles = setOf(FlightStyle.SILENT_FOREST_FLIGHT, FlightStyle.HEAVY_FLAPPING),
            colorPatterns = setOf(ColorPattern.GREY, ColorPattern.PALE_UNDERSIDE),
            keyFeatures = setOf(KeyFeature.FACIAL_DISC, KeyFeature.EAR_TUFTS),
            summary = "Africa's largest owl: pale grey with fine vermiculations, dark eyes, and distinctive bare " +
                "pink eyelids visible even at a distance. A powerful predator of riverine woodland.",
        ),
        Raptor(
            id = "barn_owl",
            commonName = "Barn Owl",
            scientificName = "Tyto alba",
            family = RaptorFamily.OWL,
            size = SizeCategory.SMALL,
            activityPeriod = ActivityPeriod.NOCTURNAL,
            habitats = setOf(Habitat.URBAN, Habitat.OPEN_GRASSLAND),
            flightStyles = setOf(FlightStyle.SILENT_FOREST_FLIGHT, FlightStyle.LOW_QUARTERING),
            colorPatterns = setOf(ColorPattern.PALE_UNDERSIDE, ColorPattern.RUFOUS_CHESTNUT),
            keyFeatures = setOf(KeyFeature.FACIAL_DISC),
            summary = "A pale, golden-buff-and-white owl with a heart-shaped white facial disc and dark eyes, no " +
                "ear tufts. Roosts in barns, roofs and silos; gives an eerie screeching call rather than a hoot.",
        ),
    )

    fun byId(id: String): Raptor? = all.firstOrNull { it.id == id }
}
