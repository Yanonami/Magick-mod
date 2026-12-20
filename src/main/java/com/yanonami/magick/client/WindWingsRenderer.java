package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.WindWingsEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Asas do Vendaval: duas asas de vento presas nos ombros de quem lançou, cada uma com um "braço" e
 * duas camadas de penas em leque (as de baixo longas, as de cima curtas). Abrem num instante, batem
 * enquanto ele plana (mais forte subindo), e se fecham sobre as costas sumindo no fim.
 */
public class WindWingsRenderer extends EntityRenderer<WindWingsEntity>
{
    private static final float[] DEEP = EnergyShapes.rgb(0x5FC8B4), WIND = EnergyShapes.rgb(0x9FF0DC), PALE = EnergyShapes.rgb(0xF4FFFC);
    private static final int FEATHERS = 8;

    public WindWingsRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(WindWingsEntity wings, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(WindWingsEntity wings, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        Player owner = wings.owner();
        if (owner == null)
            return;
        float age = wings.tickCount + partialTick;
        float open = Mth.clamp(age / 5f, 0f, 1f);
        float fold = wings.foldAt() < 0 ? 0f : Mth.clamp((age - wings.foldAt()) / WindWingsEntity.FOLD, 0f, 1f);
        float alpha = open * (1f - fold);
        if (alpha <= 0f)
            return;
        Vec3 off = owner.getPosition(partialTick).subtract(wings.getPosition(partialTick));
        float body = Mth.rotLerp(partialTick, owner.yBodyRotO, owner.yBodyRot);
        boolean rising = owner.getDeltaMovement().y > 0.05;
        float flap = Mth.sin(age * (rising ? 0.75f : 0.4f)) * (rising ? 32f : 16f) * (1f - fold);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);

        pose.pushPose();
        pose.translate(off.x, off.y, off.z);
        pose.mulPose(Axis.YP.rotationDegrees(-body));
        pose.translate(0, owner.isCrouching() ? 1.1 : 1.35, -0.22);
        for (int s = -1; s <= 1; s += 2)
        {
            pose.pushPose();
            // Para trás e para cima; ao recolher, junta nas costas.
            pose.mulPose(Axis.YP.rotationDegrees(s * (25f + 55f * fold)));
            pose.mulPose(Axis.ZP.rotationDegrees(s * (12f + flap - 40f * fold)));
            float spread = (0.35f + 0.65f * open) * (1f - 0.6f * fold);
            pose.scale(spread, spread, spread);
            wing(vc, pose.last().pose(), s, age, alpha);
            pose.popPose();
        }
        pose.popPose();
        super.render(wings, yaw, partialTick, pose, buffers, light);
    }

    /** Uma asa no plano XY, crescendo para o lado s (x = s * ...), penas pendendo para baixo. */
    private static void wing(VertexConsumer vc, Matrix4f m, int s, float age, float a)
    {
        // Braço: de 0 até a ponta, curvando um pouco para cima.
        float armLen = 1.9f;
        for (int k = 0; k < 6; k++)
        {
            float t0 = k / 6f, t1 = (k + 1) / 6f;
            float x0 = s * armLen * t0, y0 = Mth.sin(t0 * Mth.PI) * 0.18f, x1 = s * armLen * t1, y1 = Mth.sin(t1 * Mth.PI) * 0.18f;
            float w0 = 0.09f * (1 - t0 * 0.6f), w1 = 0.09f * (1 - t1 * 0.6f);
            TideSpearRenderer.quad(vc, m, x0, y0 - w0, 0, x0, y0 + w0, 0, x1, y1 + w1, 0, x1, y1 - w1, 0, PALE, 0.8f * a);
        }
        // Penas longas (embaixo) e curtas (cobertura), em leque: as de dentro apontam para baixo, as de fora para o lado.
        for (int layer = 0; layer < 2; layer++)
        {
            for (int i = 0; i < FEATHERS; i++)
            {
                float t = i / (FEATHERS - 1f);
                float bx = s * (0.12f + t * (armLen - 0.15f)), by = Mth.sin(t * Mth.PI) * 0.18f;
                float ang = Mth.lerp(t, -100f, -12f) * Mth.DEG_TO_RAD;
                float shimmer = Mth.sin(age * 0.5f + i * 0.7f) * 0.05f;
                float len = (layer == 0 ? 0.75f + t * 0.75f : 0.38f + t * 0.3f) + shimmer;
                float dx = s * Mth.cos(ang), dy = Mth.sin(ang);
                float px = -dy, py = s * dx;                                                      // perpendicular no plano
                float w = layer == 0 ? 0.13f : 0.1f;
                float z = layer == 0 ? -0.02f : 0.02f;
                float mx = bx + dx * len * 0.45f, my = by + dy * len * 0.45f;
                float[] base = layer == 0 ? WIND : PALE, tip = layer == 0 ? DEEP : WIND;
                float aa = a * (layer == 0 ? 0.55f : 0.7f);
                vc.vertex(m, bx, by, z).color(base[0], base[1], base[2], aa).endVertex();
                vc.vertex(m, mx + px * w, my + py * w, z).color(base[0], base[1], base[2], aa).endVertex();
                vc.vertex(m, bx + dx * len, by + dy * len, z).color(tip[0], tip[1], tip[2], aa * 0.5f).endVertex();
                vc.vertex(m, mx - px * w, my - py * w, z).color(base[0], base[1], base[2], aa).endVertex();
            }
        }
    }

    @Override
    public ResourceLocation getTextureLocation(WindWingsEntity wings)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
