# RaptorID

An Android app (Kotlin + Jetpack Compose) for distinguishing raptors — birds of
prey and owls — in the field. It ships with a curated field guide of 24
Southern African raptors and an identification wizard that narrows down the
species from what you observed (size, habitat, flight style, colouring, key
features).

## Why a rule-based wizard instead of photo recognition

A camera-based species classifier needs a trained image model and a labelled
photo dataset for every species. Neither was available to build in this
environment (no network access to fetch training data or pretrained
checkpoints, no GPU). Rather than ship a fake or non-functional "AI camera"
button, the identification feature here is a real, working field-guide
technique: the same size/shape/behaviour dichotomous-key approach birders
actually use, implemented as a scored questionnaire.

`IdentificationEngine` (see below) scores every raptor in the database against
whichever questions the user chooses to answer, gives partial credit for
partial matches, and ranks the results by confidence percentage. It's fully
covered by unit tests in `app/src/test/.../IdentificationEngineTest.kt`.

If real photo-based ID is wanted later, the natural next step is to add
CameraX + a TensorFlow Lite classifier trained on a labelled raptor photo
dataset, and blend its output with this same scoring engine (e.g. treat the
model's top-k predictions as another weighted "question").

## Project structure

- `data/` — `Raptor` model, the attribute enums (`RaptorFamily`, `SizeCategory`,
  `Habitat`, `FlightStyle`, `ColorPattern`, `KeyFeature`, `ActivityPeriod`),
  and `RaptorRepository`, the static field-guide database.
- `identify/` — `IdentificationQuestion` (the wizard steps),
  `IdentificationEngine` (the scoring algorithm), `IdentifyViewModel`.
- `ui/` — Compose screens (`IdentifyScreen`, `FieldGuideScreen`,
  `RaptorDetailScreen`, `CompareScreen`), shared components, and the app theme.
- `navigation/` — bottom-nav destinations and the `NavHost` graph.

## Region

The field guide currently covers **Southern African** raptors (24 species,
from Secretarybird and African Fish Eagle to Cape Vulture and Barn Owl). The
data model doesn't assume a region — adding species from elsewhere, or
splitting into region packs, is just adding more `Raptor` entries to
`RaptorRepository`.

## Building

This was built without access to the Android SDK or Google's Maven
repositories, so it has **not** been compiled or run here — there's no
substitute for opening it in Android Studio to verify a real build. To build:

1. Open the `RaptorID/` folder in Android Studio (Giraffe or newer).
2. Let it sync — it will resolve AGP 8.4.2, Kotlin 1.9.24, and Compose BOM
   2024.06.00 from Google's/Maven Central's repositories.
3. Run on a device/emulator with API 24+.

The Gradle wrapper (`./gradlew`) is included and pinned to Gradle 8.7.

To run the pure-logic unit tests once you have the SDK set up:

```
./gradlew test
```

## Known gaps / nice-to-haves

- No real photography — list/detail screens use a stylised silhouette icon
  instead of licensed reference photos.
- No legacy (pre-API 26) launcher icon raster fallback; only the adaptive
  vector icon is provided.
- Only 24 species are catalogued; easy to extend via `RaptorRepository`.
