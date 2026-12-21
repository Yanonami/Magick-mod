package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.GravityDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Oubliath, o demônio da Gravidade: flutua subindo e descendo, os três anéis giram em volta do
 * olho (cada um num eixo), os pedaços soltos orbitam a cintura, a pálpebra pisca devagar e o olho
 * segue o jogador. Ações: força os grilhões, ergue as mãos e puxa tudo para baixo, arregala o olho
 * com os anéis girando loucos, e se aproxima das grades encarando.
 */
public class GravityDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "gravity_demon"), "main");

    private final ModelPart root, body, eye, lid, rightArm, rightFore, rightHand, rightChain, leftArm, leftFore, leftHand, leftChain;
    private final ModelPart[] rings = new ModelPart[3], frags = new ModelPart[6];

    public GravityDemonModel(ModelPart root)
    {
        this.root = root;
        body = GravityDemonMesh.get(root, "body");
        eye = GravityDemonMesh.get(root, "eye");
        lid = GravityDemonMesh.get(root, "lid");
        rightArm = GravityDemonMesh.get(root, "right_arm");
        rightFore = GravityDemonMesh.get(root, "right_forearm");
        rightHand = GravityDemonMesh.get(root, "right_hand");
        rightChain = GravityDemonMesh.get(root, "right_chain");
        leftArm = GravityDemonMesh.get(root, "left_arm");
        leftFore = GravityDemonMesh.get(root, "left_forearm");
        leftHand = GravityDemonMesh.get(root, "left_hand");
        leftChain = GravityDemonMesh.get(root, "left_chain");
        for (int i = 0; i < 3; i++)
            rings[i] = GravityDemonMesh.get(root, "ring" + i);
        for (int i = 0; i < 6; i++)
            frags[i] = GravityDemonMesh.get(root, "frag" + i);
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
        float shake = Mth.sin(age * 2.3f) * strain + Mth.sin(age * 3.4f) * hit * 0.6f;

        // Flutua; desce de golpe quando puxa tudo para baixo.
        body.y += Mth.sin(age * 0.05f) * 1.5f - 1.5f + Math.max(-lift, 0) * 4f - Math.max(lift, 0) * 2f;
        body.xRot += lean * 0.35f - roar * 0.2f + shake * 0.03f;
        body.zRot += Mth.sin(age * 0.027f) * 0.05f * (1 - busy);
        body.z -= lean * 3f;

        // O olho segue o jogador; a pálpebra pisca devagar, abre toda no rugido e no encarar.
        eye.yRot += Mth.clamp(netHeadYaw, -60f, 60f) * Mth.DEG_TO_RAD;
        eye.xRot += Mth.clamp(headPitch, -40f, 40f) * Mth.DEG_TO_RAD + shake * 0.05f;
        float cycle = age % 140, blink = cycle < 10 ? Mth.sin(cycle / 10f * Mth.PI) : 0;
        float wide = Math.max(roar, lean);
        lid.xRot += -0.9f * wide + blink * 1.2f - 0.15f;
        lid.yScale = 1f + blink * 1.4f;

        // Anéis girando cada um no seu eixo (rápidos no rugido).
        float speed = 1f + roar * 4f + strain * 1.5f;
        rings[0].yRot += age * 0.03f * speed;
        rings[1].zRot += age * 0.025f * speed;
        rings[1].yRot -= age * 0.02f * speed;
        rings[2].xRot += age * 0.022f * speed;
        rings[2].yRot += age * 0.035f * speed;

        // Pedaços orbitando a cintura.
        for (int i = 0; i < 6; i++)
        {
            float a = age * 0.04f + i * Mth.TWO_PI / 6;
            float r = 7f + Mth.sin(age * 0.07f + i) * 1.5f + hit * 4f;
            frags[i].x = Mth.cos(a) * r;
            frags[i].z = Mth.sin(a) * r;
            frags[i].y += Mth.sin(age * 0.09f + i * 1.3f) * 1.5f;
            frags[i].yRot += age * 0.05f + i;
            frags[i].xRot += age * 0.04f;
        }

        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? 1 : -1;
            ModelPart arm = side == 0 ? rightArm : leftArm, fore = side == 0 ? rightFore : leftFore,
                    hand = side == 0 ? rightHand : leftHand, chain = side == 0 ? rightChain : leftChain;
            arm.xRot += Mth.sin(age * 0.04f + side * 2f) * 0.08f * (1 - busy) + strain * 0.5f - lift * 2.4f + Math.max(-lift, 0) * 1.2f
                    - lean * 1.0f - roar * 0.5f;
            arm.zRot += s * (0.15f + 0.05f * Mth.sin(age * 0.05f) + roar * 1.0f + strain * 0.3f) + shake * 0.05f;
            fore.xRot += -strain * 0.5f - lift * 0.4f - lean * 0.5f - roar * 0.2f;
            hand.xRot += Mth.sin(age * 0.07f + side) * 0.15f + roar * 0.6f;
            chain.xRot += Mth.sin(age * 0.05f + side * 2) * 0.12f - (fore.xRot + arm.xRot) * 0.85f;
            chain.zRot += Mth.cos(age * 0.045f + side) * 0.12f + shake * 0.3f;
        }
    }
}
