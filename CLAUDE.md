# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

A Minecraft Forge mod for **Minecraft 1.20.1 / Forge 47.4.28**, built with ForgeGradle 6 and targeting **Java 17**. It is a magic mod (spellbook, spell pages, mana, Sorcery and Arcane tables, creatures), started from the Forge MDK (its example block, item and tab were removed) (mod id `magick`, package `com.yanonami.magick`, main class `Magick`, author Yanonami). It uses Mojang's `official` mappings, so Minecraft classes and methods have their Mojang names (e.g. `BlockBehaviour.Properties`, `MapColor`).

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
- **Spells:** each spell is a `SpellPageItem` (registered in `ModItems`) holding a `Spell` and a `SpellElement`. Its Arcane Table recipe lives in `SpellRecipes`. Visual effects should use the shared pattern in `SpellFx` (cast burst, trail, impact, aura) with the element's palette. Channeled (hold right-click) spells override `isChanneled`, `channelTick` and `channelStop`. Each spell has its own cooldown, tracked per player in `SpellCooldowns` (the book shows the selected page's cooldown with the vanilla item-cooldown overlay); never put a cooldown on the book item directly.
- **Checklist for every new spell (required, the user asked for this):**
  1. Add a `SpellElement` value if the element is new (paper, glow and core colors; ritual particles and sounds; its `mote` in `SpellFx`). A new element also needs its element item (`ModItems.essence(...)`, texture in `tools/EssenceItems.java`, a shapeless crafting recipe in `data/magick/recipes`): `SpellRecipes` adds it to every recipe of that element, and the compendium shows it as the first page of the element tab.
  2. Add the page art (`textures/page/<id>.png`, 64x64 ink on transparent) and item icon (`textures/item/<id>.png`, drawn in `tools/PageIcons.java` inside the paper area, columns 3..12 and rows 2..13), plus the item model and the color-handler entry in `ClientSetup`.
  3. Add the recipe to `SpellRecipes`.
  4. **Update the Arcane Compendium** (`client/GuideScreen`): spell tabs and pages are built from `SpellRecipes`, so a new spell appears there by itself, but it still needs the `guide.magick.<item id>` description (short, about 150 characters, so it fits the page) in both `pt_br.json` and `en_us.json`. The compendium has three sections (Blocks, Spells, Mobs), drawn as bookmark ribbons: sections stick out of the left page, sub-tabs out of the right page, and each page spread of the open sub-tab gets a small marker on top. A new block gets its own sub-tab under Blocks; a new creature is one `mob(...)` line in `GuideScreen.buildTabs` and lands as a page in its element's sub-tab under Mobs.
  5. Add translations for the item, element and any effects in both languages.
- **Creatures:** models and textures are described in `tools/Mobs.java` (parts, boxes and per-face painting, with `tools/MobKit.java` doing texture layout, the glow layer and previews). Run `javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Mobs.java` then `java -cp build/tools Mobs src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh <preview dir>`; it writes `textures/entity/<id>.png`, `<id>_glow.png` and the generated `client/mesh/<Name>Mesh.java` (never edit those by hand). Each creature then has an entity class, a `HierarchicalModel` with animations that fit what it is (the user wants this), `MagickMobRenderer` (or a subclass), attributes and spawn rules in `ModEntityEvents`, a spawn egg, a loot table (its element item as a rare drop), a biome modifier, translations and a compendium page (Mobs, grouped by element). Mini-bosses show a boss bar via `entity/MiniBossBar`. Animation triggers use entity events (`broadcastEntityEvent`) with ids from 60 up, but never 63 (or 21, 35): the client intercepts those for vanilla mobs and crashes the packet.
- **Creative tab order is automatic** (`ModItems.sortedForTab`): blocks, weapons (the spellbook counts as a weapon), utilities (potions, the compendium), mobs (spawn eggs), then spells (element items and pages, grouped by element). New items need no manual listing.
- **Mod dependencies** (e.g. JEI) must be wrapped in `fg.deobf(...)` in `build.gradle` so they are remapped to dev mappings.
