package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.PhoenixMesh;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Fênix Descendente. Subindo, bate as asas forte e rápido (a parte de fora atrasada, dobrando como
 * uma asa de verdade); pairando, batidas largas e lentas, o pescoço se ergue para o grito e as caudas
 * ondulam; no mergulho, recolhe as asas para trás, estica o pescoço e as caudas tremulam com o vento.
 */
public class PhoenixModel extends HierarchicalModel<PhoenixEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "phoenix"), "main");

    private final ModelPart root, body, neck, head, crest, wingR, wingR2, wingL, wingL2, tail0, tail1, streamerR, streamerL;

    public PhoenixModel(ModelPart root)
    {
        this.root = root;
        body = PhoenixMesh.get(root, "body");
        neck = PhoenixMesh.get(root, "neck");
        head = PhoenixMesh.get(root, "head");
        crest = PhoenixMesh.get(root, "crest");
        wingR = PhoenixMesh.get(root, "wing_r");
        wingR2 = PhoenixMesh.get(root, "wing_r2");
        wingL = PhoenixMesh.get(root, "wing_l");
        wingL2 = PhoenixMesh.get(root, "wing_l2");
        tail0 = PhoenixMesh.get(root, "tail0");
        tail1 = PhoenixMesh.get(root, "tail1");
        streamerR = PhoenixMesh.get(root, "streamer_r");
        streamerL = PhoenixMesh.get(root, "streamer_l");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(PhoenixEntity phoenix, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float grow = Math.min(1f, age / 6f);
        body.xScale = body.yScale = body.zScale = grow;
        crest.xRot += Mth.sin(age * 0.6f) * 0.12f;
        streamerR.yRot += Mth.sin(age * 0.35f) * 0.12f;
        streamerL.yRot -= Mth.sin(age * 0.35f + 1f) * 0.12f;
        streamerR.xRot += Mth.sin(age * 0.5f) * 0.1f;
        streamerL.xRot += Mth.sin(age * 0.5f + 0.7f) * 0.1f;

        if (phoenix.diving())
        {
            // Asas recolhidas para trás, pescoço esticado, caudas chicoteando no vento.
            float d = Math.min(1f, (age - PhoenixEntity.HOVER) / 5f);
            wingR.yRot = -1.1f * d;
            wingL.yRot = 1.1f * d;
            wingR.zRot = 0.25f * d;
            wingL.zRot = -0.25f * d;
            wingR2.yRot = -0.5f * d;
            wingL2.yRot = 0.5f * d;
            neck.xRot += 0.5f * d;
            head.xRot -= 0.4f * d;
            float whip = Mth.sin(age * 1.4f) * 0.12f;
            tail0.xRot += whip;
            tail1.xRot += whip * 1.5f;
            streamerR.yRot += Mth.sin(age * 1.2f) * 0.2f;
            streamerL.yRot -= Mth.sin(age * 1.2f + 0.5f) * 0.2f;
            return;
        }

        boolean rising = age < PhoenixEntity.RISE;
        float speed = rising ? 0.85f : 0.42f, amp = rising ? 0.75f : 0.55f;
        float flap = Mth.sin(age * speed) * amp;
        float outer = Mth.sin(age * speed - 0.7f) * amp * 0.7f;
        wingR.zRot = flap;
        wingL.zRot = -flap;
        wingR2.zRot = outer;
        wingL2.zRot = -outer;
        body.y += -Mth.cos(age * speed) * 0.8f;
        tail0.xRot += Mth.sin(age * speed * 0.5f) * 0.1f;
        tail1.xRot += Mth.sin(age * speed * 0.5f - 0.6f) * 0.15f;
        if (!rising)
        {
            // Pairando: o grito, de pescoço erguido e bico aberto para o alto.
            float cry = Mth.clamp((age - PhoenixEntity.RISE) / 4f, 0f, 1f) * Mth.clamp((PhoenixEntity.HOVER - age) / 4f, 0f, 1f);
            neck.xRot -= 0.5f * cry;
            head.xRot -= 0.4f * cry;
        }
    }
}
