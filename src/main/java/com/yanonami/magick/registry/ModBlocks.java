package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.block.ArcaneTableBlock;
import com.yanonami.magick.block.EarthWallBlock;
import com.yanonami.magick.block.SorceryTableBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks
{
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Magick.MODID);

    public static final RegistryObject<Block> SORCERY_TABLE = BLOCKS.register("sorcery_table",
            () -> new SorceryTableBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2.5f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()));

    public static final RegistryObject<Block> ARCANE_TABLE = BLOCKS.register("arcane_table",
            () -> new ArcaneTableBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2.5f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 5)
                    .noOcclusion()));

    /** Bloco da Muralha de Pedra: só existe erguido pela magia e desmorona sozinho. */
    public static final RegistryObject<Block> EARTH_WALL = BLOCKS.register("earth_wall",
            () -> new EarthWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 6f)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .noLootTable()));

    private ModBlocks() {}

    public static void register(IEventBus modBus)
    {
        BLOCKS.register(modBus);
    }
}
