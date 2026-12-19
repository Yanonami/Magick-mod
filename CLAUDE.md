# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

A Minecraft Forge mod for **Minecraft 1.20.1 / Forge 47.4.28**, built with ForgeGradle 6 and targeting **Java 17**. It is a magic mod (spellbook, spell pages, mana, Sorcery and Arcane tables), started from the Forge MDK, whose example block/item/tab still remain in `Magick.java` (mod id `magick`, package `com.yanonami.magick`, main class `Magick`, author Yanonami). It uses Mojang's `official` mappings, so Minecraft classes and methods have their Mojang names (e.g. `BlockBehaviour.Properties`, `MapColor`).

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
- **Spells:** each spell is a `SpellPageItem` (registered in `ModItems`) holding a `Spell` and a `SpellElement`. Its Arcane Table recipe lives in `SpellRecipes`. Visual effects should use the shared pattern in `SpellFx` (cast burst, trail, impact, aura) with the element's palette. Channeled (hold right-click) spells override `isChanneled`, `channelTick` and `channelStop`.
- **Checklist for every new spell (required, the user asked for this):**
  1. Add a `SpellElement` value if the element is new (paper, glow and core colors; ritual particles and sounds).
  2. Add the page art (`textures/page/<id>.png`, 64x64 ink on transparent) and item icon (`textures/item/<id>.png`), plus the item model and the color-handler entry in `ClientSetup`.
  3. Add the recipe to `SpellRecipes`.
  4. **Update the Arcane Compendium** (`client/GuideScreen`): spell tabs and pages are built from `SpellRecipes`, so a new spell appears there by itself, but it still needs the `guide.magick.<item id>` description (short, about 150 characters, so it fits the page) in both `pt_br.json` and `en_us.json`. If the spell adds a new block, item or crafting recipe, add a page for it to the Basics tab in `GuideScreen.buildTabs`.
  5. Add translations for the item, element and any effects in both languages.
- **Mod dependencies** (e.g. JEI) must be wrapped in `fg.deobf(...)` in `build.gradle` so they are remapped to dev mappings.
