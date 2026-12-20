package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.WinterDragonMesh;
import com.yanonami.magick.entity.WinterDragonEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Dragão do Inverno: sai do portal (cresce e avança), sopra de boca aberta com a cabeça tremendo e os
 * babados vibrando, recua escancarando a boca antes da mordida, avança fechando as mandíbulas de uma vez
 * e por fim se desfaz (encolhe).
 */
public class WinterDragonModel extends HierarchicalModel<WinterDragonEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "winter_dragon"), "main");

    private final ModelPart root, neck, head, jaw, frillR, frillL, hornR, hornL;

    public WinterDragonModel(ModelPart root)
    {
        this.root = root;
        neck = WinterDragonMesh.get(root, "neck");
        head = WinterDragonMesh.get(root, "head");
        jaw = WinterDragonMesh.get(root, "jaw");
        frillR = WinterDragonMesh.get(root, "frill_r");
        frillL = WinterDragonMesh.get(root, "frill_l");
        hornR = WinterDragonMesh.get(root, "horn_r");
        hornL = WinterDragonMesh.get(root, "horn_l");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(WinterDragonEntity dragon, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float emerge = Mth.clamp(age / WinterDragonEntity.EMERGE, 0f, 1f);
        float vanish = 1f - Mth.clamp((age - (WinterDragonEntity.LIFE - 10)) / 8f, 0f, 1f);
        float size = (1f - (1f - emerge) * (1f - emerge)) * vanish;
        neck.xScale = neck.yScale = neck.zScale = Math.max(0.01f, size);
        neck.z += (1f - emerge) * 10f;
        frillR.yRot -= Mth.sin(age * 0.9f) * 0.12f;
        frillL.yRot += Mth.sin(age * 0.9f) * 0.12f;

        if (age < WinterDragonEntity.EMERGE)
        {
            jaw.xRot = 0.3f * emerge;                                                    // rosnando ao sair
            head.xRot = -0.2f * (1f - emerge);
            return;
        }
        if (age < WinterDragonEntity.BREATH_END)
        {
            float open = Mth.clamp((age - WinterDragonEntity.EMERGE) / 4f, 0f, 1f);
            jaw.xRot = (0.75f + Mth.sin(age * 1.7f) * 0.05f) * open;
            head.xRot = -0.08f * open + Mth.sin(age * 2.1f) * 0.02f;
            head.yRot = Mth.sin(age * 1.3f) * 0.025f;
            frillR.yRot -= Mth.sin(age * 2.5f) * 0.15f;
            frillL.yRot += Mth.sin(age * 2.5f) * 0.15f;
            return;
        }
        float windUp = Mth.clamp((age - WinterDragonEntity.BREATH_END) / (WinterDragonEntity.SNAP - WinterDragonEntity.BREATH_END - 1f), 0f, 1f);
        if (age < WinterDragonEntity.SNAP)
        {
            jaw.xRot = 0.75f + 0.45f * windUp;                                           // escancara
            head.xRot = -0.25f * windUp;
            neck.z += 3f * windUp;                                                        // recua
            hornR.xRot += 0.15f * windUp;
            hornL.xRot += 0.15f * windUp;
            return;
        }
        float snap = Mth.clamp((age - WinterDragonEntity.SNAP) / 2f, 0f, 1f);
        float back = Mth.clamp((age - WinterDragonEntity.SNAP - 4) / 8f, 0f, 1f);
        jaw.xRot = 1.2f * (1f - snap);                                                  // fecha de uma vez
        neck.z += 3f - 8f * snap + 5f * back;                                            // avança e volta
        head.xRot = 0.15f * snap * (1f - back);
    }
}
