package com.yanonami.magick.spell;

import com.yanonami.magick.entity.EmberTigerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/** Tigre de Brasas (Grau II): um tigre de fogo sai rugindo, corre até o inimigo e dá o bote, explodindo em chamas. */
public class EmberTigerSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 140;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 look = caster.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize();
        Vec3 at = caster.position().add(flat.scale(1.2));
        level.addFreshEntity(new EmberTigerEntity(level, caster, at, flat));
        SpellFx.castBurst(level, SpellElement.FIRE, at.add(0, 0.8, 0), flat);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.RAVAGER_ROAR, SoundSource.PLAYERS, 1.2f, 1.3f);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1f, 0.6f);
    }
}
