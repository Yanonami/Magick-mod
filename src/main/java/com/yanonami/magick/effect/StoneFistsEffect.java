package com.yanonami.magick.effect;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Punhos de Pedra: as mãos ficam envoltas em rocha. Socos de mão vazia batem muito mais forte,
 * empurram mais e estouram lascas de pedra.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public class StoneFistsEffect extends MobEffect
{
    /** Dano a mais em cada soco de mão vazia. */
    public static final float BONUS_DAMAGE = 6f;

    public StoneFistsEffect()
    {
        super(MobEffectCategory.BENEFICIAL, 0x8A6A45);
        addAttributeModifier(Attributes.ATTACK_KNOCKBACK, "4b1f6a2e-3c8d-4e71-a5b9-0d2c7e8f1a63", 1.0, AttributeModifier.Operation.ADDITION);
    }

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event)
    {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof LivingEntity attacker) || source.getDirectEntity() != attacker)
            return;
        if (!attacker.hasEffect(ModEffects.STONE_FISTS.get()) || !attacker.getMainHandItem().isEmpty())
            return;
        event.setAmount(event.getAmount() + BONUS_DAMAGE);
        LivingEntity target = event.getEntity();
        if (target.level() instanceof ServerLevel server)
        {
            Vec3 at = target.getBoundingBox().getCenter();
            server.sendParticles(EarthFx.dust(Blocks.STONE.defaultBlockState()), at.x, at.y, at.z, 18, 0.25, 0.3, 0.25, 0.15);
            SpellFx.emit(server, SpellFx.shockwave(SpellElement.EARTH, false, 1.2f), at.x, at.y, at.z, 0, 0, 0);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.STONE_BREAK, SoundSource.PLAYERS, 1f, 0.7f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.PLAYER_ATTACK_KNOCKBACK, SoundSource.PLAYERS, 1f, 0.8f);
        }
    }
}
