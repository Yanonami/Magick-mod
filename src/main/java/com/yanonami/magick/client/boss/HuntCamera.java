package com.yanonami.magick.client.boss;

import com.yanonami.magick.Magick;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static com.yanonami.magick.boss.VelmorathEntity.*;

/** Na chegada de Velmorath a câmera de quem está perto vira para a lâmpada e fecha nela. O jogador em si não é girado. */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class HuntCamera
{
    private static final double RANGE = 48;
    private static Vec3 lamp = Vec3.ZERO;
    private static float weight;

    private HuntCamera() {}

    /** Chamado a cada quadro em que ele é desenhado; vale só para o quadro seguinte. */
    static void focus(Vec3 at, float time)
    {
        float k = Mth.clamp(Math.min((time - HUNT_THROW - 4) / 16, (HUNT_GO + 6 - time) / 12), 0, 1);
        lamp = at;
        weight = at.distanceTo(eye()) < RANGE ? k * k * (3 - 2 * k) : 0;
    }

    private static Vec3 eye()
    {
        return Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
    }

    @SubscribeEvent
    public static void onFov(ViewportEvent.ComputeFov event)
    {
        if (weight <= 0 || !event.usedConfiguredFov())
            return;
        // A lâmpada e o rosto atrás dela enchem a tela a qualquer distância; respeita a opção "Efeitos de FOV".
        double close = Mth.clamp(2 * Math.toDegrees(Math.atan(1.25 / Math.max(1, lamp.distanceTo(eye())))), 4, event.getFOV());
        event.setFOV(Mth.lerp(weight * Minecraft.getInstance().options.fovEffectScale().get(), event.getFOV(), close));
    }

    @SubscribeEvent
    public static void onAngles(ViewportEvent.ComputeCameraAngles event)
    {
        if (weight <= 0)
            return;
        Vec3 way = lamp.subtract(eye());
        float yaw = (float) (Mth.atan2(way.z, way.x) * Mth.RAD_TO_DEG) - 90, pitch = (float) (-Mth.atan2(way.y, way.horizontalDistance()) * Mth.RAD_TO_DEG);
        event.setYaw(Mth.rotLerp(weight, event.getYaw(), yaw));
        event.setPitch(Mth.lerp(weight, event.getPitch(), pitch));
        weight = 0; // se ele sumir no meio da cena, a câmera volta sozinha
    }
}
