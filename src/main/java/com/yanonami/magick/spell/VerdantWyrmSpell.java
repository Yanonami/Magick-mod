package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.VerdantWyrmEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Serpe Verdejante (Grau III): um dragão de madeira e vinhas rompe do chão, enraíza os inimigos e despenca sobre eles. */
public class VerdantWyrmSpell implements Spell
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
        level.addFreshEntity(new VerdantWyrmEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.NATURE, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
