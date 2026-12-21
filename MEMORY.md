# InviteCraft — Project Memory

## Product decisions
- India-first Android invitation-card creator with Hindi, English and bilingual content.
- Original implementation, UI and assets; do not copy proprietary code/artwork from the reference APK.
- P0: occasion selection, template gallery, event details, editor, local drafts, preview, PNG/JPG export, share and My Designs.
- PDF export conditional on rendering validation; P1 video; P2 AI after privacy/quality/cost review.
- Local-first; no mandatory account, backend, social feed, payments or cloud sync in MVP.
- Android Photo Picker; avoid broad storage, contacts, location and microphone permissions.
- Kotlin + Jetpack Compose; Room candidate for local drafts.

## Design direction
Modern Indian creative studio. Primary #5942A8; secondary #C69A45; background #FAF9F7; surface #FFFFFF; text #24212B; muted #77727E; error #C43D4B. 8dp spacing grid; 48dp targets; verify Devanagari shaping and licences.

## Repository and verified progress
- Repository: https://github.com/nxtmafia229-ship-it/Craft-card
- Planning documents and project-control files committed to main.
- Feature branch: feat/android-p0-scaffold.
- Android scaffold committed on feature branch: Gradle Kotlin DSL config, Compose MainActivity, manifest, test-first validator test and GitHub Actions CI.
- CI run #1 (run ID 50763718794) was observed queued; no pass/fail result yet.
- Local runtime: Java 21 present; Android SDK, Gradle and ADB absent.
- No APK/build/test success claimed. Validator production implementation awaits observed RED test result per TDD.


## AI Studio Home UI integration (2026-12-21)
- Reviewed uploaded invitecraft-india.zip. It contains Compose Home UI, seven occasion categories, placeholder destinations, navigation chrome and a Robolectric Compose test.
- The generated project had a different namespace/applicationId, compile/target SDK 37, AGP 9.1.1/Kotlin 2.4.21 and unused Firebase/Secrets wiring. These were not imported into the existing project.
- Generated font files were excluded because font licence/provenance was not included in the ZIP. Existing app namespace/applicationId and SDK 35 remain authoritative.
- Adapted the Home experience into the existing com.invitecraft.app MainActivity with local state navigation and added the title validator required by the committed test contract.
- Remote CI verification is pending; no APK/build/test success claim until a new run completes.
