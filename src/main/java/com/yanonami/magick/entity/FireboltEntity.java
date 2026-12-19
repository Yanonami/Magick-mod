package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Projétil do feitiço Fogo: um núcleo de fogo com velas girando em volta. Ao bater em algo,
 * estoura e espalha as velas, que caem acesas, derretem e explodem ({@link MeltingCandleEntity}).
 */
public class FireboltEntity extends ThrowableProjectile
{
    private static final int MAX_LIFE = 60;
    /** Quantas velas o projétil solta ao estourar. */
    public static final int CANDLES = 4;
    private static final float IMPACT_DAMAGE = 3f;

    public FireboltEntity(EntityType<? extends FireboltEntity> type, Level level)
    {
        super(type, level);
    }

    public FireboltEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.FIREBOLT.get(), owner, level);
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected float getGravity()
    {
        return 0.01f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            Vec3 pos = position().add(0, 0.15, 0);
            SpellFx.trail(level(), SpellElement.FIRE, pos, random);
            level().addParticle(ParticleTypes.FLAME, pos.x, pos.y, pos.z,
                    (random.nextDouble() - 0.5) * 0.04, 0.02, (random.nextDouble() - 0.5) * 0.04);
            if (random.nextInt(3) == 0)
                level().addParticle(ParticleTypes.SMOKE, pos.x, pos.y, pos.z, 0, 0.02, 0);
        }
        else if (tickCount > MAX_LIFE)
        {
            burst(position());
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        Entity target = result.getEntity();
        if (!level().isClientSide && target instanceof LivingEntity living)
        {
            living.hurt(damageSources().indirectMagic(this, getOwner()), IMPACT_DAMAGE);
            living.setSecondsOnFire(3);
        }
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide)
        {
            // Um pouco para trás, para as velas não nascerem dentro do bloco.
            Vec3 back = getDeltaMovement().lengthSqr() > 1e-4 ? getDeltaMovement().normalize().scale(-0.4) : Vec3.ZERO;
            burst(result.getLocation().add(back).add(0, 0.2, 0));
        }
    }

    /** Estoura: explosão de fogo pequena e as velas voando em arco para todos os lados. */
    private void burst(Vec3 at)
    {
        if (!(level() instanceof ServerLevel server))
            return;
        SpellFx.impact(server, SpellElement.FIRE, at, 0.8f);
        server.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 20, 0.2, 0.2, 0.2, 0.08);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1f, 1.2f);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.CANDLE_EXTINGUISH, SoundSource.PLAYERS, 1f, 0.6f);
        float start = random.nextFloat() * Mth.TWO_PI;
        for (int i = 0; i < CANDLES; i++)
        {
            float a = start + i * Mth.TWO_PI / CANDLES + (random.nextFloat() - 0.5f) * 0.6f;
            double speed = 0.16 + random.nextDouble() * 0.12;
            MeltingCandleEntity candle = new MeltingCandleEntity(server, getOwner(), at);
            candle.setDeltaMovement(Mth.cos(a) * speed, 0.32 + random.nextDouble() * 0.12, Mth.sin(a) * speed);
            server.addFreshEntity(candle);
        }
        discard();
    }
}
