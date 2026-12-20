package com.yanonami.magick.spell;

import com.yanonami.magick.entity.TideSerpentEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/** Serpente das Marés (Grau II): uma serpente d'água voa caçando e mordendo vários inimigos seguidos. */
public class TideSerpentSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 160;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 hand = SpellFx.handPosition(caster);
        level.addFreshEntity(new TideSerpentEntity(level, caster, hand, caster.getLookAngle()));
        SpellFx.castBurst(level, SpellElement.WATER, hand, caster.getLookAngle());
        level.playSound(null, hand.x, hand.y, hand.z, SoundEvents.PLAYER_SPLASH_HIGH_SPEED, SoundSource.PLAYERS, 1.2f, 0.8f);
        level.playSound(null, hand.x, hand.y, hand.z, SoundEvents.ELDER_GUARDIAN_AMBIENT, SoundSource.PLAYERS, 0.6f, 1.6f);
    }
}
