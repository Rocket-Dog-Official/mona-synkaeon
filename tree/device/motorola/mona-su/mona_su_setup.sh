#!/system/bin/sh
#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#

# Installs the KernelSU Next manager once after a wipe. It is not reinstalled
# if the user removes it. A failed attempt is retried on the next boot.

APK=/product/etc/mona-su/KernelSU-Next.apk
DONE=/data/adb/.mona_su_manager_installed

[ -e "$DONE" ] && exit 0

if out=$(pm install --user 0 "$APK" 2>&1); then
    touch "$DONE"
    log -t mona_su "manager installed"
else
    log -p e -t mona_su "manager not installed: $out"
fi
