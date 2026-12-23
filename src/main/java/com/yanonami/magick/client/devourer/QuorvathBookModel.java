package com.yanonami.magick.client.devourer;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.QuorvathBookMesh;
import com.yanonami.magick.devourer.QuorvathEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** O grimório no chão: as capas respiram, uma folha vira sozinha de tempos em tempos e a mascarazinha vigia flutuando. */
public class QuorvathBookModel extends HierarchicalModel<QuorvathEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "quorvath_book"), "main");
    private static final int FLIP = 80;

    private final ModelPart root, coverL, coverR, page, mask, ribbon;

    public QuorvathBookModel(ModelPart root)
    {
        this.root = root;
        coverL = QuorvathBookMesh.get(root, "cover_l");
        coverR = QuorvathBookMesh.get(root, "cover_r");
        page = QuorvathBookMesh.get(root, "page");
        mask = QuorvathBookMesh.get(root, "mask");
        ribbon = QuorvathBookMesh.get(root, "ribbon");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(QuorvathEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float breath = Mth.sin(age * 0.07f) * 0.05f;
        coverL.zRot -= breath;
        coverR.zRot += breath;
        // A folha sai da direita, passa por cima e deita na esquerda (giro em z, em FLIP ticks; depois descansa).
        float k = (age % (FLIP * 2)) / FLIP;
        float turn = k < 1 ? k * k * (3 - 2 * k) : 1;
        page.zRot = -Mth.PI * turn;
        page.y -= Mth.sin(turn * Mth.PI) * 0.5f;
        page.visible = k < 1;
        mask.y += Mth.sin(age * 0.1f) * 1.2f;
        mask.yRot = Mth.sin(age * 0.03f) * 0.6f;
        ribbon.xRot += Mth.sin(age * 0.08f) * 0.1f;
    }
}
