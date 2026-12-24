package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.patron.PatronLocator;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Eco dos Patronos (Luz): um pulso de luz que procura patronos selvagens. Todos num raio de 256 blocos brilham através
 * das paredes por 30 segundos, e um rastro aponta para o mais perto (ou, se não houver nenhum, para a região mais perto
 * onde algum nasce).
 */
public class PatronEchoSpell implements Spell
{
    public static final int REVEAL = 256;

    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 600;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 3f), caster.getX(), caster.getY() + 1, caster.getZ(), 1, 0, 0, 0, 0);
        level.playSound(null, caster.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1f, 1.5f);
        for (PatronEntity p : level.getEntitiesOfClass(PatronEntity.class, caster.getBoundingBox().inflate(REVEAL), p -> !p.isBonded()))
            p.addEffect(new MobEffectInstance(MobEffects.GLOWING, 600, 0, false, false));
        PatronLocator.Target t = PatronLocator.find(caster, null);
        if (t == null)
            caster.displayClientMessage(Component.translatable("message.magick.locate.nothing").withStyle(ChatFormatting.GRAY), true);
        else
            PatronLocator.show(caster, t);
    }
}
