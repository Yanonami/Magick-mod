package com.yanonami.magick.spell;

import com.yanonami.magick.entity.GaleBladeEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/** Ventania Cortante (Grau I): três lâminas de vento em leque que atravessam os inimigos e os empurram. */
public class GaleBladeSpell implements Spell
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
        Vec3 hand = SpellFx.handPosition(caster);
        for (int i = -1; i <= 1; i++)
        {
            Vec3 dir = Vec3.directionFromRotation(caster.getXRot(), caster.getYRot() + i * 14f);
            level.addFreshEntity(new GaleBladeEntity(level, caster, hand.add(dir.scale(0.6)), dir, i * -22f));
        }
        SpellFx.castBurst(level, SpellElement.AIR, hand, caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1f, 0.8f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PHANTOM_FLAP, SoundSource.PLAYERS, 1f, 1.4f);
    }
}
