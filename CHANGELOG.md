# Changelog

## 2026-12-21
- Added six coordinated product/technical planning documents and TASK/MEMORY/CHANGELOG control files.
- Verified all nine planning/control files by fetching them back from GitHub.
- Created feature branch feat/android-p0-scaffold.
- Added Android Gradle Kotlin DSL scaffold, Compose launcher activity, manifest, validator test-first specification and Android GitHub Actions workflow.
- GitHub Actions run #1 (50763718794) observed queued; no build or test result claimed yet.
- Local runtime lacks Android SDK, Gradle and ADB; remote CI is being used to establish build/test capability.

- Reviewed the uploaded Google AI Studio project ZIP and identified incompatible namespace, app ID, SDK 37, AGP/Kotlin versions and unnecessary Firebase/Secrets wiring.
- Adapted the generated Home experience into the existing InviteCraft app scaffold: seven occasion choices, create flow, Home/My Designs/Settings navigation and placeholder destinations.
- Added InvitationTitleValidator for the existing blank-title, Hindi/English and 60-character tests.
- Excluded generated fonts pending licence/provenance verification. CI verification is pending; no APK or passing-build claim.
