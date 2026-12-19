package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.FrogWandererMesh;
import com.yanonami.magick.entity.FrogWandererEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Andarilho Sapo. Animações: anda aos pulinhos (pernas de sapo empurrando, manto esvoaçando para
 * trás), papo inflando e esvaziando, pisca os olhos, olha em volta; quando briga, a katana sai das
 * costas para a mão e ele fica em guarda; corte de espada com o corpo girando; no pulo longo ele
 * agacha e se estica no ar; na língua, ergue a cabeça e o papo estufa.
 */
public class FrogWandererModel extends HierarchicalModel<FrogWandererEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "frog_wanderer"), "main");

    private final ModelPart root, body, cloak, head, rightEye, leftEye, throat, rightArm, leftArm, handSword, backSword, rightLeg, leftLeg;

    public FrogWandererModel(ModelPart root)
    {
        this.root = root;
        body = FrogWandererMesh.get(root, "body");
        cloak = FrogWandererMesh.get(root, "cloak");
        head = FrogWandererMesh.get(root, "head");
        rightEye = FrogWandererMesh.get(root, "right_eye");
        leftEye = FrogWandererMesh.get(root, "left_eye");
        throat = FrogWandererMesh.get(root, "throat");
        rightArm = FrogWandererMesh.get(root, "right_arm");
        leftArm = FrogWandererMesh.get(root, "left_arm");
        handSword = FrogWandererMesh.get(root, "hand_sword");
        backSword = FrogWandererMesh.get(root, "back_sword");
        rightLeg = FrogWandererMesh.get(root, "right_leg");
        leftLeg = FrogWandererMesh.get(root, "left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(FrogWandererEntity frog, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.7f;
        float amount = Math.min(limbSwingAmount * 1.3f, 1f);
        float hop = Math.abs(Mth.sin(walk));

        // Pulinhos: corpo sobe e desce, pernas empurram, braços balançam.
        body.y -= hop * 1.6f * amount;
        body.xRot = 0.12f * amount;
        rightLeg.xRot = Mth.sin(walk) * 0.9f * amount;
        leftLeg.xRot = -Mth.sin(walk) * 0.9f * amount;
        rightLeg.y -= hop * 1.2f * amount;
        leftLeg.y -= hop * 1.2f * amount;
        rightArm.xRot = -Mth.sin(walk) * 0.6f * amount;
        leftArm.xRot = Mth.sin(walk) * 0.6f * amount;
        float idle = Mth.sin(age * 0.08f);
        rightArm.zRot = 0.1f + idle * 0.04f;
        leftArm.zRot = -0.1f - idle * 0.04f;

        // Manto esvoaçando.
        cloak.xRot = 0.05f + amount * 0.25f + hop * 0.15f * amount + Mth.sin(age * 0.11f) * 0.04f;

        // Cabeça, papo e piscadas.
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        float puff = Mth.sin(age * 0.18f);
        puff = puff > 0f ? puff * puff : 0f;
        throat.zScale = 1f + puff * 0.9f;
        throat.xScale = 1f + puff * 0.3f;
        throat.yScale = 1f + puff * 0.4f;
        if ((age + frog.getId() * 13) % 85 < 3)
            rightEye.yScale = leftEye.yScale = 0.2f;

        // Katana: nas costas passeando, na mão (em guarda) brigando.
        boolean fighting = frog.isAggressive();
        handSword.visible = fighting;
        backSword.visible = !fighting;
        if (fighting)
        {
            rightArm.xRot = rightArm.xRot * 0.5f - 0.7f;
            rightArm.yRot = -0.2f;
            leftArm.xRot = leftArm.xRot * 0.5f - 0.4f;
            leftArm.yRot = 0.4f;
            body.xRot += 0.1f;
        }

        // Corte.
        if (attackTime > 0f)
        {
            float swing = Mth.sin(attackTime * Mth.PI);
            float twist = Mth.sin(Mth.sqrt(attackTime) * Mth.TWO_PI);
            rightArm.xRot = -0.7f - swing * 1.6f;
            rightArm.yRot = -0.2f + twist * 0.9f;
            body.yRot = twist * 0.35f;
        }

        // Pulo longo: agacha, estica no ar e pousa.
        float leap = frog.leapAnim(age);
        if (leap > 0f)
        {
            float crouch = leap < 0.15f ? leap / 0.15f : Math.max(0f, 1f - (leap - 0.15f) / 0.1f);
            float stretch = leap > 0.15f ? Mth.sin(Math.min((leap - 0.15f) / 0.7f, 1f) * Mth.PI) : 0f;
            body.y += crouch * 2.5f;
            rightLeg.xRot += 1.1f * stretch;
            leftLeg.xRot += 1.1f * stretch;
            rightArm.xRot -= 1.2f * stretch;
            leftArm.xRot -= 1.2f * stretch;
            body.xRot += 0.35f * stretch;
            cloak.xRot += 0.6f * stretch;
        }

        // Língua: cabeça para cima e papo estufado.
        float tongue = frog.tongueAnim(age);
        if (tongue > 0f)
        {
            head.xRot -= 0.25f * tongue;
            throat.zScale += tongue * 0.6f;
        }
    }
}
