package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.InkBlobMesh;
import com.yanonami.magick.entity.InkBlobEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Borrão. Animações: anda aos saltinhos esticando e achatando como gelatina, o topo balança
 * atrasado (inércia) e, para atacar, ele estica para a frente e volta.
 */
public class InkBlobModel extends HierarchicalModel<InkBlobEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ink_blob"), "main");

    private final ModelPart root, body, top;

    public InkBlobModel(ModelPart root)
    {
        this.root = root;
        body = InkBlobMesh.get(root, "body");
        top = InkBlobMesh.get(root, "top");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(InkBlobEntity blob, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float amount = Math.min(limbSwingAmount * 1.5f, 1f);
        float hop = Mth.sin(limbSwing * 1.1f);
        float idle = Mth.sin(age * 0.12f) * 0.04f;
        body.yScale = 1f + hop * 0.22f * amount + idle;
        body.xScale = body.zScale = 1f - hop * 0.12f * amount - idle * 0.5f;
        body.y -= Math.max(0f, hop) * 2.5f * amount;
        body.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.5f;
        top.zRot = Mth.sin(age * 0.15f) * 0.1f + Mth.cos(limbSwing * 1.1f - 0.8f) * 0.15f * amount;
        top.xRot = Mth.cos(age * 0.11f) * 0.08f;
        if (attackTime > 0f)
        {
            float lunge = Mth.sin(attackTime * Mth.PI);
            body.zScale += 0.45f * lunge;
            body.yScale -= 0.2f * lunge;
            body.z -= 2f * lunge;
        }
    }
}
