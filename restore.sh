#!/bin/bash
# Puts the saved mona work back into an Evolution X source folder.
# Usage: ./restore.sh --check <source folder>    only shows what would happen
#        ./restore.sh <source folder>            applies it
#        ./restore.sh --undo <source folder>     takes our patches out of the Evolution X
#                                                projects, so that they can be synced
# It never overwrites a file that is different: it reports it instead.
set -euo pipefail
CHECK=
UNDO=
[ "${1:-}" != --check ] || { CHECK=1; shift; }
[ "${1:-}" != --undo ] || { UNDO=1; shift; }
HERE=$(cd "$(dirname "$0")" && pwd)
[ $# -eq 1 ] && [ -f "$1/build/envsetup.sh" ] || { echo "Usage: $0 [--check] <Evolution X source folder>"; exit 1; }
DEST=$(realpath "$1")
problems=0

if [ -n "$UNDO" ]; then
    [ -z "$(git -C "$HERE" status --porcelain)" ] ||
        { echo "Commit the changes in $HERE first. Nothing was changed."; exit 1; }
    # Our device projects stay as they are: their branch does not change.
    list=$(grep -vE '^(device|hardware)/motorola' "$HERE/patches/LIST")
    while read -r project patch base; do
        git -C "$DEST/$project" apply --check -R "$HERE/patches/$patch" 2>/dev/null ||
            { echo "$project differs from the backup: run save.sh and commit. Nothing was changed."; exit 1; }
    done <<< "$list"
    while read -r project patch base; do
        git -C "$DEST/$project" apply -R "$HERE/patches/$patch"
        if [ -z "$(git -C "$DEST/$project" status --porcelain)" ]; then
            echo "clean     $project"
        else
            echo "LEFT OVER $project has other changes that are not in the backup:"; problems=1
            git -C "$DEST/$project" status --short
        fi
    done <<< "$list"
    exit $problems
fi

while read -r project patch base; do
    file="$HERE/patches/$patch"
    if [ ! -d "$DEST/$project" ]; then
        echo "MISSING   $project (copy local_manifests/mona.xml and sync first)"; problems=1
    elif git -C "$DEST/$project" apply --check -R "$file" 2>/dev/null; then
        echo "already   $project"
    elif [ -f "$HERE/patches-cnb-q2/$patch" ] &&
         git -C "$DEST/$project" apply --check -R "$HERE/patches-cnb-q2/$patch" 2>/dev/null; then
        echo "already   $project (QPR2 version)"
    elif git -C "$DEST/$project" apply --check "$file" 2>/dev/null; then
        [ -n "$CHECK" ] || git -C "$DEST/$project" apply --whitespace=nowarn "$file"
        echo "ok        $project"
    elif [ -f "$HERE/patches-cnb-q2/$patch" ] &&
         git -C "$DEST/$project" apply --check "$HERE/patches-cnb-q2/$patch" 2>/dev/null; then
        [ -n "$CHECK" ] || git -C "$DEST/$project" apply --whitespace=nowarn "$HERE/patches-cnb-q2/$patch"
        echo "ok        $project (QPR2 version)"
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
