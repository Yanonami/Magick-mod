package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.TitanFistEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

import static com.yanonami.magick.client.SeismicRiftRenderer.*;
import static com.yanonami.magick.entity.TitanFistEntity.*;

/**
 * Punho do Titã, todo em blocos de pedra: braço em gomos tortos, pulso, palma, quatro dedos e polegar
 * que fecham (no gancho e no esmagamento) e abrem (no alto); entulho em volta do buraco; e a marca de
 * terra no chão enquanto ele treme.
 */
public class TitanFistRenderer extends EntityRenderer<TitanFistEntity>
{
    private static final float[] WHITE = {1f, 1f, 1f}, DARK = {0.8f, 0.78f, 0.75f};
    private static final float[] DEEP = EnergyShapes.rgb(0x8A5A20), GLOW = EnergyShapes.rgb(0xE0A040), PALE = EnergyShapes.rgb(0xFFF0C8);

    public TitanFistRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(TitanFistEntity fist, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(TitanFistEntity fist, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = fist.tickCount + partialTick;
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-fist.getYRot()));
        // Marca no chão.
        pose.pushPose();
        pose.translate(0, 0.03, 0);
        float mark = Mth.clamp(age / 6f, 0f, 1f) * (1f - Mth.clamp((age - SMASH - 4) / 12f, 0f, 1f));
        RuneMark.draw(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), SMASH_RADIUS, age, mark,
                Mth.clamp(age / SMASH, 0f, 1f), DEEP, GLOW, PALE);
        pose.popPose();

        VertexConsumer deep = buffers.getBuffer(SolidShapes.solid(DEEPSLATE)), stone = buffers.getBuffer(SolidShapes.solid(STONE)),
                tuff = buffers.getBuffer(SolidShapes.solid(TUFF));
        // Entulho em volta do buraco.
        float out = Mth.clamp((age - RUMBLE) / 4f, 0f, 1f) * (1f - Mth.clamp((age - SMASH - 10) / 10f, 0f, 1f));
        for (int i = 0; out > 0f && i < 9; i++)
        {
            float a = i * Mth.TWO_PI / 9;
            pose.pushPose();
            pose.translate(Mth.cos(a) * 1.6f, -0.2f + 0.3f * out, Mth.sin(a) * 1.6f);
            pose.mulPose(Axis.YP.rotation(a));
            pose.mulPose(Axis.ZP.rotationDegrees(25f + i * 7 % 20));
            float s = (0.5f + (i % 3) * 0.15f) * out;
            pose.scale(s, s * 0.7f, s);
            SolidShapes.cube(i % 2 == 0 ? tuff : stone, pose.last(), light, WHITE);
            pose.popPose();
        }

        // Braço: o topo fica em rise(age); 4 gomos para baixo.
        float top = rise(age);
        float lean = Mth.sin(age * 0.2f) * 2f;
        pose.pushPose();
        pose.translate(0, top - 5.4f, 0);
        pose.mulPose(Axis.ZP.rotationDegrees(lean));
        for (int k = 0; k < 4; k++)
        {
            pose.pushPose();
            pose.translate(0, 0.6f + k * 1.05f, 0);
            pose.mulPose(Axis.YP.rotationDegrees(k * 17f));
            pose.mulPose(Axis.XP.rotationDegrees((k % 2 == 0 ? 4f : -4f)));
            float w = 1.25f - k * 0.08f;
            pose.scale(w, 1.15f, w);
            SolidShapes.cube(k % 2 == 0 ? deep : stone, pose.last(), light, k % 2 == 0 ? WHITE : DARK);
            pose.popPose();
        }
        // Mão: palma virada para o jogador (+Z), dedos para cima.
        pose.translate(0, 4.6f, 0);
        boolean closed = age < UPPERCUT + 2 || age >= CLENCH;
        float curl = closed ? 1f : 1f - Mth.clamp((age - UPPERCUT - 2) / 4f, 0f, 1f);
        if (age >= CLENCH)
            curl = Mth.clamp((age - CLENCH) / 3f, 0f, 1f);
        box(pose, deep, 0, 0.45f, 0, 1.7f, 1.1f, 1.2f, light, WHITE);                           // palma
        for (int f = 0; f < 4; f++)
        {
            pose.pushPose();
            pose.translate(-0.62f + f * 0.41f, 1.0f, 0.1f);
            pose.mulPose(Axis.XP.rotationDegrees(curl * 110f));
            box(pose, f % 2 == 0 ? stone : tuff, 0, 0.45f - f % 2 * 0.05f, 0, 0.36f, 0.9f - (f == 3 ? 0.15f : 0), 0.4f, light, WHITE);
            pose.popPose();
        }
        pose.pushPose();
        pose.translate(0.95f, 0.4f, 0.2f);
        pose.mulPose(Axis.ZP.rotationDegrees(-35f + curl * 40f));
        pose.mulPose(Axis.XP.rotationDegrees(curl * 50f));
        box(pose, tuff, 0, 0.35f, 0, 0.4f, 0.75f, 0.42f, light, WHITE);                           // polegar
        pose.popPose();
        pose.popPose();
        pose.popPose();
        super.render(fist, yaw, partialTick, pose, buffers, light);
    }

    private static void box(PoseStack pose, VertexConsumer vc, float x, float y, float z, float sx, float sy, float sz, int light, float[] tint)
    {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.scale(sx, sy, sz);
        SolidShapes.cube(vc, pose.last(), light, tint);
        pose.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(TitanFistEntity fist)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
