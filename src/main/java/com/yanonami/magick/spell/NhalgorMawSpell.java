package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Bocarra de Nhalgor (proibida, Água): o chão vira a garganta do demônio; um redemoinho suga e gira os inimigos, a isca cega e um anel de presas fecha sobre o centro. O preço: os pulmões de quem lança enchem de água (dano, sem ar, lentidão). */
public class NhalgorMawSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.ABYSSAL;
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
        level.addFreshEntity(new com.yanonami.magick.entity.NhalgorMawEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.WATER, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.setAirSupply(0);
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1));
        level.playSound(null, caster.blockPosition(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.PLAYERS, 1.5f, 0.6f);
    }
}
