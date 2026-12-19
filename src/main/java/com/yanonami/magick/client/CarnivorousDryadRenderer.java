package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.entity.CarnivorousDryadEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/** Dríade Carnívora, com o cipó chicoteando do braço até o alvo. */
public class CarnivorousDryadRenderer extends MagickMobRenderer<CarnivorousDryadEntity, CarnivorousDryadModel>
{
    private static final Vec3 HAND = new Vec3(-0.3, 1.0, 0.45);

    public CarnivorousDryadRenderer(EntityRendererProvider.Context context)
    {
        super(context, new CarnivorousDryadModel(context.bakeLayer(CarnivorousDryadModel.LAYER)), "carnivorous_dryad", 0.5f, 1f, false);
    }

    @Override
    public void render(CarnivorousDryadEntity dryad, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        super.render(dryad, yaw, partialTick, pose, buffers, light);
        float stretch = dryad.vineAnim(dryad.tickCount + partialTick);
        Entity target = stretch > 0f ? dryad.level().getEntity(dryad.vineTarget()) : null;
        if (target != null)
            Tether.draw(dryad, target, partialTick, pose, buffers, light, HAND, stretch, BoxDrawer.sprite("block/moss_block"),
                    0.8f, 1f, 0.7f, 0.045f, 0.08f, 0.12f);
    }
}
