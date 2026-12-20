package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.SoulSingularityEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Singularidade das Almas (Grau III): buraco negro que puxa e esmaga os inimigos e implode contra o chão. */
public class SoulSingularitySpell implements Spell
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
        level.addFreshEntity(new SoulSingularityEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.GRAVITY, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
