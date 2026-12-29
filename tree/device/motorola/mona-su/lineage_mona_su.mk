#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#

# Personal version of lineage_mona with root: same ROM, different kernel, plus
# the KernelSU Next manager. Nothing outside this directory refers to it.

# Its own update file: Synkaeon's would replace the kernel and remove root. This has
# to come first.
MONA_OTA_NAME := su

$(call inherit-product, device/motorola/mona/lineage_mona.mk)

# Kernel with KernelSU Next and SUSFS (WildKernels). BoardConfig.mk uses the
# stock one when this is not set.
TARGET_PREBUILT_KERNEL := device/motorola/mona-su/Image

PRODUCT_PACKAGES += \
    mona_su_manager_apk \
    mona_su_setup

PRODUCT_NAME := lineage_mona_su
PRODUCT_DEVICE := mona
