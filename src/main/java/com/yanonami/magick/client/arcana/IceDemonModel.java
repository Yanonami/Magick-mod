package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.IceDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Hrimvald, o demônio do Gelo: agachado e magro, balança devagar, inclina o crânio de lado como
 * uma coruja (de repente, aos trancos), a mandíbula solta bate de frio, os chifres rangem. Ações:
 * força os grilhões, ergue as garras e crava no chão, ruge com o crânio para o alto, e estica o
 * pescoço comprido pelas grades.
 */
public class IceDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ice_demon"), "main");

    private final ModelPart root, body, neck, head, jaw, rightLeg, leftLeg, rightShin, leftShin, rightAntler, leftAntler,
            rightArm, rightFore, rightHand, rightChain, leftArm, leftFore, leftHand, leftChain;

    public IceDemonModel(ModelPart root)
    {
        this.root = root;
        body = IceDemonMesh.get(root, "body");
        neck = IceDemonMesh.get(root, "neck");
        head = IceDemonMesh.get(root, "head");
        jaw = IceDemonMesh.get(root, "jaw");
        rightLeg = IceDemonMesh.get(root, "right_leg");
        leftLeg = IceDemonMesh.get(root, "left_leg");
        rightShin = IceDemonMesh.get(root, "right_shin");
        leftShin = IceDemonMesh.get(root, "left_shin");
        rightAntler = IceDemonMesh.get(root, "right_antler");
        leftAntler = IceDemonMesh.get(root, "left_antler");
        rightArm = IceDemonMesh.get(root, "right_arm");
        rightFore = IceDemonMesh.get(root, "right_forearm");
        rightHand = IceDemonMesh.get(root, "right_hand");
        rightChain = IceDemonMesh.get(root, "right_chain");
        leftArm = IceDemonMesh.get(root, "left_arm");
        leftFore = IceDemonMesh.get(root, "left_forearm");
        leftHand = IceDemonMesh.get(root, "left_hand");
        leftChain = IceDemonMesh.get(root, "left_chain");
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
        float sway = Mth.sin(age * 0.03f), shake = Mth.sin(age * 2.4f) * strain + Mth.sin(age * 3.2f) * hit * 0.6f;

        body.xRot += sway * 0.03f + lean * 0.35f - roar * 0.35f + Math.max(-lift, 0) * 0.4f - Math.max(lift, 0) * 0.2f + shake * 0.03f;
        body.zRot += Mth.sin(age * 0.021f) * 0.05f * (1 - busy);
        body.y += Mth.sin(age * 0.06f) * 0.4f + lean * 2f + Math.max(-lift, 0) * 2f;
        float crouch = lean + Math.max(-lift, 0);
        rightLeg.xRot -= crouch * 0.25f;
        leftLeg.xRot -= crouch * 0.25f;
        rightShin.xRot += crouch * 0.3f;
        leftShin.xRot += crouch * 0.3f;

        // Pescoço estica no debruçar e no rugido; crânio vira de lado aos trancos, como uma coruja.
        neck.xRot += lean * 0.7f - roar * 0.5f + shake * 0.05f;
        float owl = Mth.sin(age * 0.012f);
        float snapTilt = Math.signum(owl) * Math.min(1f, Math.abs(owl) * 3f);
        float follow = 1 - roar * 0.8f;
        head.yRot += Mth.clamp(netHeadYaw, -60f, 60f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -35f, 35f) * Mth.DEG_TO_RAD * follow - roar * 0.7f - lean * 0.3f;
        head.zRot += snapTilt * 0.4f * (1 - busy) + lean * Mth.sin(age * 0.15f) * 0.3f;
        float chatter = Mth.sin(age * 1.6f) * 0.06f * (0.5f + 0.5f * Mth.sin(age * 0.05f));
        jaw.xRot += 0.08f + Math.max(0, chatter) + roar * 0.8f + strain * 0.3f + lean * 0.25f;
        rightAntler.zRot += shake * 0.04f + roar * 0.08f;
        leftAntler.zRot -= shake * 0.04f + roar * 0.08f;

        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore,
                    hand = side == 0 ? rightHand : leftHand, chain = side == 0 ? rightChain : leftChain;
            arm.xRot += Mth.sin(age * 0.035f + side * 2f) * 0.08f * (1 - busy) + strain * 0.5f - lift * 2.5f + Math.max(-lift, 0) * 1.3f
                    - lean * 1.2f - roar * 0.4f;
            arm.zRot += s * (0.08f + roar * 0.9f + strain * 0.3f) + shake * 0.05f;
            fore.xRot += -strain * 0.6f - lift * 0.5f - lean * 0.6f - roar * 0.3f;
            hand.xRot += Mth.sin(age * 0.08f + side) * 0.15f + lift * 0.4f;
            chain.xRot += Mth.sin(age * 0.05f + side * 2) * 0.1f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.045f + side) * 0.1f + shake * 0.3f;
        }
    }
}
