package com.yanonami.magick.client.arcana;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.EmberDemonMesh;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Vulkhar, o demônio do Fogo: respira pesado (o núcleo do peito pulsa), troca o peso de uma perna
 * para a outra, segue o jogador com a cabeça, bufa brasa, balança a cauda e as correntes. Ações:
 * força os grilhões tremendo, ergue os dois punhos e esmurra o chão, ruge de boca escancarada com os
 * braços abertos, e se debruça nas grades para farejar quem chega no portão.
 */
public class EmberDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ember_demon"), "main");

    private final ModelPart root, body, chest, core, head, jaw, rightArm, rightFore, leftArm, leftFore, rightChain, leftChain,
            rightLeg, rightShin, leftLeg, leftShin, rightHorn, leftHorn, tail, tail2, tail3;

    public EmberDemonModel(ModelPart root)
    {
        this.root = root;
        body = EmberDemonMesh.get(root, "body");
        chest = EmberDemonMesh.get(root, "chest");
        core = EmberDemonMesh.get(root, "core");
        head = EmberDemonMesh.get(root, "head");
        jaw = EmberDemonMesh.get(root, "jaw");
        rightArm = EmberDemonMesh.get(root, "right_arm");
        rightFore = EmberDemonMesh.get(root, "right_forearm");
        leftArm = EmberDemonMesh.get(root, "left_arm");
        leftFore = EmberDemonMesh.get(root, "left_forearm");
        rightChain = EmberDemonMesh.get(root, "right_chain");
        leftChain = EmberDemonMesh.get(root, "left_chain");
        rightLeg = EmberDemonMesh.get(root, "right_leg");
        rightShin = EmberDemonMesh.get(root, "right_shin");
        leftLeg = EmberDemonMesh.get(root, "left_leg");
        leftShin = EmberDemonMesh.get(root, "left_shin");
        rightHorn = EmberDemonMesh.get(root, "right_horn");
        leftHorn = EmberDemonMesh.get(root, "left_horn");
        tail = EmberDemonMesh.get(root, "tail");
        tail2 = EmberDemonMesh.get(root, "tail2");
        tail3 = EmberDemonMesh.get(root, "tail3");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(ArcanaDemonEntity demon, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float breath = Mth.sin(age * 0.05f);
        float roar = action(demon, ROAR, age), strain = action(demon, STRAIN, age), lean = action(demon, LEAN, age);
        float lift = raise(demon, age), hitShake = impact(demon, age);
        float slam = Math.max(lift, 0) + Math.max(-lift, 0);
        float shake = Mth.sin(age * 1.9f) * strain + Mth.sin(age * 3.1f) * hitShake * 0.6f;
        float busy = Math.max(Math.max(roar, strain), Math.max(slam, lean));

        // Peso passando de uma perna para a outra (devagar, só quando está parado).
        float weight = Mth.sin(age * 0.022f) * (1 - busy);
        body.x += weight * 1.2f;
        body.zRot += weight * 0.04f;
        body.y += breath * 0.5f + lean * 3f + Math.max(-lift, 0) * 4f;
        rightLeg.xRot += -0.15f - lean * 0.6f + weight * 0.08f;
        rightShin.xRot += 0.25f + lean * 0.9f - weight * 0.1f;
        leftLeg.xRot += -0.15f - lean * 0.6f - weight * 0.08f;
        leftShin.xRot += 0.25f + lean * 0.9f + weight * 0.1f;

        // Tronco: respira, curva para frente no golpe e no debruçar, joga para trás no rugido.
        chest.xRot += breath * 0.04f - roar * 0.35f + strain * 0.12f + lean * 0.55f + lift * -0.2f + Math.max(-lift, 0) * 0.9f + shake * 0.03f;
        chest.yRot += Mth.sin(age * 0.017f) * 0.06f * (1 - busy);
        float pulse = 1f + 0.1f * (0.5f + 0.5f * Mth.sin(age * 0.1f)) + roar * 0.35f + strain * 0.15f;
        core.xScale = core.yScale = pulse;

        // Cabeça: segue o jogador (menos quando ruge), abaixa no debruçar olhando para cima, bufa.
        float follow = 1 - roar * 0.8f - slam * 0.5f;
        head.yRot += Mth.clamp(netHeadYaw, -55f, 55f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -35f, 35f) * Mth.DEG_TO_RAD * follow - roar * 0.7f - lean * 0.35f + shake * 0.05f;
        head.zRot += Mth.sin(age * 0.023f) * 0.06f * (1 - busy) + lean * Mth.sin(age * 0.12f) * 0.12f;
        float snort = Math.max(0, Mth.sin(age * 0.07f)) * 0.06f;
        jaw.xRot += 0.05f + snort + roar * 0.85f + strain * 0.3f + lean * 0.18f * (0.5f + 0.5f * Mth.sin(age * 0.4f));
        rightHorn.zRot += shake * 0.02f;
        leftHorn.zRot -= shake * 0.02f;

        // Braços: pendurados balançando; forçam os grilhões, erguem e esmurram, abrem no rugido, agarram as grades.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore, chain = side == 0 ? rightChain : leftChain;
            arm.xRot += Mth.sin(age * 0.04f + side * 1.7f) * 0.06f * (1 - busy) + strain * 0.6f - roar * 0.4f
                    - lift * 2.7f + Math.max(-lift, 0) * 1.6f - lean * 1.25f;
            arm.zRot += s * (0.1f + roar * 0.75f + strain * 0.3f + lean * 0.15f) + shake * 0.05f;
            fore.xRot += -0.2f - strain * 0.7f - roar * 0.5f - lift * 0.4f - lean * 0.5f;
            chain.xRot += Mth.sin(age * 0.07f + side * 2) * 0.12f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.05f + side) * 0.1f + shake * 0.3f;
        }

        // Cauda: balança, dá um chicote na batida e sobe no rugido.
        float sway = Mth.sin(age * 0.05f);
        float whip = hitShake * Mth.sin(age * 1.3f) * 0.5f;
        tail.yRot += sway * 0.25f + whip;
        tail2.yRot += Mth.sin(age * 0.05f - 0.8f) * 0.3f + whip;
        tail3.yRot += Mth.sin(age * 0.05f - 1.6f) * 0.4f + whip;
        tail.xRot += -roar * 0.5f + strain * 0.2f;
        tail3.xRot += Mth.sin(age * 0.09f) * 0.15f;
    }
}
