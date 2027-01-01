#!/bin/bash
# Copies the current mona work from the Synkaeon source into this folder.
# Usage: ./save.sh [source folder]     It never changes the source.
set -euo pipefail
SRC=$(realpath "${1:-/run/media/rocketdog/SSD/android/evox-mona}")
HERE=$(cd "$(dirname "$0")" && pwd)
[ -f "$SRC/build/envsetup.sh" ] || { echo "Not a Synkaeon source folder: $SRC"; exit 1; }

# Projects that belong to Synkaeon or LineageOS: saved as patches.
PROJECTS="bionic build/make device/motorola/mona device/motorola/sm6475-common
frameworks/base hardware/motorola packages/apps/CarrierConfig packages/apps/Settings packages/modules/Connectivity system/core
vendor/unbundled_google/packages/SettingsGoogle
vendor/unbundled_google/packages/SystemUIGoogle"
# Folders that are only ours: saved as files.
FOLDERS="device/motorola/mona-dolby device/motorola/mona-firmware device/motorola/mona-ims device/motorola/mona-stock device/motorola/mona-stylus
device/motorola/mona-su"
# Single files outside those folders. Never add anything from synkaeon-priv/keys.
FILES="kernel/motorola/.find-ignore vendor/synkaeon-priv/generate-keys.sh"
# Too large or copyrighted: only their checksums are saved.
SKIP=(! -name '*.img' ! -name '*.apk' ! -name Image ! -path '*/mona-stock/sepolicy/*'
      ! -path '*/mona-stock/qcrilNr.db')

TMP=$(mktemp -d)
trap 'rm -rf -- "${TMP:?}"' EXIT
mkdir -p "$TMP/patches" "$TMP/tree" "$TMP/local_manifests"

for p in $PROJECTS; do
    gitdir=$(git -C "$SRC/$p" rev-parse --absolute-git-dir)
    objects=$(realpath "$(git -C "$SRC/$p" rev-parse --path-format=absolute --git-path objects)")
    # A temporary index picks up new files without touching the project's own.
    mkdir -p "$TMP/objects"
    cp "$gitdir/index" "$TMP/index"
    (
        export GIT_INDEX_FILE="$TMP/index" GIT_OBJECT_DIRECTORY="$TMP/objects"
        export GIT_ALTERNATE_OBJECT_DIRECTORIES="$objects"
        git -C "$SRC/$p" add -A
        git -C "$SRC/$p" diff --cached --binary HEAD
    ) > "$TMP/patches/${p//\//_}.patch"
    [ -s "$TMP/patches/${p//\//_}.patch" ] || { rm "$TMP/patches/${p//\//_}.patch"; continue; }
    echo "$p ${p//\//_}.patch $(git -C "$SRC/$p" rev-parse HEAD)" >> "$TMP/patches/LIST"
done

cd "$SRC"
{
    find $FOLDERS -type f "${SKIP[@]}" -print0
    for f in $FILES; do [ ! -f "$f" ] || printf '%s\0' "$f"; done
} | while IFS= read -r -d '' f; do
    mkdir -p "$TMP/tree/$(dirname "$f")"
    cp -p "$f" "$TMP/tree/$f"
done
find device/motorola/mona-stock device/motorola/mona-stylus device/motorola/mona-su vendor/motorola/mona-firmware vendor/motorola/mona-ims -type f \
    \( -path 'vendor/*' -o -name '*.img' -o -name '*.apk' -o -name Image \
    -o -path '*/mona-stock/sepolicy/*' -o -path '*/mona-stock/qcrilNr.db' \) -print0 |
    sort -z | xargs -0 sha256sum > "$TMP/left-out.sha256"
cp .repo/local_manifests/mona.xml "$TMP/local_manifests/"
# The exact version of every project, to rebuild the same source later.
repo manifest -r -o "$TMP/source-versions.xml" >/dev/null 2>&1 ||
    { echo "Could not record the source versions. Nothing was saved."; exit 1; }

# Refuse to save anything that looks like a key.
if grep -rlE -e '-----BEGIN [A-Z ]*PRIVATE KEY' "$TMP/patches" "$TMP/tree" ||
   find "$TMP/tree" -name '*.pk8' -o -name '*.pem' | grep .; then
    echo "Stopped: the files above look like keys. Nothing was saved."
    exit 1
fi

for d in patches tree local_manifests left-out.sha256 source-versions.xml; do
    rm -rf -- "${HERE:?}/$d"
    cp -a "$TMP/$d" "$HERE/$d"
done
echo "Saved to $HERE. Review it with: git -C $HERE status"
