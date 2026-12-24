package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.ThunderCrowMesh;
import com.yanonami.magick.entity.ThunderCrowEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Corvo Trovão: bate as asas em voo, plana; ao chamar o raio abre as asas, arqueia o corpo e ergue o bico. */
public class ThunderCrowModel extends BeastModel<ThunderCrowEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "thunder_crow"), "main");
    private final ModelPart body, head, wingR, wingL, tail, legR, legL;

    public ThunderCrowModel(ModelPart root)
    {
        super(root, ThunderCrowMesh::get);
        body = part("body");
        head = part("head");
        wingR = part("wing_r");
        wingL = part("wing_l");
        tail = part("tail");
        legR = part("leg_r");
        legL = part("leg_l");
    }

    @Override
    protected void animate(ThunderCrowEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float flap = Mth.sin(age * 0.6f) * 0.9f;
        wingR.zRot = flap;
        wingL.zRot = -flap;
        tail.xRot = 0.2f + Mth.sin(age * 0.3f) * 0.1f;
        legR.xRot = legL.xRot = 0.9f;
        head.yRot = yaw * 0.5f;
        float call = bump(e.anim(com.yanonami.magick.entity.ThunderCrowEntity.CALL, age, com.yanonami.magick.entity.ThunderCrowEntity.CALL_TICKS));
        wingR.zRot = Mth.lerp(call, wingR.zRot, -0.6f);
        wingL.zRot = Mth.lerp(call, wingL.zRot, 0.6f);
        head.xRot = -0.9f * call;
        body.xRot = -0.3f * call;
    }
}
