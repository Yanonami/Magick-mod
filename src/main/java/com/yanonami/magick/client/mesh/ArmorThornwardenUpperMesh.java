package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_thornwarden_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorThornwardenUpperMesh
{
    private ArmorThornwardenUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1.2f))
                .texOffs(120, 4).addBox(-2f, -9.2f, -7.2f, 1, 1, 2)
                .texOffs(120, 4).addBox(1f, -9.2f, -7.2f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1.05f))
                .texOffs(0, 16).addBox(-5.5f, -0.8f, -3.5f, 11, 3, 7)
                .texOffs(120, 4).addBox(-3.5f, 2f, -5.1f, 1, 1, 2)
                .texOffs(120, 4).addBox(2.5f, 3f, -5.1f, 1, 1, 2)
                .texOffs(120, 4).addBox(-2.5f, 8f, -5.1f, 1, 1, 2)
                .texOffs(120, 4).addBox(1.5f, 9f, -5.1f, 1, 1, 2)
                .texOffs(120, 4).addBox(-2.5f, 3f, 3.1f, 1, 1, 2)
                .texOffs(120, 4).addBox(1.5f, 5f, 3.1f, 1, 1, 2)
                .texOffs(120, 4).addBox(-0.5f, 8f, 3.1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(90, 0).addBox(-4.6f, -3.6f, -3.6f, 6, 4, 7)
                .texOffs(120, 0).addBox(-2.7f, 9.5f, -3.4f, 1, 3, 1)
                .texOffs(120, 0).addBox(-1.4000001f, 9.5f, -3.4f, 1, 3, 1)
                .texOffs(120, 0).addBox(-0.10000014f, 9.5f, -3.4f, 1, 3, 1)
                .texOffs(72, 13).addBox(-3f, 5f, -2f, 4, 1, 4, new CubeDeformation(1.2f)),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(90, 11).addBox(-1.4000001f, -3.6f, -3.6f, 6, 4, 7)
                .texOffs(120, 0).addBox(1.7f, 9.5f, -3.4f, 1, 3, 1)
                .texOffs(120, 0).addBox(0.4000001f, 9.5f, -3.4f, 1, 3, 1)
                .texOffs(120, 0).addBox(-0.89999986f, 9.5f, -3.4f, 1, 3, 1)
                .texOffs(72, 13).addBox(-1f, 5f, -2f, 4, 1, 4, new CubeDeformation(1.2f)),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition branchR = head.addOrReplaceChild("branch_r", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(124, 7).addBox(-0.5f, -2.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-3f, -9f, 0f, -0.3f, 0f, -0.4f));
        PartDefinition branchR2 = branchR.addOrReplaceChild("branch_r2", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3.5f, 0f, 0f, 0f, -0.7f));
        PartDefinition branchR3 = branchR.addOrReplaceChild("branch_r3", CubeListBuilder.create()
                .texOffs(116, 5).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0.8f));
        PartDefinition branchL = head.addOrReplaceChild("branch_l", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(124, 7).addBox(-0.5f, -2.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(3f, -9f, 0f, -0.3f, -0f, 0.4f));
        PartDefinition branchL2 = branchL.addOrReplaceChild("branch_l2", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0f, -3.5f, 0f, 0f, -0f, 0.7f));
        PartDefinition branchL3 = branchL.addOrReplaceChild("branch_l3", CubeListBuilder.create()
                .texOffs(116, 5).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-0f, -2f, 0f, 0f, -0f, -0.8f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-4f, 0f, 0f, 8, 12, 1),
                PartPose.offsetAndRotation(0f, 1f, 3.4f, 0f, 0f, 0f));
        PartDefinition spikesR = rightArm.addOrReplaceChild("spikes_r", CubeListBuilder.create()
                .texOffs(116, 10).addBox(-6.6f, -2.5f, -2f, 2, 1, 1)
                .texOffs(116, 10).addBox(-6.6f, -1f, 1f, 2, 1, 1)
                .texOffs(120, 7).addBox(-2f, -5.6f, 0f, 1, 2, 1)
                .texOffs(120, 7).addBox(-4f, -5.6f, -2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition spikesL = leftArm.addOrReplaceChild("spikes_l", CubeListBuilder.create()
                .texOffs(116, 10).addBox(4.6f, -2.5f, -2f, 2, 1, 1)
                .texOffs(116, 10).addBox(4.6f, -1f, 1f, 2, 1, 1)
                .texOffs(120, 7).addBox(1f, -5.6f, 0f, 1, 2, 1)
                .texOffs(120, 7).addBox(3f, -5.6f, -2f, 1, 2, 1),
                PartPose.offsetAndRotation(-0f, 0f, 0f, 0f, -0f, -0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "hat" -> root.getChild("hat");
            case "body" -> root.getChild("body");
            case "right_arm" -> root.getChild("right_arm");
            case "left_arm" -> root.getChild("left_arm");
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "branch_r" -> root.getChild("head").getChild("branch_r");
            case "branch_r2" -> root.getChild("head").getChild("branch_r").getChild("branch_r2");
            case "branch_r3" -> root.getChild("head").getChild("branch_r").getChild("branch_r3");
            case "branch_l" -> root.getChild("head").getChild("branch_l");
            case "branch_l2" -> root.getChild("head").getChild("branch_l").getChild("branch_l2");
            case "branch_l3" -> root.getChild("head").getChild("branch_l").getChild("branch_l3");
            case "cape" -> root.getChild("body").getChild("cape");
            case "spikes_r" -> root.getChild("right_arm").getChild("spikes_r");
            case "spikes_l" -> root.getChild("left_arm").getChild("spikes_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
