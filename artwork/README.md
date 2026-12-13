# Approved Raven Backup artwork

The included layers derive from the owner-approved December 12 Raven template. `APPROVED-TEMPLATE.json` records its source hashes and the permitted feather/symbol regions. The Raven retains the approved 1254-square canvas, bounds, shading and placement. Only the bottom feather is Backup green (#64C895); the original Backup box is placed within the designated symbol region.

`raven-master-green.png` and `backup-symbol.png` compose the genuine transparent foreground. `launcher-tile.png` adds the approved solid rounded #1F2228 background only for launcher/repository artwork. Sidebar, About and setup use `raven_in_app.png` directly without the tile. UI accents do not recolor this identity.

App builds use committed precomposed resources. To regenerate those resources optionally install Pillow and run `python artwork/compose.py` from the source folder. No shared-workspace paths or template downloads are needed.
