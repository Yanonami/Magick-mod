package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.SkyVortexEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Vórtice Celeste (Grau III): funil de vento que puxa os inimigos, prende-os em órbita cortando-os e explode. */
public class SkyVortexSpell implements Spell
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
        level.addFreshEntity(new SkyVortexEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.AIR, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
