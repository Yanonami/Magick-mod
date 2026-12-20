package com.yanonami.magick.spell;

import com.yanonami.magick.entity.JudgmentBladeEntity;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Lâmina do Julgamento (Grau II): uma espada gigante de luz cai no ponto mirado e fica cravada, soltando pulsos sagrados. */
public class JudgmentBladeSpell implements Spell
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
        level.addFreshEntity(new JudgmentBladeEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
