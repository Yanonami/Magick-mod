package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.SkyRayMesh;
import com.yanonami.magick.entity.SkyRayEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Raia Celeste: as asas ondulam como num nado lento; o rabo de fita segue atrás; na rajada as asas batem forte. */
public class SkyRayModel extends BeastModel<SkyRayEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "sky_ray"), "main");
    private final ModelPart body, wingR, wingL, wingTipR, wingTipL, tail, tailTip;

    public SkyRayModel(ModelPart root)
    {
        super(root, SkyRayMesh::get);
        body = part("body");
        wingR = part("wing_r");
        wingL = part("wing_l");
        wingTipR = part("wing_tip_r");
        wingTipL = part("wing_tip_l");
        tail = part("tail");
        tailTip = part("tail_tip");
    }

    @Override
    protected void animate(SkyRayEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float wave = Mth.sin(age * 0.18f);
        wingR.zRot = wave * 0.35f;
        wingL.zRot = -wave * 0.35f;
        wingTipR.zRot = Mth.sin(age * 0.18f - 0.8f) * 0.45f;
        wingTipL.zRot = -Mth.sin(age * 0.18f - 0.8f) * 0.45f;
        tail.xRot = Mth.sin(age * 0.18f - 1.2f) * 0.2f;
        tailTip.xRot = Mth.sin(age * 0.18f - 2f) * 0.3f;
        tail.yRot = Mth.sin(age * 0.07f) * 0.2f;
        float gust = bump(e.anim(com.yanonami.magick.entity.SkyRayEntity.GUST, age, com.yanonami.magick.entity.SkyRayEntity.GUST_TICKS));
        wingR.zRot += Mth.sin(age * 1.2f) * 0.6f * gust;
        wingL.zRot -= Mth.sin(age * 1.2f) * 0.6f * gust;
        body.xRot = 0.3f * gust;
    }
}
