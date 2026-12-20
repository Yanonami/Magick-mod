package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.SoulSingularityEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

import static com.yanonami.magick.client.VoidSkullRenderer.*;
import static com.yanonami.magick.entity.SoulSingularityEntity.*;

/**
 * Singularidade das Almas: esfera negra com anel de luz em volta (o "horizonte"), disco de acreção
 * inclinado girando (claro por dentro, roxo por fora, com riscos em espiral), caveiras espiralando
 * para dentro e sumindo no núcleo, a marca no chão antes da implosão; na implosão a esfera some num
 * clarão, uma coluna desce até o chão e um anel corre pelo chão.
 */
public class SoulSingularityRenderer extends EntityRenderer<SoulSingularityEntity>
{
    private static final ResourceLocation BLACK = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/black_concrete.png");
    private static final ResourceLocation SKULL = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/void_skull.png");
    private static final float[] VOID = {0.06f, 0.02f, 0.1f};
    private static final int SKULLS = 9;
    private final VoidSkullModel<SoulSingularityEntity> skull;

    public SoulSingularityRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        skull = new VoidSkullModel<>(context.bakeLayer(VoidSkullModel.LAYER));
    }

    @Override
    public boolean shouldRender(SoulSingularityEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    @Override
    public void render(SoulSingularityEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        float form = ease(age / FORM);
        float collapse = ease((age - (IMPLODE - 6)) / 6f);
        float size = form * (1f - collapse);
        float r = CORE * 0.7f * size * (1f + 0.04f * Mth.sin(age * 0.5f));

        // Esfera negra.
        if (r > 0.02f)
        {
            List<Vec3> pts = new ArrayList<>();
            int n = 10;
            float[] radii = new float[n + 1];
            for (int i = 0; i <= n; i++)
            {
                float t = i / (float) n * Mth.PI;
                pts.add(new Vec3(0, -Mth.cos(t) * r, 0));
                radii[i] = Math.max(0.001f, Mth.sin(t) * r);
            }
            pose.pushPose();
            pose.mulPose(Axis.YP.rotation(age * 0.05f));
            SolidShapes.tube(buffers.getBuffer(SolidShapes.solid(BLACK)), pose.last(), pts, radii, 12, LightTexture.FULL_BRIGHT, VOID, 1f);
            pose.popPose();
        }

        // Caveiras espiralando para dentro.
        if (age < IMPLODE)
        {
            VertexConsumer sk = buffers.getBuffer(RenderType.entityTranslucentEmissive(SKULL));
            skull.bite = 1.2f;
            for (int i = 0; i < SKULLS; i++)
            {
                float p = (age * 0.011f + i / (float) SKULLS) % 1f;
                float rad = (PULL_RADIUS * 0.8f) * (1f - p) + r;
                float ang = i * 2.4f + p * Mth.TWO_PI * 2.2f;
                float y = (1f - p) * Mth.sin(i * 1.7f) * 3f;
                float a = form * Mth.clamp(p * 5f, 0f, 1f) * Mth.clamp((1f - p) * 6f, 0f, 1f);
                if (a <= 0.02f)
                    continue;
                pose.pushPose();
                pose.translate(Mth.cos(ang) * rad, y, Mth.sin(ang) * rad);
                // Olhando para onde vai (tangente da espiral, puxando para dentro).
                pose.mulPose(Axis.YP.rotation(-ang + Mth.PI * 0.85f));
                float s = 0.9f * (1f - p * 0.6f);
                pose.scale(-s, -s, s);
                pose.translate(0, -1.03, 0);
                skull.setupAnim(e, 0, 0, age + i * 7, 0, 0);
                skull.renderToBuffer(pose, sk, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 0.75f * a);
                pose.popPose();
            }
        }

        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        if (size > 0.01f)
        {
            // Anéis de luz em volta da esfera (o horizonte), virados em vários ângulos.
            for (int k = 0; k < 4; k++)
            {
                pose.pushPose();
                pose.mulPose(Axis.YP.rotation(k * 0.8f + age * 0.02f));
                pose.mulPose(Axis.XP.rotationDegrees(90f * k / 4f + 10f));
                RuneMark.ring(vc, pose.last().pose(), r * 1.08f, 0.06f, PALE, 0.8f * size);
                RuneMark.ring(vc, pose.last().pose(), r * 1.25f, 0.18f, GLOW, 0.3f * size);
                pose.popPose();
            }
            // Disco de acreção inclinado.
            pose.pushPose();
            pose.mulPose(Axis.ZP.rotationDegrees(18f));
            pose.mulPose(Axis.YP.rotation(age * 0.12f));
            Matrix4f m = pose.last().pose();
            int seg = 40;
            for (int band = 0; band < 5; band++)
            {
                float r0 = r * (1.35f + band * 0.45f), r1 = r * (1.35f + (band + 1) * 0.45f);
                float[] c = band == 0 ? PALE : band < 3 ? GLOW : DEEP;
                float a = size * (0.75f - band * 0.12f);
                for (int i = 0; i < seg; i++)
                {
                    float t0 = i * Mth.TWO_PI / seg, t1 = (i + 1) * Mth.TWO_PI / seg;
                    float wob = 0.6f + 0.4f * Mth.sin(t0 * 3f + age * 0.2f + band);
                    TideSpearRenderer.quad(vc, m, Mth.cos(t0) * r0, 0, Mth.sin(t0) * r0, Mth.cos(t0) * r1, 0, Mth.sin(t0) * r1,
                            Mth.cos(t1) * r1, 0, Mth.sin(t1) * r1, Mth.cos(t1) * r0, 0, Mth.sin(t1) * r0, c, a * wob);
                }
            }
            // Riscos em espiral entrando.
            for (int k = 0; k < 10; k++)
            {
                float p = (age * 0.03f + k * 0.1f) % 1f;
                float rr = r * (1.3f + 4f * (1f - p)), ang = k * 0.63f + p * 3f;
                float rr2 = rr - r * 0.8f, ang2 = ang + 0.45f;
                TideSpearRenderer.quad(vc, m, Mth.cos(ang) * rr, 0.02f, Mth.sin(ang) * rr, Mth.cos(ang) * rr, -0.02f, Mth.sin(ang) * rr,
                        Mth.cos(ang2) * rr2, -0.02f, Mth.sin(ang2) * rr2, Mth.cos(ang2) * rr2, 0.02f, Mth.sin(ang2) * rr2, PALE, 0.6f * size * p);
            }
            pose.popPose();
        }

        // Marca no chão antes da implosão.
        float warn = Mth.clamp((age - (IMPLODE - 30)) / 5f, 0f, 1f) * (1f - Mth.clamp((age - IMPLODE - 2) / 8f, 0f, 1f));
        if (warn > 0f)
        {
            pose.pushPose();
            pose.translate(0, -HEIGHT + 0.04, 0);
            RuneMark.draw(vc, pose.last().pose(), IMPLODE_RADIUS, age, warn, Mth.clamp((age - (IMPLODE - 30)) / 30f, 0f, 1f), DEEP, GLOW, PALE);
            pose.popPose();
        }

        // Implosão: clarão, coluna até o chão, anel no chão.
        float since = age - IMPLODE;
        if (since >= -1 && since < LIFE - IMPLODE)
        {
            float a = 1f - Mth.clamp(since / (LIFE - IMPLODE), 0f, 1f);
            pose.pushPose();
            RuneMark.disc(vc, pose.last().pose(), 3f * a, PALE, a);
            pose.mulPose(Axis.XP.rotationDegrees(90));
            float w = 0.9f * a;
            TideSpearRenderer.prism(vc, pose.last().pose(), 0f, HEIGHT, w, w * 1.6f, 12, 0f, GLOW, 0.7f * a, 0.5f * a);
            TideSpearRenderer.prism(vc, pose.last().pose(), 0f, HEIGHT, w * 0.4f, w * 0.7f, 10, 0f, PALE, 0.9f * a, 0.8f * a);
            pose.popPose();
            pose.pushPose();
            pose.translate(0, -HEIGHT + 0.06, 0);
            float ring = IMPLODE_RADIUS * (0.2f + 1.1f * ease(since / 10f));
            RuneMark.ring(vc, pose.last().pose(), ring, 0.5f * a, PALE, a);
            RuneMark.disc(vc, pose.last().pose(), IMPLODE_RADIUS * 0.8f, GLOW, 0.7f * a);
            pose.popPose();
        }
        super.render(e, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(SoulSingularityEntity e)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
