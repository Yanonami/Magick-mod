package com.yanonami.magick.patron;

import com.yanonami.magick.block.SoulBrazierBlock;
import com.yanonami.magick.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * A construção do ritual de sacrifício, em volta do Altar de Sacrifício (no centro, na mesma altura):
 * <pre>
 *   B . S . B      B = Braseiro de Almas, aceso (isqueiro ou carga de fogo)
 *   . . . . .      S = Pedra de Sangue
 *   S . X . S      X = Altar de Sacrifício
 *   . . . . .      . = qualquer coisa
 *   B . S . B
 * </pre>
 * Só com a construção completa a Adaga Sacrificial funciona: o patrono é levado para cima do altar
 * e os braseiros lançam chamas de alma nele durante a cerimônia.
 */
public final class SacrificeRitual
{
    public static final int[][] BRAZIERS = {{-2, -2}, {2, -2}, {2, 2}, {-2, 2}};
    public static final int[][] STONES = {{0, -2}, {2, 0}, {0, 2}, {-2, 0}};

    private SacrificeRitual() {}

    /** As posições com peça faltando, errada ou braseiro apagado (vazio = construção completa). */
    public static List<BlockPos> problems(Level level, BlockPos altar)
    {
        List<BlockPos> wrong = new ArrayList<>();
        for (int[] b : BRAZIERS)
        {
            BlockPos p = altar.offset(b[0], 0, b[1]);
            BlockState s = level.getBlockState(p);
            if (!s.is(ModBlocks.SOUL_BRAZIER.get()) || !s.getValue(SoulBrazierBlock.LIT))
                wrong.add(p);
        }
        for (int[] st : STONES)
        {
            BlockPos p = altar.offset(st[0], 0, st[1]);
            if (!level.getBlockState(p).is(ModBlocks.BLOODSTONE.get()))
                wrong.add(p);
        }
        return wrong;
    }

    public static boolean complete(Level level, BlockPos altar)
    {
        return level.getBlockState(altar).is(ModBlocks.SACRIFICIAL_ALTAR.get()) && problems(level, altar).isEmpty();
    }

    /** Um altar com a construção completa perto deste ponto (ou null). */
    public static @Nullable BlockPos findAltar(Level level, BlockPos center, int radius)
    {
        BlockPos best = null;
        double bestD = Double.MAX_VALUE;
        for (BlockPos p : BlockPos.betweenClosed(center.offset(-radius, -3, -radius), center.offset(radius, 3, radius)))
            if (level.getBlockState(p).is(ModBlocks.SACRIFICIAL_ALTAR.get()))
            {
                double d = p.distSqr(center);
                if (d < bestD && complete(level, p))
                {
                    best = p.immutable();
                    bestD = d;
                }
            }
        return best;
    }

    /** Algum Altar de Sacrifício perto (completo ou não), para dizer o que falta. */
    public static @Nullable BlockPos anyAltar(Level level, BlockPos center, int radius)
    {
        for (BlockPos p : BlockPos.betweenClosed(center.offset(-radius, -3, -radius), center.offset(radius, 3, radius)))
            if (level.getBlockState(p).is(ModBlocks.SACRIFICIAL_ALTAR.get()))
                return p.immutable();
        return null;
    }
}
