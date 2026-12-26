# Motorola's stylus apps on mona

| App | What it adds |
| --- | --- |
| Moto Note (`com.motorola.stylus`) | Notes, sketch canvas, the menu when the pen comes out, Settings > Stylus, and the last known pen location |
| Handwriting Calculator | Opened from the pen menu; it has no launcher icon |

Both are Motorola's own files, unmodified and with Motorola's signature. Do not
publish them. Get them from an unpacked firmware folder:

    device/motorola/mona-stylus/extract.sh monastockfirmware

The tested versions are from `W1VAS36.62-22-16-18` (`prebuilt/SHA256SUMS`). A
source folder without them does not build this directory's modules.

## How it works

- The kernel reports the pen slot as the switch `SW_PEN_INSERTED`
  (`hall_pen.ko`). `MotoStylusController` in `frameworks/base` (services.core,
  `com.android.server.input`) stores it in `Settings.Global moto_pen_inserted`.
- The same class binds Moto Note's `StylusService`, as Motorola's
  MotoSystemServer does, allows the app to show its menu over other apps (once;
  the user can turn it off), and passes the pen mode in
  `Settings.System moto_stylus_mode` to Motorola's stylus HAL. Only the system
  server may call that HAL. Nothing happens on phones without it.
- `lib/` has our own versions of `moto-core_services` and `moto-settings`, with
  only what Moto Note calls. An app update may call more: look for
  `NoSuchMethodError` or `NoClassDefFoundError` in the log.
- `PenVibration` in that library vibrates when the pen comes out or goes in, if
  the app's vibrate option is on. The app's own 50 ms on insertion is not felt.
- `com.motorola.software.feature.window_flag_skip_screenshot` must stay
  declared, or the menu asks for a window type that Android refuses.

## Builds without Google

Moto Note asks for network location without checking that it exists, and would
crash when it records the last pen location. `LocationManagerService` ignores
that one request, so it uses GPS, which rarely works indoors. Google Drive
backup of notes does not work.

- Settings hides other apps' floating windows. `WindowManagerService`
  (`isMotoNoteOverSystemScreen`) lets the bubble stay over the system's own
  screens, but not over permission prompts or the package installer.
- Moto Note names no category for its Settings entry. `TopLevelSettings` puts
  such entries in the card with Apps, Sound and Display.

## Left out

- Screenshot editor and GIF maker: they need services in Motorola's SystemUI.
- Stylus Writing (handwriting keyboard): it needs Motorola's input framework.
  Gboard has its own stylus handwriting.
- Sketch to image, transcription and summaries: they need Motorola's AI apps.

## Checking

    adb shell getevent -lp | grep -B3 -A6 pen_detect
    adb shell settings get global moto_pen_inserted     # 1 in, 0 out
    adb logcat -s MotoStylusController InputManager StylusService
