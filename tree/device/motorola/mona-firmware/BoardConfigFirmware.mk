#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#

# Firmware partitions that an update also writes, always to the slot not in use.
# The images are listed in Android.mk.
AB_OTA_PARTITIONS += \
    abl \
    aop \
    aop_config \
    bluetooth \
    cpucp \
    devcfg \
    dsp \
    fsg \
    hyp \
    keymaster \
    logo \
    modem \
    prov \
    qupfw \
    shrm \
    storsec \
    tz \
    uefi \
    uefisecapp \
    xbl \
    xbl_config \
    xbl_ramdump
