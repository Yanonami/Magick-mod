package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.KiteSerpentMesh;
import com.yanonami.magick.entity.KiteSerpentEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Serpente Pipa: o corpo ondula em S como pipa ao vento, as fitas tremulam, as asinhas batem; boca aberta no mergulho e na rajada. */
public class KiteSerpentModel extends BeastModel<KiteSerpentEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "kite_serpent"), "main");
    private final ModelPart head, jaw, wingR, wingL;
    private final ModelPart[] segs = new ModelPart[6], ribbons = new ModelPart[2];

    public KiteSerpentModel(ModelPart root)
    {
        super(root, KiteSerpentMesh::get);
        head = part("head");
        jaw = part("jaw");
        wingR = part("wing_r");
        wingL = part("wing_l");
        for (int i = 0; i < 6; i++)
            segs[i] = part("seg" + i);
        for (int k = 0; k < 2; k++)
            ribbons[k] = part("ribbon" + k);
    }

    @Override
    protected void animate(KiteSerpentEntity k, float walk, float amount, float age, float yaw, float pitch)
    {
        float dive = hold(k.anim(KiteSerpentEntity.DIVE, age, KiteSerpentEntity.DIVE_TICKS), 0.1f);
        float gust = bump(k.anim(KiteSerpentEntity.GUST, age, KiteSerpentEntity.GUST_TICKS));
        float wave = 0.35f * (1f - dive * 0.7f);
        head.yRot = yaw * 0.5f + Mth.sin(age * 0.15f) * 0.15f;
        head.xRot = pitch * 0.5f + dive * 0.3f;
        for (int i = 0; i < 6; i++)
        {
            segs[i].yRot = Mth.sin(age * 0.15f - i * 0.8f) * wave;
            segs[i].xRot = Mth.sin(age * 0.1f - i * 0.6f) * 0.12f - (i == 0 ? dive * 0.3f : 0f);
        }
        for (int r = 0; r < 2; r++)
        {
            ribbons[r].yRot = Mth.sin(age * 0.4f + r * 2f) * 0.4f;
            ribbons[r].xRot = Mth.sin(age * 0.3f + r) * 0.3f;
        }
        wingR.zRot = Mth.sin(age * 0.4f) * 0.4f;
        wingL.zRot = -wingR.zRot;
        jaw.xRot = 0.1f + Math.max(dive, gust) * 0.7f;
    }
}
