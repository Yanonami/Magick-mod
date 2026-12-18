package com.yanonami.magick.block;

import com.yanonami.magick.block.entity.SorceryTableBlockEntity;
import com.yanonami.magick.menu.SpellbookMenu;
import com.yanonami.magick.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraftforge.network.NetworkHooks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * Mesa de feitiçaria: 2 blocos de largura e 1 de altura (decorações acima), montada como uma cama
 * (duas metades que se destroem juntas). Clicar com o livro de magias coloca o livro
 * sobre a mesa; com o livro lá, clicar abre a tela de páginas e Shift + clique
 * com a mão vazia pega o livro de volta.
 */
public class SorceryTableBlock extends HorizontalDirectionalBlock implements EntityBlock
{
    public static final EnumProperty<TablePart> PART = EnumProperty.create("part", TablePart.class);

    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);

    public SorceryTableBlock(Properties properties)
    {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(PART, TablePart.MAIN));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(FACING, PART);
    }

    /** Direção, a partir desta metade, em que está a outra metade. */
    public static Direction toOtherHalf(BlockState state)
    {
        Direction facing = state.getValue(FACING);
        return state.getValue(PART) == TablePart.MAIN ? facing.getCounterClockWise() : facing.getClockWise();
    }

    public static BlockPos mainPos(BlockState state, BlockPos pos)
    {
        return state.getValue(PART) == TablePart.MAIN ? pos : pos.relative(toOtherHalf(state));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context)
    {
        // A frente da mesa fica virada para o jogador; a segunda metade vai para a direita dele.
        Direction facing = context.getHorizontalDirection().getOpposite();
        BlockPos other = context.getClickedPos().relative(facing.getCounterClockWise());
        Level level = context.getLevel();
        if (level.getBlockState(other).canBeReplaced(context) && level.getWorldBorder().isWithinBounds(other))
            return defaultBlockState().setValue(FACING, facing);
        return null;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack)
    {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide)
        {
            level.setBlock(pos.relative(toOtherHalf(state)), state.setValue(PART, TablePart.SIDE), Block.UPDATE_ALL);
            level.blockUpdated(pos, Blocks.AIR);
            state.updateNeighbourShapes(level, pos, Block.UPDATE_ALL);
        }
    }

    /** Se uma metade sumir, a outra some junto. */
    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos)
    {
        if (direction == toOtherHalf(state))
        {
            boolean intact = neighborState.is(this)
                    && neighborState.getValue(PART) != state.getValue(PART)
                    && neighborState.getValue(FACING) == state.getValue(FACING);
            return intact ? state : Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    /** No criativo, quebrar a metade SIDE não deve fazer a metade MAIN soltar o item da mesa. */
    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player)
    {
        if (!level.isClientSide && player.isCreative() && state.getValue(PART) == TablePart.SIDE)
        {
            BlockPos main = pos.relative(toOtherHalf(state));
            BlockState mainState = level.getBlockState(main);
            if (mainState.is(this) && mainState.getValue(PART) == TablePart.MAIN)
            {
                level.setBlock(main, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS);
                level.levelEvent(player, 2001, main, Block.getId(mainState));
            }
        }
        super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    @SuppressWarnings("deprecation")
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit)
    {
        BlockPos mainPos = mainPos(state, pos);
        if (!(level.getBlockEntity(mainPos) instanceof SorceryTableBlockEntity table))
            return InteractionResult.PASS;

        ItemStack held = player.getItemInHand(hand);
        if (table.getBook().isEmpty())
        {
            if (!held.is(ModItems.SPELLBOOK.get()))
                return InteractionResult.PASS;
            if (!level.isClientSide)
            {
                table.setBook(held.split(1));
                level.playSound(null, mainPos, SoundEvents.BOOK_PUT, SoundSource.BLOCKS, 1f, 1f);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        if (hand != InteractionHand.MAIN_HAND)
            return InteractionResult.PASS;

        // Shift + clique com a mão vazia: pega o livro de volta.
        if (player.isSecondaryUseActive() && held.isEmpty())
        {
            if (!level.isClientSide)
            {
                player.setItemInHand(hand, table.removeBook());
                level.playSound(null, mainPos, SoundEvents.BOOK_PAGE_TURN, SoundSource.BLOCKS, 1f, 1f);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        // Clique normal: abre a tela do livro para colocar páginas.
        if (player instanceof ServerPlayer serverPlayer)
        {
            NetworkHooks.openScreen(serverPlayer, new SimpleMenuProvider(
                    (id, inventory, p) -> new SpellbookMenu(id, inventory, table),
                    Component.translatable("container.magick.spellbook")), buf -> buf.writeBlockPos(mainPos));
            level.playSound(null, mainPos, SoundEvents.BOOK_PAGE_TURN, SoundSource.BLOCKS, 1f, 0.8f);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving)
    {
        if (!state.is(newState.getBlock()) && level.getBlockEntity(pos) instanceof SorceryTableBlockEntity table)
        {
            ItemStack book = table.removeBook();
            if (!book.isEmpty())
                Containers.dropItemStack(level, pos.getX() + 0.5, pos.getY() + 1.6, pos.getZ() + 0.5, book);
        }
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
        return state.getValue(PART) == TablePart.MAIN ? new SorceryTableBlockEntity(pos, state) : null;
    }
}
