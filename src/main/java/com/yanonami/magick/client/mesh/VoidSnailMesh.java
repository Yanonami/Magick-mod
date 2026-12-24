package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (void_snail): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class VoidSnailMesh
{
    private VoidSnailMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -2f, -8f, 6, 4, 16)
                .texOffs(44, 19).addBox(-3.5f, 1.5f, -8.5f, 7, 1, 17)
                .texOffs(92, 34).addBox(-2.5f, -2.5f, 4f, 5, 1, 4)
                .texOffs(12, 35).addBox(-1.5f, -2f, 8f, 3, 2, 2),
                PartPose.offsetAndRotation(0f, 21.5f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(112, 27).addBox(-2.5f, -3f, -3f, 5, 4, 3)
                .texOffs(30, 35).addBox(-2f, -0.75f, -3.5f, 4, 2, 1)
                .texOffs(122, 6).addBox(-2.25f, 0.375f, -4.75f, 1, 1, 2)
                .texOffs(122, 6).addBox(1.25f, 0.375f, -4.75f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, -1f, -7f, 0f, 0f, 0f));
        PartDefinition eyeR = head.addOrReplaceChild("eye_r", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1)
                .texOffs(120, 18).addBox(-1f, -7f, -1f, 2, 2, 2)
                .texOffs(40, 37).addBox(-1f, -7.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(-1.5f, -3f, -1.5f, 0f, 0f, 0f));
        PartDefinition eyeL = head.addOrReplaceChild("eye_l", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1)
                .texOffs(120, 22).addBox(-1f, -7f, -1f, 2, 2, 2)
                .texOffs(40, 37).addBox(-1f, -7.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(1.5f, -3f, -1.5f, 0f, 0f, 0f));
        PartDefinition shell = body.addOrReplaceChild("shell", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-5f, -9f, -5f, 10, 9, 10)
                .texOffs(0, 20).addBox(-5.5f, -8f, -4f, 11, 7, 8)
                .texOffs(84, 0).addBox(-4f, -8f, -5.5f, 8, 7, 11)
                .texOffs(92, 18).addBox(-4f, -11f, -4f, 7, 2, 7)
                .texOffs(92, 27).addBox(-3f, -12.75f, -3f, 5, 2, 5)
                .texOffs(0, 35).addBox(-2f, -13.5f, -2f, 3, 1, 3)
                .texOffs(48, 37).addBox(-1.75f, -14.375f, -1.75f, 2, 1, 2)
                .texOffs(110, 34).addBox(-2.5f, -5.5f, -6f, 5, 4, 1)
                .texOffs(56, 37).addBox(-1.5f, -4.5f, -6.25f, 3, 2, 1)
                .texOffs(0, 39).addBox(-5.5f, -9.5f, -5.5f, 11, 1, 1)
                .texOffs(72, 37).addBox(-4.5f, -11.5f, 2.5f, 8, 1, 1),
                PartPose.offsetAndRotation(0f, -2f, 2f, 0f, 0f, 0f));
        PartDefinition ring = shell.addOrReplaceChild("ring", CubeListBuilder.create()
                .texOffs(64, 37).addBox(7.5f, -0.5f, -1f, 2, 1, 2)
                .texOffs(64, 37).addBox(6.852976f, -0.5f, 2.2528093f, 2, 1, 2)
                .texOffs(64, 37).addBox(5.0104074f, -0.5f, 5.0104074f, 2, 1, 2)
                .texOffs(64, 37).addBox(2.2528093f, -0.5f, 6.852976f, 2, 1, 2)
                .texOffs(64, 37).addBox(-1f, -0.5f, 7.5f, 2, 1, 2)
                .texOffs(64, 37).addBox(-4.2528095f, -0.5f, 6.852976f, 2, 1, 2)
                .texOffs(64, 37).addBox(-7.0104074f, -0.5f, 5.0104074f, 2, 1, 2)
                .texOffs(64, 37).addBox(-8.852976f, -0.5f, 2.2528093f, 2, 1, 2)
                .texOffs(64, 37).addBox(-9.5f, -0.5f, -1f, 2, 1, 2)
                .texOffs(64, 37).addBox(-8.852976f, -0.5f, -4.2528095f, 2, 1, 2)
                .texOffs(64, 37).addBox(-7.0104074f, -0.5f, -7.0104074f, 2, 1, 2)
                .texOffs(64, 37).addBox(-4.2528095f, -0.5f, -8.852976f, 2, 1, 2)
                .texOffs(64, 37).addBox(-1f, -0.5f, -9.5f, 2, 1, 2)
                .texOffs(64, 37).addBox(2.2528093f, -0.5f, -8.852976f, 2, 1, 2)
                .texOffs(64, 37).addBox(5.0104074f, -0.5f, -7.0104074f, 2, 1, 2)
                .texOffs(64, 37).addBox(6.852976f, -0.5f, -4.2528095f, 2, 1, 2)
                .texOffs(22, 35).addBox(8.375f, -1.125f, -0.875f, 2, 2, 2)
                .texOffs(22, 35).addBox(-10.25f, -1f, 0.75f, 2, 2, 2)
                .texOffs(122, 9).addBox(-0.875f, -0.875f, -9.875f, 1, 1, 1)
                .texOffs(122, 11).addBox(2f, -0.5f, 8.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "eye_r" -> root.getChild("body").getChild("head").getChild("eye_r");
            case "eye_l" -> root.getChild("body").getChild("head").getChild("eye_l");
            case "shell" -> root.getChild("body").getChild("shell");
            case "ring" -> root.getChild("body").getChild("shell").getChild("ring");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
