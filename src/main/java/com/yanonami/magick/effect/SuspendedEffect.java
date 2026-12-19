package com.yanonami.magick.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Suspenso: preso pelo raio de Gravidade. O alvo não anda nem pula por conta própria; quem o move
 * é o feitiço. O pulo é anulado em {@link RootedEffect#onJump}.
 */
public class SuspendedEffect extends MobEffect
{
    public SuspendedEffect()
    {
        super(MobEffectCategory.HARMFUL, 0xB06CE6);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "4f0b6a2d-3c71-4e95-8a2b-91d7c5e3f622",
                -1.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }
}
