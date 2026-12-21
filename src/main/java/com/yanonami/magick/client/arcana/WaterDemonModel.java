package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.WaterDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Nhalgor, o demônio da Água: o corpo de enguia ondula no rolo, as guelras abrem e fecham, a isca
 * balança e pulsa de luz, a boca abre e fecha devagar como quem respira água. Ações: puxa os grilhões
 * se contorcendo, ergue as mãos de membrana e bate na água, abre a bocarra toda num rugido, e encosta
 * a cara nas grades balançando a isca na frente de quem chega.
 */
public class WaterDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "water_demon"), "main");

    private final ModelPart root, coil, tail, tail2, tail3, body, rightGill, leftGill, head, jaw, lure, lure2, bulb,
            rightArm, rightFore, rightHand, rightChain, leftArm, leftFore, leftHand, leftChain;

    public WaterDemonModel(ModelPart root)
    {
        this.root = root;
        coil = WaterDemonMesh.get(root, "coil");
        tail = WaterDemonMesh.get(root, "tail");
        tail2 = WaterDemonMesh.get(root, "tail2");
        tail3 = WaterDemonMesh.get(root, "tail3");
        body = WaterDemonMesh.get(root, "body");
        rightGill = WaterDemonMesh.get(root, "right_gill");
        leftGill = WaterDemonMesh.get(root, "left_gill");
        head = WaterDemonMesh.get(root, "head");
        jaw = WaterDemonMesh.get(root, "jaw");
        lure = WaterDemonMesh.get(root, "lure");
        lure2 = WaterDemonMesh.get(root, "lure2");
        bulb = WaterDemonMesh.get(root, "bulb");
        rightArm = WaterDemonMesh.get(root, "right_arm");
        rightFore = WaterDemonMesh.get(root, "right_forearm");
        rightHand = WaterDemonMesh.get(root, "right_hand");
        rightChain = WaterDemonMesh.get(root, "right_chain");
        leftArm = WaterDemonMesh.get(root, "left_arm");
        leftFore = WaterDemonMesh.get(root, "left_forearm");
        leftHand = WaterDemonMesh.get(root, "left_hand");
        leftChain = WaterDemonMesh.get(root, "left_chain");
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
        float wave = Mth.sin(age * 0.06f), shake = Mth.sin(age * 2.1f) * strain + Mth.sin(age * 3f) * hit * 0.5f;

        // O corpo ondula como debaixo d'água.
        coil.yRot += Mth.sin(age * 0.02f) * 0.04f;
        body.xRot += wave * 0.05f + lean * 0.6f - roar * 0.3f + strain * 0.1f + Math.max(-lift, 0) * 0.5f - Math.max(lift, 0) * 0.15f;
        body.zRot += Mth.sin(age * 0.035f) * 0.07f * (1 - busy) + shake * 0.06f;
        body.y += lean * 2f;
        tail.yRot += Mth.sin(age * 0.07f) * 0.3f;
        tail2.yRot += Mth.sin(age * 0.07f - 0.9f) * 0.4f;
        tail3.yRot += Mth.sin(age * 0.07f - 1.8f) * 0.5f + hit * Mth.sin(age * 1.4f) * 0.4f;
        float gills = 0.2f + 0.35f * (0.5f + 0.5f * Mth.sin(age * 0.15f)) + roar * 0.5f;
        rightGill.yRot -= gills;
        leftGill.yRot += gills;

        // Cabeça: segue quem chega, a boca respira devagar, a bocarra escancara no rugido.
        float follow = 1 - roar * 0.7f;
        head.yRot += Mth.clamp(netHeadYaw, -45f, 45f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -30f, 30f) * Mth.DEG_TO_RAD * follow - roar * 0.5f - lean * 0.4f + shake * 0.04f;
        head.zRot += Mth.sin(age * 0.03f) * 0.05f;
        jaw.xRot += 0.12f + 0.12f * (0.5f + 0.5f * Mth.sin(age * 0.08f)) + roar * 0.9f + strain * 0.3f + lean * 0.2f;

        // A isca balança e pulsa; no debruçar ela desce e dança na frente do jogador.
        lure.xRot += Mth.sin(age * 0.05f) * 0.15f - lean * 0.5f;
        lure.zRot += Mth.sin(age * 0.037f) * 0.2f;
        lure2.xRot += Mth.sin(age * 0.05f - 0.7f) * 0.25f - lean * 0.6f + lean * Mth.sin(age * 0.25f) * 0.3f;
        float glow = 1f + 0.25f * Mth.sin(age * 0.2f) + roar * 0.5f + lean * 0.3f * Mth.sin(age * 0.5f);
        bulb.xScale = bulb.yScale = bulb.zScale = glow;

        // Braços com nadadeiras: flutuam; puxam os grilhões, erguem e batem na água, abrem no rugido, agarram as grades.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore,
                    hand = side == 0 ? rightHand : leftHand, chain = side == 0 ? rightChain : leftChain;
            arm.xRot += Mth.sin(age * 0.05f + side * 1.3f) * 0.12f * (1 - busy) + strain * 0.6f - lift * 2.4f + Math.max(-lift, 0) * 1.2f
                    - lean * 1.3f - roar * 0.3f;
            arm.zRot += s * (0.15f + roar * 0.9f + strain * 0.35f + 0.08f * Mth.sin(age * 0.05f)) + shake * 0.05f;
            fore.xRot += -strain * 0.5f - lift * 0.3f - lean * 0.4f - roar * 0.4f;
            hand.xRot += Mth.sin(age * 0.09f + side) * 0.2f + lean * 0.4f;
            chain.xRot += Mth.sin(age * 0.06f + side * 2) * 0.15f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.045f + side) * 0.12f + shake * 0.3f;
        }
    }
}
