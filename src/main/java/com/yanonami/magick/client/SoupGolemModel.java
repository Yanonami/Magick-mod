package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.SoupGolemEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Golem de Sopa: uma panela de ferro andando em duas panelinhas, com bandana amarrada, luvas
 * acolchoadas e uma concha na mão. Os olhos brilham na fresta entre a panela e a tampa.
 * <p>
 * Animações: anda gingando e quicando, a tampa chacoalha a cada passo (e sobe sozinha com a
 * fervura quando parado), a concha balança, e ao atacar a tampa se abre e ele "cospe" o caldo.
 * As caixas espelham as de tools/SoupGolemTextures.java (mesmos texOffs).
 */
public class SoupGolemModel extends HierarchicalModel<SoupGolemEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "soup_golem"), "main");

    private final ModelPart root, body, lid, leftLeg, rightLeg, leftArm, rightArm, ladle;

    public SoupGolemModel(ModelPart root)
    {
        this.root = root;
        body = root.getChild("body");
        lid = body.getChild("lid");
        leftArm = body.getChild("left_arm");
        rightArm = body.getChild("right_arm");
        ladle = rightArm.getChild("ladle");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createLayer()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5f, -6f, -4.5f, 10, 6, 9)                 // panela
                        .texOffs(0, 16).addBox(-5.5f, -7f, -5f, 11, 1, 10)               // borda
                        .texOffs(0, 27).addBox(-4.5f, -9f, -4f, 9, 2, 8)                 // sopa e olhos
                        .texOffs(0, 37).addBox(-5f, -4f, -4.5f, 10, 3, 9, new CubeDeformation(0.3f)) // bandana
                        .texOffs(42, 52).addBox(-2f, -1.7f, -5.1f, 4, 2, 1)              // ponta da bandana
                        .texOffs(52, 52).addBox(-1f, 0.3f, -5.1f, 2, 1, 1)
                        .texOffs(42, 55).addBox(-1f, -3.5f, 4.4f, 2, 2, 1)               // nó atrás
                        .texOffs(54, 37).addBox(-3.5f, -6.4f, -4.9f, 1, 2, 1)            // pingos de sopa
                        .texOffs(54, 37).addBox(2f, -6.4f, -4.9f, 1, 2, 1)
                        .texOffs(54, 37).addBox(4.9f, -6.4f, 1f, 1, 2, 1)
                        .texOffs(54, 37).addBox(-1f, -6.4f, 3.9f, 1, 2, 1),
                PartPose.offset(0f, 21f, 0f));

        // A tampa gira na dobradiça de trás.
        body.addOrReplaceChild("lid", CubeListBuilder.create()
                        .texOffs(0, 49).addBox(-5.5f, -1f, -10f, 11, 1, 10)
                        .texOffs(42, 49).addBox(-2f, -2f, -6f, 4, 1, 2),
                PartPose.offset(0f, -9f, 5f));

        CubeListBuilder arm = CubeListBuilder.create()
                .texOffs(38, 37).addBox(-2f, -1f, -2f, 4, 2, 4)        // punho de metal
                .texOffs(38, 27).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)     // luva
                .texOffs(58, 37).addBox(-0.5f, 1.5f, -2.3f, 1, 2, 1);  // polegar
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", arm, PartPose.offset(-6.3f, -5f, 0f));
        body.addOrReplaceChild("left_arm", arm, PartPose.offset(6.3f, -5f, 0f));

        rightArm.addOrReplaceChild("ladle", CubeListBuilder.create()
                        .texOffs(50, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1)
                        .texOffs(38, 9).addBox(-1.5f, 5f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(0f, 4f, -0.5f, -1.0f, 0f, 0f));

        CubeListBuilder leg = CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2f, 0f, -2f, 4, 3, 4)
                .texOffs(42, 16).addBox(-2.5f, 0f, -2.5f, 5, 1, 5);
        root.addOrReplaceChild("right_leg", leg, PartPose.offset(-2.5f, 21f, 0f));
        root.addOrReplaceChild("left_leg", leg, PartPose.offset(2.5f, 21f, 0f));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(SoupGolemEntity golem, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.9f;
        float amount = Math.min(limbSwingAmount, 1f);
        float step = Mth.cos(walk);

        // Pernas e o corpo quicando e gingando a cada passo.
        rightLeg.xRot = step * 1.1f * amount;
        leftLeg.xRot = -step * 1.1f * amount;
        body.y -= Math.abs(step) * 1.2f * amount;
        body.zRot = step * 0.12f * amount;
        body.yRot = Mth.sin(walk) * 0.08f * amount;

        // Braços balançando ao contrário das pernas, e um leve vaivém parado.
        float idle = Mth.sin(age * 0.08f);
        rightArm.xRot = -step * 0.7f * amount;
        leftArm.xRot = step * 0.7f * amount;
        rightArm.zRot = 0.12f + idle * 0.04f;
        leftArm.zRot = -0.12f - idle * 0.04f;
        // A concha pendurada atrasa o balanço (inércia).
        ladle.xRot = -1.0f + Mth.cos(walk - 0.8f) * 0.35f * amount + idle * 0.05f;

        // Tampa: a fervura empurra de leve (com "soluços" de vapor) e chacoalha a cada passo.
        float boil = 0.03f + 0.02f * Mth.sin(age * 0.2f) + Math.max(0f, Mth.sin(age * 0.37f) - 0.85f) * 0.6f;
        float rattle = Math.abs(Mth.sin(walk * 2f)) * 0.32f * amount;
        lid.xRot = -(boil + rattle);
        lid.zRot = Mth.sin(age * 2.1f) * 0.07f * amount;

        // Ataque: inclina para a frente, abre a tampa de vez e ergue os braços.
        float attack = golem.attackAnim(age);
        if (attack > 0f)
        {
            float open = Mth.sin(attack * Mth.PI);
            lid.xRot = Math.min(lid.xRot, -1.3f * open);
            lid.zRot = 0f;
            body.xRot += 0.25f * open;
            rightArm.xRot -= 1.0f * open;
            leftArm.xRot -= 1.0f * open;
            rightArm.zRot += 0.3f * open;
            leftArm.zRot -= 0.3f * open;
        }
    }
}
