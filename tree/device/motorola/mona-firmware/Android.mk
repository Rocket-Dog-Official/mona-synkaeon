#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#

# Puts Motorola's firmware into the update ZIP. The build stops if a file is missing
# or is not exactly the one listed here. See README.md before changing a checksum.

ifeq ($(TARGET_DEVICE),mona)

LOCAL_PATH := vendor/motorola/mona-firmware

$(call add-radio-file-sha1-checked,radio/abl.img,8e6e43d3dbd658e34577bb3d210e0127469c1503)
$(call add-radio-file-sha1-checked,radio/aop.img,28e49f126a6847a41ebc5b5b38c656a3544d5cb7)
$(call add-radio-file-sha1-checked,radio/aop_config.img,5717aca273b40f72de7aeb05c118fdae2fae85ea)
$(call add-radio-file-sha1-checked,radio/bluetooth.img,db5d2c35df6950647e7e11cc5c8ddb2538b5f9cb)
$(call add-radio-file-sha1-checked,radio/cpucp.img,9daad7f9636f3ce4562ce4f7a14bc6ada5b493d8)
$(call add-radio-file-sha1-checked,radio/devcfg.img,cf2fedd8d779bfae7ef46a1e3d4c3d70803fc238)
$(call add-radio-file-sha1-checked,radio/dsp.img,d1b389cc099de1a22d0b62b606578008c0131c8d)
$(call add-radio-file-sha1-checked,radio/fsg.img,3f603c1aa3a74dc81aa9b65af13a661c0284f943)
$(call add-radio-file-sha1-checked,radio/hyp.img,2034e1c9cd56fa8ef39b130c4d3f562ae1fd8a3e)
$(call add-radio-file-sha1-checked,radio/keymaster.img,1db7f3948697f5e1255cdb84f1cc19065912b068)
$(call add-radio-file-sha1-checked,radio/logo.img,15b00c2c59dda0ac12bbcc88483038c3c412b6f9)
$(call add-radio-file-sha1-checked,radio/modem.img,434b741544a06c87a54a4f5159094ee3ef2a11d5)
$(call add-radio-file-sha1-checked,radio/prov.img,d9c9904a56f7359a110ce31db58c13b4ee25d092)
$(call add-radio-file-sha1-checked,radio/qupfw.img,98c6cd6c0ff2bba4f68490dd3324c6210e1a346b)
$(call add-radio-file-sha1-checked,radio/shrm.img,ada50ff7bf052ba39726822f0510a6edf0243c0c)
$(call add-radio-file-sha1-checked,radio/storsec.img,3ef39481e1d0bf20a0fedf8d2ff3371f77c59628)
$(call add-radio-file-sha1-checked,radio/tz.img,2fa24f2de22f7a4a203ea518980b47e475848447)
$(call add-radio-file-sha1-checked,radio/uefi.img,2e4ccb8df7163f70d011222f3922760e70f01932)
$(call add-radio-file-sha1-checked,radio/uefisecapp.img,0f8bff674063f10d289fd2887f1006b92f6c7e3f)
$(call add-radio-file-sha1-checked,radio/xbl.img,41aedb45e7babebe29314683fec3bb6efc26517d)
$(call add-radio-file-sha1-checked,radio/xbl_config.img,5d6f67a2b28c905a10def4ec48546882d0295815)
$(call add-radio-file-sha1-checked,radio/xbl_ramdump.img,bfaf3700234ee37d4b3761b550e8e62f3e4db3c8)

endif
