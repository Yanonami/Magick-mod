package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.entity.VoltChainEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.List;

/**
 * Corrente Voltaica: o raio sai da mão e vai saltando de alvo em alvo (cada salto aparece um tick
 * depois do anterior), tremendo (nova forma a cada tick) e apagando; um clarão em cada alvo.
 */
public class VoltChainRenderer extends EntityRenderer<VoltChainEntity>
{
    private static final float[] GLOW = EnergyShapes.rgb(0xFFD83A), PALE = EnergyShapes.rgb(0xFFFFE8);

    public VoltChainRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(VoltChainEntity chain, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(VoltChainEntity chain, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = chain.tickCount + partialTick;
        List<Vec3> pts = chain.points();
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        long seed = chain.getId() * 977L + chain.tickCount;
        Vec3 from = Vec3.ZERO;
        for (int i = 0; i < pts.size(); i++)
        {
            float since = age - i * 1f;
            if (since < 0)
                break;
            float a = Mth.clamp(1f - (since - 2f) / (VoltChainEntity.LIFE - 2f - i), 0f, 1f);
            if (chain.tickCount % 3 == 2)
                a *= 0.55f;                                                                   // piscando
            Vec3 to = pts.get(i);
            Bolts.bolt(vc, m, from, to, seed + i * 13, 0.06f, GLOW, a, i == 0 ? 3 : 2);
            // Faíscas em volta do alvo.
            java.util.Random r = new java.util.Random(seed * 7 + i);
            for (int k = 0; k < 4; k++)
            {
                Vec3 d = new Vec3(r.nextDouble() - 0.5, r.nextDouble() - 0.5, r.nextDouble() - 0.5).normalize().scale(0.5 + r.nextDouble() * 0.5);
                Bolts.bolt(vc, m, to, to.add(d), seed + i * 31 + k, 0.03f, PALE, a * 0.8f, 0);
            }
            from = to;
        }
        super.render(chain, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(VoltChainEntity chain)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
