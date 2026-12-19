package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.PaleKrakenMesh;
import com.yanonami.magick.entity.PaleKrakenEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Kraken Pálido. Animações (lentas e pesadas, de bicho grande): o corpo comprido ondula como uma
 * enguia (manto, abdômen e cauda dobrando um atrás do outro) e os seis tentáculos continuam a onda
 * até as nadadeiras; nadando a onda fica mais forte, parada ela só flutua; fora d'água os
 * tentáculos caem moles e ela se debate. As mandíbulas mastigam e escancaram na rajada de jatos;
 * para agarrar, os dois braços longos varrem para a frente e se enrolam na vítima.
 */
public class PaleKrakenModel extends HierarchicalModel<PaleKrakenEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "pale_kraken"), "main");

    private static final int TENTACLES = 6, SEGMENTS = 5, ARM_SEGMENTS = 6;
    private static final float[] ROOT_X = {-3, 3, -3.5f, 3.5f, -1.2f, 1.2f};

    private final ModelPart root, body, abdomen, tail, head, jawLeft, jawRight;
    private final ModelPart[][] tentacles = new ModelPart[TENTACLES][SEGMENTS];
    private final ModelPart[] rightArm = new ModelPart[ARM_SEGMENTS], leftArm = new ModelPart[ARM_SEGMENTS];

    public PaleKrakenModel(ModelPart root)
    {
        this.root = root;
        body = PaleKrakenMesh.get(root, "body");
        abdomen = PaleKrakenMesh.get(root, "abdomen");
        tail = PaleKrakenMesh.get(root, "tail");
        head = PaleKrakenMesh.get(root, "head");
        jawLeft = PaleKrakenMesh.get(root, "jaw_left");
        jawRight = PaleKrakenMesh.get(root, "jaw_right");
        for (int t = 0; t < TENTACLES; t++)
            for (int s = 0; s < SEGMENTS; s++)
                tentacles[t][s] = PaleKrakenMesh.get(root, "tentacle" + t + "_" + s);
        for (int s = 0; s < ARM_SEGMENTS; s++)
        {
            rightArm[s] = PaleKrakenMesh.get(root, "right_arm" + s);
            leftArm[s] = PaleKrakenMesh.get(root, "left_arm" + s);
        }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(PaleKrakenEntity kraken, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        boolean wet = kraken.looksWet();
        float amount = Math.min(limbSwingAmount * 1.5f, 1f);
        // Relógio da onda: devagar parada, um pouco mais rápido nadando.
        float clock = age * (wet ? 0.055f + amount * 0.045f : 0.03f);
        float swim = wet ? 0.45f + amount * 0.55f : 0.15f;

        // Inclinação suave (interpolada) na direção em que nada; flutua devagar.
        body.xRot = headPitch * Mth.DEG_TO_RAD;
        body.y += Mth.sin(age * 0.045f) * 1.2f;
        body.zRot = Mth.sin(age * 0.03f) * 0.05f;
        if (!wet)
            body.zRot += Mth.sin(age * 0.35f) * 0.12f;

        // Corpo de enguia: cada parte dobra um pouco depois da anterior.
        body.yRot = Mth.sin(clock) * 0.06f * swim;
        abdomen.yRot = Mth.sin(clock - 0.8f) * 0.16f * swim;
        tail.yRot = Mth.sin(clock - 1.6f) * 0.24f * swim;
        abdomen.xRot = Mth.cos(clock - 0.8f) * 0.05f * swim;
        tail.xRot = Mth.cos(clock - 1.6f) * 0.08f * swim;

        // Cabeça e mandíbulas mastigando.
        head.xRot = Mth.sin(age * 0.035f) * 0.05f;
        head.yRot = -body.yRot * 0.6f;
        float chew = Math.max(0f, Mth.sin(age * 0.09f)) * 0.16f;
        float jet = kraken.jetAnim(age);
        if (jet > 0f)
            chew = Math.max(chew, Mth.sin(Math.min(jet * 3f, 1f) * Mth.HALF_PI) * 0.75f * (1f - jet * 0.5f));
        boolean grabbing = kraken.grabbedId() >= 0;
        if (grabbing)
            chew = Math.max(chew, 0.4f + Mth.sin(age * 0.4f) * 0.2f);
        jawLeft.zRot = -chew;
        jawRight.zRot = chew;
        jawLeft.xRot = jawRight.xRot = -chew * 0.6f;

        // Tentáculos: continuam a onda do corpo até a ponta; caídos fora d'água.
        float droop = wet ? Mth.lerp(amount, -0.3f, -0.08f) : -0.8f;
        for (int t = 0; t < TENTACLES; t++)
            for (int s = 0; s < SEGMENTS; s++)
            {
                ModelPart p = tentacles[t][s];
                float phase = clock - 2.4f - s * 0.75f + t * 0.5f;
                float strength = (0.1f + s * 0.025f) * swim;
                p.yRot = Mth.sin(phase) * strength + (s == 0 ? ROOT_X[t] * 0.06f : 0f);
                p.xRot = Mth.cos(phase * 0.9f + t) * strength * 0.6f + (s == 0 ? droop : wet ? 0f : -0.1f);
            }

        // Braços: acompanham a onda de lado; agarrando, varrem para a frente e se enrolam.
        float attack = attackTime > 0f ? Mth.sin(attackTime * Mth.PI) : 0f;
        float reach = grabbing ? 1f : attack;
        for (int s = 0; s < ARM_SEGMENTS; s++)
        {
            float phase = clock - 0.5f - s * 0.7f;
            float wave = Mth.sin(phase) * 0.12f * swim;
            float curl = reach * (s == 0 ? 0f : 0.32f + (grabbing ? Mth.sin(age * 0.25f + s) * 0.05f : 0f));
            float sweep = s == 0 ? Mth.lerp(reach, 0.3f, 2.75f) : 0f;
            rightArm[s].yRot = -sweep + wave * (1f - reach) + curl;
            leftArm[s].yRot = sweep - wave * (1f - reach) - curl;
            float lift = s == 0 ? Mth.lerp(reach, droop * 0.7f, 0.25f) : Mth.cos(phase) * 0.07f * swim * (1f - reach);
            rightArm[s].xRot = lift;
            leftArm[s].xRot = lift;
        }
    }
}
