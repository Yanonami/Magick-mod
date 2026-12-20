package com.yanonami.magick.spell;

import com.yanonami.magick.entity.GlacialClawEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Garra Glacial (Grau I): três lâminas de cristal rasgam o ar à frente, ferindo e congelando num cone. */
public class GlacialClawSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new GlacialClawEntity(level, caster));
        SpellFx.castBurst(level, SpellElement.ICE, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.PLAYERS, 1f, 1.2f);
    }
}
