package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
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
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Meia-lua de raio: uma lâmina curva de eletricidade que voa reto, sem cair. Cada lançamento sai
 * numa inclinação diferente (ROLL). Acerta quem tocar no arco (mais largo que o projétil),
 * causa dano e deixa o alvo Eletrocutado.
 */
public class LightningCrescentEntity extends ThrowableProjectile
{
    /** Raio do arco da meia-lua, em blocos. */
    public static final float ARC_RADIUS = 0.95f;
    private static final float DAMAGE = 7f;
    private static final int SHOCK_TICKS = 100;
    private static final int LIFE = 28;

    private static final EntityDataAccessor<Float> ROLL = SynchedEntityData.defineId(LightningCrescentEntity.class, EntityDataSerializers.FLOAT);

    public LightningCrescentEntity(EntityType<? extends LightningCrescentEntity> type, Level level)
    {
        super(type, level);
    }

    public LightningCrescentEntity(Level level, LivingEntity owner, float roll)
    {
        super(ModEntities.LIGHTNING_CRESCENT.get(), owner, level);
        entityData.set(ROLL, roll);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(ROLL, 0f);
    }

    /** Inclinação da meia-lua em volta da direção do voo, em graus. */
    public float roll()
    {
        return entityData.get(ROLL);
    }

    @Override
    protected float getGravity()
    {
        return 0f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (isRemoved())
            return;
        if (level().isClientSide)
        {
            Vec3 c = position().add(0, getBbHeight() / 2, 0);
            Vec3[] tips = tips(c);
            for (Vec3 tip : tips)
            {
                level().addParticle(ParticleTypes.ELECTRIC_SPARK, tip.x, tip.y, tip.z, 0, 0, 0);
                level().addParticle(SpellFx.spark(SpellElement.LIGHTNING, random.nextBoolean(), 1f), tip.x, tip.y, tip.z, 0, 0, 0);
            }
            if (random.nextInt(2) == 0)
                SpellFx.crackle(level(), SpellElement.LIGHTNING, tips[0], tips[1], random);
            return;
        }
        if (tickCount > LIFE)
        {
            fizzle(position());
            return;
        }
        // O arco é largo: acerta quem estiver perto dele, não só no centro.
        Entity owner = getOwner();
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(ARC_RADIUS * 0.7),
                e -> e.isAlive() && e != owner && !e.isSpectator()))
        {
            strike(victim);
            return;
        }
    }

    /** As duas pontas da meia-lua, no mundo (para as faíscas). */
    private Vec3[] tips(Vec3 center)
    {
        Vec3 dir = getDeltaMovement().lengthSqr() > 1e-6 ? getDeltaMovement().normalize() : new Vec3(0, 0, 1);
        Vec3 side = dir.cross(new Vec3(0, 1, 0));
        side = side.lengthSqr() < 1e-6 ? new Vec3(1, 0, 0) : side.normalize();
        Vec3 up = side.cross(dir).normalize();
        float roll = roll() * Mth.DEG_TO_RAD;
        Vec3 across = side.scale(Mth.cos(roll)).add(up.scale(Mth.sin(roll)));
        Vec3 back = dir.scale(-ARC_RADIUS * 0.45);
        return new Vec3[]{center.add(across.scale(ARC_RADIUS)).add(back), center.add(across.scale(-ARC_RADIUS)).add(back)};
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity victim)
            strike(victim);
    }

    private void strike(LivingEntity victim)
    {
        if (victim.hurt(damageSources().indirectMagic(this, getOwner()), DAMAGE))
            victim.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), SHOCK_TICKS), getOwner());
        Vec3 at = victim.getBoundingBox().getCenter();
        if (level() instanceof ServerLevel server)
        {
            SpellFx.impact(server, SpellElement.LIGHTNING, at, 1f);
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 30, 0.3, 0.4, 0.3, 0.4);
        }
        level().playSound(null, at.x, at.y, at.z, SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.PLAYERS, 0.7f, 1.6f);
        discard();
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide && result.getType() == HitResult.Type.BLOCK)
            fizzle(result.getLocation());
    }

    private void fizzle(Vec3 at)
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 20, 0.3, 0.3, 0.3, 0.3);
            SpellFx.impact(server, SpellElement.LIGHTNING, at, 0.6f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.FIREWORK_ROCKET_BLAST, SoundSource.PLAYERS, 0.5f, 1.8f);
        }
        discard();
    }
}
