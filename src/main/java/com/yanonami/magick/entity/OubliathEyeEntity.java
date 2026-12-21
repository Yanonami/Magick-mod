package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Olho de Oubliath: o olho do vazio desce do céu sobre o ponto mirado com os anéis girando
 * ({@link #DESCEND}), abre ({@link #OPEN}) e ergue todos os inimigos embaixo dele no ar, girando
 * em volta; em {@link #CRUSH} a pálpebra bate e a gravidade volta multiplicada: todos são
 * esmagados contra o chão.
 */
public class OubliathEyeEntity extends ForbiddenEffectEntity
{
    public static final int DESCEND = 14, OPEN = 20, CRUSH = 56, LIFE = 80;
    public static final float RADIUS = 7f, HEIGHT = 10f, LIFT = 5f;
    private static final float CRUSH_DAMAGE = 20f, PRESS = 1.5f;

    public OubliathEyeEntity(EntityType<? extends OubliathEyeEntity> type, Level level)
    {
        super(type, level);
    }

    public OubliathEyeEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.OUBLIATH_EYE.get(), level);
        setup(owner, at);
    }

    /** Altura do olho sobre o chão: desce do alto, flutua, sobe e some. */
    public static float height(float age)
    {
        if (age < DESCEND)
        {
            float t = age / DESCEND;
            return HEIGHT + 14f * (1 - t) * (1 - t);
        }
        if (age < CRUSH + 6)
            return HEIGHT + (float) Math.sin(age * 0.1f) * 0.3f - (age > CRUSH ? (CRUSH + 6 - age) / 6f * -1.5f : 0);
        float t = Math.min(1f, (age - CRUSH - 6) / (LIFE - CRUSH - 6));
        return HEIGHT + 20f * t * t;
    }

    /** Quanto o olho está aberto (0..1). */
    public static float open(float age)
    {
        if (age < OPEN - 5 || age > CRUSH)
            return 0f;
        if (age < OPEN)
            return (age - OPEN + 5) / 5f;
        if (age > CRUSH - 2)
            return (CRUSH - age) / 2f;
        return 1f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Vec3 c = position();
        if (tickCount == 1)
            playSound(SoundEvents.BEACON_ACTIVATE, 3f, 0.3f);
        if (tickCount == OPEN - 4)
            playSound(SoundEvents.ENDER_EYE_DEATH, 3f, 0.4f);
        if (tickCount >= OPEN && tickCount < CRUSH)
        {
            float t = (tickCount - OPEN) / (float) (CRUSH - OPEN);
            for (LivingEntity e : foes(server, c, RADIUS + 1, 10))
            {
                // Sobe até a altura e gira em volta do centro.
                Vec3 rel = e.position().subtract(c);
                double up = (c.y + LIFT + t * 1.5) - e.getY();
                Vec3 side = new Vec3(-rel.z, 0, rel.x).normalize().scale(0.18);
                Vec3 in = new Vec3(-rel.x, 0, -rel.z).scale(rel.horizontalDistance() > 3 ? 0.04 : 0);
                e.setDeltaMovement(side.x + in.x, Math.max(-0.1, Math.min(0.35, up * 0.15)), side.z + in.z);
                e.hurtMarked = true;
                if (tickCount % 10 == 0)
                {
                    // A pressão do olhar: esmaga aos poucos enquanto flutuam.
                    e.invulnerableTime = 0;
                    e.hurt(damageSources().indirectMagic(this, owner(server)), PRESS);
                }
                e.fallDistance = 0;
                if (tickCount % 4 == 0)
                    server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 1.2f), e.getX(), e.getY(), e.getZ(), 3, 0.3, 0.3, 0.3, 0.02);
            }
            if (tickCount % 3 == 0)
                server.sendParticles(ParticleTypes.REVERSE_PORTAL, c.x, c.y + 0.5, c.z, 20, RADIUS * 0.5, 0.2, RADIUS * 0.5, 0.05);
            if (tickCount % 16 == 0)
                playSound(SoundEvents.BEACON_AMBIENT, 2.5f, 0.5f);
        }
        if (tickCount == CRUSH)
        {
            for (LivingEntity e : foes(server, c, RADIUS + 3, 12))
            {
                e.setDeltaMovement(0, -3.5, 0);
                e.hurtMarked = true;
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner(server)), CRUSH_DAMAGE);
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 3));
                e.fallDistance = 0;
            }
            playSound(SoundEvents.WARDEN_SONIC_BOOM, 3f, 0.4f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2.5f, 0.4f);
        }
        if (tickCount == CRUSH + 4)
        {
            server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, RADIUS + 3), c.x, c.y + 0.1, c.z, 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.EXPLOSION, c.x, c.y + 0.5, c.z, 8, RADIUS * 0.4, 0.2, RADIUS * 0.4, 0);
            SpellFx.impact(server, SpellElement.GRAVITY, c.add(0, 0.5, 0), 2f);
        }
    }
}
