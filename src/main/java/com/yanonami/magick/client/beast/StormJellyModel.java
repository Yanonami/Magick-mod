package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.StormJellyMesh;
import com.yanonami.magick.entity.StormJellyEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Água-viva Tempestade: o sino pulsa (encolhe e estica) e os tentáculos ondulam; no choque, eles se juntam e esticam para baixo. */
public class StormJellyModel extends BeastModel<StormJellyEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "storm_jelly"), "main");
    private final ModelPart bell;
    private final ModelPart[] up = new ModelPart[8], low = new ModelPart[8];

    public StormJellyModel(ModelPart root)
    {
        super(root, StormJellyMesh::get);
        bell = part("bell");
        for (int i = 0; i < 8; i++)
        {
            up[i] = part("tentacle" + i);
            low[i] = part("tentacle" + i + "b");
        }
    }

    @Override
    protected void animate(StormJellyEntity j, float walk, float amount, float age, float yaw, float pitch)
    {
        float pulse = Mth.sin(age * 0.12f);
        bell.yScale = 1f + pulse * 0.08f;
        bell.xScale = bell.zScale = 1f - pulse * 0.06f;
        bell.yRot = age * 0.01f;
        float shock = j.anim(StormJellyEntity.SHOCK, age, StormJellyEntity.SHOCK_TICKS);
        float pull = shock > 0f ? Math.min(1f, shock * 2.5f) * (shock > 0.8f ? (1f - shock) / 0.2f : 1f) : 0f;
        for (int i = 0; i < 8; i++)
        {
            float a = i * Mth.PI / 4f;
            float sway = Mth.sin(age * 0.1f + i) * 0.25f * (1f - pull);
            float out = (0.25f + pulse * 0.12f) * (1f - pull);
            up[i].xRot = Mth.sin(a) * out + sway;
            up[i].zRot = -Mth.cos(a) * out;
            low[i].xRot = Mth.sin(age * 0.13f + i * 0.7f) * 0.35f * (1f - pull);
            if (pull > 0f)
                low[i].yScale = up[i].yScale = 1f + 0.5f * pull + Mth.sin(age * 2f + i) * 0.05f;
        }
    }
}
