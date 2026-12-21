# InviteCraft — Product Requirements Document

**Status:** Approved product direction; implementation not yet started.
**Platform:** Android. **Audience:** India-first Hindi, English and bilingual users.

## Product
InviteCraft is a local-first invitation-card creator. Users choose an occasion, select an original template, enter event details, customise the card, preview it, export an image and share it.

## MVP (P0)
| ID | Feature | Acceptance criteria |
|---|---|---|
| F-001 | Occasion selection | Wedding, birthday, festival and custom-event choices. |
| F-002 | Template gallery | Occasion-filtered original templates with previews. |
| F-003 | Event details | Required fields validated; optional fields supported. |
| F-004 | Editor | Edit text, font, colour, background, photo, stickers and layers; undo/redo. |
| F-005 | Preview | Reflects the current document state. |
| F-006 | Local drafts | Save, reopen and delete drafts on-device. |
| F-007 | Export | Valid PNG/JPG output. |
| F-008 | Share | Android Sharesheet with a content URI. |
| F-009 | My Designs | List, reopen and delete drafts. |
| F-010 | PDF | Conditional; include only after rendering validation. |

Later: P1 animated/video templates and MP4; P2 AI wording/layout suggestions after privacy, quality and cost review.

## Non-goals
No mandatory account, backend, social feed, payments, cloud sync, collaboration, contacts or location access in MVP.

## UX and quality
Guided flow: Home → Occasion → Template → Details → Editor → Preview/Export → Share. Preserve drafts through lifecycle changes; provide empty, loading and failure states. Support Hindi/English/mixed content and test Devanagari matras and conjuncts. Provide accessible labels and practical 48dp touch targets.

## Privacy
Local-first. Use Android Photo Picker; avoid broad storage, contacts, location and microphone permissions. Do not upload invitation content in MVP.

## Risks
Use only original or licensed artwork/fonts. Verify Android SDK and dependency compatibility before implementation. No market-size or conversion claims are made without research evidence.
