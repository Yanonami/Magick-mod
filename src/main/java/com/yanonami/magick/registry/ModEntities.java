package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.DecayBoltEntity;
import com.yanonami.magick.entity.CarnivorousDryadEntity;
import com.yanonami.magick.entity.GroveKnightEntity;
import com.yanonami.magick.entity.InkBlobEntity;
import com.yanonami.magick.entity.InkGlobEntity;
import com.yanonami.magick.entity.InkKnightEntity;
import com.yanonami.magick.entity.PoisonSeedEntity;
import com.yanonami.magick.entity.ShadowMawEntity;
import com.yanonami.magick.entity.ShadowAlphaEntity;
import com.yanonami.magick.entity.FrogWandererEntity;
import com.yanonami.magick.entity.FurnaceKnightEntity;
import com.yanonami.magick.entity.PaleKrakenEntity;
import com.yanonami.magick.entity.PanSpiderEntity;
import com.yanonami.magick.entity.HurricaneEntity;
import com.yanonami.magick.entity.LightBladeEntity;
import com.yanonami.magick.entity.FloraSeedEntity;
import com.yanonami.magick.entity.FloraTreeEntity;
import com.yanonami.magick.entity.FireboltEntity;
import com.yanonami.magick.entity.LightningCrescentEntity;
import com.yanonami.magick.entity.WaterBoltEntity;
import com.yanonami.magick.entity.WaterBubbleEntity;
import com.yanonami.magick.entity.AvalancheEntity;
import com.yanonami.magick.entity.BoulderEntity;
import com.yanonami.magick.entity.StoneSpikeEntity;
import com.yanonami.magick.entity.BoilingFlameEntity;
import com.yanonami.magick.entity.SoupGolemEntity;
import com.yanonami.magick.entity.IceSpikeEntity;
import com.yanonami.magick.entity.MeltingCandleEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities
{
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Magick.MODID);

    public static final RegistryObject<EntityType<DecayBoltEntity>> DECAY_BOLT = ENTITIES.register("decay_bolt",
            () -> EntityType.Builder.<DecayBoltEntity>of(DecayBoltEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("decay_bolt"));

    public static final RegistryObject<EntityType<FloraSeedEntity>> FLORA_SEED = ENTITIES.register("flora_seed",
            () -> EntityType.Builder.<FloraSeedEntity>of(FloraSeedEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("flora_seed"));

    public static final RegistryObject<EntityType<FloraTreeEntity>> FLORA_TREE = ENTITIES.register("flora_tree",
            () -> EntityType.Builder.<FloraTreeEntity>of(FloraTreeEntity::new, MobCategory.MISC)
                    .sized(1.6f, 3.4f)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(20)
                    .build("flora_tree"));

    public static final RegistryObject<EntityType<FireboltEntity>> FIREBOLT = ENTITIES.register("firebolt",
            () -> EntityType.Builder.<FireboltEntity>of(FireboltEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(6)
                    .updateInterval(5)
                    .build("firebolt"));

    public static final RegistryObject<EntityType<MeltingCandleEntity>> MELTING_CANDLE = ENTITIES.register("melting_candle",
            () -> EntityType.Builder.<MeltingCandleEntity>of(MeltingCandleEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.5f)
                    .fireImmune()
                    .clientTrackingRange(6)
                    .updateInterval(2)
                    .build("melting_candle"));

    public static final RegistryObject<EntityType<IceSpikeEntity>> ICE_SPIKE = ENTITIES.register("ice_spike",
            () -> EntityType.Builder.<IceSpikeEntity>of(IceSpikeEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("ice_spike"));

    public static final RegistryObject<EntityType<SoupGolemEntity>> SOUP_GOLEM = ENTITIES.register("soup_golem",
            () -> EntityType.Builder.of(SoupGolemEntity::new, MobCategory.CREATURE)
                    .sized(0.75f, 0.9f)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build("soup_golem"));

    public static final RegistryObject<EntityType<PanSpiderEntity>> PAN_SPIDER = ENTITIES.register("pan_spider",
            () -> EntityType.Builder.of(PanSpiderEntity::new, MobCategory.MONSTER)
                    .sized(0.95f, 0.6f)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build("pan_spider"));

    public static final RegistryObject<EntityType<FurnaceKnightEntity>> FURNACE_KNIGHT = ENTITIES.register("furnace_knight",
            () -> EntityType.Builder.of(FurnaceKnightEntity::new, MobCategory.MISC)
                    .sized(0.9f, 1.95f)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .build("furnace_knight"));

    public static final RegistryObject<EntityType<PaleKrakenEntity>> PALE_KRAKEN = ENTITIES.register("pale_kraken",
            () -> EntityType.Builder.of(PaleKrakenEntity::new, MobCategory.MONSTER)
                    .sized(3.2f, 1.9f)
                    .clientTrackingRange(10)
                    .build("pale_kraken"));

    public static final RegistryObject<EntityType<FrogWandererEntity>> FROG_WANDERER = ENTITIES.register("frog_wanderer",
            () -> EntityType.Builder.of(FrogWandererEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 1.3f)
                    .clientTrackingRange(8)
                    .build("frog_wanderer"));

    public static final RegistryObject<EntityType<ShadowMawEntity>> SHADOW_MAW = ENTITIES.register("shadow_maw",
            () -> EntityType.Builder.of(ShadowMawEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 1.1f)
                    .clientTrackingRange(8)
                    .build("shadow_maw"));

    public static final RegistryObject<EntityType<ShadowAlphaEntity>> SHADOW_ALPHA = ENTITIES.register("shadow_alpha",
            () -> EntityType.Builder.of(ShadowAlphaEntity::new, MobCategory.MONSTER)
                    .sized(1.3f, 1.8f)
                    .clientTrackingRange(10)
                    .build("shadow_alpha"));

    public static final RegistryObject<EntityType<InkKnightEntity>> INK_KNIGHT = ENTITIES.register("ink_knight",
            () -> EntityType.Builder.of(InkKnightEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 2.0f)
                    .clientTrackingRange(8)
                    .build("ink_knight"));

    public static final RegistryObject<EntityType<InkBlobEntity>> INK_BLOB = ENTITIES.register("ink_blob",
            () -> EntityType.Builder.of(InkBlobEntity::new, MobCategory.MONSTER)
                    .sized(0.5f, 0.55f)
                    .clientTrackingRange(8)
                    .build("ink_blob"));

    public static final RegistryObject<EntityType<CarnivorousDryadEntity>> CARNIVOROUS_DRYAD = ENTITIES.register("carnivorous_dryad",
            () -> EntityType.Builder.of(CarnivorousDryadEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 1.8f)
                    .clientTrackingRange(8)
                    .build("carnivorous_dryad"));

    public static final RegistryObject<EntityType<GroveKnightEntity>> GROVE_KNIGHT = ENTITIES.register("grove_knight",
            () -> EntityType.Builder.of(GroveKnightEntity::new, MobCategory.CREATURE)
                    .sized(1.8f, 2.0f)
                    .clientTrackingRange(10)
                    .build("grove_knight"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.TomeGolemEntity>> TOME_GOLEM = ENTITIES.register("tome_golem",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.TomeGolemEntity::new, MobCategory.MONSTER)
                    .sized(1.5f, 2.7f)
                    .clientTrackingRange(10)
                    .build("tome_golem"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.BladePenitentEntity>> BLADE_PENITENT = ENTITIES.register("blade_penitent",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.BladePenitentEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 2.3f)
                    .clientTrackingRange(10)
                    .build("blade_penitent"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.CanineSisterEntity>> CANINE_SISTER = ENTITIES.register("canine_sister",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.CanineSisterEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 1.7f)
                    .clientTrackingRange(10)
                    .build("canine_sister"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WanderingLanternEntity>> WANDERING_LANTERN = ENTITIES.register("wandering_lantern",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.WanderingLanternEntity::new, MobCategory.MONSTER)
                    .sized(0.5f, 1.0f)
                    .clientTrackingRange(8)
                    .build("wandering_lantern"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.FlyingTomeEntity>> FLYING_TOME = ENTITIES.register("flying_tome",
            () -> EntityType.Builder.<com.yanonami.magick.entity.FlyingTomeEntity>of(com.yanonami.magick.entity.FlyingTomeEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(6)
                    .updateInterval(10)
                    .build("flying_tome"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.FlyingBladeEntity>> FLYING_BLADE = ENTITIES.register("flying_blade",
            () -> EntityType.Builder.<com.yanonami.magick.entity.FlyingBladeEntity>of(com.yanonami.magick.entity.FlyingBladeEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f)
                    .clientTrackingRange(6)
                    .updateInterval(10)
                    .build("flying_blade"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.StiltReaperEntity>> STILT_REAPER = ENTITIES.register("stilt_reaper",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.StiltReaperEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 3.4f)
                    .clientTrackingRange(10)
                    .build("stilt_reaper"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.AppleJesterEntity>> APPLE_JESTER = ENTITIES.register("apple_jester",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.AppleJesterEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.3f)
                    .clientTrackingRange(8)
                    .build("apple_jester"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.FrostCatEntity>> FROST_CAT = ENTITIES.register("frost_cat",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.FrostCatEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 1.3f)
                    .clientTrackingRange(10)
                    .build("frost_cat"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ThunderBardEntity>> THUNDER_BARD = ENTITIES.register("thunder_bard",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.ThunderBardEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.4f)
                    .clientTrackingRange(10)
                    .build("thunder_bard"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WindAppleEntity>> WIND_APPLE = ENTITIES.register("wind_apple",
            () -> EntityType.Builder.<com.yanonami.magick.entity.WindAppleEntity>of(com.yanonami.magick.entity.WindAppleEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f)
                    .clientTrackingRange(6)
                    .updateInterval(10)
                    .build("wind_apple"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.MossColossusEntity>> MOSS_COLOSSUS = ENTITIES.register("moss_colossus",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.MossColossusEntity::new, MobCategory.MONSTER)
                    .sized(2.4f, 3.2f)
                    .clientTrackingRange(12)
                    .build("moss_colossus"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ColossusRockEntity>> COLOSSUS_ROCK = ENTITIES.register("colossus_rock",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ColossusRockEntity>of(com.yanonami.magick.entity.ColossusRockEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f)
                    .clientTrackingRange(8)
                    .updateInterval(10)
                    .build("colossus_rock"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.FirePatronEntity>> FIRE_PATRON = ENTITIES.register("fire_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.FirePatronEntity::new, MobCategory.MONSTER)
                    .sized(0.95f, 1.4f)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .build("fire_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.PatronFireballEntity>> PATRON_FIREBALL = ENTITIES.register("patron_fireball",
            () -> EntityType.Builder.<com.yanonami.magick.entity.PatronFireballEntity>of(com.yanonami.magick.entity.PatronFireballEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(8)
                    .updateInterval(10)
                    .build("patron_fireball"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WaterPatronEntity>> WATER_PATRON = ENTITIES.register("water_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.WaterPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 1.0f)
                    .clientTrackingRange(10)
                    .build("water_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.EarthPatronEntity>> EARTH_PATRON = ENTITIES.register("earth_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.EarthPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.95f, 1.75f)
                    .clientTrackingRange(10)
                    .build("earth_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.LightningPatronEntity>> LIGHTNING_PATRON = ENTITIES.register("lightning_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.LightningPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 1.6f)
                    .clientTrackingRange(10)
                    .build("lightning_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.IcePatronEntity>> ICE_PATRON = ENTITIES.register("ice_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.IcePatronEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 1.7f)
                    .clientTrackingRange(10)
                    .build("ice_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GravityPatronEntity>> GRAVITY_PATRON = ENTITIES.register("gravity_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.GravityPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 1.6f)
                    .clientTrackingRange(10)
                    .build("gravity_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.DeathPatronEntity>> DEATH_PATRON = ENTITIES.register("death_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.DeathPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 1.7f)
                    .clientTrackingRange(10)
                    .build("death_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.PatronBubbleEntity>> PATRON_BUBBLE = ENTITIES.register("patron_bubble",
            () -> EntityType.Builder.<com.yanonami.magick.entity.PatronBubbleEntity>of(com.yanonami.magick.entity.PatronBubbleEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(8)
                    .updateInterval(10)
                    .build("patron_bubble"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.PatronShotEntity>> PATRON_SHOT = ENTITIES.register("patron_shot",
            () -> EntityType.Builder.<com.yanonami.magick.entity.PatronShotEntity>of(com.yanonami.magick.entity.PatronShotEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(8)
                    .updateInterval(10)
                    .build("patron_shot"));

    public static final RegistryObject<EntityType<InkGlobEntity>> INK_GLOB = ENTITIES.register("ink_glob",
            () -> EntityType.Builder.<InkGlobEntity>of(InkGlobEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f)
                    .clientTrackingRange(6)
                    .updateInterval(10)
                    .build("ink_glob"));

    public static final RegistryObject<EntityType<PoisonSeedEntity>> POISON_SEED = ENTITIES.register("poison_seed",
            () -> EntityType.Builder.<PoisonSeedEntity>of(PoisonSeedEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(6)
                    .updateInterval(10)
                    .build("poison_seed"));

    public static final RegistryObject<EntityType<BoilingFlameEntity>> BOILING_FLAME = ENTITIES.register("boiling_flame",
            () -> EntityType.Builder.<BoilingFlameEntity>of(BoilingFlameEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("boiling_flame"));

    public static final RegistryObject<EntityType<BoulderEntity>> BOULDER = ENTITIES.register("boulder",
            () -> EntityType.Builder.<BoulderEntity>of(BoulderEntity::new, MobCategory.MISC)
                    .sized(BoulderEntity.SIZE, BoulderEntity.SIZE)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("boulder"));

    public static final RegistryObject<EntityType<StoneSpikeEntity>> STONE_SPIKE = ENTITIES.register("stone_spike",
            () -> EntityType.Builder.<StoneSpikeEntity>of(StoneSpikeEntity::new, MobCategory.MISC)
                    .sized(0.6f, StoneSpikeEntity.HEIGHT)
                    .clientTrackingRange(8)
                    .updateInterval(20)
                    .build("stone_spike"));

    public static final RegistryObject<EntityType<AvalancheEntity>> AVALANCHE = ENTITIES.register("avalanche",
            () -> EntityType.Builder.<AvalancheEntity>of(AvalancheEntity::new, MobCategory.MISC)
                    .sized(4f, 1.6f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("avalanche"));

    public static final RegistryObject<EntityType<WaterBoltEntity>> WATER_BOLT = ENTITIES.register("water_bolt",
            () -> EntityType.Builder.<WaterBoltEntity>of(WaterBoltEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(6)
                    .updateInterval(2)
                    .build("water_bolt"));

    public static final RegistryObject<EntityType<WaterBubbleEntity>> WATER_BUBBLE = ENTITIES.register("water_bubble",
            () -> EntityType.Builder.<WaterBubbleEntity>of(WaterBubbleEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("water_bubble"));

    public static final RegistryObject<EntityType<HurricaneEntity>> HURRICANE = ENTITIES.register("hurricane",
            () -> EntityType.Builder.<HurricaneEntity>of(HurricaneEntity::new, MobCategory.MISC)
                    .sized(1.0f, 2.0f)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build("hurricane"));

    public static final RegistryObject<EntityType<LightBladeEntity>> LIGHT_BLADE = ENTITIES.register("light_blade",
            () -> EntityType.Builder.<LightBladeEntity>of(LightBladeEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("light_blade"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.LightChainsEntity>> LIGHT_CHAINS = ENTITIES.register("light_chains",
            () -> EntityType.Builder.<com.yanonami.magick.entity.LightChainsEntity>of(com.yanonami.magick.entity.LightChainsEntity::new, MobCategory.MISC)
                    .sized(0.2f, 0.2f)
                    .clientTrackingRange(10)
                    .updateInterval(20)
                    .build("light_chains"));

    public static final RegistryObject<EntityType<LightningCrescentEntity>> LIGHTNING_CRESCENT = ENTITIES.register("lightning_crescent",
            () -> EntityType.Builder.<LightningCrescentEntity>of(LightningCrescentEntity::new, MobCategory.MISC)
                    .sized(0.6f, 0.6f)
                    .clientTrackingRange(8)
                    .updateInterval(2)
                    .build("lightning_crescent"));

    private ModEntities() {}

    public static void register(IEventBus modBus)
    {
        ENTITIES.register(modBus);
    }
}
