package com.yanonami.magick.client.theater;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.theater.PompomEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;

/**
 * A Pompom (cresce até {@link PompomEntity#BIG} na virada). Guarda em {@link #HOOKS} onde ficam os ganchos dos fios
 * no mundo, para o Tessaloth desenhar os fios até eles.
 */
public class PompomRenderer extends EntityRenderer<PompomEntity>
{
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/pompom.png"),
            GLOW = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/pompom_glow.png");
    /** id da Pompom -> os quatro ganchos no mundo (do último quadro desenhado). */
    static final Map<Integer, Vec3[]> HOOKS = new HashMap<>();

    private final PompomModel model;

    public PompomRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        model = new PompomModel(context.bakeLayer(PompomModel.LAYER));
        shadowRadius = 1.2f;
    }

    @Override
    public void render(PompomEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partial, body = Mth.rotLerp(partial, e.yBodyRotO, e.yBodyRot);
        float s = 1 + (PompomEntity.BIG - 1) * e.turned(age);
        model.tongueReach = 0;
        float tongue = e.attackTime(PompomEntity.TONGUE, age);
        if (tongue > PompomEntity.TONGUE_OUT && tongue < PompomEntity.TONGUE_CHOMP)
        {
            // A língua vai da boca até a ponta sincronizada (ela está de frente para o alvo), em unidades do modelo.
            Vec3 d = e.aim().subtract(e.mouth());
            model.tongueReach = (float) d.length() * 16 / s;
            model.tonguePitch = (float) Math.atan2(-d.y, Math.max(0.01, d.horizontalDistance()));
        }
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(180 - body));
        pose.scale(-s, -s, s);
        pose.translate(0, -1.501f, 0);
        model.setupAnim(e, 0, 0, age, 0, 0);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), light, OverlayTexture.pack(0f, e.hurtTime > 0 || e.deathTime > 0), 1, 1, 1, 1);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        pose.popPose();

        // Os ganchos no mundo: os mesmos passos acima, a partir da posição da Pompom.
        Vec3 at = e.getPosition(partial);
        Vec3[] hooks = new Vec3[PompomModel.HOOKS.length];
        for (int i = 0; i < hooks.length; i++)
        {
            PoseStack world = new PoseStack();
            world.mulPose(Axis.YP.rotationDegrees(180 - body));
            world.scale(-s, -s, s);
            world.translate(0, -1.501f, 0);
            model.toHook(world, i);
            Vector3f p = world.last().pose().transformPosition(new Vector3f());
            hooks[i] = at.add(p.x, p.y, p.z);
        }
        if (HOOKS.size() > 32)
            HOOKS.clear();
        HOOKS.put(e.getId(), hooks);
        super.render(e, yaw, partial, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(PompomEntity e)
    {
        return TEXTURE;
    }
}
