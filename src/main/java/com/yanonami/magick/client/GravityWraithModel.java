package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.GravityWraithMesh;
import com.yanonami.magick.entity.GravityWraithEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Espírito encapuzado: a cauda ondula, os braços pendem balançando enquanto ele gira em volta do mago,
 * esticam para a frente com as garras no mergulho e agarram a presa por cima ao possuí-la.
 */
public class GravityWraithModel extends HierarchicalModel<GravityWraithEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "gravity_wraith"), "main");

    private final ModelPart root, body, head, lower, tail, tip, rightArm, leftArm;

    public GravityWraithModel(ModelPart root)
    {
        this.root = root;
        body = GravityWraithMesh.get(root, "body");
        head = GravityWraithMesh.get(root, "head");
        lower = GravityWraithMesh.get(root, "lower");
        tail = GravityWraithMesh.get(root, "tail");
        tip = GravityWraithMesh.get(root, "tail_tip");
        rightArm = GravityWraithMesh.get(root, "right_arm");
        leftArm = GravityWraithMesh.get(root, "left_arm");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(GravityWraithEntity wraith, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        int phase = wraith.phase();
        float wave = age * 0.35f;
        lower.xRot = Mth.sin(wave) * 0.25f;
        tail.xRot = Mth.sin(wave - 0.9f) * 0.35f;
        tip.xRot = Mth.sin(wave - 1.8f) * 0.45f;
        lower.zRot = Mth.cos(wave * 0.7f) * 0.15f;
        tail.zRot = Mth.cos(wave * 0.7f - 0.9f) * 0.2f;
        head.zRot = Mth.sin(age * 0.11f) * 0.12f;
        if (phase == GravityWraithEntity.DIVE)
        {
            rightArm.xRot = leftArm.xRot = -1.6f;                                                   // garras à frente
            rightArm.zRot = 0.15f;
            leftArm.zRot = -0.15f;
            lower.xRot = tail.xRot = 0.35f;
            tip.xRot = 0.5f;
        }
        else if (phase == GravityWraithEntity.POSSESS)
        {
            rightArm.xRot = leftArm.xRot = -2.4f + Mth.sin(age * 0.8f) * 0.15f;                    // agarrando por cima
            rightArm.zRot = 0.5f;
            leftArm.zRot = -0.5f;
            head.xRot = 0.5f;
            body.xRot = 0.3f;
        }
        else
        {
            rightArm.xRot = Mth.sin(age * 0.2f) * 0.3f - 0.2f;
            leftArm.xRot = -Mth.sin(age * 0.2f) * 0.3f - 0.2f;
            rightArm.zRot = 0.2f;
            leftArm.zRot = -0.2f;
        }
    }
}
