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
 * Árvore de Gelo: uma árvore de cristal brota no ponto mirado ({@link #GROW} ticks), e a cada
 * {@link #PULSE} ticks solta um pulso de frio que fere, deixa lento e congela quem estiver em
 * {@link #RADIUS} blocos. Em {@link #SHATTER} ela se estilhaça: um anel de espinhos de gelo rompe do
 * chão para fora, ferindo e jogando para cima quem estiver até {@link #SPIKE_RADIUS}.
 */
public class FrostTreeEntity extends Entity
{
    public static final int GROW = 20, PULSE = 15, SHATTER = 120, LIFE = 145;
    public static final float RADIUS = 4.5f, SPIKE_RADIUS = 6.5f;
    private static final float PULSE_DAMAGE = 3f, SHATTER_DAMAGE = 10f;

    private @Nullable UUID ownerId;

    public FrostTreeEntity(EntityType<? extends FrostTreeEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public FrostTreeEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.FROST_TREE.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        setYRot(level.random.nextFloat() * 360f);
    }

    @Override
    protected void defineSynchedData() {}

    private @Nullable Entity owner()
    {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    private boolean canHurt(LivingEntity e, @Nullable Entity owner)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (tickCount < SHATTER)
                for (int i = 0; i < 2; i++)
                {
                    double a = random.nextDouble() * Math.PI * 2, r = random.nextDouble() * RADIUS;
                    level().addParticle(ParticleTypes.SNOWFLAKE, getX() + Math.cos(a) * r, getY() + 0.2 + random.nextDouble() * 4,
                            getZ() + Math.sin(a) * r, 0, -0.02, 0);
                }
            return;
        }
        ServerLevel server = (ServerLevel) level();
        Entity owner = owner();
        if (tickCount > LIFE || owner == null && tickCount > 2)
        {
            discard();
            return;
        }
        if (tickCount == 1)
        {
            playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 2f, 0.6f);
            playSound(SoundEvents.GLASS_PLACE, 1.5f, 0.6f);
        }
        if (tickCount < GROW && tickCount % 4 == 0)
            playSound(SoundEvents.AMETHYST_CLUSTER_PLACE, 1.2f, 0.6f + tickCount * 0.03f);
        if (tickCount >= GROW && tickCount < SHATTER && (tickCount - GROW) % PULSE == 0)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS, 3, RADIUS), e -> canHurt(e, owner)))
            {
                if (e.position().distanceTo(position()) > RADIUS + 0.5)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), PULSE_DAMAGE);
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 3));
                e.setTicksFrozen(Math.min(e.getTicksFrozen() + 60, e.getTicksRequiredToFreeze() + 140));
            }
            server.sendParticles(SpellFx.shockwave(SpellElement.ICE, false, RADIUS), getX(), getY() + 0.15, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY() + 2.5, getZ(), 30, 1.2, 1, 1.2, 0.08);
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 2f, 0.5f);
            playSound(SoundEvents.POWDER_SNOW_STEP, 1.5f, 0.6f);
        }
        if (tickCount == SHATTER)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(SPIKE_RADIUS, 3, SPIKE_RADIUS), e -> canHurt(e, owner)))
            {
                double d = e.position().distanceTo(position());
                if (d > SPIKE_RADIUS + 0.5)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), SHATTER_DAMAGE);
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.5);
                e.push(push.x, 0.75, push.z);
                e.hurtMarked = true;
                e.setTicksFrozen(e.getTicksRequiredToFreeze() + 160);
            }
            server.sendParticles(SpellFx.shockwave(SpellElement.ICE, true, SPIKE_RADIUS + 1), getX(), getY() + 0.15, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY() + 2, getZ(), 120, 2.5, 1.5, 2.5, 0.3);
            server.sendParticles(ParticleTypes.ITEM_SNOWBALL, getX(), getY() + 2, getZ(), 60, 1.5, 1.5, 1.5, 0.3);
            SpellFx.impact(server, SpellElement.ICE, position().add(0, 1.5, 0), 2f);
            playSound(SoundEvents.GLASS_BREAK, 2.5f, 0.5f);
            playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 2.5f, 0.6f);
            playSound(SoundEvents.GENERIC_EXPLODE, 1f, 1.6f);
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
