package com.yanonami.magick.entity;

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

import java.util.HashSet;
import java.util.Set;

/**
 * Corte Escaldante: uma lâmina de fogo em meia-lua, deitada, que voa reto e atravessa até
 * {@link #MAX_HITS} criaturas, queimando cada uma uma vez. Deixa brasas pelo caminho e se desfaz
 * numa labareda ao bater num bloco ou no fim do alcance.
 */
public class SearingSlashEntity extends ThrowableProjectile
{
    /** Raio do arco, em blocos (o renderizador usa o mesmo). */
    public static final float ARC_RADIUS = 1.35f;
    private static final float DAMAGE = 6f;
    private static final int FIRE_SECONDS = 4, LIFE = 22, MAX_HITS = 4;

    private final Set<Integer> hit = new HashSet<>();

    public SearingSlashEntity(EntityType<? extends SearingSlashEntity> type, Level level)
    {
        super(type, level);
    }

    public SearingSlashEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.SEARING_SLASH.get(), owner, level);
    }

    @Override
    protected void defineSynchedData() {}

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
        Vec3 c = position().add(0, getBbHeight() / 2, 0);
        if (level().isClientSide)
        {
            // Brasas soltando das pontas e do fio da lâmina.
            Vec3 dir = getDeltaMovement().normalize();
            Vec3 side = dir.cross(new Vec3(0, 1, 0)).normalize();
            for (int i = 0; i < 4; i++)
            {
                double t = (random.nextDouble() * 2 - 1);
                Vec3 p = c.add(side.scale(t * ARC_RADIUS)).add(dir.scale(-Math.abs(t) * ARC_RADIUS * 0.5));
                level().addParticle(random.nextInt(3) == 0 ? ParticleTypes.LAVA : ParticleTypes.FLAME, p.x, p.y, p.z,
                        -dir.x * 0.05, 0.02, -dir.z * 0.05);
            }
            level().addParticle(SpellFx.spark(SpellElement.FIRE, random.nextBoolean(), 1.2f), c.x, c.y, c.z, 0, 0, 0);
            return;
        }
        if (tickCount > LIFE)
        {
            burst(c);
            return;
        }
        Entity owner = getOwner();
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(ARC_RADIUS * 0.8, 0.4, ARC_RADIUS * 0.8),
                e -> e.isAlive() && e != owner && !e.isSpectator() && !(owner != null && owner.isAlliedTo(e)) && !hit.contains(e.getId())))
            strike(victim);
    }

    private void strike(LivingEntity victim)
    {
        hit.add(victim.getId());
        victim.hurt(damageSources().indirectMagic(this, getOwner()), DAMAGE);
        victim.setSecondsOnFire(FIRE_SECONDS);
        Vec3 at = victim.getBoundingBox().getCenter();
        if (level() instanceof ServerLevel server)
        {
            SpellFx.impact(server, SpellElement.FIRE, at, 0.8f);
            server.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 18, 0.3, 0.4, 0.3, 0.08);
        }
        level().playSound(null, at.x, at.y, at.z, SoundEvents.BLAZE_HURT, SoundSource.PLAYERS, 0.6f, 1.6f);
        if (hit.size() >= MAX_HITS)
            burst(position());
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {}

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide && result.getType() == HitResult.Type.BLOCK)
            burst(result.getLocation());
    }

    private void burst(Vec3 at)
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 30, 0.6, 0.2, 0.6, 0.06);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, at.x, at.y, at.z, 8, 0.4, 0.2, 0.4, 0.02);
            SpellFx.impact(server, SpellElement.FIRE, at, 0.9f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.6f, 1.3f);
        }
        discard();
    }
}
