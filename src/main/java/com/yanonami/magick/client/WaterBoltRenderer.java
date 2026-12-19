package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.WaterBoltEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

/** Projétil de água: esfera ondulante, esticada na direção do voo, com um brilho frio no miolo e gotas girando. */
public class WaterBoltRenderer extends EntityRenderer<WaterBoltEntity>
{
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.WATER.glowColor());
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.WATER.coreColor());

    public WaterBoltRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(WaterBoltEntity bolt, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = bolt.tickCount + partialTick;
        float radius = bolt.isSmall() ? 0.16f : 0.3f;
        int lit = LightTexture.pack(Math.max(LightTexture.block(light), 10), LightTexture.sky(light));
        pose.pushPose();
        pose.translate(0, bolt.getBbHeight() / 2, 0);

        // Esfera esticada no sentido do voo.
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, bolt.yRotO, bolt.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(-Mth.lerp(partialTick, bolt.xRotO, bolt.getXRot())));
        pose.scale(0.9f, 0.9f, 1.35f);
        pose.mulPose(Axis.ZP.rotationDegrees(age * 15f));
        WaterSphere.draw(pose, buffers, radius, age, 1f, 0.78f, lit);
        // Gotas orbitando.
        for (int i = 0; i < 3; i++)
        {
            float a = age * 0.4f + i * Mth.TWO_PI / 3;
            pose.pushPose();
            pose.translate(Mth.cos(a) * radius * 1.4f, Mth.sin(a) * radius * 1.4f, -radius * 0.6f);
            WaterSphere.draw(pose, buffers, radius * 0.22f, age + i * 10, 0.5f, 0.8f, lit);
            pose.popPose();
        }
        pose.popPose();

        // Miolo brilhante (virado para a câmera).
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), radius * 0.9f, GLOW, 0.25f);
        EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), radius * 0.35f, CORE, 0.6f);
        pose.popPose();
        super.render(bolt, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(WaterBoltEntity bolt)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
