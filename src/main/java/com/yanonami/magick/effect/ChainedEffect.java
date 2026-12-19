package com.yanonami.magick.effect;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Acorrentado (Correntes de Luz): não anda, não pula, não voa e não consegue ferir ninguém. */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public class ChainedEffect extends MobEffect
{
    public ChainedEffect()
    {
        super(MobEffectCategory.HARMFUL, 0xFFC63A);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, "8b3f2a61-4c7d-4e19-a5b0-9d6e1f2c3a47", -1.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addAttributeModifier(Attributes.FLYING_SPEED, "3e9d7c12-5a4b-4f80-b6e2-1c8a0d9f7b53", -1.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier)
    {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier)
    {
        Vec3 v = entity.getDeltaMovement();
        entity.setDeltaMovement(0, Math.min(0, v.y) * (entity.onGround() ? 1 : 0), 0);
        if (entity instanceof Mob mob)
            mob.getNavigation().stop();
    }

    @SubscribeEvent
    public static void onJump(LivingEvent.LivingJumpEvent event)
    {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModEffects.CHAINED.get()))
            entity.setDeltaMovement(0, 0, 0);
    }

    /** Quem está acorrentado não fere ninguém (nem com flechas, que saem dele). */
    @SubscribeEvent
    public static void onAttack(LivingAttackEvent event)
    {
        if (event.getSource().getEntity() instanceof LivingEntity attacker && attacker.hasEffect(ModEffects.CHAINED.get()))
            event.setCanceled(true);
    }
}
