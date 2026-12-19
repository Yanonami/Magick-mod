package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.FurnaceKnightMesh;
import com.yanonami.magick.entity.FurnaceKnightEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Cavaleiro Fornalha. Animações: marcha dura de máquina (corpo balançando de um lado para o outro,
 * a portinhola batendo a cada passo), chaminé "bufando", tampo virando para onde olha; em combate
 * ergue a grelha na frente do corpo; bloqueando, o corpo recua com o impacto; estocada com a
 * lança-garfo; no jato, abre a portinhola de vez e firma os braços.
 */
public class FurnaceKnightModel extends HierarchicalModel<FurnaceKnightEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "furnace_knight"), "main");

    private final ModelPart root, body, hatch, head, chimney, rightArm, leftArm, fork, shield, rightLeg, leftLeg;

    public FurnaceKnightModel(ModelPart root)
    {
        this.root = root;
        body = FurnaceKnightMesh.get(root, "body");
        hatch = FurnaceKnightMesh.get(root, "hatch");
        head = FurnaceKnightMesh.get(root, "head");
        chimney = FurnaceKnightMesh.get(root, "chimney");
        rightArm = FurnaceKnightMesh.get(root, "right_arm");
        leftArm = FurnaceKnightMesh.get(root, "left_arm");
        fork = FurnaceKnightMesh.get(root, "fork");
        shield = FurnaceKnightMesh.get(root, "shield");
        rightLeg = FurnaceKnightMesh.get(root, "right_leg");
        leftLeg = FurnaceKnightMesh.get(root, "left_leg");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(FurnaceKnightEntity knight, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.6662f;
        float amount = Math.min(limbSwingAmount, 1f);
        float step = Mth.cos(walk);

        // Marcha dura.
        rightLeg.xRot = step * 0.9f * amount;
        leftLeg.xRot = -step * 0.9f * amount;
        body.zRot = step * 0.07f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 0.9f * amount;
        rightArm.xRot = -step * 0.55f * amount;
        leftArm.xRot = step * 0.55f * amount;
        float idle = Mth.sin(age * 0.07f);
        rightArm.zRot = 0.08f + idle * 0.03f;
        leftArm.zRot = -0.08f - idle * 0.03f;

        // Tampo olha em volta; chaminé bufando; portinhola batendo nos passos.
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.6f;
        float puff = Math.max(0f, Mth.sin(age * 0.25f));
        chimney.yScale = 1f + puff * 0.12f;
        chimney.xScale = chimney.zScale = 1f + puff * 0.08f;
        chimney.zRot = Mth.sin(age * 0.1f) * 0.05f;
        hatch.xRot = Math.abs(Mth.sin(walk * 2f)) * 0.18f * amount + Math.max(0f, Mth.sin(age * 0.3f) - 0.9f) * 1.2f;

        // Em combate: grelha erguida na frente do corpo.
        float guard = knight.isAggressive() ? 1f : 0f;
        float block = knight.blockAnim(age);
        float blockPose = block > 0f ? Mth.sin(Math.min(block * 2f, 1f) * Mth.HALF_PI) : 0f;
        float g = Math.max(guard * 0.75f, blockPose);
        if (g > 0f)
        {
            leftArm.xRot = Mth.lerp(g, leftArm.xRot, -1.15f);
            leftArm.yRot = -0.55f * g;
            shield.yRot = Mth.HALF_PI * g;
            shield.x -= 2.5f * g;
            shield.z -= 2f * g;
        }
        if (block > 0f)
        {
            float recoil = Mth.sin(block * Mth.PI);
            body.xRot -= 0.18f * recoil;
            body.z += 0.8f * recoil;
        }

        // Lança-garfo: recua e espeta para a frente.
        if (attackTime > 0f)
        {
            float pull = attackTime < 0.35f ? attackTime / 0.35f : 0f;
            float stab = attackTime >= 0.35f ? Mth.sin((attackTime - 0.35f) / 0.65f * Mth.PI) : 0f;
            rightArm.xRot = -0.3f * pull - 1.35f * stab;
            rightArm.z += 2.5f * pull - 3.5f * stab;
            fork.xRot += 0.15f * stab - 0.25f * pull;
            body.yRot = -0.15f * pull + 0.2f * stab;
            body.xRot += 0.1f * stab;
        }
        else
        {
            // Em guarda: garfo apontado para a frente.
            rightArm.xRot = Mth.lerp(knight.isAggressive() ? 1f : 0f, rightArm.xRot, -0.45f);
        }

        // Jato: portinhola escancarada, braços firmes para os lados, corpo inclinado para trás.
        float jet = knight.jetAnim(age);
        if (jet > 0f)
        {
            float open = Mth.sin(Math.min(jet / 0.2f, 1f) * Mth.HALF_PI) * (jet > 0.9f ? (1f - jet) / 0.1f : 1f);
            hatch.xRot = 1.55f * open;
            body.xRot -= 0.12f * open;
            rightArm.zRot += 0.5f * open;
            leftArm.zRot -= 0.5f * open;
            body.x += Mth.sin(age * 3f) * 0.15f * open; // tremendo com a força do fogo
        }
    }
}
