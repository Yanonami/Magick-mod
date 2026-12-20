package com.yanonami.magick.spell;

import com.yanonami.magick.entity.CrimsonLashEntity;
import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.ScarletGardenEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

/** Jardim Escarlate (Grau III): flor de sangue com dez tentáculos enormes que golpeiam em volta e empalam o centro. */
public class ScarletGardenSpell implements Spell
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
        level.addFreshEntity(new ScarletGardenEntity(level, caster, PhoenixEntity.aim(caster)));
        Vec3 hand = SpellFx.handPosition(caster);
        level.sendParticles(CrimsonLashEntity.BLOOD, hand.x, hand.y, hand.z, 20, 0.2, 0.2, 0.2, 0.08);
    }
}
