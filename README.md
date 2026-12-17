# EEEAB's Mobs — Unofficial Port

Unofficial port of EEEAB's Mobs to Minecraft 1.21.1 (Fabric & NeoForge on this branch; legacy Forge 1.21.1 lives on `stable-1.21.1`).

Original mod: EEEAB's Mobs (Forge 1.20.1), licensed **LGPL-3.0** — this repository
publishes the port's sources as the license requires.

## Layout

The MC version is the branch name; shared logic lives in `common/` and each loader module lives in its own folder:

```
common/      — Shared Architectury code and resources
fabric/      — Fabric build
neoforge/    — NeoForge build
```

Build both loaders from the root:

```
./gradlew :common:build
./gradlew :fabric:distJar :neoforge:distJar
```

## Modification Notice (LGPL-3.0 Section 5)

See [NOTICE_MODIFICATIONS.txt](NOTICE_MODIFICATIONS.txt) for copyright attribution to EEEAB, asset licensing under LGPL-3.0, and a summary of unofficial port modifications by sanufsoiii.
