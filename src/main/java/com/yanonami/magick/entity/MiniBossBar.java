package com.yanonami.magick.entity;

import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;

/**
 * Barra de vida de chefe no topo da tela (como a do Wither), para os mini-chefes do mod.
 * Aparece para quem estiver perto da criatura e some quando se afasta ou ela morre.
 */
public final class MiniBossBar
{
    private final ServerBossEvent event;
    private final double range;

    public MiniBossBar(LivingEntity boss, BossEvent.BossBarColor color, double range)
    {
        this.event = new ServerBossEvent(boss.getDisplayName(), color, BossEvent.BossBarOverlay.NOTCHED_10);
        this.range = range;
    }

    /** Chamar a cada tick no servidor. */
    public void tick(LivingEntity boss)
    {
        event.setProgress(Math.max(0f, boss.getHealth() / boss.getMaxHealth()));
        if (boss.tickCount % 10 != 0)
            return;
        event.setName(boss.getDisplayName());
        for (ServerPlayer player : new ArrayList<>(event.getPlayers()))
            if (!player.isAlive() || player.level() != boss.level() || player.distanceToSqr(boss) > range * range)
                event.removePlayer(player);
        if (boss.isAlive())
            for (var player : boss.level().players())
                if (player instanceof ServerPlayer sp && sp.distanceToSqr(boss) <= range * range)
                    event.addPlayer(sp);
    }

    /** Esconde de todos (ao morrer ou sumir). */
    public void clear()
    {
        event.removeAllPlayers();
    }
}
