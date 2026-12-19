package com.yanonami.magick.patron;

import com.yanonami.magick.block.RuneStoneBlock;
import com.yanonami.magick.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

/**
 * A construção do ritual do patrono, em volta do Altar (no centro, na mesma altura):
 * <pre>
 *   A R R R A      A = Pedra Rúnica Angular, com um Pilar Rúnico em cima
 *   R . . . R      R = Pedra Rúnica
 *   R . X . R      X = Altar do Patrono
 *   R . . . R      . = qualquer coisa
 *   A R R R A
 * </pre>
 * Cada pedra tem de estar girada com o traço do sigilo no lugar certo (traço reto ao longo do
 * anel, curva fechando o canto, as chamas viradas para o altar); aí ela se acende.
 */
public final class PatronRitual
{
    public static final int[][] RING, CORNERS = {{-2, -2}, {2, -2}, {2, 2}, {-2, 2}};

    static
    {
        List<int[]> ring = new ArrayList<>();
        for (int dx = -2; dx <= 2; dx++)
            for (int dz = -2; dz <= 2; dz++)
                if (Math.max(Math.abs(dx), Math.abs(dz)) == 2)
                    ring.add(new int[] {dx, dz});
        RING = ring.toArray(new int[0][]);
    }

    private PatronRitual() {}

    public static boolean isCorner(int dx, int dz)
    {
        return Math.abs(dx) == 2 && Math.abs(dz) == 2;
    }

    /** Giro certo de uma pedra nesta posição (em relação ao altar). */
    public static int expectedTurn(int dx, int dz)
    {
        if (isCorner(dx, dz))
            return dx < 0 ? (dz < 0 ? 0 : 3) : (dz < 0 ? 1 : 2);
        if (dz == -2)
            return 0;
        if (dx == 2)
            return 1;
        if (dz == 2)
            return 2;
        return 3;
    }

    /** Se esta pedra (no estado dado) está no lugar e no giro certos em volta de algum altar. */
    public static boolean correctStone(Level level, BlockPos pos, BlockState state)
    {
        if (!(state.getBlock() instanceof RuneStoneBlock stone))
            return false;
        for (int[] r : RING)
        {
            BlockPos altar = pos.offset(-r[0], 0, -r[1]);
            if (level.getBlockState(altar).is(ModBlocks.PATRON_ALTAR.get()) && stone.isCorner() == isCorner(r[0], r[1])
                    && state.getValue(RuneStoneBlock.TURN) == expectedTurn(r[0], r[1]))
                return true;
        }
        return false;
    }

    /** Reacende (ou apaga) as pedras em volta de um altar que foi colocado ou quebrado. */
    public static void refreshRing(Level level, BlockPos altar)
    {
        if (level.isClientSide)
            return;
        for (int[] r : RING)
        {
            BlockPos p = altar.offset(r[0], 0, r[1]);
            BlockState s = level.getBlockState(p);
            if (s.getBlock() instanceof RuneStoneBlock)
            {
                boolean lit = correctStone(level, p, s);
                if (s.getValue(RuneStoneBlock.LIT) != lit)
                    level.setBlock(p, s.setValue(RuneStoneBlock.LIT, lit), 3);
            }
        }
    }

    /** As posições com pedra errada, fora do lugar ou sem pilar (vazio = construção completa). */
    public static List<BlockPos> problems(Level level, BlockPos altar)
    {
        List<BlockPos> wrong = new ArrayList<>();
        for (int[] r : RING)
        {
            BlockPos p = altar.offset(r[0], 0, r[1]);
            BlockState s = level.getBlockState(p);
            if (!(s.getBlock() instanceof RuneStoneBlock stone) || stone.isCorner() != isCorner(r[0], r[1])
                    || s.getValue(RuneStoneBlock.TURN) != expectedTurn(r[0], r[1]))
                wrong.add(p);
        }
        for (int[] c : CORNERS)
        {
            BlockPos p = altar.offset(c[0], 1, c[1]);
            if (!level.getBlockState(p).is(ModBlocks.RUNE_PILLAR.get()))
                wrong.add(p.below());
        }
        return wrong;
    }
}
