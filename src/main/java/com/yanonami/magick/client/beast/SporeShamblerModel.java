package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.SporeShamblerMesh;
import com.yanonami.magick.entity.SporeShamblerEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Cogumelo Errante: anda arrastado, gingando o chapéu pesado; ataca com os dois braços; nos esporos, o chapéu sacode e infla. */
public class SporeShamblerModel extends BeastModel<SporeShamblerEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "spore_shambler"), "main");
    private final ModelPart body, cap, armR, armL, legR, legL;

    public SporeShamblerModel(ModelPart root)
    {
        super(root, SporeShamblerMesh::get);
        body = part("body");
        cap = part("cap");
        armR = part("arm_r");
        armL = part("arm_l");
        legR = part("leg_r");
        legL = part("leg_l");
    }

    @Override
    protected void animate(SporeShamblerEntity s, float walk, float amount, float age, float yaw, float pitch)
    {
        float c = Mth.cos(walk * 0.7f) * amount;
        legR.xRot = c * 0.7f;
        legL.xRot = -c * 0.7f;
        armR.xRot = -c * 0.4f;
        armL.xRot = c * 0.4f;
        body.zRot = c * 0.08f;
        cap.zRot = -c * 0.1f + Mth.sin(age * 0.05f) * 0.03f;
        cap.yRot = yaw * 0.5f;
        cap.xRot = pitch * 0.3f;
        if (attackTime > 0f)
        {
            float a = Mth.sin(attackTime * Mth.PI);
            armR.xRot = armL.xRot = -1.8f * a;
            body.xRot = 0.2f * a;
        }
        float sp = s.anim(SporeShamblerEntity.SPORES, age, SporeShamblerEntity.SPORES_TICKS);
        if (sp > 0f)
        {
            float h = hold(sp, 0.15f);
            cap.zRot += Mth.sin(age * 1.5f) * 0.2f * h;
            cap.xScale = cap.zScale = 1f + 0.15f * h;
            cap.yScale = 1f + 0.1f * h;
            armR.zRot = 0.6f * h;
            armL.zRot = -0.6f * h;
        }
    }
}
