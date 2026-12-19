package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.MossColossusMesh;
import com.yanonami.magick.entity.MossColossusEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Colosso Musgoso. Animações: anda apoiado nos punhos, como um gorila enorme (braços e pernas
 * alternados), o tronco corcunda balança pesado, o olho do ombro olha em volta e pisca, as
 * folhas e os cipós balançam. Pancada: ergue os dois punhos e esmaga. Pedregulho: arranca a pedra
 * com a mão de mármore e arremessa por cima. Espinhos: soca o chão com o punho de rocha. Olhar
 * Petrificante: recua o tronco, abre os braços e o olho cresce e treme. Despertar: empina e ruge
 * batendo no peito.
 */
public class MossColossusModel extends HierarchicalModel<MossColossusEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "moss_colossus"), "main");

    private final ModelPart root, body, eye, rightArm, rightForearm, leftArm, leftForearm, rightLeg, leftLeg, heldRock;
    private final ModelPart[] vines = new ModelPart[3];

    public MossColossusModel(ModelPart root)
    {
        this.root = root;
        body = MossColossusMesh.get(root, "body");
        eye = MossColossusMesh.get(root, "eye");
        rightArm = MossColossusMesh.get(root, "right_arm");
        rightForearm = MossColossusMesh.get(root, "right_forearm");
        leftArm = MossColossusMesh.get(root, "left_arm");
        leftForearm = MossColossusMesh.get(root, "left_forearm");
        rightLeg = MossColossusMesh.get(root, "right_leg");
        leftLeg = MossColossusMesh.get(root, "left_leg");
        heldRock = MossColossusMesh.get(root, "held_rock");
        for (int i = 0; i < 3; i++)
            vines[i] = MossColossusMesh.get(root, "vine" + i);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(MossColossusEntity colossus, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.45f;
        float amount = Math.min(limbSwingAmount, 1f);
        heldRock.visible = false;

        // Andar apoiado nos punhos.
        rightArm.xRot = Mth.cos(walk) * 0.45f * amount;
        leftArm.xRot = -Mth.cos(walk) * 0.45f * amount;
        rightLeg.xRot = -Mth.cos(walk) * 0.5f * amount;
        leftLeg.xRot = Mth.cos(walk) * 0.5f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 1.2f * amount - Mth.sin(age * 0.04f) * 0.4f;
        body.zRot = Mth.sin(walk) * 0.06f * amount;
        rightArm.y = body.y - 10f;
        leftArm.y = body.y - 10f;

        // O olho olha em volta e pisca de vez em quando.
        eye.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.5f;
        eye.xRot = headPitch * Mth.DEG_TO_RAD * 0.5f;
        if (Mth.sin(age * 0.05f) > 0.985f)
            eye.yScale = 0.15f;
        for (int i = 0; i < 3; i++)
            vines[i].xRot = Mth.sin(age * 0.08f + i * 1.3f) * 0.12f - 0.3f * amount;

        // Pancada dupla: ergue os punhos e esmaga.
        if (attackTime > 0f)
        {
            float lift = attackTime < 0.4f ? attackTime / 0.4f : 0f;
            float slam = attackTime >= 0.4f ? Mth.sin((attackTime - 0.4f) / 0.6f * Mth.PI) : 0f;
            rightArm.xRot = leftArm.xRot = -2.7f * lift - 1.0f * slam;
            rightForearm.xRot = leftForearm.xRot = -0.4f * lift;
            body.xRot -= 0.35f * lift - 0.2f * slam;
            body.y -= 3f * lift;
        }

        // Pedregulho: arranca com a mão de mármore e arremessa por cima.
        float toss = colossus.throwAnim(age);
        if (toss > 0f)
        {
            heldRock.visible = toss < 0.66f;
            float grab = toss < 0.3f ? Mth.sin(toss / 0.3f * Mth.HALF_PI) : 0f;
            float raise = toss >= 0.3f && toss < 0.66f ? (toss - 0.3f) / 0.36f : 0f;
            float hurl = toss >= 0.66f ? Mth.sin((toss - 0.66f) / 0.34f * Mth.PI) : 0f;
            leftArm.xRot = 0.3f * grab - 3.0f * raise - 1.2f * hurl;
            leftForearm.xRot = -0.6f * raise;
            body.xRot += 0.15f * grab - 0.3f * raise + 0.25f * hurl;
            body.yRot = -0.3f * raise + 0.3f * hurl;
        }

        // Espinhos: soca o chão com o punho de rocha.
        float punch = colossus.spikesAnim(age);
        if (punch > 0f)
        {
            float up = punch < 0.4f ? punch / 0.4f : 0f;
            float down = punch >= 0.4f ? Mth.sin((punch - 0.4f) / 0.6f * Mth.PI) : 0f;
            rightArm.xRot = -2.4f * up + 0.3f * down;
            rightArm.y -= 4f * up;
            body.xRot += 0.2f * down;
            body.zRot -= 0.15f * down;
        }

        // Olhar Petrificante: recua, abre os braços, o olho cresce e treme.
        float gaze = colossus.gazeAnim(age);
        if (gaze > 0f)
        {
            float g = Math.min(gaze * 3f, 1f) * (gaze > 0.9f ? (1f - gaze) / 0.1f : 1f);
            body.xRot -= 0.3f * g;
            rightArm.zRot = 0.6f * g;
            leftArm.zRot = -0.6f * g;
            float grow = 1f + 0.45f * g;
            eye.xScale = eye.yScale = eye.zScale = grow;
            eye.xRot += Mth.sin(age * 2.1f) * 0.04f * g;
            eye.yRot += Mth.sin(age * 1.7f) * 0.04f * g;
        }

        // Despertar: empina e bate no peito, rugindo.
        float roar = colossus.awakenAnim(age);
        if (roar > 0f)
        {
            float r = Mth.sin(roar * Mth.PI);
            body.xRot -= 0.6f * r;
            body.y -= 4f * r;
            float beat = Math.abs(Mth.sin(age * 0.9f));
            rightArm.xRot = -1.6f * r - 0.5f * beat * r;
            leftArm.xRot = -1.6f * r - 0.5f * (1f - beat) * r;
            rightArm.zRot = -0.5f * r;
            leftArm.zRot = 0.5f * r;
            rightArm.y -= 6f * r;
            leftArm.y -= 6f * r;
        }
    }
}
