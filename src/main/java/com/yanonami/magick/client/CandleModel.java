package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;

/**
 * Vela 3D do feitiço Fogo, desenhada com caixas e texturas de blocos: corpo de cera, pavio, chama
 * dupla tremulando e, derretendo, poça de cera na base e gotas escorrendo pelos lados.
 * A origem é o pé da vela, no chão.
 */
public final class CandleModel
{
    /** Cera: textura lisa e clara (concreto branco), tingida com a cor de cada vela. */
    private static final String WAX = "block/white_concrete";
    /** Vermelha, laranja, amarela e branca. */
    private static final float[][] WAX_TINT = {
            {0.85f, 0.24f, 0.2f}, {0.95f, 0.55f, 0.18f}, {0.98f, 0.82f, 0.3f}, {0.98f, 0.94f, 0.86f}};
    public static final float FULL_HEIGHT = 0.5f;
    private static final float WIDTH = 0.16f;

    private CandleModel() {}

    /**
     * @param melt  0 = vela inteira, 1 = derretida
     * @param age   tempo em ticks (para a chama tremer)
     * @param flash 0..1, brilho de "prestes a explodir"
     */
    public static void draw(PoseStack pose, MultiBufferSource buffers, int color, float melt, float age, float flash, int light)
    {
        VertexConsumer buffer = buffers.getBuffer(BoxDrawer.renderType());
        TextureAtlasSprite wax = BoxDrawer.sprite(WAX);
        float[] tint = WAX_TINT[color];
        float bright = 1f + flash * 0.6f;
        float r = Math.min(1f, tint[0] * bright), g = Math.min(1f, tint[1] * bright), b = Math.min(1f, tint[2] * bright);
        int lit = flash > 0 ? LightTexture.FULL_BRIGHT : light;

        float height = FULL_HEIGHT * (1f - melt * 0.85f);
        float half = WIDTH / 2 * (1f + melt * 0.25f); // a base "espalha" ao derreter
        // Corpo de cera.
        BoxDrawer.box(pose, buffer, -half, 0, -half, half, height, half, wax, r, g, b, lit);
        // Poça de cera crescendo na base.
        if (melt > 0)
        {
            float puddle = half + 0.02f + melt * 0.17f;
            BoxDrawer.box(pose, buffer, -puddle, 0, -puddle, puddle, 0.015f + melt * 0.02f, puddle, wax, r * 0.9f, g * 0.9f, b * 0.9f, lit);
            // Gotas escorrendo por dois lados, compridas conforme derrete.
            float drip = Math.min(height, melt * height * 1.2f);
            BoxDrawer.box(pose, buffer, half - 0.005f, height - drip, -0.03f, half + 0.025f, height, 0.01f, wax, r, g, b, lit);
            BoxDrawer.box(pose, buffer, -0.02f, height - drip * 0.7f, -half - 0.025f, 0.02f, height, -half + 0.005f, wax, r, g, b, lit);
        }
        // Pavio.
        TextureAtlasSprite wick = BoxDrawer.sprite("block/black_wool");
        BoxDrawer.box(pose, buffer, -0.012f, height, -0.012f, 0.012f, height + 0.06f, 0.012f, wick, 1f, 1f, 1f, lit);

        // Chama: duas placas cruzadas com a textura de fogo, tremendo e crescendo antes de explodir.
        TextureAtlasSprite fire = BoxDrawer.sprite("block/fire_0");
        float flicker = 1f + 0.12f * Mth.sin(age * 1.7f) + 0.06f * Mth.sin(age * 3.1f);
        float fh = 0.17f * flicker * (1f + flash * 0.8f);
        float fw = 0.07f * (1f + flash * 0.5f);
        pose.pushPose();
        pose.translate(0, height + 0.03f, 0);
        pose.mulPose(Axis.YP.rotationDegrees(age * 4f));
        for (int i = 0; i < 2; i++)
        {
            BoxDrawer.box(pose, buffer, -fw, 0, -0.001f, fw, fh, 0.001f, fire, 1f, 1f, 1f, LightTexture.FULL_BRIGHT);
            pose.mulPose(Axis.YP.rotationDegrees(90));
        }
        pose.popPose();
    }
}
