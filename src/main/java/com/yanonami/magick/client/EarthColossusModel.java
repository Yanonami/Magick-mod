package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.EarthColossusMesh;
import com.yanonami.magick.entity.EarthColossusEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.EarthColossusEntity.*;

/**
 * Colosso de pedra: sobe da terra tremendo e rugindo, ergue um braço acima da cabeça e desce com tudo
 * (direito, depois esquerdo), ergue os dois e esmaga, inclinando o tronco a cada golpe; no fim afunda
 * tombando de lado.
 */
public class EarthColossusModel extends HierarchicalModel<EarthColossusEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "earth_colossus"), "main");

    private final ModelPart root, body, head, rightArm, rightFore, leftArm, leftFore;

    public EarthColossusModel(ModelPart root)
    {
        this.root = root;
        body = EarthColossusMesh.get(root, "body");
        head = EarthColossusMesh.get(root, "head");
        rightArm = EarthColossusMesh.get(root, "right_arm");
        rightFore = EarthColossusMesh.get(root, "right_forearm");
        leftArm = EarthColossusMesh.get(root, "left_arm");
        leftFore = EarthColossusMesh.get(root, "left_forearm");
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    /** Ângulo do braço numa janela de golpe (ergue de start até hit-3, desce até hit, volta depois); NaN fora dela. */
    private static float swing(float age, int start, int hit)
    {
        if (age < start || age > hit + 12)
            return Float.NaN;
        if (age < hit - 3)
            return Mth.lerp(ease((age - start) / (hit - 3 - start)), -0.3f, -2.9f);
        if (age < hit)
        {
            float t = (age - hit + 3) / 3f;
            return Mth.lerp(t * t, -2.9f, -0.95f);
        }
        if (age < hit + 6)
            return -0.95f;
        return Mth.lerp(ease((age - hit - 6) / 6f), -0.95f, -0.3f);
    }

    private static float arm(float age, int start, int hit)
    {
        float a = swing(age, start, hit), b = swing(age, RAISE_BOTH, HIT_BOTH);
        return !Float.isNaN(b) ? b : !Float.isNaN(a) ? a : -0.3f;
    }

    @Override
    public void setupAnim(EarthColossusEntity colossus, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float emerge = ease(age / EMERGE), crumble = ease((age - CRUMBLE) / (LIFE - CRUMBLE - 4));
        body.y += (1f - emerge) * 36f + crumble * 38f;
        body.zRot += crumble * 0.35f;
        body.xRot += Mth.sin(age * 2.5f) * 0.02f * (1f - emerge);                     // tremendo ao sair
        float roar = Mth.clamp(1f - Math.abs(age - EMERGE + 2) / 8f, 0f, 1f);
        head.xRot -= 0.45f * roar;
        head.yRot = Mth.sin(age * 0.07f) * 0.25f * emerge;

        float r = arm(age, RAISE_R, HIT_R), l = arm(age, RAISE_L, HIT_L);
        rightArm.xRot = r;
        leftArm.xRot = l;
        rightFore.xRot = r < -2f ? -0.2f : -0.5f;
        leftFore.xRot = l < -2f ? -0.2f : -0.5f;
        rightArm.zRot = r < -2f ? 0.15f : 0.05f;
        leftArm.zRot = l < -2f ? -0.15f : -0.05f;
        // O tronco inclina para a frente no impacto.
        for (int hit : new int[] {HIT_R, HIT_L, HIT_BOTH})
            body.xRot += 0.18f * Mth.clamp(1f - Math.abs(age - hit) / 5f, 0f, 1f) * (hit == HIT_BOTH ? 1.6f : 1f);
    }
}
