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
 * Lâmina do Julgamento: uma espada gigante de luz surge no alto sobre o ponto mirado
 * (até {@link #APPEAR}), cai ({@link #FALL}) e se crava no chão em {@link #IMPACT}: dano em área, com
 * mortos-vivos sofrendo 50% a mais. Fica cravada soltando pulsos sagrados até {@link #STAY} e então se
 * desfaz subindo.
 */
public class JudgmentBladeEntity extends Entity
{
    public static final int APPEAR = 12, IMPACT = 18, STAY = 78, LIFE = 92, PULSE = 15;
    public static final float HEIGHT = 12f, RADIUS = 4.5f;
    private static final float DAMAGE = 14f, PULSE_DAMAGE = 3f;

    private @Nullable UUID ownerId;

    public JudgmentBladeEntity(EntityType<? extends JudgmentBladeEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public JudgmentBladeEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.JUDGMENT_BLADE.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        setYRot(owner.getYRot());
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData() {}

    /** Altura da ponta da espada acima do chão no tempo dado (negativa: cravada). */
    public static float tipHeight(float age)
    {
        if (age < APPEAR)
            return HEIGHT;
        if (age < IMPACT)
        {
            float t = (age - APPEAR) / (IMPACT - APPEAR);
            return HEIGHT * (1 - t * t) - 1.2f * t * t;
        }
        if (age < STAY)
            return -1.2f;
        return -1.2f + (age - STAY) * 0.6f;
    }

    private void hit(ServerLevel server, float damage, float radius, boolean big)
    {
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(radius, 3, radius),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative())))
        {
            double d = e.position().distanceTo(position());
            if (d > radius + 0.5)
                continue;
            float dmg = damage * (float) (1 - 0.35 * d / radius) * (e.isInvertedHealAndHarm() ? 1.5f : 1f);
            e.hurt(damageSources().indirectMagic(this, owner), dmg);
            e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
            if (big)
            {
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.8);
                e.push(push.x, 0.45, push.z);
                e.hurtMarked = true;
            }
        }
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (tickCount > IMPACT && tickCount < STAY && random.nextInt(2) == 0)
            {
                double a = random.nextDouble() * Math.PI * 2, r = random.nextDouble() * RADIUS;
                level().addParticle(ParticleTypes.END_ROD, getX() + Math.cos(a) * r, getY() + 0.1, getZ() + Math.sin(a) * r, 0, 0.06, 0);
            }
            return;
        }
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        if (tickCount == 1)
        {
            playSound(SoundEvents.BEACON_ACTIVATE, 2f, 1.4f);
            playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 2f, 1.2f);
        }
        if (tickCount == APPEAR)
            playSound(SoundEvents.TRIDENT_RIPTIDE_3, 2f, 1.2f);
        if (tickCount == IMPACT)
        {
            hit(server, DAMAGE, RADIUS, true);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, RADIUS + 2), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, RADIUS), getX(), getY() + 1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 0.5, getZ(), 80, 1.5, 0.5, 1.5, 0.3);
            server.sendParticles(ParticleTypes.FLASH, getX(), getY() + 1, getZ(), 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.LIGHT, position().add(0, 0.5, 0), 2f);
            playSound(SoundEvents.GENERIC_EXPLODE, 1.5f, 1.4f);
            playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.6f);
            playSound(SoundEvents.BELL_BLOCK, 2f, 0.8f);
        }
        if (tickCount > IMPACT && tickCount < STAY && (tickCount - IMPACT) % PULSE == 0)
        {
            hit(server, PULSE_DAMAGE, RADIUS, false);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, RADIUS), getX(), getY() + 0.15, getZ(), 1, 0, 0, 0, 0);
            playSound(SoundEvents.BELL_RESONATE, 1f, 1.6f);
        }
        if (tickCount == STAY)
            playSound(SoundEvents.BEACON_DEACTIVATE, 2f, 1.3f);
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
