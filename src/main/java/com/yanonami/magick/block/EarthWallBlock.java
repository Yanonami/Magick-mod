package com.yanonami.magick.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Bloco da Muralha de Pedra: erguido pela magia, desmorona sozinho depois de um tempo e não deixa
 * nada para trás (não dá para minerar e guardar). O tempo fica salvo no mundo (tick agendado),
 * então a muralha some mesmo depois de sair e voltar.
 */
public class EarthWallBlock extends Block
{
    /** Tempo de pé, em ticks (10 s), mais um pouco aleatório para desmoronar aos pedaços. */
    public static final int LIFETIME = 200;

    public EarthWallBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston)
    {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!level.isClientSide && !oldState.is(this))
            level.scheduleTick(pos, this, LIFETIME + level.random.nextInt(25));
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random)
    {
        level.destroyBlock(pos, false); // desmorona com partículas e som, sem soltar item
    }
}
