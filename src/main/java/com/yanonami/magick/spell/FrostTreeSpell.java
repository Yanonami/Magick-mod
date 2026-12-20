package com.yanonami.magick.spell;

import com.yanonami.magick.entity.FrostTreeEntity;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Árvore de Gelo (Grau II): uma árvore de cristal brota no ponto mirado, congela em volta e se estilhaça em espinhos. */
public class FrostTreeSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 200;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new FrostTreeEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.ICE, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.5f, 0.7f);
    }
}
