package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.BoulderArmadilloMesh;
import com.yanonami.magick.entity.BoulderArmadilloEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Tatu Rochedo: trota de focinho baixo; ao rolar, esconde patas, cabeça e rabo e gira inteiro como uma pedra. */
public class BoulderArmadilloModel extends BeastModel<BoulderArmadilloEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "boulder_armadillo"), "main");
    private final ModelPart body, head, tail, legFr, legFl, legBr, legBl;

    public BoulderArmadilloModel(ModelPart root)
    {
        super(root, BoulderArmadilloMesh::get);
        body = part("body");
        head = part("head");
        tail = part("tail");
        legFr = part("leg_fr");
        legFl = part("leg_fl");
        legBr = part("leg_br");
        legBl = part("leg_bl");
    }

    @Override
    protected void animate(BoulderArmadilloEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        trot(legFr, legFl, legBr, legBl, walk * 1.3f, amount, 0.8f);
        head.yRot = yaw;
        head.xRot = pitch + Mth.sin(age * 0.08f) * 0.05f;
        tail.yRot = Mth.sin(walk) * 0.3f * amount;
        float roll = e.anim(com.yanonami.magick.entity.BoulderArmadilloEntity.ROLL, age, com.yanonami.magick.entity.BoulderArmadilloEntity.ROLL_TICKS);
        if (roll > 0)
        {
            float curl = hold(roll, 0.15f);
            head.xRot = 1.6f * curl;
            tail.xRot = -1.6f * curl;
            legFr.visible = legFl.visible = legBr.visible = legBl.visible = curl < 0.5f;
            body.y += 3 * curl;
            body.xRot = age * 0.6f * curl;
        }
        else
            legFr.visible = legFl.visible = legBr.visible = legBl.visible = true;
    }
}
