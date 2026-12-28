# mona on Synkaeon: personal work

Everything that turns the Synkaeon source into the ROM for the Motorola
moto g stylus - 2025 (`mona`). Keep this repository **private**.

Based on Synkaeon `cnb` (Android 17 QPR2). Until 2026-12-28 this was Evolution X. `source-versions.xml` has the exact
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

How the ROM works, how to flash it and what each change is for is described in
`device/motorola/mona/README-synkaeon.md` (inside
`patches/device_motorola_mona.patch`, or in the source after restoring).

## What is not here

| Files | Why | Where to get them |
| --- | --- | --- |
| `vendor/synkaeon-priv/keys/` | Signing keys. **Never upload them** | Your private backup |
| Modem backup | Unique to one phone. **Never upload it** | Your private backup |
| `mona-stock/*.img`, `mona-stock/Image`, `mona-stock/sepolicy/`, `mona-stock/qcrilNr.db` | Motorola's, and too large | Firmware `W1VAS36.62-22-26-7-2-5`; see `mona-stock/README.md` |
| `vendor/motorola/mona-ims/` | Motorola's calling files | Made by `mona-ims/extract-files.py` from the same firmware |
| `mona-stylus/prebuilt/*.apk` | Motorola's stylus apps | Made by `mona-stylus/extract.sh` from firmware `W1VAS36.62-22-16-18` |
| `mona-su/Image`, `mona-su/KernelSU-Next.apk` | Other people's downloads | See `mona-su/README.md` |

## Saving after a change

    ./save.sh
    git add -A
    git status
    git commit -m "Describe the change"

`save.sh` only reads the source, and stops if it finds something that looks like
a private key.

## Syncing newer versions

Keep a copy of the last good ROM ZIP outside `out/` first. Then, in the source:

    ./mona-evolution/save.sh                 # then commit
    ./mona-evolution/restore.sh --undo .     # stops if anything is not in the backup
    repo sync -c -j8 --no-tags --no-clone-bundle --force-sync
    ./mona-evolution/restore.sh --check .
    ./mona-evolution/restore.sh .

Never use `--force-checkout` or `--force-remove-dirty`: they delete our changes.

## Coming from Evolution X

Synkaeon is a renamed Evolution X. The differences that matter here:

- signing keys are read from `vendor/synkaeon-priv` (was `vendor/evolution-priv`)
- the build target is `m synk` (was `m evolution`)
- ccache is off unless `USE_CCACHE=1`; `device/motorola/mona/vendorsetup.sh` sets it
- the lock screen shortcut and round fingerprint blur fixes are upstream now, so
  they are no longer patches here

## Restoring, or moving to a new Android version

1. Copy `local_manifests/mona.xml` to `.repo/local_manifests/` and sync.
2. Run `./restore.sh --check <source folder>`. It changes nothing.
3. Run `./restore.sh <source folder>`. A patch that no longer fits is reported
   as `CONFLICT` and skipped; the others are applied. Files that differ are left
   alone.
4. Add the files listed under "What is not here".
5. Put the signing keys back **before building**. Without them the build uses the
   public Android keys, and the phone would need a wipe. Do not run
   `generate-keys.sh` instead: new keys are different keys.

## If this ever becomes public

Publish only the clean `lineage_mona` part, not `mona-su`, and none of Motorola's
files. Anyone who receives a build with the root kernel must also be able to get
that kernel's source (GPL).
