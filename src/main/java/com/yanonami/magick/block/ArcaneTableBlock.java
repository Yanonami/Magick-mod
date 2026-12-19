package com.yanonami.magick.block;

import com.yanonami.magick.block.entity.ArcaneTableBlockEntity;
import com.yanonami.magick.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * Mesa Arcana: mesa de 1 bloco onde se criam as páginas de magia, sem tela.
 * Clique direito com um item coloca uma unidade dele flutuando sobre a mesa; com a mão vazia,
 * pega de volta o último item (ou a página pronta, depois do ritual).
 */
public class ArcaneTableBlock extends Block implements EntityBlock
{
    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);

    public ArcaneTableBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    @SuppressWarnings("deprecation")
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit)
    {
        if (!(level.getBlockEntity(pos) instanceof ArcaneTableBlockEntity table))
            return InteractionResult.PASS;
        if (table.isRitualActive())
            return InteractionResult.CONSUME;

        ItemStack held = player.getItemInHand(hand);

        // Página pronta: pega com a mão vazia.
        if (!table.getResult().isEmpty())
        {
            if (hand != InteractionHand.MAIN_HAND || !held.isEmpty())
                return InteractionResult.PASS;
            if (!level.isClientSide)
            {
                player.setItemInHand(hand, table.takeResult());
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6f, 1f);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        if (!held.isEmpty())
        {
            if (!table.canAddItem())
                return InteractionResult.PASS;
            if (!level.isClientSide)
            {
                table.addItem(held.split(1));
                level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_HIT, SoundSource.BLOCKS, 1f, 1.4f);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        if (hand == InteractionHand.MAIN_HAND && !table.getItems().isEmpty())
        {
            if (!level.isClientSide)
            {
                player.setItemInHand(hand, table.removeLastItem());
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6f, 0.8f);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving)
    {
        if (!state.is(newState.getBlock()) && level.getBlockEntity(pos) instanceof ArcaneTableBlockEntity table)
            table.dropContents();
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    @SuppressWarnings("deprecation")
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new ArcaneTableBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type)
    {
        if (type != ModBlockEntities.ARCANE_TABLE.get())
            return null;
        BlockEntityTicker<ArcaneTableBlockEntity> ticker = level.isClientSide
                ? ArcaneTableBlockEntity::clientTick
                : ArcaneTableBlockEntity::serverTick;
        @SuppressWarnings("unchecked")
        BlockEntityTicker<T> cast = (BlockEntityTicker<T>) ticker;
        return cast;
    }
}
