package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.PanSpiderMesh;
import com.yanonami.magick.entity.PanSpiderEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Aranha-Frigideira. Animações: as oito pernas correm em ondas alternadas (levantando e
 * avançando), a frigideira quica e balança, o ovo escorrega e chia, o cabo abana como um rabo;
 * ao bater ela empina e desce a frigideira; ao cuspir, inclina para trás e joga o óleo; no pulo
 * as pernas se encolhem. A boca do fogão só aparece nas acesas, com a chama tremulando.
 */
public class PanSpiderModel extends HierarchicalModel<PanSpiderEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "pan_spider"), "main");

    private final ModelPart root, body, egg, handle, burner;
    private final ModelPart[] rightLegs = new ModelPart[4], leftLegs = new ModelPart[4], rightShins = new ModelPart[4], leftShins = new ModelPart[4];

    public PanSpiderModel(ModelPart root)
    {
        this.root = root;
        body = PanSpiderMesh.get(root, "body");
        egg = PanSpiderMesh.get(root, "egg");
        handle = PanSpiderMesh.get(root, "handle");
        burner = PanSpiderMesh.get(root, "burner");
        for (int i = 0; i < 4; i++)
        {
            rightLegs[i] = PanSpiderMesh.get(root, "right_leg" + i);
            leftLegs[i] = PanSpiderMesh.get(root, "left_leg" + i);
            rightShins[i] = PanSpiderMesh.get(root, "right_shin" + i);
            leftShins[i] = PanSpiderMesh.get(root, "left_shin" + i);
        }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(PanSpiderEntity spider, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 1.5f;
        float amount = Math.min(limbSwingAmount * 1.4f, 1f);

        // Pernas em ondas: cada uma meia volta atrás da vizinha, os dois lados trocados.
        for (int i = 0; i < 4; i++)
        {
            float pr = walk + i * Mth.PI * 0.5f, pl = pr + Mth.PI;
            rightLegs[i].yRot += Mth.cos(pr) * 0.38f * amount;
            rightLegs[i].zRot += Math.max(0f, Mth.sin(pr)) * 0.4f * amount;
            leftLegs[i].yRot -= Mth.cos(pl) * 0.38f * amount;
            leftLegs[i].zRot -= Math.max(0f, Mth.sin(pl)) * 0.4f * amount;
            // Parada, as pernas "tamborilam" de leve.
            float tap = Mth.sin(age * 0.2f + i * 1.7f) * 0.04f * (1f - amount);
            rightShins[i].zRot += tap;
            leftShins[i].zRot -= tap;
        }

        // Corpo quicando e gingando; respira parado; vira um pouco para onde olha.
        body.y += Mth.sin(age * 0.1f) * 0.25f - Math.abs(Mth.sin(walk)) * 0.7f * amount;
        body.zRot = Mth.sin(walk) * 0.06f * amount;
        body.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.3f;

        // O ovo desliza na frigideira e pula com o chiado do óleo.
        egg.x += Mth.sin(walk * 0.5f) * 0.9f * amount;
        egg.z += Mth.cos(walk * 0.5f) * 0.5f * amount;
        egg.y -= Math.max(0f, Mth.sin(age * 0.7f) - 0.6f) * 0.6f;
        egg.yRot = Mth.sin(age * 0.05f) * 0.3f;

        // Cabo abanando como um rabo.
        handle.yRot = Mth.sin(age * 0.12f) * 0.2f + Mth.sin(walk) * 0.25f * amount;
        handle.xRot += Mth.sin(age * 0.09f) * 0.08f;

        // Boca do fogão: só nas acesas, com a chama pulsando.
        burner.visible = spider.isLit();
        float flicker = 1f + Mth.sin(age * 1.3f) * 0.08f + Mth.sin(age * 2.9f) * 0.05f;
        burner.xScale = flicker;
        burner.zScale = flicker;

        // No ar (pulo): pernas encolhidas, frente para cima.
        if (!spider.onGround() && !spider.isInWater())
        {
            for (int i = 0; i < 4; i++)
            {
                rightShins[i].zRot -= 0.5f;
                leftShins[i].zRot += 0.5f;
            }
            body.xRot -= 0.3f;
        }

        // Bater com a frigideira: empina e desce com tudo.
        float attack = attackTime;
        if (attack > 0f)
        {
            float raise = Mth.sin(Math.min(attack / 0.45f, 1f) * Mth.HALF_PI);
            float down = attack > 0.45f ? (attack - 0.45f) / 0.55f : 0f;
            body.xRot += -0.85f * raise * (1f - down) + 0.35f * Mth.sin(down * Mth.PI);
            rightLegs[0].zRot += 0.6f * raise * (1f - down);
            leftLegs[0].zRot -= 0.6f * raise * (1f - down);
        }

        // Cuspir o óleo: inclina para trás e joga.
        float spit = spider.spitAnim(age);
        if (spit > 0f)
        {
            body.xRot -= Mth.sin(spit * Mth.PI) * 0.6f;
            egg.y -= Mth.sin(spit * Mth.PI) * 1.2f;
        }
    }
}
