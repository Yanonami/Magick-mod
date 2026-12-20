package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.WingFlareEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

import static com.yanonami.magick.client.RadiantFeatherRenderer.*;

/**
 * Revoada de Penas: duas asas de luz nas costas, cada uma um leque de penas em losango (rêmiges
 * longas e coberteiras curtas por cima), abrindo a partir de fechadas, batendo enquanto atiram e se
 * desfazendo no fim; uma auréola atrás da cabeça.
 */
public class WingFlareRenderer extends EntityRenderer<WingFlareEntity>
{
    public WingFlareRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(WingFlareEntity wings, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(WingFlareEntity wings, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = wings.tickCount + partialTick;
        float open = Mth.clamp(age / 5f, 0f, 1f);
        open = 1f - (1f - open) * (1f - open);
        float fade = 1f - Mth.clamp((age - (WingFlareEntity.LIFE - 7)) / 7f, 0f, 1f);
        if (fade <= 0f)
            return;
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(partialTick, wings.yRotO, wings.getYRot())));
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        boolean firing = age >= WingFlareEntity.FIRE_FROM && age < WingFlareEntity.FIRE_TO;
        float flap = firing ? Mth.sin(age * 1.2f) * 10f : 0f;
        for (int s = -1; s <= 1; s += 2)
        {
            for (int j = 0; j < 9; j++)
            {
                float target = 15f + j * 13f + flap;                         // de quase para cima até para fora-baixo
                float angle = Mth.lerp(open, 170f, target) * Mth.DEG_TO_RAD;
                float len = (1.0f + 0.9f * Mth.sin((j + 1) / 10f * Mth.PI)) * (0.4f + 0.6f * open);
                feather(vc, m, s, angle, len, 0.2f, -0.1f - j * 0.01f, GOLD, 0.5f * fade);
                feather(vc, m, s, angle, len * 0.95f, 0.08f, -0.09f - j * 0.01f, WHITE, 0.75f * fade);
                if (j % 2 == 0)
                    feather(vc, m, s, angle + 0.1f, len * 0.5f, 0.17f, -0.2f, DEEP, 0.45f * fade);
            }
        }
        // Auréola.
        pose.translate(0, 0.65f, -0.2f);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        pose.mulPose(Axis.YP.rotation(age * 0.1f));
        RuneMark.ring(vc, pose.last().pose(), 0.4f * open, 0.04f, GOLD, 0.8f * fade);
        RuneMark.ring(vc, pose.last().pose(), 0.32f * open, 0.02f, WHITE, 0.7f * fade);
        pose.popPose();
        super.render(wings, yaw, partialTick, pose, buffers, light);
    }

    /** Pena em losango no plano das costas (X-Y), saindo do ombro do lado s no ângulo dado (0 = para cima). */
    private static void feather(VertexConsumer vc, Matrix4f m, int s, float angle, float len, float width, float z, float[] c, float alpha)
    {
        float rx = s * 0.15f, ry = 0f;
        float dx = s * Mth.sin(angle), dy = Mth.cos(angle);
        float px = -dy, py = dx;                                                   // perpendicular no plano
        float bx = rx + dx * 0.2f, by = ry + dy * 0.2f;
        float mx = rx + dx * (0.2f + len * 0.55f), my = ry + dy * (0.2f + len * 0.55f);
        float tx = rx + dx * (0.2f + len), ty = ry + dy * (0.2f + len);
        float w = width * (0.6f + 0.4f * len);
        vc.vertex(m, bx, by, z).color(c[0], c[1], c[2], alpha * 0.6f).endVertex();
        vc.vertex(m, mx + px * w, my + py * w, z - 0.05f).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, tx, ty, z - 0.12f).color(c[0], c[1], c[2], alpha * 0.4f).endVertex();
        vc.vertex(m, mx - px * w, my - py * w, z - 0.05f).color(c[0], c[1], c[2], alpha).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(WingFlareEntity wings)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
