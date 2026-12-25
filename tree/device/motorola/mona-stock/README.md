# mona stock prebuilts

Unmodified partitions from Motorola's Android 16 firmware
`W1VAS36.62-22-26-7-2-5` (vendor security patch 2026-11-01), used by
`device/motorola/mona/BoardConfig.mk` until mona has a buildable kernel source
and vendor blobs.

| File | Origin |
| --- | --- |
| `Image` | kernel unpacked from `boot.img` (6.6.118-android15-8, GKI) |
| `vendor_boot.img`, `dtbo.img` | copied from the firmware package |
| `vendor.img`, `vendor_dlkm.img`, `system_dlkm.img` | slot A partitions unpacked from `super.img_sparsechunk.*` |
| `qcrilNr.db` | `/etc/qcril_database/qcrilNr.db` in `vendor.img`, changed at build time by `device/motorola/mona/radio` |
| `sepolicy/` | six files from `/etc/selinux` in `vendor.img`, added to our recovery by `device/motorola/mona/recovery/prepare-recovery.sh` |

These files belong together. When updating the firmware, replace all of
them, then update `VENDOR_SECURITY_PATCH`, the rollback indexes and the
fingerprint in `device/motorola/mona`. Check with `sha256sum -c SHA256SUMS`.
