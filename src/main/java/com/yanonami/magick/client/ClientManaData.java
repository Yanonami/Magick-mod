package com.yanonami.magick.client;

import com.yanonami.magick.mana.PlayerMana;

/** Cópia da mana do jogador no cliente, atualizada pelos pacotes do servidor. */
public final class ClientManaData
{
    private static int mana = PlayerMana.MAX_MANA;
    private static int maxMana = PlayerMana.MAX_MANA;

    private ClientManaData() {}

    public static void set(int mana, int maxMana)
    {
        ClientManaData.mana = mana;
        ClientManaData.maxMana = maxMana;
    }

    public static int getMana()
    {
        return mana;
    }

    public static int getMaxMana()
    {
        return maxMana;
    }
}
