package com.yanonami.magick.effect;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Enraizado: o alvo não consegue andar nem pular (usado pela árvore do feitiço Flora). */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public class RootedEffect extends MobEffect
{
    public RootedEffect()
    {
        super(MobEffectCategory.HARMFUL, 0x5A7A2E);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "1c7d3e52-8b4a-4f6e-9d21-7e5a3c9b0f14",
                -1.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier)
    {
        return duration % 2 == 0;
    }

    /** Aura padrão das magias (faíscas verdes e douradas subindo em espiral). */
    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (entity.level() instanceof ServerLevel)
            SpellFx.aura(entity.level(), SpellElement.NATURE, entity, 2);
    }

    /** Anula o pulo de quem está enraizado ou suspenso (roda no cliente do jogador e no servidor). */
    @SubscribeEvent
    public static void onJump(LivingEvent.LivingJumpEvent event)
    {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModEffects.ROOTED.get()) || entity.hasEffect(ModEffects.SUSPENDED.get()))
        {
            Vec3 motion = entity.getDeltaMovement();
            entity.setDeltaMovement(motion.x, Math.min(0, motion.y), motion.z);
        }
    }
}
