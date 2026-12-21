package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.LightningDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Zhaerak, o demônio do Raio: sentado, ofegante (a boca abre e fecha rápido), as orelhas mexem
 * sozinhas, a cauda varre o chão, inclina a cabeça curioso. Ações: puxa a corrente da coleira
 * sacudindo a cabeça, bate as patas da frente no chão, uiva com o focinho para o alto, e enfia o
 * focinho entre as grades farejando.
 */
public class LightningDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "lightning_demon"), "main");

    private final ModelPart root, hips, tail, tail2, chest, rightLeg, leftLeg, rightPaw, leftPaw, collar, chain, head, jaw, rightEar, leftEar;

    public LightningDemonModel(ModelPart root)
    {
        this.root = root;
        hips = LightningDemonMesh.get(root, "hips");
        tail = LightningDemonMesh.get(root, "tail");
        tail2 = LightningDemonMesh.get(root, "tail2");
        chest = LightningDemonMesh.get(root, "chest");
        rightLeg = LightningDemonMesh.get(root, "right_front_leg");
        leftLeg = LightningDemonMesh.get(root, "left_front_leg");
        rightPaw = LightningDemonMesh.get(root, "right_front_paw");
        leftPaw = LightningDemonMesh.get(root, "left_front_paw");
        collar = LightningDemonMesh.get(root, "collar");
        chain = LightningDemonMesh.get(root, "chain");
        head = LightningDemonMesh.get(root, "head");
        jaw = LightningDemonMesh.get(root, "jaw");
        rightEar = LightningDemonMesh.get(root, "right_ear");
        leftEar = LightningDemonMesh.get(root, "left_ear");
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
        float roar = action(demon, ROAR, age), strain = action(demon, STRAIN, age), lean = action(demon, LEAN, age);
        float lift = raise(demon, age), hit = impact(demon, age);
        float slam = Math.abs(lift);
        float busy = Math.max(Math.max(roar, strain), Math.max(slam, lean));
        float pant = Mth.sin(age * 0.45f), shake = Mth.sin(age * 2.6f) * strain + Mth.sin(age * 3.5f) * hit * 0.5f;

        // Ofegando: o peito sobe e desce rápido.
        chest.xRot += pant * 0.015f * (1 - roar) - roar * 0.25f + lean * 0.55f + Math.max(lift, 0) * -0.35f + Math.max(-lift, 0) * 0.3f + shake * 0.04f;
        chest.y += pant * 0.25f;
        hips.y += lean * 1.5f;

        // Patas da frente: firmes; batem no chão (sobem e descem) e se esticam no debruçar.
        for (int side = 0; side < 2; side++)
        {
            ModelPart leg = side == 0 ? rightLeg : leftLeg, paw = side == 0 ? rightPaw : leftPaw;
            float own = side == 0 ? lift : raise(demon, age - 6);
            leg.xRot += -own * 1.4f + Math.max(-own, 0) * 0.8f + roar * 0.3f - lean * 0.75f - (chest.xRot - 0.12f) * 0.8f;
            paw.xRot += own * 0.6f;
        }

        // Cabeça: segue o jogador, inclina curioso, sacode puxando a coleira, uiva para o alto, fareja nas grades.
        float follow = 1 - roar * 0.9f;
        float tilt = Mth.sin(age * 0.013f) * (1 - busy);
        head.yRot += Mth.clamp(netHeadYaw, -60f, 60f) * Mth.DEG_TO_RAD * follow + shake * 0.12f;
        head.xRot += Mth.clamp(headPitch, -35f, 35f) * Mth.DEG_TO_RAD * follow - roar * 1.0f - lean * 0.35f;
        head.zRot += tilt * tilt * tilt * 0.35f + shake * 0.08f;
        float sniff = lean * Math.max(0, Mth.sin(age * 0.9f));
        jaw.xRot += 0.15f + (pant * 0.5f + 0.5f) * 0.18f * (1 - roar) + roar * 0.6f + strain * 0.4f - sniff * 0.15f;
        head.z -= sniff * 0.6f;

        // Orelhas: mexem sozinhas, deitam no uivo e na raiva.
        float twitchR = Math.max(0, Mth.sin(age * 0.11f)) > 0.95f ? 0.4f : 0, twitchL = Math.max(0, Mth.sin(age * 0.09f + 2)) > 0.95f ? 0.4f : 0;
        rightEar.xRot += twitchR + roar * 0.7f + strain * 0.5f - lean * 0.2f;
        leftEar.xRot += twitchL + roar * 0.7f + strain * 0.5f - lean * 0.2f;
        rightEar.zRot += -tilt * 0.1f;
        leftEar.zRot += tilt * 0.1f;

        // Coleira e corrente: a corrente estica no puxão.
        collar.xRot += strain * 0.15f;
        chain.xRot += Mth.sin(age * 0.06f) * 0.12f - chest.xRot * 0.9f + strain * 0.6f;
        chain.zRot += Mth.cos(age * 0.05f) * 0.1f + shake * 0.4f;

        // Cauda varrendo o chão (rápido quando animado).
        float speed = 0.08f + 0.25f * Math.max(lean, roar);
        tail.yRot += Mth.sin(age * speed) * (0.4f + 0.3f * lean);
        tail2.yRot += Mth.sin(age * speed - 0.8f) * 0.5f;
        tail.xRot += hit * 0.3f - roar * 0.3f;
    }
}
