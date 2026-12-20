package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Sol Nascente: um pequeno sol nasce {@link #LIFT} blocos acima do ponto mirado e cresce até
 * {@link #GROWN}, queimando e puxando para perto quem estiver em {@link #PULL_RADIUS} blocos a cada
 * {@link #PULSE} ticks; depois se concentra (encolhe brilhando mais) e em {@link #BURST} explode numa
 * coluna de luz: dano alto, fogo, brilho e cegueira em jogadores inimigos. A coluna some até {@link #LIFE}.
 */
public class RisingSunEntity extends Entity
{
    public static final int GROWN = 40, BURST = 62, LIFE = 84, PULSE = 8;
    public static final float LIFT = 3f, MAX_RADIUS = 2.2f, PULL_RADIUS = 7f, BURST_RADIUS = 7f;
    private static final float PULSE_DAMAGE = 2f, BURST_DAMAGE = 18f;

    private @Nullable UUID ownerId;

    public RisingSunEntity(EntityType<? extends RisingSunEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public RisingSunEntity(Level level, Player owner, Vec3 ground)
    {
        this(ModEntities.RISING_SUN.get(), level);
        ownerId = owner.getUUID();
        setPos(ground);
    }

    @Override
    protected void defineSynchedData() {}

    /** Raio do sol no tempo dado. */
    public static float radius(float age)
    {
        if (age < GROWN)
        {
            float t = age / GROWN;
            return MAX_RADIUS * (1 - (1 - t) * (1 - t));
        }
        if (age < BURST)
            return MAX_RADIUS * (1f - 0.3f * (age - GROWN) / (BURST - GROWN));
        return MAX_RADIUS * 0.7f * Math.max(0f, 1f - (age - BURST) / 4f);
    }

    /** O centro do sol (sobe enquanto nasce). */
    public static float lift(float age)
    {
        return LIFT * Math.min(1f, 0.3f + age / GROWN);
    }

    @Override
    public void tick()
    {
        super.tick();
        Vec3 sun = position().add(0, lift(tickCount), 0);
        if (level().isClientSide)
        {
            if (tickCount < BURST)
                for (int i = 0; i < 2; i++)
                {
                    Vec3 d = new Vec3(random.nextDouble() - 0.5, random.nextDouble() - 0.5, random.nextDouble() - 0.5).normalize();
                    Vec3 p = sun.add(d.scale(radius(tickCount) + 1.5));
                    Vec3 v = d.scale(-0.12);
                    level().addParticle(ParticleTypes.END_ROD, p.x, p.y, p.z, v.x, v.y, v.z);
                }
            return;
        }
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        if (tickCount == 1)
        {
            playSound(SoundEvents.BEACON_POWER_SELECT, 2f, 0.6f);
            playSound(SoundEvents.FIRECHARGE_USE, 1.5f, 0.5f);
        }
        if (tickCount % 20 == 0 && tickCount < BURST)
            playSound(SoundEvents.BEACON_AMBIENT, 2f, 0.8f + tickCount * 0.01f);
        if (tickCount > 6 && tickCount < BURST && tickCount % PULSE == 0)
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(PULL_RADIUS), e -> canHurt(e, owner)))
            {
                Vec3 to = sun.subtract(e.getBoundingBox().getCenter());
                if (to.length() > PULL_RADIUS)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), PULSE_DAMAGE);
                e.setSecondsOnFire(3);
                Vec3 pull = to.multiply(1, 0, 1).normalize().scale(0.25);
                e.push(pull.x, 0.05, pull.z);
                e.hurtMarked = true;
            }
        if (tickCount == BURST - 8)
            playSound(SoundEvents.BEACON_DEACTIVATE, 2f, 0.6f);
        if (tickCount == BURST)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(BURST_RADIUS, 8, BURST_RADIUS), e -> canHurt(e, owner)))
            {
                double d = e.position().distanceTo(position());
                if (d > BURST_RADIUS + 0.5)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), BURST_DAMAGE * (float) (1 - 0.4 * d / BURST_RADIUS) * (e.isInvertedHealAndHarm() ? 1.3f : 1f));
                e.setSecondsOnFire(6);
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 120, 0));
                if (e instanceof Player)
                    e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0));
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.9);
                e.push(push.x, 0.6, push.z);
                e.hurtMarked = true;
            }
            server.sendParticles(ParticleTypes.FLASH, sun.x, sun.y, sun.z, 2, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.END_ROD, sun.x, sun.y, sun.z, 150, 1.5, 2, 1.5, 0.5);
            server.sendParticles(ParticleTypes.FLAME, getX(), getY() + 0.2, getZ(), 80, 3, 0.2, 3, 0.1);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, BURST_RADIUS + 3), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, BURST_RADIUS), sun.x, sun.y, sun.z, 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.LIGHT, sun, 3f);
            playSound(SoundEvents.GENERIC_EXPLODE, 3f, 1.2f);
            playSound(SoundEvents.TOTEM_USE, 1.5f, 1.4f);
            playSound(SoundEvents.BELL_BLOCK, 3f, 0.5f);
        }
    }

    private boolean canHurt(LivingEntity e, @Nullable Entity owner)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }
}
