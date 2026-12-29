# Motorola firmware in the update ZIP

An update installs to the slot that is not in use. Motorola's own flashing only fills
slot a, and Motorola's updates can leave an older version in the other slot, so slot b may
hold no working bootloader and modem at all. To be safe on any phone, the ZIP brings all
22 firmware parts along, the same list as in `../mona/proprietary-firmware.txt`.

| | |
| --- | --- |
| Motorola build | `W1VAS36.62-22-26-7-2-5` (`5019be`), the same as `../mona-stock` |
| Bootloader | MBM-3.0, 2026-11-10 |
| Modem | `M6475_DE314_05.436.01.139R`, `FSG-6475-04.48` |

The images are Motorola's and are not in any public repository. They belong in
`vendor/motorola/mona-firmware/radio`. They were read from slot a of a phone on that
version. From a firmware package:

- `modem`, `fsg`, `bluetooth`, `dsp` and `logo` are `NON-HLOS.bin`, `fsg.mbn`, `BTFM.bin`,
  `dspso.bin` and `logo.bin`.
- The other 17 are inside `bootloader.img`.

A package has the same contents without the padding, so its checksums are different.

## Rules

- Never add `modemst1`, `modemst2`, `fsc` or `persist`. They are unique to each phone.
- Update these together with `../mona-stock`. A phone may refuse, or not start with, a
  bootloader older than the one it has had.
- `Android.mk` holds a SHA-1 for each file, and the build stops when one differs.
