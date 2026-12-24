package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.GraveVultureMesh;
import com.yanonami.magick.entity.GraveVultureEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Abutre Sepulcral: planeia com asas largas e batidas lentas; no mergulho dobra as asas e estica o pescoço. */
public class GraveVultureModel extends BeastModel<GraveVultureEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "grave_vulture"), "main");
    private final ModelPart body, neck, head, wingR, wingL, tail, legR, legL;

    public GraveVultureModel(ModelPart root)
    {
        super(root, GraveVultureMesh::get);
        body = part("body");
        neck = part("neck");
        head = part("head");
        wingR = part("wing_r");
        wingL = part("wing_l");
        tail = part("tail");
        legR = part("leg_r");
        legL = part("leg_l");
    }

    @Override
    protected void animate(GraveVultureEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float flap = Mth.sin(age * 0.25f) * 0.5f;
        wingR.zRot = flap;
        wingL.zRot = -flap;
        neck.xRot = 0.3f + Mth.sin(age * 0.1f) * 0.1f;
        head.xRot = -0.3f;
        head.yRot = yaw * 0.5f;
        legR.xRot = legL.xRot = 0.6f;
        float swoop = hold(e.anim(com.yanonami.magick.entity.GraveVultureEntity.SWOOP, age, com.yanonami.magick.entity.GraveVultureEntity.SWOOP_TICKS), 0.2f);
        wingR.zRot = Mth.lerp(swoop, wingR.zRot, 1.1f);
        wingL.zRot = Mth.lerp(swoop, wingL.zRot, -1.1f);
        wingR.yRot = 0.6f * swoop;
        wingL.yRot = -0.6f * swoop;
        neck.xRot -= 0.8f * swoop;
        legR.xRot = legL.xRot = 0.6f - 1.2f * swoop;
    }
}
