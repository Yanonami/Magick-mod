package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Cem Correntes de Morvessa (proibida, Morte): correntes saem do chão, agarram até seis inimigos, drenam a vida deles para você e os arrastam para baixo. O preço: as correntes também te marcam (dano e definhar). */
public class MorvessaChainsSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.CRIMSON;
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
        level.addFreshEntity(new com.yanonami.magick.entity.MorvessaChainsEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.DEATH, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 1));
        caster.addEffect(new MobEffectInstance(MobEffects.WITHER, 120, 0));
        level.playSound(null, caster.blockPosition(), SoundEvents.CHAIN_BREAK, SoundSource.PLAYERS, 1.5f, 0.5f);
    }
}
