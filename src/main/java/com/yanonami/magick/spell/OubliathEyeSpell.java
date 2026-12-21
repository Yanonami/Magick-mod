package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Olho de Oubliath (proibida, Gravidade): o olho do vazio desce do céu, ergue os inimigos girando no ar e os esmaga contra o chão. O preço: o corpo de quem lança fica pesado (dano, lentidão e fraqueza). */
public class OubliathEyeSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.VOIDHEIR;
    }

    @Override
    public int manaCost()
    {
        return 70;
    }

    @Override
    public int cooldownTicks()
    {
        return 900;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new com.yanonami.magick.entity.OubliathEyeEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.GRAVITY, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 1));
        caster.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 240, 1));
        level.playSound(null, caster.blockPosition(), SoundEvents.ENDERMAN_SCREAM, SoundSource.PLAYERS, 1.5f, 0.5f);
    }
}
