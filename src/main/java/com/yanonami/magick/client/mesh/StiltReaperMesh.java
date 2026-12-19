package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (stilt_reaper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class StiltReaperMesh
{
    private StiltReaperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(12, 18).addBox(-1.5f, 0f, -1.5f, 3, 8, 3)
                .texOffs(4, 0).addBox(-1f, 8f, -1f, 2, 21, 2)
                .texOffs(62, 22).addBox(-1f, 9f, -1f, 2, 1, 2, new CubeDeformation(0.35f))
                .texOffs(62, 22).addBox(-1f, 13f, -1f, 2, 1, 2, new CubeDeformation(0.35f))
                .texOffs(100, 26).addBox(-1.5f, 29f, -2f, 3, 1, 4),
                PartPose.offsetAndRotation(-2.5f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(12, 18).addBox(-1.5f, 0f, -1.5f, 3, 8, 3)
                .texOffs(4, 0).addBox(-1f, 8f, -1f, 2, 21, 2)
                .texOffs(62, 22).addBox(-1f, 9f, -1f, 2, 1, 2, new CubeDeformation(0.35f))
                .texOffs(62, 22).addBox(-1f, 13f, -1f, 2, 1, 2, new CubeDeformation(0.35f))
                .texOffs(100, 26).addBox(-1.5f, 29f, -2f, 3, 1, 4),
                PartPose.offsetAndRotation(2.5f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(12, 0).addBox(-3.5f, -14f, -2f, 7, 14, 4),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition robe = body.addOrReplaceChild("robe", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-4.5f, -1f, -3f, 9, 11, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition scarf0 = body.addOrReplaceChild("scarf0", CubeListBuilder.create()
                .texOffs(122, 14).addBox(-1f, 0f, 0f, 2, 11, 1),
                PartPose.offsetAndRotation(-1.5f, -13f, 2f, 0f, 0f, 0f));
        PartDefinition scarf1 = body.addOrReplaceChild("scarf1", CubeListBuilder.create()
                .texOffs(122, 14).addBox(-1f, 0f, 0f, 2, 11, 1),
                PartPose.offsetAndRotation(1.5f, -13f, 2f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(72, 14).addBox(-3.5f, -7f, -3.5f, 7, 7, 7)
                .texOffs(24, 18).addBox(-0.5f, -4f, -6.5f, 1, 1, 3)
                .texOffs(72, 0).addBox(-6.5f, -8f, -6.5f, 13, 1, 13)
                .texOffs(34, 17).addBox(-3.5f, -12f, -3.5f, 7, 4, 7),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1f, 0f, -1f, 2, 15, 2)
                .texOffs(24, 22).addBox(-1f, 15f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-4.5f, -13f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1f, 0f, -1f, 2, 15, 2)
                .texOffs(24, 22).addBox(-1f, 15f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(4.5f, -13f, 0f, 0f, 0f, 0f));
        PartDefinition scythe = rightArm.addOrReplaceChild("scythe", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -26f, -0.5f, 1, 34, 1)
                .texOffs(100, 14).addBox(-0.5f, -27f, -11f, 1, 2, 10)
                .texOffs(62, 17).addBox(-0.5f, -25f, -13f, 1, 3, 2)
                .texOffs(124, 0).addBox(-0.5f, -27f, -1f, 1, 1, 1, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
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
            case "robe" -> root.getChild("body").getChild("robe");
            case "scarf0" -> root.getChild("body").getChild("scarf0");
            case "scarf1" -> root.getChild("body").getChild("scarf1");
            case "head" -> root.getChild("body").getChild("head");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "scythe" -> root.getChild("body").getChild("right_arm").getChild("scythe");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
