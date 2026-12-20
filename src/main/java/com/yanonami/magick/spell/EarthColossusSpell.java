package com.yanonami.magick.spell;

import com.yanonami.magick.entity.EarthColossusEntity;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Despertar do Colosso (Grau III): um colosso de pedra e lava emerge do chão e esmaga o ponto mirado três vezes. */
public class EarthColossusSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 85;
    }

    @Override
    public int cooldownTicks()
    {
        return 440;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new EarthColossusEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.EARTH, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
