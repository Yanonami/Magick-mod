package com.yanonami.magick.spell;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Feitiço lançado pela página selecionada do livro quando o jogador clica com o botão direito. */
public interface Spell
{
    /** Mana gasta a cada lançamento. */
    int manaCost();

    /** Tempo de recarga do livro depois de lançar, em ticks (20 = 1 segundo). */
    int cooldownTicks();

    /** Executa o feitiço no servidor (a mana já foi descontada). */
    void cast(ServerLevel level, ServerPlayer caster);
}
