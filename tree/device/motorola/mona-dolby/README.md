# Dolby Atmos for mona

Motorola's vendor image, which this ROM uses unchanged, already holds the Dolby
effect, its service, the tuning for this phone and the Dolby decoders. Nothing in
Android switches the effect on without Motorola's own app, so this small app does.
It contains no Dolby or Motorola files.

- Settings > Sound > Dolby Atmos, and a Quick Settings tile.
- Runs all the time, because Android removes the effect when its owner stops.
- Options are stored per profile and applied again after a restart.
- Turned off, it lets go of the effect completely.

`dolby.mk` is included from `device/motorola/mona/device.mk`.
