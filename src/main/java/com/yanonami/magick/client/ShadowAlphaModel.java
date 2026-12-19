package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.ShadowAlphaMesh;
import com.yanonami.magick.entity.ShadowAlphaEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Alfa de Mil Olhos. Animações: passada longa e pesada de hiena (pernas compridas dobrando nas
 * canelas, corcunda subindo e descendo), cabeça baixa farejando, gavinhas de pelo das costas
 * ondulando sem parar (agitadas quando caça), rabo de fios balançando; no uivo, ergue a cabeça
 * e abre a boca com as gavinhas eriçadas; no olhar, encolhe e "encara" com o corpo todo;
 * na mordida, dá um bote com a cabeça.
 */
public class ShadowAlphaModel extends HierarchicalModel<ShadowAlphaEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "shadow_alpha"), "main");

    private static final int TENDRILS = 8;

    private final ModelPart root, body, hump, head, jaw, tail, tailTip;
    private final ModelPart frontRight, frontLeft, backRight, backLeft, frontRightShin, frontLeftShin, backRightShin, backLeftShin;
    private final ModelPart[][] tendrils = new ModelPart[TENDRILS][2];

    public ShadowAlphaModel(ModelPart root)
    {
        this.root = root;
        body = ShadowAlphaMesh.get(root, "body");
        hump = ShadowAlphaMesh.get(root, "hump");
        head = ShadowAlphaMesh.get(root, "head");
        jaw = ShadowAlphaMesh.get(root, "jaw");
        tail = ShadowAlphaMesh.get(root, "tail");
        tailTip = ShadowAlphaMesh.get(root, "tail_tip");
        frontRight = ShadowAlphaMesh.get(root, "front_right_leg");
        frontLeft = ShadowAlphaMesh.get(root, "front_left_leg");
        backRight = ShadowAlphaMesh.get(root, "back_right_leg");
        backLeft = ShadowAlphaMesh.get(root, "back_left_leg");
        frontRightShin = ShadowAlphaMesh.get(root, "front_right_shin");
        frontLeftShin = ShadowAlphaMesh.get(root, "front_left_shin");
        backRightShin = ShadowAlphaMesh.get(root, "back_right_shin");
        backLeftShin = ShadowAlphaMesh.get(root, "back_left_shin");
        for (int i = 0; i < TENDRILS; i++)
            for (int s = 0; s < 2; s++)
                tendrils[i][s] = ShadowAlphaMesh.get(root, "tendril" + i + "_" + s);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(ShadowAlphaEntity alpha, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 0.55f;
        float amount = Math.min(limbSwingAmount * 1.2f, 1f);
        boolean hunting = alpha.isAggressive();

        // Passada de hiena: perna sobe, canela dobra na volta.
        float fr = Mth.cos(walk), fl = Mth.cos(walk + Mth.PI), br = Mth.cos(walk + Mth.PI * 0.5f), bl = Mth.cos(walk + Mth.PI * 1.5f);
        frontRight.xRot = fr * 0.7f * amount;
        frontLeft.xRot = fl * 0.7f * amount;
        backRight.xRot = br * 0.7f * amount;
        backLeft.xRot = bl * 0.7f * amount;
        frontRightShin.xRot = Math.max(0f, -Mth.sin(walk)) * 0.9f * amount;
        frontLeftShin.xRot = Math.max(0f, Mth.sin(walk)) * 0.9f * amount;
        backRightShin.xRot = -Math.max(0f, -Mth.sin(walk + Mth.PI * 0.5f)) * 0.7f * amount;
        backLeftShin.xRot = -Math.max(0f, Mth.sin(walk + Mth.PI * 0.5f)) * 0.7f * amount;
        body.y -= Math.abs(Mth.sin(walk)) * 1.2f * amount - Mth.sin(age * 0.07f) * 0.3f;
        body.xRot += Mth.sin(walk * 2f) * 0.04f * amount;
        hump.yScale = 1f + Mth.sin(age * 0.07f) * 0.03f; // respiração pesada

        // Cabeça baixa farejando.
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.6f;
        head.xRot += headPitch * Mth.DEG_TO_RAD * 0.4f + Mth.sin(age * 0.11f) * 0.04f;
        float open = 0.08f + Math.max(0f, Mth.sin(age * 0.09f)) * 0.08f + (hunting ? 0.15f : 0f);

        // Gavinhas ondulando.
        float agitation = hunting ? 1.8f : 1f;
        for (int i = 0; i < TENDRILS; i++)
        {
            float phase = age * 0.09f * agitation + i * 0.9f;
            tendrils[i][0].xRot += Mth.sin(phase) * 0.18f * agitation;
            tendrils[i][0].zRot += Mth.cos(phase * 0.8f) * 0.15f * agitation;
            tendrils[i][1].xRot += Mth.sin(phase - 1.1f) * 0.35f * agitation;
            tendrils[i][1].zRot += Mth.cos(phase * 0.7f - 1f) * 0.25f * agitation;
        }

        // Rabo de fios.
        tail.yRot = Mth.sin(age * 0.08f) * 0.3f + Mth.sin(walk) * 0.25f * amount;
        tailTip.yRot = Mth.sin(age * 0.08f - 0.8f) * 0.4f;

        // Bote.
        if (attackTime > 0f)
        {
            float lunge = Mth.sin(attackTime * Mth.PI);
            head.xRot -= 0.35f * lunge;
            head.z -= 2f * lunge;
            open = Math.max(open, attackTime < 0.55f ? 0.9f * Mth.sin(attackTime / 0.55f * Mth.HALF_PI) : 0f);
            body.xRot += 0.08f * lunge;
        }

        // Uivo: cabeça para o céu, boca aberta, gavinhas eriçadas.
        float howl = alpha.howlAnim(age);
        if (howl > 0f)
        {
            float h = Mth.sin(Math.min(howl * 1.6f, 1f) * Mth.HALF_PI) * (howl > 0.8f ? (1f - howl) / 0.2f : 1f);
            head.xRot -= 1.1f * h;
            open = Math.max(open, 0.8f * h);
            body.xRot -= 0.15f * h;
            for (int i = 0; i < TENDRILS; i++)
                tendrils[i][0].xRot -= 0.5f * h;
        }

        // Olhar: encolhe e encara, tremendo.
        float gaze = alpha.gazeAnim(age);
        if (gaze > 0f)
        {
            float g = Mth.sin(gaze * Mth.PI);
            body.y += 1.5f * g;
            head.xRot -= 0.25f * g;
            body.x += Mth.sin(age * 2.5f) * 0.2f * g;
            for (int i = 0; i < TENDRILS; i++)
                tendrils[i][1].xRot -= 0.6f * g;
        }
        jaw.xRot = open;
    }
}
