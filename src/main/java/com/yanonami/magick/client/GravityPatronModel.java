package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.GravityPatronMesh;
import com.yanonami.magick.entity.GravityPatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Nebrax: voa batendo as asas, a cauda ondula, a boca se abre nos ataques e pedras orbitam. */
public class GravityPatronModel extends PatronBeastModel<GravityPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "gravity_patron"), "main");
    private final ModelPart wingR, wingR2, wingL, wingL2, neck, jaw;
    private final ModelPart[] tail = new ModelPart[6];
    private final ModelPart[] rocks = new ModelPart[3];

    public GravityPatronModel(ModelPart root)
    {
        super(root, GravityPatronMesh::get);
        wingR = part("wing_r");
        wingR2 = part("wing_r2");
        wingL = part("wing_l");
        wingL2 = part("wing_l2");
        neck = part("neck");
        jaw = part("jaw");
        for (int i = 0; i < 5; i++)
            tail[i] = part("tail" + i);
        tail[5] = part("tail_tip");
        for (int k = 0; k < 3; k++)
            rocks[k] = part("rock" + k);
    }

    @Override
    protected boolean walks()
    {
        return false;
    }

    @Override
    protected void animate(GravityPatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        for (int i = 0; i < tail.length; i++)
            tail[i].yRot += Mth.sin(age * 0.08f - i * 0.7f) * (0.1f + i * 0.04f);
        if (fallen)
        {
            wingR.yRot += 0.8f;
            wingL.yRot -= 0.8f;
            wingR.zRot -= 0.5f;
            wingL.zRot += 0.5f;
            jaw.xRot += 0.3f;
            for (ModelPart r : rocks)
                r.visible = false;
            return;
        }
        for (ModelPart r : rocks)
            r.visible = true;
        // Batidas de asa: o corpo sobe a cada batida, a ponta da asa atrasa.
        float speed = 0.3f + amount * 0.2f;
        float flap = Mth.sin(age * speed);
        root.y -= flap * 0.8f;
        float gt = p.anim(GravityPatronEntity.GUST, age, GravityPatronEntity.GUST_TICKS);
        float gust = bump(gt);
        float beat = flap * 0.55f + gust * 1.0f * Mth.sin(gt * Mth.PI * 3f);
        wingR.zRot += beat;
        wingL.zRot -= beat;
        wingR2.zRot += Mth.sin(age * speed - 0.8f) * 0.35f;
        wingL2.zRot -= Mth.sin(age * speed - 0.8f) * 0.35f;
        wingR.yRot -= gust * 0.6f;
        wingL.yRot += gust * 0.6f;
        neck.xRot += Mth.sin(age * speed + 1f) * 0.04f;
        jaw.xRot += Math.max(0f, Mth.sin(age * 0.03f)) * 0.15f;

        float orbit = 9f, spin = 0.04f;
        float hole = windup(p.anim(GravityPatronEntity.HOLE, age, GravityPatronEntity.HOLE_TICKS), 0.5f);
        if (hole > 0f)
        {
            // Rugido para o alto, bracinhos abertos: as pedras são sugadas para perto.
            armR.zRot += 0.8f * hole;
            armL.zRot -= 0.8f * hole;
            neck.xRot -= 0.4f * hole;
            head.xRot -= 0.3f * hole;
            jaw.xRot += 0.7f * hole;
            orbit -= 5f * hole;
            spin += 0.2f * hole;
        }
        float lt = p.anim(GravityPatronEntity.LIFT, age, GravityPatronEntity.LIFT_TICKS);
        if (lt > 0f)
        {
            // Ergue os braços devagar... e os baixa de uma vez.
            float up = lt < 0.6f ? lt / 0.6f : Math.max(0f, 1f - (lt - 0.6f) / 0.15f);
            float slam = lt > 0.6f ? bump((lt - 0.6f) / 0.4f) : 0f;
            armR.xRot -= 2.0f * up - 0.6f * slam;
            armL.xRot -= 2.0f * up - 0.6f * slam;
            neck.xRot += 0.5f * slam;
            jaw.xRot += 0.5f * slam;
        }
        float orb = bump(p.anim(GravityPatronEntity.ORB, age, GravityPatronEntity.ORB_TICKS));
        if (orb > 0f)
        {
            // Cospe a orbe: pescoço para a frente, boca aberta.
            neck.xRot += 0.5f * orb;
            head.xRot += 0.2f * orb;
            jaw.xRot += 0.8f * orb;
        }
        float sw = bump(p.anim(GravityPatronEntity.SWING, age, GravityPatronEntity.SWING_TICKS));
        if (sw > 0f)
        {
            armR.xRot -= 1.6f * sw;
            armL.xRot -= 1.2f * sw;
            jaw.xRot += 0.6f * sw;
            neck.xRot += 0.3f * sw;
        }

        for (int k = 0; k < 3; k++)
        {
            float a = age * spin + k * Mth.TWO_PI / 3f;
            rocks[k].x = Mth.cos(a) * orbit;
            rocks[k].z = Mth.sin(a) * orbit;
            rocks[k].y = 6f + Mth.sin(age * 0.09f + k * 2.1f) * 3f;
            rocks[k].xRot = age * 0.05f + k;
            rocks[k].yRot = age * 0.07f;
        }
    }
}
