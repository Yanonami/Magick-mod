package com.yanonami.magick.client.arcana;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumMap;
import java.util.Map;

/** Desenha o demônio da Arcana gigante, com o modelo do elemento dele, olhando para o jogador. */
public class ArcanaDemonRenderer extends EntityRenderer<ArcanaDemonEntity>
{
    public static final float SCALE = 4f;

    private record Look(DemonModel model, ResourceLocation texture, ResourceLocation glow, float scale) {}

    private final Map<Arcana, Look> looks = new EnumMap<>(Arcana.class);

    public ArcanaDemonRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        shadowRadius = 0;
        Look ember = look(new EmberDemonModel(context.bakeLayer(EmberDemonModel.LAYER)), "ember_demon", SCALE);
        for (Arcana a : Arcana.values())
            looks.put(a, ember);
        looks.put(Arcana.ABYSSAL, look(new WaterDemonModel(context.bakeLayer(WaterDemonModel.LAYER)), "water_demon", 4.2f));
        looks.put(Arcana.STONEBORN, look(new EarthDemonModel(context.bakeLayer(EarthDemonModel.LAYER)), "earth_demon", 4.4f));
        looks.put(Arcana.THUNDERBLOOD, look(new LightningDemonModel(context.bakeLayer(LightningDemonModel.LAYER)), "lightning_demon", 5f));
        looks.put(Arcana.WINTERSOUL, look(new IceDemonModel(context.bakeLayer(IceDemonModel.LAYER)), "ice_demon", 3.6f));
        looks.put(Arcana.VOIDHEIR, look(new GravityDemonModel(context.bakeLayer(GravityDemonModel.LAYER)), "gravity_demon", 4.2f));
        looks.put(Arcana.CRIMSON, look(new DeathDemonModel(context.bakeLayer(DeathDemonModel.LAYER)), "death_demon", 4.2f));
        looks.put(Arcana.ROOTKIN, look(new NatureDemonModel(context.bakeLayer(NatureDemonModel.LAYER)), "nature_demon", 3.3f));
        looks.put(Arcana.SUNBLOOD, look(new LightDemonModel(context.bakeLayer(LightDemonModel.LAYER)), "light_demon", 5f));
        looks.put(Arcana.WINDBORN, look(new AirDemonModel(context.bakeLayer(AirDemonModel.LAYER)), "air_demon", 5f));
    }

    private static Look look(DemonModel model, String id, float scale)
    {
        return new Look(model, ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + ".png"),
                ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + "_glow.png"), scale);
    }

    @Override
    public void render(ArcanaDemonEntity demon, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        Look look = looks.get(demon.arcana());
        float bodyYaw = demon.getYRot();
        float headYaw = 0, headPitch = 0;
        Player player = Minecraft.getInstance().player;
        if (player != null)
        {
            Vec3 eye = player.getEyePosition(partialTick);
            Vec3 head = demon.position().add(0, 14, 0);
            Vec3 d = eye.subtract(head);
            float toward = (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90f;
            headYaw = Mth.wrapDegrees(toward - bodyYaw);
            headPitch = (float) (-Mth.atan2(d.y, Math.hypot(d.x, d.z)) * Mth.RAD_TO_DEG);
        }
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(180f - bodyYaw));
        pose.scale(-look.scale, -look.scale, look.scale);
        pose.translate(0, -1.501f, 0);
        look.model.setupAnim(demon, 0, 0, demon.tickCount + partialTick, headYaw, headPitch);
        int lit = LightTexture.pack(Math.max(6, LightTexture.block(light)), LightTexture.sky(light));
        look.model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(look.texture)), lit, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        look.model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(look.glow)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        pose.popPose();
        super.render(demon, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public boolean shouldRender(ArcanaDemonEntity demon, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(ArcanaDemonEntity demon)
    {
        return looks.get(demon.arcana()).texture;
    }
}
