package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.DecayBoltEntity;
import com.yanonami.magick.entity.FloraSeedEntity;
import com.yanonami.magick.entity.FloraTreeEntity;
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

    private ModEntities() {}

    public static void register(IEventBus modBus)
    {
        ENTITIES.register(modBus);
    }
}
