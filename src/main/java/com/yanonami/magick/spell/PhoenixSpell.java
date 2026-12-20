package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Fênix Descendente (Grau III): uma fênix sobe, paira, grita e mergulha no ponto mirado numa explosão de fogo. */
public class PhoenixSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 80;
    }

    @Override
    public int cooldownTicks()
    {
        return 400;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new PhoenixEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.FIRE, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1.2f, 0.6f);
    }
}
