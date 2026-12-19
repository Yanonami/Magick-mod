package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.GroveKnightMesh;
import com.yanonami.magick.entity.GroveKnightEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Cavaleiro do Bosque (fera). Animações: passo pesado de quatro patas, cabeçorra baixa balançando,
 * mandíbula mastigando, samambaias do lombo tremendo, manto de folhas balançando; chifrada de baixo
 * para cima; investida com a cabeça abaixada e a galhada apontada para a frente, raspando a pata
 * antes de correr; para as raízes, empina nas patas de trás e pisa forte; tonto, balança a cabeça;
 * ao ver alguém cortar uma árvore, ergue a cabeça e ruge de boca aberta.
 */
public class GroveKnightModel extends HierarchicalModel<GroveKnightEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "grove_knight"), "main");

    private final ModelPart root, body, cape, neck, head, jaw, antlerRight, antlerLeft, tail;
    private final ModelPart frontRight, frontLeft, backRight, backLeft;
    private final ModelPart[] ferns = new ModelPart[4];

    public GroveKnightModel(ModelPart root)
    {
        this.root = root;
        body = GroveKnightMesh.get(root, "body");
        cape = GroveKnightMesh.get(root, "cape");
        neck = GroveKnightMesh.get(root, "neck");
        head = GroveKnightMesh.get(root, "head");
        jaw = GroveKnightMesh.get(root, "jaw");
        antlerRight = GroveKnightMesh.get(root, "antler_right");
        antlerLeft = GroveKnightMesh.get(root, "antler_left");
        tail = GroveKnightMesh.get(root, "tail");
        frontRight = GroveKnightMesh.get(root, "front_right_leg");
        frontLeft = GroveKnightMesh.get(root, "front_left_leg");
        backRight = GroveKnightMesh.get(root, "back_right_leg");
        backLeft = GroveKnightMesh.get(root, "back_left_leg");
        for (int i = 0; i < 4; i++)
            ferns[i] = GroveKnightMesh.get(root, "fern" + i);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(GroveKnightEntity knight, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.6f;
        float amount = Math.min(limbSwingAmount, 1f);

        // Passo pesado de quatro patas (diagonais juntas).
        frontRight.xRot = Mth.cos(walk) * 0.7f * amount;
        backLeft.xRot = Mth.cos(walk) * 0.7f * amount;
        frontLeft.xRot = Mth.cos(walk + Mth.PI) * 0.7f * amount;
        backRight.xRot = Mth.cos(walk + Mth.PI) * 0.7f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 0.8f * amount - Mth.sin(age * 0.06f) * 0.25f;
        body.zRot = Mth.sin(walk) * 0.03f * amount;

        // Cabeçorra baixa balançando; mandíbula mastigando.
        neck.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.4f;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.3f;
        head.xRot = headPitch * Mth.DEG_TO_RAD * 0.5f + Mth.sin(walk) * 0.06f * amount + Mth.sin(age * 0.05f) * 0.03f;
        float open = Math.max(0f, Mth.sin(age * 0.07f)) * 0.08f;

        // Lombo vivo: samambaias tremendo, manto e rabo.
        for (int i = 0; i < 4; i++)
            ferns[i].zRot += Mth.sin(age * 0.12f + i * 1.3f) * 0.12f + Mth.sin(walk) * 0.1f * amount;
        cape.zRot = Mth.sin(walk) * 0.04f * amount;
        cape.y += Math.abs(Mth.sin(walk)) * 0.3f * amount;
        tail.yRot = Mth.sin(age * 0.08f) * 0.25f;

        // Chifrada: abaixa e joga a cabeça para cima.
        if (attackTime > 0f)
        {
            float down = attackTime < 0.4f ? attackTime / 0.4f : 0f;
            float up = attackTime >= 0.4f ? Mth.sin((attackTime - 0.4f) / 0.6f * Mth.PI) : 0f;
            neck.xRot += 0.45f * down - 0.8f * up;
            head.xRot += 0.3f * down - 0.4f * up;
            open = Math.max(open, 0.3f * up);
        }

        // Investida: raspa a pata, abaixa a cabeça com a galhada para a frente e galopa.
        float charge = knight.chargeAnim(age);
        if (charge > 0f)
        {
            float t = charge * GroveKnightEntity.CHARGE_TICKS;
            if (t < 6f)
            {
                frontRight.xRot = -0.5f + Mth.sin(t * 1.6f) * 0.5f; // raspando o chão
                neck.xRot += 0.4f;
            }
            else
            {
                float gallop = age * 0.9f;
                frontRight.xRot = frontLeft.xRot = Mth.cos(gallop) * 0.9f;
                backRight.xRot = backLeft.xRot = Mth.cos(gallop + Mth.PI) * 0.9f;
                neck.xRot += 0.55f;
                head.xRot += 0.5f;
                body.xRot = Mth.sin(gallop) * 0.06f;
            }
        }

        // Raízes: empina nas patas de trás e pisa forte.
        float roots = knight.rootsAnim(age);
        if (roots > 0f)
        {
            float rear = roots < 0.45f ? Mth.sin(roots / 0.45f * Mth.HALF_PI) : 0f;
            float slam = roots >= 0.45f && roots < 0.6f ? 1f : 0f;
            float settle = roots >= 0.6f ? 1f - (roots - 0.6f) / 0.4f : 0f;
            body.xRot -= 0.6f * rear - 0.08f * slam;
            body.y -= 4f * rear;
            frontRight.xRot = frontLeft.xRot = -1.1f * rear + 0.15f * settle;
            frontRight.y -= 3f * rear;
            frontLeft.y -= 3f * rear;
            neck.xRot -= 0.4f * rear - 0.3f * slam;
            open = Math.max(open, 0.6f * rear);
            body.y += 1.2f * slam;
        }

        // Tonto: cabeça balançando.
        float dizzy = knight.dizzyAnim(age);
        if (dizzy > 0f)
        {
            float d = Mth.sin(dizzy * Mth.PI);
            head.zRot = Mth.sin(age * 0.6f) * 0.3f * d;
            neck.xRot += 0.3f * d;
        }

        // Rugido de raiva.
        float angry = knight.angryAnim(age);
        if (angry > 0f)
        {
            float a = Mth.sin(angry * Mth.PI);
            neck.xRot -= 0.6f * a;
            head.xRot -= 0.3f * a;
            open = Math.max(open, 0.9f * a);
            head.zRot += Mth.sin(age * 1.5f) * 0.05f * a;
        }
        jaw.xRot = open;
        antlerRight.zRot -= Mth.sin(age * 0.08f) * 0.02f;
        antlerLeft.zRot += Mth.sin(age * 0.08f + 0.5f) * 0.02f;
    }
}
