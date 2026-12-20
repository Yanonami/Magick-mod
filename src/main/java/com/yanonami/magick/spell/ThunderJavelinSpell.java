package com.yanonami.magick.spell;

import com.yanonami.magick.entity.ThunderJavelinEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Lança do Trovão (Grau II): lança de relâmpago que crava no chão, vira para-raios e chama um raio do céu. */
public class ThunderJavelinSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 52;
    }

    @Override
    public int cooldownTicks()
    {
        return 220;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        var hand = SpellFx.handPosition(caster);
        level.addFreshEntity(new ThunderJavelinEntity(level, caster, hand, caster.getLookAngle()));
        SpellFx.castBurst(level, SpellElement.LIGHTNING, hand, caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.2f, 0.8f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.PLAYERS, 0.5f, 1.8f);
    }
}
