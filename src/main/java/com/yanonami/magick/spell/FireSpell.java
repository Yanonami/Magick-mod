package com.yanonami.magick.spell;

import com.yanonami.magick.entity.FireboltEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Fogo: lança um núcleo de fogo que estoura em velas; elas derretem e explodem em chamas. */
public class FireSpell implements Spell
{
    private static final float SPEED = 1.2f;

    @Override
    public int manaCost()
    {
        return 45;
    }

    @Override
    public int cooldownTicks()
    {
        return 50;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        FireboltEntity bolt = new FireboltEntity(level, caster);
        bolt.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, SPEED, 0f);
        level.addFreshEntity(bolt);
        SpellFx.castBurst(level, SpellElement.FIRE, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 0.8f, 1.2f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.CANDLE_AMBIENT, SoundSource.PLAYERS, 1f, 1f);
    }
}
