#!/bin/bash
# Gets Motorola's stylus apps out of an unpacked firmware folder.
# Usage: ./extract.sh <firmware folder> [scratch folder with 16 GB free]
# It only reads the firmware folder. The scratch folder must not exist yet.
set -euo pipefail
HERE=$(cd "$(dirname "$0")" && pwd)
TOP=$(cd "$HERE/../../.." && pwd)
BIN="$TOP/out/host/linux-x86/bin"
FW=$(realpath "${1:?Usage: $0 <firmware folder> [scratch folder]}")
WORK=${2:-$TOP/out/mona-stylus-extract}
[ -f "$FW/super.img_sparsechunk.0" ] || { echo "No super.img_sparsechunk files in $FW"; exit 1; }
[ ! -e "$WORK" ] || { echo "$WORK already exists"; exit 1; }
for t in simg2img lpunpack fsck.erofs; do
    [ -x "$BIN/$t" ] || { echo "$BIN/$t is missing: build the ROM once first"; exit 1; }
done

mkdir -p "$WORK"
WORK=$(realpath "$WORK")
trap 'rm -rf -- "${WORK:?}"' EXIT
mapfile -t chunks < <(ls -v "$FW"/super.img_sparsechunk.*)
"$BIN/simg2img" "${chunks[@]}" "$WORK/super.raw"
"$BIN/lpunpack" --partition=product_a "$WORK/super.raw" "$WORK"
rm "$WORK/super.raw"
"$BIN/fsck.erofs" --extract="$WORK/product" --no-preserve "$WORK/product_a.img" > /dev/null

mkdir -p "$HERE/prebuilt"
for app in priv-app/MotoStylus/MotoStylus.apk app/HandwritingCalculator/HandwritingCalculator.apk; do
    install -m 644 "$WORK/product/$app" "$HERE/prebuilt/"
done
cd "$HERE/prebuilt"
if [ -f SHA256SUMS ] && ! sha256sum -c SHA256SUMS; then
    echo "These are other versions than the tested ones. Check them before you build."
    exit 1
fi
