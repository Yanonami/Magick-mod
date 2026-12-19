package com.yanonami.magick.spell;

import com.yanonami.magick.entity.DecayBoltEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Decadência: lança um projétil de tinta preta que deixa o alvo com Lentidão e Decomposição. */
public class DecaySpell implements Spell
{
    private static final float SPEED = 1.6f;

    @Override
    public int manaCost()
    {
        return 40;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        DecayBoltEntity bolt = new DecayBoltEntity(level, caster);
        bolt.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, SPEED, 0f);
        level.addFreshEntity(bolt);
        SpellFx.castBurst(level, SpellElement.DEATH, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.8f, 0.7f);
    }
}
