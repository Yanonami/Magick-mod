package com.yanonami.magick.spell;

import com.yanonami.magick.entity.WingFlareEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Revoada de Penas (Grau I): asas douradas se abrem nas suas costas e disparam penas de luz que perseguem os inimigos. */
public class FeatherVolleySpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 40;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new WingFlareEntity(level, caster));
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
