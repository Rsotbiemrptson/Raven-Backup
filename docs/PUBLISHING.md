# Publishing Raven Backup

Repository: [Rsotbiemrptson/RavenBackup](https://github.com/Rsotbiemrptson/Raven-Backup).

For each release:

1. Update the Android version, changelog, setup instructions and test evidence. Build with the preserved release signing identity and verify the signed APK on a supported device.
2. Put the tested APK, SHA256SUMS.txt, LICENSE, signing fingerprint and release notes under `releases/vVERSION/`. Keep the matching source, resources and build scripts in the same commit. Preserve previous releases in Git history and GitHub Releases.
3. Commit and push to `main`, tag the matching commit `vVERSION`, then create a regular GitHub **release** using that version's release notes. Attach the APK, checksum and LICENSE. GitHub automatically supplies source archives for the tag.
4. Keep setup steps and limitations prominent. The APK remains experimental and device-specific. Copying app files does not recover Android Keystore keys or Play entitlement.
5. Never upload private signing keys, passwords, personal backups, raw device logs or generated fixture APKs. Publish only this curated source tree and approved release assets, not the whole development workspace.

The current version is **1.8.3**. Its installation and factory-reset guides explain selecting the folder, allowing storage access, optionally allowing App sizes access or skipping it, pressing **Run checks**, waiting for **Done**, then pressing **Continue**. Existing verified installations keep their settings when updated with the same signing identity.

GitHub upload requires repository write access. Configure Git authentication on the publishing computer; credentials must not be embedded in source or scripts. Retain the original release keystore privately for compatible future updates.

For 1.8.3, publish version code 41 with SHA-256 `0e411ff66b18ed2cc793fc71b37587923935a228c00e14ce16d2dcf9a0424445`, matching its installed artifact and tagged source. Runtime testing was explicitly skipped at the owner's request; use the shared publisher's exact-hash owner override rather than a passing device-acceptance record. Build/signature and installation integrity do not establish runtime acceptance. Keep 1.8.2 as the local tested rollback. Preserve dependencies, artwork inputs and setup/encryption instructions, and compare all three source archives by file contents against the tag.
