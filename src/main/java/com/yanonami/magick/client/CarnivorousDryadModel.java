package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.CarnivorousDryadMesh;
import com.yanonami.magick.entity.CarnivorousDryadEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Dríade Carnívora. Animações: disfarçada, é um arbusto que "respira" de leve; ao acordar, o
 * arbusto se desfaz e ela cresce do chão abrindo a boca; acordada, balança como planta ao vento,
 * a cabeça-armadilha abre e fecha devagar, as abas da saia de folhas esvoaçam ao andar; a mordida
 * dá um bote com o pescoço e fecha a armadilha num estalo; o cipó sai do braço estendido;
 * para cuspir sementes, joga a cabeça para trás e para a frente.
 */
public class CarnivorousDryadModel extends HierarchicalModel<CarnivorousDryadEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "carnivorous_dryad"), "main");

    private final ModelPart root, skirt, flapFront, flapBack, flapRight, flapLeft, body, neck, head, upper, lower;
    private final ModelPart rightArm, leftArm, rightBulb, leftBulb, bush;

    public CarnivorousDryadModel(ModelPart root)
    {
        this.root = root;
        skirt = CarnivorousDryadMesh.get(root, "skirt");
        flapFront = CarnivorousDryadMesh.get(root, "flap_front");
        flapBack = CarnivorousDryadMesh.get(root, "flap_back");
        flapRight = CarnivorousDryadMesh.get(root, "flap_right");
        flapLeft = CarnivorousDryadMesh.get(root, "flap_left");
        body = CarnivorousDryadMesh.get(root, "body");
        neck = CarnivorousDryadMesh.get(root, "neck");
        head = CarnivorousDryadMesh.get(root, "head");
        upper = CarnivorousDryadMesh.get(root, "trap_upper");
        lower = CarnivorousDryadMesh.get(root, "trap_lower");
        rightArm = CarnivorousDryadMesh.get(root, "right_arm");
        leftArm = CarnivorousDryadMesh.get(root, "left_arm");
        rightBulb = CarnivorousDryadMesh.get(root, "right_bulb");
        leftBulb = CarnivorousDryadMesh.get(root, "left_bulb");
        bush = CarnivorousDryadMesh.get(root, "bush");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(CarnivorousDryadEntity dryad, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);

        // Disfarçada: só o arbusto, respirando.
        if (dryad.isDisguised())
        {
            skirt.visible = body.visible = false;
            bush.visible = true;
            float breathe = Mth.sin(age * 0.05f) * 0.02f;
            bush.xScale = bush.zScale = 1f + breathe;
            bush.yScale = 1f - breathe;
            return;
        }
        float emerge = dryad.emergeAnim(age);
        bush.visible = emerge < 0.6f;
        if (bush.visible)
        {
            float shrink = 1f - emerge / 0.6f;
            bush.xScale = bush.zScale = 0.6f + 0.4f * shrink;
            bush.yScale = shrink;
        }
        skirt.visible = body.visible = true;
        // Crescendo do chão.
        skirt.yScale = 0.2f + 0.8f * emerge;
        skirt.y = 24f - 11f * emerge;
        body.y = 24f - 11f * emerge;
        float grow = 0.4f + 0.6f * emerge;
        body.xScale = body.yScale = body.zScale = grow;

        float walk = limbSwing * 0.6f;
        float amount = Math.min(limbSwingAmount * 1.4f, 1f);

        // Balanço de planta e as abas da saia.
        body.zRot = Mth.sin(age * 0.05f) * 0.06f + Mth.sin(walk) * 0.05f * amount;
        body.xRot = Mth.cos(age * 0.04f) * 0.03f;
        float flutter = Mth.sin(age * 0.09f) * 0.05f;
        flapFront.xRot = -0.08f - flutter - Math.max(0f, Mth.sin(walk)) * 0.4f * amount;
        flapBack.xRot = 0.08f + flutter + Math.max(0f, -Mth.sin(walk)) * 0.4f * amount + amount * 0.2f;
        flapRight.zRot = 0.08f + flutter + Math.abs(Mth.cos(walk)) * 0.2f * amount;
        flapLeft.zRot = -0.08f - flutter - Math.abs(Mth.cos(walk)) * 0.2f * amount;

        // Cabeça seguindo o olhar; armadilha abrindo e fechando devagar.
        neck.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.5f;
        neck.xRot = Mth.sin(age * 0.06f) * 0.08f;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.5f;
        head.xRot = headPitch * Mth.DEG_TO_RAD * 0.5f;
        float open = 0.2f + Mth.sin(age * 0.1f) * 0.12f;
        if (emerge < 1f)
            open = Math.max(open, Mth.sin(emerge * Mth.PI) * 0.9f);

        // Braços de cipó pendurados, com os botões mastigando.
        rightArm.zRot = 0.15f + Mth.sin(age * 0.07f) * 0.06f;
        leftArm.zRot = -0.15f - Mth.sin(age * 0.07f + 1f) * 0.06f;
        rightArm.xRot = Mth.sin(walk) * 0.4f * amount;
        leftArm.xRot = -Mth.sin(walk) * 0.4f * amount;
        float chomp = Math.max(0f, Mth.sin(age * 0.25f)) * 0.15f;
        rightBulb.yScale = leftBulb.yScale = 1f + chomp;

        // Mordida: bote com o pescoço, abre e fecha num estalo.
        if (attackTime > 0f)
        {
            float lunge = Mth.sin(attackTime * Mth.PI);
            neck.xRot += 0.9f * lunge;
            head.xRot += 0.3f * lunge;
            open = attackTime < 0.5f ? 1.1f * Mth.sin(attackTime / 0.5f * Mth.HALF_PI) : 0f;
        }

        // Cipó: braço estendido para o alvo.
        float vine = dryad.vineAnim(age);
        if (vine > 0f)
        {
            rightArm.xRot = -1.5f * Math.min(1f, vine * 2f);
            rightArm.zRot = 0f;
        }

        // Cuspe de sementes: cabeça para trás e para a frente, boca aberta.
        float spit = dryad.spitAnim(age);
        if (spit > 0f)
        {
            float back = spit < 0.4f ? spit / 0.4f : 0f;
            float fwd = spit >= 0.4f ? Mth.sin((spit - 0.4f) / 0.6f * Mth.PI) : 0f;
            neck.xRot += -0.5f * back + 0.6f * fwd;
            open = Math.max(open, 0.9f * (back + fwd));
        }

        upper.xRot = -open * 0.6f;
        lower.xRot = open * 0.4f;
    }
}
