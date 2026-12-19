package com.yanonami.magick.block;

import com.yanonami.magick.patron.PatronRitual;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Pedra Rúnica do ritual do patrono: traz no topo um pedaço do sigilo (um traço reto ou, na
 * angular, uma curva). Clique com o direito (mão vazia) para girar; quando o traço fica na posição
 * certa em volta do Altar do Patrono, ele se acende e o desenho vai se completando.
 */
public class RuneStoneBlock extends Block
{
    public static final IntegerProperty TURN = IntegerProperty.create("turn", 0, 3);
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    private final boolean corner;

    public RuneStoneBlock(Properties properties, boolean corner)
    {
        super(properties);
        this.corner = corner;
        registerDefaultState(stateDefinition.any().setValue(TURN, 0).setValue(LIT, false));
    }

    public boolean isCorner()
    {
        return corner;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(TURN, LIT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        BlockState state = defaultBlockState().setValue(TURN, context.getHorizontalDirection().get2DDataValue());
        return state.setValue(LIT, PatronRitual.correctStone(context.getLevel(), context.getClickedPos(), state));
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        if (!player.getItemInHand(hand).isEmpty())
            return InteractionResult.PASS;
        if (level.isClientSide)
            return InteractionResult.SUCCESS;
        BlockState next = state.setValue(TURN, (state.getValue(TURN) + 1) % 4);
        boolean lit = PatronRitual.correctStone(level, pos, next);
        level.setBlock(pos, next.setValue(LIT, lit), 3);
        level.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 0.5f, 1.4f);
        if (lit)
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.2f, 1.2f);
        return InteractionResult.CONSUME;
    }
}
