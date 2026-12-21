# InviteCraft — UI/UX Specification

## Visual direction
Modern Indian creative studio: clean editorial layouts with culturally relevant original templates. Create a distinct identity; do not reproduce proprietary UI, templates or assets from the reference APK.

## Design tokens
| Token | Value |
|---|---|
| Primary | #5942A8 |
| Secondary | #C69A45 |
| Background | #FAF9F7 |
| Surface | #FFFFFF |
| Main text | #24212B |
| Muted text | #77727E |
| Error | #C43D4B |

Use an 8dp spacing grid, restrained elevation, consistent rounded surfaces and 48dp interactive targets where practical. Validate contrast and add border/success/warning tokens during component implementation.

## Typography
Use system sans-serif for UI unless a licensed family is selected. Use appropriately licensed Devanagari-capable fonts for card content. Define display/title/body/label/caption roles and respect system font scaling. Verify matras, conjuncts, line wrapping and mixed Hindi/Latin text in preview and export.

## Screen guidance
- S-001 Home: prominent Create invitation action, occasion shortcuts, recent designs and first-use empty state.
- S-002 Occasion: accessible selectable tiles with clear selected state.
- S-003 Gallery: image-led grid, occasion context, loading and empty states.
- S-004 Details: labelled fields, required indicators and inline validation.
- S-005 Editor: central canvas, contextual controls, layer selection, undo/redo, save and preview.
- S-006 Preview/export: large preview, format selection, export progress/failure.
- S-007 Share/save: completion state and Sharesheet entry point.
- S-008 My Designs: draft grid/list, reopen and delete confirmation.
- S-011 Settings: language preference, privacy/about and app version.

## Accessibility and responsive behaviour
Provide TalkBack labels/state descriptions; do not rely on colour alone. Respect font scaling, display cutouts, keyboard insets and compact screens. Keep editor controls from obscuring critical canvas content. Test text contrast and touch target sizes.

## Asset governance
Create original template artwork/iconography or use assets with documented licences. Maintain a font/image licence register before release.
