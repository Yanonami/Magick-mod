package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.WaterPatronMesh;
import com.yanonami.magick.entity.WaterPatronEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Patrono da Água. Em terra rasteja como um caracol: o corpo estica e encolhe e as nadadeiras de
 * tartaruga remam alternadas, empurrando. Na água nada como uma tartaruga: as duas nadadeiras batem
 * juntas em braçadas largas e os tentáculos de lula ondulam esticados para trás. As orelhas
 * flutuam, os olhos piscam e a cabeça acompanha o olhar.
 * Ataques: tentáculos (os braços chicoteiam para a frente), bolha (recua e cospe), maré (empina,
 * nadadeiras abertas), gêiser (empina e bate as nadadeiras no chão), redemoinho (gira com tudo
 * aberto, o renderizador faz o giro), tinta (abaixa a cabeça e abre os tentáculos), investida
 * (aerodinâmico: orelhas e nadadeiras coladas para trás), concha (tudo se recolhe), caído (mole).
 */
public class WaterPatronModel extends HierarchicalModel<WaterPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "water_patron"), "main");

    private final ModelPart root, body, shell, head, eyeR, eyeL, earR, earL;
    /** [lado][segmento]: nadadeiras (3), tentáculo longo de lula (6) e braço curto (4). */
    private final ModelPart[][] flipper = new ModelPart[2][3], tentacle = new ModelPart[2][6], arm = new ModelPart[2][4];

    public WaterPatronModel(ModelPart root)
    {
        this.root = root;
        body = WaterPatronMesh.get(root, "body");
        shell = WaterPatronMesh.get(root, "shell");
        head = WaterPatronMesh.get(root, "head");
        eyeR = WaterPatronMesh.get(root, "eye_r");
        eyeL = WaterPatronMesh.get(root, "eye_l");
        earR = WaterPatronMesh.get(root, "ear_r");
        earL = WaterPatronMesh.get(root, "ear_l");
        for (int s = 0; s < 2; s++)
        {
            String side = s == 0 ? "r" : "l";
            for (int i = 0; i < 3; i++)
                flipper[s][i] = WaterPatronMesh.get(root, "fl" + side + i);
            for (int i = 0; i < 6; i++)
                tentacle[s][i] = WaterPatronMesh.get(root, "tl" + side + i);
            for (int i = 0; i < 4; i++)
                arm[s][i] = WaterPatronMesh.get(root, "ta" + side + i);
        }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    /** Sinal do lado: direita (-X) = -1, esquerda (+X) = 1. */
    private static float sx(int s)
    {
        return s == 0 ? -1f : 1f;
    }

    /** Ergue (+) ou abaixa (-) a nadadeira inteira: rotação em Z espelhada. */
    private void raiseFlipper(int s, float amount)
    {
        flipper[s][0].zRot += amount * -sx(s);
    }

    /** Varre a nadadeira para a frente (+) ou para trás (-). */
    private void sweepFlipper(int s, float amount)
    {
        flipper[s][0].yRot += amount * sx(s);
    }

    private void scaleAll(ModelPart[] parts, float scale)
    {
        for (ModelPart p : parts)
            p.xScale = p.yScale = p.zScale = scale;
    }

    @Override
    public void setupAnim(WaterPatronEntity patron, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.8f;
        float amount = Math.min(limbSwingAmount, 1f);

        if (patron.isFallen())
        {
            float slow = Mth.sin(age * 0.04f);
            head.y += 1f;
            head.xRot = 0.3f;
            earR.zRot *= 0.6f;
            earL.zRot *= 0.6f;
            eyeR.yScale = eyeL.yScale = 0.3f;
            shell.xRot = 0.1f + slow * 0.02f;
            for (int s = 0; s < 2; s++)
            {
                raiseFlipper(s, -0.1f);
                for (ModelPart p : tentacle[s])
                    p.xRot *= 0.1f;
                for (ModelPart p : arm[s])
                    p.xRot *= 0.1f;
            }
            return;
        }

        boolean swimming = patron.isInWater();
        if (swimming)
        {
            // Braçadas de tartaruga: as duas nadadeiras juntas, para cima/frente e para baixo/trás.
            float speed = 0.25f + amount * 0.25f;
            float stroke = Mth.sin(age * speed);
            float power = 0.45f + amount * 0.35f;
            for (int s = 0; s < 2; s++)
            {
                raiseFlipper(s, stroke * power);
                sweepFlipper(s, Mth.cos(age * speed) * power * 0.6f);
                flipper[s][1].zRot += Mth.sin(age * speed - 0.6f) * 0.25f * -sx(s);
                flipper[s][2].zRot += Mth.sin(age * speed - 1.2f) * 0.3f * -sx(s);
                // Tentáculos esticados para trás, ondulando.
                for (int i = 0; i < 6; i++)
                {
                    tentacle[s][i].xRot = tentacle[s][i].xRot * 0.3f + Mth.sin(age * 0.3f - i * 0.8f + s) * 0.22f;
                    tentacle[s][i].yRot += Mth.sin(age * 0.2f - i * 0.6f + s * 2f) * 0.08f;
                }
                arm[s][0].yRot *= 0.5f;
                for (int i = 0; i < 4; i++)
                    arm[s][i].xRot = arm[s][i].xRot * 0.4f + Mth.sin(age * 0.35f - i * 0.9f + s * 1.5f) * 0.25f;
            }
            earR.zRot -= 0.5f;                                                                   // orelhas para trás, nadando
            earL.zRot += 0.5f;
            earR.xRot += 0.4f + Mth.sin(age * 0.2f) * 0.08f;
            earL.xRot += 0.4f + Mth.sin(age * 0.2f + 1f) * 0.08f;
            shell.y += Mth.sin(age * speed) * 0.3f;
        }
        else
        {
            // Rastejar: o corpo estica e encolhe; as nadadeiras remam alternadas, empurrando o chão.
            float stretch = Mth.sin(walk) * amount;
            body.zScale = 1f + stretch * 0.08f;
            shell.xRot = stretch * 0.06f + Mth.sin(age * 0.05f) * 0.02f;
            shell.zRot = Mth.sin(walk * 0.5f) * 0.05f * amount;
            shell.y += Mth.sin(age * 0.07f) * 0.25f;
            head.z -= stretch * 0.8f;
            head.y += Mth.sin(age * 0.07f) * 0.2f;
            for (int s = 0; s < 2; s++)
            {
                float phase = s == 0 ? 0f : Mth.PI;
                sweepFlipper(s, Mth.sin(walk + phase) * 0.5f * amount);
                raiseFlipper(s, Math.max(0f, Mth.cos(walk + phase)) * 0.3f * amount + Mth.sin(age * 0.06f + s) * 0.03f);
                flipper[s][2].zRot += Mth.sin(age * 0.08f + s) * 0.06f * -sx(s);
                for (int i = 0; i < 6; i++)
                {
                    tentacle[s][i].xRot += Mth.sin(walk + phase - i * 0.6f) * 0.12f * amount + Mth.sin(age * 0.06f + i * 0.8f + s) * 0.05f;
                    tentacle[s][i].yRot += Mth.sin(age * 0.05f + i + s * 2) * 0.07f;
                }
                for (int i = 0; i < 4; i++)
                    arm[s][i].xRot += Mth.sin(age * 0.08f - i * 0.7f + s * 1.3f) * 0.12f;
            }
            float earFloat = Mth.sin(age * 0.09f) * 0.08f;
            earR.zRot += earFloat - amount * 0.25f;
            earL.zRot -= earFloat - amount * 0.25f;
            earR.xRot += Mth.sin(age * 0.07f) * 0.05f;
            earL.xRot += Mth.sin(age * 0.07f + 1f) * 0.05f;
        }

        // Cabeça e olhos.
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.8f;
        head.xRot = headPitch * Mth.DEG_TO_RAD * 0.6f;
        if (Mth.sin(age * 0.045f) > 0.985f)
            eyeR.yScale = eyeL.yScale = 0.15f;

        // Tentáculos: os braços curtos chicoteiam para a frente e agarram.
        float grab = Math.max(patron.grabAnim(age), attackTime > 0f ? attackTime : 0f);
        if (grab > 0f)
        {
            float g = Mth.sin(grab * Mth.PI);
            for (int s = 0; s < 2; s++)
            {
                arm[s][0].yRot -= 1.6f * g * sx(s) * -1f;
                arm[s][0].xRot -= 0.5f * g;
                arm[s][1].xRot -= 0.8f * g;
                arm[s][2].xRot -= 0.9f * g;
                arm[s][3].xRot -= 0.9f * g;
                raiseFlipper(s, 0.3f * g);
            }
            head.xRot += 0.15f * g;
        }

        // Bolha: recua a cabeça e cospe.
        float bubble = patron.bubbleAnim(age);
        if (bubble > 0f)
        {
            float back0 = bubble < 0.4f ? bubble / 0.4f : 0f;
            float spit = bubble >= 0.4f ? Mth.sin((bubble - 0.4f) / 0.6f * Mth.PI) : 0f;
            head.z += 1.5f * back0 - 1.5f * spit;
            head.xRot += -0.3f * back0 + 0.25f * spit;
            earR.zRot += 0.4f * back0;
            earL.zRot -= 0.4f * back0;
        }

        // Maré: empina com as orelhas e as nadadeiras abertas.
        float tide = patron.tideAnim(age);
        if (tide > 0f)
        {
            float t = Mth.sin(tide * Mth.PI);
            body.xRot -= 0.15f * t;
            head.y -= 2f * t;
            head.xRot -= 0.4f * t;
            earR.zRot += 0.7f * t;
            earL.zRot -= 0.7f * t;
            for (int s = 0; s < 2; s++)
            {
                raiseFlipper(s, 0.9f * t);
                sweepFlipper(s, 0.5f * t);
            }
        }

        // Gêiser: ergue as nadadeiras e bate com força no chão.
        float geyser = patron.geyserAnim(age);
        if (geyser > 0f)
        {
            float up = geyser < 0.5f ? Mth.sin(geyser / 0.5f * Mth.HALF_PI) : 0f;
            float slam = geyser >= 0.5f ? 1f - (geyser - 0.5f) / 0.5f : 0f;
            for (int s = 0; s < 2; s++)
                raiseFlipper(s, 1.2f * up - 0.35f * slam);
            head.y -= 1.5f * up;
            head.xRot += -0.4f * up + 0.3f * slam;
            body.xRot -= 0.12f * up;
            shell.y -= 1f * up;
        }

        // Redemoinho: tudo aberto enquanto o corpo gira (o giro vem do renderizador).
        float whirl = patron.whirlAnim(age);
        if (whirl > 0f)
        {
            float w = Math.min(1f, Math.min(whirl * 6f, (1f - whirl) * 6f));
            for (int s = 0; s < 2; s++)
            {
                raiseFlipper(s, 0.5f * w);
                sweepFlipper(s, 0.2f * w);
                for (ModelPart p : tentacle[s])
                    p.xRot -= 0.1f * w;
                tentacle[s][0].yRot += 0.7f * w * sx(s);
                arm[s][0].yRot += 0.6f * w * sx(s);
            }
            earR.zRot += 0.6f * w;
            earL.zRot -= 0.6f * w;
        }

        // Tinta: abaixa a cabeça, abre os tentáculos e espirra a tinta para a frente.
        float ink = patron.inkAnim(age);
        if (ink > 0f)
        {
            float k = Mth.sin(ink * Mth.PI);
            head.xRot += 0.35f * k;
            head.z -= 1f * k;
            for (int s = 0; s < 2; s++)
            {
                tentacle[s][0].xRot -= 0.8f * k;
                tentacle[s][1].xRot -= 0.4f * k;
                tentacle[s][0].yRot += 0.5f * k * sx(s);
                arm[s][0].xRot -= 0.9f * k;
                arm[s][0].yRot += 0.5f * k * sx(s);
            }
            earR.zRot += 0.3f * k;
            earL.zRot -= 0.3f * k;
        }

        // Investida: aerodinâmico, tudo colado para trás.
        float charge = patron.chargeAnim(age);
        if (charge > 0f)
        {
            float c = Math.min(1f, Math.min(charge * 5f, (1f - charge) * 4f));
            for (int s = 0; s < 2; s++)
            {
                sweepFlipper(s, -0.9f * c);
                raiseFlipper(s, -0.05f * c);
                for (ModelPart p : tentacle[s])
                    p.xRot *= 1f - c;
                for (ModelPart p : arm[s])
                    p.xRot *= 1f - c;
                tentacle[s][0].yRot *= 1f - 0.8f * c;
                arm[s][0].yRot *= 1f - 0.7f * c;
            }
            earR.zRot -= 0.9f * c;
            earL.zRot += 0.9f * c;
            earR.xRot += 0.6f * c;
            earL.xRot += 0.6f * c;
            head.xRot -= 0.2f * c;
        }

        // Concha: tudo se recolhe para dentro.
        float shellIn = patron.shellAnim(age);
        if (shellIn > 0f)
        {
            float c = Math.min(shellIn * 5f, 1f) * (shellIn > 0.85f ? (1f - shellIn) / 0.15f : 1f);
            head.z += 6f * c;
            head.y -= 1f * c;
            head.xScale = head.yScale = head.zScale = 1f - 0.5f * c;
            earR.zRot *= 1f - 0.8f * c;
            earL.zRot *= 1f - 0.8f * c;
            for (int s = 0; s < 2; s++)
            {
                scaleAll(flipper[s], 1f - 0.8f * c);
                scaleAll(tentacle[s], 1f - 0.8f * c);
                scaleAll(arm[s], 1f - 0.8f * c);
            }
            shell.y += 1.5f * c;
        }
    }
}
