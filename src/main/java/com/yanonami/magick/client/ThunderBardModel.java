package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.ThunderBardMesh;
import com.yanonami.magick.entity.ThunderBardEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Bardo Trovejante (dracônico). Animações: anda pesado nas pernas de fera, ombros balançando, o
 * rabo varrendo de um lado para o outro, os panos do cinto balançando; segura o alaúde-machado
 * atravessado, dedilhando sem parar, e a mandíbula mexe como se cantarolasse. Pancada: ergue o
 * alaúde como um machado e desce. Acorde Elétrico: puxa o braço e desce num acorde forte, rugindo.
 * Balada da Tempestade: inclina para trás com a cabeça erguida, tocando rápido. "Bis!": ergue o
 * alaúde acima da cabeça e ruge.
 */
public class ThunderBardModel extends HierarchicalModel<ThunderBardEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "thunder_bard"), "main");

    private final ModelPart root, body, head, jaw, tail, tailTip, clothFront, clothBack, lute;
    private final ModelPart rightArm, rightForearm, leftArm, leftForearm, rightLeg, leftLeg, rightShin, leftShin;

    public ThunderBardModel(ModelPart root)
    {
        this.root = root;
        body = ThunderBardMesh.get(root, "body");
        head = ThunderBardMesh.get(root, "head");
        jaw = ThunderBardMesh.get(root, "jaw");
        tail = ThunderBardMesh.get(root, "tail");
        tailTip = ThunderBardMesh.get(root, "tail_tip");
        clothFront = ThunderBardMesh.get(root, "cloth_front");
        clothBack = ThunderBardMesh.get(root, "cloth_back");
        lute = ThunderBardMesh.get(root, "lute");
        rightArm = ThunderBardMesh.get(root, "right_arm");
        rightForearm = ThunderBardMesh.get(root, "right_forearm");
        leftArm = ThunderBardMesh.get(root, "left_arm");
        leftForearm = ThunderBardMesh.get(root, "left_forearm");
        rightLeg = ThunderBardMesh.get(root, "right_leg");
        leftLeg = ThunderBardMesh.get(root, "left_leg");
        rightShin = ThunderBardMesh.get(root, "right_shin");
        leftShin = ThunderBardMesh.get(root, "left_shin");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(ThunderBardEntity bard, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.6f;
        float amount = Math.min(limbSwingAmount, 1f);
        boolean encore = bard.isEncore();

        // Passo pesado de fera.
        rightLeg.xRot = Mth.cos(walk) * 0.7f * amount;
        leftLeg.xRot = -Mth.cos(walk) * 0.7f * amount;
        rightShin.xRot += Math.max(0f, Mth.sin(walk)) * 0.5f * amount;
        leftShin.xRot += Math.max(0f, -Mth.sin(walk)) * 0.5f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 0.9f * amount - Mth.sin(age * 0.06f) * 0.3f;
        body.zRot = Mth.sin(walk) * 0.06f * amount;
        body.yRot = Mth.sin(walk) * 0.1f * amount;
        body.xRot = 0.08f;
        tail.yRot = Mth.sin(age * 0.07f + walk * 0.5f) * 0.35f;
        tailTip.yRot = Mth.sin(age * 0.07f + walk * 0.5f - 0.8f) * 0.4f;
        tail.xRot += Mth.sin(age * 0.05f) * 0.05f;
        clothFront.xRot = -Mth.cos(walk) * 0.25f * amount - 0.1f * amount;
        clothBack.xRot = 0.15f + 0.3f * amount + Mth.sin(age * 0.12f) * 0.05f;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD - 0.08f;
        float open = Math.max(0f, Mth.sin(age * 0.2f)) * 0.12f; // cantarolando

        // Segurando o alaúde e dedilhando.
        float strum = encore ? 1.4f : 0.9f;
        leftArm.xRot = -0.7f;
        leftArm.yRot = 0.45f;
        leftForearm.xRot = -0.6f;
        rightArm.xRot = -0.35f;
        rightArm.yRot = -0.25f;
        rightForearm.xRot = -0.7f + Mth.sin(age * strum) * 0.18f;
        lute.zRot += Mth.sin(age * 0.07f) * 0.03f;

        // Pancada: ergue o alaúde como machado e desce.
        if (attackTime > 0f)
        {
            float lift = attackTime < 0.35f ? attackTime / 0.35f : 0f;
            float chop = attackTime >= 0.35f ? Mth.sin((attackTime - 0.35f) / 0.65f * Mth.PI) : 0f;
            lute.xRot = -1.8f * lift + 1.0f * chop;
            lute.y -= 8f * lift;
            lute.z -= 4f * chop;
            rightArm.xRot = -2.8f * lift - 1.1f * chop;
            leftArm.xRot = -2.6f * lift - 1.0f * chop;
            rightForearm.xRot = leftForearm.xRot = -0.3f;
            body.xRot += -0.2f * lift + 0.3f * chop;
            open = Math.max(open, 0.5f * chop);
        }

        // Acorde Elétrico: puxa o braço e desce num acorde, rugindo.
        float chord = bard.chordAnim(age);
        if (chord > 0f)
        {
            float back = chord < 0.35f ? chord / 0.35f : 0f;
            float hit = chord >= 0.35f ? Mth.sin((chord - 0.35f) / 0.65f * Mth.PI) : 0f;
            rightArm.xRot = -0.35f - 1.5f * back + 0.5f * hit;
            rightArm.zRot = -0.5f * back;
            rightForearm.xRot = -0.7f - 0.4f * back + 0.5f * hit;
            body.xRot += -0.12f * back + 0.15f * hit;
            head.xRot -= 0.3f * hit;
            open = Math.max(open, 0.7f * hit);
        }

        // Balada da Tempestade: inclina para trás tocando rápido.
        float ballad = bard.balladAnim(age);
        if (ballad > 0f)
        {
            float b = Math.min(ballad * 4f, 1f) * (ballad > 0.9f ? (1f - ballad) / 0.1f : 1f);
            body.xRot -= 0.3f * b;
            head.xRot -= 0.5f * b;
            rightForearm.xRot += Mth.sin(age * 2.6f) * 0.35f * b;
            lute.zRot += 0.2f * b;
            tail.xRot -= 0.3f * b;
            open = Math.max(open, (0.4f + Mth.sin(age * 0.8f) * 0.2f) * b);
        }

        // "Bis!": alaúde acima da cabeça e um rugido.
        float bow = bard.encoreAnim(age);
        if (bow > 0f)
        {
            float b = Mth.sin(bow * Mth.PI);
            rightArm.xRot = Mth.lerp(b, rightArm.xRot, -3.0f);
            leftArm.xRot = Mth.lerp(b, leftArm.xRot, -3.0f);
            rightForearm.xRot = leftForearm.xRot = Mth.lerp(b, -0.6f, 0f);
            lute.y -= 14f * b;
            lute.xRot = -0.3f * b;
            head.xRot -= 0.6f * b;
            body.xRot -= 0.2f * b;
            open = Math.max(open, 0.9f * b);
        }
        jaw.xRot = open;
    }
}
