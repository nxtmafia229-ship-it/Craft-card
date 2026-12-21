# InviteCraft — Project Memory

## Product decisions
- India-first Android invitation creator with Hindi, English and bilingual content.
- Original implementation and artwork; do not copy proprietary code or art from the reference APK.
- P0: occasion selection, gallery, event details, editor, local drafts, preview, PNG/JPG export, sharing and My Designs.
- Local-first; no mandatory account, backend, social feed, payments or cloud sync.
- Android Photo Picker; avoid broad storage, contacts, location and microphone permissions.
- Kotlin + Jetpack Compose; Room candidate for local drafts.

## Design direction
Modern Indian creative studio. Primary #5942A8; secondary #C69A45; background #FAF9F7; surface #FFFFFF; text #24212B; muted #77727E; error #C43D4B. 8dp grid; 48dp targets; verify Devanagari shaping and font licences.

## Repository state
- Repository: https://github.com/nxtmafia229-ship-it/Craft-card
- Feature branch: feat/android-p0-scaffold.
- Six planning documents and project control files committed.
- Implemented Home UI, seven occasion choices, 14 template metadata entries (two per occasion), searchable/filterable gallery and template preview.
- Catalogue acceptance tests were observed RED because implementation was missing; catalogue has now been added. A fresh CI run is required to prove GREEN and build the APK.
- Gallery visuals currently use native Compose gradients and editable text layers; generated AI wedding art is not yet committed or bundled.
- Event details, real editor, local persistence, image export/share and release readiness remain incomplete.
- Local runtime lacks Android SDK, Gradle and ADB; no local build success is claimed.
