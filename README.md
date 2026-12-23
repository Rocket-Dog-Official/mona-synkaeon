# mona on Evolution X: personal work

Everything that turns the Evolution X source into the ROM for the Motorola
moto g stylus - 2025 (`mona`). Keep this repository **private**.

Based on Evolution X `cnb` (Android 17). `source-versions.xml` has the exact
version of every project it was saved from.

## What is here

| Path | Contents |
| --- | --- |
| `patches/` | Changes to projects that belong to Evolution X or LineageOS. `LIST` names the version each was made for |
| `tree/` | Folders that are only ours, in their place in the source |
| `local_manifests/mona.xml` | The extra projects to sync for mona |
| `left-out.sha256` | Checksums of the files that are not here |
| `save.sh` | Refreshes this folder from the source |
| `restore.sh` | Puts the work back into a source folder |

How the ROM works, how to flash it and what each change is for is described in
`device/motorola/mona/README-evolution.md` (inside
`patches/device_motorola_mona.patch`, or in the source after restoring).

## What is not here

| Files | Why | Where to get them |
| --- | --- | --- |
| `vendor/evolution-priv/keys/` | Signing keys. **Never upload them** | Your private backup |
| Modem backup | Unique to one phone. **Never upload it** | Your private backup |
| `mona-stock/*.img`, `mona-stock/Image` | Motorola's, and too large | Firmware `W1VAS36.62-22-26-7-2-5`; see `mona-stock/README.md` |
| `vendor/motorola/mona-ims/` | Motorola's calling files | Made by `mona-ims/extract-files.py` from the same firmware |
| `mona-su/Image`, `mona-su/KernelSU-Next.apk` | Other people's downloads | See `mona-su/README.md` |

## Saving after a change

    ./save.sh
    git add -A
    git status
    git commit -m "Describe the change"

`save.sh` only reads the source, and stops if it finds something that looks like
a private key.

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
