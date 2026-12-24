package com.yanonami.magick.world;

import com.yanonami.magick.registry.ModBlocks;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Os blocos de cada elemento para santuários e escolas. */
record Palette(BlockState wall, BlockState accent, BlockState floor, BlockState floor2, BlockState glass, BlockState light, BlockState roof)
{
    private static BlockState s(Block b)
    {
        return b.defaultBlockState();
    }

    /** Tapete e cama da cor do elemento. */
    static Block carpet(SpellElement e)
    {
        return switch (e) { case FIRE -> Blocks.RED_CARPET; case WATER -> Blocks.BLUE_CARPET; case EARTH -> Blocks.BROWN_CARPET; case LIGHTNING -> Blocks.YELLOW_CARPET;
            case ICE -> Blocks.LIGHT_BLUE_CARPET; case GRAVITY -> Blocks.PURPLE_CARPET; case DEATH -> Blocks.BLACK_CARPET; case NATURE -> Blocks.GREEN_CARPET;
            case LIGHT -> Blocks.ORANGE_CARPET; case AIR -> Blocks.WHITE_CARPET; };
    }

    static Block bed(SpellElement e)
    {
        return switch (e) { case FIRE -> Blocks.RED_BED; case WATER -> Blocks.BLUE_BED; case EARTH -> Blocks.BROWN_BED; case LIGHTNING -> Blocks.YELLOW_BED;
            case ICE -> Blocks.LIGHT_BLUE_BED; case GRAVITY -> Blocks.PURPLE_BED; case DEATH -> Blocks.BLACK_BED; case NATURE -> Blocks.GREEN_BED;
            case LIGHT -> Blocks.ORANGE_BED; case AIR -> Blocks.WHITE_BED; };
    }

    /** O telhado de madeira das casas e da escola: escadas e o bloco da cumeeira, de uma madeira com a cor do elemento. */
    static Block roofStairs(SpellElement e)
    {
        return switch (e) { case FIRE -> Blocks.MANGROVE_STAIRS; case WATER -> Blocks.WARPED_STAIRS; case EARTH -> Blocks.JUNGLE_STAIRS; case LIGHTNING -> Blocks.BIRCH_STAIRS;
            case ICE -> Blocks.SPRUCE_STAIRS; case GRAVITY -> Blocks.CRIMSON_STAIRS; case DEATH -> Blocks.DARK_OAK_STAIRS; case NATURE -> Blocks.OAK_STAIRS;
            case LIGHT -> Blocks.ACACIA_STAIRS; case AIR -> Blocks.CHERRY_STAIRS; };
    }

    static Block roofPlanks(SpellElement e)
    {
        return switch (e) { case FIRE -> Blocks.MANGROVE_PLANKS; case WATER -> Blocks.WARPED_PLANKS; case EARTH -> Blocks.JUNGLE_PLANKS; case LIGHTNING -> Blocks.BIRCH_PLANKS;
            case ICE -> Blocks.SPRUCE_PLANKS; case GRAVITY -> Blocks.CRIMSON_PLANKS; case DEATH -> Blocks.DARK_OAK_PLANKS; case NATURE -> Blocks.OAK_PLANKS;
            case LIGHT -> Blocks.ACACIA_PLANKS; case AIR -> Blocks.CHERRY_PLANKS; };
    }

    static Palette of(SpellElement e)
    {
        return switch (e)
        {
            case FIRE -> new Palette(s(Blocks.NETHER_BRICKS), s(Blocks.RED_NETHER_BRICKS), s(Blocks.POLISHED_BLACKSTONE), s(Blocks.RED_NETHER_BRICKS),
                    s(Blocks.ORANGE_STAINED_GLASS), s(Blocks.SHROOMLIGHT), s(Blocks.BLACKSTONE));
            case WATER -> new Palette(s(Blocks.PRISMARINE_BRICKS), s(Blocks.DARK_PRISMARINE), s(Blocks.PRISMARINE), s(Blocks.DARK_PRISMARINE),
                    s(Blocks.LIGHT_BLUE_STAINED_GLASS), s(Blocks.SEA_LANTERN), s(Blocks.DARK_PRISMARINE));
            case EARTH -> new Palette(s(Blocks.STONE_BRICKS), s(Blocks.POLISHED_GRANITE), s(Blocks.POLISHED_ANDESITE), s(Blocks.POLISHED_GRANITE),
                    s(Blocks.BROWN_STAINED_GLASS), s(Blocks.OCHRE_FROGLIGHT), s(Blocks.DEEPSLATE_TILES));
            case LIGHTNING -> new Palette(s(Blocks.WAXED_CUT_COPPER), s(Blocks.WAXED_OXIDIZED_CUT_COPPER), s(Blocks.SMOOTH_STONE), s(Blocks.WAXED_COPPER_BLOCK),
                    s(Blocks.YELLOW_STAINED_GLASS), s(Blocks.SEA_LANTERN), s(Blocks.WAXED_OXIDIZED_COPPER));
            case ICE -> new Palette(s(Blocks.PACKED_ICE), s(Blocks.BLUE_ICE), s(Blocks.SNOW_BLOCK), s(Blocks.BLUE_ICE),
                    s(Blocks.LIGHT_BLUE_STAINED_GLASS), s(Blocks.SEA_LANTERN), s(Blocks.SNOW_BLOCK));
            case GRAVITY -> new Palette(s(Blocks.PURPUR_BLOCK), s(Blocks.CRYING_OBSIDIAN), s(Blocks.OBSIDIAN), s(Blocks.PURPUR_PILLAR),
                    s(Blocks.PURPLE_STAINED_GLASS), s(Blocks.PEARLESCENT_FROGLIGHT), s(Blocks.OBSIDIAN));
            case DEATH -> new Palette(s(Blocks.POLISHED_BLACKSTONE_BRICKS), s(ModBlocks.BLOODSTONE.get()), s(Blocks.POLISHED_BLACKSTONE), s(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS),
                    s(Blocks.RED_STAINED_GLASS), s(Blocks.CRYING_OBSIDIAN), s(Blocks.DEEPSLATE_TILES));
            case NATURE -> new Palette(s(Blocks.MOSSY_COBBLESTONE), s(Blocks.STRIPPED_OAK_LOG), s(Blocks.OAK_PLANKS), s(Blocks.MOSS_BLOCK),
                    s(Blocks.GREEN_STAINED_GLASS), s(Blocks.SHROOMLIGHT), Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true));
            case LIGHT -> new Palette(s(Blocks.QUARTZ_BRICKS), s(Blocks.CHISELED_QUARTZ_BLOCK), s(Blocks.SMOOTH_QUARTZ), s(Blocks.YELLOW_TERRACOTTA),
                    s(Blocks.YELLOW_STAINED_GLASS), s(Blocks.GLOWSTONE), s(Blocks.YELLOW_TERRACOTTA));
            case AIR -> new Palette(s(Blocks.CALCITE), s(Blocks.WHITE_CONCRETE), s(Blocks.SMOOTH_STONE), s(Blocks.CALCITE),
                    s(Blocks.GLASS), s(Blocks.SEA_LANTERN), s(Blocks.LIGHT_BLUE_TERRACOTTA));
        };
    }
}
