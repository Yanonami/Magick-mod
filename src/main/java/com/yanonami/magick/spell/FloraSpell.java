package com.yanonami.magick.spell;

import com.yanonami.magick.entity.FloraSeedEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Flora: dispara uma semente que faz nascer uma árvore em volta do alvo, prendendo e envenenando. */
public class FloraSpell implements Spell
{
    private static final float SPEED = 1.3f;

    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 80;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        FloraSeedEntity seed = new FloraSeedEntity(level, caster);
        seed.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, SPEED, 0f);
        level.addFreshEntity(seed);
        SpellFx.castBurst(level, SpellElement.NATURE, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.AZALEA_LEAVES_BREAK, SoundSource.PLAYERS, 1f, 1.2f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.5f, 1.4f);
    }
}
