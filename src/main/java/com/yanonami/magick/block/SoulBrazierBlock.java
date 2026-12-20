package com.yanonami.magick.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Braseiro de Almas: vai nos quatro cantos do ritual de sacrifício. Acenda com isqueiro ou carga de
 * fogo (queima em chamas de alma azuis); apague com uma pá ou com água.
 */
public class SoulBrazierBlock extends Block
{
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    private static final VoxelShape SHAPE = Shapes.or(Block.box(5, 0, 5, 11, 2, 11), Block.box(7, 2, 7, 9, 8, 9), Block.box(3, 8, 3, 13, 12, 13));

    public SoulBrazierBlock(Properties properties)
    {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(LIT);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        ItemStack held = player.getItemInHand(hand);
        boolean lighter = held.is(Items.FLINT_AND_STEEL) || held.is(Items.FIRE_CHARGE);
        boolean doused = held.is(Items.WATER_BUCKET) || held.getItem() instanceof net.minecraft.world.item.ShovelItem;
        if (!state.getValue(LIT) && lighter)
        {
            if (!level.isClientSide)
            {
                level.setBlock(pos, state.setValue(LIT, true), 3);
                level.playSound(null, pos, held.is(Items.FIRE_CHARGE) ? SoundEvents.FIRECHARGE_USE : SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 1f, 0.8f);
                level.playSound(null, pos, SoundEvents.SOUL_ESCAPE, SoundSource.BLOCKS, 1f, 0.7f);
                if (held.is(Items.FIRE_CHARGE))
                {
                    if (!player.getAbilities().instabuild)
                        held.shrink(1);
                }
                else
                    held.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if (state.getValue(LIT) && doused)
        {
            if (!level.isClientSide)
            {
                level.setBlock(pos, state.setValue(LIT, false), 3);
                level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1f, 1f);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
    {
        if (!state.getValue(LIT))
            return;
        double x = pos.getX() + 0.5, y = pos.getY() + 0.75, z = pos.getZ() + 0.5;
        for (int i = 0; i < 2; i++)
            level.addParticle(ParticleTypes.SOUL_FIRE_FLAME, x + (random.nextDouble() - 0.5) * 0.5, y + random.nextDouble() * 0.2,
                    z + (random.nextDouble() - 0.5) * 0.5, 0, 0.03 + random.nextDouble() * 0.03, 0);
        if (random.nextInt(4) == 0)
            level.addParticle(ParticleTypes.SMOKE, x, y + 0.4, z, 0, 0.04, 0);
        if (random.nextInt(30) == 0)
            level.playLocalSound(x, y, z, SoundEvents.SOUL_SAND_STEP, SoundSource.BLOCKS, 0.6f, 0.6f, false);
    }
}
