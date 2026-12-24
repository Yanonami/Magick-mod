package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.SunStagMesh;
import com.yanonami.magick.entity.SunStagEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Cervo Solar: anda elegante, o halo gira devagar, as orelhas e o rabo mexem; no clarão, empina e o halo se abre. */
public class SunStagModel extends BeastModel<SunStagEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "sun_stag"), "main");
    private final ModelPart body, neck, head, halo, tail, fr, fl, br, bl;

    public SunStagModel(ModelPart root)
    {
        super(root, SunStagMesh::get);
        body = part("body");
        neck = part("neck");
        head = part("head");
        halo = part("halo");
        tail = part("tail");
        fr = part("leg_fr");
        fl = part("leg_fl");
        br = part("leg_br");
        bl = part("leg_bl");
    }

    @Override
    protected void animate(SunStagEntity s, float walk, float amount, float age, float yaw, float pitch)
    {
        trot(fr, fl, br, bl, walk, amount, 0.7f);
        neck.xRot += Mth.sin(walk * 2f) * 0.05f * amount;
        head.yRot = yaw * 0.8f;
        head.xRot += pitch * 0.5f;
        halo.yRot = age * 0.04f;
        halo.y += Mth.sin(age * 0.1f) * 0.4f;
        tail.xRot += Mth.sin(age * 0.3f) * 0.2f;
        float f = bump(s.anim(SunStagEntity.FLASH, age, SunStagEntity.FLASH_TICKS));
        if (f > 0f)
        {
            body.xRot = -0.5f * f;
            fr.xRot = fl.xRot = -1.0f * f;
            br.xRot = bl.xRot = 0.5f * f;
            root.y -= 2f * f;
            halo.xScale = halo.zScale = 1f + 1.2f * f;
            neck.xRot -= 0.3f * f;
        }
    }
}
