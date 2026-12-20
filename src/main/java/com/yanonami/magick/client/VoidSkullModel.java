package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.VoidSkullMesh;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

/** Caveira do abismo: a mandíbula abre e fecha mordendo; a velocidade da mordida vem de {@link #bite}. */
public class VoidSkullModel<T extends Entity> extends HierarchicalModel<T>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "void_skull"), "main");

    private final ModelPart root, jaw;
    /** Ritmo da mordida (radianos por tick); 0 = boca fechada. */
    public float bite = 0.9f;

    public VoidSkullModel(ModelPart root)
    {
        this.root = root;
        jaw = VoidSkullMesh.get(root, "jaw");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        jaw.xRot = bite == 0 ? 0 : 0.25f + 0.25f * Mth.sin(age * bite);
    }
}
