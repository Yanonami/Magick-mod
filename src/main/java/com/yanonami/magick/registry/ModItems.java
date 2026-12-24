package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.EssenceItem;
import com.yanonami.magick.item.GuideBookItem;
import com.yanonami.magick.item.ManaPotionItem;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.spell.DecaySpell;
import com.yanonami.magick.spell.FloraSpell;
import com.yanonami.magick.spell.GravitySpell;
import net.minecraftforge.common.ForgeSpawnEggItem;
import com.yanonami.magick.spell.FireSpell;
import com.yanonami.magick.spell.AvalancheSpell;
import com.yanonami.magick.spell.BoulderSpell;
import com.yanonami.magick.spell.EarthWallSpell;
import com.yanonami.magick.spell.Spell;
import com.yanonami.magick.spell.FlameStepsSpell;
import com.yanonami.magick.spell.LightArsenalSpell;
import com.yanonami.magick.spell.LightningCrescentSpell;
import com.yanonami.magick.spell.WaterBoltSpell;
import com.yanonami.magick.spell.WaterBubbleSpell;
import com.yanonami.magick.spell.StoneFistsSpell;
import com.yanonami.magick.spell.StoneSpikesSpell;
import com.yanonami.magick.spell.IceSpell;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Magick.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Magick.MODID);

    public static final RegistryObject<Item> SPELLBOOK = ITEMS.register("spellbook",
            () -> new SpellbookItem(new Item.Properties().stacksTo(1)));

    /** Página "Decadência" (o id continua sigil_page para não perder as páginas já existentes). */
    public static final RegistryObject<Item> SIGIL_PAGE = ITEMS.register("sigil_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/sigil_page.png"),
                    new DecaySpell(), SpellElement.DEATH));

    /** Página "Flora" (o id continua wings_page para não perder as páginas já existentes). */
    public static final RegistryObject<Item> WINGS_PAGE = ITEMS.register("wings_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/wings_page.png"),
                    new FloraSpell(), SpellElement.NATURE));

    /** Página "Gravidade": raio contínuo que agarra, move e arremessa criaturas. */
    public static final RegistryObject<Item> GRAVITY_PAGE = ITEMS.register("gravity_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/gravity_page.png"),
                    new GravitySpell(), SpellElement.GRAVITY));

    // ---------- Terra ----------

    public static final RegistryObject<Item> BOULDER_PAGE = earthPage("boulder_page", new BoulderSpell());
    public static final RegistryObject<Item> SPIKES_PAGE = earthPage("spikes_page", new StoneSpikesSpell());
    public static final RegistryObject<Item> AVALANCHE_PAGE = earthPage("avalanche_page", new AvalancheSpell());
    public static final RegistryObject<Item> WALL_PAGE = earthPage("wall_page", new EarthWallSpell());
    public static final RegistryObject<Item> FISTS_PAGE = earthPage("fists_page", new StoneFistsSpell());

    private static RegistryObject<Item> earthPage(String id, Spell spell)
    {
        return page(id, spell, SpellElement.EARTH);
    }

    /** Página de magia com a arte em textures/page/<id>.png. */
    private static RegistryObject<Item> page(String id, Spell spell, SpellElement element)
    {
        return ITEMS.register(id, () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/" + id + ".png"), spell, element));
    }

    // ---------- Fogo, Água e Raio (segunda leva) ----------

    public static final RegistryObject<Item> FLAME_STEPS_PAGE = page("flame_steps_page", new FlameStepsSpell(), SpellElement.FIRE);
    public static final RegistryObject<Item> WATER_BOLT_PAGE = page("water_bolt_page", new WaterBoltSpell(), SpellElement.WATER);
    public static final RegistryObject<Item> WATER_BUBBLE_PAGE = page("water_bubble_page", new WaterBubbleSpell(), SpellElement.WATER);
    public static final RegistryObject<Item> LIGHTNING_PAGE = page("lightning_page", new LightningCrescentSpell(), SpellElement.LIGHTNING);

    // ---------- Ar e Luz ----------

    public static final RegistryObject<Item> HURRICANE_PAGE = page("hurricane_page", new com.yanonami.magick.spell.WindWingsSpell(), SpellElement.AIR); // id antigo mantido: agora são as Asas do Vendaval
    public static final RegistryObject<Item> LIGHT_ARSENAL_PAGE = page("light_arsenal_page", new LightArsenalSpell(), SpellElement.LIGHT);
    public static final RegistryObject<Item> LIGHT_CHAINS_PAGE = page("light_chains_page", new com.yanonami.magick.spell.LightChainsSpell(), SpellElement.LIGHT);

    // ---------- Fogo (terceira leva) ----------

    public static final RegistryObject<Item> SEARING_SLASH_PAGE = page("searing_slash_page", new com.yanonami.magick.spell.SearingSlashSpell(), SpellElement.FIRE);
    public static final RegistryObject<Item> EMBER_TIGER_PAGE = page("ember_tiger_page", new com.yanonami.magick.spell.EmberTigerSpell(), SpellElement.FIRE);
    public static final RegistryObject<Item> PHOENIX_PAGE = page("phoenix_page", new com.yanonami.magick.spell.PhoenixSpell(), SpellElement.FIRE);

    // ---------- Água (terceira leva) ----------

    public static final RegistryObject<Item> TIDE_SPEAR_PAGE = page("tide_spear_page", new com.yanonami.magick.spell.TideSpearSpell(), SpellElement.WATER);
    public static final RegistryObject<Item> TIDE_SERPENT_PAGE = page("tide_serpent_page", new com.yanonami.magick.spell.TideSerpentSpell(), SpellElement.WATER);
    public static final RegistryObject<Item> SPEAR_DELUGE_PAGE = page("spear_deluge_page", new com.yanonami.magick.spell.SpearDelugeSpell(), SpellElement.WATER);

    // ---------- Gelo (terceira leva) ----------

    public static final RegistryObject<Item> GLACIAL_CLAW_PAGE = page("glacial_claw_page", new com.yanonami.magick.spell.GlacialClawSpell(), SpellElement.ICE);
    public static final RegistryObject<Item> FROST_TREE_PAGE = page("frost_tree_page", new com.yanonami.magick.spell.FrostTreeSpell(), SpellElement.ICE);
    public static final RegistryObject<Item> WINTER_DRAGON_PAGE = page("winter_dragon_page", new com.yanonami.magick.spell.WinterDragonSpell(), SpellElement.ICE);

    // ---------- Natureza (terceira leva) ----------

    public static final RegistryObject<Item> THORN_WHIP_PAGE = page("thorn_whip_page", new com.yanonami.magick.spell.ThornWhipSpell(), SpellElement.NATURE);
    public static final RegistryObject<Item> VERDANT_STONES_PAGE = page("verdant_stones_page", new com.yanonami.magick.spell.VerdantStonesSpell(), SpellElement.NATURE);
    public static final RegistryObject<Item> VERDANT_WYRM_PAGE = page("verdant_wyrm_page", new com.yanonami.magick.spell.VerdantWyrmSpell(), SpellElement.NATURE);

    // ---------- Luz (terceira leva) ----------

    public static final RegistryObject<Item> FEATHER_VOLLEY_PAGE = page("feather_volley_page", new com.yanonami.magick.spell.FeatherVolleySpell(), SpellElement.LIGHT);
    public static final RegistryObject<Item> JUDGMENT_BLADE_PAGE = page("judgment_blade_page", new com.yanonami.magick.spell.JudgmentBladeSpell(), SpellElement.LIGHT);
    public static final RegistryObject<Item> RISING_SUN_PAGE = page("rising_sun_page", new com.yanonami.magick.spell.RisingSunSpell(), SpellElement.LIGHT);

    // ---------- Terra (terceira leva) ----------

    public static final RegistryObject<Item> SEISMIC_RIFT_PAGE = page("seismic_rift_page", new com.yanonami.magick.spell.SeismicRiftSpell(), SpellElement.EARTH);
    /** Páginas proibidas: só saem do acordo com o demônio da Arcana (sem receita). */
    public static final RegistryObject<Item> VULKHAR_HAND_PAGE = page("vulkhar_hand_page", new com.yanonami.magick.spell.VulkharHandSpell(), SpellElement.FIRE);
    public static final RegistryObject<Item> NHALGOR_MAW_PAGE = page("nhalgor_maw_page", new com.yanonami.magick.spell.NhalgorMawSpell(), SpellElement.WATER);
    public static final RegistryObject<Item> GORRUMAK_EYE_PAGE = page("gorrumak_eye_page", new com.yanonami.magick.spell.GorrumakEyeSpell(), SpellElement.EARTH);
    public static final RegistryObject<Item> ZHAERAK_HUNT_PAGE = page("zhaerak_hunt_page", new com.yanonami.magick.spell.ZhaerakHuntSpell(), SpellElement.LIGHTNING);
    public static final RegistryObject<Item> HRIMVALD_ANTLERS_PAGE = page("hrimvald_antlers_page", new com.yanonami.magick.spell.HrimvaldAntlersSpell(), SpellElement.ICE);
    public static final RegistryObject<Item> OUBLIATH_EYE_PAGE = page("oubliath_eye_page", new com.yanonami.magick.spell.OubliathEyeSpell(), SpellElement.GRAVITY);
    public static final RegistryObject<Item> MORVESSA_CHAINS_PAGE = page("morvessa_chains_page", new com.yanonami.magick.spell.MorvessaChainsSpell(), SpellElement.DEATH);
    public static final RegistryObject<Item> SYLMORROW_MAIDEN_PAGE = page("sylmorrow_maiden_page", new com.yanonami.magick.spell.SylmorrowMaidenSpell(), SpellElement.NATURE);
    public static final RegistryObject<Item> AURAEL_TEARS_PAGE = page("aurael_tears_page", new com.yanonami.magick.spell.AuraelTearsSpell(), SpellElement.LIGHT);
    public static final RegistryObject<Item> VELMORATH_PILLARS_PAGE = page("velmorath_pillars_page", new com.yanonami.magick.spell.VelmorathPillarsSpell(), SpellElement.LIGHT);
    public static final RegistryObject<Item> PATRON_ECHO_PAGE = page("patron_echo_page", new com.yanonami.magick.spell.PatronEchoSpell(), SpellElement.LIGHT);
    public static final RegistryObject<Item> KAWTHRUUN_FLOCK_PAGE = page("kawthruun_flock_page", new com.yanonami.magick.spell.KawthruunFlockSpell(), SpellElement.AIR);

    public static final RegistryObject<Item> TITAN_FIST_PAGE = page("titan_fist_page", new com.yanonami.magick.spell.TitanFistSpell(), SpellElement.EARTH);
    public static final RegistryObject<Item> EARTH_COLOSSUS_PAGE = page("earth_colossus_page", new com.yanonami.magick.spell.EarthColossusSpell(), SpellElement.EARTH);

    // ---------- Raio (terceira leva) ----------

    public static final RegistryObject<Item> VOLT_CHAIN_PAGE = page("volt_chain_page", new com.yanonami.magick.spell.VoltChainSpell(), SpellElement.LIGHTNING);
    public static final RegistryObject<Item> THUNDER_JAVELIN_PAGE = page("thunder_javelin_page", new com.yanonami.magick.spell.ThunderJavelinSpell(), SpellElement.LIGHTNING);
    public static final RegistryObject<Item> STORM_EYE_PAGE = page("storm_eye_page", new com.yanonami.magick.spell.StormEyeSpell(), SpellElement.LIGHTNING);

    // ---------- Ar (terceira leva) ----------

    public static final RegistryObject<Item> GALE_BLADE_PAGE = page("gale_blade_page", new com.yanonami.magick.spell.GaleBladeSpell(), SpellElement.AIR);
    public static final RegistryObject<Item> WIND_HAWK_PAGE = page("wind_hawk_page", new com.yanonami.magick.spell.WindHawkSpell(), SpellElement.AIR);
    public static final RegistryObject<Item> SKY_VORTEX_PAGE = page("sky_vortex_page", new com.yanonami.magick.spell.SkyVortexSpell(), SpellElement.AIR);

    // ---------- Gravidade (terceira leva) ----------

    public static final RegistryObject<Item> VOID_SKULL_PAGE = page("void_skull_page", new com.yanonami.magick.spell.VoidSkullSpell(), SpellElement.GRAVITY);
    public static final RegistryObject<Item> GRAVITY_WRAITH_PAGE = page("gravity_wraith_page", new com.yanonami.magick.spell.GravityWraithSpell(), SpellElement.GRAVITY);
    public static final RegistryObject<Item> SOUL_SINGULARITY_PAGE = page("soul_singularity_page", new com.yanonami.magick.spell.SoulSingularitySpell(), SpellElement.GRAVITY);

    // ---------- Morte (terceira leva) ----------

    public static final RegistryObject<Item> CRIMSON_LASH_PAGE = page("crimson_lash_page", new com.yanonami.magick.spell.CrimsonLashSpell(), SpellElement.DEATH);
    public static final RegistryObject<Item> BLOOD_BIND_PAGE = page("blood_bind_page", new com.yanonami.magick.spell.BloodBindSpell(), SpellElement.DEATH);
    public static final RegistryObject<Item> SCARLET_GARDEN_PAGE = page("scarlet_garden_page", new com.yanonami.magick.spell.ScarletGardenSpell(), SpellElement.DEATH);
    // Conjurações
    public static final RegistryObject<Item> THRONE_PAGE = page("throne_page", new com.yanonami.magick.spell.ConjurationSpell(
            com.yanonami.magick.entity.ConjurationEntity.Kind.THRONE, 64, 480), SpellElement.LIGHT);
    public static final RegistryObject<Item> DECK_PAGE = page("deck_page", new com.yanonami.magick.spell.ConjurationSpell(
            com.yanonami.magick.entity.ConjurationEntity.Kind.CARDS, 44, 180), SpellElement.AIR);
    public static final RegistryObject<Item> SOUL_BEAST_PAGE = page("soul_beast_page", new com.yanonami.magick.spell.ConjurationSpell(
            com.yanonami.magick.entity.ConjurationEntity.Kind.SOUL_BEAST, 50, 220), SpellElement.DEATH);
    public static final RegistryObject<Item> GEODE_PAGE = page("geode_page", new com.yanonami.magick.spell.ConjurationSpell(
            com.yanonami.magick.entity.ConjurationEntity.Kind.GEODES, 52, 240), SpellElement.EARTH);
    public static final RegistryObject<Item> DRAGON_ROAR_PAGE = page("dragon_roar_page", new com.yanonami.magick.spell.ConjurationSpell(
            com.yanonami.magick.entity.ConjurationEntity.Kind.DRAGON, 60, 440), SpellElement.FIRE);
    public static final RegistryObject<Item> INK_EMBRACE_PAGE = page("ink_embrace_page", new com.yanonami.magick.spell.ConjurationSpell(
            com.yanonami.magick.entity.ConjurationEntity.Kind.INK, 54, 320), SpellElement.WATER);
    // Quarta leva (uma por elemento, todas na SpellworkEntity)
    public static final RegistryObject<Item> EMBER_ANVIL_PAGE = work("ember_anvil_page", com.yanonami.magick.entity.SpellworkEntity.Kind.ANVIL, 48, 260);
    public static final RegistryObject<Item> GEYSER_TRAIL_PAGE = work("geyser_trail_page", com.yanonami.magick.entity.SpellworkEntity.Kind.GEYSERS, 40, 200);
    public static final RegistryObject<Item> GRANITE_PENDULUM_PAGE = work("granite_pendulum_page", com.yanonami.magick.entity.SpellworkEntity.Kind.PENDULUM, 50, 240);
    public static final RegistryObject<Item> COIL_CAGE_PAGE = work("coil_cage_page", com.yanonami.magick.entity.SpellworkEntity.Kind.COILS, 56, 300);
    public static final RegistryObject<Item> ROLLING_AVALANCHE_PAGE = work("rolling_avalanche_page", com.yanonami.magick.entity.SpellworkEntity.Kind.AVALANCHE, 38, 180);
    public static final RegistryObject<Item> HEAVY_MOON_PAGE = work("heavy_moon_page", com.yanonami.magick.entity.SpellworkEntity.Kind.MOON, 52, 280);
    public static final RegistryObject<Item> FUNERAL_BELL_PAGE = work("funeral_bell_page", com.yanonami.magick.entity.SpellworkEntity.Kind.BELL, 58, 320);
    public static final RegistryObject<Item> HUNGRY_GARDEN_PAGE = work("hungry_garden_page", com.yanonami.magick.entity.SpellworkEntity.Kind.FLYTRAPS, 44, 260);
    public static final RegistryObject<Item> SUN_PRISM_PAGE = work("sun_prism_page", com.yanonami.magick.entity.SpellworkEntity.Kind.PRISM, 50, 240);
    public static final RegistryObject<Item> GALE_DISC_PAGE = work("gale_disc_page", com.yanonami.magick.entity.SpellworkEntity.Kind.DISC, 30, 120);

    private static RegistryObject<Item> work(String id, com.yanonami.magick.entity.SpellworkEntity.Kind kind, int mana, int cooldown)
    {
        return page(id, new com.yanonami.magick.spell.SpellworkSpell(kind, mana, cooldown), kind.element);
    }

    // ---------- Itens de elemento (um por elemento, pedido no ritual de toda magia dele) ----------

    private static final java.util.Map<SpellElement, RegistryObject<Item>> ESSENCES = new java.util.EnumMap<>(SpellElement.class);

    public static final RegistryObject<Item> CURSED_BONE = essence("cursed_bone", SpellElement.DEATH);
    public static final RegistryObject<Item> LIVING_SEED = essence("living_seed", SpellElement.NATURE);
    public static final RegistryObject<Item> VOID_CORE = essence("void_core", SpellElement.GRAVITY);
    public static final RegistryObject<Item> ETERNAL_EMBER = essence("eternal_ember", SpellElement.FIRE);
    public static final RegistryObject<Item> GLACIAL_CRYSTAL = essence("glacial_crystal", SpellElement.ICE);
    public static final RegistryObject<Item> STONE_HEART = essence("stone_heart", SpellElement.EARTH);
    public static final RegistryObject<Item> AQUATIC_CARAPACE = essence("aquatic_carapace", SpellElement.WATER);
    public static final RegistryObject<Item> STORM_CRYSTAL = essence("storm_crystal", SpellElement.LIGHTNING);
    public static final RegistryObject<Item> WIND_FEATHER = essence("wind_feather", SpellElement.AIR);
    public static final RegistryObject<Item> SUN_SHARD = essence("sun_shard", SpellElement.LIGHT);

    // ---------- Joias: anel, colar e bracelete de cada elemento ("<metal>_ring", ...) ----------

    private static final java.util.Map<com.yanonami.magick.jewel.JewelKind, java.util.Map<SpellElement, RegistryObject<Item>>> JEWELS =
            new java.util.EnumMap<>(com.yanonami.magick.jewel.JewelKind.class);

    static
    {
        for (com.yanonami.magick.jewel.JewelKind kind : com.yanonami.magick.jewel.JewelKind.values())
        {
            java.util.Map<SpellElement, RegistryObject<Item>> byElement = new java.util.EnumMap<>(SpellElement.class);
            for (SpellElement e : SpellElement.values())
                byElement.put(e, ITEMS.register(com.yanonami.magick.armor.Metal.of(e).id + "_" + kind.id,
                        () -> new com.yanonami.magick.jewel.JewelItem(kind, e)));
            JEWELS.put(kind, byElement);
        }
    }

    public static Item jewel(com.yanonami.magick.jewel.JewelKind kind, SpellElement element)
    {
        return JEWELS.get(kind).get(element).get();
    }

    private static RegistryObject<Item> essence(String id, SpellElement element)
    {
        RegistryObject<Item> item = ITEMS.register(id, () -> new EssenceItem(new Item.Properties(), element));
        ESSENCES.put(element, item);
        return item;
    }

    /** O item do elemento. */
    public static Item essence(SpellElement element)
    {
        return ESSENCES.get(element).get();
    }

    /** Ovo do Golem de Sopa. */
    public static final RegistryObject<Item> SOUP_GOLEM_SPAWN_EGG = ITEMS.register("soup_golem_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SOUP_GOLEM, 0x2E2E34, 0xD9622B, new Item.Properties()));
    public static final RegistryObject<Item> PAN_SPIDER_SPAWN_EGG = ITEMS.register("pan_spider_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PAN_SPIDER, 0x2A2A30, 0xF2C23A, new Item.Properties()));
    public static final RegistryObject<Item> FURNACE_KNIGHT_SPAWN_EGG = ITEMS.register("furnace_knight_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FURNACE_KNIGHT, 0x4A5868, 0xFF8A22, new Item.Properties()));
    public static final RegistryObject<Item> PALE_KRAKEN_SPAWN_EGG = ITEMS.register("pale_kraken_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PALE_KRAKEN, 0xC6D6DC, 0x5E7684, new Item.Properties()));
    public static final RegistryObject<Item> FROG_WANDERER_SPAWN_EGG = ITEMS.register("frog_wanderer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FROG_WANDERER, 0x5E9A3A, 0xC8B898, new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_MAW_SPAWN_EGG = ITEMS.register("shadow_maw_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SHADOW_MAW, 0x16181C, 0x3AF0C8, new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_ALPHA_SPAWN_EGG = ITEMS.register("shadow_alpha_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SHADOW_ALPHA, 0x101216, 0x48E0FF, new Item.Properties()));
    public static final RegistryObject<Item> INK_KNIGHT_SPAWN_EGG = ITEMS.register("ink_knight_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.INK_KNIGHT, 0x22304A, 0xD8D0C0, new Item.Properties()));
    public static final RegistryObject<Item> CARNIVOROUS_DRYAD_SPAWN_EGG = ITEMS.register("carnivorous_dryad_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CARNIVOROUS_DRYAD, 0x5A9A2E, 0xE0507A, new Item.Properties()));
    public static final RegistryObject<Item> GROVE_KNIGHT_SPAWN_EGG = ITEMS.register("grove_knight_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GROVE_KNIGHT, 0x4A3A2A, 0x7AA83A, new Item.Properties()));

    public static final RegistryObject<Item> TOME_GOLEM_SPAWN_EGG = ITEMS.register("tome_golem_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TOME_GOLEM, 0x6A2A22, 0xC060FF, new Item.Properties()));
    public static final RegistryObject<Item> BLADE_PENITENT_SPAWN_EGG = ITEMS.register("blade_penitent_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BLADE_PENITENT, 0x16121A, 0xA8241E, new Item.Properties()));
    public static final RegistryObject<Item> CANINE_SISTER_SPAWN_EGG = ITEMS.register("canine_sister_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CANINE_SISTER, 0xF2F0EA, 0xD8924A, new Item.Properties()));
    public static final RegistryObject<Item> WANDERING_LANTERN_SPAWN_EGG = ITEMS.register("wandering_lantern_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WANDERING_LANTERN, 0xB88A3A, 0xFFE08A, new Item.Properties()));
    public static final RegistryObject<Item> STILT_REAPER_SPAWN_EGG = ITEMS.register("stilt_reaper_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STILT_REAPER, 0x3A3F4A, 0x9FF0DC, new Item.Properties()));
    public static final RegistryObject<Item> APPLE_JESTER_SPAWN_EGG = ITEMS.register("apple_jester_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.APPLE_JESTER, 0xC8262A, 0x3A8A3A, new Item.Properties()));
    public static final RegistryObject<Item> FROST_CAT_SPAWN_EGG = ITEMS.register("frost_cat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FROST_CAT, 0xDDEBF5, 0x48C8FF, new Item.Properties()));
    public static final RegistryObject<Item> THUNDER_BARD_SPAWN_EGG = ITEMS.register("thunder_bard_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.THUNDER_BARD, 0x6A2A8A, 0xFFE040, new Item.Properties()));
    public static final RegistryObject<Item> MOSS_COLOSSUS_SPAWN_EGG = ITEMS.register("moss_colossus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MOSS_COLOSSUS, 0x4A4E58, 0x40E0C0, new Item.Properties()));
    public static final RegistryObject<Item> GEODE_TORTOISE_SPAWN_EGG = ITEMS.register("geode_tortoise_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GEODE_TORTOISE, 0x6E6660, 0xB070FF, new Item.Properties()));
    public static final RegistryObject<Item> MOLE_SAPPER_SPAWN_EGG = ITEMS.register("mole_sapper_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MOLE_SAPPER, 0x3A2E34, 0xD8A830, new Item.Properties()));
    public static final RegistryObject<Item> SPARK_FERRET_SPAWN_EGG = ITEMS.register("spark_ferret_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SPARK_FERRET, 0xE08A34, 0x6AD8FF, new Item.Properties()));
    public static final RegistryObject<Item> STORM_JELLY_SPAWN_EGG = ITEMS.register("storm_jelly_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STORM_JELLY, 0xC4CCD8, 0xFFE84A, new Item.Properties()));
    public static final RegistryObject<Item> RIME_WRAITH_SPAWN_EGG = ITEMS.register("rime_wraith_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RIME_WRAITH, 0x6A8AB4, 0x6AE8FF, new Item.Properties()));
    public static final RegistryObject<Item> GLACIER_RAM_SPAWN_EGG = ITEMS.register("glacier_ram_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GLACIER_RAM, 0xF6FAFE, 0x8AD4F4, new Item.Properties()));
    public static final RegistryObject<Item> REEF_CRAB_SPAWN_EGG = ITEMS.register("reef_crab_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.REEF_CRAB, 0xD0582E, 0x4AD8C8, new Item.Properties()));
    public static final RegistryObject<Item> ORBIT_MOTH_SPAWN_EGG = ITEMS.register("orbit_moth_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ORBIT_MOTH, 0x3A2A66, 0xF070E0, new Item.Properties()));
    public static final RegistryObject<Item> EMBER_SALAMANDER_SPAWN_EGG = ITEMS.register("ember_salamander_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EMBER_SALAMANDER, 0x3A2420, 0xFF8A20, new Item.Properties()));
    public static final RegistryObject<Item> ABYSS_ANGLER_SPAWN_EGG = ITEMS.register("abyss_angler_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ABYSS_ANGLER, 0x1E2A3A, 0x4AE0FF, new Item.Properties()));
    public static final RegistryObject<Item> BOULDER_ARMADILLO_SPAWN_EGG = ITEMS.register("boulder_armadillo_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BOULDER_ARMADILLO, 0x8A7A66, 0xE0A04A, new Item.Properties()));
    public static final RegistryObject<Item> THUNDER_CROW_SPAWN_EGG = ITEMS.register("thunder_crow_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.THUNDER_CROW, 0x1A1E2E, 0x7AD8FF, new Item.Properties()));
    public static final RegistryObject<Item> FROST_BEETLE_SPAWN_EGG = ITEMS.register("frost_beetle_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FROST_BEETLE, 0x1E2A40, 0xB8F0FF, new Item.Properties()));
    public static final RegistryObject<Item> VOID_SNAIL_SPAWN_EGG = ITEMS.register("void_snail_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VOID_SNAIL, 0x14101E, 0xE070FF, new Item.Properties()));
    public static final RegistryObject<Item> GRAVE_VULTURE_SPAWN_EGG = ITEMS.register("grave_vulture_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GRAVE_VULTURE, 0x2E2622, 0x6AFFB0, new Item.Properties()));
    public static final RegistryObject<Item> WIZARD_SPAWN_EGG = ITEMS.register("wizard_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WIZARD, 0x3A2A5A, 0xE0C060, new Item.Properties()));
    public static final RegistryObject<Item> MOSS_BOAR_SPAWN_EGG = ITEMS.register("moss_boar_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MOSS_BOAR, 0x4A8A30, 0xE06AA0, new Item.Properties()));
    public static final RegistryObject<Item> GLASS_SENTINEL_SPAWN_EGG = ITEMS.register("glass_sentinel_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GLASS_SENTINEL, 0xC8A040, 0xFFF8C0, new Item.Properties()));
    public static final RegistryObject<Item> SKY_RAY_SPAWN_EGG = ITEMS.register("sky_ray_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SKY_RAY, 0x6A9AC8, 0xC8F8FF, new Item.Properties()));
    public static final RegistryObject<Item> SPORE_SHAMBLER_SPAWN_EGG = ITEMS.register("spore_shambler_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SPORE_SHAMBLER, 0x9A3A28, 0x7AF0C0, new Item.Properties()));
    public static final RegistryObject<Item> SUN_STAG_SPAWN_EGG = ITEMS.register("sun_stag_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SUN_STAG, 0xFAF6EE, 0xF0C040, new Item.Properties()));
    public static final RegistryObject<Item> KITE_SERPENT_SPAWN_EGG = ITEMS.register("kite_serpent_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.KITE_SERPENT, 0xD83A2A, 0x2AA8A0, new Item.Properties()));
    public static final RegistryObject<Item> VELMORATH_SPAWN_EGG = ITEMS.register("velmorath_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VELMORATH, 0x1A1722, 0xFF9A20, new Item.Properties()));
    public static final RegistryObject<Item> POMPOM_SPAWN_EGG = ITEMS.register("pompom_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.POMPOM, 0xF4F0EC, 0xB01022, new Item.Properties()));
    public static final RegistryObject<Item> THEATER_TICKET = ITEMS.register("theater_ticket", com.yanonami.magick.theater.TheaterTicketItem::new);
    public static final RegistryObject<Item> FIRE_PATRON_SPAWN_EGG = ITEMS.register("fire_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FIRE_PATRON, 0xC2481E, 0xFFC830, new Item.Properties()));
    public static final RegistryObject<Item> WATER_PATRON_SPAWN_EGG = ITEMS.register("water_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WATER_PATRON, 0xF0ECE4, 0x1E5AB4, new Item.Properties()));
    public static final RegistryObject<Item> EARTH_PATRON_SPAWN_EGG = ITEMS.register("earth_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EARTH_PATRON, 0xC02C2C, 0xF2EEE6, new Item.Properties()));
    public static final RegistryObject<Item> LIGHTNING_PATRON_SPAWN_EGG = ITEMS.register("lightning_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LIGHTNING_PATRON, 0x7C98C8, 0xF39A2A, new Item.Properties()));
    public static final RegistryObject<Item> ICE_PATRON_SPAWN_EGG = ITEMS.register("ice_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ICE_PATRON, 0xF4F6FA, 0x9FD4F0, new Item.Properties()));
    public static final RegistryObject<Item> GRAVITY_PATRON_SPAWN_EGG = ITEMS.register("gravity_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GRAVITY_PATRON, 0x4A3A66, 0x9A6AD8, new Item.Properties()));
    public static final RegistryObject<Item> DEATH_PATRON_SPAWN_EGG = ITEMS.register("death_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DEATH_PATRON, 0xF2F0F2, 0xC02A2E, new Item.Properties()));
    public static final RegistryObject<Item> NATURE_PATRON_SPAWN_EGG = ITEMS.register("nature_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.NATURE_PATRON, 0x8A5A30, 0x4AA83A, new Item.Properties()));
    public static final RegistryObject<Item> LIGHT_PATRON_SPAWN_EGG = ITEMS.register("light_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LIGHT_PATRON, 0xF4EEDC, 0xE0B050, new Item.Properties()));
    public static final RegistryObject<Item> AIR_PATRON_SPAWN_EGG = ITEMS.register("air_patron_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.AIR_PATRON, 0xF0E6D2, 0x3AA8C8, new Item.Properties()));

    /** Página "Fogo": projétil que estoura em velas que derretem e explodem. */
    public static final RegistryObject<Item> FIRE_PAGE = ITEMS.register("fire_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/fire_page.png"),
                    new FireSpell(), SpellElement.FIRE));

    /** Página "Gelo": estacas em arco sobre o jogador, lançadas teleguiadas. */
    public static final RegistryObject<Item> ICE_PAGE = ITEMS.register("ice_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/ice_page.png"),
                    new IceSpell(), SpellElement.ICE));

    /** Compêndio Arcano: livro de consulta com as receitas de todas as magias. */
    public static final RegistryObject<Item> ARCANE_COMPENDIUM = ITEMS.register("arcane_compendium",
            () -> new GuideBookItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> MANA_POTION = ITEMS.register("mana_potion",
            () -> new ManaPotionItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SORCERY_TABLE = ITEMS.register("sorcery_table",
            () -> new BlockItem(ModBlocks.SORCERY_TABLE.get(), new Item.Properties()));

    public static final RegistryObject<Item> ARCANE_TABLE = ITEMS.register("arcane_table",
            () -> new BlockItem(ModBlocks.ARCANE_TABLE.get(), new Item.Properties()));

    public static final RegistryObject<Item> RUNE_STONE = ITEMS.register("rune_stone",
            () -> new BlockItem(ModBlocks.RUNE_STONE.get(), new Item.Properties()));

    public static final RegistryObject<Item> RUNE_STONE_CORNER = ITEMS.register("rune_stone_corner",
            () -> new BlockItem(ModBlocks.RUNE_STONE_CORNER.get(), new Item.Properties()));

    public static final RegistryObject<Item> RUNE_PILLAR = ITEMS.register("rune_pillar",
            () -> new BlockItem(ModBlocks.RUNE_PILLAR.get(), new Item.Properties()));

    public static final RegistryObject<Item> PATRON_ALTAR = ITEMS.register("patron_altar",
            () -> new BlockItem(ModBlocks.PATRON_ALTAR.get(), new Item.Properties()));

    public static final RegistryObject<Item> SACRIFICIAL_ALTAR = ITEMS.register("sacrificial_altar",
            () -> new BlockItem(ModBlocks.SACRIFICIAL_ALTAR.get(), new Item.Properties()));

    public static final RegistryObject<Item> SOUL_BRAZIER = ITEMS.register("soul_brazier",
            () -> new BlockItem(ModBlocks.SOUL_BRAZIER.get(), new Item.Properties()));

    public static final RegistryObject<Item> ARCANE_MIRROR = ITEMS.register("arcane_mirror",
            () -> new BlockItem(ModBlocks.ARCANE_MIRROR.get(), new Item.Properties()));

    public static final RegistryObject<Item> BLOODSTONE = ITEMS.register("bloodstone",
            () -> new BlockItem(ModBlocks.BLOODSTONE.get(), new Item.Properties()));

    public static final RegistryObject<Item> FIRE_PATRON_FRAGMENT = ITEMS.register("fire_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.FIRE));

    public static final RegistryObject<Item> WATER_PATRON_FRAGMENT = ITEMS.register("water_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.WATER));

    public static final RegistryObject<Item> EARTH_PATRON_FRAGMENT = ITEMS.register("earth_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.EARTH));

    public static final RegistryObject<Item> LIGHTNING_PATRON_FRAGMENT = ITEMS.register("lightning_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.LIGHTNING));

    public static final RegistryObject<Item> ICE_PATRON_FRAGMENT = ITEMS.register("ice_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.ICE));

    public static final RegistryObject<Item> GRAVITY_PATRON_FRAGMENT = ITEMS.register("gravity_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.GRAVITY));

    public static final RegistryObject<Item> DEATH_PATRON_FRAGMENT = ITEMS.register("death_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.DEATH));

    public static final RegistryObject<Item> NATURE_PATRON_FRAGMENT = ITEMS.register("nature_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.NATURE));

    public static final RegistryObject<Item> LIGHT_PATRON_FRAGMENT = ITEMS.register("light_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.LIGHT));

    public static final RegistryObject<Item> AIR_PATRON_FRAGMENT = ITEMS.register("air_patron_fragment",
            () -> new com.yanonami.magick.item.PatronFragmentItem(new Item.Properties().stacksTo(64).rarity(net.minecraft.world.item.Rarity.EPIC), SpellElement.AIR));

    public static final RegistryObject<Item> SACRIFICIAL_DAGGER = ITEMS.register("sacrificial_dagger",
            () -> new com.yanonami.magick.item.SacrificialDaggerItem(new Item.Properties().stacksTo(1).rarity(net.minecraft.world.item.Rarity.RARE)));
    public static final RegistryObject<Item> PATRON_COMPASS = ITEMS.register("patron_compass",
            () -> new com.yanonami.magick.item.PatronCompassItem(new Item.Properties().stacksTo(1).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    /** Itens de teste (só no criativo). */
    public static final RegistryObject<Item> TEST_HOURGLASS = ITEMS.register("test_hourglass",
            () -> new com.yanonami.magick.item.TestItem(true, new Item.Properties().stacksTo(1).rarity(net.minecraft.world.item.Rarity.EPIC)));
    public static final RegistryObject<Item> TEST_CHALICE = ITEMS.register("test_chalice",
            () -> new com.yanonami.magick.item.TestItem(false, new Item.Properties().stacksTo(1).rarity(net.minecraft.world.item.Rarity.EPIC)));

    public static final RegistryObject<CreativeModeTab> MAGICK_TAB = TABS.register("magick", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.magick"))
            .icon(() -> SPELLBOOK.get().getDefaultInstance())
            .displayItems((parameters, output) -> sortedForTab().forEach(output::accept))
            .build());

    /**
     * Todos os itens do mod, na ordem da aba do criativo: blocos, armas (o Livro de Magias conta como
     * arma), utilitários (poções, o Compêndio), mobs (ovos), e por último as magias: os itens de
     * elemento e as páginas, agrupados por elemento. Item novo entra sozinho no grupo certo.
     */
    private static java.util.List<Item> sortedForTab()
    {
        java.util.List<Item> items = new java.util.ArrayList<>(ITEMS.getEntries().stream().map(RegistryObject::get).toList());
        java.util.Map<Item, Integer> order = new java.util.HashMap<>();
        for (int i = 0; i < items.size(); i++)
            order.put(items.get(i), i);
        items.sort(java.util.Comparator.comparingInt(ModItems::tabGroup)
                .thenComparingInt(item -> item instanceof SpellPageItem page ? page.getElement().ordinal()
                        : item instanceof com.yanonami.magick.armor.MagickArmorItem armor ? armor.set().element.ordinal()
                        : item instanceof com.yanonami.magick.armor.RelicItem relic ? relic.relic.element.ordinal()
                        : item instanceof com.yanonami.magick.weapon.WeaponItem weapon ? weapon.weapon().element.ordinal()
                        : item instanceof com.yanonami.magick.jewel.JewelItem jewel ? jewel.element.ordinal()
                        : item instanceof EssenceItem essence ? essence.getElement().ordinal() : 0)
                .thenComparingInt(item -> item instanceof EssenceItem ? 0 : 1)
                .thenComparingInt(order::get));
        return items;
    }

    /** Grupo do item na aba do criativo (menor vem primeiro). */
    private static int tabGroup(Item item)
    {
        if (item instanceof BlockItem)
            return 0;
        if (item instanceof SpellbookItem || item instanceof net.minecraft.world.item.SwordItem
                || item instanceof net.minecraft.world.item.ProjectileWeaponItem
                || item instanceof net.minecraft.world.item.ArmorItem
                || item instanceof com.yanonami.magick.jewel.JewelItem)
            return 1;
        if (item instanceof net.minecraft.world.item.SpawnEggItem)
            return 3;
        if (item instanceof SpellPageItem || item instanceof EssenceItem)
            return 4;
        return 2; // utilitários: poções, Compêndio e o resto
    }

    private ModItems() {}

    public static void register(IEventBus modBus)
    {
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}
