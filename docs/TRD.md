# InviteCraft — Technical Requirements Document

**Status:** Proposed architecture; dependency versions require verification.

## Stack
Kotlin, Jetpack Compose, Gradle Kotlin DSL, Room candidate for structured local drafts, Android Photo Picker, Android Sharesheet and content URIs. Pin versions only after checking Android Gradle Plugin, Gradle and JDK compatibility.

## Architecture
- `app`: entry point, navigation and dependency wiring.
- `core:model`: occasion, template, event and design-document models.
- `core:design`: design tokens and reusable Compose components.
- `data`: Room entities/DAOs, repositories and local asset access.
- `feature:home`, `feature:templates`, `feature:eventdetails`, `feature:editor`, `feature:export`, `feature:designs`.

Keep domain rules independent of UI. No backend or remote API in MVP.

## Data flow
Occasion/template selection → event-detail validation → editable document → editor state updates → local persistence → deterministic rendering → PNG/JPG export → Sharesheet content URI.

## Rendering
Use one renderer for preview and export to minimise visual mismatch. Use Android text-layout APIs with complex-script shaping. Test Devanagari matras, conjuncts, punctuation, emoji and mixed scripts. Bound bitmap dimensions, sample large images, render off the main thread and handle cancellation/failure.

## Persistence
Store versioned document metadata in Room and managed image assets in app-private files. Use explicit migrations and defensive deserialisation. Recover the latest valid saved state after process recreation. Do not persist transient external content URIs as file paths.

## Privacy/security
No mandatory account, remote upload or analytics SDK in MVP. Use Photo Picker; share via FileProvider/content URI with temporary read access. Do not log invitation content. Validate imported image types.

## Verification
Recheck JDK, Android SDK, Gradle wrapper, emulator and ADB. Required checks: unit tests, Compose/UI tests where feasible, lint, debug build, export/share tests and accessibility checks. Earlier environment inspection found Java 21 but no Android SDK, Gradle wrapper/install, emulator or ADB; recheck before implementation. No build is claimed.

## Alternatives
Compose selected over XML Views for this new UI. Remote backend/cloud rendering excluded because core creation and export work locally.
