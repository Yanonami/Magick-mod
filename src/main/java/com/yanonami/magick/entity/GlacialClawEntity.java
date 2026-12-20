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
 * Garra Glacial: três lâminas curvas de cristal rasgam o ar em diagonal na frente do jogador
 * (o renderizador anima o golpe). No tick {@link #HIT} tudo num cone à frente leva dano, fica lento e
 * começa a congelar. Some depois de {@link #LIFE} ticks, soltando cacos de gelo.
 */
public class GlacialClawEntity extends Entity
{
    public static final int HIT = 3, LIFE = 14;
    private static final double REACH = 5.0, CONE = 0.45;
    private static final float DAMAGE = 8f;

    private @Nullable UUID ownerId;

    public GlacialClawEntity(EntityType<? extends GlacialClawEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public GlacialClawEntity(Level level, Player owner)
    {
        this(ModEntities.GLACIAL_CLAW.get(), level);
        ownerId = owner.getUUID();
        Vec3 look = owner.getLookAngle();
        setPos(owner.getEyePosition().add(look.scale(1.6)).add(0, -0.3, 0));
        setYRot(owner.getYRot());
        setXRot(owner.getXRot());
        yRotO = getYRot();
        xRotO = getXRot();
    }

    @Override
    protected void defineSynchedData() {}

    /** Direção do golpe (convenção de mob: yRot = atan2(-x, z), xRot positivo para baixo). */
    public Vec3 facing()
    {
        return Vec3.directionFromRotation(getXRot(), getYRot());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (tickCount >= HIT && tickCount < HIT + 4)
                for (int i = 0; i < 6; i++)
                    level().addParticle(ParticleTypes.SNOWFLAKE, getX() + (random.nextDouble() - 0.5) * 2.4, getY() + (random.nextDouble() - 0.5) * 2,
                            getZ() + (random.nextDouble() - 0.5) * 2.4, (random.nextDouble() - 0.5) * 0.2, -0.05, (random.nextDouble() - 0.5) * 0.2);
            return;
        }
        if (tickCount == HIT)
            strike((ServerLevel) level());
        if (tickCount > LIFE)
            discard();
    }

    private void strike(ServerLevel server)
    {
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        Vec3 dir = facing();
        Vec3 from = position().subtract(dir.scale(1.6));
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(REACH),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative())))
        {
            Vec3 to = e.getBoundingBox().getCenter().subtract(from);
            double d = to.length();
            if (d > REACH + 1.6 || to.normalize().dot(dir) < CONE)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 2));
            e.setTicksFrozen(Math.max(e.getTicksFrozen(), e.getTicksRequiredToFreeze() + 80));
            Vec3 at = e.getBoundingBox().getCenter();
            server.sendParticles(ParticleTypes.SNOWFLAKE, at.x, at.y, at.z, 20, 0.3, 0.4, 0.3, 0.08);
            server.sendParticles(SpellFx.spark(SpellElement.ICE, true, 1.2f), at.x, at.y, at.z, 6, 0.3, 0.3, 0.3, 0.1);
        }
        server.sendParticles(SpellFx.shockwave(SpellElement.ICE, false, 2.2f), getX(), getY(), getZ(), 1, 0, 0, 0, 0);
        playSound(SoundEvents.GLASS_BREAK, 1f, 1.4f);
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 0.7f);
        playSound(SoundEvents.POWDER_SNOW_BREAK, 1.2f, 0.8f);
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
