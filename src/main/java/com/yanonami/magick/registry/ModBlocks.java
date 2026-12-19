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

    /** Blocos do ritual do patrono. */
    public static final RegistryObject<Block> RUNE_STONE = BLOCKS.register("rune_stone",
            () -> new com.yanonami.magick.block.RuneStoneBlock(runeProperties(), false));

    public static final RegistryObject<Block> RUNE_STONE_CORNER = BLOCKS.register("rune_stone_corner",
            () -> new com.yanonami.magick.block.RuneStoneBlock(runeProperties(), true));

    public static final RegistryObject<Block> RUNE_PILLAR = BLOCKS.register("rune_pillar",
            () -> new com.yanonami.magick.block.RunePillarBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(3f, 6f)
                    .sound(SoundType.DEEPSLATE_BRICKS)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 5)
                    .noOcclusion()));

    public static final RegistryObject<Block> PATRON_ALTAR = BLOCKS.register("patron_altar",
            () -> new com.yanonami.magick.block.PatronAltarBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(4f, 12f)
                    .sound(SoundType.DEEPSLATE_BRICKS)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 7)
                    .noOcclusion()));

    private static BlockBehaviour.Properties runeProperties()
    {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .strength(3f, 6f)
                .sound(SoundType.DEEPSLATE_BRICKS)
                .requiresCorrectToolForDrops()
                .lightLevel(state -> state.getValue(com.yanonami.magick.block.RuneStoneBlock.LIT) ? 6 : 0);
    }

    private ModBlocks() {}

    public static void register(IEventBus modBus)
    {
        BLOCKS.register(modBus);
    }
}
