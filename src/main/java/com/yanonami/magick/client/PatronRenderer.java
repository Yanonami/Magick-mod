package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.spell.SpellElement;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.registry.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Renderizador comum dos patronos:
 * - as cores escolhidas pelo dono (as máscaras &lt;id&gt;_tint1/_tint2 pintadas por cima, multiplicadas pela cor);
 * - caído, fica deitado de lado no chão;
 * - no sacrifício, a Adaga Sacrificial desce brilhando sobre ele; atingido, ele se ergue girando cada
 *   vez mais rápido e encolhe até sumir.
 */
public class PatronRenderer<T extends PatronEntity, M extends EntityModel<T>> extends MagickMobRenderer<T, M>
{
    private final float baseScale;

    public PatronRenderer(EntityRendererProvider.Context context, M model, String id, float shadow, float scale)
    {
        super(context, model, id, shadow, scale, true);
        this.baseScale = scale;
        ResourceLocation tint1 = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + "_tint1.png");
        ResourceLocation tint2 = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + "_tint2.png");
        addLayer(new RenderLayer<>(this)
        {
            @Override
            public void render(PoseStack pose, MultiBufferSource buffers, int light, T patron, float limbSwing,
                               float limbSwingAmount, float partialTick, float age, float headYaw, float headPitch)
            {
                tint(pose, buffers, light, patron, tint1, patron.furColor());
                tint(pose, buffers, light, patron, tint2, patron.maneColor());
            }

            private void tint(PoseStack pose, MultiBufferSource buffers, int light, T patron, ResourceLocation mask, int color)
            {
                if (color < 0)
                    return;
                float r = ((color >> 16) & 255) / 255f, g = ((color >> 8) & 255) / 255f, b = (color & 255) / 255f;
                getParentModel().renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(mask)), light,
                        LivingEntityRenderer.getOverlayCoords(patron, 0f), r, g, b, 1f);
            }
        });
    }

    @Override
    protected void setupRotations(T patron, PoseStack pose, float bob, float bodyYaw, float partialTick)
    {
        float t = patron.sacrificeTime(partialTick);
        if (t > 0f)
        {
            pose.translate(0, PatronEntity.sacrificeRise(t), 0);
            // Tremendo quando as adagas cravam.
            if (t > PatronEntity.SAC_STABS && t < PatronEntity.SAC_STRIKE + 14)
            {
                float a = t < PatronEntity.SAC_STRIKE ? 0.03f : 0.08f * (1f - (t - PatronEntity.SAC_STRIKE) / 14f);
                pose.translate(Mth.sin(t * 7.3f) * a, 0, Mth.cos(t * 9.1f) * a);
            }
            pose.mulPose(Axis.YP.rotationDegrees(PatronEntity.sacrificeSpin(t)));
        }
        super.setupRotations(patron, pose, bob, bodyYaw, partialTick);
        float spin = patron.renderSpin(partialTick), pitch = patron.renderPitch(partialTick);
        if (spin != 0f || pitch != 0f)
        {
            float mid = patron.getBbHeight() * 0.5f;
            pose.translate(0, mid, 0);
            pose.mulPose(Axis.YP.rotationDegrees(spin));
            pose.mulPose(Axis.XP.rotationDegrees(pitch));
            pose.translate(0, -mid, 0);
        }
        if (patron.isFallen())
        {
            pose.translate(0.45, 0.3, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(80f));
        }
    }

    @Override
    protected void scale(T patron, PoseStack pose, float partialTick)
    {
        float s = baseScale * PatronEntity.sacrificeShrink(patron.sacrificeTime(partialTick));
        pose.scale(s, s, s);
    }

    /** Depois do golpe final, o corpo pisca em branco, cada vez mais forte. */
    @Override
    protected float getWhiteOverlayProgress(T patron, float partialTick)
    {
        float t = patron.sacrificeTime(partialTick);
        if (t < PatronEntity.SAC_STRIKE)
            return 0f;
        float f = Mth.clamp((t - PatronEntity.SAC_STRIKE) / (PatronEntity.SAC_FLASH - PatronEntity.SAC_STRIKE), 0f, 1f);
        return Mth.clamp(f * (0.55f + 0.45f * Mth.sin(t * (0.4f + f * 1.2f))), 0f, 1f);
    }

    @Override
    public void render(T patron, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        super.render(patron, yaw, partialTick, pose, buffers, light);
        float t = patron.sacrificeTime(partialTick);
        if (t <= 0f)
            return;
        SpellElement el = patron.element();
        float[] glow = EnergyShapes.rgb(el.glowColor()), core = EnergyShapes.rgb(el.coreColor());
        float shrink = PatronEntity.sacrificeShrink(t);
        Vector3f center = new Vector3f(0, PatronEntity.sacrificeRise(t) + patron.getBbHeight() * 0.5f * shrink, 0);
        ItemStack dagger = new ItemStack(ModItems.SACRIFICIAL_DAGGER.get());
        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);

        // Círculo do elemento no chão (até o colapso).
        if (t < PatronEntity.SAC_COLLAPSE + 10)
        {
            float open = Mth.clamp(t / 30f, 0f, 1f) * Mth.clamp((PatronEntity.SAC_COLLAPSE + 10 - t) / 10f, 0f, 1f);
            pose.pushPose();
            pose.translate(0, 0.05, 0);
            pose.mulPose(Axis.XP.rotationDegrees(90f));
            pose.mulPose(Axis.ZP.rotationDegrees(t * 1.5f));
            Matrix4f m = pose.last().pose();
            EnergyShapes.ring(energy, m, 3.2f * open, 0.12f, glow, 0.8f * open);
            EnergyShapes.ring(energy, m, 2.6f * open, 0.05f, core, 0.9f * open);
            EnergyShapes.ring(energy, m, 1.4f * open, 0.08f, glow, 0.6f * open);
            EnergyShapes.disc(energy, m, 3.2f * open, glow, 0.08f * open);
            for (int i = 0; i < 6; i++)
            {
                // Seis marcas no anel, uma para cada adaga.
                float a = i * Mth.TWO_PI / 6;
                float cx = Mth.cos(a) * 2.9f * open, cy = Mth.sin(a) * 2.9f * open, s = 0.22f * open;
                energy.vertex(m, cx - s, cy, 0).color(core[0], core[1], core[2], 0.9f * open).endVertex();
                energy.vertex(m, cx, cy - s, 0).color(core[0], core[1], core[2], 0.9f * open).endVertex();
                energy.vertex(m, cx + s, cy, 0).color(core[0], core[1], core[2], 0.9f * open).endVertex();
                energy.vertex(m, cx, cy + s, 0).color(core[0], core[1], core[2], 0.9f * open).endVertex();
            }
            pose.popPose();
        }

        // As seis adagas: surgem, giram em volta, cravam e ficam no corpo até o colapso.
        if (t < PatronEntity.SAC_COLLAPSE)
            for (int k = 0; k < 6; k++)
            {
                float appear = Mth.clamp((t - PatronEntity.sacrificeBladeAppear(k)) / 6f, 0f, 1f);
                if (appear <= 0f)
                    continue;
                float a = k * Mth.TWO_PI / 6 + t * 0.05f;
                Vector3f orbit = new Vector3f(Mth.cos(a) * 2.1f, center.y + 1.1f + Mth.sin(t * 0.2f + k) * 0.15f, Mth.sin(a) * 2.1f);
                float stab = Mth.clamp((t - PatronEntity.sacrificeBladeStab(k)) / 4f, 0f, 1f);
                stab = stab * stab;
                Vector3f toward = new Vector3f(center).sub(orbit).normalize();
                Vector3f stuck = new Vector3f(center).sub(new Vector3f(toward).mul(0.55f * shrink));
                Vector3f at = new Vector3f(orbit).lerp(stuck, stab);
                drawDagger(pose, buffers, dagger, patron, at, toward, 0.9f * appear);
            }

        // A adaga enorme, que desce do céu por último.
        float big = (t - (PatronEntity.SAC_STRIKE - 18)) / 18f;
        if (big > 0f && t < PatronEntity.SAC_COLLAPSE)
        {
            float fall = Mth.clamp(big, 0f, 1f);
            fall = fall < 0.7f ? fall / 0.7f * 0.25f : 0.25f + (fall - 0.7f) / 0.3f * 0.75f;  // paira, depois despenca
            Vector3f top = new Vector3f(0, center.y + 6f, 0), stuck = new Vector3f(0, center.y + 0.9f, 0);
            drawDagger(pose, buffers, dagger, patron, new Vector3f(top).lerp(stuck, fall), new Vector3f(0, -1, 0), 2.6f * Math.min(1f, big * 3f));
        }

        // Desenhar as adagas (itens) troca o buffer em uso: pega o de energia de novo.
        energy = buffers.getBuffer(MagickRenderTypes.ENERGY);

        // Rasgos de luz saindo do corpo depois do golpe final.
        if (t > PatronEntity.SAC_STRIKE && t < PatronEntity.SAC_FLASH)
        {
            float f = Mth.clamp((t - PatronEntity.SAC_STRIKE) / 40f, 0f, 1f);
            float fade = Mth.clamp((PatronEntity.SAC_FLASH - t) / 12f, 0f, 1f);
            pose.pushPose();
            pose.translate(center.x, center.y, center.z);
            pose.mulPose(Axis.YP.rotationDegrees(PatronEntity.sacrificeSpin(t) * 0.5f));
            Matrix4f m = pose.last().pose();
            for (int i = 0; i < 16; i++)
            {
                // Direções espalhadas pela esfera (espiral dourada).
                float y = 1f - (i + 0.5f) / 16f * 2f, r = Mth.sqrt(1f - y * y), phi = i * 2.39996f;
                Vector3f dir = new Vector3f(Mth.cos(phi) * r, y, Mth.sin(phi) * r);
                float flicker = 0.7f + 0.3f * Mth.sin(t * 1.3f + i * 2.1f);
                float len = (0.6f + 3.2f * f) * (0.7f + 0.3f * ((i * 7) % 5) / 4f) * shrink;
                ray(energy, m, dir, len, 0.09f + 0.12f * f, glow, core, 0.6f * flicker * fade);
            }
            pose.popPose();
        }

        // Esfera de luz no colapso, e o clarão final.
        if (t > PatronEntity.SAC_COLLAPSE)
        {
            float c = Mth.clamp((t - PatronEntity.SAC_COLLAPSE) / (PatronEntity.SAC_FLASH - PatronEntity.SAC_COLLAPSE), 0f, 1f);
            float flash = Mth.clamp((t - PatronEntity.SAC_FLASH) / (PatronEntity.SACRIFICE_TICKS - PatronEntity.SAC_FLASH), 0f, 1f);
            float radius = 0.25f + 0.5f * c + 0.15f * Mth.sin(t * 1.1f) + flash * flash * 4f;
            float alpha = 0.9f * (1f - flash * 0.8f);
            pose.pushPose();
            pose.translate(center.x, center.y, center.z);
            pose.mulPose(entityRenderDispatcher.cameraOrientation());
            Matrix4f m = pose.last().pose();
            EnergyShapes.disc(energy, m, radius * 1.8f, glow, 0.25f * alpha);
            EnergyShapes.disc(energy, m, radius, glow, 0.6f * alpha);
            EnergyShapes.disc(energy, m, radius * 0.55f, core, alpha);
            EnergyShapes.ring(energy, m, radius * (1.3f + flash * 2f), 0.08f, core, 0.8f * (1f - flash));
            pose.popPose();
        }
    }

    /** Uma adaga apontando de ponta para "dir", centrada em "at". */
    private static void drawDagger(PoseStack pose, MultiBufferSource buffers, ItemStack dagger, PatronEntity patron,
                                   Vector3f at, Vector3f dir, float scale)
    {
        if (scale <= 0.01f)
            return;
        pose.pushPose();
        pose.translate(at.x, at.y, at.z);
        // No ícone, a ponta da lâmina fica no canto de cima à direita (+x, +y).
        pose.mulPose(new Quaternionf().rotationTo(new Vector3f(1, 1, 0).normalize(), new Vector3f(dir).normalize()));
        pose.scale(scale, scale, scale);
        Minecraft.getInstance().getItemRenderer().renderStatic(dagger, ItemDisplayContext.FIXED,
                LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, pose, buffers, patron.level(), patron.getId());
        pose.popPose();
    }

    /** Um feixe de luz do centro para fora: dois planos em cruz, que afinam na ponta. */
    private static void ray(VertexConsumer vc, Matrix4f m, Vector3f dir, float len, float width, float[] glow, float[] core, float alpha)
    {
        Vector3f side = new Vector3f(dir).cross(Math.abs(dir.y) > 0.9f ? new Vector3f(1, 0, 0) : new Vector3f(0, 1, 0)).normalize();
        Vector3f up = new Vector3f(dir).cross(side).normalize();
        for (Vector3f s : new Vector3f[]{side, up})
        {
            Vector3f a = new Vector3f(s).mul(width), tip = new Vector3f(dir).mul(len), b = new Vector3f(s).mul(width * 0.2f);
            vc.vertex(m, -a.x, -a.y, -a.z).color(core[0], core[1], core[2], alpha).endVertex();
            vc.vertex(m, a.x, a.y, a.z).color(core[0], core[1], core[2], alpha).endVertex();
            vc.vertex(m, tip.x + b.x, tip.y + b.y, tip.z + b.z).color(glow[0], glow[1], glow[2], 0f).endVertex();
            vc.vertex(m, tip.x - b.x, tip.y - b.y, tip.z - b.z).color(glow[0], glow[1], glow[2], 0f).endVertex();
        }
    }
}
