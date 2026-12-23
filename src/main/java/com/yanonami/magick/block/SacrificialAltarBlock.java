package com.yanonami.magick.block;

import com.yanonami.magick.boss.VelmorathRitual;
import com.yanonami.magick.patron.SacrificeRitual;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;

import java.util.List;

/**
 * Altar de Sacrifício: o centro do ritual de sacrifício. Com a mão vazia, mostra o que falta na
 * construção em volta. Completo, os sulcos do topo escorrem uma névoa vermelha.
 */
public class SacrificialAltarBlock extends Block
{
    private static final VoxelShape SHAPE = Shapes.or(Block.box(1, 0, 1, 15, 4, 15), Block.box(3, 4, 3, 13, 12, 13), Block.box(1, 12, 1, 15, 16, 15));
    private static final DustParticleOptions BLOOD = new DustParticleOptions(new Vector3f(0.75f, 0.05f, 0.1f), 1f);

    public SacrificialAltarBlock(Properties properties)
    {
        super(properties);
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
        if (held.is(Items.DRAGON_EGG))
            return offerEgg(level, pos, player, held);
        if (held.is(Items.NETHER_STAR))
            return offerStar(level, pos, player, held);
        if (!held.isEmpty())
            return InteractionResult.PASS;
        if (level.isClientSide)
            return InteractionResult.SUCCESS;
        List<BlockPos> wrong = SacrificeRitual.problems(level, pos);
        if (wrong.isEmpty())
        {
            player.displayClientMessage(Component.translatable("message.magick.sacrifice.ready").withStyle(ChatFormatting.DARK_RED), true);
            level.playSound(null, pos, SoundEvents.WARDEN_HEARTBEAT, SoundSource.BLOCKS, 1f, 0.8f);
        }
        else
        {
            player.displayClientMessage(Component.translatable("message.magick.sacrifice.incomplete", wrong.size()).withStyle(ChatFormatting.GRAY), true);
            mark(level, wrong);
        }
        return InteractionResult.CONSUME;
    }

    /** O ovo do dragão no altar: chama Velmorath, ou diz o que falta (sem gastar o ovo). */
    private static InteractionResult offerEgg(Level level, BlockPos pos, Player player, ItemStack egg)
    {
        if (!(level instanceof ServerLevel server))
            return InteractionResult.SUCCESS;
        VelmorathRitual.Result result = VelmorathRitual.summon(server, pos, player, egg);
        List<BlockPos> wrong = VelmorathRitual.problems(level, pos);
        if (result == VelmorathRitual.Result.INCOMPLETE)
            mark(level, wrong);
        player.displayClientMessage(Component.translatable("message.magick.velmorath." + result.name().toLowerCase(java.util.Locale.ROOT), wrong.size())
                .withStyle(result == VelmorathRitual.Result.SUMMONED ? ChatFormatting.DARK_PURPLE : ChatFormatting.GRAY), true);
        return InteractionResult.CONSUME;
    }

    /** A Estrela do Nether no altar: começa o pacto de Quorvath, ou diz o que falta (sem gastar nada). */
    private static InteractionResult offerStar(Level level, BlockPos pos, Player player, ItemStack star)
    {
        if (!(level instanceof ServerLevel server) || !(player instanceof net.minecraft.server.level.ServerPlayer sp))
            return InteractionResult.SUCCESS;
        com.yanonami.magick.devourer.QuorvathRitual.Result result = com.yanonami.magick.devourer.QuorvathRitual.begin(server, pos, sp, star);
        List<BlockPos> wrong = com.yanonami.magick.devourer.QuorvathRitual.problems(level, pos);
        if (result == com.yanonami.magick.devourer.QuorvathRitual.Result.INCOMPLETE)
            mark(level, wrong);
        player.displayClientMessage(Component.translatable("message.magick.quorvath." + result.name().toLowerCase(java.util.Locale.ROOT), wrong.size())
                .withStyle(result == com.yanonami.magick.devourer.QuorvathRitual.Result.BEGUN ? ChatFormatting.DARK_RED : ChatFormatting.GRAY), true);
        return InteractionResult.CONSUME;
    }

    private static void mark(Level level, List<BlockPos> wrong)
    {
        if (level instanceof ServerLevel server)
            for (BlockPos p : wrong)
                server.sendParticles(BLOOD, p.getX() + 0.5, p.getY() + 1.1, p.getZ() + 0.5, 8, 0.25, 0.1, 0.25, 0);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
    {
        if (random.nextInt(3) != 0 || !SacrificeRitual.problems(level, pos).isEmpty())
            return;
        double a = random.nextDouble() * Math.PI * 2;
        level.addParticle(BLOOD, pos.getX() + 0.5 + Math.cos(a) * 0.4, pos.getY() + 1.02, pos.getZ() + 0.5 + Math.sin(a) * 0.4, 0, 0.02, 0);
    }
}
