package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.LightningPatronMesh;
import com.yanonami.magick.entity.LightningPatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Raiku: orelhas de lebre que se mexem sozinhas, rabo inquieto, o anel de tambores girando. */
public class LightningPatronModel extends PatronBeastModel<LightningPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "lightning_patron"), "main");
    private final ModelPart earR, earL, earR2, earL2, hat, staff, tail, drums;

    public LightningPatronModel(ModelPart root)
    {
        super(root, LightningPatronMesh::get);
        earR = part("ear_r");
        earL = part("ear_l");
        earR2 = part("ear_r2");
        earL2 = part("ear_l2");
        hat = part("hat");
        staff = part("staff");
        tail = part("tail");
        drums = part("drums");
    }

    @Override
    protected void animate(LightningPatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        if (fallen)
        {
            earR.zRot -= 0.8f;
            earL.zRot += 0.8f;
            earR2.xRot += 0.5f;
            earL2.xRot += 0.5f;
            hat.zRot += 0.4f;
            return;
        }
        // Orelhas: tremidinhas de vez em quando, para trás quando corre.
        float twitch = Mth.sin(age * 0.7f) * (Mth.sin(age * 0.05f) > 0.85f ? 0.2f : 0.02f);
        earR.zRot += twitch;
        earL.zRot -= Mth.sin(age * 0.7f + 2f) * (Mth.sin(age * 0.05f + 1.5f) > 0.85f ? 0.2f : 0.02f);
        earR.xRot += amount * 0.5f;
        earL.xRot += amount * 0.5f;
        earR2.xRot += Mth.sin(age * 0.12f) * 0.1f + amount * 0.3f;
        earL2.xRot += Mth.sin(age * 0.12f + 1f) * 0.1f + amount * 0.3f;
        tail.yRot += Mth.sin(age * 0.5f) * 0.15f;
        drums.zRot += age * 0.02f;

        float bolt = windup(p.anim(LightningPatronEntity.BOLT, age, LightningPatronEntity.BOLT_TICKS), 0.6f);
        if (bolt > 0f)
        {
            // Ergue o cajado ao céu; os tambores giram rápido.
            armR.xRot -= 2.6f * bolt;
            if (foreR != null) foreR.xRot += 0.35f * bolt;
            staff.xRot -= 0.3f * bolt;
            head.xRot -= 0.5f * bolt;
            drums.zRot += bolt * age * 0.15f;
            earR.zRot += 0.3f * bolt;
            earL.zRot -= 0.3f * bolt;
        }
        float chain = bump(p.anim(LightningPatronEntity.CHAIN, age, LightningPatronEntity.CHAIN_TICKS));
        if (chain > 0f)
        {
            // Aponta o cajado para o alvo, tremendo de eletricidade.
            armR.xRot -= 1.4f * chain;
            if (foreR != null) foreR.xRot += 0.35f * chain;
            staff.xRot -= 1.0f * chain;
            armL.xRot -= 1.0f * chain;
            staff.zRot += Mth.sin(age * 3f) * 0.08f * chain;
            body.xRot -= 0.1f * chain;
        }
        float bt = p.anim(LightningPatronEntity.BLINK, age, LightningPatronEntity.BLINK_TICKS);
        if (bt > 0f)
        {
            // Reaparece girando com o cajado.
            body.yRot += Mth.TWO_PI * bt;
            head.yRot += Mth.TWO_PI * bt;
            armR.zRot += 1.1f * bump(bt);
            armR.xRot -= 0.8f * bump(bt);
        }
        float orb = bump(p.anim(LightningPatronEntity.ORB, age, LightningPatronEntity.ORB_TICKS));
        if (orb > 0f)
        {
            // Junta as patas à frente e solta a orbe.
            armR.xRot -= 1.2f * orb;
            armL.xRot -= 1.3f * orb;
            armR.zRot -= 0.3f * orb;
            armL.zRot += 0.4f * orb;
        }
        float sw = p.anim(LightningPatronEntity.SWING, age, LightningPatronEntity.SWING_TICKS);
        if (sw > 0f)
        {
            float w = windup(sw, 0.4f);
            armR.xRot -= 2.0f * w;
            staff.xRot += 0.6f * w;
            body.yRot += 0.3f * bump(sw);
        }
    }
}
