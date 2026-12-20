package com.yanonami.magick.spell;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * Feitiço lançado pela página selecionada do livro quando o jogador clica com o botão direito.
 * Um feitiço contínuo ({@link #isChanneled()}) dura enquanto o botão estiver pressionado.
 */
public interface Spell
{
    /** Mana gasta a cada lançamento (nos contínuos, ao começar). */
    int manaCost();

    /**
     * Grau da magia (I a III), pela força dela: quanto mais mana custa, mais alto. Os graus II e III só podem
     * ser lançados depois de liberados no ramo do elemento, na árvore do livro.
     */
    default int grade()
    {
        int mana = manaCost();
        return mana <= 35 ? 1 : mana <= 55 ? 2 : 3;
    }

    /** Tempo de recarga desta magia depois de lançar (nos contínuos, depois de soltar), em ticks (20 = 1 segundo). Cada magia tem a sua ({@link SpellCooldowns}). */
    int cooldownTicks();

    /**
     * Servidor, antes de cobrar a mana: se o feitiço pode ser lançado agora (por exemplo, o Gelo
     * não passa de 5 estacas). Se não puder, avise o jogador aqui.
     */
    default boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        return true;
    }

    /** Executa o feitiço no servidor (a mana já foi descontada). Nos contínuos, é o começo. */
    void cast(ServerLevel level, ServerPlayer caster);

    /** Se o feitiço continua enquanto o jogador segura o botão direito. */
    default boolean isChanneled()
    {
        return false;
    }

    /**
     * Servidor, a cada tick enquanto o botão está pressionado (só nos contínuos).
     * @param ticks há quantos ticks o feitiço está ativo
     * @return false para encerrar (por exemplo, sem mana)
     */
    default boolean channelTick(ServerLevel level, ServerPlayer caster, int ticks)
    {
        return true;
    }

    /** Servidor: o feitiço contínuo terminou (soltou o botão, trocou de item, acabou a mana...). */
    default void channelStop(ServerLevel level, ServerPlayer caster) {}
}
