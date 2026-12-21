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
 * Bocarra de Nhalgor: o chão vira a garganta do demônio. Um redemoinho de água negra abre
 * ({@link #OPEN}) e suga os inimigos girando; a isca sobe do centro e explode num clarão que cega;
 * a cabeça do demônio rompe a água de boca escancarada para o alto
 * ({@link #FLASH}); um anel de presas de osso rompe em volta ({@link #FANGS}) e fecha sobre o centro
 * em {@link #SNAP} (dano, afogamento, lentidão); no fim o redemoinho cospe um gêiser ({@link #GEYSER}).
 */
public class NhalgorMawEntity extends ForbiddenEffectEntity
{
    public static final int OPEN = 10, LURE = 12, FLASH = 30, FANGS = 32, SNAP = 44, GEYSER = 60, LIFE = 74;
    public static final float RADIUS = 5.5f, PULL_RADIUS = 10f;
    private static final float DAMAGE = 22f, CHURN = 1.5f;

    public NhalgorMawEntity(EntityType<? extends NhalgorMawEntity> type, Level level)
    {
        super(type, level);
    }

    public NhalgorMawEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.NHALGOR_MAW.get(), level);
        setup(owner, at);
    }

    /** Altura da cabeça em relação ao chão: escondida, rompe a água até o alto (de boca aberta), morde e afunda. */
    public static float headRise(float age)
    {
        if (age < FANGS)
            return -7f;
        if (age < SNAP - 2)
        {
            float t = (age - FANGS) / (SNAP - 2 - FANGS);
            return -7f + 8.5f * (1 - (1 - t) * (1 - t) * (1 - t));
        }
        if (age < SNAP + 8)
            return 1.5f - (age < SNAP + 2 ? (age - SNAP + 2) / 4f * 0.8f : 0.8f);
        float t = Math.min(1f, (age - SNAP - 8) / (GEYSER - SNAP - 8));
        return 0.7f - 7.7f * t * t;
    }

    /** Tamanho do redemoinho (0..1): abre, fica, fecha no fim. */
    public static float vortex(float age)
    {
        return Math.min(1f, age / OPEN) * (1f - Math.max(0f, Math.min(1f, (age - GEYSER) / (LIFE - GEYSER - 2))));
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
        float v = vortex(tickCount);
        if (tickCount % 2 == 0 && v > 0.1f)
        {
            for (int i = 0; i < 6; i++)
            {
                double a = random.nextDouble() * Math.PI * 2, r = RADIUS * v * random.nextDouble();
                server.sendParticles(ParticleTypes.BUBBLE_POP, c.x + Math.cos(a) * r, c.y + 0.3, c.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
            }
            server.sendParticles(ParticleTypes.SPLASH, c.x, c.y + 0.3, c.z, 10, RADIUS * v * 0.6, 0.05, RADIUS * v * 0.6, 0.1);
        }
        if (tickCount == 1)
        {
            playSound(SoundEvents.ELDER_GUARDIAN_AMBIENT, 2.5f, 0.5f);
            playSound(SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_INSIDE, 3f, 0.6f);
        }
        if (tickCount % 12 == 0 && tickCount < GEYSER)
            playSound(SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, 2.5f, 0.5f);
        // O redemoinho suga girando (mais forte perto do centro), até as presas fecharem.
        if (tickCount >= 4 && tickCount < SNAP + 10)
            for (LivingEntity e : foes(server, c, PULL_RADIUS, 6))
            {
                Vec3 to = c.subtract(e.position()).multiply(1, 0, 1);
                double d = to.length();
                if (d < 0.3)
                    continue;
                Vec3 in = to.normalize(), side = new Vec3(-in.z, 0, in.x);
                double strength = tickCount < SNAP ? 1 : 0.4;
                Vec3 push = in.scale(0.12 * strength).add(side.scale(0.2 * strength * Math.min(1, d / 3)));
                e.setDeltaMovement(e.getDeltaMovement().multiply(0.4, 1, 0.4).add(push));
                e.hurtMarked = true;
                if (tickCount >= FLASH && tickCount < SNAP && tickCount % 8 == 0)
                {
                    // Afogando no redemoinho.
                    e.invulnerableTime = 0;
                    e.hurt(damageSources().indirectMagic(this, owner(server)), CHURN);
                    e.setAirSupply(Math.max(0, e.getAirSupply() - 60));
                }
            }
        if (tickCount == LURE)
            playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 2f, 1.4f);
        if (tickCount == FLASH)
        {
            for (LivingEntity e : foes(server, c, PULL_RADIUS + 4))
            {
                e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0));
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0));
            }
            playSound(SoundEvents.BEACON_ACTIVATE, 2f, 1.8f);
            server.sendParticles(SpellFx.mote(SpellElement.WATER, 1.6f), c.x, c.y + 5, c.z, 60, 1.5, 1.5, 1.5, 0.2);
        }
        if (tickCount == FANGS)
        {
            playSound(SoundEvents.GENERIC_SPLASH, 3f, 0.4f);
            server.sendParticles(ParticleTypes.SPLASH, c.x, c.y + 0.5, c.z, 160, 1.5, 0.6, 1.5, 0.5);
            server.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, c.x, c.y, c.z, 50, 1, 0.3, 1, 0.4);
            playSound(SoundEvents.EVOKER_FANGS_ATTACK, 3f, 0.4f);
            playSound(SoundEvents.ELDER_GUARDIAN_CURSE, 1.5f, 0.6f);
        }
        if (tickCount == SNAP)
        {
            for (LivingEntity e : foes(server, c, PULL_RADIUS, 6))
            {
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner(server)), DAMAGE);
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 2));
                e.setAirSupply(Math.min(e.getAirSupply(), 0));
                e.setDeltaMovement(e.getDeltaMovement().multiply(0, 0, 0).add(0, -0.5, 0));
                e.hurtMarked = true;
            }
            playSound(SoundEvents.ANVIL_LAND, 2f, 0.3f);
            playSound(SoundEvents.ZOMBIE_ATTACK_IRON_DOOR, 2f, 0.4f);
            server.sendParticles(SpellFx.shockwave(SpellElement.WATER, true, RADIUS + 3), c.x, c.y + 0.1, c.z, 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.WATER, c.add(0, 1, 0), 2f);
        }
        if (tickCount == GEYSER)
        {
            for (LivingEntity e : foes(server, c, RADIUS))
            {
                e.setDeltaMovement(e.getDeltaMovement().x, 1.1, e.getDeltaMovement().z);
                e.hurtMarked = true;
            }
            playSound(SoundEvents.GENERIC_SPLASH, 3f, 0.5f);
            server.sendParticles(ParticleTypes.SPLASH, c.x, c.y + 1, c.z, 250, 1.2, 3, 1.2, 0.5);
            server.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, c.x, c.y, c.z, 80, 0.8, 0.5, 0.8, 0.6);
        }
    }
}
