# InviteCraft — Task Tracker

| ID | Task | Priority | Status | Verification/blocker |
|---|---|---:|---|---|
| DOC-001 | Six coordinated planning docs | P0 | Complete | All six files committed and read back from GitHub |
| DOC-002 | Project control files | P0 | Complete | TASK.md, MEMORY.md and CHANGELOG.md committed and read back |
| IMP-001 | Inspect repository and toolchain | P0 | Complete | Repo inspected; JDK 21 local; Android SDK/Gradle/ADB absent |
| IMP-002 | Android scaffold, Home UI and CI | P0 | In progress | AI Studio Home experience adapted into existing app; fresh CI verification pending |
| IMP-003 | Domain models and validation | P0 | Implemented, verification pending | InvitationTitleValidator added for existing blank/Hindi/English/60-character tests; prior CI showed expected RED |
| IMP-004 | Home, occasion navigation and design system | P0 | In progress | Home, 7 occasions, My Designs/Settings placeholders and back handling added; CI pending |
| IMP-005 | Original template catalogue | P0 | Planned | Asset provenance required |
| IMP-006 | Event details and local persistence | P0 | Planned | Room tests required |
| IMP-007 | Editor state and undo/redo | P0 | Planned | State/history tests required |
| IMP-008 | Photo Picker and deterministic renderer | P0 | Planned | Devanagari rendering tests required |
| IMP-009 | PNG/JPG export and sharing | P0 | Planned | Export decode/share verification required |
| IMP-010 | My Designs, accessibility and E2E | P0 | Planned | Device/emulator test required |

## Current blockers
- Local runtime lacks Android SDK, Gradle and ADB.
- Latest observed CI run #8 failed because InvitationTitleValidator had not yet been implemented; SDK and Gradle setup succeeded. Verify the new commit with a fresh run.
- Validator implementation intentionally waits for observed failing test (TDD).
