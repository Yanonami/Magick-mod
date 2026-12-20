package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.RisingSunEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Sol Nascente (Grau III): um pequeno sol nasce sobre o ponto mirado, queima e puxa os inimigos e explode numa coluna de luz. */
public class RisingSunSpell implements Spell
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
        level.addFreshEntity(new RisingSunEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
