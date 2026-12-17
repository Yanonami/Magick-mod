# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

A Minecraft Forge mod for **Minecraft 1.20.1 / Forge 47.4.28**, built with ForgeGradle 6 and targeting **Java 17**. The code is still the Forge MDK example content, renamed (mod id `magick`, package `com.yanonami.magick`, main class `Magick`, author Yanonami). It uses Mojang's `official` mappings, so Minecraft classes and methods have their Mojang names (e.g. `BlockBehaviour.Properties`, `MapColor`).

## Commands

On Windows use `gradlew.bat` (PowerShell) or `./gradlew` (Git Bash).

- `./gradlew build`: compile and produce the reobfuscated mod jar in `build/libs/` (`jar` is finalized by `reobfJar`).
- `./gradlew runClient`: launch a dev Minecraft client with the mod loaded (working dir `run/`).
- `./gradlew runServer`: launch a dev dedicated server (`--nogui`, working dir `run/`).
- `./gradlew runGameTestServer`: run all registered GameTests for the `magick` namespace, then exit. It crashes if no gametests are registered. This is the only automated test mechanism; there is no JUnit setup.
- `./gradlew runData`: run data generators. Output goes to `src/generated/resources/` (already on the resources source set); working dir `run-data/`.
- `./gradlew genIntellijRuns` / `genEclipseRuns`: generate IDE run configurations.
- `./gradlew --refresh-dependencies` / `./gradlew clean`: fix missing libraries or reset the workspace.

Gradle runs with `-Xmx3G` and no daemon (`gradle.properties`), so first setup (decompiling Minecraft) is slow.

## Architecture

- **Mod metadata comes from `gradle.properties`.** `mod_id`, `mod_name`, `mod_version`, `mod_authors`, version ranges and so on are expanded into `src/main/resources/META-INF/mods.toml` and `pack.mcmeta` by `processResources`. Edit the properties, not the `${...}` placeholders in those files.
- **Renaming the mod** requires keeping these in sync: `mod_id` and `mod_group_id` in `gradle.properties`, the `MODID` constant in the `@Mod` class, the Java package directory, and the assets/data namespace folders under `src/main/resources` (once any exist).
- **Entry point:** `Magick` is annotated `@Mod(MODID)`; its constructor receives `FMLJavaModLoadingContext`, gets the mod event bus, and registers everything there.
- **Registration** uses `DeferredRegister` (blocks, items, creative tabs) held as static fields, with `RegistryObject` handles; each register must be attached to the mod event bus in the constructor.
- **Two event buses:** lifecycle and registration events (`FMLCommonSetupEvent`, `BuildCreativeModeTabContentsEvent`, `ModConfigEvent`) go on the **mod bus**; gameplay and server events (`ServerStartingEvent`, etc.) go on `MinecraftForge.EVENT_BUS`. Static `@Mod.EventBusSubscriber` classes choose the bus via `bus = ...`; client-only code must use `value = Dist.CLIENT` so it never loads on a dedicated server.
- **Config:** `Config` builds a `ForgeConfigSpec` (registered as `COMMON`, producing `run/config/magick-common.toml`) and copies values into static fields in its `ModConfigEvent` listener. Read config through those static fields, which are populated only after config load.
- **Access transformers** are disabled; to use them, uncomment `accessTransformer` in `build.gradle` and create `src/main/resources/META-INF/accesstransformer.cfg`.
- **Mod dependencies** (e.g. JEI) must be wrapped in `fg.deobf(...)` in `build.gradle` so they are remapped to dev mappings.
