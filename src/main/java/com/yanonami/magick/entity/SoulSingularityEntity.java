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
 * Singularidade das Almas: um buraco negro se forma {@link #HEIGHT} blocos acima do ponto mirado
 * ({@link #FORM}), puxa tudo num raio de {@link #PULL_RADIUS} e esmaga quem chega no núcleo (dano aos
 * poucos), enquanto caveiras e espíritos espiralam para dentro (só visual); em {@link #IMPLODE} implode
 * e esmaga todos contra o chão.
 */
public class SoulSingularityEntity extends Entity
{
    public static final int FORM = 20, IMPLODE = 104, LIFE = 130;
    public static final float HEIGHT = 3.5f, PULL_RADIUS = 12f, CORE = 2.2f, IMPLODE_RADIUS = 7f;
    private static final float CRUSH_DAMAGE = 3f, IMPLODE_DAMAGE = 20f;

    private @Nullable UUID ownerId;

    public SoulSingularityEntity(EntityType<? extends SoulSingularityEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public SoulSingularityEntity(Level level, Player owner, Vec3 ground)
    {
        this(ModEntities.SOUL_SINGULARITY.get(), level);
        ownerId = owner.getUUID();
        setPos(ground.add(0, HEIGHT, 0));
    }

    @Override
    protected void defineSynchedData() {}

    private boolean foe(@Nullable Entity owner, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount == 1)
            playSound(SoundEvents.BEACON_ACTIVATE, 2f, 0.5f);
        if (tickCount % 20 == 5 && tickCount < IMPLODE)
            playSound(SoundEvents.PORTAL_AMBIENT, 2f, 0.4f);
        if (tickCount % 9 == 0 && tickCount < IMPLODE)
            playSound(SoundEvents.SOUL_ESCAPE, 1.5f, 0.5f + random.nextFloat() * 0.3f);
        if (tickCount >= FORM / 2 && tickCount < IMPLODE)
        {
            float power = Math.min(1f, (tickCount - FORM / 2f) / FORM);
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(PULL_RADIUS), e -> foe(owner, e)))
            {
                Vec3 to = position().subtract(e.getBoundingBox().getCenter());
                double d = to.length();
                if (d > PULL_RADIUS)
                    continue;
                if (d < CORE)
                {
                    e.setDeltaMovement(to.scale(0.3));
                    e.fallDistance = 0;
                    if (tickCount % 10 == 0)
                    {
                        e.hurt(damageSources().indirectMagic(this, owner), CRUSH_DAMAGE);
                        e.invulnerableTime = 0;
                    }
                }
                else
                {
                    Vec3 swirl = new Vec3(-to.z, 0, to.x).normalize().scale(0.1);
                    e.setDeltaMovement(e.getDeltaMovement().scale(0.55).add(to.normalize().scale(power * (0.2 + 0.3 * (1 - d / PULL_RADIUS)))).add(swirl));
                }
                e.hurtMarked = true;
            }
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY(), getZ(), 6, PULL_RADIUS * 0.3, PULL_RADIUS * 0.2, PULL_RADIUS * 0.3, 0.1);
            if (tickCount % 4 == 0)
                server.sendParticles(ParticleTypes.SCULK_SOUL, getX(), getY(), getZ(), 2, 3, 2, 3, 0.02);
        }
        if (tickCount == IMPLODE - 14)
            playSound(SoundEvents.WARDEN_SONIC_CHARGE, 2f, 0.5f);
        if (tickCount == IMPLODE)
        {
            Vec3 ground = position().subtract(0, HEIGHT, 0);
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(IMPLODE_RADIUS, HEIGHT + 3, IMPLODE_RADIUS), e -> foe(owner, e)))
            {
                double d = e.position().subtract(ground).horizontalDistance();
                if (d > IMPLODE_RADIUS)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), IMPLODE_DAMAGE * (float) (1 - 0.4 * d / IMPLODE_RADIUS));
                e.setDeltaMovement(0, -3, 0);
                e.hurtMarked = true;
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 3));
            }
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY(), getZ(), 200, 1, 1, 1, 1.2);
            server.sendParticles(ParticleTypes.SCULK_SOUL, getX(), getY(), getZ(), 40, 1, 1, 1, 0.3);
            server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, ground.x, ground.y + 0.5, ground.z, 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, IMPLODE_RADIUS + 3), ground.x, ground.y + 0.1, ground.z, 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.GRAVITY, ground.add(0, 0.5, 0), 2.4f);
            playSound(SoundEvents.WARDEN_SONIC_BOOM, 2.5f, 0.5f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2.5f, 0.5f);
            playSound(SoundEvents.ANVIL_LAND, 2f, 0.3f);
        }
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
