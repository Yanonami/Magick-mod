package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.MoleSapperMesh;
import com.yanonami.magick.entity.MoleSapperEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Toupeira Sapadora: anda curvada, fareja; atira pedra por cima do ombro; cava com as duas garras e brota de braços erguidos. */
public class MoleSapperModel extends BeastModel<MoleSapperEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "mole_sapper"), "main");
    private final ModelPart body, head, armR, armL, legR, legL;

    public MoleSapperModel(ModelPart root)
    {
        super(root, MoleSapperMesh::get);
        body = part("body");
        head = part("head");
        armR = part("arm_r");
        armL = part("arm_l");
        legR = part("leg_r");
        legL = part("leg_l");
    }

    @Override
    protected void animate(MoleSapperEntity m, float walk, float amount, float age, float yaw, float pitch)
    {
        float c = Mth.cos(walk * 0.9f) * amount;
        legR.xRot = c * 0.9f;
        legL.xRot = -c * 0.9f;
        armR.xRot = -c * 0.6f - 0.3f;
        armL.xRot = c * 0.6f - 0.3f;
        body.zRot = c * 0.06f;
        head.yRot = yaw * 0.8f;
        head.xRot += pitch * 0.5f + Mth.sin(age * 0.4f) * 0.04f;     // fareja
        float th = windup(m.anim(MoleSapperEntity.THROW, age, MoleSapperEntity.THROW_TICKS), 0.5f);
        if (th > 0f)
        {
            armR.xRot = -2.6f * th;
            body.yRot = -0.3f * th;
        }
        float dig = m.anim(MoleSapperEntity.DIG, age, MoleSapperEntity.DIG_TICKS);
        if (dig > 0f)
        {
            float d = Math.min(dig * 3f, 1f);
            body.xRot += 0.8f * d;
            armR.xRot = -0.8f + Mth.sin(age * 1.4f) * 0.8f;
            armL.xRot = -0.8f - Mth.sin(age * 1.4f) * 0.8f;
            root.y += 6f * Math.max(0f, dig * 2.6f - 0.4f);
        }
        float em = bump(m.anim(MoleSapperEntity.EMERGE, age, MoleSapperEntity.EMERGE_TICKS));
        if (em > 0f)
        {
            armR.xRot = armL.xRot = -2.8f * em;
            armR.zRot = 0.5f * em;
            armL.zRot = -0.5f * em;
            head.xRot -= 0.5f * em;
        }
    }
}
