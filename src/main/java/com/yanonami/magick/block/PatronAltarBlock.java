package com.yanonami.magick.block;

import com.yanonami.magick.item.EssenceItem;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.mana.PlayerMana;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.patron.PatronManager;
import com.yanonami.magick.patron.PatronRitual;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import com.yanonami.magick.spell.SpellScheduler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Altar do Patrono, o centro do ritual: em volta dele, um anel 5x5 de Pedras Rúnicas (angulares
 * nos cantos, com um Pilar Rúnico em cima de cada uma) com os traços do sigilo virados certo.
 * Com o desenho completo, use o item catalisador do elemento do patrono no altar: gasta 90% da
 * mana e traz de volta o patrono que caiu.
 */
public class PatronAltarBlock extends Block
{
    private static final VoxelShape SHAPE = Shapes.or(Block.box(1, 0, 1, 15, 4, 15), Block.box(3, 4, 3, 13, 12, 13), Block.box(1, 12, 1, 15, 16, 15));
    private static final Set<BlockPos> BUSY = new HashSet<>();
    public static final int RITUAL_TICKS = 70;

    public PatronAltarBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return SHAPE;
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moving)
    {
        super.onPlace(state, level, pos, old, moving);
        if (!old.is(this))
            PatronRitual.refreshRing(level, pos);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving)
    {
        super.onRemove(state, level, pos, next, moving);
        if (!next.is(this))
            PatronRitual.refreshRing(level, pos);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        ItemStack stack = player.getItemInHand(hand);
        if (!(stack.getItem() instanceof EssenceItem essence))
        {
            if (hand == InteractionHand.MAIN_HAND && !level.isClientSide)
                player.displayClientMessage(Component.translatable("message.magick.ritual.hint"), true);
            return hand == InteractionHand.MAIN_HAND ? InteractionResult.sidedSuccess(level.isClientSide) : InteractionResult.PASS;
        }
        if (level.isClientSide)
            return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer sp) || !(level instanceof ServerLevel server) || BUSY.contains(pos))
            return InteractionResult.CONSUME;

        List<BlockPos> wrong = PatronRitual.problems(level, pos);
        if (!wrong.isEmpty())
        {
            sp.displayClientMessage(Component.translatable("message.magick.ritual.incomplete"), true);
            for (BlockPos p : wrong)
                server.sendParticles(ParticleTypes.SMOKE, p.getX() + 0.5, p.getY() + 1.1, p.getZ() + 0.5, 8, 0.25, 0.1, 0.25, 0.01);
            level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.6f, 1.2f);
            return InteractionResult.CONSUME;
        }
        PatronData.State patron = PatronData.state(sp);
        SpellElement element = PatronData.element(sp);
        if (patron == PatronData.State.NONE || element == null)
        {
            sp.displayClientMessage(Component.translatable("message.magick.ritual.no_patron"), true);
            return InteractionResult.CONSUME;
        }
        if (patron != PatronData.State.DEAD)
        {
            sp.displayClientMessage(Component.translatable("message.magick.ritual.alive"), true);
            return InteractionResult.CONSUME;
        }
        if (essence.getElement() != element)
        {
            sp.displayClientMessage(Component.translatable("message.magick.ritual.wrong_catalyst", element.displayName()), true);
            return InteractionResult.CONSUME;
        }
        PlayerMana mana = ManaCapability.get(sp).orElse(null);
        int cost = mana == null ? 0 : (int) Math.ceil(mana.getMaxMana() * 0.9);
        if (mana == null || !mana.consume(cost))
        {
            sp.displayClientMessage(Component.translatable("message.magick.ritual.no_mana", cost), true);
            return InteractionResult.CONSUME;
        }
        if (!sp.getAbilities().instabuild)
            stack.shrink(1);
        BUSY.add(pos.immutable());
        ritual(server, pos.immutable(), sp, element, 0);
        return InteractionResult.CONSUME;
    }

    /** O ritual: o fogo corre dos pilares para o altar e, no fim, o patrono volta. */
    private static void ritual(ServerLevel level, BlockPos altar, ServerPlayer player, SpellElement element, int t)
    {
        Vec3 center = Vec3.atCenterOf(altar).add(0, 0.8, 0);
        if (t == 0)
        {
            element.playRitualStart(level, center);
            level.playSound(null, altar, SoundEvents.BEACON_POWER_SELECT, SoundSource.BLOCKS, 1.5f, 0.6f);
        }
        if (t >= RITUAL_TICKS)
        {
            BUSY.remove(altar);
            if (!level.getBlockState(altar).is(com.yanonami.magick.registry.ModBlocks.PATRON_ALTAR.get())
                    || player.hasDisconnected() || PatronData.state(player) != PatronData.State.DEAD)
                return;
            element.finishRitual(level, center);
            level.sendParticles(SpellFx.shockwave(element, true, 5f), center.x, altar.getY() + 1.05, center.z, 1, 0, 0, 0, 0);
            com.yanonami.magick.advancement.ModTriggers.PATRON_REVIVE.trigger((net.minecraft.server.level.ServerPlayer) player, element, null, 0);
            PatronData.setState(player, PatronData.State.ACTIVE);
            PatronData.setHealth(player, 0f);
            PatronManager.recall(player, null);
            PatronManager.spawn(player, new Vec3(center.x, altar.getY() + 1, center.z));
            PatronData.sync(player);
            player.sendSystemMessage(Component.translatable("message.magick.ritual.revived"));
            com.yanonami.magick.skill.Skills.addAffinity(player, 20f);
            return;
        }
        float p = t / (float) RITUAL_TICKS;
        for (int[] c : PatronRitual.CORNERS)
        {
            Vec3 from = new Vec3(altar.getX() + c[0] + 0.5, altar.getY() + 2.1, altar.getZ() + c[1] + 0.5);
            Vec3 at = from.lerp(center, p);
            level.sendParticles(SpellFx.mote(element, 1.3f), at.x, at.y, at.z, 2, 0.05, 0.05, 0.05, 0.01);
            level.sendParticles(SpellFx.spark(element, true, 0.6f), from.x, from.y, from.z, 1, 0.1, 0.1, 0.1, 0.02);
        }
        for (int[] r : PatronRitual.RING)
            if (level.random.nextInt(6) == 0)
                level.sendParticles(SpellFx.spark(element, false, 0.5f), altar.getX() + r[0] + 0.5, altar.getY() + 1.05, altar.getZ() + r[1] + 0.5, 1, 0.2, 0, 0.2, 0.01);
        level.sendParticles(SpellFx.mote(element, 1.2f + p), center.x, center.y + p, center.z, 3, 0.2 + p * 0.4, 0.3, 0.2 + p * 0.4, 0.02);
        SpellScheduler.schedule(2, () -> ritual(level, altar, player, element, t + 2));
    }
}
