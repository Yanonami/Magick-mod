package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Caçada de Zhaerak (proibida, Raio): o cão da tempestade salta de quem lança e caça até seis inimigos em sequência, mordendo cada um com um trovão. O preço: o raio passa também por quem lança (dano, eletrocutado e fraqueza). */
public class ZhaerakHuntSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.THUNDERBLOOD;
    }

    @Override
    public int manaCost()
    {
        return 70;
    }

    @Override
    public int cooldownTicks()
    {
        return 900;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new com.yanonami.magick.entity.ZhaerakHoundEntity(level, caster));
        SpellFx.castBurst(level, SpellElement.LIGHTNING, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.addEffect(new MobEffectInstance(com.yanonami.magick.registry.ModEffects.ELECTROCUTED.get(), 100, 0));
        caster.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 0));
        level.playSound(null, caster.blockPosition(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.PLAYERS, 1.5f, 0.6f);
    }
}
