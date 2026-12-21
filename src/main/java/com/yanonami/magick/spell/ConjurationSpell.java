package com.yanonami.magick.spell;

import com.yanonami.magick.entity.ConjurationEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Uma magia que solta uma {@link ConjurationEntity}. */
public record ConjurationSpell(ConjurationEntity.Kind kind, int manaCost, int cooldownTicks) implements Spell
{
    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        ConjurationEntity.conjure(caster, kind);
        SpellFx.castBurst(level, kind.element, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
