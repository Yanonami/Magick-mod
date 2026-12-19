package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.entity.FrogWandererEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/** Andarilho Sapo, com a língua esticando da boca até o alvo. */
public class FrogWandererRenderer extends MagickMobRenderer<FrogWandererEntity, FrogWandererModel>
{
    private static final Vec3 MOUTH = new Vec3(0, 0.78, 0.3);

    public FrogWandererRenderer(EntityRendererProvider.Context context)
    {
        super(context, new FrogWandererModel(context.bakeLayer(FrogWandererModel.LAYER)), "frog_wanderer", 0.5f, 1f, false);
    }

    @Override
    public void render(FrogWandererEntity frog, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        super.render(frog, yaw, partialTick, pose, buffers, light);
        float stretch = frog.tongueAnim(frog.tickCount + partialTick);
        Entity target = stretch > 0f ? frog.level().getEntity(frog.tongueTarget()) : null;
        if (target != null)
            Tether.draw(frog, target, partialTick, pose, buffers, light, MOUTH, stretch, BoxDrawer.sprite("block/pink_concrete"),
                    0.95f, 0.55f, 0.6f, 0.05f, 0.09f, 0f);
    }
}
