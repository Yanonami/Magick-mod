package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.FrostCatMesh;
import com.yanonami.magick.entity.FrostCatEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Gato Geada (siamês). Animações: anda macio e elegante nas pernas longas de quatro patas com o corpo ondulando, o rabo balança devagar
 * (e o cristal da ponta gira), as orelhas mexem, a cabeça acompanha o olhar. Arranhão com a pata da
 * frente; no hálito gélido, abaixa a cabeça, estica o pescoço e deita as orelhas; quando ganha
 * peixe, rebola de contente com o rabo em pé.
 */
public class FrostCatModel extends HierarchicalModel<FrostCatEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "frost_cat"), "main");

    private final ModelPart root, body, neck, head, rightEar, leftEar, tail, tailTip, frontRight, frontLeft, backRight, backLeft;

    public FrostCatModel(ModelPart root)
    {
        this.root = root;
        body = FrostCatMesh.get(root, "body");
        neck = FrostCatMesh.get(root, "neck");
        head = FrostCatMesh.get(root, "head");
        rightEar = FrostCatMesh.get(root, "right_ear");
        leftEar = FrostCatMesh.get(root, "left_ear");
        tail = FrostCatMesh.get(root, "tail");
        tailTip = FrostCatMesh.get(root, "tail_tip");
        frontRight = FrostCatMesh.get(root, "front_right_leg");
        frontLeft = FrostCatMesh.get(root, "front_left_leg");
        backRight = FrostCatMesh.get(root, "back_right_leg");
        backLeft = FrostCatMesh.get(root, "back_left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(FrostCatEntity cat, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.9f;
        float amount = Math.min(limbSwingAmount * 1.2f, 1f);

        frontRight.xRot = Mth.cos(walk) * 0.7f * amount;
        backLeft.xRot = Mth.cos(walk + 0.4f) * 0.7f * amount;
        frontLeft.xRot = Mth.cos(walk + Mth.PI) * 0.7f * amount;
        backRight.xRot = Mth.cos(walk + Mth.PI + 0.4f) * 0.7f * amount;
        neck.xRot += Mth.sin(walk * 2f) * 0.05f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 0.5f * amount;
        body.zRot = Mth.sin(walk) * 0.04f * amount;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot += headPitch * Mth.DEG_TO_RAD;
        rightEar.zRot = Mth.sin(age * 0.09f) * 0.06f + (Mth.sin(age * 0.37f) > 0.97f ? -0.3f : 0f);
        leftEar.zRot = -Mth.sin(age * 0.09f + 1f) * 0.06f;

        tail.xRot = 0.8f - 0.35f * amount + Mth.sin(age * 0.05f) * 0.08f;
        tail.yRot = Mth.sin(age * 0.07f) * 0.35f;
        tailTip.zRot = age * 0.05f;

        // Arranhão com a pata da frente.
        if (attackTime > 0f)
        {
            float swipe = Mth.sin(attackTime * Mth.PI);
            frontRight.xRot = -1.5f * swipe;
            frontRight.y -= 2f * swipe;
            body.xRot = -0.15f * swipe;
            head.xRot += 0.2f * swipe;
        }

        // Hálito gélido: cabeça baixa e esticada, orelhas deitadas.
        float breath = cat.breathAnim(age);
        if (breath > 0f)
        {
            float b = Math.min(breath * 5f, 1f) * (breath > 0.85f ? (1f - breath) / 0.15f : 1f);
            neck.xRot += 0.6f * b;
            head.xRot += 0.2f * b;
            head.z -= 1.5f * b;
            head.y += 0.8f * b;
            rightEar.zRot -= 0.6f * b;
            leftEar.zRot += 0.6f * b;
            rightEar.xRot = leftEar.xRot = 0.5f * b;
            body.xRot = 0.08f * b;
            tail.xRot = Mth.lerp(b, tail.xRot, 0.2f);
            head.zRot = Mth.sin(age * 1.4f) * 0.04f * b;
        }

        // Contente com o peixe: rebola, rabo em pé.
        float happy = cat.happyAnim(age);
        if (happy > 0f)
        {
            float h = Mth.sin(happy * Mth.PI);
            body.zRot = Mth.sin(age * 0.8f) * 0.2f * h;
            head.zRot = -Mth.sin(age * 0.8f) * 0.3f * h;
            tail.xRot = Mth.lerp(h, tail.xRot, -0.2f);
            tail.yRot = Mth.sin(age * 0.9f) * 0.5f * h;
        }
    }
}
