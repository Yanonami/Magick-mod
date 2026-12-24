package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.ReefCrabMesh;
import com.yanonami.magick.entity.ReefCrabEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Caranguejo Recife: as seis patas sobem e descem em ondas, os olhos giram, as pinças estalam; cospe empinando o corpo. */
public class ReefCrabModel extends BeastModel<ReefCrabEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "reef_crab"), "main");
    private final ModelPart body, eyeR, eyeL, clawR, pincerR, clawL, pincerL;
    private final ModelPart[] legs = new ModelPart[6];

    public ReefCrabModel(ModelPart root)
    {
        super(root, ReefCrabMesh::get);
        body = part("body");
        eyeR = part("eye_r");
        eyeL = part("eye_l");
        clawR = part("claw_r");
        pincerR = part("pincer_r");
        clawL = part("claw_l");
        pincerL = part("pincer_l");
        for (int i = 0; i < 6; i++)
            legs[i] = part("leg" + i);
    }

    @Override
    protected void animate(ReefCrabEntity c, float walk, float amount, float age, float yaw, float pitch)
    {
        for (int i = 0; i < 6; i++)
        {
            float s = i < 3 ? -1 : 1;
            legs[i].zRot += Mth.sin(walk * 1.6f + i * 1.3f) * 0.35f * amount * s;
            legs[i].yRot += Mth.cos(walk * 1.6f + i * 1.3f) * 0.25f * amount;
        }
        body.zRot = Mth.sin(walk * 1.6f) * 0.05f * amount;
        eyeR.yRot = Mth.sin(age * 0.07f) * 0.4f + yaw * 0.5f;
        eyeL.yRot = Mth.sin(age * 0.07f + 2f) * 0.4f + yaw * 0.5f;
        pincerR.xRot = Math.max(0f, Mth.sin(age * 0.15f)) * 0.3f;
        pincerL.xRot = Math.max(0f, Mth.sin(age * 0.19f + 1f)) * 0.3f;
        float pinch = bump(c.anim(ReefCrabEntity.PINCH, age, ReefCrabEntity.PINCH_TICKS));
        if (pinch > 0f)
        {
            clawR.yRot -= 0.5f * pinch;
            clawR.xRot = -0.4f * pinch;
            pincerR.xRot = 0.6f * (1f - pinch);
        }
        float spit = bump(c.anim(ReefCrabEntity.SPIT, age, ReefCrabEntity.SPIT_TICKS));
        if (spit > 0f)
        {
            body.xRot = -0.3f * spit;
            clawR.zRot = 0.4f * spit;
            clawL.zRot = -0.4f * spit;
        }
    }
}
