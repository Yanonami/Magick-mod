package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.Magick;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Livro de magias que abre e folheia, usado na animação em primeira pessoa.
 * Mesma ideia do livro da mesa de encantamento, mas com capas grossas.
 * A lombada fica no eixo Y; fechado, o livro se estende para +X e abre para os lados (eixo Z).
 */
public class SpellbookOpenModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "spellbook_open"), "main");

    private final ModelPart leftLid;
    private final ModelPart rightLid;
    private final ModelPart seam;
    private final ModelPart leftPages;
    private final ModelPart rightPages;
    private final ModelPart flipPage1;
    private final ModelPart flipPage2;

    public SpellbookOpenModel(ModelPart root)
    {
        leftLid = root.getChild("left_lid");
        rightLid = root.getChild("right_lid");
        seam = root.getChild("seam");
        leftPages = root.getChild("left_pages");
        rightPages = root.getChild("right_pages");
        flipPage1 = root.getChild("flip_page1");
        flipPage2 = root.getChild("flip_page2");
    }

    public static LayerDefinition createLayer()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("left_lid", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-6f, -5f, -0.5f, 6f, 10f, 1f), PartPose.offset(0f, 0f, -1.5f));
        root.addOrReplaceChild("right_lid", CubeListBuilder.create().texOffs(0, 0)
                .addBox(0f, -5f, -0.5f, 6f, 10f, 1f), PartPose.offset(0f, 0f, 1.5f));
        root.addOrReplaceChild("seam", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2f, -5f, -0.5f, 4f, 10f, 1f), PartPose.rotation(0f, Mth.HALF_PI, 0f));
        root.addOrReplaceChild("left_pages", CubeListBuilder.create().texOffs(0, 0)
                .addBox(0f, -4.5f, -1f, 5.5f, 9f, 1f), PartPose.ZERO);
        root.addOrReplaceChild("right_pages", CubeListBuilder.create().texOffs(0, 0)
                .addBox(0f, -4.5f, 0f, 5.5f, 9f, 1f), PartPose.ZERO);
        root.addOrReplaceChild("flip_page1", CubeListBuilder.create().texOffs(0, 12)
                .addBox(0f, -4.5f, 0f, 5.5f, 9f, 0.005f), PartPose.ZERO);
        root.addOrReplaceChild("flip_page2", CubeListBuilder.create().texOffs(0, 12)
                .addBox(0f, -4.5f, 0f, 5.5f, 9f, 0.005f), PartPose.ZERO);
        return LayerDefinition.create(mesh, 32, 32);
    }

    /**
     * @param open  0 = fechado, 1 = aberto
     * @param flip1 posição da primeira folha virando (0 = do lado esquerdo, 1 = do lado direito)
     * @param flip2 posição da segunda folha virando
     */
    public void setupAnim(float open, float flip1, float flip2)
    {
        float angle = 1.2f * open;
        leftLid.yRot = Mth.PI + angle;
        rightLid.yRot = -angle;
        leftPages.yRot = angle;
        rightPages.yRot = -angle;
        flipPage1.yRot = angle - angle * 2f * flip1;
        flipPage2.yRot = angle - angle * 2f * flip2;
        float spread = Mth.sin(angle);
        leftPages.x = spread;
        rightPages.x = spread;
        flipPage1.x = spread;
        flipPage2.x = spread;
    }

    /**
     * Leva o PoseStack para o espaço da folha direita, onde a face de dentro (virada para a
     * folha esquerda) fica em z = 0, x de 0 a 5,5 a partir da lombada e y de -4,5 a 4,5 (em pixels).
     */
    public void translateToRightPage(PoseStack pose)
    {
        rightPages.translateAndRotate(pose);
    }

    public void renderCover(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b)
    {
        leftLid.render(pose, buffer, light, overlay, r, g, b, 1f);
        rightLid.render(pose, buffer, light, overlay, r, g, b, 1f);
        seam.render(pose, buffer, light, overlay, r, g, b, 1f);
    }

    /** As folhas, tingidas com a cor do papel (a do elemento da página selecionada, ou branco). */
    public void renderPages(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b)
    {
        leftPages.render(pose, buffer, light, overlay, r, g, b, 1f);
        rightPages.render(pose, buffer, light, overlay, r, g, b, 1f);
        flipPage1.render(pose, buffer, light, overlay, r, g, b, 1f);
        flipPage2.render(pose, buffer, light, overlay, r, g, b, 1f);
    }
}
