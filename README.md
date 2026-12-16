# EEEAB's Mobs — Unofficial Port

Unofficial port of EEEAB's Mobs to Minecraft 1.21.1 for all three mod loaders (this branch).

## Download

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/eeeabs-mobs-unofficial)
- [Modrinth](https://modrinth.com/mod/eeeabs-mobs-unofficial)

Original mod: EEEAB's Mobs (Forge 1.20.1), licensed **LGPL-3.0** — this repository
publishes the port's sources as the license requires.

## Layout

The MC version is the branch name; each loader is a self-contained Gradle project in its own folder:

```
fabric/      — Fabric build
forge/       — Forge build
neoforge/    — NeoForge build
```

Build any one of them independently, e.g.:

```
cd neoforge
./gradlew build
```

Per-loader porting notes are in each project's `PORT.md`.

## Modification Notice (LGPL-3.0 Section 5)

See [NOTICE_MODIFICATIONS.txt](NOTICE_MODIFICATIONS.txt) for copyright attribution to EEEAB, asset licensing under LGPL-3.0, and a summary of unofficial port modifications by sanufsoiii.
