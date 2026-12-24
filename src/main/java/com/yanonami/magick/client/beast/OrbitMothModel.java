package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.OrbitMothMesh;
import com.yanonami.magick.entity.OrbitMothEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Mariposa Órbita: bate as quatro asas, o abdômen balança, as antenas tremem e as pedrinhas giram em órbitas inclinadas. */
public class OrbitMothModel extends BeastModel<OrbitMothEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "orbit_moth"), "main");
    private final ModelPart body, abdomen, antR, antL, wingR, wingL, hwingR, hwingL;
    private final ModelPart[] stones = new ModelPart[4];

    public OrbitMothModel(ModelPart root)
    {
        super(root, OrbitMothMesh::get);
        body = part("body");
        abdomen = part("abdomen");
        antR = part("antenna_r");
        antL = part("antenna_l");
        wingR = part("wing_r");
        wingL = part("wing_l");
        hwingR = part("hwing_r");
        hwingL = part("hwing_l");
        for (int k = 0; k < 4; k++)
            stones[k] = part("stone" + k);
    }

    @Override
    protected void animate(OrbitMothEntity m, float walk, float amount, float age, float yaw, float pitch)
    {
        float speed = 0.8f, open = 0.7f;
        float dust = bump(m.anim(OrbitMothEntity.DUST, age, OrbitMothEntity.DUST_TICKS));
        float slam = bump(m.anim(OrbitMothEntity.SLAM, age, OrbitMothEntity.SLAM_TICKS));
        speed += dust * 1.2f;
        open += dust * 0.3f;
        float flap = Mth.sin(age * speed) * open;
        wingR.zRot = flap;
        wingL.zRot = -flap;
        hwingR.zRot = Mth.sin(age * speed - 0.5f) * open * 0.8f;
        hwingL.zRot = -hwingR.zRot;
        root.y += Mth.sin(age * speed) * 0.8f;
        abdomen.xRot += Mth.sin(age * 0.1f) * 0.1f;
        antR.xRot += Mth.sin(age * 0.3f) * 0.08f;
        antL.xRot += Mth.sin(age * 0.3f + 1f) * 0.08f;
        body.xRot = -0.2f * slam + 0.3f * dust;
        float orbit = 6f - 3f * slam;
        for (int k = 0; k < 4; k++)
        {
            float a = age * (0.07f + k * 0.01f) + k * Mth.HALF_PI;
            float tilt = k % 2 == 0 ? 0.6f : -0.6f;
            stones[k].x = Mth.cos(a) * orbit;
            stones[k].z = Mth.sin(a) * orbit;
            stones[k].y = 12f + Mth.sin(a) * orbit * tilt;
            stones[k].xRot = stones[k].yRot = age * 0.1f + k;
        }
    }
}
