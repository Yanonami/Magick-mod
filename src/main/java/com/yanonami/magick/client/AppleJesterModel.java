package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.AppleJesterMesh;
import com.yanonami.magick.entity.AppleJesterEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Bobo Maçã. Animações: anda saltitando e balançando de um lado para o outro, as pontas do chapéu
 * pulam e os guizos balançam, e faz malabares sem parar com três maçãs que giram na frente dele
 * (as mãos acompanham). Tapa com o braço direito; arremessa uma maçã por cima do ombro; dá uma
 * cambalhota para trás depois de bater (ou ao sumir e reaparecer).
 */
public class AppleJesterModel extends HierarchicalModel<AppleJesterEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "apple_jester"), "main");

    private final ModelPart root, body, head, hatRight, hatLeft, bellRight, bellLeft, rightArm, leftArm, rightLeg, leftLeg;
    private final ModelPart[] juggle = new ModelPart[3];

    public AppleJesterModel(ModelPart root)
    {
        this.root = root;
        body = AppleJesterMesh.get(root, "body");
        head = AppleJesterMesh.get(root, "head");
        hatRight = AppleJesterMesh.get(root, "hat_right");
        hatLeft = AppleJesterMesh.get(root, "hat_left");
        bellRight = AppleJesterMesh.get(root, "bell_right");
        bellLeft = AppleJesterMesh.get(root, "bell_left");
        rightArm = AppleJesterMesh.get(root, "right_arm");
        leftArm = AppleJesterMesh.get(root, "left_arm");
        rightLeg = AppleJesterMesh.get(root, "right_leg");
        leftLeg = AppleJesterMesh.get(root, "left_leg");
        for (int i = 0; i < 3; i++)
            juggle[i] = AppleJesterMesh.get(root, "juggle" + i);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(AppleJesterEntity jester, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 1.2f;
        float amount = Math.min(limbSwingAmount * 1.3f, 1f);

        float hop = Math.abs(Mth.sin(walk)) * 1.6f * amount;
        rightLeg.xRot = Mth.cos(walk) * 1.0f * amount;
        leftLeg.xRot = -Mth.cos(walk) * 1.0f * amount;
        body.y -= hop;
        rightLeg.y -= hop;
        leftLeg.y -= hop;
        body.zRot = Mth.sin(walk) * 0.15f * amount + Mth.sin(age * 0.1f) * 0.05f;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        head.zRot = Mth.sin(age * 0.12f) * 0.1f;

        // Chapéu e guizos pulando.
        hatRight.zRot += Mth.sin(age * 0.2f + walk) * 0.15f + hop * 0.12f;
        hatLeft.zRot -= Mth.sin(age * 0.2f + walk + 1f) * 0.15f + hop * 0.12f;
        bellRight.zRot = Mth.sin(age * 0.5f) * 0.5f;
        bellLeft.zRot = Mth.sin(age * 0.5f + 1.5f) * 0.5f;

        // Malabares: três maçãs girando na frente, as mãos acompanhando.
        float p = age * 0.16f;
        for (int i = 0; i < 3; i++)
        {
            float a = p + i * Mth.TWO_PI / 3f;
            juggle[i].x = Mth.cos(a) * 3.2f;
            juggle[i].y = 11f - Math.abs(Mth.sin(a)) * 8f - hop;
            juggle[i].z = -5f;
            juggle[i].xRot = a * 2f;
        }
        rightArm.xRot = -1.1f + Mth.sin(p * 2f) * 0.25f;
        leftArm.xRot = -1.1f - Mth.sin(p * 2f) * 0.25f;
        rightArm.zRot = 0.2f;
        leftArm.zRot = -0.2f;

        // Tapa.
        if (attackTime > 0f)
        {
            float slap = Mth.sin(attackTime * Mth.PI);
            rightArm.xRot = -1.1f - 1.2f * slap;
            rightArm.yRot = -0.8f * slap;
            body.yRot = -0.4f * slap;
        }

        // Arremesso por cima do ombro (uma maçã sai da roda).
        float toss = jester.throwAnim(age);
        if (toss > 0f)
        {
            float t = Mth.sin(toss * Mth.PI);
            rightArm.xRot = -2.8f * t;
            juggle[0].visible = false;
        }

        // Cambalhota para trás.
        float flip = jester.flipAnim(age);
        if (flip > 0f)
        {
            body.xRot = -Mth.TWO_PI * flip;
            body.y -= Mth.sin(flip * Mth.PI) * 5f;
            rightLeg.xRot = leftLeg.xRot = -1.4f * Mth.sin(flip * Mth.PI);
            rightLeg.y -= Mth.sin(flip * Mth.PI) * 5f;
            leftLeg.y -= Mth.sin(flip * Mth.PI) * 5f;
            for (ModelPart j : juggle)
                j.visible = false;
        }
    }
}
