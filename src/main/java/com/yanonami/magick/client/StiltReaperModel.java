package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.StiltReaperMesh;
import com.yanonami.magick.entity.StiltReaperEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Ceifador de Pernas-de-Pau. Animações: passadas longas e lentas nas pernas de pau, o corpo
 * balançando lá no alto, a cabeça curvada que vira devagar, o manto e os lenços esvoaçando ao
 * vento; segura a foice de pé. Corte: ergue a foice para trás e varre na frente. Rajada: ergue a
 * foice bem alto e desce com tudo. Redemoinho: abre os braços e gira o corpo inteiro com a foice deitada.
 */
public class StiltReaperModel extends HierarchicalModel<StiltReaperEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "stilt_reaper"), "main");

    private final ModelPart root, body, robe, head, scarf0, scarf1, rightArm, leftArm, scythe, rightLeg, leftLeg;

    public StiltReaperModel(ModelPart root)
    {
        this.root = root;
        body = StiltReaperMesh.get(root, "body");
        robe = StiltReaperMesh.get(root, "robe");
        head = StiltReaperMesh.get(root, "head");
        scarf0 = StiltReaperMesh.get(root, "scarf0");
        scarf1 = StiltReaperMesh.get(root, "scarf1");
        rightArm = StiltReaperMesh.get(root, "right_arm");
        leftArm = StiltReaperMesh.get(root, "left_arm");
        scythe = StiltReaperMesh.get(root, "scythe");
        rightLeg = StiltReaperMesh.get(root, "right_leg");
        leftLeg = StiltReaperMesh.get(root, "left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(StiltReaperEntity reaper, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.45f;
        float amount = Math.min(limbSwingAmount, 1f);

        rightLeg.xRot = Mth.cos(walk) * 0.45f * amount;
        leftLeg.xRot = -Mth.cos(walk) * 0.45f * amount;
        rightLeg.zRot = 0.03f;
        leftLeg.zRot = -0.03f;
        body.y += Math.abs(Mth.sin(walk)) * -0.8f * amount;
        body.zRot = Mth.sin(walk) * 0.06f * amount + Mth.sin(age * 0.04f) * 0.04f;
        body.xRot = 0.12f + 0.08f * amount;
        robe.xRot = -Mth.cos(walk) * 0.12f * amount + Mth.sin(age * 0.09f) * 0.03f;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.7f;
        head.xRot = 0.25f + headPitch * Mth.DEG_TO_RAD * 0.5f;
        head.zRot = Mth.sin(age * 0.03f) * 0.1f;

        // Lenços ao vento.
        scarf0.xRot = 0.35f + 0.5f * amount + Mth.sin(age * 0.25f) * 0.15f;
        scarf1.xRot = 0.3f + 0.5f * amount + Mth.sin(age * 0.25f + 1.3f) * 0.15f;
        scarf0.zRot = Mth.sin(age * 0.17f) * 0.12f;
        scarf1.zRot = Mth.sin(age * 0.17f + 2f) * 0.12f;

        // Foice em pé na mão direita, braço esquerdo pendendo.
        rightArm.xRot = -0.35f - Mth.cos(walk) * 0.1f * amount;
        scythe.xRot = 0.35f;
        leftArm.xRot = Mth.cos(walk) * 0.35f * amount;
        leftArm.zRot = -0.08f;

        // Corte: ergue para trás e varre na frente.
        if (attackTime > 0f)
        {
            float wind = attackTime < 0.35f ? attackTime / 0.35f : 0f;
            float sweep = attackTime >= 0.35f ? Mth.sin((attackTime - 0.35f) / 0.65f * Mth.PI) : 0f;
            rightArm.xRot = -0.35f - 2.2f * wind - 1.0f * sweep;
            rightArm.yRot = 0.6f * wind - 1.1f * sweep;
            scythe.xRot = 0.35f + 0.9f * sweep;
            body.yRot = 0.4f * wind - 0.5f * sweep;
        }

        // Rajada: foice bem alto e desce com tudo.
        float gust = reaper.gustAnim(age);
        if (gust > 0f)
        {
            float up = gust < 0.4f ? Mth.sin(gust / 0.4f * Mth.HALF_PI) : 1f - (gust - 0.4f) / 0.6f;
            float down = gust >= 0.4f ? Mth.sin((gust - 0.4f) / 0.6f * Mth.PI) : 0f;
            rightArm.xRot = -0.35f - 2.8f * up - 0.6f * down;
            leftArm.xRot = -2.6f * up - 0.8f * down;
            scythe.xRot = 0.35f + 1.4f * down;
            body.xRot += -0.25f * up + 0.4f * down;
        }

        // Redemoinho: braços abertos, gira inteiro.
        float whirl = reaper.whirlAnim(age);
        if (whirl > 0f)
        {
            float open = Mth.sin(Math.min(whirl * 5f, 1f) * Mth.HALF_PI) * (whirl > 0.85f ? (1f - whirl) / 0.15f : 1f);
            body.yRot = age * 1.1f;
            rightArm.zRot = 1.4f * open;
            leftArm.zRot = -1.4f * open;
            rightArm.xRot = Mth.lerp(open, rightArm.xRot, 0f);
            scythe.xRot = Mth.lerp(open, scythe.xRot, 1.57f);
            scarf0.xRot = scarf1.xRot = 1.2f * open;
            robe.xRot = 0.2f * open;
        }
    }
}
