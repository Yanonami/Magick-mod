package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/**
 * A fênix (girando em volta do corpo, não dos pés, para cair bem no centro) e a marca no chão onde ela
 * vai cair ({@link RuneMark}): gira, pulsa e se fecha conforme ela se aproxima.
 */
public class PhoenixRenderer extends SpellBeastRenderer<PhoenixEntity>
{
    private static final float[] DEEP = EnergyShapes.rgb(0xC8300C), ORANGE = EnergyShapes.rgb(0xFF7A1A),
            GOLD = EnergyShapes.rgb(0xFFC84A);

    public PhoenixRenderer(EntityRendererProvider.Context context)
    {
        super(context, new PhoenixModel(context.bakeLayer(PhoenixModel.LAYER)), "phoenix", 1.3f, 0.9f, 0.5f);
    }

    @Override
    public boolean shouldRender(PhoenixEntity phoenix, Frustum frustum, double x, double y, double z)
    {
        return true;                                                                      // a marca fica longe da ave
    }

    @Override
    public void render(PhoenixEntity phoenix, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        super.render(phoenix, yaw, partialTick, pose, buffers, light);
        float age = phoenix.tickCount + partialTick;
        Vec3 at = new Vec3(Mth.lerp(partialTick, phoenix.xo, phoenix.getX()), Mth.lerp(partialTick, phoenix.yo, phoenix.getY()),
                Mth.lerp(partialTick, phoenix.zo, phoenix.getZ()));
        Vec3 off = phoenix.target().subtract(at);
        pose.pushPose();
        pose.translate(off.x, off.y + 0.03, off.z);
        float urgency = phoenix.diving() ? 1f : age / PhoenixEntity.HOVER;
        RuneMark.draw(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 4.5f, age, Math.min(1f, age / 8f), urgency,
                DEEP, ORANGE, GOLD);
        pose.popPose();
    }
}
