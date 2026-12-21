package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (earth_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class EarthDemonMesh
{
    private EarthDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-12f, -18f, -9f, 24, 18, 17)
                .texOffs(186, 46).addBox(-10f, -24f, -6f, 20, 6, 14)
                .texOffs(186, 66).addBox(-8f, -2f, -7f, 16, 6, 13)
                .texOffs(242, 16).addBox(-8f, -28f, 1f, 2, 5, 2)
                .texOffs(138, 26).addBox(-4f, -31f, 2f, 2, 8, 2)
                .texOffs(242, 16).addBox(0f, -28f, 3f, 2, 5, 2)
                .texOffs(138, 26).addBox(4f, -31f, 1f, 2, 8, 2)
                .texOffs(242, 16).addBox(8f, -28f, 2f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, 2f, 4f, 0.35f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(210, 24).addBox(-5f, 0f, -5f, 10, 10, 10),
                PartPose.offsetAndRotation(-7f, 2f, 1f, -0.35f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(88, 48).addBox(-4.5f, 0f, -4.5f, 9, 11, 9)
                .texOffs(0, 83).addBox(-5.5f, 9f, -7f, 11, 3, 12),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(48, 48).addBox(-5f, 0f, -5f, 10, 10, 10),
                PartPose.offsetAndRotation(7f, 2f, 1f, -0.35f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(0, 56).addBox(-4.5f, 0f, -4.5f, 9, 11, 9)
                .texOffs(46, 83).addBox(-5.5f, 9f, -7f, 11, 3, 12),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(124, 67).addBox(-6f, -8f, -8f, 12, 9, 10)
                .texOffs(168, 85).addBox(-7f, -9f, -5f, 14, 3, 8),
                PartPose.offsetAndRotation(0f, -16f, -9f, -0.35f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(48, 35).addBox(-5f, 0f, -5f, 10, 3, 7),
                PartPose.offsetAndRotation(0f, 1f, -3f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 35).addBox(-6f, -5f, -6f, 12, 9, 12)
                .texOffs(82, 0).addBox(-4.5f, 0f, -4.5f, 9, 17, 9),
                PartPose.offsetAndRotation(-15f, -14f, -4f, -0.35f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(154, 0).addBox(-5.5f, 0f, -5.5f, 11, 13, 11)
                .texOffs(36, 68).addBox(-6f, 4f, -6f, 12, 3, 12)
                .texOffs(154, 24).addBox(-7f, 12f, -7f, 14, 8, 14),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.1f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(242, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-6.5f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(138, 46).addBox(-6f, -5f, -6f, 12, 9, 12)
                .texOffs(118, 0).addBox(-4.5f, 0f, -4.5f, 9, 17, 9),
                PartPose.offsetAndRotation(15f, -14f, -4f, -0.35f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(198, 0).addBox(-5.5f, 0f, -5.5f, 11, 13, 11)
                .texOffs(36, 68).addBox(-6f, 4f, -6f, 12, 3, 12)
                .texOffs(82, 26).addBox(-7f, 12f, -7f, 14, 8, 14),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.1f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(242, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(6.5f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition eye0 = head.addOrReplaceChild("eye0", CubeListBuilder.create()
                .texOffs(146, 26).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(-2f, -3.5f, -8.6f, 0f, 0f, 0f));
        PartDefinition eye1 = head.addOrReplaceChild("eye1", CubeListBuilder.create()
                .texOffs(146, 26).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(3f, -3.5f, -8.6f, 0f, 0f, 0f));
        PartDefinition eye2 = head.addOrReplaceChild("eye2", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, -1f, -8.6f, 0f, 0f, 0f));
        PartDefinition eye3 = head.addOrReplaceChild("eye3", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(4.5f, -1.5f, -8.6f, 0f, 0f, 0f));
        PartDefinition eye4 = head.addOrReplaceChild("eye4", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(-4f, -1f, -8.6f, 0f, 0f, 0f));
        PartDefinition eye5 = body.addOrReplaceChild("eye5", CubeListBuilder.create()
                .texOffs(146, 26).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(-5.5f, -12.5f, -9.6f, 0f, 0f, 0f));
        PartDefinition eye6 = body.addOrReplaceChild("eye6", CubeListBuilder.create()
                .texOffs(146, 26).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(4.5f, -10.5f, -9.6f, 0f, 0f, 0f));
        PartDefinition eye7 = body.addOrReplaceChild("eye7", CubeListBuilder.create()
                .texOffs(138, 36).addBox(-2f, -2f, -0.5f, 4, 4, 1),
                PartPose.offsetAndRotation(0f, -5f, -9.6f, 0f, 0f, 0f));
        PartDefinition eye8 = body.addOrReplaceChild("eye8", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(7f, -4f, -9.6f, 0f, 0f, 0f));
        PartDefinition eye9 = body.addOrReplaceChild("eye9", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(-8f, -3f, -9.6f, 0f, 0f, 0f));
        PartDefinition eye10 = body.addOrReplaceChild("eye10", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(8f, -15f, -9.6f, 0f, 0f, 0f));
        PartDefinition eye11 = rightArm.addOrReplaceChild("eye11", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(-1f, 7f, -5.1f, 0f, 0f, 0f));
        PartDefinition eye12 = rightArm.addOrReplaceChild("eye12", CubeListBuilder.create()
                .texOffs(146, 26).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(1.5f, 12.5f, -5.1f, 0f, 0f, 0f));
        PartDefinition eye13 = leftArm.addOrReplaceChild("eye13", CubeListBuilder.create()
                .texOffs(146, 26).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0.5f, 5.5f, -5.1f, 0f, 0f, 0f));
        PartDefinition eye14 = leftArm.addOrReplaceChild("eye14", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(2f, 13f, -5.1f, 0f, 0f, 0f));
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
            case "left_leg" -> root.getChild("body").getChild("left_leg");
            case "left_shin" -> root.getChild("body").getChild("left_leg").getChild("left_shin");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "right_forearm" -> root.getChild("body").getChild("right_arm").getChild("right_forearm");
            case "right_chain" -> root.getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_chain");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "left_forearm" -> root.getChild("body").getChild("left_arm").getChild("left_forearm");
            case "left_chain" -> root.getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_chain");
            case "eye0" -> root.getChild("body").getChild("head").getChild("eye0");
            case "eye1" -> root.getChild("body").getChild("head").getChild("eye1");
            case "eye2" -> root.getChild("body").getChild("head").getChild("eye2");
            case "eye3" -> root.getChild("body").getChild("head").getChild("eye3");
            case "eye4" -> root.getChild("body").getChild("head").getChild("eye4");
            case "eye5" -> root.getChild("body").getChild("eye5");
            case "eye6" -> root.getChild("body").getChild("eye6");
            case "eye7" -> root.getChild("body").getChild("eye7");
            case "eye8" -> root.getChild("body").getChild("eye8");
            case "eye9" -> root.getChild("body").getChild("eye9");
            case "eye10" -> root.getChild("body").getChild("eye10");
            case "eye11" -> root.getChild("body").getChild("right_arm").getChild("eye11");
            case "eye12" -> root.getChild("body").getChild("right_arm").getChild("eye12");
            case "eye13" -> root.getChild("body").getChild("left_arm").getChild("eye13");
            case "eye14" -> root.getChild("body").getChild("left_arm").getChild("eye14");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
