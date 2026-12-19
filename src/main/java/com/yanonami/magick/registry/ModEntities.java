package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.DecayBoltEntity;
import com.yanonami.magick.entity.FloraSeedEntity;
import com.yanonami.magick.entity.FloraTreeEntity;
import com.yanonami.magick.entity.FireboltEntity;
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

    private ModEntities() {}

    public static void register(IEventBus modBus)
    {
        ENTITIES.register(modBus);
    }
}
