package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.ShadowMawMesh;
import com.yanonami.magick.entity.ShadowMawEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Bocarra Sombria (gorducha). Animações: galope de fera (patas da frente juntas, as de trás no contrapasso,
 * corpo balançando), cabeça baixa de caçador, a bocarra arfando entreaberta (babando brilho quando
 * caça), mordida que escancara e fecha de uma vez, bocejo/rosnado com a cabeça para cima,
 * rabo abanando e os espinhos de pelo eriçando quando ela está brava.
 */
public class ShadowMawModel extends HierarchicalModel<ShadowMawEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "shadow_maw"), "main");

    private final ModelPart root, body, ruff, spikes, head, jaw, tail, frontRight, frontLeft, backRight, backLeft;

    public ShadowMawModel(ModelPart root)
    {
        this.root = root;
        body = ShadowMawMesh.get(root, "body");
        spikes = ShadowMawMesh.get(root, "spikes");
        ruff = ShadowMawMesh.get(root, "ruff");
        head = ShadowMawMesh.get(root, "head");
        jaw = ShadowMawMesh.get(root, "jaw");
        tail = ShadowMawMesh.get(root, "tail");
        frontRight = ShadowMawMesh.get(root, "front_right_leg");
        frontLeft = ShadowMawMesh.get(root, "front_left_leg");
        backRight = ShadowMawMesh.get(root, "back_right_leg");
        backLeft = ShadowMawMesh.get(root, "back_left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(ShadowMawEntity maw, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.85f;
        float amount = Math.min(limbSwingAmount * 1.3f, 1f);
        boolean hunting = maw.isAggressive();

        // Galope.
        frontRight.xRot = Mth.cos(walk) * 1.1f * amount;
        frontLeft.xRot = Mth.cos(walk + 0.4f) * 1.1f * amount;
        backRight.xRot = Mth.cos(walk + Mth.PI) * 1.1f * amount;
        backLeft.xRot = Mth.cos(walk + Mth.PI + 0.4f) * 1.1f * amount;
        body.xRot = Mth.sin(walk) * 0.1f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 1.2f * amount - Mth.sin(age * 0.12f) * 0.25f;

        // Cabeça baixa, seguindo o olhar.
        head.xRot = 0.15f + headPitch * Mth.DEG_TO_RAD * 0.5f - body.xRot;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.7f;

        // Bocarra arfando; caçando, abre mais e treme.
        float open = 0.1f + Mth.sin(age * 0.12f) * 0.05f;
        if (hunting)
            open = 0.28f + Mth.sin(age * 0.35f) * 0.1f;
        float yawn = maw.yawnAnim(age);
        if (yawn > 0f)
        {
            float y = Mth.sin(yawn * Mth.PI);
            open = Math.max(open, 1.0f * y);
            head.xRot -= 0.6f * y;
        }
        if (attackTime > 0f)
        {
            // Escancara e fecha num estalo.
            float bite = attackTime < 0.6f ? Mth.sin(attackTime / 0.6f * Mth.HALF_PI) : 1f - (attackTime - 0.6f) / 0.4f * 1.2f;
            open = Math.max(0f, 1.15f * bite);
            head.xRot += 0.3f * Mth.sin(attackTime * Mth.PI);
            body.xRot += 0.15f * Mth.sin(attackTime * Mth.PI);
        }
        jaw.xRot = open;

        // Rabo e espinhos.
        tail.yRot = Mth.sin(age * 0.1f) * 0.25f + Mth.sin(walk) * 0.3f * amount;
        if (hunting)
            tail.xRot += 0.5f;
        float bristle = hunting ? 1.35f : 1f;
        spikes.yScale = bristle + Mth.sin(age * 0.2f) * 0.04f;
        // Juba fofa balançando (e arrepiada quando caça).
        ruff.xScale = ruff.yScale = (hunting ? 1.12f : 1f) + Mth.sin(age * 0.09f) * 0.03f;
        ruff.zRot = Mth.sin(walk) * 0.05f * amount;
    }
}
