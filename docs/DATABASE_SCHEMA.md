# InviteCraft — Database Schema

## Storage decision
Local-only MVP. Room is the proposed structured store; image assets live in app-private files. No remote database, account identity, cloud sync or server-side RLS.

## Design entity
| Field | Type | Constraints |
|---|---|---|
| id | TEXT/UUID | Primary key, required |
| title | TEXT | Required, user-editable |
| occasion | TEXT | Required category value |
| templateId | TEXT | Required bundled-template catalogue ID |
| documentJson | TEXT | Required versioned editable document/layer serialisation |
| previewAssetPath | TEXT | Nullable app-private relative path |
| createdAt | INTEGER | Required epoch milliseconds |
| updatedAt | INTEGER | Required epoch milliseconds |

Index updatedAt for recent-first listing; optionally index occasion for filtering.

## Asset entity
| Field | Type | Constraints |
|---|---|---|
| id | TEXT/UUID | Primary key |
| designId | TEXT | Required foreign key to Design.id |
| relativePath | TEXT | Required app-private relative path |
| mimeType | TEXT | Required validated MIME type |
| createdAt | INTEGER | Required epoch milliseconds |

One Design has zero or more Assets. Delete related asset rows with the design; remove managed files after successful record deletion. Bundled templates are read-only catalogue data, not user-owned rows.

## Migrations and privacy
Version document serialisation. Validate on load; handle unknown optional fields defensively and show recoverable errors for unsupported versions. Use explicit Room migrations. Drafts remain on-device until user deletion/app-data clearing. Do not log event details. No cloud backup or sync is promised.
