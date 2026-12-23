#!/usr/bin/env -S PYTHONPATH=../../../tools/extract-utils python3
#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#
# The IMS (VoLTE/VoNR) app for stage 1, which cannot use the full
# sm6475-common blob list. The fixups are copied from sm6475-common.
#
# WARNING: extract-utils moves and deletes images inside a source folder.
# Give it a copy of the needed files, never ../../../monastockdump itself.

from extract_utils.fixups_blob import (
    blob_fixup,
    blob_fixups_user_type,
)
from extract_utils.main import (
    ExtractUtils,
    ExtractUtilsModule,
)

blob_fixups: blob_fixups_user_type = {
    'system_ext/etc/permissions/moto-telephony.xml': blob_fixup()
        .regex_replace('/system/', '/system_ext/'),
    'system_ext/priv-app/ims/ims.apk': blob_fixup()
        .apktool_patch('ims-patches'),
}  # fmt: skip

module = ExtractUtilsModule(
    'mona-ims',
    'motorola',
    blob_fixups=blob_fixups,
)

if __name__ == '__main__':
    utils = ExtractUtils.device(module)
    utils.run()
