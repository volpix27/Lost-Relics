# Lost Relics — Minecraft 1.21.1 (Fabric)

A small first playable prototype for a Minecraft Java mod.

## Included
- Ancient Coin
- Tide Shard
- Relic Compass
- Italian and English item names
- Custom item textures
- Shaped crafting recipe for the Relic Compass

## Requirements
- Minecraft Java Edition 1.21.1
- Java Development Kit (JDK) 21
- Gradle (the project includes the Gradle build configuration)
- Fabric Loader and Fabric API

## Build
From this folder, run:

```bash
gradle build
```

The mod JAR will be created in `build/libs/`.

For development, import this folder as a Gradle project in IntelliJ IDEA.

## Recipe
Place a vanilla compass in the center of the crafting grid and four Tide Shards
above, below, left, and right of it.

## Current prototype limitations
This is the first code prototype, not the finished design. It does not yet
generate ruins in the world, provide a relic collection screen, or give the
Relic Compass a locating ability. Those are planned next steps.


## Build automatically on GitHub

1. Create a GitHub repository and upload the contents of the `LostRelics` folder.
2. Keep `.github/workflows/build.yml` in the repository.
3. Open the **Actions** tab.
4. Select **Build Lost Relics** and press **Run workflow** (or push to `main`).
5. When the run finishes, open it and download the `lost-relics-1.0.0` artifact.

GitHub Actions compiles the project using Java 21 and Gradle 8.10.2.
