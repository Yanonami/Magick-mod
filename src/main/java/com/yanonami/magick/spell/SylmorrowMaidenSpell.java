package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Dama de Sylmorrow (proibida, Natureza): uma dama de madeira podre brota atrás de cada inimigo, abre as portas de espinhos, fecha sobre ele, espreme e estoura. O preço: o veneno também corre em quem lança (dano e veneno). */
public class SylmorrowMaidenSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.ROOTKIN;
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
        level.addFreshEntity(new com.yanonami.magick.entity.SylmorrowMaidenEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.NATURE, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 1));
        caster.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
        level.playSound(null, caster.blockPosition(), SoundEvents.ROOTED_DIRT_BREAK, SoundSource.PLAYERS, 1.5f, 0.5f);
    }
}
