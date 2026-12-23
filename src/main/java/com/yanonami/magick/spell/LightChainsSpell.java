package com.yanonami.magick.spell;

import com.yanonami.magick.entity.LightChainsEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Correntes de Luz: mire numa criatura (até 24 blocos). Dezesseis correntes douradas saem de círculos
 * de luz no chão, no céu e em volta dela, prendem os braços e as pernas dela por 6 s (3 s nas
 * criaturas muito fortes): não anda, não pula, não voa e não fere ninguém. No fim, puxam de volta,
 * um membro de cada vez, ferindo e arrancando o alvo.
 */
public class LightChainsSpell implements Spell
{
    private static final double RANGE = 24;

    @Override
    public int manaCost()
    {
        return 70;
    }

    @Override
    public int cooldownTicks()
    {
        return 400;
    }

    /** A criatura na mira, sem atravessar paredes. */
    private static @Nullable LivingEntity aimed(ServerLevel level, ServerPlayer caster)
    {
        Vec3 eye = caster.getEyePosition();
        Vec3 end = eye.add(caster.getViewVector(1f).scale(RANGE));
        HitResult block = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, caster));
        if (block.getType() != HitResult.Type.MISS)
            end = block.getLocation();
        AABB box = caster.getBoundingBox().expandTowards(end.subtract(eye)).inflate(1.5);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, caster, eye, end, box,
                e -> e instanceof LivingEntity living && living.isAlive() && !e.isSpectator() && !e.isAlliedTo(caster) && !caster.isAlliedTo(e), 0.6f);
        return hit != null && hit.getEntity() instanceof LivingEntity living ? living : null;
    }

    @Override
    public boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        if (aimed(level, caster) != null)
            return true;
        caster.displayClientMessage(Component.translatable("message.magick.light_chains.no_target"), true);
        return false;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        LivingEntity target = aimed(level, caster);
        if (target == null)
            return;
        // Lançar de novo no mesmo alvo troca as correntes antigas pelas novas.
        for (LightChainsEntity old : level.getEntitiesOfClass(LightChainsEntity.class, target.getBoundingBox().inflate(2), c -> c.target() == target))
            old.discard();
        int duration = target.getMaxHealth() > 150 ? 60 : 120;
        level.addFreshEntity(new LightChainsEntity(level, caster, target, duration));
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, 4f), target.getX(), target.getY() + 0.1, target.getZ(), 1, 0, 0, 0, 0);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1f, 1.8f);
        level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.CHAIN_FALL, SoundSource.PLAYERS, 2f, 0.6f);
    }
}
