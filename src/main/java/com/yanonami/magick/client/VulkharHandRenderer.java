package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.VulkharHandMesh;
import com.yanonami.magick.entity.VulkharHandEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.VulkharHandEntity.*;

/**
 * Mão de Vulkhar: a fenda em brasa no alto (marca de runas virada para baixo), o braço acorrentado
 * descendo dela em gomos até o chão, a mão abrindo as garras e fechando depois do golpe, e a marca
 * de fogo no chão.
 */
public class VulkharHandRenderer extends EntityRenderer<VulkharHandEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "vulkhar_hand"), "main");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/vulkhar_hand.png"),
            GLOW = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/vulkhar_hand_glow.png");
    private static final float SCALE = 2.5f, ARM = 34 / 16f * SCALE, RIFT_Y = HEIGHT + 56 / 16f * SCALE;
    private static final float[] DEEP = EnergyShapes.rgb(0x8A1A08), MID = EnergyShapes.rgb(0xFF6A10), BRIGHT = EnergyShapes.rgb(0xFFD070);

    private final Model model;

    public VulkharHandRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        model = new Model(context.bakeLayer(LAYER));
    }

    static class Model extends HierarchicalModel<VulkharHandEntity>
    {
        final ModelPart root, cuff, hand;
        final ModelPart[] fingers = new ModelPart[5];

        Model(ModelPart root)
        {
            this.root = root;
            cuff = VulkharHandMesh.get(root, "cuff");
            hand = VulkharHandMesh.get(root, "hand");
            for (int i = 0; i < 5; i++)
                fingers[i] = VulkharHandMesh.get(root, "finger" + i);
        }

        @Override
        public ModelPart root()
        {
            return root;
        }

        @Override
        public void setupAnim(VulkharHandEntity e, float a, float b, float age, float c, float d)
        {
            root.getAllParts().forEach(ModelPart::resetPose);
            // Abre as garras descendo, crava, e fecha apertando o chão.
            float open = Mth.clamp((age - RIFT) / 6f, 0f, 1f) * (1f - Mth.clamp((age - SMASH) / 4f, 0f, 1f));
            float grip = Mth.clamp((age - SMASH - 2) / (GRIP - SMASH - 2), 0f, 1f) * (1f - Mth.clamp((age - RISE - 4) / 8f, 0f, 1f));
            float[][] dir = {{-1, -1}, {1, -1}, {-1, 1}, {1, 1}, {0, -1.3f}};
            for (int i = 0; i < 5; i++)
            {
                float k = open * 0.75f - grip * 0.55f;
                fingers[i].xRot += -dir[i][1] * k;
                fingers[i].zRot += dir[i][0] * k;
            }
            hand.y += Mth.sin(age * 2.2f) * 0.3f * grip;
        }
    }

    @Override
    public boolean shouldRender(VulkharHandEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(VulkharHandEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        float fade = 1f - Mth.clamp((age - LIFE + 6) / 6f, 0f, 1f);
        // Marca no chão e a fenda no alto.
        pose.pushPose();
        pose.translate(0, 0.03, 0);
        float mark = Mth.clamp(age / 6f, 0f, 1f) * (1f - Mth.clamp((age - SMASH - 6) / 14f, 0f, 1f));
        RuneMark.draw(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), RADIUS, age, mark,
                Mth.clamp(age / SMASH, 0f, 1f), DEEP, MID, BRIGHT);
        pose.popPose();
        pose.pushPose();
        pose.translate(0, RIFT_Y, 0);
        float rift = Mth.clamp(age / 8f, 0f, 1f) * fade;
        RuneMark.draw(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 3.2f, age, rift, 1f, DEEP, MID, BRIGHT);
        pose.popPose();

        float drop = drop(age);
        if (drop < RIFT_Y - 0.5f)
        {
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(180f - e.getYRot()));
            pose.translate(0, drop, 0);
            pose.scale(-SCALE, -SCALE, SCALE);
            pose.translate(0, -1.501f, 0);
            model.setupAnim(e, 0, 0, age, 0, 0);
            draw(pose, buffers);
            // Gomos do braço subindo até a fenda (sem grilhão nem mão).
            model.hand.visible = false;
            model.cuff.visible = false;
            for (int k = 1; k <= 4 && drop + 56 / 16f * SCALE + (k - 1) * ARM < RIFT_Y; k++)
            {
                pose.translate(0, -34 / 16f, 0);
                draw(pose, buffers);
            }
            model.hand.visible = true;
            model.cuff.visible = true;
            pose.popPose();
        }
        super.render(e, yaw, partialTick, pose, buffers, light);
    }

    private void draw(PoseStack pose, MultiBufferSource buffers)
    {
        int lit = LightTexture.pack(12, 12);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), lit, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(VulkharHandEntity e)
    {
        return TEXTURE;
    }
}
