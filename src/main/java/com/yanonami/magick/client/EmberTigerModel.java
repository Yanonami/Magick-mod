package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.EmberTigerMesh;
import com.yanonami.magick.entity.EmberTigerEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Tigre de Brasas. Galope: as patas da frente e de trás em pares, o corpo sobe e desce e ondula,
 * a cabeça avança a cada passada e o rabo chicoteia. Nasce rugindo (boca aberta); no bote, estica
 * o corpo para a frente, as patas da frente se abrem para agarrar, as de trás empurram e a boca
 * escancara. As chamas do corpo tremulam (escala pulsando).
 */
public class EmberTigerModel extends HierarchicalModel<EmberTigerEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ember_tiger"), "main");

    private final ModelPart root, body, head, jaw, tail, tailTip, frontRight, frontLeft, backRight, backLeft;

    public EmberTigerModel(ModelPart root)
    {
        this.root = root;
        body = EmberTigerMesh.get(root, "body");
        head = EmberTigerMesh.get(root, "head");
        jaw = EmberTigerMesh.get(root, "jaw");
        tail = EmberTigerMesh.get(root, "tail");
        tailTip = EmberTigerMesh.get(root, "tail_tip");
        frontRight = EmberTigerMesh.get(root, "front_right_leg");
        frontLeft = EmberTigerMesh.get(root, "front_left_leg");
        backRight = EmberTigerMesh.get(root, "back_right_leg");
        backLeft = EmberTigerMesh.get(root, "back_left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(EmberTigerEntity tiger, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        int start = tiger.pounceStart();
        float flick = 1f + 0.04f * Mth.sin(age * 1.7f);
        body.xScale = body.zScale = flick;
        body.yScale = 2f - flick;

        if (start >= 0)
        {
            // O bote: estica, patas abertas, boca escancarada.
            float p = Math.min(1f, (age - start) / 4f);
            body.xRot -= 0.35f * p;
            body.y -= 3f * p;
            head.xRot += 0.2f * p;
            jaw.xRot += 0.9f * p;
            frontRight.xRot = frontLeft.xRot = -1.4f * p;
            frontRight.zRot = 0.25f * p;
            frontLeft.zRot = -0.25f * p;
            backRight.xRot = backLeft.xRot = 1.1f * p;
            tail.xRot += 0.4f * p;
            tailTip.xRot += 0.3f * p;
            return;
        }

        // Galope.
        float run = age * 0.75f;
        float s = Mth.sin(run), c = Mth.cos(run);
        frontRight.xRot = s * 0.9f;
        frontLeft.xRot = Mth.sin(run + 0.5f) * 0.9f;
        backRight.xRot = Mth.sin(run + Mth.PI) * 0.9f;
        backLeft.xRot = Mth.sin(run + Mth.PI + 0.5f) * 0.9f;
        body.y -= Math.abs(c) * 1.2f;
        body.xRot += s * 0.08f;
        head.xRot -= s * 0.1f;
        head.z -= Math.max(0, s) * 0.6f;
        tail.yRot = Mth.sin(age * 0.5f) * 0.45f;
        tail.xRot += c * 0.15f;
        tailTip.yRot = Mth.sin(age * 0.5f - 0.8f) * 0.5f;
        // Rugido ao nascer.
        float roar = Math.max(0f, 1f - age / 14f);
        jaw.xRot += 0.7f * roar + 0.08f * Math.abs(Mth.sin(age * 0.4f));
        head.xRot -= 0.35f * roar;
    }
}
