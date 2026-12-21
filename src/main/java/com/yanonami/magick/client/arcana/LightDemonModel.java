package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.LightDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Aurael, o demônio da Luz: ajoelhado, respira devagar, as asas abrem e fecham um pouco (as
 * quebradas tremem), a auréola rachada gira e oscila, a cabeça pende de lado como quem reza.
 * Ações: puxa as mãos presas, ergue as mãos juntas e bate no chão, abre as seis asas gritando, e se
 * inclina até as grades estendendo as mãos.
 */
public class LightDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "light_demon"), "main");

    private final ModelPart root, body, head, jaw, halo, rightArm, rightFore, rightHand, rightChain, leftArm, leftFore, leftHand, leftChain;
    private final ModelPart[] wings = new ModelPart[6], tips = new ModelPart[6];
    private final ModelPart[] hair = new ModelPart[6], rays = new ModelPart[9];
    private final ModelPart tabard, tabardBack;

    public LightDemonModel(ModelPart root)
    {
        this.root = root;
        body = LightDemonMesh.get(root, "body");
        head = LightDemonMesh.get(root, "head");
        jaw = LightDemonMesh.get(root, "jaw");
        halo = LightDemonMesh.get(root, "halo");
        tabard = LightDemonMesh.get(root, "tabard");
        tabardBack = LightDemonMesh.get(root, "tabard_back");
        for (int i = 0; i < 6; i++)
            hair[i] = LightDemonMesh.get(root, "hair" + i);
        for (int i = 0; i < 9; i++)
            rays[i] = LightDemonMesh.get(root, "ray" + i);
        rightArm = LightDemonMesh.get(root, "right_arm");
        rightFore = LightDemonMesh.get(root, "right_forearm");
        rightHand = LightDemonMesh.get(root, "right_hand");
        rightChain = LightDemonMesh.get(root, "right_chain");
        leftArm = LightDemonMesh.get(root, "left_arm");
        leftFore = LightDemonMesh.get(root, "left_forearm");
        leftHand = LightDemonMesh.get(root, "left_hand");
        leftChain = LightDemonMesh.get(root, "left_chain");
        for (int pair = 0; pair < 3; pair++)
            for (int side = 0; side < 2; side++)
            {
                String n = (side == 0 ? "right" : "left") + "_wing" + pair;
                wings[pair * 2 + side] = LightDemonMesh.get(root, n);
                tips[pair * 2 + side] = LightDemonMesh.get(root, n + "_tip");
            }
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
        float shake = Mth.sin(age * 2.4f) * strain + Mth.sin(age * 3.2f) * hit * 0.6f;
        float breath = Mth.sin(age * 0.05f);
        body.xRot += breath * 0.02f + lean * 0.45f - roar * 0.3f + Math.max(-lift, 0) * 0.4f + shake * 0.03f;
        body.y += Math.max(-lift, 0) * 1.5f - roar * 1.5f;
        float follow = 1 - roar * 0.8f;
        head.yRot += Mth.clamp(netHeadYaw, -50f, 50f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -30f, 30f) * Mth.DEG_TO_RAD * follow - roar * 0.7f + 0.15f * (1 - busy);
        head.zRot += Mth.sin(age * 0.018f) * 0.2f * (1 - busy) + shake * 0.05f;
        jaw.yScale = 1f + roar * 3f;
        halo.zRot += age * 0.01f + roar * Mth.sin(age * 0.5f) * 0.3f;
        halo.xRot += Mth.sin(age * 0.04f) * 0.1f;
        halo.y += Mth.sin(age * 0.06f) * 0.6f;
        // Cabelo de luz e tabardo ondulando; os raios da coroa pulsam.
        for (int i = 0; i < 6; i++)
            hair[i].xRot += Mth.sin(age * 0.07f + i * 0.8f) * 0.08f + roar * 0.5f - head.xRot * 0.6f;
        tabard.xRot += Mth.sin(age * 0.06f) * 0.05f - lean * 0.3f - body.xRot * 0.5f;
        tabardBack.xRot += Mth.sin(age * 0.06f + 1f) * 0.06f + roar * 0.3f;
        for (int i = 0; i < 9; i++)
            rays[i].yScale = 1f + 0.15f * Mth.sin(age * 0.15f + i) + roar * 0.6f;
        float spread = roar * 1.0f + strain * 0.3f + Math.max(lift, 0) * 0.5f;
        for (int i = 0; i < 6; i++)
        {
            int pair = i / 2;
            float s = i % 2 == 0 ? 1 : -1;
            float flap = Mth.sin(age * 0.06f + pair * 0.7f) * 0.08f;
            wings[i].yRot += s * (flap - spread * 0.6f) + (pair > 0 ? Mth.sin(age * 1.7f + i) * 0.02f * (1 + strain * 3) : 0);
            wings[i].zRot += s * (-spread * (0.5f - pair * 0.3f)) + breath * 0.03f * s;
            tips[i].zRot += s * spread * 0.3f + Mth.sin(age * 0.07f + i) * 0.05f;
        }
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore,
                    hand = side == 0 ? rightHand : leftHand, chain = side == 0 ? rightChain : leftChain;
            arm.xRot += Mth.sin(age * 0.04f + side * 2f) * 0.08f * (1 - busy) + strain * 0.5f - lift * 2.5f + Math.max(-lift, 0) * 1.3f
                    - lean * 1.1f - roar * 0.4f;
            arm.zRot += s * (0.05f + roar * 0.9f + strain * 0.3f) + shake * 0.05f;
            fore.xRot += -strain * 0.6f - lift * 0.5f - lean * 0.6f - roar * 0.3f;
            hand.xRot += Mth.sin(age * 0.08f + side) * 0.15f + lift * 0.4f;
            chain.xRot += Mth.sin(age * 0.05f + side * 2) * 0.1f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.045f + side) * 0.1f + shake * 0.3f;
        }
    }
}
