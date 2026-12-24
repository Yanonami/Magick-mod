package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.NaturePatronMesh;
import com.yanonami.magick.entity.NaturePatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Tsutamaru: a cauda balança, a folha do chapéu ondula no vento e o cajado acompanha o braço. Sementes: um arremesso
 * com o braço livre; Raízes: bate o cajado no chão; Florada: planta o cajado e se ajoelha; Espinhos: se encolhe e abre.
 */
public class NaturePatronModel extends PatronBeastModel<NaturePatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "nature_patron"), "main");
    private final ModelPart tail, leaf, staff;

    public NaturePatronModel(ModelPart root)
    {
        super(root, NaturePatronMesh::get);
        tail = part("tail");
        leaf = part("leaf");
        staff = part("staff");
    }

    @Override
    protected void animate(NaturePatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        tail.yRot += Mth.sin(age * 0.09f) * 0.3f;
        tail.xRot += amount * 0.3f;
        if (fallen)
        {
            leaf.xRot += 0.6f;
            staff.xRot += 1.2f;
            return;
        }
        leaf.zRot += Mth.sin(age * 0.06f) * 0.06f;
        leaf.xRot += Mth.cos(age * 0.05f) * 0.04f - amount * 0.1f;

        float st = bump(p.anim(NaturePatronEntity.SEEDS, age, NaturePatronEntity.SEEDS_TICKS));
        if (st > 0f)
        {
            armL.xRot -= 2.0f * st;
            armL.zRot -= 0.3f * st;
            body.yRot += 0.3f * st;
        }
        float rt = p.anim(NaturePatronEntity.ROOTS, age, NaturePatronEntity.ROOTS_TICKS);
        if (rt > 0f)
        {
            float w = windup(rt, 0.55f);
            armR.xRot -= 2.2f * w;
            if (foreR != null) foreR.xRot -= 0.4f * w;
            body.xRot -= 0.2f * w;
            root.y += (rt > 0.55f ? 1.5f : 0f) * bump(rt);
        }
        float bt = p.anim(NaturePatronEntity.BLOOM, age, NaturePatronEntity.BLOOM_TICKS);
        if (bt > 0f)
        {
            float h = hold(bt, 0.15f);
            armR.xRot -= 0.9f * h;
            armL.xRot -= 0.9f * h;
            armL.yRot -= 0.4f * h;
            root.y += 2.5f * h;
            if (legR != null) legR.xRot -= 1.0f * h;
            if (shinR != null) shinR.xRot += 1.4f * h;
            head.xRot += 0.3f * h;
            leaf.yRot += age * 0.2f * h;
        }
        float tt = p.anim(NaturePatronEntity.THORNS, age, NaturePatronEntity.THORNS_TICKS);
        if (tt > 0f)
        {
            float w = windup(tt, 0.4f);
            float curl = tt < 0.4f ? w : 0f, open = tt >= 0.4f ? w : 0f;
            body.xRot += 0.5f * curl - 0.2f * open;
            armR.zRot += -0.5f * curl + 1.2f * open;
            armL.zRot -= -0.5f * curl + 1.2f * open;
            root.y += 2f * curl;
        }
        float sw = bump(p.anim(NaturePatronEntity.SWING, age, NaturePatronEntity.SWING_TICKS));
        if (sw > 0f)
        {
            armR.xRot -= 1.6f * sw;
            armR.yRot += 0.5f * sw;
            body.yRot += 0.3f * sw;
        }
    }
}
