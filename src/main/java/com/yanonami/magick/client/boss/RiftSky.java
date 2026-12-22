package com.yanonami.magick.client.boss;

import com.yanonami.magick.Magick;
import com.yanonami.magick.boss.VelmorathOmenEntity;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Enquanto a fenda está aberta, o céu e a névoa de quem está por perto escurecem para roxo. */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class RiftSky
{
    private static final double RANGE = 110;
    private static float gloom, gloomO;

    private RiftSky() {}

    @SubscribeEvent
    public static void onTick(TickEvent.ClientTickEvent event)
    {
        Minecraft mc = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END)
            return;
        float target = 0;
        if (mc.level != null && mc.player != null)
            for (VelmorathOmenEntity o : mc.level.getEntities(ModEntities.VELMORATH_OMEN.get(), mc.player.getBoundingBox().inflate(RANGE), o -> o.kind() == VelmorathOmenEntity.Kind.RIFT))
                target = Math.max(target, o.openness(0));
        gloomO = gloom;
        gloom = Mth.approach(gloom, target, 0.025f);
    }

    @SubscribeEvent
    public static void onColor(ViewportEvent.ComputeFogColor event)
    {
        float k = Mth.lerp((float) event.getPartialTick(), gloomO, gloom) * 0.9f;
        if (k <= 0)
            return;
        event.setRed(Mth.lerp(k, event.getRed(), 0.09f));
        event.setGreen(Mth.lerp(k, event.getGreen(), 0.04f));
        event.setBlue(Mth.lerp(k, event.getBlue(), 0.14f));
    }

    @SubscribeEvent
    public static void onFog(ViewportEvent.RenderFog event)
    {
        float k = Mth.lerp((float) event.getPartialTick(), gloomO, gloom);
        if (k <= 0 || event.getFarPlaneDistance() < 100 * (1 - k) + 60)
            return;
        event.setNearPlaneDistance(Mth.lerp(k, event.getNearPlaneDistance(), 12));
        event.setFarPlaneDistance(Mth.lerp(k, event.getFarPlaneDistance(), 105));
        event.setCanceled(true);
    }
}
