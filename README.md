# mona on Synkaeon: personal work

Everything that turns the Synkaeon source into the ROM for the Motorola
moto g stylus - 2025 (`mona`).

Based on Synkaeon `cnb` (Android 17 QPR2). Until 2026-12-28 this was Evolution X and has since been forked to Synkeon. `source-versions.xml` has the exact
version of every project it was saved from.

## What is here

| Path | Contents |
| --- | --- |
| `patches/` | Changes to projects that belong to Synkaeon or LineageOS. `LIST` names the version each was made for |
| `patches-cnb-q2/` | Patches that need a different version on QPR2 |
| `tree/` | Folders that are only ours, in their place in the source |
| `local_manifests/mona.xml` | The extra projects to sync for mona |
| `left-out.sha256` | Checksums of the files that are not here |
| [`CREDITS.md`](CREDITS.md) | Every source, author and license the ROM is built from |
| `save.sh` | Refreshes this folder from the source |
| `restore.sh` | Puts the work back into a source folder |
