# lineage_mona_su: mona with root

A personal version of `lineage_mona` with a KernelSU Next kernel and its manager
app. The normal `lineage_mona` build uses none of this. Do not include this
directory when submitting the device tree.

    lunch lineage_mona_su-cp4a-user && m evolution

The output is named `EvolutionX-...-mona_su-...`. Both versions share
`out/target/product/mona`, and switching between them deletes the images and ZIPs
of the previous one, so copy a ZIP elsewhere first.

- `Image`: WildKernels GKI 6.6.118-android15-2026-01 with KernelSU Next and SUSFS,
  taken unmodified from its AnyKernel3 ZIP.
- `KernelSU-Next.apk`: the matching manager, v3.4.2-198 (33553), unmodified. The
  kernel only accepts this signature, and only from `/data/app`, so
  `mona_su_setup` installs it on the first boot instead of making it a system app.

Root is in the kernel. Do not also patch `init_boot`.

## Updating

Replace `Image` and `KernelSU-Next.apk` together and refresh `SHA256SUMS`. The
kernel must be android15-6.6, or the stock drivers will not load. An already
installed manager is not replaced; update it by hand.
