package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * Olhar de Gorrumak: um olho de pedra gigante rompe o chão ({@link #RISE}), abre as pálpebras
 * ({@link #OPEN}) e todo inimigo que ele vê vira pedra: fica parado, sem forças, e trinca aos poucos;
 * em {@link #CLOSE} o olho fecha com um estrondo que estilhaça os petrificados, e afunda.
 */
public class GorrumakEyeEntity extends ForbiddenEffectEntity
{
    public static final int RISE = 14, OPEN = 22, CLOSE = 70, LIFE = 90;
    public static final float RADIUS = 9f;
    private static final float CRACK = 1.5f, SHATTER = 14f;

    public GorrumakEyeEntity(EntityType<? extends GorrumakEyeEntity> type, Level level)
    {
        super(type, level);
    }

    public GorrumakEyeEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.GORRUMAK_EYE.get(), level);
        setup(owner, at);
    }

    /** Altura do olho em relação ao chão (sobe, fica, afunda). */
    public static float rise(float age)
    {
        if (age < RISE)
        {
            float t = age / RISE;
            return -6f + 6f * (1 - (1 - t) * (1 - t));
        }
        if (age < CLOSE + 6)
            return 0f;
        float t = Math.min(1f, (age - CLOSE - 6) / (LIFE - CLOSE - 8));
        return -6f * t * t;
    }

    /** Quanto as pálpebras estão abertas (0..1). */
    public static float open(float age)
    {
        if (age < OPEN - 6 || age > CLOSE)
            return 0f;
        if (age < OPEN)
            return (age - OPEN + 6) / 6f;
        if (age > CLOSE - 3)
            return (CLOSE - age) / 3f;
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
        var stone = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.STONE.defaultBlockState());
        if (tickCount < RISE)
        {
            server.sendParticles(stone, c.x, c.y + 0.2, c.z, 12, 2, 0.1, 2, 0.1);
            if (tickCount % 3 == 0)
                playSound(SoundEvents.ROOTED_DIRT_BREAK, 2f, 0.4f);
        }
        if (tickCount == RISE)
            playSound(SoundEvents.ANCIENT_DEBRIS_BREAK, 2.5f, 0.4f);
        if (tickCount == OPEN - 6)
            playSound(SoundEvents.WARDEN_SNIFF, 3f, 0.5f);
        if (tickCount >= OPEN && tickCount < CLOSE)
        {
            // Petrifica: parados, sem forças, trincando.
            for (LivingEntity e : foes(server, c, RADIUS))
            {
                e.setDeltaMovement(0, Math.min(0, e.getDeltaMovement().y), 0);
                e.hurtMarked = true;
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 9, false, false));
                e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 10, 2, false, false));
                if (tickCount % 10 == 0)
                {
                    e.invulnerableTime = 0;
                    e.hurt(damageSources().indirectMagic(this, owner(server)), CRACK);
                    server.sendParticles(stone, e.getX(), e.getY() + e.getBbHeight() * 0.5, e.getZ(), 10, 0.3, 0.5, 0.3, 0.05);
                }
            }
            if (tickCount % 8 == 0)
                server.sendParticles(SpellFx.mote(SpellElement.EARTH, 1.2f), c.x, c.y + 2.5, c.z, 6, 1.5, 1.5, 1.5, 0.02);
            if (tickCount % 20 == 0)
                playSound(SoundEvents.WARDEN_HEARTBEAT, 2f, 0.5f);
        }
        if (tickCount == CLOSE)
        {
            for (LivingEntity e : foes(server, c, RADIUS))
            {
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner(server)), SHATTER);
                Vec3 push = e.position().subtract(c).multiply(1, 0, 1).normalize().scale(0.8);
                e.setDeltaMovement(push.x, 0.45, push.z);
                e.hurtMarked = true;
                server.sendParticles(stone, e.getX(), e.getY() + 1, e.getZ(), 30, 0.4, 0.6, 0.4, 0.2);
            }
            playSound(SoundEvents.GENERIC_EXPLODE, 2.5f, 0.5f);
            playSound(SoundEvents.STONE_BREAK, 3f, 0.4f);
            server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, true, RADIUS + 2), c.x, c.y + 0.1, c.z, 1, 0, 0, 0, 0);
            server.sendParticles(stone, c.x, c.y + 0.5, c.z, 120, 3, 0.5, 3, 0.3);
            SpellFx.impact(server, SpellElement.EARTH, c.add(0, 1, 0), 2f);
        }
    }
}
