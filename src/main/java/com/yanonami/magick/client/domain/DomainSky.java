package com.yanonami.magick.client.domain;

import com.yanonami.magick.Magick;
import com.yanonami.magick.domain.DomainEntity;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Dentro de um domínio o mundo lá fora some: a névoa fecha até a parede e ganha a cor escura do elemento, como se o
 * domínio fosse um mundo à parte.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class DomainSky
{
    private static float inside, insideO;
    private static int color;

    private DomainSky() {}

    @SubscribeEvent
    public static void onTick(TickEvent.ClientTickEvent event)
    {
        Minecraft mc = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END)
            return;
        float target = 0;
        if (mc.level != null && mc.player != null)
            for (DomainEntity d : mc.level.getEntities(ModEntities.DOMAIN.get(), mc.player.getBoundingBox().inflate(DomainEntity.RADIUS + 4), d -> true))
                if (mc.player.position().distanceTo(d.position()) < d.radius(0))
                {
                    target = Math.min(1f, d.radius(0) / DomainEntity.RADIUS);
                    SpellElement el = d.element();
                    color = el.glowColor();
                }
        insideO = inside;
        inside = Mth.approach(inside, target, 0.08f);
    }

    @SubscribeEvent
    public static void onColor(ViewportEvent.ComputeFogColor event)
    {
        float k = Mth.lerp((float) event.getPartialTick(), insideO, inside);
        if (k <= 0)
            return;
        float r = (color >> 16 & 0xFF) / 255f * 0.18f, g = (color >> 8 & 0xFF) / 255f * 0.18f, b = (color & 0xFF) / 255f * 0.18f;
        event.setRed(Mth.lerp(k, event.getRed(), r));
        event.setGreen(Mth.lerp(k, event.getGreen(), g));
        event.setBlue(Mth.lerp(k, event.getBlue(), b));
    }

    @SubscribeEvent
    public static void onFog(ViewportEvent.RenderFog event)
    {
        float k = Mth.lerp((float) event.getPartialTick(), insideO, inside);
        if (k <= 0)
            return;
        event.setNearPlaneDistance(Mth.lerp(k, event.getNearPlaneDistance(), 4));
        event.setFarPlaneDistance(Mth.lerp(k, event.getFarPlaneDistance(), DomainEntity.RADIUS * 2.4f));
        event.setCanceled(true);
    }
}
