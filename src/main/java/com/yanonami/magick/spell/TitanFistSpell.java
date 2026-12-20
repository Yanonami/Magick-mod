package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.TitanFistEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Punho do Titã (Grau II): um braço de pedra rompe do chão dando um gancho para cima e depois esmaga o chão. */
public class TitanFistSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 180;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new TitanFistEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.EARTH, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
