package com.yanonami.magick.client.arcana;

import com.yanonami.magick.Magick;
import com.yanonami.magick.network.MirrorFxPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ComputeFovModifierEvent;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * A travessia do espelho vista de dentro: a câmera se aproxima (FOV fecha), ondas prateadas e violetas
 * se espalham pela tela e tudo clareia até ficar branco; do outro lado o branco escurece devagar.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class MirrorFx
{
    private static int phase = -1, duration, age;

    private MirrorFx() {}

    public static void start(int newPhase, int ticks)
    {
        phase = newPhase;
        duration = Math.max(1, ticks);
        age = 0;
    }

    static void tick()
    {
        if (phase >= 0 && ++age > duration + (phase == MirrorFxPacket.ENTER ? 40 : 0))
            phase = -1;
    }

    private static float progress(float partial)
    {
        return Mth.clamp((age + partial) / duration, 0f, 1f);
    }

    @SubscribeEvent
    public static void onFov(ComputeFovModifierEvent event)
    {
        if (phase == MirrorFxPacket.ENTER)
        {
            float t = progress(0);
            event.setNewFovModifier(event.getNewFovModifier() * (1f - 0.45f * t * t));
        }
        else if (phase == MirrorFxPacket.ARRIVE)
            event.setNewFovModifier(event.getNewFovModifier() * (1.25f - 0.25f * progress(0)));
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event)
    {
        if (phase < 0)
            return;
        GuiGraphics g = event.getGuiGraphics();
        int w = g.guiWidth(), h = g.guiHeight();
        float t = progress(event.getPartialTick());
        float time = age + event.getPartialTick();
        float white = phase == MirrorFxPacket.ENTER ? Mth.clamp((t - 0.45f) / 0.5f, 0f, 1f) : 1f - t;
        // Ondas: anéis que saem do centro (feitos de quadradinhos).
        float rings = phase == MirrorFxPacket.ENTER ? t : (1f - t) * 0.6f;
        if (rings > 0.02f)
        {
            float cx = w / 2f, cy = h / 2f, max = (float) Math.hypot(cx, cy);
            for (int r = 0; r < 5; r++)
            {
                float radius = ((time * 4f + r * max / 5f) % max);
                int alpha = (int) (rings * 150 * (1f - radius / max));
                if (alpha <= 2)
                    continue;
                int color = alpha << 24 | (r % 2 == 0 ? 0xC8B8FF : 0xE8F4FF);
                int steps = Math.max(24, (int) (radius * 0.6f));
                for (int i = 0; i < steps; i++)
                {
                    float a = i * Mth.TWO_PI / steps;
                    float wob = 1f + 0.04f * Mth.sin(a * 6 + time * 0.4f);
                    int x = (int) (cx + Mth.cos(a) * radius * wob), y = (int) (cy + Mth.sin(a) * radius * wob * 0.8f);
                    g.fill(x - 1, y - 1, x + 2, y + 2, color);
                }
            }
            // Vinheta violeta nas bordas.
            int edge = (int) (rings * 120) << 24 | 0x2A0A40;
            int band = (int) (Math.min(w, h) * 0.12f);
            g.fillGradient(0, 0, w, band, edge, 0);
            g.fillGradient(0, h - band, w, h, 0, edge);
        }
        if (white > 0)
            g.fill(0, 0, w, h, (int) (white * 255) << 24 | 0xF4F0FF);
    }

    /** Se a tela está em branco (a travessia está no meio). */
    public static boolean active()
    {
        return phase >= 0 && Minecraft.getInstance().player != null;
    }
}
