# InviteCraft — Task Tracker

| ID | Task | Priority | Status | Verification/blocker |
|---|---|---:|---|---|
| DOC-001 | Six coordinated planning docs | P0 | Complete | All six files committed and read back from GitHub |
| DOC-002 | Project control files | P0 | Complete | TASK.md, MEMORY.md and CHANGELOG.md committed and read back |
| IMP-001 | Inspect repository and toolchain | P0 | Complete | Repo inspected; JDK 21 local; Android SDK/Gradle/ADB absent |
| IMP-002 | Android project scaffold and CI | P0 | In progress | Compose scaffold and CI committed on feat/android-p0-scaffold; first CI run queued |
| IMP-003 | Domain models and validation | P0 | Test-first started | Validator tests committed before implementation; waiting for CI RED evidence |
| IMP-004 | Navigation and design system | P0 | Planned | Compose UI tests required |
| IMP-005 | Original template catalogue | P0 | Planned | Asset provenance required |
| IMP-006 | Event details and local persistence | P0 | Planned | Room tests required |
| IMP-007 | Editor state and undo/redo | P0 | Planned | State/history tests required |
| IMP-008 | Photo Picker and deterministic renderer | P0 | Planned | Devanagari rendering tests required |
| IMP-009 | PNG/JPG export and sharing | P0 | Planned | Export decode/share verification required |
| IMP-010 | My Designs, accessibility and E2E | P0 | Planned | Device/emulator test required |

## Current blockers
- Local runtime lacks Android SDK, Gradle and ADB.
- GitHub Actions run #1 is queued; do not claim test/build result until it completes.
- Validator implementation intentionally waits for observed failing test (TDD).
