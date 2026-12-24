package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.GlassSentinelMesh;
import com.yanonami.magick.entity.GlassSentinelEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Sentinela de Vitral: passos duros com os braços em contrapeso; ao juntar a luz ergue os braços e a cabeça vibra; no disparo recua. */
public class GlassSentinelModel extends BeastModel<GlassSentinelEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "glass_sentinel"), "main");
    private final ModelPart body, head, armR, armL, legR, legL;

    public GlassSentinelModel(ModelPart root)
    {
        super(root, GlassSentinelMesh::get);
        body = part("body");
        head = part("head");
        armR = part("arm_r");
        armL = part("arm_l");
        legR = part("leg_r");
        legL = part("leg_l");
    }

    @Override
    protected void animate(GlassSentinelEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float w = walk * 0.7f;
        legR.xRot = Mth.cos(w) * 0.8f * amount;
        legL.xRot = -Mth.cos(w) * 0.8f * amount;
        armR.xRot = -Mth.cos(w) * 0.5f * amount;
        armL.xRot = Mth.cos(w) * 0.5f * amount;
        head.yRot = yaw;
        head.xRot = pitch;
        float t = e.anim(com.yanonami.magick.entity.GlassSentinelEntity.BEAM, age, com.yanonami.magick.entity.GlassSentinelEntity.BEAM_TICKS);
        if (t > 0)
        {
            float charge = (float) com.yanonami.magick.entity.GlassSentinelEntity.CHARGE / com.yanonami.magick.entity.GlassSentinelEntity.BEAM_TICKS;
            float up = t < charge ? t / charge : 1 - (t - charge) / (1 - charge);
            armR.xRot = armL.xRot = -1.9f * up;
            armR.zRot = 0.4f * up;
            armL.zRot = -0.4f * up;
            head.zRot = t < charge ? Mth.sin(age * 3f) * 0.06f : 0;
            body.xRot = t > charge ? 0.15f * up : 0;
        }
    }
}
