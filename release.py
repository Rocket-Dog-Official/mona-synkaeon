#!/usr/bin/env python3
# Offers the ROM that was just built to phones, through the updater app.
#
# 1. Upload the ZIP from out/target/product/mona to a file host.
# 2. Write what is new in a text file, a few short lines.
# 3. Run: ./release.py <direct https link to the ZIP> <text file>
# 4. Commit and push ota/. Phones are offered the update a few minutes later.
#
# It checks the build and the uploaded file, then writes ota/<name>.json and
# ota/changelogs/mona.txt. It never uploads, commits or pushes anything.
import argparse
import hashlib
import json
import re
import ssl
import sys
import urllib.error
import urllib.request
import zipfile
from pathlib import Path

HERE = Path(__file__).resolve().parent
# Must match MONA_OTA_NAME in the makefile of each product.
NAMES = {"lineage_mona": "mona", "lineage_mona_vanilla": "vanilla", "lineage_mona_su": "su"}
MAINTAINER = "Rocket Dog"


def stop(message):
    sys.exit(f"\nSTOPPED: {message}\nNothing was changed.")


class HttpsOnly(urllib.request.HTTPRedirectHandler):
    """The updater refuses a redirect to anything but https."""

    def redirect_request(self, req, fp, code, msg, headers, newurl):
        if not newurl.startswith("https://"):
            stop(f"the link redirects to an address without https: {newurl}")
        return super().redirect_request(req, fp, code, msg, headers, newurl)


def fetch(url, start, end):
    """Read bytes start..end. Returns the data, whether ranges work, and the full size."""
    request = urllib.request.Request(url, headers={"Range": f"bytes={start}-{end}"})
    opener = urllib.request.build_opener(HttpsOnly)
    with opener.open(request, timeout=30) as reply:
        partial = reply.status == 206
        if "text/html" in reply.headers.get("Content-Type", ""):
            stop("the link opens a web page, not the file itself. Use a direct download link")
        if partial:
            size = reply.headers.get("Content-Range", "").rpartition("/")[2]
        else:
            size = reply.headers.get("Content-Length", "")
        # A host that ignores ranges sends the whole file: read only what is needed.
        data = reply.read(end - start + 1) if partial or start == 0 else b""
        return data, partial, int(size) if size.isdigit() else None


def check_upload(url, package):
    """Compare the start and the end of the uploaded file with the local one."""
    size = package.stat().st_size
    block = 64 * 1024
    with package.open("rb") as f:
        head = f.read(block)
        f.seek(size - block)
        tail = f.read(block)
    try:
        data, ranges, remote_size = fetch(url, 0, block - 1)
        if remote_size is not None and remote_size != size:
            stop(f"the uploaded file has {remote_size} bytes, but the ZIP has {size}. "
                 "Wrong file, or the upload is not complete")
        if data != head:
            stop("the uploaded file is not this ZIP")
        if ranges and fetch(url, size - block, size - 1)[0] != tail:
            stop("the end of the uploaded file is different. Upload it again")
    except (urllib.error.URLError, ssl.SSLError, TimeoutError, OSError) as e:
        stop(f"the link does not work: {e}")
    return ranges


def main():
    parser = argparse.ArgumentParser(description="Offer the built ROM through the updater app.")
    parser.add_argument("url", help="direct https link to the uploaded ZIP")
    parser.add_argument("changelog", type=Path, help="text file that says what is new")
    parser.add_argument("--source", type=Path, default=HERE.parent, help="source folder")
    args = parser.parse_args()

    if not re.fullmatch(r"https://[^\s\"'<>]+", args.url):
        stop("the link must start with https:// and have no spaces")
    try:
        changelog = args.changelog.read_text(encoding="utf-8").strip() + "\n"
    except (OSError, UnicodeDecodeError) as e:
        stop(f"cannot read the text file: {e}")
    if not changelog.strip():
        stop("the text file is empty")
    if len(changelog.encode()) > 200 * 1024:
        stop("the text file is too long for the updater")

    out = args.source / "out/target/product/mona"
    try:
        entry = json.loads((out / "mona.json").read_text())["response"][0]
        config = (out / "previous_build_config.mk").read_text()
    except (OSError, ValueError, LookupError) as e:
        stop(f"no finished build in {out}: {e}")
    match = re.search(r"^PREVIOUS_BUILD_CONFIG := (\w+)-(\w+)$", config, re.M)
    if not match or match[1] not in NAMES:
        stop("cannot tell which product was built")
    product, variant = match.groups()
    if variant != "user" or entry["buildtype"] != "user":
        stop(f"this is a {variant} build. Only user builds are safe to give to phones")
    name = NAMES[product]

    # The build itself.
    package = out / entry["filename"]
    if not package.is_file():
        stop(f"missing: {package}")
    print(f"Build:  {package.name} ({product})")
    with zipfile.ZipFile(package) as z:
        metadata = dict(line.split("=", 1) for line in
                        z.read("META-INF/com/android/metadata").decode().splitlines() if "=" in line)
        certificate = z.read("META-INF/com/android/otacert")
    if metadata.get("pre-device") != "mona" or metadata.get("ota-type") != "AB":
        stop("this ZIP is not an update for mona")
    if metadata.get("post-timestamp") != str(entry["timestamp"]):
        stop("the ZIP and mona.json are from different builds")
    ours = args.source / "vendor/synkaeon-priv/keys/releasekey.x509.pem"
    try:
        if "".join(certificate.decode().split()) != "".join(ours.read_text().split()):
            stop("the ZIP is not signed with your release key, so phones would refuse it")
    except OSError as e:
        stop(f"cannot read the release certificate: {e}")

    target = HERE / "ota" / f"{name}.json"
    if target.exists():
        for old in json.loads(target.read_text())["response"]:
            if old["timestamp"] > entry["timestamp"]:
                stop(f"a newer build is already offered: {old['filename']}")

    print("Checking the ZIP (about 10 seconds) ...")
    with package.open("rb") as f:
        if hashlib.file_digest(f, "sha256").hexdigest() != entry["sha256"]:
            stop("the ZIP is damaged: its checksum does not match")
    print("Checking the uploaded file ...")
    ranges = check_upload(args.url, package)

    update = {
        "maintainer": MAINTAINER,
        "filename": package.name,
        "download": args.url,
        "timestamp": entry["timestamp"],
        "sha256": entry["sha256"],
        "size": entry["size"],
        "version": entry["version"],
        "buildtype": variant,
        "os_patch_level": metadata["post-security-patch-level"],
        "os_sdk_level": int(metadata["post-sdk-level"]),
    }
    if ranges:
        # Lets the updater install without storing the whole ZIP first.
        update["ota_property_files"] = metadata["ota-property-files"].strip()

    notes = HERE / "ota/changelogs/mona.txt"
    notes.parent.mkdir(parents=True, exist_ok=True)
    notes.write_text(changelog, encoding="utf-8")
    target.write_text(json.dumps({"response": [update]}, indent=2) + "\n")

    if not ranges:
        print("Note: this host cannot resume a download that was interrupted.")
    print(f"\nReady: ota/{name}.json and ota/changelogs/mona.txt")
    print(f"To offer it to phones, run these in {HERE}:")
    print("    git add ota")
    print(f'    git commit -m "Offer {package.stem}"')
    print("    git push")


if __name__ == "__main__":
    main()
