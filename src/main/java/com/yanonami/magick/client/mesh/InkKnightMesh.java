package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ink_knight): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class InkKnightMesh
{
    private InkKnightMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(100, 26).addBox(-2f, 0f, -2.5f, 4, 5, 5),
                PartPose.offsetAndRotation(-3f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(100, 26).addBox(-2f, 0f, -2.5f, 4, 5, 5),
                PartPose.offsetAndRotation(3f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-6f, -11f, -4.5f, 12, 11, 9)
                .texOffs(0, 26).addBox(-6.5f, -3f, -5f, 13, 3, 10),
                PartPose.offsetAndRotation(0f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition scarf = body.addOrReplaceChild("scarf", CubeListBuilder.create()
                .texOffs(52, 20).addBox(-6.5f, -2.5f, -5.5f, 13, 4, 11),
                PartPose.offsetAndRotation(0f, -11f, 0f, 0f, 0f, 0f));
        PartDefinition scarfFront0 = scarf.addOrReplaceChild("scarf_front0", CubeListBuilder.create()
                .texOffs(36, 39).addBox(-1.5f, 0f, -1f, 3, 5, 1),
                PartPose.offsetAndRotation(-3f, 1.5f, -5.5f, 0f, 0f, 0f));
        PartDefinition scarfFront1 = scarfFront0.addOrReplaceChild("scarf_front1", CubeListBuilder.create()
                .texOffs(84, 45).addBox(-1.5f, 0f, -1f, 3, 5, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition scarfBack0 = scarf.addOrReplaceChild("scarf_back0", CubeListBuilder.create()
                .texOffs(56, 45).addBox(-1.5f, 0f, 0f, 3, 1, 5),
                PartPose.offsetAndRotation(3f, 0f, 5.5f, 0f, 0f, 0f));
        PartDefinition scarfBack1 = scarfBack0.addOrReplaceChild("scarf_back1", CubeListBuilder.create()
                .texOffs(56, 45).addBox(-1.5f, 0f, 0f, 3, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition scarfBack2 = scarfBack1.addOrReplaceChild("scarf_back2", CubeListBuilder.create()
                .texOffs(8, 21).addBox(-1.5f, 0f, 0f, 3, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition head = scarf.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-5.5f, -10f, -5.5f, 11, 10, 11)
                .texOffs(46, 35).addBox(-4f, -12f, -4f, 8, 2, 8)
                .texOffs(36, 45).addBox(-2.5f, -14f, -2.5f, 5, 2, 5)
                .texOffs(78, 36).addBox(-3f, -17f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, -2.5f, 0f, 0f, 0f, 0f));
        PartDefinition plume = head.addOrReplaceChild("plume", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -12f, -0.5f, 1, 12, 1)
                .texOffs(116, 15).addBox(-0.5f, -12f, -2.5f, 1, 9, 2)
                .texOffs(122, 15).addBox(-0.5f, -12f, 0.5f, 1, 9, 2)
                .texOffs(94, 15).addBox(-0.5f, -13f, -1f, 1, 1, 2),
                PartPose.offsetAndRotation(1f, -17f, 0f, -0.35f, 0f, 0.3f));
        PartDefinition backpack = body.addOrReplaceChild("backpack", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-5f, 0f, 0f, 10, 10, 5)
                .texOffs(122, 26).addBox(-4f, -7f, 1f, 1, 7, 1)
                .texOffs(46, 21).addBox(-2f, -10f, 2f, 1, 10, 1)
                .texOffs(122, 34).addBox(0f, -6f, 3f, 1, 6, 1)
                .texOffs(118, 26).addBox(2f, -9f, 1f, 1, 9, 1)
                .texOffs(122, 41).addBox(3f, -5f, 2f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -10f, 4.5f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(102, 36).addBox(-2.5f, -2f, -2.5f, 5, 4, 5)
                .texOffs(20, 39).addBox(-2f, 2f, -2f, 4, 5, 4)
                .texOffs(0, 39).addBox(-2.5f, 7f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(-7.5f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(102, 36).addBox(-2.5f, -2f, -2.5f, 5, 4, 5)
                .texOffs(20, 39).addBox(-2f, 2f, -2f, 4, 5, 4)
                .texOffs(0, 39).addBox(-2.5f, 7f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(7.5f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition brush = rightArm.addOrReplaceChild("brush", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -20f, -1f, 2, 24, 2)
                .texOffs(72, 45).addBox(-1.5f, -23f, -1.5f, 3, 3, 3)
                .texOffs(100, 15).addBox(-2f, -30f, -2f, 4, 7, 4),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "body" -> root.getChild("body");
            case "scarf" -> root.getChild("body").getChild("scarf");
            case "scarf_front0" -> root.getChild("body").getChild("scarf").getChild("scarf_front0");
            case "scarf_front1" -> root.getChild("body").getChild("scarf").getChild("scarf_front0").getChild("scarf_front1");
            case "scarf_back0" -> root.getChild("body").getChild("scarf").getChild("scarf_back0");
            case "scarf_back1" -> root.getChild("body").getChild("scarf").getChild("scarf_back0").getChild("scarf_back1");
            case "scarf_back2" -> root.getChild("body").getChild("scarf").getChild("scarf_back0").getChild("scarf_back1").getChild("scarf_back2");
            case "head" -> root.getChild("body").getChild("scarf").getChild("head");
            case "plume" -> root.getChild("body").getChild("scarf").getChild("head").getChild("plume");
            case "backpack" -> root.getChild("body").getChild("backpack");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "brush" -> root.getChild("body").getChild("right_arm").getChild("brush");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
