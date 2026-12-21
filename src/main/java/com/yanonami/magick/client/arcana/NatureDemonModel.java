package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.NatureDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Sylmorrow, o demônio da Natureza: o tronco range e balança devagar como uma árvore no vento, os
 * galhos da coroa mexem um por um, o musgo pendurado balança, as raízes se contorcem no chão e a
 * boca de lascas abre e fecha. Ações: força os grilhões rangendo, ergue os braços de raiz e bate,
 * ruge abrindo a coroa, e se curva até as grades.
 */
public class NatureDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "nature_demon"), "main");

    private final ModelPart root, body, head, jaw, rightArm, rightFore, rightHand, rightChain, leftArm, leftFore, leftHand, leftChain;
    private final ModelPart[] branches = new ModelPart[6], mosses = new ModelPart[6], roots = new ModelPart[8];

    public NatureDemonModel(ModelPart root)
    {
        this.root = root;
        body = NatureDemonMesh.get(root, "body");
        head = NatureDemonMesh.get(root, "head");
        jaw = NatureDemonMesh.get(root, "jaw");
        rightArm = NatureDemonMesh.get(root, "right_arm");
        rightFore = NatureDemonMesh.get(root, "right_forearm");
        rightHand = NatureDemonMesh.get(root, "right_hand");
        rightChain = NatureDemonMesh.get(root, "right_chain");
        leftArm = NatureDemonMesh.get(root, "left_arm");
        leftFore = NatureDemonMesh.get(root, "left_forearm");
        leftHand = NatureDemonMesh.get(root, "left_hand");
        leftChain = NatureDemonMesh.get(root, "left_chain");
        for (int i = 0; i < 6; i++)
        {
            branches[i] = NatureDemonMesh.get(root, "branch" + i);
            mosses[i] = NatureDemonMesh.get(root, "moss" + i);
        }
        for (int i = 0; i < 8; i++)
            roots[i] = NatureDemonMesh.get(root, "root" + i);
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
        float wind = Mth.sin(age * 0.025f) + 0.4f * Mth.sin(age * 0.061f);
        body.xRot += wind * 0.03f + lean * 0.4f - roar * 0.25f + Math.max(-lift, 0) * 0.3f + shake * 0.03f;
        body.zRot += wind * 0.04f * (1 - busy);
        body.y += Math.max(-lift, 0) * 1.5f + lean * 1.5f;
        for (int i = 0; i < 8; i++)
        {
            roots[i].xRot += Mth.sin(age * 0.05f + i * 1.1f) * 0.06f - hit * 0.2f + strain * Mth.sin(age * 1.5f + i) * 0.08f;
            roots[i].yRot += Mth.sin(age * 0.03f + i) * 0.05f;
        }
        float follow = 1 - roar * 0.7f;
        head.yRot += Mth.clamp(netHeadYaw, -50f, 50f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -30f, 30f) * Mth.DEG_TO_RAD * follow - roar * 0.5f + lean * 0.2f;
        head.zRot += wind * 0.05f + shake * 0.04f;
        jaw.xRot += 0.05f + roar * 0.75f + strain * 0.3f + Math.max(0, Mth.sin(age * 0.07f)) * 0.08f;
        for (int i = 0; i < 6; i++)
        {
            float s = i < 3 ? -1 : 1;
            branches[i].zRot += Mth.sin(age * 0.04f + i * 0.8f) * 0.06f + s * roar * 0.4f + shake * 0.05f;
            branches[i].xRot += Mth.cos(age * 0.035f + i) * 0.05f;
            mosses[i].xRot += Mth.sin(age * 0.07f + i * 1.3f) * 0.2f - branches[i].xRot;
            mosses[i].zRot += Mth.cos(age * 0.06f + i) * 0.15f - branches[i].zRot;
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
