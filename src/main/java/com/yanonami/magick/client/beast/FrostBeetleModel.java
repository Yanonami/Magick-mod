package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.FrostBeetleMesh;
import com.yanonami.magick.entity.FrostBeetleEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Escaravelho de Geada: seis patas em tripé; na coroa de espinhos, os élitros de gelo se abrem e tremem. */
public class FrostBeetleModel extends BeastModel<FrostBeetleEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "frost_beetle"), "main");
    private final ModelPart body, head, shellR, shellL, legFr, legFl, legMr, legMl, legBr, legBl;

    public FrostBeetleModel(ModelPart root)
    {
        super(root, FrostBeetleMesh::get);
        body = part("body");
        head = part("head");
        shellR = part("shell_r");
        shellL = part("shell_l");
        legFr = part("leg_fr");
        legFl = part("leg_fl");
        legMr = part("leg_mr");
        legMl = part("leg_ml");
        legBr = part("leg_br");
        legBl = part("leg_bl");
    }

    @Override
    protected void animate(FrostBeetleEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float w = walk * 1.6f, a = Mth.cos(w) * 0.5f * amount, b = -a;
        legFr.yRot = a; legMl.yRot = a; legBr.yRot = a;
        legFl.yRot = b; legMr.yRot = b; legBl.yRot = b;
        legFr.zRot = legMr.zRot = legBr.zRot = Math.max(0, Mth.sin(w)) * -0.3f * amount;
        legFl.zRot = legMl.zRot = legBl.zRot = Math.max(0, -Mth.sin(w)) * 0.3f * amount;
        head.yRot = yaw * 0.5f;
        float burst = hold(e.anim(com.yanonami.magick.entity.FrostBeetleEntity.BURST, age, com.yanonami.magick.entity.FrostBeetleEntity.BURST_TICKS), 0.3f);
        shellR.zRot = 0.9f * burst + Mth.sin(age * 2f) * 0.05f * burst;
        shellL.zRot = -0.9f * burst - Mth.sin(age * 2f) * 0.05f * burst;
        shellR.xRot = shellL.xRot = -0.3f * burst;
    }
}
