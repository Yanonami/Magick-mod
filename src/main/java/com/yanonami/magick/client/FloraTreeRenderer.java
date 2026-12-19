package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.FloraTreeEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

/**
 * Árvore 3D do feitiço Flora: quatro troncos brotam do chão em volta do alvo, curvam-se por cima
 * dele e terminam numa copa de folhas de azaleia. Cresce do chão, fica de pé e, no fim, fica em
 * brasa, vira carvão e encolhe até sumir (as folhas queimam primeiro).
 */
public class FloraTreeRenderer extends EntityRenderer<FloraTreeEntity>
{
    private static final int TRUNKS = 4;
    /** Distância dos troncos até o centro (onde está o alvo), em blocos. */
    private static final float TRUNK_RADIUS = 0.55f;

    /** Copa: x, y, z do centro, tamanho e se é folha com flor. */
    private static final float[][] LEAVES = {
            {0f, 2.6f, 0f, 1.3f, 0},
            {0.6f, 2.4f, 0.2f, 0.8f, 1},
            {-0.55f, 2.45f, -0.3f, 0.85f, 0},
            {0.1f, 2.45f, -0.65f, 0.75f, 1},
            {-0.2f, 2.5f, 0.6f, 0.8f, 0},
            {0f, 3.15f, 0f, 0.7f, 1},
    };

    public FloraTreeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(FloraTreeEntity tree, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int light)
    {
        float age = tree.tickCount + partialTick;
        float grow = smooth(age / FloraTreeEntity.GROW_TICKS);
        float burn = Mth.clamp((age - FloraTreeEntity.BURN_START) / FloraTreeEntity.BURN_TICKS, 0f, 1f);
        float leafGrow = smooth((age - FloraTreeEntity.GROW_TICKS * 0.5f) / (FloraTreeEntity.GROW_TICKS * 0.5f));
        float leafScale = leafGrow * (1f - smooth(burn * 1.8f));
        float trunkHeight = grow * (1f - smooth((burn - 0.35f) / 0.65f));
        if (trunkHeight <= 0.001f)
            return;

        // Queimando: primeiro brasa (laranja, brilhando), depois carvão.
        float r = 1f, g = 1f, b = 1f;
        int lightUsed = light;
        if (burn > 0f)
        {
            float ember = smooth(burn / 0.3f);
            float coal = smooth((burn - 0.3f) / 0.7f);
            r = Mth.lerp(coal, Mth.lerp(ember, 1f, 1f), 0.16f);
            g = Mth.lerp(coal, Mth.lerp(ember, 1f, 0.5f), 0.11f);
            b = Mth.lerp(coal, Mth.lerp(ember, 1f, 0.2f), 0.08f);
            lightUsed = LightTexture.FULL_BRIGHT;
        }

        VertexConsumer buffer = buffers.getBuffer(BoxDrawer.renderType());
        TextureAtlasSprite log = BoxDrawer.sprite("block/oak_log");
        TextureAtlasSprite leaves = BoxDrawer.sprite("block/azalea_leaves");
        TextureAtlasSprite flowers = BoxDrawer.sprite("block/flowering_azalea_leaves");

        float s = tree.getTreeScale();
        pose.pushPose();
        pose.scale(s, s, s);
        // Giro diferente para cada árvore, para não ficarem todas iguais.
        pose.mulPose(Axis.YP.rotationDegrees(tree.getId() * 37 % 90));

        // Troncos (achatados na altura enquanto crescem, para parecer que saem do chão).
        pose.pushPose();
        pose.scale(1f, trunkHeight, 1f);
        for (int i = 0; i < TRUNKS; i++)
        {
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(45 + i * 90f));
            pose.translate(TRUNK_RADIUS, 0, 0);
            // Raiz saindo para fora, rente ao chão.
            BoxDrawer.box(pose, buffer, -0.05f, 0f, -0.08f, 0.4f, 0.16f, 0.08f, log, r, g, b, lightUsed);
            // Parte de baixo: quase reta, um pouco para fora.
            pose.mulPose(Axis.ZP.rotationDegrees(-8f));
            BoxDrawer.column(pose, buffer, 0.24f, 1.3f, log, r, g, b, lightUsed);
            // Parte de cima: curva para dentro, por cima do alvo.
            pose.translate(0, 1.3f, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(38f));
            BoxDrawer.column(pose, buffer, 0.2f, 1.25f, log, r, g, b, lightUsed);
            // Galho final.
            pose.translate(0, 1.25f, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(25f));
            BoxDrawer.column(pose, buffer, 0.14f, 0.5f, log, r, g, b, lightUsed);
            pose.popPose();
        }
        pose.popPose();

        // Copa: sobe junto com os troncos e aparece depois deles.
        if (leafScale > 0.001f)
        {
            for (float[] leaf : LEAVES)
            {
                pose.pushPose();
                pose.translate(leaf[0], leaf[1] * trunkHeight, leaf[2]);
                pose.scale(leafScale, leafScale, leafScale);
                BoxDrawer.cube(pose, buffer, leaf[3], leaf[4] > 0 ? flowers : leaves, r, g, b, lightUsed);
                pose.popPose();
            }
        }
        pose.popPose();
        super.render(tree, yaw, partialTick, pose, buffers, light);
    }

    private static float smooth(float x)
    {
        x = Mth.clamp(x, 0f, 1f);
        return x * x * (3f - 2f * x);
    }

    @Override
    public ResourceLocation getTextureLocation(FloraTreeEntity tree)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
