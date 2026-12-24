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

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GeodeTortoiseEntity>> GEODE_TORTOISE = ENTITIES.register("geode_tortoise",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.GeodeTortoiseEntity::new, MobCategory.CREATURE)
                    .sized(1.1f, 0.9f)
                    .clientTrackingRange(10)
                    .build("geode_tortoise"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.MoleSapperEntity>> MOLE_SAPPER = ENTITIES.register("mole_sapper",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.MoleSapperEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 1.4f)
                    .clientTrackingRange(10)
                    .build("mole_sapper"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SparkFerretEntity>> SPARK_FERRET = ENTITIES.register("spark_ferret",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.SparkFerretEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.6f)
                    .clientTrackingRange(10)
                    .build("spark_ferret"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.StormJellyEntity>> STORM_JELLY = ENTITIES.register("storm_jelly",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.StormJellyEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 1.4f)
                    .clientTrackingRange(10)
                    .build("storm_jelly"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.RimeWraithEntity>> RIME_WRAITH = ENTITIES.register("rime_wraith",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.RimeWraithEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 1.9f)
                    .clientTrackingRange(10)
                    .build("rime_wraith"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GlacierRamEntity>> GLACIER_RAM = ENTITIES.register("glacier_ram",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.GlacierRamEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 1.4f)
                    .clientTrackingRange(10)
                    .build("glacier_ram"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ReefCrabEntity>> REEF_CRAB = ENTITIES.register("reef_crab",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.ReefCrabEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 0.7f)
                    .clientTrackingRange(10)
                    .build("reef_crab"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.OrbitMothEntity>> ORBIT_MOTH = ENTITIES.register("orbit_moth",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.OrbitMothEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 0.8f)
                    .clientTrackingRange(10)
                    .build("orbit_moth"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SporeShamblerEntity>> SPORE_SHAMBLER = ENTITIES.register("spore_shambler",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.SporeShamblerEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 2.1f)
                    .clientTrackingRange(10)
                    .build("spore_shambler"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SunStagEntity>> SUN_STAG = ENTITIES.register("sun_stag",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.SunStagEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 1.9f)
                    .clientTrackingRange(10)
                    .build("sun_stag"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.KiteSerpentEntity>> KITE_SERPENT = ENTITIES.register("kite_serpent",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.KiteSerpentEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 0.8f)
                    .clientTrackingRange(10)
                    .build("kite_serpent"));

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

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.NaturePatronEntity>> NATURE_PATRON = ENTITIES.register("nature_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.NaturePatronEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 1.6f)
                    .clientTrackingRange(10)
                    .build("nature_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.LightPatronEntity>> LIGHT_PATRON = ENTITIES.register("light_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.LightPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 1.5f)
                    .clientTrackingRange(10)
                    .build("light_patron"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.AirPatronEntity>> AIR_PATRON = ENTITIES.register("air_patron",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.AirPatronEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.5f)
                    .clientTrackingRange(10)
                    .build("air_patron"));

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

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WindWingsEntity>> WIND_WINGS = ENTITIES.register("wind_wings",
            () -> EntityType.Builder.<com.yanonami.magick.entity.WindWingsEntity>of(com.yanonami.magick.entity.WindWingsEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build("wind_wings"));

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

    // ---------- Fogo (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SearingSlashEntity>> SEARING_SLASH = ENTITIES.register("searing_slash",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SearingSlashEntity>of(com.yanonami.magick.entity.SearingSlashEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.4f).clientTrackingRange(8).updateInterval(2).build("searing_slash"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.EmberTigerEntity>> EMBER_TIGER = ENTITIES.register("ember_tiger",
            () -> EntityType.Builder.<com.yanonami.magick.entity.EmberTigerEntity>of(com.yanonami.magick.entity.EmberTigerEntity::new, MobCategory.MISC)
                    .sized(1.0f, 1.2f).clientTrackingRange(10).updateInterval(1).build("ember_tiger"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.PhoenixEntity>> PHOENIX = ENTITIES.register("phoenix",
            () -> EntityType.Builder.<com.yanonami.magick.entity.PhoenixEntity>of(com.yanonami.magick.entity.PhoenixEntity::new, MobCategory.MISC)
                    .sized(1.2f, 1.0f).clientTrackingRange(12).updateInterval(1).build("phoenix"));

    // ---------- Água (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.TideSpearEntity>> TIDE_SPEAR = ENTITIES.register("tide_spear",
            () -> EntityType.Builder.<com.yanonami.magick.entity.TideSpearEntity>of(com.yanonami.magick.entity.TideSpearEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f).clientTrackingRange(10).updateInterval(1).build("tide_spear"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.TideSerpentEntity>> TIDE_SERPENT = ENTITIES.register("tide_serpent",
            () -> EntityType.Builder.<com.yanonami.magick.entity.TideSerpentEntity>of(com.yanonami.magick.entity.TideSerpentEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).clientTrackingRange(10).updateInterval(1).build("tide_serpent"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SpearDelugeEntity>> SPEAR_DELUGE = ENTITIES.register("spear_deluge",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SpearDelugeEntity>of(com.yanonami.magick.entity.SpearDelugeEntity::new, MobCategory.MISC)
                    .sized(1f, 0.2f).clientTrackingRange(12).updateInterval(5).build("spear_deluge"));

    // ---------- Gelo (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GlacialClawEntity>> GLACIAL_CLAW = ENTITIES.register("glacial_claw",
            () -> EntityType.Builder.<com.yanonami.magick.entity.GlacialClawEntity>of(com.yanonami.magick.entity.GlacialClawEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(8).updateInterval(5).build("glacial_claw"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.FrostTreeEntity>> FROST_TREE = ENTITIES.register("frost_tree",
            () -> EntityType.Builder.<com.yanonami.magick.entity.FrostTreeEntity>of(com.yanonami.magick.entity.FrostTreeEntity::new, MobCategory.MISC)
                    .sized(1f, 4f).clientTrackingRange(10).updateInterval(10).build("frost_tree"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WinterDragonEntity>> WINTER_DRAGON = ENTITIES.register("winter_dragon",
            () -> EntityType.Builder.<com.yanonami.magick.entity.WinterDragonEntity>of(com.yanonami.magick.entity.WinterDragonEntity::new, MobCategory.MISC)
                    .sized(1.2f, 1.2f).clientTrackingRange(10).updateInterval(1).build("winter_dragon"));

    // ---------- Natureza (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ThornWhipEntity>> THORN_WHIP = ENTITIES.register("thorn_whip",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ThornWhipEntity>of(com.yanonami.magick.entity.ThornWhipEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f).clientTrackingRange(8).updateInterval(1).build("thorn_whip"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.VerdantStoneEntity>> VERDANT_STONE = ENTITIES.register("verdant_stone",
            () -> EntityType.Builder.<com.yanonami.magick.entity.VerdantStoneEntity>of(com.yanonami.magick.entity.VerdantStoneEntity::new, MobCategory.MISC)
                    .sized(0.6f, 0.6f).clientTrackingRange(8).updateInterval(1).build("verdant_stone"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.VerdantWyrmEntity>> VERDANT_WYRM = ENTITIES.register("verdant_wyrm",
            () -> EntityType.Builder.<com.yanonami.magick.entity.VerdantWyrmEntity>of(com.yanonami.magick.entity.VerdantWyrmEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(12).updateInterval(10).build("verdant_wyrm"));

    // ---------- Luz (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WingFlareEntity>> WING_FLARE = ENTITIES.register("wing_flare",
            () -> EntityType.Builder.<com.yanonami.magick.entity.WingFlareEntity>of(com.yanonami.magick.entity.WingFlareEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).clientTrackingRange(8).updateInterval(1).build("wing_flare"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.RadiantFeatherEntity>> RADIANT_FEATHER = ENTITIES.register("radiant_feather",
            () -> EntityType.Builder.<com.yanonami.magick.entity.RadiantFeatherEntity>of(com.yanonami.magick.entity.RadiantFeatherEntity::new, MobCategory.MISC)
                    .sized(0.3f, 0.3f).clientTrackingRange(8).updateInterval(1).build("radiant_feather"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.JudgmentBladeEntity>> JUDGMENT_BLADE = ENTITIES.register("judgment_blade",
            () -> EntityType.Builder.<com.yanonami.magick.entity.JudgmentBladeEntity>of(com.yanonami.magick.entity.JudgmentBladeEntity::new, MobCategory.MISC)
                    .sized(1f, 2f).clientTrackingRange(12).updateInterval(10).build("judgment_blade"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.RisingSunEntity>> RISING_SUN = ENTITIES.register("rising_sun",
            () -> EntityType.Builder.<com.yanonami.magick.entity.RisingSunEntity>of(com.yanonami.magick.entity.RisingSunEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(12).updateInterval(10).build("rising_sun"));

    // ---------- Terra (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SeismicRiftEntity>> SEISMIC_RIFT = ENTITIES.register("seismic_rift",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SeismicRiftEntity>of(com.yanonami.magick.entity.SeismicRiftEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.5f).clientTrackingRange(8).updateInterval(1).build("seismic_rift"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.TitanFistEntity>> TITAN_FIST = ENTITIES.register("titan_fist",
            () -> EntityType.Builder.<com.yanonami.magick.entity.TitanFistEntity>of(com.yanonami.magick.entity.TitanFistEntity::new, MobCategory.MISC)
                    .sized(1.5f, 1f).clientTrackingRange(10).updateInterval(10).build("titan_fist"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ArcanaDemonEntity>> ARCANA_DEMON = ENTITIES.register("arcana_demon",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ArcanaDemonEntity>of(com.yanonami.magick.entity.ArcanaDemonEntity::new, MobCategory.MISC)
                    .sized(8f, 15f).fireImmune().clientTrackingRange(16).updateInterval(20).build("arcana_demon"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.VulkharHandEntity>> VULKHAR_HAND = ENTITIES.register("vulkhar_hand",
            () -> EntityType.Builder.<com.yanonami.magick.entity.VulkharHandEntity>of(com.yanonami.magick.entity.VulkharHandEntity::new, MobCategory.MISC)
                    .sized(3f, 3f).fireImmune().clientTrackingRange(12).updateInterval(10).build("vulkhar_hand"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.NhalgorMawEntity>> NHALGOR_MAW = ENTITIES.register("nhalgor_maw",
            () -> EntityType.Builder.<com.yanonami.magick.entity.NhalgorMawEntity>of(com.yanonami.magick.entity.NhalgorMawEntity::new, MobCategory.MISC)
                    .sized(3f, 3f).fireImmune().clientTrackingRange(12).updateInterval(10).build("nhalgor_maw"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GorrumakEyeEntity>> GORRUMAK_EYE = ENTITIES.register("gorrumak_eye",
            () -> EntityType.Builder.<com.yanonami.magick.entity.GorrumakEyeEntity>of(com.yanonami.magick.entity.GorrumakEyeEntity::new, MobCategory.MISC)
                    .sized(3f, 3f).fireImmune().clientTrackingRange(12).updateInterval(10).build("gorrumak_eye"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ZhaerakHoundEntity>> ZHAERAK_HOUND = ENTITIES.register("zhaerak_hound",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ZhaerakHoundEntity>of(com.yanonami.magick.entity.ZhaerakHoundEntity::new, MobCategory.MISC)
                    .sized(1.5f, 1.5f).fireImmune().clientTrackingRange(12).updateInterval(1).build("zhaerak_hound"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.HrimvaldAntlersEntity>> HRIMVALD_ANTLERS = ENTITIES.register("hrimvald_antlers",
            () -> EntityType.Builder.<com.yanonami.magick.entity.HrimvaldAntlersEntity>of(com.yanonami.magick.entity.HrimvaldAntlersEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().clientTrackingRange(12).updateInterval(5).build("hrimvald_antlers"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.OubliathEyeEntity>> OUBLIATH_EYE = ENTITIES.register("oubliath_eye",
            () -> EntityType.Builder.<com.yanonami.magick.entity.OubliathEyeEntity>of(com.yanonami.magick.entity.OubliathEyeEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().clientTrackingRange(12).updateInterval(5).build("oubliath_eye"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.MorvessaChainsEntity>> MORVESSA_CHAINS = ENTITIES.register("morvessa_chains",
            () -> EntityType.Builder.<com.yanonami.magick.entity.MorvessaChainsEntity>of(com.yanonami.magick.entity.MorvessaChainsEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().clientTrackingRange(12).updateInterval(5).build("morvessa_chains"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SylmorrowMaidenEntity>> SYLMORROW_MAIDEN = ENTITIES.register("sylmorrow_maiden",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SylmorrowMaidenEntity>of(com.yanonami.magick.entity.SylmorrowMaidenEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().clientTrackingRange(12).updateInterval(5).build("sylmorrow_maiden"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.AuraelTearsEntity>> AURAEL_TEARS = ENTITIES.register("aurael_tears",
            () -> EntityType.Builder.<com.yanonami.magick.entity.AuraelTearsEntity>of(com.yanonami.magick.entity.AuraelTearsEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().clientTrackingRange(12).updateInterval(5).build("aurael_tears"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.KawthruunFlockEntity>> KAWTHRUUN_FLOCK = ENTITIES.register("kawthruun_flock",
            () -> EntityType.Builder.<com.yanonami.magick.entity.KawthruunFlockEntity>of(com.yanonami.magick.entity.KawthruunFlockEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().clientTrackingRange(12).updateInterval(5).build("kawthruun_flock"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.EarthColossusEntity>> EARTH_COLOSSUS = ENTITIES.register("earth_colossus",
            () -> EntityType.Builder.<com.yanonami.magick.entity.EarthColossusEntity>of(com.yanonami.magick.entity.EarthColossusEntity::new, MobCategory.MISC)
                    .sized(2f, 3f).clientTrackingRange(12).updateInterval(10).build("earth_colossus"));

    // ---------- Raio (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.VoltChainEntity>> VOLT_CHAIN = ENTITIES.register("volt_chain",
            () -> EntityType.Builder.<com.yanonami.magick.entity.VoltChainEntity>of(com.yanonami.magick.entity.VoltChainEntity::new, MobCategory.MISC)
                    .sized(0.2f, 0.2f).clientTrackingRange(8).updateInterval(20).build("volt_chain"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ThunderJavelinEntity>> THUNDER_JAVELIN = ENTITIES.register("thunder_javelin",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ThunderJavelinEntity>of(com.yanonami.magick.entity.ThunderJavelinEntity::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f).clientTrackingRange(10).updateInterval(1).build("thunder_javelin"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.StormEyeEntity>> STORM_EYE = ENTITIES.register("storm_eye",
            () -> EntityType.Builder.<com.yanonami.magick.entity.StormEyeEntity>of(com.yanonami.magick.entity.StormEyeEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(12).updateInterval(20).build("storm_eye"));

    // ---------- Ar (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GaleBladeEntity>> GALE_BLADE = ENTITIES.register("gale_blade",
            () -> EntityType.Builder.<com.yanonami.magick.entity.GaleBladeEntity>of(com.yanonami.magick.entity.GaleBladeEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).clientTrackingRange(8).updateInterval(2).build("gale_blade"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WindHawkEntity>> WIND_HAWK = ENTITIES.register("wind_hawk",
            () -> EntityType.Builder.<com.yanonami.magick.entity.WindHawkEntity>of(com.yanonami.magick.entity.WindHawkEntity::new, MobCategory.MISC)
                    .sized(1f, 0.8f).clientTrackingRange(10).updateInterval(1).build("wind_hawk"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SkyVortexEntity>> SKY_VORTEX = ENTITIES.register("sky_vortex",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SkyVortexEntity>of(com.yanonami.magick.entity.SkyVortexEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(12).updateInterval(20).build("sky_vortex"));

    // ---------- Gravidade (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.VoidSkullEntity>> VOID_SKULL = ENTITIES.register("void_skull",
            () -> EntityType.Builder.<com.yanonami.magick.entity.VoidSkullEntity>of(com.yanonami.magick.entity.VoidSkullEntity::new, MobCategory.MISC)
                    .sized(0.6f, 0.6f).clientTrackingRange(10).updateInterval(1).build("void_skull"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GravityWraithEntity>> GRAVITY_WRAITH = ENTITIES.register("gravity_wraith",
            () -> EntityType.Builder.<com.yanonami.magick.entity.GravityWraithEntity>of(com.yanonami.magick.entity.GravityWraithEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1f).clientTrackingRange(10).updateInterval(1).build("gravity_wraith"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SoulSingularityEntity>> SOUL_SINGULARITY = ENTITIES.register("soul_singularity",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SoulSingularityEntity>of(com.yanonami.magick.entity.SoulSingularityEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(12).updateInterval(20).build("soul_singularity"));

    // ---------- Morte (terceira leva): magias em 3D ----------

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.CrimsonLashEntity>> CRIMSON_LASH = ENTITIES.register("crimson_lash",
            () -> EntityType.Builder.<com.yanonami.magick.entity.CrimsonLashEntity>of(com.yanonami.magick.entity.CrimsonLashEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).clientTrackingRange(10).updateInterval(20).build("crimson_lash"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.BloodBindEntity>> BLOOD_BIND = ENTITIES.register("blood_bind",
            () -> EntityType.Builder.<com.yanonami.magick.entity.BloodBindEntity>of(com.yanonami.magick.entity.BloodBindEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).clientTrackingRange(10).updateInterval(2).build("blood_bind"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ScarletGardenEntity>> SCARLET_GARDEN = ENTITIES.register("scarlet_garden",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ScarletGardenEntity>of(com.yanonami.magick.entity.ScarletGardenEntity::new, MobCategory.MISC)
                    .sized(1.5f, 1.5f).clientTrackingRange(12).updateInterval(20).build("scarlet_garden"));

    /** O poder de qualquer arma arcana (a arma vem nos dados sincronizados). */
    public static final RegistryObject<EntityType<com.yanonami.magick.weapon.WeaponStrikeEntity>> WEAPON_STRIKE = ENTITIES.register("weapon_strike",
            () -> EntityType.Builder.<com.yanonami.magick.weapon.WeaponStrikeEntity>of(com.yanonami.magick.weapon.WeaponStrikeEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).clientTrackingRange(10).updateInterval(1).build("weapon_strike"));

    // Terceira leva de criaturas (uma por elemento)
    public static final RegistryObject<EntityType<com.yanonami.magick.entity.EmberSalamanderEntity>> EMBER_SALAMANDER = ENTITIES.register("ember_salamander",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.EmberSalamanderEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 0.6f).fireImmune()
                    .clientTrackingRange(10)
                    .build("ember_salamander"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.AbyssAnglerEntity>> ABYSS_ANGLER = ENTITIES.register("abyss_angler",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.AbyssAnglerEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 1.4f)
                    .clientTrackingRange(10)
                    .build("abyss_angler"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.BoulderArmadilloEntity>> BOULDER_ARMADILLO = ENTITIES.register("boulder_armadillo",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.BoulderArmadilloEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 0.8f)
                    .clientTrackingRange(10)
                    .build("boulder_armadillo"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ThunderCrowEntity>> THUNDER_CROW = ENTITIES.register("thunder_crow",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.ThunderCrowEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 0.8f)
                    .clientTrackingRange(10)
                    .build("thunder_crow"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.FrostBeetleEntity>> FROST_BEETLE = ENTITIES.register("frost_beetle",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.FrostBeetleEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 0.6f)
                    .clientTrackingRange(10)
                    .build("frost_beetle"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.VoidSnailEntity>> VOID_SNAIL = ENTITIES.register("void_snail",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.VoidSnailEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 1.2f)
                    .clientTrackingRange(10)
                    .build("void_snail"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GraveVultureEntity>> GRAVE_VULTURE = ENTITIES.register("grave_vulture",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.GraveVultureEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 0.9f)
                    .clientTrackingRange(10)
                    .build("grave_vulture"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.MossBoarEntity>> MOSS_BOAR = ENTITIES.register("moss_boar",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.MossBoarEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 1.0f)
                    .clientTrackingRange(10)
                    .build("moss_boar"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.GlassSentinelEntity>> GLASS_SENTINEL = ENTITIES.register("glass_sentinel",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.GlassSentinelEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 2.2f)
                    .clientTrackingRange(10)
                    .build("glass_sentinel"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SkyRayEntity>> SKY_RAY = ENTITIES.register("sky_ray",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.SkyRayEntity::new, MobCategory.MONSTER)
                    .sized(1.6f, 0.5f)
                    .clientTrackingRange(10)
                    .build("sky_ray"));

    public static final RegistryObject<EntityType<com.yanonami.magick.entity.WizardEntity>> WIZARD = ENTITIES.register("wizard",
            () -> EntityType.Builder.of(com.yanonami.magick.entity.WizardEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("wizard"));

    /** A quarta leva de magias (qual delas vem nos dados sincronizados). */
    public static final RegistryObject<EntityType<com.yanonami.magick.entity.SpellworkEntity>> SPELLWORK = ENTITIES.register("spellwork",
            () -> EntityType.Builder.<com.yanonami.magick.entity.SpellworkEntity>of(com.yanonami.magick.entity.SpellworkEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).fireImmune().clientTrackingRange(10).updateInterval(1).build("spellwork"));

    /** As conjurações (qual delas vem nos dados sincronizados). */
    public static final RegistryObject<EntityType<com.yanonami.magick.entity.ConjurationEntity>> CONJURATION = ENTITIES.register("conjuration",
            () -> EntityType.Builder.<com.yanonami.magick.entity.ConjurationEntity>of(com.yanonami.magick.entity.ConjurationEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).fireImmune().clientTrackingRange(10).updateInterval(1).build("conjuration"));

    /** Velmorath, o chefe do ovo do dragão, e o que ele solta no mundo (fenda, colunas, runas, penas). */
    public static final RegistryObject<EntityType<com.yanonami.magick.boss.VelmorathEntity>> VELMORATH = ENTITIES.register("velmorath",
            () -> EntityType.Builder.of(com.yanonami.magick.boss.VelmorathEntity::new, MobCategory.MONSTER)
                    .sized(2.0f, 5.8f).fireImmune().clientTrackingRange(10).build("velmorath"));

    public static final RegistryObject<EntityType<com.yanonami.magick.boss.VelmorathOmenEntity>> VELMORATH_OMEN = ENTITIES.register("velmorath_omen",
            () -> EntityType.Builder.<com.yanonami.magick.boss.VelmorathOmenEntity>of(com.yanonami.magick.boss.VelmorathOmenEntity::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).fireImmune().clientTrackingRange(10).updateInterval(1).build("velmorath_omen"));

    /** A Expansão de Domínio (uma por jogador, nunca salva). */
    public static final RegistryObject<EntityType<com.yanonami.magick.domain.DomainEntity>> DOMAIN = ENTITIES.register("domain",
            () -> EntityType.Builder.<com.yanonami.magick.domain.DomainEntity>of(com.yanonami.magick.domain.DomainEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).fireImmune().clientTrackingRange(10).updateInterval(2).build("domain"));


    /** O Teatro de Tessaloth: a marionete Pompom (o chefe que luta) e o titereiro gigante. */
    public static final RegistryObject<EntityType<com.yanonami.magick.theater.PompomEntity>> POMPOM = ENTITIES.register("pompom",
            () -> EntityType.Builder.of(com.yanonami.magick.theater.PompomEntity::new, MobCategory.MONSTER)
                    .sized(2.2f, 2.6f).fireImmune().clientTrackingRange(10).build("pompom"));

    public static final RegistryObject<EntityType<com.yanonami.magick.theater.TessalothEntity>> TESSALOTH = ENTITIES.register("tessaloth",
            () -> EntityType.Builder.<com.yanonami.magick.theater.TessalothEntity>of(com.yanonami.magick.theater.TessalothEntity::new, MobCategory.MISC)
                    .sized(4f, 14f).fireImmune().clientTrackingRange(12).updateInterval(2).build("tessaloth"));


    public static final RegistryObject<EntityType<com.yanonami.magick.theater.TheaterPropEntity>> THEATER_PROP = ENTITIES.register("theater_prop",
            () -> EntityType.Builder.<com.yanonami.magick.theater.TheaterPropEntity>of(com.yanonami.magick.theater.TheaterPropEntity::new, MobCategory.MISC)
                    .sized(0.6f, 0.6f).fireImmune().clientTrackingRange(10).updateInterval(1).build("theater_prop"));

    /** Quorvath, o Devorador: a cerimônia do pacto, o bichinho no ombro e o grimório no chão. */
    public static final RegistryObject<EntityType<com.yanonami.magick.devourer.QuorvathEntity>> QUORVATH = ENTITIES.register("quorvath",
            () -> EntityType.Builder.<com.yanonami.magick.devourer.QuorvathEntity>of(com.yanonami.magick.devourer.QuorvathEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).fireImmune().clientTrackingRange(10).updateInterval(1).build("quorvath"));

    private ModEntities() {}

    public static void register(IEventBus modBus)
    {
        ENTITIES.register(modBus);
    }
}
