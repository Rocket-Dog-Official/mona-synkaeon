#!/bin/bash
# Puts the saved mona work back into an Evolution X source folder.
# Usage: ./restore.sh --check <source folder>    only shows what would happen
#        ./restore.sh <source folder>            applies it
# It never overwrites a file that is different: it reports it instead.
set -euo pipefail
CHECK=
[ "${1:-}" != --check ] || { CHECK=1; shift; }
HERE=$(cd "$(dirname "$0")" && pwd)
[ $# -eq 1 ] && [ -f "$1/build/envsetup.sh" ] || { echo "Usage: $0 [--check] <Evolution X source folder>"; exit 1; }
DEST=$(realpath "$1")
problems=0

while read -r project patch base; do
    file="$HERE/patches/$patch"
    if [ ! -d "$DEST/$project" ]; then
        echo "MISSING   $project (copy local_manifests/mona.xml and sync first)"; problems=1
    elif git -C "$DEST/$project" apply --check -R "$file" 2>/dev/null; then
        echo "already   $project"
    elif git -C "$DEST/$project" apply --check "$file" 2>/dev/null; then
        [ -n "$CHECK" ] || git -C "$DEST/$project" apply --whitespace=nowarn "$file"
        echo "ok        $project"
    else
        echo "CONFLICT  $project (made for ${base:0:12}): apply patches/$patch by hand"; problems=1
    fi
done < "$HERE/patches/LIST"

cd "$HERE/tree"
while IFS= read -r -d '' f; do
    if [ ! -e "$DEST/$f" ]; then
        [ -n "$CHECK" ] || { mkdir -p "$DEST/$(dirname "$f")"; cp -p "$f" "$DEST/$f"; }
        echo "ok        $f"
    elif ! cmp -s "$f" "$DEST/$f"; then
        echo "DIFFERENT $f (left alone)"; problems=1
    fi
done < <(find . -type f -printf '%P\0' | sort -z)

echo
echo "Still to add by hand (see README.md):"
missing=$(cd "$DEST" && sha256sum -c "$HERE/left-out.sha256" 2>/dev/null | grep -v ': OK$' |
    sed 's/: FAILED open or read$/ (missing)/; s/: FAILED$/ (different version)/' || true)
[ -z "$missing" ] || sed 's/^/  /' <<< "$missing"
[ -f "$DEST/vendor/evolution-priv/keys/keys.mk" ] ||
    { echo "  signing keys, from your private backup"; missing=1; }
[ -n "$missing" ] || echo "  nothing, all present"
exit $problems
