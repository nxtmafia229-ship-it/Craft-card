# InviteCraft — Task Tracker

| ID | Task | Priority | Status | Verification/blocker |
|---|---|---:|---|---|
| DOC-001 | Six coordinated planning docs | P0 | Complete | All six planning files committed and read back |
| DOC-002 | Project control files | P0 | Complete | TASK.md, MEMORY.md and CHANGELOG.md committed |
| IMP-001 | Inspect repository/toolchain | P0 | Complete | Local Android SDK/Gradle/ADB absent |
| IMP-002 | Android scaffold, Home UI and CI | P0 | In progress | GitHub Actions SDK/Gradle setup works; new run required |
| IMP-003 | Domain models and validation | P0 | Implemented | Awaiting full CI run |
| IMP-004 | Home and occasion navigation | P0 | Implemented | Seven occasions route to filtered gallery |
| IMP-005 | Template catalogue and gallery | P0 | Implemented (prototype) | 14 templates, 2 per occasion; search, style filters, free/premium labels and preview |
| IMP-006 | Event details and local persistence | P0 | Not complete | Event details/editor flow and Room persistence remain |
| IMP-007 | Editor state and undo/redo | P0 | Planned | Tests and implementation required |
| IMP-008 | Photo Picker and renderer | P0 | Planned | Devanagari rendering tests required |
| IMP-009 | PNG/JPG export and sharing | P0 | Planned | Export/share verification required |
| IMP-010 | My Designs, accessibility and E2E | P0 | Planned | Persistence and device tests required |

## Current blockers
- Local environment has no Android SDK, Gradle or ADB. Use GitHub Actions for build/test.
- CI run 50795413639 failed at test compilation because InvitationTemplateCatalog did not exist; this was the expected RED result before implementation.
- Catalogue UI currently uses Compose-rendered gradient/card artwork. A generated ornate wedding artwork file exists outside the repository and has not been integrated into the APK.
- No completed editor, Room persistence, image export, or release APK claim.
