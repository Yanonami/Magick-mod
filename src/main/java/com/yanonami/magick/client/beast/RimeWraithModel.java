package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.RimeWraithMesh;
import com.yanonami.magick.entity.RimeWraithEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Espectro de Geada: o manto balança como pano ao vento, os braços pendem; três lascas giram em volta; abre os braços no anel. */
public class RimeWraithModel extends BeastModel<RimeWraithEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "rime_wraith"), "main");
    private final ModelPart body, head, armR, armL;
    private final ModelPart[] shards = new ModelPart[3];

    public RimeWraithModel(ModelPart root)
    {
        super(root, RimeWraithMesh::get);
        body = part("body");
        head = part("head");
        armR = part("arm_r");
        armL = part("arm_l");
        for (int k = 0; k < 3; k++)
            shards[k] = part("shard" + k);
    }

    @Override
    protected void animate(RimeWraithEntity w, float walk, float amount, float age, float yaw, float pitch)
    {
        body.xRot = 0.15f + Mth.sin(age * 0.07f) * 0.05f;
        body.zRot = Mth.sin(age * 0.05f) * 0.05f;
        head.yRot = yaw;
        head.xRot = pitch * 0.7f;
        head.zRot = Mth.sin(age * 0.04f) * 0.08f;
        armR.xRot = -0.3f + Mth.sin(age * 0.08f) * 0.1f;
        armL.xRot = -0.3f + Mth.sin(age * 0.08f + 1f) * 0.1f;
        float orbit = 7f, spin = 0.06f;
        float cast = windup(w.anim(RimeWraithEntity.CAST, age, RimeWraithEntity.CAST_TICKS), 0.5f);
        if (cast > 0f)
        {
            armR.xRot = -0.3f - 1.6f * cast;
            spin = 0.25f;
        }
        float ring = bump(w.anim(RimeWraithEntity.RING, age, RimeWraithEntity.RING_TICKS));
        if (ring > 0f)
        {
            armR.zRot = 1.4f * ring;
            armL.zRot = -1.4f * ring;
            orbit += 8f * ring;
            spin += 0.3f * ring;
            head.xRot -= 0.4f * ring;
        }
        for (int k = 0; k < 3; k++)
        {
            float a = age * spin + k * Mth.TWO_PI / 3f;
            shards[k].x = Mth.cos(a) * orbit;
            shards[k].z = Mth.sin(a) * orbit;
            shards[k].y = 8f + Mth.sin(age * 0.1f + k * 2f) * 1.5f;
            shards[k].yRot = -a;
        }
    }
}
