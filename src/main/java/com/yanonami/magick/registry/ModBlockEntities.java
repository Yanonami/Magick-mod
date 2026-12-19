package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.block.entity.ArcaneTableBlockEntity;
import com.yanonami.magick.block.entity.SorceryTableBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlockEntities
{
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Magick.MODID);

    @SuppressWarnings("DataFlowIssue")
    public static final RegistryObject<BlockEntityType<SorceryTableBlockEntity>> SORCERY_TABLE =
            BLOCK_ENTITIES.register("sorcery_table", () -> BlockEntityType.Builder
                    .of(SorceryTableBlockEntity::new, ModBlocks.SORCERY_TABLE.get())
                    .build(null));

    @SuppressWarnings("DataFlowIssue")
    public static final RegistryObject<BlockEntityType<ArcaneTableBlockEntity>> ARCANE_TABLE =
            BLOCK_ENTITIES.register("arcane_table", () -> BlockEntityType.Builder
                    .of(ArcaneTableBlockEntity::new, ModBlocks.ARCANE_TABLE.get())
                    .build(null));

    private ModBlockEntities() {}

    public static void register(IEventBus modBus)
    {
        BLOCK_ENTITIES.register(modBus);
    }
}
