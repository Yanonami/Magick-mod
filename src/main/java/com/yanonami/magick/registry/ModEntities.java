package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.DecayBoltEntity;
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

    private ModEntities() {}

    public static void register(IEventBus modBus)
    {
        ENTITIES.register(modBus);
    }
}
