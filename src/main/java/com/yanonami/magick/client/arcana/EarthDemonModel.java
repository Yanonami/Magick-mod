package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.EarthDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Gorrumak, o demônio da Terra: respira devagar como uma montanha, cada um dos seus olhos pisca no
 * seu tempo (e todos seguem o jogador), os ombros rangem. Ações: força os grilhões, ergue os punhos
 * e esmaga o chão, ruge abrindo todos os olhos de uma vez, e encosta a cabeça nas grades com os
 * olhos arregalados.
 */
public class EarthDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "earth_demon"), "main");
    private static final int EYES = 15;

    private final ModelPart root, body, head, jaw, rightLeg, rightShin, leftLeg, leftShin, rightArm, rightFore, rightChain, leftArm, leftFore, leftChain;
    private final ModelPart[] eyes = new ModelPart[EYES];

    public EarthDemonModel(ModelPart root)
    {
        this.root = root;
        body = EarthDemonMesh.get(root, "body");
        head = EarthDemonMesh.get(root, "head");
        jaw = EarthDemonMesh.get(root, "jaw");
        rightLeg = EarthDemonMesh.get(root, "right_leg");
        rightShin = EarthDemonMesh.get(root, "right_shin");
        leftLeg = EarthDemonMesh.get(root, "left_leg");
        leftShin = EarthDemonMesh.get(root, "left_shin");
        rightArm = EarthDemonMesh.get(root, "right_arm");
        rightFore = EarthDemonMesh.get(root, "right_forearm");
        rightChain = EarthDemonMesh.get(root, "right_chain");
        leftArm = EarthDemonMesh.get(root, "left_arm");
        leftFore = EarthDemonMesh.get(root, "left_forearm");
        leftChain = EarthDemonMesh.get(root, "left_chain");
        for (int i = 0; i < EYES; i++)
            eyes[i] = EarthDemonMesh.get(root, "eye" + i);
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
        float breath = Mth.sin(age * 0.035f), shake = Mth.sin(age * 2.2f) * strain + Mth.sin(age * 3.3f) * hit * 0.7f;

        body.y += breath * 0.6f + lean * 2f + Math.max(-lift, 0) * 3f;
        body.xRot += breath * 0.025f + lean * 0.3f - roar * 0.3f + Math.max(-lift, 0) * 0.35f - Math.max(lift, 0) * 0.25f + shake * 0.03f;
        body.zRot += Mth.sin(age * 0.018f) * 0.04f * (1 - busy) + shake * 0.02f;
        rightLeg.xRot -= lean * 0.3f + Math.max(-lift, 0) * 0.3f;
        leftLeg.xRot -= lean * 0.3f + Math.max(-lift, 0) * 0.3f;
        rightShin.xRot += lean * 0.5f + Math.max(-lift, 0) * 0.45f;
        leftShin.xRot += lean * 0.5f + Math.max(-lift, 0) * 0.45f;

        float follow = 1 - roar * 0.6f;
        head.yRot += Mth.clamp(netHeadYaw, -40f, 40f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -30f, 30f) * Mth.DEG_TO_RAD * follow - roar * 0.5f - lean * 0.3f + shake * 0.05f;
        jaw.xRot += 0.05f + roar * 0.7f + strain * 0.25f + Math.max(0, Mth.sin(age * 0.05f)) * 0.06f;

        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore, chain = side == 0 ? rightChain : leftChain;
            // Apoiado nos punhos, um de cada vez troca o peso.
            float shift = Mth.sin(age * 0.025f + side * Mth.PI) * (1 - busy);
            arm.xRot += shift * 0.06f + strain * 0.5f - lift * 2.6f + Math.max(-lift, 0) * 1.4f - lean * 1.1f - roar * 0.5f;
            arm.zRot += s * (0.05f + roar * 0.8f + strain * 0.25f) + shake * 0.04f;
            fore.xRot += -strain * 0.5f - lift * 0.5f - lean * 0.5f - roar * 0.3f;
            arm.y += Math.max(shift, 0) * -0.8f;
            chain.xRot += Mth.sin(age * 0.06f + side * 2) * 0.1f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.05f + side) * 0.1f + shake * 0.3f;
        }

        // Olhos: cada um pisca no seu ritmo; arregalam no rugido e no debruçar.
        float wide = Math.max(roar, lean);
        for (int i = 0; i < EYES; i++)
        {
            float cycle = (age + i * 37.3f) % (90 + i * 13);
            float blink = cycle < 6 ? Math.abs(Mth.sin(cycle / 6f * Mth.PI)) : 0;
            if (hit > 0)
                blink = Math.max(blink, hit);
            float open = Math.max(0.08f, (1 - blink)) * (1 + wide * 0.35f);
            eyes[i].yScale = open;
            eyes[i].xScale = 1 + wide * 0.25f;
            eyes[i].x += Mth.clamp(netHeadYaw, -40f, 40f) * 0.004f;
        }
    }
}
