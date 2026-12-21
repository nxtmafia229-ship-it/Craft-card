# InviteCraft — Project Memory

## Product decisions
- India-first Android invitation-card creator with Hindi, English and bilingual content.
- Original implementation, UI and assets; do not copy proprietary code/artwork from the reference APK.
- P0: occasion selection, template gallery, event details, editor, local drafts, preview, PNG/JPG export, share and My Designs.
- PDF export is conditional on rendering validation.
- P1: animated/video templates and MP4 export. P2: AI wording/layout suggestions after privacy, quality and cost review.
- Local-first; no mandatory account, backend, social feed, payments or cloud sync in MVP.
- Use Android Photo Picker; avoid broad storage, contacts, location and microphone permissions.
- Proposed stack: Kotlin + Jetpack Compose; Room candidate for local drafts.

## Design direction
Modern Indian creative studio. Primary #5942A8; secondary #C69A45; background #FAF9F7; surface #FFFFFF; text #24212B; muted #77727E; error #C43D4B. 8dp spacing grid; 48dp targets; verify Devanagari shaping and asset/font licences.

## Repository and verified progress
- Repository: https://github.com/nxtmafia229-ship-it/Craft-card
- Default branch: main. Admin/push access confirmed.
- Six planning docs committed: docs/PRD.md, docs/TRD.md, docs/APP_FLOW.md, docs/UI_UX.md, docs/DATABASE_SCHEMA.md, docs/IMPLEMENTATION_PLAN.md.
- Control files committed: TASK.md, MEMORY.md and CHANGELOG.md.
- All nine files were fetched back successfully after commit.
- Initial PRD commit: 5113482f9edc7cd6a24dc91fe40376c750d78919.
- Current runtime recheck: Java 21 present; ANDROID_HOME and ANDROID_SDK_ROOT unset; Gradle and ADB executables not found.
- No Android source, build, APK or tests are claimed completed.
