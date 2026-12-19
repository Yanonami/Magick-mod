package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (pan_spider): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class PanSpiderMesh
{
    private PanSpiderMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -1f, -6f, 12, 3, 12)
                .texOffs(0, 16).addBox(-6f, -2f, -6f, 12, 1, 1)
                .texOffs(0, 16).addBox(-6f, -2f, 5f, 12, 1, 1)
                .texOffs(0, 19).addBox(-6f, -2f, -5f, 1, 1, 10)
                .texOffs(0, 19).addBox(5f, -2f, -5f, 1, 1, 10),
                PartPose.offsetAndRotation(0f, 17f, 0f, 0f, 0f, 0f));
        PartDefinition burner = body.addOrReplaceChild("burner", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-3f, 0f, -3f, 6, 1, 6),
                PartPose.offsetAndRotation(0f, 2.5f, 0f, 0f, 0f, 0f));
        PartDefinition egg = body.addOrReplaceChild("egg", CubeListBuilder.create()
                .texOffs(30, 16).addBox(-2.5f, -1f, -2.5f, 5, 1, 5)
                .texOffs(50, 16).addBox(-1f, -2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(1f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition handle = body.addOrReplaceChild("handle", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-1f, -1f, 0f, 2, 2, 9)
                .texOffs(24, 31).addBox(-1.5f, -1.5f, 9f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 6f, 0.3f, 0f, 0f));
        PartDefinition rightLeg0 = body.addOrReplaceChild("right_leg0", CubeListBuilder.create()
                .texOffs(36, 31).addBox(-6f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(-5.5f, 1f, -4.5f, 0f, -0.6f, 0.95f));
        PartDefinition rightShin0 = rightLeg0.addOrReplaceChild("right_shin0", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-6f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition leftLeg0 = body.addOrReplaceChild("left_leg0", CubeListBuilder.create()
                .texOffs(36, 31).addBox(0f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(5.5f, 1f, -4.5f, 0f, 0.6f, -0.95f));
        PartDefinition leftShin0 = leftLeg0.addOrReplaceChild("left_shin0", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(6f, 0f, 0f, 0f, 0f, 0.65f));
        PartDefinition rightLeg1 = body.addOrReplaceChild("right_leg1", CubeListBuilder.create()
                .texOffs(36, 31).addBox(-6f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(-5.5f, 1f, -1.5f, 0f, -0.2f, 0.95f));
        PartDefinition rightShin1 = rightLeg1.addOrReplaceChild("right_shin1", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-6f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition leftLeg1 = body.addOrReplaceChild("left_leg1", CubeListBuilder.create()
                .texOffs(36, 31).addBox(0f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(5.5f, 1f, -1.5f, 0f, 0.2f, -0.95f));
        PartDefinition leftShin1 = leftLeg1.addOrReplaceChild("left_shin1", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(6f, 0f, 0f, 0f, 0f, 0.65f));
        PartDefinition rightLeg2 = body.addOrReplaceChild("right_leg2", CubeListBuilder.create()
                .texOffs(36, 31).addBox(-6f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(-5.5f, 1f, 1.5f, 0f, 0.2f, 0.95f));
        PartDefinition rightShin2 = rightLeg2.addOrReplaceChild("right_shin2", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-6f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition leftLeg2 = body.addOrReplaceChild("left_leg2", CubeListBuilder.create()
                .texOffs(36, 31).addBox(0f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(5.5f, 1f, 1.5f, 0f, -0.2f, -0.95f));
        PartDefinition leftShin2 = leftLeg2.addOrReplaceChild("left_shin2", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(6f, 0f, 0f, 0f, 0f, 0.65f));
        PartDefinition rightLeg3 = body.addOrReplaceChild("right_leg3", CubeListBuilder.create()
                .texOffs(36, 31).addBox(-6f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(-5.5f, 1f, 4.5f, 0f, 0.6f, 0.95f));
        PartDefinition rightShin3 = rightLeg3.addOrReplaceChild("right_shin3", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-6f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition leftLeg3 = body.addOrReplaceChild("left_leg3", CubeListBuilder.create()
                .texOffs(36, 31).addBox(0f, -0.5f, -0.5f, 6, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(5.5f, 1f, 4.5f, 0f, -0.6f, -0.95f));
        PartDefinition leftShin3 = leftLeg3.addOrReplaceChild("left_shin3", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5f, 0f, -0.5f, 1, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(6f, 0f, 0f, 0f, 0f, 0.65f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "burner" -> root.getChild("body").getChild("burner");
            case "egg" -> root.getChild("body").getChild("egg");
            case "handle" -> root.getChild("body").getChild("handle");
            case "right_leg0" -> root.getChild("body").getChild("right_leg0");
            case "right_shin0" -> root.getChild("body").getChild("right_leg0").getChild("right_shin0");
            case "left_leg0" -> root.getChild("body").getChild("left_leg0");
            case "left_shin0" -> root.getChild("body").getChild("left_leg0").getChild("left_shin0");
            case "right_leg1" -> root.getChild("body").getChild("right_leg1");
            case "right_shin1" -> root.getChild("body").getChild("right_leg1").getChild("right_shin1");
            case "left_leg1" -> root.getChild("body").getChild("left_leg1");
            case "left_shin1" -> root.getChild("body").getChild("left_leg1").getChild("left_shin1");
            case "right_leg2" -> root.getChild("body").getChild("right_leg2");
            case "right_shin2" -> root.getChild("body").getChild("right_leg2").getChild("right_shin2");
            case "left_leg2" -> root.getChild("body").getChild("left_leg2");
            case "left_shin2" -> root.getChild("body").getChild("left_leg2").getChild("left_shin2");
            case "right_leg3" -> root.getChild("body").getChild("right_leg3");
            case "right_shin3" -> root.getChild("body").getChild("right_leg3").getChild("right_shin3");
            case "left_leg3" -> root.getChild("body").getChild("left_leg3");
            case "left_shin3" -> root.getChild("body").getChild("left_leg3").getChild("left_shin3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
