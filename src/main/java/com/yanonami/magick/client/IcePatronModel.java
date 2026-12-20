package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.IcePatronMesh;
import com.yanonami.magick.entity.IcePatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Yukiha: flutua, o coração de gelo pulsa entre as mãos e três lascas de gelo giram em volta. */
public class IcePatronModel extends PatronBeastModel<IcePatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ice_patron"), "main");
    private final ModelPart heart, ponytail;
    private final ModelPart[] shards = new ModelPart[3];

    public IcePatronModel(ModelPart root)
    {
        super(root, IcePatronMesh::get);
        heart = part("heart");
        ponytail = part("ponytail");
        for (int k = 0; k < 3; k++)
            shards[k] = part("shard" + k);
    }

    @Override
    protected boolean walks()
    {
        return false;
    }

    @Override
    protected void animate(IcePatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        ponytail.xRot += amount * 0.5f + Mth.sin(age * 0.1f) * 0.06f;
        ponytail.zRot += Mth.sin(age * 0.07f) * 0.08f;
        float orbit = 8f, spin = 0.05f, lift = 0f;
        if (fallen)
        {
            heart.y += 10f;
            for (ModelPart s : shards)
                s.visible = false;
            return;
        }
        for (ModelPart s : shards)
            s.visible = true;
        // Mãos em concha em volta do coração, que pulsa e gira devagar.
        armR.xRot -= 0.5f;
        armL.xRot -= 0.5f;
        armR.yRot += 0.3f;
        armL.yRot -= 0.3f;
        heart.yRot += age * 0.05f;
        heart.y += Mth.sin(age * 0.12f) * 0.6f;
        float pulse = 1f + Mth.sin(age * 0.2f) * 0.06f;
        heart.xScale = heart.yScale = heart.zScale = pulse;

        float sh = bump(p.anim(IcePatronEntity.SHARDS, age, IcePatronEntity.SHARDS_TICKS));
        if (sh > 0f)
        {
            // Varre o braço direito em leque.
            float t = p.anim(IcePatronEntity.SHARDS, age, IcePatronEntity.SHARDS_TICKS);
            armR.xRot -= 1.0f * sh;
            armR.yRot += -0.8f + 1.6f * t;
            spin = 0.3f;
        }
        float bt = p.anim(IcePatronEntity.BREATH, age, IcePatronEntity.BREATH_TICKS);
        if (bt > 0f)
        {
            // Inclina o rosto e sopra; o cabelo voa para trás.
            float b = hold(bt, 0.15f);
            head.xRot -= 0.2f * b;
            body.xRot -= 0.15f * b;
            armR.zRot += 0.5f * b;
            armL.zRot -= 0.5f * b;
            ponytail.xRot += 0.8f * b;
        }
        float sp = windup(p.anim(IcePatronEntity.SPIKES, age, IcePatronEntity.SPIKES_TICKS), 0.6f);
        if (sp > 0f)
        {
            // Ergue o coração bem alto e o aponta para baixo.
            armR.xRot -= 2.0f * sp;
            armL.xRot -= 2.0f * sp;
            heart.y -= 6f * sp;
            lift = 2f * sp;
        }
        float bz = p.anim(IcePatronEntity.BLIZZARD, age, IcePatronEntity.BLIZZARD_TICKS);
        if (bz > 0f)
        {
            // Braços abertos, girando no meio da nevasca; as lascas se afastam e aceleram.
            float b = hold(bz, 0.1f);
            armR.zRot += 1.3f * b;
            armL.zRot -= 1.3f * b;
            armR.xRot += 0.5f * b;
            armL.xRot += 0.5f * b;
            body.yRot += Mth.sin(age * 0.25f) * 0.35f * b;
            heart.y -= 4f * b;
            orbit += 5f * b;
            spin += 0.25f * b;
            lift += 1f * b;
        }
        float sw = bump(p.anim(IcePatronEntity.SWING, age, IcePatronEntity.SWING_TICKS));
        if (sw > 0f)
            armR.xRot -= 1.4f * sw;

        for (int k = 0; k < 3; k++)
        {
            float a = age * spin + k * Mth.TWO_PI / 3f;
            shards[k].x = Mth.cos(a) * orbit;
            shards[k].z = Mth.sin(a) * orbit;
            shards[k].y = 5f - lift + Mth.sin(age * 0.1f + k * 2f) * 1.5f;
            shards[k].yRot = -a;
        }
    }
}
