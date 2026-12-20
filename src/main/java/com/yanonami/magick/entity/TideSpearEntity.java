package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Lança de Maré: uma lança de água com correntes girando em volta. Tamanho 1 é a lança atirada
 * (Grau I): acerta uma criatura, fere, empurra forte e deixa lenta. Tamanhos maiores são as lanças
 * gigantes que caem do céu no Dilúvio de Lanças: explodem em área ao tocar o chão ou alguém.
 */
public class TideSpearEntity extends ThrowableProjectile
{
    private static final EntityDataAccessor<Float> SIZE = SynchedEntityData.defineId(TideSpearEntity.class, EntityDataSerializers.FLOAT);

    public TideSpearEntity(EntityType<? extends TideSpearEntity> type, Level level)
    {
        super(type, level);
    }

    public TideSpearEntity(Level level, LivingEntity owner, float size)
    {
        super(ModEntities.TIDE_SPEAR.get(), owner, level);
        entityData.set(SIZE, size);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(SIZE, 1f);
    }

    public float size()
    {
        return entityData.get(SIZE);
    }

    private boolean giant()
    {
        return size() > 1.5f;
    }

    @Override
    protected float getGravity()
    {
        return giant() ? 0f : 0.008f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (isRemoved())
            return;
        if (level().isClientSide)
        {
            Vec3 c = position();
            Vec3 back = getDeltaMovement().normalize().scale(-0.6 * size());
            float s = size();
            for (int i = 0; i < (giant() ? 5 : 2); i++)
                level().addParticle(random.nextBoolean() ? ParticleTypes.SPLASH : ParticleTypes.BUBBLE_POP,
                        c.x + back.x + (random.nextDouble() - 0.5) * 0.4 * s, c.y + back.y + (random.nextDouble() - 0.5) * 0.4 * s,
                        c.z + back.z + (random.nextDouble() - 0.5) * 0.4 * s, 0, 0, 0);
            if (random.nextInt(3) == 0)
                level().addParticle(SpellFx.mote(SpellElement.WATER, 0.8f + 0.3f * s), c.x, c.y, c.z, 0, 0, 0);
            return;
        }
        if (tickCount > (giant() ? 80 : 60))
            discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        if (level().isClientSide)
            return;
        if (giant())
        {
            crash(result.getLocation());
            return;
        }
        Entity target = result.getEntity();
        target.hurt(damageSources().indirectMagic(this, getOwner()), 8f);
        Vec3 push = getDeltaMovement().multiply(1, 0, 1).normalize().scale(1.1);
        target.push(push.x, 0.3, push.z);
        target.hurtMarked = true;
        if (target instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 1));
        splash(result.getLocation(), 1f);
        discard();
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide && result.getType() == HitResult.Type.BLOCK)
        {
            if (giant())
                crash(result.getLocation());
            else
            {
                splash(result.getLocation(), 0.8f);
                discard();
            }
        }
    }

    /** Lança gigante: explosão de água em área (raio e dano crescem com o tamanho). */
    private void crash(Vec3 at)
    {
        if (!(level() instanceof ServerLevel server))
            return;
        float size = size(), radius = size * 0.9f;
        Entity owner = getOwner();
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(at, at).inflate(radius),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative())))
        {
            double d = e.position().distanceTo(at);
            if (d > radius + 0.5)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), (5f + size * 2f) * (float) (1 - 0.4 * d / radius));
            Vec3 push = e.position().subtract(at).multiply(1, 0, 1).normalize().scale(0.5 + 0.15 * size);
            e.push(push.x, 0.3 + 0.05 * size, push.z);
            e.hurtMarked = true;
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2));
        }
        splash(at, size);
        // Gêiser: coluna de água subindo do ponto.
        for (int k = 0; k < (int) (size * 4); k++)
            server.sendParticles(ParticleTypes.SPLASH, at.x, at.y + k * 0.4, at.z, 10, 0.25 * size * 0.4, 0.1, 0.25 * size * 0.4, 0.1);
        discard();
    }

    private void splash(Vec3 at, float size)
    {
        if (!(level() instanceof ServerLevel server))
            return;
        server.sendParticles(ParticleTypes.SPLASH, at.x, at.y + 0.2, at.z, (int) (40 * size), 0.4 * size, 0.3, 0.4 * size, 0.2);
        server.sendParticles(ParticleTypes.BUBBLE_POP, at.x, at.y + 0.2, at.z, (int) (20 * size), 0.5 * size, 0.4, 0.5 * size, 0.05);
        server.sendParticles(ParticleTypes.FALLING_WATER, at.x, at.y + 1.2 * size, at.z, (int) (25 * size), 0.6 * size, 0.4, 0.6 * size, 0);
        server.sendParticles(SpellFx.shockwave(SpellElement.WATER, true, 1.2f * size), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
        SpellFx.impact(server, SpellElement.WATER, at, 0.6f * size);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.PLAYER_SPLASH_HIGH_SPEED, SoundSource.PLAYERS, 0.6f + 0.3f * size, 1.1f - 0.1f * size);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.TRIDENT_HIT, SoundSource.PLAYERS, 0.8f, 0.9f);
    }
}
