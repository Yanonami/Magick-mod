package com.yanonami.magick.boss;

import com.yanonami.magick.patron.SacrificeRitual;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.List;

/**
 * O ritual que chama Velmorath: o ritual de sacrifício completo ({@link SacrificeRitual}) cercado por quatro pilares,
 * a 4 blocos do altar nas diagonais, de duas obsidianas choronas com um bastão do End em cima. A céu aberto, o ovo do
 * dragão usado no altar sobe e abre a fenda.
 */
public final class VelmorathRitual
{
    public static final int PILLAR = 4;
    private static final Block[] COLUMN = {Blocks.CRYING_OBSIDIAN, Blocks.CRYING_OBSIDIAN, Blocks.END_ROD};

    public enum Result { SUMMONED, INCOMPLETE, NO_SKY, BUSY }

    private VelmorathRitual() {}

    public static List<BlockPos> problems(Level level, BlockPos altar)
    {
        List<BlockPos> wrong = new ArrayList<>(SacrificeRitual.problems(level, altar));
        for (int x : new int[] {-PILLAR, PILLAR})
            for (int z : new int[] {-PILLAR, PILLAR})
                for (int y = 0; y < COLUMN.length; y++)
                    if (!level.getBlockState(altar.offset(x, y, z)).is(COLUMN[y]))
                        wrong.add(altar.offset(x, y, z));
        return wrong;
    }

    /** Tenta a invocação; só gasta o ovo se der certo. */
    public static Result summon(ServerLevel level, BlockPos altar, Player player, ItemStack egg)
    {
        if (!problems(level, altar).isEmpty())
            return Result.INCOMPLETE;
        // Pela altura do terreno, não pela luz: a luz de um altar recém-montado demora a ser calculada.
        if (level.dimensionType().hasCeiling() || level.getHeight(Heightmap.Types.MOTION_BLOCKING, altar.getX(), altar.getZ()) > altar.getY() + 1)
            return Result.NO_SKY;
        AABB around = new AABB(altar).inflate(128);
        if (!level.getEntities(ModEntities.VELMORATH.get(), around, e -> true).isEmpty()
                || !level.getEntities(ModEntities.VELMORATH_OMEN.get(), around, o -> o.kind() == VelmorathOmenEntity.Kind.RIFT).isEmpty())
            return Result.BUSY;
        if (!player.getAbilities().instabuild)
            egg.shrink(1);
        VelmorathOmenEntity.ceremony(level, altar);
        return Result.SUMMONED;
    }
}
