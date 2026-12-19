package com.yanonami.magick.spell;

import com.yanonami.magick.entity.IceSpikeEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;

/**
 * Gelo: cada uso cria uma estaca de gelo flutuando sobre o jogador (até 5, formando um arco do
 * ombro direito ao esquerdo por cima da cabeça). Com o livro na mão, o botão esquerdo lança todas,
 * uma atrás da outra, teleguiadas para o alvo na mira.
 */
public class IceSpell implements Spell
{
    /** Alcance da mira ao lançar. */
    private static final double AIM_RANGE = 48;

    @Override
    public int manaCost()
    {
        return 12;
    }

    @Override
    public int cooldownTicks()
    {
        return 8;
    }

    /** Estacas do jogador que ainda estão em órbita (funciona no cliente e no servidor). */
    public static List<IceSpikeEntity> orbitingSpikes(Level level, Player owner)
    {
        return level.getEntitiesOfClass(IceSpikeEntity.class, owner.getBoundingBox().inflate(5),
                spike -> spike.isOrbiting() && spike.getOwner() == owner);
    }

    @Override
    public boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        if (orbitingSpikes(level, caster).size() < IceSpikeEntity.MAX_SPIKES)
            return true;
        caster.displayClientMessage(Component.translatable("message.magick.max_spikes", IceSpikeEntity.MAX_SPIKES)
                .withStyle(ChatFormatting.AQUA), true);
        return false;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        boolean[] used = new boolean[IceSpikeEntity.MAX_SPIKES];
        for (IceSpikeEntity spike : orbitingSpikes(level, caster))
            used[spike.slot()] = true;
        int slot = 0;
        while (slot < used.length && used[slot])
            slot++;
        if (slot >= used.length)
            return;

        IceSpikeEntity spike = new IceSpikeEntity(level, caster, slot);
        level.addFreshEntity(spike);
        SpellFx.castBurst(level, SpellElement.ICE, spike.position(), new Vec3(0, 1, 0));
        level.playSound(null, spike.getX(), spike.getY(), spike.getZ(), SoundEvents.AMETHYST_CLUSTER_PLACE, SoundSource.PLAYERS, 1f, 1.4f);
        level.playSound(null, spike.getX(), spike.getY(), spike.getZ(), SoundEvents.POWDER_SNOW_PLACE, SoundSource.PLAYERS, 0.8f, 1.2f);
        if (slot == IceSpikeEntity.MAX_SPIKES - 1)
            caster.displayClientMessage(Component.translatable("message.magick.spikes_ready").withStyle(ChatFormatting.AQUA), true);
    }

    /** Botão esquerdo (pacote do cliente): lança todas as estacas em órbita, uma a cada 4 ticks. */
    public static void launch(ServerPlayer caster)
    {
        ServerLevel level = caster.serverLevel();
        List<IceSpikeEntity> spikes = orbitingSpikes(level, caster);
        if (spikes.isEmpty())
            return;
        spikes.sort(Comparator.comparingInt(IceSpikeEntity::slot));

        Vec3 eye = caster.getEyePosition();
        Vec3 look = caster.getViewVector(1f);
        Vec3 end = eye.add(look.scale(AIM_RANGE));
        HitResult block = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, caster));
        if (block.getType() != HitResult.Type.MISS)
            end = block.getLocation();
        // Mira com uma folga de 1 bloco, para não precisar acertar o alvo em cheio.
        AABB area = caster.getBoundingBox().expandTowards(look.scale(AIM_RANGE)).inflate(1.5);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, caster, eye, end, area,
                e -> e instanceof LivingEntity && e.isAlive() && !e.isSpectator() && e.isPickable(), 1.0f);
        Entity target = hit == null ? null : hit.getEntity();

        for (int i = 0; i < spikes.size(); i++)
            spikes.get(i).launch(target == null ? -1 : target.getId(), end, i * 4);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.8f, 1.6f);
    }
}
