package com.yanonami.magick.spell;

import com.yanonami.magick.Magick;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

/** Tarefas das magias para daqui a alguns ticks (espinhos surgindo em fila, muralha subindo fileira a fileira). */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class SpellScheduler
{
    private record Task(Runnable action, int runAt) {}

    private static final List<Task> TASKS = new ArrayList<>();
    private static int now;

    private SpellScheduler() {}

    /** Roda "action" no servidor daqui a "delay" ticks (0 = no próximo tick). */
    public static void schedule(int delay, Runnable action)
    {
        TASKS.add(new Task(action, now + Math.max(1, delay)));
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        now++;
        List<Task> due = new ArrayList<>();
        TASKS.removeIf(task -> {
            if (task.runAt() > now)
                return false;
            due.add(task);
            return true;
        });
        due.forEach(task -> task.action().run()); // pode agendar mais tarefas
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event)
    {
        TASKS.clear();
    }
}
