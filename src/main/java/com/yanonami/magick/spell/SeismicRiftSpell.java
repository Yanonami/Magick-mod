package com.yanonami.magick.spell;

import com.yanonami.magick.entity.SeismicRiftEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Fenda Sísmica (Grau I): uma rachadura corre pelo chão à frente, rompendo lascas de pedra e jogando os inimigos para cima. */
public class SeismicRiftSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 28;
    }

    @Override
    public int cooldownTicks()
    {
        return 35;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new SeismicRiftEntity(level, caster));
        SpellFx.impact(level, SpellElement.EARTH, caster.position().add(caster.getLookAngle().multiply(1, 0, 1).normalize()), 0.8f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.6f, 1.4f);
    }
}
