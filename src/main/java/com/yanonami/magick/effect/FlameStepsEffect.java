package com.yanonami.magick.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Passos de Fogo: os pés pegam fogo e o jogador corre muito rápido (2,4 vezes a velocidade normal).
 * As chamas e as marcas queimadas no chão são desenhadas no cliente (FlameStepsClient).
 */
public class FlameStepsEffect extends MobEffect
{
    public FlameStepsEffect()
    {
        super(MobEffectCategory.BENEFICIAL, 0xFF7A1A);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "8e3b1d47-52a9-4c0f-b6e2-9a7d4c1f3e58",
                1.4, AttributeModifier.Operation.MULTIPLY_BASE);
    }
}
