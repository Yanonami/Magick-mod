package com.yanonami.magick.block;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.arcana.ArcanaData;
import com.yanonami.magick.arcana.InnerSeal;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.OpenPactPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.PacketDistributor;

/**
 * O selo no meio do portão do mundo interior (3x3 blocos, PART 0..8 é cada pedaço do talismã).
 * Tocar nele chama o demônio para conversar.
 */
public class PactSealBlock extends Block
{
    public static final IntegerProperty PART = IntegerProperty.create("part", 0, 8);

    public PactSealBlock(Properties properties)
    {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(PART, 4));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(PART);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        if (hand != InteractionHand.MAIN_HAND)
            return InteractionResult.PASS;
        if (player instanceof ServerPlayer sp)
        {
            Arcana arcana = ArcanaData.get(sp);
            if (arcana == null || !InnerSeal.nearOwnGate(sp))
                return InteractionResult.CONSUME;
            if (!arcana.awake())
                sp.displayClientMessage(Component.translatable("message.magick.demon_asleep").withStyle(ChatFormatting.DARK_GRAY), true);
            else
                ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> sp), new OpenPactPacket(arcana.ordinal(), ArcanaData.hasPact(sp)));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
