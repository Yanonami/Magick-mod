package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.FirePatronMesh;
import com.yanonami.magick.entity.FirePatronEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Patrono do Fogo, um gorila. Animações: anda de quatro apoiado nos nós dos dedos, braço e perna
 * opostos juntos, os ombros rolando de um lado para o outro e a cabeça balançando; o rabo ondula em
 * "S". Pancada: ergue os dois punhos e esmurra o chão. Bola de fogo: chicoteia o rabo por cima da
 * cabeça. Salto: agacha e salta de braços para a frente. Rugido: fica de pé nas patas de trás e
 * bate no peito. Caído: encolhido, respirando devagar.
 */
public class FirePatronModel extends HierarchicalModel<FirePatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "fire_patron"), "main");

    /** Inclinação do tronco em repouso (de quatro). */
    private static final float LEAN = 1.05f;

    private final ModelPart root, body, head, rightArm, leftArm, rightForearm, leftForearm, rightLeg, leftLeg, rightShin, leftShin;
    private final ModelPart[] tail = new ModelPart[6];
    private final ModelPart tailTip;

    public FirePatronModel(ModelPart root)
    {
        this.root = root;
        body = FirePatronMesh.get(root, "body");
        head = FirePatronMesh.get(root, "head");
        rightArm = FirePatronMesh.get(root, "right_arm");
        leftArm = FirePatronMesh.get(root, "left_arm");
        rightForearm = FirePatronMesh.get(root, "right_forearm");
        leftForearm = FirePatronMesh.get(root, "left_forearm");
        rightLeg = FirePatronMesh.get(root, "right_leg");
        leftLeg = FirePatronMesh.get(root, "left_leg");
        rightShin = FirePatronMesh.get(root, "right_shin");
        leftShin = FirePatronMesh.get(root, "left_shin");
        for (int i = 0; i < tail.length; i++)
            tail[i] = FirePatronMesh.get(root, "tail" + i);
        tailTip = FirePatronMesh.get(root, "tail_tip");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    /** Leva cabeça e braços junto com o tronco quando ele se ergue ou abaixa (ângulo e altura do tronco). */
    private void followBody(float angle, float lift)
    {
        // Ombro no espaço do tronco: (0, -12, -1).
        float dy = (-12f * Mth.cos(angle) + Mth.sin(angle)) - (-12f * Mth.cos(LEAN) + Mth.sin(LEAN));
        float dz = (-12f * Mth.sin(angle) - Mth.cos(angle)) - (-12f * Mth.sin(LEAN) - Mth.cos(LEAN));
        head.y += dy + lift;
        head.z += dz;
        rightArm.y += dy + lift;
        leftArm.y += dy + lift;
        rightArm.z += dz;
        leftArm.z += dz;
    }

    @Override
    public void setupAnim(FirePatronEntity patron, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.55f;
        float amount = Math.min(limbSwingAmount, 1f);
        float breath = Mth.sin(age * 0.08f);

        if (patron.isFallen())
        {
            // Encolhido no chão, respirando devagar; o rabo caído.
            float slow = Mth.sin(age * 0.04f);
            head.xRot = 0.5f;
            rightForearm.xRot = leftForearm.xRot = -0.9f;
            body.y -= slow * 0.3f;
            for (int i = 1; i < tail.length; i++)
                tail[i].xRot *= 0.2f;
            return;
        }

        float angle = LEAN, lift = 0f;

        // Andar de gorila: braço e perna opostos juntos, nos nós dos dedos.
        float swing = Mth.cos(walk);
        rightArm.xRot = swing * 0.6f * amount;
        leftArm.xRot = -swing * 0.6f * amount;
        rightForearm.xRot = -Math.max(0f, Mth.sin(walk)) * 0.7f * amount;
        leftForearm.xRot = -Math.max(0f, -Mth.sin(walk)) * 0.7f * amount;
        rightLeg.xRot += -swing * 0.55f * amount;
        leftLeg.xRot += swing * 0.55f * amount;
        body.zRot = Mth.sin(walk) * 0.08f * amount;
        body.yRot = Mth.sin(walk) * 0.07f * amount;
        lift -= Math.abs(Mth.sin(walk)) * 0.8f * amount;
        lift += breath * 0.3f;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD + Mth.sin(walk * 2f) * 0.05f * amount;

        // Rabo em "S" ondulando.
        for (int i = 0; i < tail.length; i++)
        {
            tail[i].yRot += Mth.sin(age * 0.09f - i * 0.6f) * 0.12f;
            tail[i].xRot += Mth.sin(age * 0.07f - i * 0.5f) * 0.05f - amount * 0.04f;
        }
        tailTip.xRot += Mth.sin(age * 0.2f) * 0.15f;

        // Pancada: ergue os dois punhos e esmurra o chão.
        if (attackTime > 0f)
        {
            float up = attackTime < 0.45f ? Mth.sin(attackTime / 0.45f * Mth.HALF_PI) : 0f;
            float slam = attackTime >= 0.45f ? Mth.sin((attackTime - 0.45f) / 0.55f * Mth.PI) : 0f;
            angle -= 0.5f * up;
            rightArm.xRot = -2.6f * up - 0.3f * slam;
            leftArm.xRot = -2.6f * up - 0.3f * slam;
            rightForearm.xRot = leftForearm.xRot = -0.5f * up;
            head.xRot -= 0.3f * up;
        }

        // Bola de fogo: o rabo chicoteia por cima da cabeça.
        float whip = patron.fireballAnim(age);
        if (whip > 0f)
        {
            float w = Mth.sin(whip * Mth.PI);
            for (int i = 1; i < tail.length; i++)
                tail[i].xRot += 0.25f * w;
            tailTip.xRot += 0.6f * w;
            angle += 0.1f * w;
            head.xRot -= 0.25f * w;
        }

        // Salto: agacha e salta de braços para a frente.
        float leap = patron.leapAnim(age);
        if (leap > 0f)
        {
            float crouch = leap < 0.25f ? leap / 0.25f : 0f;
            float air = leap >= 0.25f ? Mth.sin((leap - 0.25f) / 0.75f * Mth.PI) : 0f;
            lift += 2f * crouch;
            angle -= 0.2f * air;
            rightArm.xRot = -0.3f * crouch - 1.6f * air;
            leftArm.xRot = -0.3f * crouch - 1.6f * air;
            rightLeg.xRot += 0.7f * air;
            leftLeg.xRot += 0.7f * air;
            head.xRot -= 0.3f * air;
        }

        // Rugido: de pé nas patas de trás, batendo no peito.
        float roar = patron.roarAnim(age);
        if (roar > 0f)
        {
            float r = Math.min(roar * 4f, 1f) * (roar > 0.85f ? (1f - roar) / 0.15f : 1f);
            angle -= 0.75f * r;
            head.xRot -= 0.6f * r;
            float beat = Mth.sin(age * 1.4f);
            rightArm.xRot = Mth.lerp(r, rightArm.xRot, -1.3f + beat * 0.35f);
            leftArm.xRot = Mth.lerp(r, leftArm.xRot, -1.3f - beat * 0.35f);
            rightArm.zRot += 0.4f * r;
            leftArm.zRot -= 0.4f * r;
            rightForearm.xRot = Mth.lerp(r, rightForearm.xRot, -1.2f);
            leftForearm.xRot = Mth.lerp(r, leftForearm.xRot, -1.2f);
            rightArm.yRot = 0.5f * r;
            leftArm.yRot = -0.5f * r;
            rightLeg.xRot += 0.35f * r;
            leftLeg.xRot += 0.35f * r;
        }

        body.xRot = angle;
        body.y += lift;
        followBody(angle, lift);
    }
}
