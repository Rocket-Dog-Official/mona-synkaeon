# Synkaeon for the moto g stylus - 2025 (mona): sources and credits

This ROM is Android 17 (QPR2) for the Motorola moto g stylus - 2025, code name
`mona`. Almost all of it is other people's work. This page names that work, links
the exact version used, and gives its license.

Versions are those of the update of 2027-01-01 (build `1798790834`). For earlier builds,
see this page as it was then:
[update of 2026-12-29](https://github.com/Rocket-Dog-Official/mona-synkaeon/blob/bf978e9/CREDITS.md) (build `1798572887`),
[first 1.0 release](https://github.com/Rocket-Dog-Official/mona-synkaeon/blob/2bd8371/CREDITS.md) (build `1798540293`).
If you are missing here, or something is wrong, please open an issue and it will be
corrected.

- [What the ROM is made of](#what-the-rom-is-made-of)
- [Kernels](#kernels)
- [GPL programs inside the ROM](#gpl-programs-inside-the-rom)
- [Device support](#device-support)
- [Changes made for this port](#changes-made-for-this-port)
- [Files that are not open source](#files-that-are-not-open-source)
- [Tools](#tools)
- [Getting the source](#getting-the-source)
- [Licenses](#licenses)

## What the ROM is made of

| Project | What it provides | Source |
| --- | --- | --- |
| Android Open Source Project | Android itself, tag `android-17.0.0_r2` | [android.googlesource.com](https://android.googlesource.com) |
| LineageOS | Changes to Android, apps, hardware support and the device trees, `lineage-24.0` and `lineage-24.2` | [github.com/LineageOS](https://github.com/LineageOS) |
| Evolution X | The ROM that Synkaeon is based on, and that this port was first made for | [github.com/Evolution-X](https://github.com/Evolution-X) |
| Synkaeon | The ROM this builds, branch `cnb` | [manifest at 8b40bfdea50c](https://github.com/Synkaeon/manifest/tree/8b40bfdea50ccaace490cb0a2b8968077e2e976f) |
| Atelier-AOSP | Interfaces and libraries for the Pixel-style system apps | [github.com/Atelier-AOSP](https://github.com/Atelier-AOSP) |

Synkaeon and Evolution X also include work from many other ROMs and developers.
The commit history of each project names its authors. The full list of about 1,260
projects, each with its exact version, is in
[`source-versions.xml`](source-versions.xml).

## Kernels

The Linux kernel is licensed under
[GPL-2.0-only](https://www.kernel.org/doc/html/latest/process/license-rules.html).
Neither kernel image was changed for this port.

### Standard kernel (`lineage_mona`, `lineage_mona_vanilla`)

| Part | Details |
| --- | --- |
| Version | `6.6.118-android15-8-gc901ea41aa32-ab15981388-4k` |
| Origin | Google's Generic Kernel Image, taken from Motorola's firmware |
| Source | [kernel/common at c901ea41aa32](https://android.googlesource.com/kernel/common/+/c901ea41aa320474e9112478cfc2c75ede4934e2) |

### Root kernel (`lineage_mona_su`)

| Part | Details |
| --- | --- |
| Version | `6.6.118-android15-Wild` |
| Origin | [WildKernels GKI_KernelSU_SUSFS, release r23](https://github.com/WildKernels/GKI_KernelSU_SUSFS/releases/tag/r23), `6.6.118-android15-2026-01` with KernelSU Next |
| Base source | [kernel/common, branch android15-6.6-2026-01](https://android.googlesource.com/kernel/common/+/refs/heads/android15-6.6-2026-01) |
| Build scripts | [WildKernels/GKI_KernelSU_SUSFS](https://github.com/WildKernels/GKI_KernelSU_SUSFS) |

Code that WildKernels adds to it, with the versions listed in that release:

| Project | Author | License of the project | Source |
| --- | --- | --- | --- |
| KernelSU Next | rifsxd and contributors | GPL-2.0-only (kernel part), GPL-3.0-or-later (the rest) | [KernelSU-Next](https://github.com/KernelSU-Next/KernelSU-Next) |
| KernelSU Next with SUSFS | pershoot | Same as KernelSU Next | [4776e7cd6766](https://github.com/pershoot/KernelSU-Next/tree/4776e7cd67663a532ca49ec9523cc6e9739d6cf2) |
| KernelSU, the original project | tiann (weishu) and contributors | GPL-2.0-only (kernel part), GPL-3.0-or-later (the rest) | [KernelSU](https://github.com/tiann/KernelSU) |
| SUSFS 2.4.0 | simonpunk | GPL-3.0 | [f98f08223bbf](https://gitlab.com/simonpunk/susfs4ksu/-/tree/f98f08223bbf469cc0a1542166383d253557fc32) |
| Baseband-guard | vc-teahouse | GPL-2.0 | [Baseband-guard](https://github.com/vc-teahouse/Baseband-guard) |
| NoMount | maxsteeel | GPL-2.0 (kernel part), GPL-3.0 (the rest) | [e4f201e348ae](https://github.com/maxsteeel/nomount/tree/e4f201e348aec4189b270a80d2344aebd0da7d2b) |
| DroidSpaces-OSS | ravindu644 | GPL-3.0 | [cdadb9eb5d0f](https://github.com/ravindu644/Droidspaces-OSS/tree/cdadb9eb5d0f86aacffff60776333e6f6b73a30a) |
| USB-Arsenal | ravindu644 | GPL-3.0 | [533a7f47746f](https://github.com/ravindu644/USB-Arsenal/tree/533a7f47746f14e1fdece6c5fe3058921eaf787a) |
| Kernel patches | WildKernels | GPL-2.0 | [2adda91f59f2](https://github.com/WildKernels/kernel_patches/tree/2adda91f59f29a446276b98d3d58affd424c6356) |

The KernelSU Next app is version `v3.4.2-198-g7ccf6147` (33553), unchanged, from
the same release. Its source is
[7ccf61479621](https://github.com/KernelSU-Next/KernelSU-Next/tree/7ccf61479621f240c0d968ef46f1b167b6ceb500).

WildKernels' own credits are in
[its README](https://github.com/WildKernels/GKI_KernelSU_SUSFS#readme) and
[third-party notices](https://github.com/WildKernels/GKI_KernelSU_SUSFS/blob/main/THIRD_PARTY_NOTICES.md).

### Kernel modules and device trees

The ROM uses the drivers (kernel modules) and device trees from Motorola's firmware
`W1VAS36.62-22-26-7-2-5`, unchanged. Every one of these modules states a GPL license,
for some as a choice of BSD or GPL. They were written by the Linux kernel community,
Qualcomm, Motorola and the makers of the parts.

Motorola publishes its kernel source at
[github.com/MotorolaMobilityLLC](https://github.com/MotorolaMobilityLLC). These all have
the tag `MMI-W1VAS36.62-22-16-16`:

| Part | Source |
| --- | --- |
| Kernel and Qualcomm drivers | [kernel-msm](https://github.com/MotorolaMobilityLLC/kernel-msm/tree/MMI-W1VAS36.62-22-16-16) |
| Motorola drivers | [motorola-kernel-modules](https://github.com/MotorolaMobilityLLC/motorola-kernel-modules/tree/MMI-W1VAS36.62-22-16-16) |
| Audio | [vendor-qcom-opensource-audio-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-audio-kernel/tree/MMI-W1VAS36.62-22-16-16) |
| Bluetooth | [vendor-qcom-opensource-bt-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-bt-kernel/tree/MMI-W1VAS36.62-22-16-16) |
| Camera | [vendor-qcom-opensource-camera-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-camera-kernel/tree/MMI-W1VAS36.62-22-16-16) |
| Display | [kernel-msm-5.4-techpack-display](https://github.com/MotorolaMobilityLLC/kernel-msm-5.4-techpack-display/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-mm-drivers](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-mm-drivers/tree/MMI-W1VAS36.62-22-16-16) |
| Graphics | [vendor-qcom-opensource-graphics-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-graphics-kernel/tree/MMI-W1VAS36.62-22-16-16) |
| Video | [vendor-qcom-opensource-video-driver](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-video-driver/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-mmrm-driver](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-mmrm-driver/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-synx-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-synx-kernel/tree/MMI-W1VAS36.62-22-16-16) |
| Mobile data | [vendor-qcom-opensource-data-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-data-kernel/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-datarmnet](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-datarmnet/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-datarmnet-ext](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-datarmnet-ext/tree/MMI-W1VAS36.62-22-16-16), [kernel-msm-techpack-dataipa](https://github.com/MotorolaMobilityLLC/kernel-msm-techpack-dataipa/tree/MMI-W1VAS36.62-22-16-16) |
| Wi-Fi | [vendor-qcom-opensource-wlan-qcacld-3.0](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-wlan-qcacld-3.0/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-wlan-qca-wifi-host-cmn](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-wlan-qca-wifi-host-cmn/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-wlan-fw-api](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-wlan-fw-api/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-wlan-platform](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-wlan-platform/tree/MMI-W1VAS36.62-22-16-16) |
| NFC | [vendor-st-opensource-driver](https://github.com/MotorolaMobilityLLC/vendor-st-opensource-driver/tree/MMI-W1VAS36.62-22-16-16), [vendor-nxp-opensource-driver](https://github.com/MotorolaMobilityLLC/vendor-nxp-opensource-driver/tree/MMI-W1VAS36.62-22-16-16) |
| Signal processor and security | [vendor-qcom-opensource-dsp-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-dsp-kernel/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-securemsm-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-securemsm-kernel/tree/MMI-W1VAS36.62-22-16-16), [vendor-qcom-opensource-spu-kernel](https://github.com/MotorolaMobilityLLC/vendor-qcom-opensource-spu-kernel/tree/MMI-W1VAS36.62-22-16-16) |
| Device trees | [kernel-devicetree](https://github.com/MotorolaMobilityLLC/kernel-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-audio-devicetree](https://github.com/MotorolaMobilityLLC/kernel-audio-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-bt-devicetree](https://github.com/MotorolaMobilityLLC/kernel-bt-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-camera-devicetree](https://github.com/MotorolaMobilityLLC/kernel-camera-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-data-devicetree](https://github.com/MotorolaMobilityLLC/kernel-data-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-display-devicetree](https://github.com/MotorolaMobilityLLC/kernel-display-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-dsp-devicetree](https://github.com/MotorolaMobilityLLC/kernel-dsp-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-eSE-devicetree](https://github.com/MotorolaMobilityLLC/kernel-eSE-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-graphics-devicetree](https://github.com/MotorolaMobilityLLC/kernel-graphics-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-mm-devicetree](https://github.com/MotorolaMobilityLLC/kernel-mm-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-mm-sys-devicetree](https://github.com/MotorolaMobilityLLC/kernel-mm-sys-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-mmrm-devicetree](https://github.com/MotorolaMobilityLLC/kernel-mmrm-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-nfc-devicetree](https://github.com/MotorolaMobilityLLC/kernel-nfc-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-synx-devicetree](https://github.com/MotorolaMobilityLLC/kernel-synx-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-video-devicetree](https://github.com/MotorolaMobilityLLC/kernel-video-devicetree/tree/MMI-W1VAS36.62-22-16-16), [kernel-wlan-devicetree](https://github.com/MotorolaMobilityLLC/kernel-wlan-devicetree/tree/MMI-W1VAS36.62-22-16-16) |

How to build them: [Motorola's instructions for mona](https://github.com/MotorolaMobilityLLC/readme/blob/master/MMI-W1VAS36.62-22-16-1.txt).

**Known gap:** `22-16-16` was still the newest source for this phone on 2027-01-01. That
is older than the firmware used here, and no source for the exact version was found.

LineageOS also keeps kernel source for this phone. It is not used in these builds
yet: [kernel](https://github.com/LineageOS/android_kernel_motorola_sm6475),
[modules](https://github.com/LineageOS/android_kernel_motorola_sm6475-modules),
[device trees](https://github.com/LineageOS/android_kernel_motorola_sm6475-devicetrees).

## GPL programs inside the ROM

None of these were changed for this port. Each link is the exact version used,
including any changes made by the project it comes from. "Or" means the authors
offer a choice of license.

### Apps

| App | License | Source | Authors |
| --- | --- | --- | --- |
| BtHelper | GPL-3 | [9acb89428086](https://github.com/Synkaeon/packages_apps_BtHelper/tree/9acb894280868113a068b02036172aeb6b6c5e1c) | someone5678, Electric1447, Federico Dossena and others |
| ColumbusService | GPL-3 | [dc2ed5eb0100](https://github.com/Synkaeon/packages_apps_ColumbusService/tree/dc2ed5eb0100529bac23657108d5667997e13ada) | someone5678, Danny Lin, NurKeinNeid and others |
| LMOFreeform | GPL-3 | [06995ba08ea4](https://github.com/Synkaeon/packages_apps_LMOFreeform/tree/06995ba08ea442adc180a8147021678fe6054716) | KindBrave, Adithya R, kenway214 and others |
| OmniJaws | GPL-3 | [ee1c1426e022](https://github.com/Synkaeon/packages_services_OmniJaws/tree/ee1c1426e022a2d6eb8372490d67b71b8f248b4b) | maxwen (OmniROM), Localhorst04 and others |

### Command-line tools and libraries

| Program | License | Source | Taken from |
| --- | --- | --- | --- |
| bash | GPL-3 | [1094f161361a](https://github.com/LineageOS/android_external_bash/tree/1094f161361ad75af92c968da680f2f5b3cf752b) | LineageOS |
| bpftool | GPL-2 or BSD-2 | [dba45f2b25dd](https://android.googlesource.com/platform/external/bpftool/+/dba45f2b25ddb746b6823b2f874b51babd554fea) | AOSP |
| dnsmasq | GPL-2 or GPL-3 | [73d55b872aa3](https://android.googlesource.com/platform/external/dnsmasq/+/73d55b872aa3ba4e9e15bb6ebc3b69c4bdf25acd) | AOSP |
| e2fsprogs | GPL-2, LGPL-2 | [e66c182cfffa](https://github.com/LineageOS/android_external_e2fsprogs/tree/e66c182cfffacbfee6bdc159fe89b06c86f194e4) | LineageOS |
| ethtool | GPL-2 | [20cd76af5d2d](https://android.googlesource.com/platform/external/ethtool/+/20cd76af5d2d1ea8b4c210ab012518b1b10f66fd) | AOSP |
| exfatprogs | GPL-2 | [40f96999adcd](https://github.com/LineageOS/android_external_exfatprogs/tree/40f96999adcd33cf4094892bfd7d00dd9a229115) | LineageOS |
| f2fs-tools | GPL-2, LGPL-2.1 | [d2790e0e582d](https://android.googlesource.com/platform/external/f2fs-tools/+/d2790e0e582dd55ed2d49579046747f73ea07f64) | AOSP |
| fec | LGPL-2.1 | [90857deb7973](https://android.googlesource.com/platform/external/fec/+/90857deb7973c0ca24c79b9c1809fc9667f32c4f) | AOSP |
| gptfdisk | GPL-2 | [27338979d827](https://github.com/LineageOS/android_external_gptfdisk/tree/27338979d827ce936ec60c9a0328d317fd0d1abf) | LineageOS |
| htop | GPL-2 | [ff411eb6f0b7](https://github.com/LineageOS/android_external_htop/tree/ff411eb6f0b716294440dbb5b24a090a1ad67af9) | LineageOS |
| iproute2 | GPL-2 | [98d58311c223](https://android.googlesource.com/platform/external/iproute2/+/98d58311c2235def6596bda3a0da9366de2979e0) | AOSP |
| iptables | GPL-2 | [4ee0f9eb2d10](https://android.googlesource.com/platform/external/iptables/+/4ee0f9eb2d10985c736e92bc7d38b84bc7e7d76d) | AOSP |
| libcap | BSD or GPL-2 | [3cb696f4b13c](https://android.googlesource.com/platform/external/libcap/+/3cb696f4b13c3f70fc42960069ef973e8e52b184) | AOSP |
| libexif | LGPL-2.1 | [d2e45a3cf351](https://android.googlesource.com/platform/external/libexif/+/d2e45a3cf351986bf2ee964192764c51df2660cc) | AOSP |
| libnl | LGPL-2.1 | [2fb958638b29](https://android.googlesource.com/platform/external/libnl/+/2fb958638b29e7c9bbf59aac948dc8c1d1676930) | AOSP |
| nano | GPL-3 | [b83fc23d564c](https://github.com/LineageOS/android_external_nano/tree/b83fc23d564c5377fc7c3322e5f75e81d8dad37e) | LineageOS |
| NTFS-3G | GPL-2, LGPL | [e2415df40153](https://github.com/LineageOS/android_external_ntfs-3g/tree/e2415df401538976fb89aa20370903e0c46e51ff) | LineageOS |
| pciutils | GPL-2 | [092c480ca986](https://android.googlesource.com/platform/external/pciutils/+/092c480ca986d0fb6d6ed2bc4f106694c6079f6d) | AOSP |
| rsync | GPL-3 | [6a2e628ca95b](https://github.com/LineageOS/android_external_rsync/tree/6a2e628ca95b172243abfdad1e86b88fb895fb3f) | LineageOS |
| zstd | BSD or GPL-2 | [1c4545a20aa2](https://github.com/Synkaeon/external_zstd/tree/1c4545a20aa2fc85d95093497cd6f5bb67401984) | Synkaeon |

Android's own network and system statistics programs that run in the kernel (BPF)
are partly GPL-2.0 too. Their source is in the Android projects listed in
`source-versions.xml`.

The ROM also has license texts under Settings > About phone > Legal information.
That list is made by the build system and does not show the GPL license for every
program above, so please use this page as well.

## Device support

| Project | Used for | Version |
| --- | --- | --- |
| [android_device_motorola_mona](https://github.com/LineageOS/android_device_motorola_mona) | Device tree | [b41432100a05](https://github.com/LineageOS/android_device_motorola_mona/tree/b41432100a054e1e47cb05e874e5154faa1c47ac) |
| [android_device_motorola_sm6475-common](https://github.com/LineageOS/android_device_motorola_sm6475-common) | Reference for shared settings and file fixes | [a0fe3968b045](https://github.com/LineageOS/android_device_motorola_sm6475-common/tree/a0fe3968b045102f9892c27e5ecc611972eab49f) |
| [android_hardware_motorola](https://github.com/LineageOS/android_hardware_motorola) | Moto gestures and hardware support | [03691507bdfe](https://github.com/LineageOS/android_hardware_motorola/tree/03691507bdfeb1a87e8dcd096d95dd68bb87a7a6) |

Thank you to the LineageOS developers who wrote these, including SGCMarkus, Cosmin
Tanislav, Nick Reuter, Michael Bestas, Marc Bourgoin, dianlujitao, Bruno Martins,
Nolen Johnson, Aaron Kling, LuK1337, Arian, Nikita Savchenko and sb6596. The full
lists are in the commit history of each project.

Four patches that make Motorola's calling app work outside its own firmware come
from LineageOS device trees:

| Patch | Author |
| --- | --- |
| Return 0 in getWfcMDN in any case | Erfan Abdi |
| Don't call setSubscriptionProperty for wfc_ims_mdn | Vachounet |
| Remove uses-library for moto-ims-ext | Andrew Hexen (SyberHexen) |
| Set RECEIVER_EXPORTED for registerReceiver | SGCMarkus |

`recovery/recovery.fstab` in the device patch is derived from the one in Motorola's vendor
image: Copyright (c) 2019-2020 The Linux Foundation, all rights reserved, under the
[BSD 3-Clause Clear License](https://spdx.org/licenses/BSD-3-Clause-Clear.html).

## Changes made for this port

By [Rocket-Dog-Official](https://github.com/Rocket-Dog-Official), written with the
help of Claude Code, December 2026 and January 2027. Each patch shows exactly what was changed, and
[`patches/LIST`](patches/LIST) names the version it applies to.

| Project | Change |
| --- | --- |
| [bionic](patches/bionic.patch) | Start programs in a way that Motorola's Android 16 security filters allow |
| [build/make](patches/build_make.patch) | Allow a ready-made `vendor_boot` image |
| [device/motorola/mona](patches/device_motorola_mona.patch) | Android 17 on Motorola's Android 16 vendor files, recovery, flashing scripts, firmware in updates, RAM Boost, build without Google, no partner apps from Google Play, Bluetooth pause setting, access for Motorola's battery service |
| [device/motorola/sm6475-common](patches/device_motorola_sm6475-common.patch) | Leave this folder out of the build |
| [frameworks/base](patches/frameworks_base.patch) | Pen support, fingerprint brightness, flashlight time limit and pocket check, Back gesture |
| [hardware/motorola](patches/hardware_motorola.patch) | Moto gestures: vibration pattern for the flashlight, and a fix for switches that stopped working |
| [packages/apps/CarrierConfig](patches/packages_apps_CarrierConfig.patch) | Include the VoLTE setting for Walmart Mexico, which a space in its file name kept out |
| [packages/apps/Settings](patches/packages_apps_Settings.patch) | RAM Boost menu, text color on the Android version screen, maintainer card on that screen, pen entry |
| [packages/modules/Connectivity](patches/packages_modules_Connectivity.patch) | Do not crash when Motorola's data service unregisters twice |
| [system/core](patches/system_core.patch) | USB IDs for Android Auto and other accessories |
| [SettingsGoogle](patches/vendor_unbundled_google_packages_SettingsGoogle.patch) | RAM Boost menu |
| [SystemUIGoogle](patches/vendor_unbundled_google_packages_SystemUIGoogle.patch) | Do not crash when Now Playing shows album art |
| [Dolby Atmos settings](tree/device/motorola/mona-dolby) | A small app, written for this port, that switches on the Dolby effect in Motorola's vendor image |

How to talk to the Dolby effect was learned from the open-source Dolby settings apps
for Xiaomi phones in the custom ROM community, including Paranoid Android (AOSPA), and
then checked on this phone. Thank you to their authors.

## Files that are not open source

These belong to their owners and are not covered by any license on this page. They
are not in this repository.

| Files | Owner | Origin |
| --- | --- | --- |
| Vendor, vendor_boot and dtbo images, SELinux policy, radio database | Motorola, Qualcomm and their suppliers | Motorola firmware `W1VAS36.62-22-26-7-2-5`. The GPL parts are listed under [Kernels](#kernel-modules-and-device-trees) |
| Bootloader, modem and other firmware | Motorola, Qualcomm and their suppliers | The same firmware, in ROM ZIPs only |
| Calling (IMS) app | Motorola and Qualcomm | The same firmware |
| Moto Note and Handwriting Calculator | Motorola | Firmware `W1VAS36.62-22-16-18` |
| Dolby Atmos effect, decoders and tuning | Dolby Laboratories and Motorola | Inside the vendor image above; no copies in this repository |
| Google apps and Play services | Google | [Synkaeon/vendor_gms](https://github.com/Synkaeon/vendor_gms). Not in `lineage_mona_vanilla` |

Android, Google Play and Pixel are trademarks of Google LLC. Motorola and moto g
are trademarks of Motorola Trademark Holdings, LLC. Dolby and Dolby Atmos are
trademarks of Dolby Laboratories. This is a private project. It is not made,
supported or approved by Google, Motorola, Dolby, LineageOS, Evolution X or Synkaeon.

The maintainer picture (`build_maintainer_image.png`, inside the device/motorola/mona
patch) was provided by Rocket-Dog-Official. It is not covered by any license on this
page either.

## Tools

| Tool | Used for |
| --- | --- |
| [AnyKernel3](https://github.com/osm0sis/AnyKernel3) by osm0sis, [WildKernels' version](https://github.com/WildKernels/AnyKernel3) | The package the root kernel comes in. Its license is kept in [`LICENSE.AnyKernel3`](tree/device/motorola/mona-su/LICENSE.AnyKernel3) |
| [Magisk](https://github.com/topjohnwu/Magisk) by topjohnwu | `magiskboot`, part of that package. Not in the ROM |
| [LineageOS extract-utils](https://github.com/LineageOS/android_tools_extract-utils) | Taking files out of Motorola's firmware |
| [repo](https://gerrit.googlesource.com/git-repo) | Downloading the source |

## Getting the source

1. In an empty folder, get the exact versions listed in
   [`source-versions.xml`](source-versions.xml):

       repo init -u https://github.com/Synkaeon/manifest -b cnb --git-lfs
       cp <this repository>/source-versions.xml .repo/manifests/
       repo init -m source-versions.xml
       repo sync -c --no-tags --no-clone-bundle

2. Apply the changes of this port with `./restore.sh <source folder>`. See the
   [README](README.md).
3. For the kernels, use the links under [Kernels](#kernels).

If a link on this page stops working, open an issue to ask for the source of any
GPL or LGPL part listed here.

## Licenses

Every project keeps its own license. This page does not replace or change any of
them. The license text is in each linked project. The common ones are:

- [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0): most of
  Android, LineageOS and the device trees
- [GNU GPL version 2](https://www.gnu.org/licenses/old-licenses/gpl-2.0.html): the
  Linux kernel and many system tools
- [GNU GPL version 3](https://www.gnu.org/licenses/gpl-3.0.html): several apps and
  command-line tools
- [GNU LGPL version 2.1](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.html):
  several libraries

Some parts of Synkaeon and Evolution X, such as the Pixel-style system apps and
themes, have no license file. No license is claimed for them here.

Changes in `patches/` are offered under the license of the project they change.

The software is provided as is, without any warranty. Installing it can erase or
damage a phone, and is at your own risk.
