package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.WindHawkMesh;
import com.yanonami.magick.entity.WindHawkEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Gavião de vento: bate as asas subindo, recolhe-as para trás no mergulho com as garras à frente,
 * bate forte e devagar carregando a presa (garras fechadas embaixo), e plana batendo ao ir embora.
 */
public class WindHawkModel extends HierarchicalModel<WindHawkEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "wind_hawk"), "main");

    private final ModelPart root, head, tail, rightWing, rightTip, leftWing, leftTip, rightLeg, leftLeg;

    public WindHawkModel(ModelPart root)
    {
        this.root = root;
        head = WindHawkMesh.get(root, "head");
        tail = WindHawkMesh.get(root, "tail");
        rightWing = WindHawkMesh.get(root, "right_wing");
        rightTip = WindHawkMesh.get(root, "right_wing_tip");
        leftWing = WindHawkMesh.get(root, "left_wing");
        leftTip = WindHawkMesh.get(root, "left_wing_tip");
        rightLeg = WindHawkMesh.get(root, "right_leg");
        leftLeg = WindHawkMesh.get(root, "left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(WindHawkEntity hawk, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        int phase = hawk.phase();
        float t = age - hawk.phaseAt();
        float flap, amp, sweep = 0f, legs = 0f;
        if (phase == WindHawkEntity.FLY)
        {
            float dive = Mth.clamp((age - 8f) / 6f, 0f, 1f);
            flap = age * 1.4f;
            amp = 0.9f * (1f - dive * 0.85f);
            sweep = dive;                                                              // asas para trás no mergulho
            legs = Mth.clamp((age - 14f) / 6f, 0f, 1f);                                // garras à frente
        }
        else if (phase == WindHawkEntity.CARRY)
        {
            flap = t * 0.75f;
            amp = 1.1f;
            legs = -0.4f;
        }
        else
        {
            flap = t * 1.1f;
            amp = 0.8f;
        }
        float f = Mth.sin(flap) * amp;
        rightWing.zRot = f;
        leftWing.zRot = -f;
        rightTip.zRot = Mth.sin(flap - 0.8f) * amp * 0.6f;
        leftTip.zRot = -Mth.sin(flap - 0.8f) * amp * 0.6f;
        // Recolher: gira para trás em torno do ombro e dobra a ponta.
        rightWing.yRot = -sweep * 0.9f;
        leftWing.yRot = sweep * 0.9f;
        rightTip.yRot = -sweep * 0.7f;
        leftTip.yRot = sweep * 0.7f;
        rightWing.zRot -= sweep * 0.25f;
        leftWing.zRot += sweep * 0.25f;
        rightLeg.xRot = -legs * 1.1f;
        leftLeg.xRot = -legs * 1.1f;
        tail.xRot = 0.15f * Mth.sin(flap + 1f) - sweep * 0.1f;
        head.xRot = -sweep * 0.3f + Mth.sin(age * 0.2f) * 0.05f;
    }
}
