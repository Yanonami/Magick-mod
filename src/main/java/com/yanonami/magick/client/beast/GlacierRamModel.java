package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.GlacierRamMesh;
import com.yanonami.magick.entity.GlacierRamEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Carneiro Glacial: trota, mastiga parado; na investida abaixa a cabeça, raspa o casco e galopa de cabeça baixa. */
public class GlacierRamModel extends BeastModel<GlacierRamEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "glacier_ram"), "main");
    private final ModelPart body, head, tail, fr, fl, br, bl;

    public GlacierRamModel(ModelPart root)
    {
        super(root, GlacierRamMesh::get);
        body = part("body");
        head = part("head");
        tail = part("tail");
        fr = part("leg_fr");
        fl = part("leg_fl");
        br = part("leg_br");
        bl = part("leg_bl");
    }

    @Override
    protected void animate(GlacierRamEntity r, float walk, float amount, float age, float yaw, float pitch)
    {
        trot(fr, fl, br, bl, walk, amount, 0.8f);
        head.yRot = yaw * 0.7f;
        head.xRot = pitch * 0.6f + (amount < 0.1f ? Mth.sin(age * 0.3f) * 0.03f : 0f);
        tail.yRot = Mth.sin(age * 0.2f) * 0.2f;
        float t = r.anim(GlacierRamEntity.CHARGE, age, GlacierRamEntity.CHARGE_TICKS);
        if (t > 0f)
        {
            float prep = (float) GlacierRamEntity.PREP_TICKS / GlacierRamEntity.CHARGE_TICKS;
            head.xRot = 0.7f;
            head.yRot = 0f;
            if (t < prep)
            {
                fr.xRot = -0.5f + Mth.sin(age * 1.2f) * 0.6f;    // raspa o casco
                body.xRot = 0.08f;
            }
            else
            {
                float g = age * 1.2f;
                fr.xRot = fl.xRot = Mth.cos(g) * 1.0f;
                br.xRot = bl.xRot = -Mth.cos(g) * 1.0f;
                body.xRot = Mth.sin(g) * 0.08f;
            }
        }
    }
}
