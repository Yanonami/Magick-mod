package com.yanonami.magick.spell;

import com.yanonami.magick.entity.TideSpearEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Lança de Maré (Grau I): atira uma lança de água que fere, empurra forte e deixa o alvo lento. */
public class TideSpearSpell implements Spell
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
        TideSpearEntity spear = new TideSpearEntity(level, caster, 1f);
        spear.setPos(caster.getX(), caster.getEyeY() - 0.2, caster.getZ());
        spear.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, 2.4f, 0f);
        level.addFreshEntity(spear);
        SpellFx.castBurst(level, SpellElement.WATER, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1f, 0.9f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BUCKET_EMPTY, SoundSource.PLAYERS, 0.6f, 1.4f);
    }
}
