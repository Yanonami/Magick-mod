package com.yanonami.magick.entity;

import com.yanonami.magick.effect.BurnEffect;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Chama fervente cuspida pelo Golem de Sopa (e óleo fervente da Aranha-Frigideira): voa em arco, queima e soma um acúmulo de Queimadura. */
public class BoilingFlameEntity extends ThrowableProjectile
{
    private static final float DAMAGE = 3f;

    public BoilingFlameEntity(EntityType<? extends BoilingFlameEntity> type, Level level)
    {
        super(type, level);
    }

    public BoilingFlameEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.BOILING_FLAME.get(), owner, level);
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected float getGravity()
    {
        return 0.02f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            Vec3 p = position().add(0, 0.15, 0);
            SpellFx.trail(level(), SpellElement.FIRE, p, random);
            level().addParticle(ParticleTypes.FLAME, p.x, p.y, p.z, 0, 0.01, 0);
            if (random.nextInt(3) == 0)
                level().addParticle(ParticleTypes.FALLING_LAVA, p.x, p.y - 0.1, p.z, 0, 0, 0); // pingos de caldo
            if (random.nextInt(4) == 0)
                level().addParticle(ParticleTypes.SMOKE, p.x, p.y + 0.1, p.z, 0, 0.03, 0);
        }
        else if (tickCount > 80 || isInWater())
            splash(position());
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        if (level().isClientSide || !(result.getEntity() instanceof LivingEntity victim))
            return;
        Entity owner = getOwner();
        if (friendly(victim))
            return;
        if (victim.hurt(damageSources().mobProjectile(this, owner instanceof LivingEntity living ? living : null), DAMAGE))
            BurnEffect.addStack(victim, owner, this);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return !friendly(entity) && super.canHitEntity(entity);
    }

    /** Não acerta criaturas da mesma espécie de quem cuspiu (golens de sopa, aranhas-frigideira). */
    private boolean friendly(Entity entity)
    {
        Entity owner = getOwner();
        return owner != null && entity.getType() == owner.getType();
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide)
            splash(result.getLocation());
    }

    /** Respingo de caldo fervendo onde caiu. */
    private void splash(Vec3 at)
    {
        if (level() instanceof ServerLevel server)
        {
            SpellFx.impact(server, SpellElement.FIRE, at, 0.6f);
            server.sendParticles(ParticleTypes.LAVA, at.x, at.y, at.z, 3, 0.1, 0.1, 0.1, 0);
            server.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 10, 0.15, 0.15, 0.15, 0.05);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.FIRE_EXTINGUISH, SoundSource.HOSTILE, 0.5f, 1.6f);
        }
        discard();
    }
}
