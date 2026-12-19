package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.CanineSisterMesh;
import com.yanonami.magick.entity.CanineSisterEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Irmã Canina. Animações: anda saltitando com o hábito balançando, as orelhas mexendo, o rabo
 * abanando (mais rápido quando anda), o véu esvoaçando e os bracinhos pendendo; o sininho balança
 * na mão. Morde avançando a cabeça; toca o sino erguendo a patinha e sacudindo; na bênção, ergue
 * as duas patinhas e inclina a cabeça.
 */
public class CanineSisterModel extends HierarchicalModel<CanineSisterEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "canine_sister"), "main");

    private final ModelPart root, skirt, body, head, veil, rightEar, leftEar, rightArm, leftArm, bell, tail;

    public CanineSisterModel(ModelPart root)
    {
        this.root = root;
        skirt = CanineSisterMesh.get(root, "skirt");
        body = CanineSisterMesh.get(root, "body");
        head = CanineSisterMesh.get(root, "head");
        veil = CanineSisterMesh.get(root, "veil");
        rightEar = CanineSisterMesh.get(root, "right_ear");
        leftEar = CanineSisterMesh.get(root, "left_ear");
        rightArm = CanineSisterMesh.get(root, "right_arm");
        leftArm = CanineSisterMesh.get(root, "left_arm");
        bell = CanineSisterMesh.get(root, "bell");
        tail = CanineSisterMesh.get(root, "tail");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(CanineSisterEntity sister, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 1.1f;
        float amount = Math.min(limbSwingAmount * 1.3f, 1f);

        // Saltitando: o hábito balança de um lado para o outro.
        float hop = Math.abs(Mth.sin(walk)) * 1.3f * amount;
        body.y -= hop;
        skirt.y -= hop * 0.6f;
        skirt.zRot = Mth.sin(walk) * 0.08f * amount;
        skirt.xRot = Mth.cos(walk * 2f) * 0.04f * amount;
        body.zRot = Mth.sin(walk) * 0.06f * amount + Mth.sin(age * 0.05f) * 0.02f;
        rightArm.xRot = Mth.cos(walk) * 0.6f * amount;
        leftArm.xRot = -Mth.cos(walk) * 0.6f * amount;
        rightArm.zRot = 0.08f;
        leftArm.zRot = -0.08f;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        head.zRot = Mth.sin(age * 0.04f) * 0.06f;
        rightEar.zRot += Mth.sin(age * 0.13f) * 0.08f - hop * 0.12f;
        leftEar.zRot -= Mth.sin(age * 0.13f + 1f) * 0.08f - hop * 0.12f;
        veil.xRot = 0.08f + 0.3f * amount + Mth.sin(age * 0.12f) * 0.05f;
        tail.yRot = Mth.sin(age * (0.3f + 0.5f * amount)) * 0.5f;
        bell.zRot = Mth.sin(age * 0.2f) * 0.15f + Mth.sin(walk) * 0.3f * amount;

        // Mordida: avança a cabeça.
        if (attackTime > 0f)
        {
            float bite = Mth.sin(attackTime * Mth.PI);
            head.z -= 2.5f * bite;
            head.xRot += 0.4f * bite;
            body.xRot = 0.25f * bite;
        }

        // Toca o sino: ergue a patinha e sacode.
        float ring = sister.bellAnim(age);
        if (ring > 0f)
        {
            float up = Mth.sin(Math.min(ring * 3f, 1f) * Mth.HALF_PI) * (ring > 0.8f ? (1f - ring) / 0.2f : 1f);
            rightArm.xRot = Mth.lerp(up, rightArm.xRot, -2.6f) + Mth.sin(age * 1.6f) * 0.25f * up;
            bell.zRot = Mth.sin(age * 1.8f) * 0.7f * up;
            head.xRot -= 0.3f * up;
            rightEar.zRot -= 0.3f * up;
            leftEar.zRot += 0.3f * up;
        }

        // Bênção: as duas patinhas para o alto, cabeça inclinada.
        float bless = sister.blessAnim(age);
        if (bless > 0f)
        {
            float up = Mth.sin(bless * Mth.PI);
            rightArm.xRot = -2.8f * up;
            leftArm.xRot = -2.8f * up;
            rightArm.zRot += 0.3f * up;
            leftArm.zRot -= 0.3f * up;
            head.zRot += 0.35f * up;
            tail.yRot = Mth.sin(age * 1.2f) * 0.7f;
            body.y -= Math.abs(Mth.sin(bless * Mth.PI * 3f)) * 1.5f;
        }
    }
}
