package com.yanonami.magick.client.theater;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.ForbiddenRenderers;
import com.yanonami.magick.theater.PompomEntity;
import com.yanonami.magick.theater.TessalothEntity;
import net.minecraft.client.Minecraft;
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

import static com.yanonami.magick.client.theater.TheaterPropRenderer.quad;
import static com.yanonami.magick.theater.TessalothEntity.*;

/** Tessaloth (bem maior que o modelo) e os quatro fios da cruz até os ganchos da Pompom. */
public class TessalothRenderer extends EntityRenderer<TessalothEntity>
{
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/tessaloth.png"),
            GLOW = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/tessaloth_glow.png");
    static final float SCALE = 3.2f;
    static final ResourceLocation CURTAIN = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/theater_curtain.png");
    /** Onde fica a cortina em relação ao meio do palco, a meia largura e a altura. */
    static final float CURTAIN_Z = 12.5f, CURTAIN_HALF = 17, CURTAIN_HEIGHT = 20;
    private static final float[] THREAD = {0.86f, 0.8f, 1f}, THREAD_END = {0.7f, 0.45f, 0.9f};

    private final TessalothModel model;

    public TessalothRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        model = new TessalothModel(context.bakeLayer(TessalothModel.LAYER));
        shadowRadius = 0;
    }

    @Override
    public void render(TessalothEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partial, body = e.getYRot(), st = e.stageTime(partial);
        Vec3 at = e.getPosition(partial);
        // Sobe do fosso e, ao cair, afunda nele.
        float sink = switch (e.stage())
        {
            case RISE -> {
                float k = 1 - Mth.clamp(st / RISE_TICKS, 0, 1);
                yield -16 * k * k;
            }
            case FALL -> {
                float k = Mth.clamp(st / FALL_TICKS, 0, 1);
                yield -20 * k * k;
            }
            default -> 0;
        };
        PompomEntity puppet = e.puppet();
        model.puppetLift = 0;
        if (puppet != null)
        {
            Vec3 d = puppet.getPosition(partial).subtract(at);
            model.puppetYaw = Mth.wrapDegrees((float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90f - body);
            model.puppetDistance = (float) d.horizontalDistance();
            model.puppetLift = puppet.onGround() ? 0 : 1;
        }
        model.stageT = st;
        model.gestureT = e.gestureTime(partial);
        float headYaw = 0, pitch = 0;
        var camera = Minecraft.getInstance().getCameraEntity();
        if (camera != null)
        {
            Vec3 d = camera.getEyePosition(partial).subtract(at.add(0, 12 + sink, 0));
            headYaw = Mth.wrapDegrees((float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90f - body);
            pitch = (float) (-Mth.atan2(d.y, d.horizontalDistance()) * Mth.RAD_TO_DEG);
        }
        boolean gone = e.stage() == FALL && st > FALL_TICKS;
        pose.pushPose();
        pose.translate(0, sink, 0);
        pose.mulPose(Axis.YP.rotationDegrees(180 - body));
        pose.scale(-SCALE, -SCALE, SCALE);
        pose.translate(0, -1.501f, 0);
        model.setupAnim(e, 0, 0, age, headYaw, pitch);
        if (!gone)
        {
            int lit = LightTexture.pack(Math.max(9, LightTexture.block(light)), LightTexture.sky(light));
            model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), lit, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            if (model.hatInHand)
            {
                model.renderHatInHand(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), lit, OverlayTexture.NO_OVERLAY);
                model.renderHatInHand(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
            }
        }
        pose.popPose();

        // Os fios: de cada ponta da cruz até o gancho da Pompom (rompidos quando ele cai).
        Vec3[] hooks = puppet == null || e.stage() == FALL ? null : PompomRenderer.HOOKS.get(puppet.getId());
        if (hooks != null)
            for (int i = 0; i < hooks.length; i++)
            {
                PoseStack world = new PoseStack();
                world.translate(0, sink, 0);
                world.mulPose(Axis.YP.rotationDegrees(180 - body));
                world.scale(-SCALE, -SCALE, SCALE);
                world.translate(0, -1.501f, 0);
                model.toControl(world, i);
                Vector3f p = world.last().pose().transformPosition(new Vector3f());
                Vec3 from = new Vec3(p.x, p.y, p.z), to = hooks[i].subtract(at);
                ForbiddenRenderers.beam(pose, buffers, from, to, 0.025f, THREAD, THREAD_END, 0.85f);
            }
        curtains(e, partial, at, pose, buffers);
        super.render(e, yaw, partial, pose, buffers, light);
    }

    /** As duas metades da cortina na boca do palco: fechadas na subida, correm para os lados na abertura. */
    private static void curtains(TessalothEntity e, float partial, Vec3 at, PoseStack pose, MultiBufferSource buffers)
    {
        float open = e.curtains(partial);
        Vec3 c = e.stageCenter().subtract(at);
        pose.pushPose();
        pose.translate(c.x, c.y - 0.5, c.z + CURTAIN_Z);
        for (int s : new int[] {-1, 1})
        {
            float inner = s * Mth.lerp(open * open * (3 - 2 * open), 0, CURTAIN_HALF - 2.5f), outer = s * CURTAIN_HALF;
            float sway = (1 - open) * Mth.sin((e.tickCount + partial) * 0.05f + s) * 0.15f;
            float x0 = Math.min(inner, outer), x1 = Math.max(inner, outer);
            // A textura se repete a cada 4 blocos; aberta, a cortina fica franzida (as dobras se apertam).
            float folds = CURTAIN_HALF / 4f;
            quad(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(CURTAIN)), x0 + sway, 0, x1, CURTAIN_HEIGHT, 0, 0, folds, 1, LightTexture.pack(12, 15), 0.9f);
        }
        pose.popPose();
    }

    @Override
    public boolean shouldRender(TessalothEntity e, net.minecraft.client.renderer.culling.Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(TessalothEntity e)
    {
        return TEXTURE;
    }
}
