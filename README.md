# Mythril (Fabric, Minecraft 1.21.1)

Adds a glowing ore and a small set of tools that feel good to use.

- **Mythril Ore / Deepslate Mythril Ore**: generates in the Overworld, Y -64 to -8. Glows, drops Raw Mythril (Fortune and Silk Touch work).
- **Mythril Pickaxe**: stronger than diamond. **Sneak while mining an ore** to break the whole connected vein (up to 64 blocks).
- **Mythril Sword**
- **Lightning Staff**: right-click a block up to 48 blocks away to call lightning (2s cooldown).
- **Blink Rod**: right-click to teleport up to 14 blocks. Never lands inside blocks, resets fall distance.

## Build
Needs Java 21. This folder has no Gradle wrapper, so either:
1. Copy `src/`, `build.gradle`, `gradle.properties` and `settings.gradle` into a fresh clone of
   https://github.com/FabricMC/fabric-example-mod (branch `1.21`), which includes the wrapper, then run `./gradlew build`.
2. Or run `gradle wrapper --gradle-version 8.10` here, then `./gradlew build`.

The jar lands in `build/libs/`. Run `./gradlew runClient` to test in-game.
