package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.StormEyeEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Olho da Tempestade (Grau III): nuvem de tempestade sobre o ponto mirado, raios nos inimigos e uma coluna de raio no fim. */
public class StormEyeSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 82;
    }

    @Override
    public int cooldownTicks()
    {
        return 420;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new StormEyeEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.LIGHTNING, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
