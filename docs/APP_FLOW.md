# InviteCraft — App Flow

## Primary journey
S-001 Home → S-002 Occasion → S-003 Template gallery → S-004 Event details → S-005 Card editor → S-006 Preview/export → S-007 Share/save.

## Screen inventory
| ID | Screen | Purpose and main actions |
|---|---|---|
| S-001 | Home | Create invitation; recent drafts; My Designs; Settings. |
| S-002 | Occasion | Choose wedding, birthday, festival or custom. |
| S-003 | Template gallery | Browse, preview and select original templates. |
| S-004 | Event details | Enter required/optional event information; validate. |
| S-005 | Card editor | Edit text/style/photo/sticker/layers; undo/redo; save; preview. |
| S-006 | Preview/export | Review card; export PNG/JPG; return to editor. |
| S-007 | Share/save | Launch Android Sharesheet or return. |
| S-008 | My Designs | Open and delete local drafts with confirmation. |
| S-011 | Settings | Language preference, privacy and about information. |

S-009 AI Creation and S-010 Video Editor are later-phase screens, not MVP requirements.

## Action contracts
- Create invitation: navigate to S-002.
- Select template: store selection and continue to S-004.
- Continue: validate details, then navigate to S-005; otherwise show field-level errors.
- Undo/redo: restore previous/next meaningful document state; disabled when history is empty.
- Save draft: persist current document; surface persistence failures honestly.
- Preview: open S-006 with current document.
- Export: show progress and preserve editor state on failure.
- Share: launch Sharesheet with valid content URI.
- Delete: confirm, then remove draft and app-managed assets safely.

## Alternate and failure paths
Back navigation preserves valid input. Empty gallery results allow changing filters. Photo Picker cancellation leaves current image unchanged; denial does not block built-in templates. Draft/export/storage failures are retryable and must not discard the document. Process recreation restores the latest persisted draft where possible. No login or network gate exists in MVP.
