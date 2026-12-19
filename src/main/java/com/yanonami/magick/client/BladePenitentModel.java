package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.BladePenitentMesh;
import com.yanonami.magick.entity.BladePenitentEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Penitente das Lâminas. Animações: flutua subindo e descendo devagar, o manto esfarrapado
 * ondula, a cabeça vendada pende para a frente, as mãos amarradas balançam; oito espadas giram
 * em volta dele, de ponta para baixo. No golpe, as espadas da frente se inclinam e cortam; no
 * arremesso, uma espada sai voando; na chuva de lâminas, ele ergue a cabeça e todas as espadas
 * sobem acima dele, giram rápido e mergulham.
 */
public class BladePenitentModel extends HierarchicalModel<BladePenitentEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "blade_penitent"), "main");

    private final ModelPart root, robe, body, head, ribbon, rightArm, leftArm;
    private final ModelPart[] swords = new ModelPart[8];

    public BladePenitentModel(ModelPart root)
    {
        this.root = root;
        robe = BladePenitentMesh.get(root, "robe");
        body = BladePenitentMesh.get(root, "body");
        head = BladePenitentMesh.get(root, "head");
        ribbon = BladePenitentMesh.get(root, "ribbon");
        rightArm = BladePenitentMesh.get(root, "right_arm");
        leftArm = BladePenitentMesh.get(root, "left_arm");
        for (int i = 0; i < 8; i++)
            swords[i] = BladePenitentMesh.get(root, "sword" + i);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(BladePenitentEntity penitent, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float amount = Math.min(limbSwingAmount, 1f);
        float hover = Mth.sin(age * 0.07f) * 1.2f - 1.2f;
        body.y += hover;
        robe.y += hover;
        // Inclina para a frente ao deslizar.
        body.xRot = 0.15f * amount;
        robe.xRot = 0.12f * amount + Mth.sin(age * 0.11f) * 0.03f;
        robe.zRot = Mth.sin(age * 0.08f) * 0.03f;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = 0.35f + headPitch * Mth.DEG_TO_RAD * 0.4f;
        ribbon.xRot = 0.25f + 0.5f * amount + Mth.sin(age * 0.2f) * 0.12f;
        // Mãos amarradas à frente.
        rightArm.xRot = -0.55f + Mth.sin(age * 0.07f) * 0.05f;
        leftArm.xRot = -0.55f + Mth.sin(age * 0.07f) * 0.05f;
        rightArm.zRot = -0.3f;
        leftArm.zRot = 0.3f;

        float speed = 0.04f, radius = 11f, height = 4f + hover, tilt = 0.12f;

        // Chuva de lâminas: as espadas sobem acima da cabeça e mergulham.
        float rain = penitent.rainAnim(age);
        float rise = 0f;
        if (rain > 0f)
        {
            rise = rain < 0.7f ? Mth.sin(Math.min(rain / 0.35f, 1f) * Mth.HALF_PI) : 1f - (rain - 0.7f) / 0.3f;
            head.xRot = Mth.lerp(rise, head.xRot, -0.5f);
            rightArm.xRot = Mth.lerp(rise, rightArm.xRot, -2.6f);
            leftArm.xRot = Mth.lerp(rise, leftArm.xRot, -2.6f);
            speed += 0.25f * rise;
            radius -= 6f * rise;
            height -= 24f * rise;
        }

        float slash = attackTime > 0f ? Mth.sin(attackTime * Mth.PI) : 0f;
        float fling = penitent.flingAnim(age);
        for (int i = 0; i < 8; i++)
        {
            float a = age * speed + i * Mth.PI / 4f;
            ModelPart s = swords[i];
            s.x = Mth.cos(a) * radius;
            s.z = Mth.sin(a) * radius;
            s.y = height + Mth.sin(age * 0.09f + i * 0.8f) * 1.5f;
            s.yRot = -a;
            s.zRot = -tilt; // ponta levemente para fora
            // Golpe: as espadas da frente cortam.
            if (slash > 0f && s.z < 0f)
            {
                s.z -= 3f * slash;
                s.zRot = -tilt + 1.3f * slash * Mth.cos(a);
                s.xRot = -1.0f * slash;
            }
            if (rise > 0f)
                s.zRot = Mth.lerp(rise, s.zRot, 0f);
        }
        // Arremesso: uma espada some (voou) e volta.
        if (fling > 0f && fling < 0.85f)
            swords[0].visible = false;
    }
}
