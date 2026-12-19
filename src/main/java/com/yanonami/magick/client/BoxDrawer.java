package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/** Desenha caixas 3D com texturas de blocos (atlas de blocos), para os modelos dos feitiços. */
public final class BoxDrawer
{
    private BoxDrawer() {}

    public static RenderType renderType()
    {
        return RenderType.entityCutoutNoCull(InventoryMenu.BLOCK_ATLAS);
    }

    /** Textura de bloco do Minecraft, por exemplo "block/oak_log". */
    public static TextureAtlasSprite sprite(String minecraftTexture)
    {
        return Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(ResourceLocation.fromNamespaceAndPath("minecraft", minecraftTexture));
    }

    /** Caixa de (x0, y0, z0) a (x1, y1, z1), com a textura inteira em cada face e a cor multiplicada. */
    public static void box(PoseStack pose, VertexConsumer buffer, float x0, float y0, float z0, float x1, float y1, float z1,
                           TextureAtlasSprite sprite, float r, float g, float b, int light)
    {
        box(pose, buffer, x0, y0, z0, x1, y1, z1, sprite.getU0(), sprite.getU1(), sprite.getV0(), sprite.getV1(), r, g, b, light);
    }

    /** Caixa com um pedaço (u0..u1, v0..v1) de uma textura qualquer em cada face. */
    public static void box(PoseStack pose, VertexConsumer buffer, float x0, float y0, float z0, float x1, float y1, float z1,
                           float u0, float u1, float v0, float v1, float r, float g, float b, int light)
    {
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        // baixo, cima
        quad(buffer, m, n, 0, -1, 0, x0, y0, z1, x1, y0, z1, x1, y0, z0, x0, y0, z0, u0, u1, v0, v1, r, g, b, light);
        quad(buffer, m, n, 0, 1, 0, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1, u0, u1, v0, v1, r, g, b, light);
        // norte, sul
        quad(buffer, m, n, 0, 0, -1, x1, y0, z0, x0, y0, z0, x0, y1, z0, x1, y1, z0, u0, u1, v0, v1, r, g, b, light);
        quad(buffer, m, n, 0, 0, 1, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, u0, u1, v0, v1, r, g, b, light);
        // oeste, leste
        quad(buffer, m, n, -1, 0, 0, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, u0, u1, v0, v1, r, g, b, light);
        quad(buffer, m, n, 1, 0, 0, x1, y0, z1, x1, y0, z0, x1, y1, z0, x1, y1, z1, u0, u1, v0, v1, r, g, b, light);
    }

    /** Caixa centralizada em x e z, saindo de y = 0 para cima. */
    public static void column(PoseStack pose, VertexConsumer buffer, float width, float height,
                              TextureAtlasSprite sprite, float r, float g, float b, int light)
    {
        float h = width / 2;
        box(pose, buffer, -h, 0, -h, h, height, h, sprite, r, g, b, light);
    }

    /** Cubo centralizado na origem. */
    public static void cube(PoseStack pose, VertexConsumer buffer, float size,
                            TextureAtlasSprite sprite, float r, float g, float b, int light)
    {
        float h = size / 2;
        box(pose, buffer, -h, -h, -h, h, h, h, sprite, r, g, b, light);
    }

    /** Quatro cantos em ordem: baixo-esquerda, baixo-direita, cima-direita, cima-esquerda. */
    private static void quad(VertexConsumer buffer, Matrix4f m, Matrix3f n, float nx, float ny, float nz,
                             float ax, float ay, float az, float bx, float by, float bz,
                             float cx, float cy, float cz, float dx, float dy, float dz,
                             float u0, float u1, float v0, float v1, float r, float g, float b, int light)
    {
        vertex(buffer, m, n, ax, ay, az, u0, v1, nx, ny, nz, r, g, b, light);
        vertex(buffer, m, n, bx, by, bz, u1, v1, nx, ny, nz, r, g, b, light);
        vertex(buffer, m, n, cx, cy, cz, u1, v0, nx, ny, nz, r, g, b, light);
        vertex(buffer, m, n, dx, dy, dz, u0, v0, nx, ny, nz, r, g, b, light);
    }

    private static void vertex(VertexConsumer buffer, Matrix4f m, Matrix3f n, float x, float y, float z,
                               float u, float v, float nx, float ny, float nz, float r, float g, float b, int light)
    {
        buffer.vertex(m, x, y, z).color(r, g, b, 1f).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light).normal(n, nx, ny, nz).endVertex();
    }
}
