package com.yanonami.magick.spell;

import com.yanonami.magick.entity.SpellworkEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Uma magia que solta uma {@link SpellworkEntity}. */
public record SpellworkSpell(SpellworkEntity.Kind kind, int manaCost, int cooldownTicks) implements Spell
{
    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        SpellworkEntity.cast(caster, kind);
        SpellFx.castBurst(level, kind.element, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
