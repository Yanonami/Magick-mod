package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.VerdantStoneEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Random;

/**
 * Pedra Brotada: um bloco irregular de pedra com musgo (três cubos tortos, sorteados pelo id), um tapete
 * de musgo em cima com folhas brotando, duas vinhas penduradas balançando e um anel de energia verde
 * girando em volta. Gira devagar flutuando e rodopia quando é lançada.
 */
public class VerdantStoneRenderer extends EntityRenderer<VerdantStoneEntity>
{
    private static final float[] WHITE = {1f, 1f, 1f}, GREEN = {0.75f, 1f, 0.7f};
    private static final float[] GLOW = EnergyShapes.rgb(0x30D880), GOLD = EnergyShapes.rgb(0xFFE58A);

    public VerdantStoneRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(VerdantStoneEntity stone, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = stone.tickCount + partialTick;
        Random rng = new Random(stone.getId() * 4513L);
        float grow = Math.min(1f, age / 10f);
        pose.pushPose();
        pose.translate(0, 0.35, 0);
        pose.scale(grow, grow, grow);

        // Anel de energia (não gira junto com a pedra).
        pose.pushPose();
        pose.mulPose(Axis.XP.rotation(0.3f + Mth.sin(age * 0.05f) * 0.2f));
        pose.mulPose(Axis.YP.rotation(age * 0.15f));
        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
        RuneMark.ring(energy, pose.last().pose(), 0.75f, 0.04f, GLOW, 0.6f);
        RuneMark.ring(energy, pose.last().pose(), 0.62f, 0.02f, GOLD, 0.4f);
        pose.popPose();

        float spin = stone.launched() ? age * 0.5f : age * 0.03f;
        pose.mulPose(Axis.YP.rotation(spin + rng.nextFloat() * 6f));
        pose.mulPose(Axis.XP.rotation(stone.launched() ? age * 0.4f : Mth.sin(age * 0.07f) * 0.15f));

        VertexConsumer rock = buffers.getBuffer(SolidShapes.solid(SolidShapes.MOSSY_STONE));
        for (int i = 0; i < 3; i++)
        {
            pose.pushPose();
            pose.translate((rng.nextFloat() - 0.5f) * 0.18f, (rng.nextFloat() - 0.5f) * 0.12f - i * 0.06f, (rng.nextFloat() - 0.5f) * 0.18f);
            pose.mulPose(Axis.XP.rotation(rng.nextFloat() * 0.8f));
            pose.mulPose(Axis.YP.rotation(rng.nextFloat() * 1.6f));
            pose.mulPose(Axis.ZP.rotation(rng.nextFloat() * 0.8f));
            float s = 0.5f - i * 0.08f;
            pose.scale(s * (0.9f + rng.nextFloat() * 0.3f), s * (0.8f + rng.nextFloat() * 0.3f), s * (0.9f + rng.nextFloat() * 0.3f));
            SolidShapes.cube(rock, pose.last(), light, WHITE);
            pose.popPose();
        }
        // Tapete de musgo.
        pose.pushPose();
        pose.translate(0, 0.22f, 0);
        pose.scale(0.5f, 0.1f, 0.5f);
        SolidShapes.cube(buffers.getBuffer(SolidShapes.solid(SolidShapes.MOSS)), pose.last(), light, WHITE);
        pose.popPose();
        // Vinhas penduradas e folhas brotando.
        PoseStack.Pose p = pose.last();
        VertexConsumer vine = buffers.getBuffer(SolidShapes.solid(SolidShapes.VINE));
        for (int v = 0; v < 2; v++)
        {
            float a = v * Mth.PI + rng.nextFloat();
            Vec3 top = new Vec3(Mth.cos(a) * 0.22f, -0.15f, Mth.sin(a) * 0.22f);
            float sw = Mth.sin(age * 0.15f + v * 2f) * 0.08f;
            SolidShapes.tube(vine, p, List.of(top, top.add(sw, -0.3, 0), top.add(sw * 2.2f, -0.6, sw)), new float[] {0.035f, 0.03f, 0.015f}, 4,
                    light, GREEN, 2f);
        }
        VertexConsumer leaves = buffers.getBuffer(SolidShapes.cutout(rng.nextBoolean() ? SolidShapes.FLOWERING : SolidShapes.LEAVES));
        for (int l = 0; l < 3; l++)
        {
            float a = l * Mth.TWO_PI / 3 + rng.nextFloat();
            Vec3 c = new Vec3(Mth.cos(a) * 0.14f, 0.36f, Mth.sin(a) * 0.14f);
            SolidShapes.leaf(leaves, p, c, new Vec3(Mth.cos(a) * 0.12f, 0.06f, Mth.sin(a) * 0.12f), new Vec3(-Mth.sin(a) * 0.1f, 0, Mth.cos(a) * 0.1f),
                    light, WHITE);
        }
        pose.popPose();
        super.render(stone, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(VerdantStoneEntity stone)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
