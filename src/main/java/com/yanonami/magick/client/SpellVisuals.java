package com.yanonami.magick.client;

import com.yanonami.magick.network.SpellVisualPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;

/** Cliente: quais jogadores estão com efeitos visíveis (luvas de pedra, pés em chamas) e até quando. */
public final class SpellVisuals
{
    /** (tipo << 32 | id da entidade) -> tick do mundo em que o efeito acaba. */
    private static final Map<Long, Long> UNTIL = new HashMap<>();

    private SpellVisuals() {}

    public static void set(int entityId, byte kind, int ticks)
    {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null)
            UNTIL.put(key(entityId, kind), mc.level.getGameTime() + ticks);
    }

    /** O jogador local sabe dos próprios efeitos; os outros vêm do pacote. */
    public static boolean has(Player player, byte kind, MobEffect effect)
    {
        if (player == Minecraft.getInstance().player)
            return player.hasEffect(effect);
        Long until = UNTIL.get(key(player.getId(), kind));
        return until != null && until > player.level().getGameTime();
    }

    private static long key(int entityId, byte kind)
    {
        return ((long) kind << 32) | (entityId & 0xFFFFFFFFL);
    }
}
