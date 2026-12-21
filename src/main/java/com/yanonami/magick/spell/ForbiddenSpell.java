package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.arcana.ArcanaData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * Magia proibida: dada pelo demônio de uma Arcana no acordo. Não depende dos graus da árvore, mas só
 * quem tem o acordo com aquele demônio consegue lançá-la, e cada uma cobra um preço de quem lança.
 */
public interface ForbiddenSpell extends Spell
{
    Arcana arcana();

    @Override
    default boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        if (ArcanaData.get(caster) == arcana() && ArcanaData.hasPact(caster))
            return true;
        caster.displayClientMessage(Component.translatable("message.magick.forbidden_locked", arcana().demonName())
                .withStyle(ChatFormatting.DARK_RED), true);
        return false;
    }
}
