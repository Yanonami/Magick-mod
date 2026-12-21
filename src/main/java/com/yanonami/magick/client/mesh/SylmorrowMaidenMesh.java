package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (sylmorrow_maiden): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class SylmorrowMaidenMesh
{
    private SylmorrowMaidenMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition back = root.addOrReplaceChild("back", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-8f, -2f, -6f, 16, 2, 12)
                .texOffs(40, 0).addBox(-8f, -32f, 3f, 16, 30, 2)
                .texOffs(0, 0).addBox(-8f, -32f, -1f, 1, 30, 4)
                .texOffs(10, 0).addBox(7f, -32f, -1f, 1, 30, 4)
                .texOffs(36, 66).addBox(-8f, -34f, -1f, 16, 2, 6)
                .texOffs(56, 41).addBox(-4.5f, -28f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-0.5f, -26f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(3.5f, -28f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-4.5f, -21f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-0.5f, -19f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(3.5f, -21f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-4.5f, -14f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-0.5f, -12f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(3.5f, -14f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-4.5f, -7f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(-0.5f, -5f, 1f, 1, 1, 2)
                .texOffs(56, 41).addBox(3.5f, -7f, 1f, 1, 1, 2)
                .texOffs(0, 48).addBox(-8.5f, -26f, -1.5f, 17, 2, 7)
                .texOffs(0, 57).addBox(-8.5f, -16f, -1.5f, 17, 2, 7)
                .texOffs(48, 57).addBox(-8.5f, -6f, -1.5f, 17, 2, 7),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        PartDefinition head = back.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(76, 31).addBox(-5f, -10f, -3f, 10, 10, 6)
                .texOffs(0, 66).addBox(-6f, -11f, -2f, 12, 3, 6)
                .texOffs(112, 0).addBox(-6f, -9f, -2f, 1, 9, 5)
                .texOffs(112, 14).addBox(5f, -9f, -2f, 1, 9, 5)
                .texOffs(112, 28).addBox(-1f, -14f, -1f, 2, 4, 2)
                .texOffs(56, 47).addBox(-7f, -1f, -4f, 14, 2, 8),
                PartPose.offsetAndRotation(0f, -34f, 1f, 0f, 0f, 0f));
        PartDefinition rightDoor = back.addOrReplaceChild("right_door", CubeListBuilder.create()
                .texOffs(76, 0).addBox(0f, -32f, -5f, 8, 30, 1)
                .texOffs(20, 0).addBox(0f, -32f, -5f, 1, 30, 4)
                .texOffs(100, 47).addBox(0f, -34f, -5f, 8, 2, 4)
                .texOffs(120, 28).addBox(2f, -29f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(5.5f, -27f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(2f, -23.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(5.5f, -21.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(2f, -18f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(5.5f, -16f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(2f, -12.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(5.5f, -10.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(2f, -7f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(5.5f, -5f, -4f, 1, 1, 3)
                .texOffs(56, 32).addBox(-0.5f, -26f, -5.5f, 9, 2, 1)
                .texOffs(108, 34).addBox(-0.5f, -16f, -5.5f, 9, 2, 1)
                .texOffs(56, 35).addBox(-0.5f, -6f, -5.5f, 9, 2, 1)
                .texOffs(124, 0).addBox(-0.5f, -20f, -5.6f, 1, 1, 1),
                PartPose.offsetAndRotation(-8f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition leftDoor = back.addOrReplaceChild("left_door", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-8f, -32f, -5f, 8, 30, 1)
                .texOffs(30, 0).addBox(-1f, -32f, -5f, 1, 30, 4)
                .texOffs(100, 53).addBox(-8f, -34f, -5f, 8, 2, 4)
                .texOffs(120, 28).addBox(-6f, -29f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-2.5f, -27f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-6f, -23.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-2.5f, -21.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-6f, -18f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-2.5f, -16f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-6f, -12.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-2.5f, -10.5f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-6f, -7f, -4f, 1, 1, 3)
                .texOffs(120, 28).addBox(-2.5f, -5f, -4f, 1, 1, 3)
                .texOffs(108, 37).addBox(-8.5f, -26f, -5.5f, 9, 2, 1)
                .texOffs(56, 38).addBox(-8.5f, -16f, -5.5f, 9, 2, 1)
                .texOffs(108, 40).addBox(-8.5f, -6f, -5.5f, 9, 2, 1)
                .texOffs(124, 0).addBox(-0.5f, -20f, -5.6f, 1, 1, 1),
                PartPose.offsetAndRotation(8f, 0f, -1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "back" -> root.getChild("back");
            case "head" -> root.getChild("back").getChild("head");
            case "right_door" -> root.getChild("back").getChild("right_door");
            case "left_door" -> root.getChild("back").getChild("left_door");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
