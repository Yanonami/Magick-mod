package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_void_knight_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorVoidKnightUpperMesh
{
    private ArmorVoidKnightUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(88, 15).addBox(-4.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(108, 0).addBox(-5f, -1.1f, -3.2f, 3, 3, 6)
                .texOffs(114, 9).addBox(-5.3f, 1.4f, -2.8f, 2, 2, 5)
                .texOffs(122, 16).addBox(-3f, -5.6f, -0.5f, 1, 2, 1)
                .texOffs(26, 16).addBox(-4.5f, 6f, -3.5f, 7, 2, 7),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(0, 16).addBox(-1.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(54, 16).addBox(2f, -1.1f, -3.2f, 3, 3, 6)
                .texOffs(72, 16).addBox(3.3000002f, 1.4f, -2.8f, 2, 2, 5)
                .texOffs(122, 16).addBox(2f, -5.6f, -0.5f, 1, 2, 1)
                .texOffs(26, 16).addBox(-2.5f, 6f, -3.5f, 7, 2, 7),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition crest = head.addOrReplaceChild("crest", CubeListBuilder.create()
                .texOffs(114, 16).addBox(-0.5f, -4f, -1.5f, 1, 4, 3),
                PartPose.offsetAndRotation(0f, -9f, -3f, -0.25f, 0f, 0f));
        PartDefinition crest2 = crest.addOrReplaceChild("crest2", CubeListBuilder.create()
                .texOffs(72, 23).addBox(-0.5f, -4f, -1.5f, 1, 4, 3),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, -0.65f, 0f, 0f));
        PartDefinition crest3 = crest2.addOrReplaceChild("crest3", CubeListBuilder.create()
                .texOffs(108, 9).addBox(-0.5f, -4f, -1f, 1, 4, 2),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, -0.75f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(114, 23).addBox(-0.5f, -0.5f, -4f, 1, 1, 4),
                PartPose.offsetAndRotation(-5f, -5.5f, -1.5f, -0.35f, 0.35f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(114, 23).addBox(-0.5f, -0.5f, -4f, 1, 1, 4),
                PartPose.offsetAndRotation(5f, -5.5f, -1.5f, -0.35f, -0.35f, -0f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-4.5f, 0f, 0f, 9, 14, 1),
                PartPose.offsetAndRotation(0f, 0.3f, 3.2f, 0f, 0f, 0f));
        PartDefinition cape2 = cape.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(26, 25).addBox(-4.5f, 0f, 0f, 9, 7, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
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
            case "crest" -> root.getChild("head").getChild("crest");
            case "crest2" -> root.getChild("head").getChild("crest").getChild("crest2");
            case "crest3" -> root.getChild("head").getChild("crest").getChild("crest2").getChild("crest3");
            case "horn_r" -> root.getChild("head").getChild("horn_r");
            case "horn_l" -> root.getChild("head").getChild("horn_l");
            case "cape" -> root.getChild("body").getChild("cape");
            case "cape2" -> root.getChild("body").getChild("cape").getChild("cape2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
