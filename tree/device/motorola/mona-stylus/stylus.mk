#
# SPDX-FileCopyrightText: Evolution X
# SPDX-License-Identifier: Apache-2.0
#

# Moto Note (notes, sketches, the menu when the pen comes out, last known pen
# location) and Motorola's handwriting calculator. Skipped while the apps have
# not been extracted.
ifneq ($(wildcard device/motorola/mona-stylus/prebuilt/MotoStylus.apk),)
PRODUCT_PACKAGES += \
    HandwritingCalculator \
    MotoStylus
endif
