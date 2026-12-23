package com.yanonami.magick.spell;

import com.yanonami.magick.entity.WaterBoltEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Projétil de Água: dispara uma esfera de água que causa dano, empurra e apaga o fogo. */
public class WaterBoltSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 20;
    }

    @Override
    public int cooldownTicks()
    {
        return 35;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        WaterBoltEntity bolt = new WaterBoltEntity(level, caster, false);
        bolt.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, 1.1f, 0f);
        level.addFreshEntity(bolt);
        SpellFx.castBurst(level, SpellElement.WATER, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BUCKET_EMPTY, SoundSource.PLAYERS, 1f, 1.3f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PLAYER_SPLASH_HIGH_SPEED, SoundSource.PLAYERS, 0.4f, 1.6f);
    }
}
