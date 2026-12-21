package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.AirDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Kaw'thruun, o demônio do Ar: corvo agachado, a cabeça dá trancos como um pássaro (vira e para de
 * repente), inclina para olhar com um olho, o bico abre e fecha, a cauda abana e as asas se ajeitam.
 * Ações: puxa as asas presas, ergue as asas e bate no chão, abre as asas grasnando com o bico
 * escancarado, e estica o pescoço pelas grades.
 */
public class AirDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "air_demon"), "main");

    private final ModelPart root, body, neck, head, jaw, tail, rightLeg, leftLeg, rightArm, rightFore, rightHand, rightChain,
            leftArm, leftFore, leftHand, leftChain;

    public AirDemonModel(ModelPart root)
    {
        this.root = root;
        body = AirDemonMesh.get(root, "body");
        neck = AirDemonMesh.get(root, "neck");
        head = AirDemonMesh.get(root, "head");
        jaw = AirDemonMesh.get(root, "jaw");
        tail = AirDemonMesh.get(root, "tail");
        rightLeg = AirDemonMesh.get(root, "right_leg");
        leftLeg = AirDemonMesh.get(root, "left_leg");
        rightArm = AirDemonMesh.get(root, "right_arm");
        rightFore = AirDemonMesh.get(root, "right_forearm");
        rightHand = AirDemonMesh.get(root, "right_hand");
        rightChain = AirDemonMesh.get(root, "right_chain");
        leftArm = AirDemonMesh.get(root, "left_arm");
        leftFore = AirDemonMesh.get(root, "left_forearm");
        leftHand = AirDemonMesh.get(root, "left_hand");
        leftChain = AirDemonMesh.get(root, "left_chain");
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
        body.xRot += Mth.sin(age * 0.05f) * 0.02f + lean * 0.35f - roar * 0.3f + Math.max(-lift, 0) * 0.3f + shake * 0.03f;
        body.y += Mth.sin(age * 0.05f) * 0.3f + Math.max(-lift, 0) * 1.5f;
        rightLeg.xRot -= Math.max(-lift, 0) * 0.2f;
        leftLeg.xRot -= Math.max(-lift, 0) * 0.2f;
        tail.xRot += Mth.sin(age * 0.09f) * 0.06f + roar * 0.3f;
        tail.yRot += Mth.sin(age * 0.13f) * 0.1f;
        // Trancos de pássaro: o olhar pula de um ângulo para outro e fica parado.
        float step = (float) Math.floor(age / 22f);
        float jerk = Mth.sin(step * 2.3f) * 0.5f;
        float tilt = Mth.sin(step * 1.7f) * 0.35f;
        float follow = 1 - roar * 0.8f;
        neck.xRot += lean * 0.7f - roar * 0.4f + shake * 0.05f;
        head.yRot += (Mth.clamp(netHeadYaw, -50f, 50f) * Mth.DEG_TO_RAD + jerk * (1 - busy)) * follow;
        head.xRot += Mth.clamp(headPitch, -30f, 30f) * Mth.DEG_TO_RAD * follow - roar * 0.6f;
        head.zRot += tilt * (1 - busy);
        float caw = (age % 90) < 8 ? Mth.sin((age % 90) / 8f * Mth.PI) : 0;
        jaw.xRot += 0.04f + roar * 0.9f + caw * 0.5f * (1 - busy) + strain * 0.3f + lean * 0.2f;
        // As asas fazem o papel dos braços; no rugido elas abrem.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore,
                    hand = side == 0 ? rightHand : leftHand, chain = side == 0 ? rightChain : leftChain;
            arm.xRot += Mth.sin(age * 0.04f + side * 2f) * 0.04f * (1 - busy) + strain * 0.4f - lift * 2.2f - lean * 0.8f;
            arm.zRot += s * (roar * 1.3f + strain * 0.3f + Math.max(lift, 0) * 0.6f) + shake * 0.05f;
            fore.zRot += s * roar * 0.5f;
            fore.xRot += -strain * 0.4f - lift * 0.4f;
            hand.zRot += s * (roar * 0.4f + Mth.sin(age * 0.1f + side) * 0.05f);
            chain.xRot += Mth.sin(age * 0.05f + side * 2) * 0.1f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.045f + side) * 0.1f + shake * 0.3f - (arm.zRot + fore.zRot) * 0.85f;
        }
    }
}
