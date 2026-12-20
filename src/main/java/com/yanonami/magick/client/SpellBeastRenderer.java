package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

/**
 * Criaturas de magia (o Tigre de Brasas, a Fênix...): não são mobs, só um modelo animado de
 * tools/Mobs.java desenhado emissivo e um pouco translúcido, com a camada de brilho por cima,
 * virado para a direção (yaw) e inclinado pelo pitch da entidade.
 */
public class SpellBeastRenderer<T extends Entity> extends EntityRenderer<T>
{
    private final EntityModel<T> model;
    private final ResourceLocation texture, glow;
    private final float scale, alpha, pivot;
    /** Sólido: desenhado com a luz do lugar e sem transparência (pedra, madeira); senão, emissivo e translúcido (fogo, gelo). */
    protected boolean solid;

    public SpellBeastRenderer(EntityRendererProvider.Context context, EntityModel<T> model, String id, float scale, float alpha)
    {
        this(context, model, id, scale, alpha, 1.501f);
    }

    /** pivot: altura no modelo (em blocos do modelo, 24 px = 1.5) que fica na posição da entidade e em volta da qual ele gira. */
    public SpellBeastRenderer(EntityRendererProvider.Context context, EntityModel<T> model, String id, float scale, float alpha, float pivot)
    {
        super(context);
        this.model = model;
        this.texture = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + ".png");
        this.glow = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + "_glow.png");
        this.scale = scale;
        this.alpha = alpha;
        this.pivot = pivot;
        this.shadowRadius = 0f;
    }

    @Override
    public void render(T entity, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        pose.pushPose();
        float y = Mth.rotLerp(partialTick, entity.yRotO, entity.getYRot());
        float pitch = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());
        pose.mulPose(Axis.YP.rotationDegrees(180f - y));
        pose.mulPose(Axis.XP.rotationDegrees(-pitch));
        pose.scale(-scale, -scale, scale);
        pose.translate(0, -pivot, 0);
        model.setupAnim(entity, 0, 0, entity.tickCount + partialTick, 0, pitch);
        if (solid)
            model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(texture)), light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        else
            model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucentEmissive(texture)), LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, alpha);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(glow)), LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        pose.popPose();
        super.render(entity, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity)
    {
        return texture;
    }
}
