# InviteCraft — Task Tracker

| ID | Task | Priority | Status | Verification/blocker |
|---|---|---:|---|---|
| DOC-001 | Six coordinated planning docs | P0 | Complete | All six files committed and read back from GitHub |
| DOC-002 | Project control files | P0 | Complete | TASK.md, MEMORY.md and CHANGELOG.md committed and read back |
| IMP-001 | Inspect repository and Android toolchain | P0 | In progress | GitHub repo/read access verified; JDK 21 present; Android SDK, Gradle and ADB not detected in current runtime |
| IMP-002 | Android Kotlin/Compose scaffold | P0 | Blocked | Cannot run Gradle/build verification without Android SDK and Gradle toolchain |
| IMP-003 | Domain models and validation | P0 | Planned | TDD unit tests required |
| IMP-004 | Navigation and design system | P0 | Planned | Compose UI tests required |
| IMP-005 | Original template catalogue | P0 | Planned | Asset provenance required |
| IMP-006 | Event details and local persistence | P0 | Planned | Room tests required |
| IMP-007 | Editor state and undo/redo | P0 | Planned | State/history tests required |
| IMP-008 | Photo Picker and deterministic renderer | P0 | Planned | Devanagari rendering tests required |
| IMP-009 | PNG/JPG export and sharing | P0 | Planned | Export decode/share verification required |
| IMP-010 | My Designs, accessibility and E2E | P0 | Planned | Device/emulator test required |

## Current blocker
Current execution container has JDK 21 but no ANDROID_HOME/ANDROID_SDK_ROOT, Gradle executable or ADB. Do not claim Android compilation or tests. Obtain/configure an Android SDK and Gradle wrapper/build environment before implementation verification.
