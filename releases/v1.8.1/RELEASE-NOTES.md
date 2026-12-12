Raven Backup 1.8.1 updates the shared Raven layout and appearance.

- Full-height sidebar in portrait and landscape, matching cards and sidebar, consistent toggle colors and two-column Advanced actions.
- Dark mode and Follow system controls, accent-outlined menus/popups and matching fixed About/license presentation.
- Color wheel, RGB sliders and numeric fields, hex/preview, approved other-app presets and draft-only Default. Cancel stays left; Default/Apply stay right. The sixth preset identity remains unconfirmed, so its slot is reserved.
- Generated build date and clearer locked-encrypted-backup wording.
- Corrected search-field tint, clipped portrait utility labels and picker buttons being covered by the keyboard.

The exact approved APK was checked on Odin 3/Android 15 in portrait and landscape, Light/Dark, Follow system, custom accent and keyboard states. This is a visual patch: backup/restore engines, encryption, schedules and archive formats are unchanged. Earlier 1.8.0 functional acceptance remains documented separately; a full functional suite was not rerun for 1.8.1. Other devices, revoked-permission transitions, alternate navigation modes/font scales and active guided-setup presentation remain unverified in this visual session.

Update by installing this same-signed APK over Raven Backup; do not uninstall first. Settings and folder permissions are retained. Finish active operations and resolve pending recovery before updating. After a factory reset, select the backup folder, allow required storage access, review contents, optionally allow app-size access or skip it, press Run checks and wait for Checks passed. Encrypted backups still require the original password; remembered passwords and Android Keystore keys do not survive a wipe.

The tested Odin OEM root backend remains the demonstrated option. Standard su/other manufacturers and Enforcing SELinux still need hardware acceptance. There are no incremental backup chains or arbitrary game-library capture. Keep an independent copy of backups before wiping.

[Install/update](https://github.com/Rsotbiemrptson/Raven-Backup/blob/v1.8.1/docs/INSTALL.md) · [Factory-reset setup](https://github.com/Rsotbiemrptson/Raven-Backup/blob/v1.8.1/docs/FACTORY-RESET.md) · [Usage](https://github.com/Rsotbiemrptson/Raven-Backup/blob/v1.8.1/docs/USAGE.md) · [Testing](https://github.com/Rsotbiemrptson/Raven-Backup/blob/v1.8.1/docs/TESTING.md)
