# InviteCraft — Implementation Plan

**Scope:** P0 Android MVP. P1 video and P2 AI excluded from this implementation phase.

| ID | Task | Dependency | Output and verification | Status |
|---|---|---|---|---|
| IMP-001 | Inspect repository/toolchain | None | Repo tree and JDK/SDK/Gradle/device capability report | Complete |
| IMP-002 | Kotlin/Compose scaffold and Home UI | IMP-001 | Existing scaffold and adapted Home/occasion navigation; CI verification pending | In progress |
| IMP-003 | Domain models and validation | IMP-002 | Invitation title validator implemented; test run pending | In progress |
| IMP-004 | Home, occasion navigation and design system | IMP-002 | Home, seven occasions and My Designs/Settings placeholders added; verification pending | In progress |
| IMP-005 | Original template catalogue | IMP-004 | Original/licensed metadata and preview assets | Planned |
| IMP-006 | Event details and local persistence | IMP-003 | Room schema, repository and save/reopen/delete tests | Planned |
| IMP-007 | Editor operations/history | IMP-003 | Text/style/layer operations and undo/redo tests | Planned |
| IMP-008 | Photo Picker and renderer | IMP-005, IMP-007 | Deterministic preview/export and Devanagari tests | Planned |
| IMP-009 | PNG/JPG export and sharing | IMP-008 | Valid image files and verified Sharesheet URI | Planned |
| IMP-010 | My Designs, accessibility and E2E | IMP-006, IMP-009 | Core journey and accessibility checks | Planned |

## Verification gates
Unit tests for models, validation, persistence and editor history; Compose navigation/UI tests; Hindi/English renderer tests; lint; actual debug build; manual export/share checks on device/emulator. No APK/release claim until a real artifact is built and verified.

## Risks and rollback
Complex-script mismatch: centralise rendering and test early. Large photos: sampled decode and bounded bitmaps. Missing SDK: report blocker, never fabricate build results. Unlicensed assets: exclude. Use reviewable commits and revert feature commits rather than rewriting history.

## Definition of done
All P0 acceptance criteria implemented, automated tests actually run and passing, debug build verified, core journey manually exercised, privacy/permission review complete and docs reflect shipped behaviour.
