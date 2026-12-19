package com.yanonami.magick.effect;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;

/**
 * Eletrocutado: o corpo trava com a eletricidade. Anda bem mais devagar, ataca mais devagar,
 * solta faíscas e, a cada segundo, leva um choque (dano pequeno e um tranco).
 */
public class ElectrocutedEffect extends MobEffect
{
    public ElectrocutedEffect()
    {
        super(MobEffectCategory.HARMFUL, 0xFFE14A);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "2f9c4e71-6a3b-4d8e-b1f5-7c0e9a2d4b36", -0.5, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.ATTACK_SPEED, "5d7a1c93-8e2f-4b6a-a9c4-3f1e7b0d2c58", -0.3, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier)
    {
        return duration % 5 == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (!(entity.level() instanceof ServerLevel level))
            return;
        Vec3 center = entity.getBoundingBox().getCenter();
        double r = entity.getBbWidth() * 0.8 + 0.3;
        Vec3 to = center.add((level.random.nextDouble() - 0.5) * 2 * r, (level.random.nextDouble() - 0.5) * entity.getBbHeight(),
                (level.random.nextDouble() - 0.5) * 2 * r);
        SpellFx.crackle(level, SpellElement.LIGHTNING, center, to, level.random);
        if (entity.tickCount % 20 == 0)
        {
            entity.hurt(entity.damageSources().magic(), 1f + amplifier);
            // Tranco do choque.
            entity.setDeltaMovement(entity.getDeltaMovement().add((level.random.nextDouble() - 0.5) * 0.2, 0.08,
                    (level.random.nextDouble() - 0.5) * 0.2));
            entity.hurtMarked = true;
        }
    }
}
