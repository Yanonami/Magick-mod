package com.yanonami.magick.devourer;

import com.yanonami.magick.Magick;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Mantém Quorvath junto do dono, escreve as mortes no livro, cuida dos mortos chamados e da troca ombro/chão. */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class QuorvathEvents
{
    /** dono -> a entidade dele (a da cerimônia ou a do ombro/livro). */
    private static final Map<UUID, UUID> SPAWNED = new HashMap<>();

    private QuorvathEvents() {}

    static void track(ServerPlayer owner, QuorvathEntity q)
    {
        SPAWNED.put(owner.getUUID(), q.getUUID());
    }

    static QuorvathEntity find(ServerPlayer owner)
    {
        UUID id = SPAWNED.get(owner.getUUID());
        return id != null && owner.serverLevel().getEntity(id) instanceof QuorvathEntity q && !q.isRemoved() ? q : null;
    }

    /** A terceira punhalada: Quorvath morre, o pacto acaba e o jogador fica livre para ter um patrono. */
    static void kill(ServerPlayer owner)
    {
        QuorvathEntity q = find(owner);
        SPAWNED.remove(owner.getUUID());
        QuorvathData.revoke(owner);
        if (q == null)
            return;
        ServerLevel level = owner.serverLevel();
        Vec3 at = q.mode() == QuorvathEntity.SHOULDER ? owner.position().add(0, 1.5, 0) : q.position().add(0, 0.5, 0);
        level.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y, at.z, 80, 0.5, 0.5, 0.5, 0.1);
        level.sendParticles(ParticleTypes.SCULK_SOUL, at.x, at.y, at.z, 40, 0.4, 0.6, 0.4, 0.08);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.WARDEN_DEATH, SoundSource.PLAYERS, 1.5f, 1.2f);
        q.discard();
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % 10 != 0)
            return;
        if (!QuorvathData.has(player) || !player.isAlive() || player.isSpectator() || find(player) != null)
            return;
        QuorvathEntity q = QuorvathEntity.make(player.serverLevel(), player, QuorvathEntity.SHOULDER);
        player.serverLevel().addFreshEntity(q);
        track(player, q);
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase == TickEvent.Phase.END)
            Servants.tick(event.getServer());
    }

    /** O que o dono (ou um morto dele) mata entra no livro. */
    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event)
    {
        LivingEntity dead = event.getEntity();
        if (dead.level().isClientSide || !Servants.recordable(dead))
            return;
        Entity killer = event.getSource().getEntity();
        ServerPlayer owner = killer instanceof ServerPlayer p ? p : null;
        if (owner == null && killer != null && Servants.owner(killer) != null)
            owner = dead.getServer().getPlayerList().getPlayer(Servants.owner(killer));
        if (owner == null || !QuorvathData.has(owner))
            return;
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(dead.getType());
        if (id != null && QuorvathData.record(owner, id))
            owner.displayClientMessage(Component.translatable("message.magick.quorvath.recorded", dead.getType().getDescription()).withStyle(ChatFormatting.DARK_PURPLE), true);
    }

    /** Agachado, mão vazia, clique direito num bloco: Quorvath desce do ombro e vira o grimório ali. */
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event)
    {
        if (!(event.getEntity() instanceof ServerPlayer player) || event.getHand() != InteractionHand.MAIN_HAND
                || !player.isShiftKeyDown() || !player.getMainHandItem().isEmpty() || !QuorvathData.has(player))
            return;
        // Mesas, altares, baús...: o agachar + mão vazia é deles (pegar o livro da mesa de feitiçaria, por exemplo).
        var clicked = player.level().getBlockState(event.getPos());
        if (player.level().getBlockEntity(event.getPos()) != null
                || Magick.MODID.equals(ForgeRegistries.BLOCKS.getKey(clicked.getBlock()).getNamespace()))
            return;
        QuorvathEntity q = find(player);
        if (q != null && q.mode() == QuorvathEntity.RITE)
            player.displayClientMessage(Component.translatable("message.magick.quorvath.wait").withStyle(ChatFormatting.GRAY), true);
        if (q == null || q.mode() != QuorvathEntity.SHOULDER)
            return;
        Vec3 at = Vec3.atBottomCenterOf(event.getPos().relative(event.getFace() == null ? net.minecraft.core.Direction.UP : event.getFace()));
        q.putDown(at, player.getYRot() + 180);
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
    }

    @SubscribeEvent
    public static void onChangeTarget(LivingChangeTargetEvent event)
    {
        UUID owner = Servants.owner(event.getEntity());
        if (owner != null && Servants.friendly(event.getNewTarget(), owner))
            event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onDrops(LivingDropsEvent event)
    {
        if (Servants.owner(event.getEntity()) != null)
            event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onExperience(LivingExperienceDropEvent event)
    {
        if (Servants.owner(event.getEntity()) != null)
            event.setCanceled(true);
    }

    /** Um morto que ficou salvo no mapa (o jogo fechou com ele chamado) não volta. */
    @SubscribeEvent
    public static void onJoin(EntityJoinLevelEvent event)
    {
        Entity e = event.getEntity();
        if (!event.getLevel().isClientSide && e.getPersistentData().getBoolean(Servants.TAG) && Servants.owner(e) == null)
            event.setCanceled(true);
    }
}
