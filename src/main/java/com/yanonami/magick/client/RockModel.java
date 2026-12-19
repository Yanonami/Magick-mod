package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Random;

/** Rochas irregulares das magias de Terra: um bloco central com lascas encaixadas em ângulos aleatórios. */
public final class RockModel
{
    private RockModel() {}

    /** A textura do bloco (a mesma das partículas dele: grama vira terra, etc.). */
    public static TextureAtlasSprite sprite(BlockState state)
    {
        return Minecraft.getInstance().getBlockRenderer().getBlockModel(state).getParticleIcon();
    }

    /** Rocha centrada na origem, com o tamanho "size". A mesma "seed" dá sempre a mesma rocha. */
    public static void draw(PoseStack pose, VertexConsumer buffer, TextureAtlasSprite sprite, float size, long seed, int light)
    {
        Random random = new Random(seed);
        float h = size / 2;
        BoxDrawer.box(pose, buffer, -h, -h * 0.8f, -h * 0.9f, h, h * 0.8f, h * 0.9f, sprite, 1f, 1f, 1f, light);
        for (int i = 0; i < 4; i++)
        {
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360f));
            pose.mulPose(Axis.ZP.rotationDegrees(random.nextFloat() * 360f));
            pose.translate(size * 0.28f, 0, 0);
            float shade = 0.8f + random.nextFloat() * 0.2f;
            BoxDrawer.cube(pose, buffer, size * (0.45f + random.nextFloat() * 0.25f), sprite, shade, shade, shade, light);
            pose.popPose();
        }
    }
}
