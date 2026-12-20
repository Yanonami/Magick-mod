package com.yanonami.magick.spell;

import com.yanonami.magick.entity.ThornWhipEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Chicote de Espinhos (Grau I): uma vinha espinhenta estala à frente, fere, envenena e puxa os inimigos. */
public class ThornWhipSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 28;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new ThornWhipEntity(level, caster));
        SpellFx.castBurst(level, SpellElement.NATURE, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.CAVE_VINES_PLACE, SoundSource.PLAYERS, 1.2f, 0.8f);
    }
}
