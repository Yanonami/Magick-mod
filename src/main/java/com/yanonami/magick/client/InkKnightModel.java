package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.InkKnightMesh;
import com.yanonami.magick.entity.InkKnightEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Cavaleiro Nanquim (baixinho e parrudo). Animações: anda bamboleando de um lado para o outro
 * com passinhos curtos, o tinteiro-cabeça chacoalha e a pena balança, as pontas do cachecol
 * esvoaçam para trás quando ele anda (e caem paradas), o pincel-lança fica em pé na mão; estocada
 * com o pincel abaixado; sacode o pincel por cima da cabeça para arremessar tinta; para invocar
 * Borrões, ergue o pincel com as duas mãos e bate no chão.
 */
public class InkKnightModel extends HierarchicalModel<InkKnightEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ink_knight"), "main");

    private final ModelPart root, body, scarf, front0, front1, back0, back1, back2, head, plume, backpack;
    private final ModelPart rightArm, leftArm, brush, rightLeg, leftLeg;

    public InkKnightModel(ModelPart root)
    {
        this.root = root;
        body = InkKnightMesh.get(root, "body");
        scarf = InkKnightMesh.get(root, "scarf");
        front0 = InkKnightMesh.get(root, "scarf_front0");
        front1 = InkKnightMesh.get(root, "scarf_front1");
        back0 = InkKnightMesh.get(root, "scarf_back0");
        back1 = InkKnightMesh.get(root, "scarf_back1");
        back2 = InkKnightMesh.get(root, "scarf_back2");
        head = InkKnightMesh.get(root, "head");
        plume = InkKnightMesh.get(root, "plume");
        backpack = InkKnightMesh.get(root, "backpack");
        rightArm = InkKnightMesh.get(root, "right_arm");
        leftArm = InkKnightMesh.get(root, "left_arm");
        brush = InkKnightMesh.get(root, "brush");
        rightLeg = InkKnightMesh.get(root, "right_leg");
        leftLeg = InkKnightMesh.get(root, "left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(InkKnightEntity knight, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.9f;
        float amount = Math.min(limbSwingAmount * 1.2f, 1f);
        float step = Mth.cos(walk);

        // Bamboleio de passinhos curtos.
        rightLeg.xRot = step * 0.9f * amount;
        leftLeg.xRot = -step * 0.9f * amount;
        body.zRot = Mth.sin(walk) * 0.1f * amount + Mth.sin(age * 0.05f) * 0.015f;
        body.y -= Math.abs(Mth.sin(walk)) * 1.0f * amount;
        body.y += Mth.sin(age * 0.09f) * 0.2f;
        leftArm.xRot = step * 0.6f * amount;
        leftArm.zRot = -0.18f - Mth.sin(age * 0.07f) * 0.04f;
        backpack.xRot = Math.abs(Mth.sin(walk)) * 0.1f * amount;

        // Pincel-lança em pé na mão.
        rightArm.xRot = -0.4f - step * 0.1f * amount;
        brush.xRot = 0.4f + step * 0.1f * amount;
        rightArm.zRot = 0.15f;

        // Tinteiro chacoalhando e a pena balançando.
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD * 0.5f;
        head.zRot = -body.zRot * 0.6f + Mth.sin(walk * 2f) * 0.03f * amount;
        plume.xRot += Mth.sin(age * 0.11f) * 0.08f - Math.abs(Mth.sin(walk)) * 0.25f * amount;
        plume.zRot += Mth.sin(age * 0.08f) * 0.08f;

        // Cachecol: pontas caídas paradas, esvoaçando para trás andando.
        float flutter = Mth.sin(age * 0.35f);
        back0.xRot = Mth.lerp(amount, -1.25f, -0.25f) + flutter * 0.08f * (0.3f + amount);
        back1.xRot = Mth.lerp(amount, 0.1f, 0.15f) + Mth.sin(age * 0.35f - 0.8f) * 0.18f * (0.3f + amount);
        back2.xRot = Mth.sin(age * 0.35f - 1.6f) * 0.25f * (0.3f + amount);
        back0.yRot = Mth.sin(age * 0.06f) * 0.1f;
        front0.xRot = 0.15f + amount * 0.5f + flutter * 0.05f;
        front1.xRot = 0.1f + Mth.sin(age * 0.3f - 0.6f) * 0.12f * (0.3f + amount);
        front0.zRot = Mth.sin(walk) * 0.15f * amount;

        // Estocada: abaixa o pincel como lança e empurra.
        if (attackTime > 0f)
        {
            float thrust = Mth.sin(attackTime * Mth.PI);
            rightArm.xRot = Mth.lerp(thrust, rightArm.xRot, -1.5f);
            brush.xRot = Mth.lerp(thrust, brush.xRot, 1.57f);
            rightArm.z -= 2.5f * thrust;
            body.yRot = 0.3f * thrust;
        }

        // Sacudida do pincel por cima da cabeça.
        float flick = knight.flickAnim(age);
        if (flick > 0f)
        {
            float back = flick < 0.45f ? flick / 0.45f : 1f - (flick - 0.45f) / 0.55f;
            float forward = flick > 0.45f ? Mth.sin((flick - 0.45f) / 0.55f * Mth.PI) : 0f;
            rightArm.xRot = -0.4f - 2.5f * back - 0.6f * forward;
            brush.xRot = 0.4f - 0.6f * back + 1.2f * forward;
            body.xRot = -0.12f * back + 0.18f * forward;
        }

        // Invocação: ergue com as duas mãos e bate no chão.
        float summon = knight.summonAnim(age);
        if (summon > 0f)
        {
            float raise = summon < 0.5f ? Mth.sin(summon / 0.5f * Mth.HALF_PI) : 1f - Mth.clamp((summon - 0.5f) / 0.15f, 0f, 1f);
            float slam = summon > 0.5f ? 1f - Mth.clamp((summon - 0.8f) / 0.2f, 0f, 1f) : 0f;
            rightArm.xRot = -0.4f - 2.7f * raise - 0.5f * slam;
            leftArm.xRot = -2.7f * raise - 0.9f * slam;
            leftArm.zRot = -0.18f + 0.3f * (raise + slam);
            rightArm.zRot = 0.15f - 0.3f * (raise + slam);
            body.xRot = 0.3f * slam - 0.1f * raise;
            body.y += 1.2f * slam;
        }
    }
}
