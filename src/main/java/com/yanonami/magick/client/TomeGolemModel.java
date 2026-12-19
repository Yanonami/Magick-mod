package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.TomeGolemMesh;
import com.yanonami.magick.entity.TomeGolemEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Golem de Tomos. Animações: passo pesado e lento balançando a pilha de livros, braços pendendo
 * como pilhas; o livro da cabeça abre e fecha devagar (como se lesse); o pergaminho balança;
 * quatro livros abertos voam em volta batendo as capas como asas. Soco com os dois braços de cima para baixo;
 * arremesso com o braço direito; para puxar, o livro da cabeça se abre todo, os braços se abrem
 * e os livros orbitam rápido e mais perto.
 */
public class TomeGolemModel extends HierarchicalModel<TomeGolemEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "tome_golem"), "main");

    private final ModelPart root, body, head, pageRight, pageLeft, scroll, rightArm, leftArm, rightLeg, leftLeg;
    private final ModelPart[] orbit = new ModelPart[4], orbitA = new ModelPart[4], orbitB = new ModelPart[4];

    public TomeGolemModel(ModelPart root)
    {
        this.root = root;
        body = TomeGolemMesh.get(root, "body");
        head = TomeGolemMesh.get(root, "head");
        pageRight = TomeGolemMesh.get(root, "page_right");
        pageLeft = TomeGolemMesh.get(root, "page_left");
        scroll = TomeGolemMesh.get(root, "scroll");
        rightArm = TomeGolemMesh.get(root, "right_arm");
        leftArm = TomeGolemMesh.get(root, "left_arm");
        rightLeg = TomeGolemMesh.get(root, "right_leg");
        leftLeg = TomeGolemMesh.get(root, "left_leg");
        for (int i = 0; i < 4; i++)
        {
                orbit[i] = TomeGolemMesh.get(root, "orbit" + i);
            orbitA[i] = TomeGolemMesh.get(root, "orbit" + i + "_a");
            orbitB[i] = TomeGolemMesh.get(root, "orbit" + i + "_b");
        }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(TomeGolemEntity golem, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.55f;
        float amount = Math.min(limbSwingAmount, 1f);

        rightLeg.xRot = Mth.cos(walk) * 0.8f * amount;
        leftLeg.xRot = -Mth.cos(walk) * 0.8f * amount;
        body.zRot = Mth.cos(walk) * 0.07f * amount;
        body.y += Math.abs(Mth.sin(walk)) * -0.8f * amount + Mth.sin(age * 0.05f) * 0.3f;
        rightArm.xRot = -Mth.cos(walk) * 0.5f * amount;
        leftArm.xRot = Mth.cos(walk) * 0.5f * amount;
        rightArm.zRot = 0.06f + Mth.sin(age * 0.06f) * 0.03f;
        leftArm.zRot = -0.06f - Mth.sin(age * 0.06f) * 0.03f;
        scroll.xRot = -Mth.cos(walk) * 0.3f * amount + Mth.sin(age * 0.07f) * 0.05f;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD * 0.6f;
        // O livro da cabeça folheando devagar.
        float read = 0.45f + Mth.sin(age * 0.05f) * 0.12f;

        float orbitSpeed = 0.05f, orbitRadius = 12f, orbitBob = 2f;

        // Soco duplo de cima para baixo.
        if (attackTime > 0f)
        {
            float lift = attackTime < 0.4f ? attackTime / 0.4f : 0f;
            float slam = attackTime >= 0.4f ? Mth.sin((attackTime - 0.4f) / 0.6f * Mth.PI) : 0f;
            rightArm.xRot = -2.6f * lift - 1.0f * slam;
            leftArm.xRot = -2.6f * lift - 1.0f * slam;
            body.xRot = -0.12f * lift + 0.25f * slam;
        }

        // Arremesso com o braço direito.
        float toss = golem.throwAnim(age);
        if (toss > 0f)
        {
            float back = toss < 0.4f ? toss / 0.4f : 1f - (toss - 0.4f) / 0.6f;
            float swing = toss >= 0.4f ? Mth.sin((toss - 0.4f) / 0.6f * Mth.PI) : 0f;
            rightArm.xRot = -2.4f * back - 1.4f * swing;
            body.yRot = -0.3f * back + 0.25f * swing;
        }

        // Puxão gravitacional: livro aberto, braços abertos, órbita rápida e próxima.
        float pull = golem.pullAnim(age);
        if (pull > 0f)
        {
            float open = Mth.sin(Math.min(pull * 4f, 1f) * Mth.HALF_PI) * (pull > 0.85f ? (1f - pull) / 0.15f : 1f);
            read = Mth.lerp(open, read, -0.15f);
            head.y -= 2.5f * open;
            rightArm.zRot += 0.9f * open;
            leftArm.zRot -= 0.9f * open;
            rightArm.xRot = Mth.lerp(open, rightArm.xRot, -0.7f);
            leftArm.xRot = Mth.lerp(open, leftArm.xRot, -0.7f);
            body.xRot -= 0.1f * open;
            orbitSpeed += 0.2f * open;
            orbitRadius -= 3f * open;
            orbitBob += 1f * open;
            head.zRot = Mth.sin(age * 0.9f) * 0.03f * open;
        }
        pageRight.zRot = read;
        pageLeft.zRot = -read;

        for (int i = 0; i < 4; i++)
        {
            float a = age * orbitSpeed + i * Mth.HALF_PI;
            orbit[i].x = Mth.cos(a) * orbitRadius;
            orbit[i].z = Mth.sin(a) * orbitRadius;
            orbit[i].y += Mth.sin(age * 0.08f + i * 1.7f) * orbitBob - i % 2 * 3f;
            orbit[i].yRot = -a;
            orbit[i].zRot = Mth.sin(age * 0.1f + i) * 0.25f;
            // As capas batem como asas.
            float flap = Mth.sin(age * (0.35f + orbitSpeed) + i * 1.9f) * 0.45f;
            orbitA[i].zRot = -0.5f - flap;
            orbitB[i].zRot = 0.5f + flap;
        }
    }
}
