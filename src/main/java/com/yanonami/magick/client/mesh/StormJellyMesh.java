package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (storm_jelly): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class StormJellyMesh
{
    private StormJellyMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -4f, -6f, 12, 5, 12)
                .texOffs(92, 0).addBox(-4f, -6f, -4f, 8, 2, 8)
                .texOffs(108, 18).addBox(-2f, -7f, -2f, 4, 1, 4)
                .texOffs(92, 10).addBox(-7f, -2f, -3f, 2, 3, 6)
                .texOffs(92, 10).addBox(5f, -2f, -3f, 2, 3, 6)
                .texOffs(92, 19).addBox(-3f, -2f, -7f, 6, 3, 2)
                .texOffs(92, 19).addBox(-3f, -2f, 5f, 6, 3, 2)
                .texOffs(48, 23).addBox(-5f, -5f, 1f, 3, 2, 3)
                .texOffs(48, 23).addBox(2f, -5f, -4f, 3, 2, 3)
                .texOffs(48, 0).addBox(-5.5f, 0f, -5.5f, 11, 1, 11)
                .texOffs(48, 12).addBox(-5f, 1f, -5f, 10, 1, 10)
                .texOffs(0, 17).addBox(-2f, -1f, -2f, 4, 3, 4, new CubeDeformation(0.2f))
                .texOffs(60, 23).addBox(-1f, 2f, -1f, 2, 1, 2)
                .texOffs(88, 20).addBox(4.326704f, 1.75f, 2.1368403f, 1, 2, 1)
                .texOffs(124, 24).addBox(-0.37021878f, 1.75f, 4.9984684f, 1, 2, 1)
                .texOffs(84, 26).addBox(-5.196923f, 1.75f, 2.361628f, 1, 2, 1)
                .texOffs(88, 26).addBox(-5.326704f, 1.75f, -3.1368403f, 1, 2, 1)
                .texOffs(108, 26).addBox(-0.62978125f, 1.75f, -5.9984684f, 1, 2, 1)
                .texOffs(112, 26).addBox(4.196923f, 1.75f, -3.361628f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle0 = bell.addOrReplaceChild("tentacle0", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(68, 23).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(3.8f, 1.5f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle0b = tentacle0.addOrReplaceChild("tentacle0b", CubeListBuilder.create()
                .texOffs(16, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(116, 26).addBox(0.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(76, 23).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle1 = bell.addOrReplaceChild("tentacle1", CubeListBuilder.create()
                .texOffs(124, 8).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(84, 23).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(2.6870058f, 1.5f, 2.6870058f, 0f, 0f, 0f));
        PartDefinition tentacle1b = tentacle1.addOrReplaceChild("tentacle1b", CubeListBuilder.create()
                .texOffs(20, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(120, 26).addBox(-1.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(108, 23).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle2 = bell.addOrReplaceChild("tentacle2", CubeListBuilder.create()
                .texOffs(108, 10).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(116, 23).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(2.326829E-16f, 1.5f, 3.8f, 0f, 0f, 0f));
        PartDefinition tentacle2b = tentacle2.addOrReplaceChild("tentacle2b", CubeListBuilder.create()
                .texOffs(24, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(0, 27).addBox(0.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(0, 24).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle3 = bell.addOrReplaceChild("tentacle3", CubeListBuilder.create()
                .texOffs(112, 10).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(8, 24).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(-2.6870058f, 1.5f, 2.6870058f, 0f, 0f, 0f));
        PartDefinition tentacle3b = tentacle3.addOrReplaceChild("tentacle3b", CubeListBuilder.create()
                .texOffs(28, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(4, 27).addBox(-1.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(16, 24).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle4 = bell.addOrReplaceChild("tentacle4", CubeListBuilder.create()
                .texOffs(116, 10).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(24, 24).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(-3.8f, 1.5f, 4.653658E-16f, 0f, 0f, 0f));
        PartDefinition tentacle4b = tentacle4.addOrReplaceChild("tentacle4b", CubeListBuilder.create()
                .texOffs(32, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(8, 27).addBox(0.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(32, 24).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle5 = bell.addOrReplaceChild("tentacle5", CubeListBuilder.create()
                .texOffs(120, 10).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(40, 24).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(-2.6870058f, 1.5f, -2.6870058f, 0f, 0f, 0f));
        PartDefinition tentacle5b = tentacle5.addOrReplaceChild("tentacle5b", CubeListBuilder.create()
                .texOffs(36, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(12, 27).addBox(-1.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(92, 24).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle6 = bell.addOrReplaceChild("tentacle6", CubeListBuilder.create()
                .texOffs(88, 12).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(100, 24).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(-6.980487E-16f, 1.5f, -3.8f, 0f, 0f, 0f));
        PartDefinition tentacle6b = tentacle6.addOrReplaceChild("tentacle6b", CubeListBuilder.create()
                .texOffs(40, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(16, 27).addBox(0.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(60, 26).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition tentacle7 = bell.addOrReplaceChild("tentacle7", CubeListBuilder.create()
                .texOffs(124, 16).addBox(-0.5f, 0f, -0.5f, 1, 7, 1)
                .texOffs(68, 26).addBox(-1f, 2f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(2.6870058f, 1.5f, -2.6870058f, 0f, 0f, 0f));
        PartDefinition tentacle7b = tentacle7.addOrReplaceChild("tentacle7b", CubeListBuilder.create()
                .texOffs(44, 17).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(20, 27).addBox(-1.5f, 2f, -0.5f, 1, 1, 1)
                .texOffs(76, 26).addBox(-1f, 5.5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "bell" -> root.getChild("bell");
            case "tentacle0" -> root.getChild("bell").getChild("tentacle0");
            case "tentacle0b" -> root.getChild("bell").getChild("tentacle0").getChild("tentacle0b");
            case "tentacle1" -> root.getChild("bell").getChild("tentacle1");
            case "tentacle1b" -> root.getChild("bell").getChild("tentacle1").getChild("tentacle1b");
            case "tentacle2" -> root.getChild("bell").getChild("tentacle2");
            case "tentacle2b" -> root.getChild("bell").getChild("tentacle2").getChild("tentacle2b");
            case "tentacle3" -> root.getChild("bell").getChild("tentacle3");
            case "tentacle3b" -> root.getChild("bell").getChild("tentacle3").getChild("tentacle3b");
            case "tentacle4" -> root.getChild("bell").getChild("tentacle4");
            case "tentacle4b" -> root.getChild("bell").getChild("tentacle4").getChild("tentacle4b");
            case "tentacle5" -> root.getChild("bell").getChild("tentacle5");
            case "tentacle5b" -> root.getChild("bell").getChild("tentacle5").getChild("tentacle5b");
            case "tentacle6" -> root.getChild("bell").getChild("tentacle6");
            case "tentacle6b" -> root.getChild("bell").getChild("tentacle6").getChild("tentacle6b");
            case "tentacle7" -> root.getChild("bell").getChild("tentacle7");
            case "tentacle7b" -> root.getChild("bell").getChild("tentacle7").getChild("tentacle7b");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
