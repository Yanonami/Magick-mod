package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ice_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class IceDemonMesh
{
    private IceDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-8f, -20f, -6f, 16, 20, 12)
                .texOffs(96, 20).addBox(-7f, -16f, -6.6f, 14, 12, 1)
                .texOffs(128, 18).addBox(-9f, -23f, -5f, 18, 4, 11)
                .texOffs(86, 33).addBox(-1f, -22f, 5f, 2, 3, 4)
                .texOffs(240, 31).addBox(-1f, -18f, 6f, 2, 3, 6)
                .texOffs(86, 33).addBox(-1f, -14f, 5f, 2, 3, 4)
                .texOffs(240, 31).addBox(-1f, -10f, 6f, 2, 3, 6)
                .texOffs(86, 33).addBox(-1f, -6f, 5f, 2, 3, 4),
                PartPose.offsetAndRotation(0f, 2f, 3f, 0.45f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-3f, 0f, -3f, 6, 12, 6),
                PartPose.offsetAndRotation(-5f, 0f, 0f, -1f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(176, 0).addBox(-2.5f, 0f, -2.5f, 5, 13, 5),
                PartPose.offsetAndRotation(0f, 12f, 0f, 1.4f, 0f, 0f));
        PartDefinition rightHoof = rightShin.addOrReplaceChild("right_hoof", CubeListBuilder.create()
                .texOffs(214, 31).addBox(-3f, 0f, -5f, 6, 3, 7),
                PartPose.offsetAndRotation(0f, 13f, 0f, -0.85f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(152, 0).addBox(-3f, 0f, -3f, 6, 12, 6),
                PartPose.offsetAndRotation(5f, 0f, 0f, -1f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(196, 0).addBox(-2.5f, 0f, -2.5f, 5, 13, 5),
                PartPose.offsetAndRotation(0f, 12f, 0f, 1.4f, 0f, 0f));
        PartDefinition leftHoof = leftShin.addOrReplaceChild("left_hoof", CubeListBuilder.create()
                .texOffs(214, 31).addBox(-3f, 0f, -5f, 6, 3, 7),
                PartPose.offsetAndRotation(0f, 13f, 0f, -0.85f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(216, 0).addBox(-3f, -10f, -3f, 6, 10, 6),
                PartPose.offsetAndRotation(0f, -21f, -3f, -0.9f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(216, 16).addBox(-4.5f, -6f, -6f, 9, 7, 8)
                .texOffs(186, 18).addBox(-2.5f, -4f, -15f, 5, 5, 9),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0.45f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(56, 22).addBox(-2.5f, 0f, -10f, 5, 2, 10),
                PartPose.offsetAndRotation(0f, 1f, -5f, 0f, 0f, 0f));
        PartDefinition rightAntler = head.addOrReplaceChild("right_antler", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(86, 22).addBox(-0.5f, -7f, -5f, 1, 1, 4),
                PartPose.offsetAndRotation(-4f, -5f, -2f, -0.3f, 0f, -0.9f));
        PartDefinition rightAntler2 = rightAntler.addOrReplaceChild("right_antler2", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(86, 31).addBox(-5f, -6f, -0.5f, 4, 1, 1)
                .texOffs(98, 33).addBox(-0.5f, -9f, -0.5f, 1, 1, 5),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, 0.8f));
        PartDefinition rightAntler3 = rightAntler2.addOrReplaceChild("right_antler3", CubeListBuilder.create()
                .texOffs(250, 12).addBox(-0.5f, -8f, -0.5f, 1, 8, 1)
                .texOffs(86, 27).addBox(-0.5f, -5f, -3f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0.3f, 0f, 0.5f));
        PartDefinition leftAntler = head.addOrReplaceChild("left_antler", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(86, 22).addBox(-0.5f, -7f, -5f, 1, 1, 4),
                PartPose.offsetAndRotation(4f, -5f, -2f, -0.3f, 0f, 0.9f));
        PartDefinition leftAntler2 = leftAntler.addOrReplaceChild("left_antler2", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(86, 31).addBox(1f, -6f, -0.5f, 4, 1, 1)
                .texOffs(98, 33).addBox(-0.5f, -9f, -0.5f, 1, 1, 5),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, -0.8f));
        PartDefinition leftAntler3 = leftAntler2.addOrReplaceChild("left_antler3", CubeListBuilder.create()
                .texOffs(250, 12).addBox(-0.5f, -8f, -0.5f, 1, 8, 1)
                .texOffs(86, 27).addBox(-0.5f, -5f, -3f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0.3f, 0f, -0.5f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-2.5f, -2f, -2.5f, 5, 17, 5),
                PartPose.offsetAndRotation(-10f, -20f, -1f, -0.45f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-2f, 0f, -2f, 4, 16, 4)
                .texOffs(0, 32).addBox(-3f, 5f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.2f, 0f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(24, 32).addBox(-3f, 0f, -3f, 6, 3, 6)
                .texOffs(250, 21).addBox(-2.5f, 3f, -3f, 1, 5, 1)
                .texOffs(250, 21).addBox(-0.9f, 3f, -3f, 1, 5, 1)
                .texOffs(250, 21).addBox(0.70000005f, 3f, -3f, 1, 5, 1)
                .texOffs(250, 21).addBox(2.3000002f, 3f, -3f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(240, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-3f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-2.5f, -2f, -2.5f, 5, 17, 5),
                PartPose.offsetAndRotation(10f, -20f, -1f, -0.45f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-2f, 0f, -2f, 4, 16, 4)
                .texOffs(0, 32).addBox(-3f, 5f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.2f, 0f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(186, 32).addBox(-3f, 0f, -3f, 6, 3, 6)
                .texOffs(250, 21).addBox(-2.5f, 3f, -3f, 1, 5, 1)
                .texOffs(250, 21).addBox(-0.9f, 3f, -3f, 1, 5, 1)
                .texOffs(250, 21).addBox(0.70000005f, 3f, -3f, 1, 5, 1)
                .texOffs(250, 21).addBox(2.3000002f, 3f, -3f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(240, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(3f, 7f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "right_leg" -> root.getChild("body").getChild("right_leg");
            case "right_shin" -> root.getChild("body").getChild("right_leg").getChild("right_shin");
            case "right_hoof" -> root.getChild("body").getChild("right_leg").getChild("right_shin").getChild("right_hoof");
            case "left_leg" -> root.getChild("body").getChild("left_leg");
            case "left_shin" -> root.getChild("body").getChild("left_leg").getChild("left_shin");
            case "left_hoof" -> root.getChild("body").getChild("left_leg").getChild("left_shin").getChild("left_hoof");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "jaw" -> root.getChild("body").getChild("neck").getChild("head").getChild("jaw");
            case "right_antler" -> root.getChild("body").getChild("neck").getChild("head").getChild("right_antler");
            case "right_antler2" -> root.getChild("body").getChild("neck").getChild("head").getChild("right_antler").getChild("right_antler2");
            case "right_antler3" -> root.getChild("body").getChild("neck").getChild("head").getChild("right_antler").getChild("right_antler2").getChild("right_antler3");
            case "left_antler" -> root.getChild("body").getChild("neck").getChild("head").getChild("left_antler");
            case "left_antler2" -> root.getChild("body").getChild("neck").getChild("head").getChild("left_antler").getChild("left_antler2");
            case "left_antler3" -> root.getChild("body").getChild("neck").getChild("head").getChild("left_antler").getChild("left_antler2").getChild("left_antler3");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "right_forearm" -> root.getChild("body").getChild("right_arm").getChild("right_forearm");
            case "right_hand" -> root.getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_hand");
            case "right_chain" -> root.getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_chain");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "left_forearm" -> root.getChild("body").getChild("left_arm").getChild("left_forearm");
            case "left_hand" -> root.getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_hand");
            case "left_chain" -> root.getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_chain");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
