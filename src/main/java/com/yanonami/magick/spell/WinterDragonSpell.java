package com.yanonami.magick.spell;

import com.yanonami.magick.entity.WinterDragonEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Dragão do Inverno (Grau III): a cabeça de um dragão de gelo surge acima de você, sopra uma nevasca e morde. */
public class WinterDragonSpell implements Spell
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
        level.addFreshEntity(new WinterDragonEntity(level, caster));
        SpellFx.castBurst(level, SpellElement.ICE, SpellFx.handPosition(caster), caster.getLookAngle());
    }
}
