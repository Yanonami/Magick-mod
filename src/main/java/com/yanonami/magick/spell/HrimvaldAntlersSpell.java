package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Chifres de Hrimvald (proibida, Gelo): a geada prende os inimigos em blocos de gelo, o crânio gigante sobe do chão e ruge, e um chifre de gelo rompe debaixo de cada preso. O preço: o frio entra em quem lança (dano e congelamento). */
public class HrimvaldAntlersSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.WINTERSOUL;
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
        level.addFreshEntity(new com.yanonami.magick.entity.HrimvaldAntlersEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.ICE, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 1));
        caster.setTicksFrozen(caster.getTicksRequiredToFreeze() + 100);
        level.playSound(null, caster.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.5f, 0.5f);
    }
}
