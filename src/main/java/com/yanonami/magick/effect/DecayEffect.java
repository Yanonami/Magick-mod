package com.yanonami.magick.effect;

import net.minecraft.core.particles.DustParticleOptions;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.joml.Vector3f;

/**
 * Decadência: deixa o alvo mais lento e o envolve numa espiral de magia preta enquanto durar.
 * O dano vem da Decomposição (Wither) aplicada junto pelo feitiço.
 */
public class DecayEffect extends MobEffect
{
    /** Velocidade de movimento a menos, somada à Lentidão aplicada pelo feitiço. */
    private static final double EXTRA_SLOWNESS = -0.15;
    private static final DustParticleOptions BLACK_DUST = new DustParticleOptions(new Vector3f(0.05f, 0.02f, 0.07f), 1.3f);
    /** Quantos fios de magia giram em volta do alvo. */
    private static final int STRANDS = 3;

    public DecayEffect()
    {
        super(MobEffectCategory.HARMFUL, 0x1B1020);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "6a2f5c1e-9d3b-4c8e-a1f2-3b4c5d6e7f80",
                EXTRA_SLOWNESS, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier)
    {
        return true;
    }

    /** A cada tick, desenha fios de pó preto girando em espiral em volta do alvo. */
    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (!(entity.level() instanceof ServerLevel level))
            return;
        double radius = entity.getBbWidth() * 0.75 + 0.25;
        double height = entity.getBbHeight();
        float spin = entity.tickCount * 0.35f;
        for (int i = 0; i < STRANDS; i++)
        {
            float angle = spin + i * Mth.TWO_PI / STRANDS;
            double rise = ((entity.tickCount * 0.06 + (double) i / STRANDS) % 1.0) * height;
            level.sendParticles(BLACK_DUST,
                    entity.getX() + Mth.cos(angle) * radius, entity.getY() + rise, entity.getZ() + Mth.sin(angle) * radius,
                    1, 0, 0, 0, 0);
        }
        // Faíscas verde-tóxicas do padrão das magias, a cada 2 ticks.
        if (entity.tickCount % 2 == 0)
            SpellFx.aura(level, SpellElement.DEATH, entity, 2);
        if (entity.tickCount % 4 == 0)
            level.sendParticles(ParticleTypes.SQUID_INK, entity.getX(), entity.getY() + height * 0.5, entity.getZ(),
                    1, radius * 0.6, height * 0.3, radius * 0.6, 0.01);
    }
}
