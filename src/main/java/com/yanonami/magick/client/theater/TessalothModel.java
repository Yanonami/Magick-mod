package com.yanonami.magick.client.theater;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.TessalothMesh;
import com.yanonami.magick.theater.TessalothEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;

import static com.yanonami.magick.theater.TessalothEntity.*;

/**
 * Animação de Tessaloth. Na luta a mão direita segura a cruz dos fios estendida para onde a Pompom está e a sacode no
 * ritmo dela; a esquerda dedilha o ar e faz o gesto de cada ataque (agulhas: sobe e desce apontando; cartas: arremessa
 * de lado; fio: belisca e puxa). A cabeça tomba de um lado para o outro como a de um boneco, o cabelo e as caudas do
 * fraque balançam. Na abertura abre os braços, faz uma reverência, tira a cartola (que passa para a mão esquerda, de
 * boca para cima), mergulha a cruz dos fios nela e a puxa de uma vez: a Pompom sai. Depois devolve a cartola à cabeça.
 */
public class TessalothModel extends HierarchicalModel<TessalothEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "tessaloth"), "main");
    static final String[] TO_CONTROL = {"all", "waist", "torso", "arm_r", "fore_r", "hand_r", "control"};
    static final String[] TO_LEFT_HAND = {"all", "waist", "torso", "arm_l", "fore_l", "hand_l"};

    private final ModelPart root;
    private final Map<String, ModelPart> parts = new HashMap<>();
    /** Para onde está a Pompom, em graus em relação à frente dele, e se ela está no ar (o renderizador preenche). */
    float puppetYaw, puppetLift, puppetDistance = 10;
    /** Tempo na etapa e desde o gesto do ataque (com a fração do quadro). */
    float stageT, gestureT = 1000;
    /** A cartola está na mão (o renderizador a desenha lá). */
    boolean hatInHand;

    public TessalothModel(ModelPart root)
    {
        this.root = root;
    }

    ModelPart p(String name)
    {
        return parts.computeIfAbsent(name, n -> TessalothMesh.get(root, n));
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    void toControl(PoseStack pose, int i)
    {
        for (String n : TO_CONTROL)
            p(n).translateAndRotate(pose);
        p("ctrl" + i).translateAndRotate(pose);
    }

    /** Desenha a cartola de boca para cima na palma da mão esquerda (durante o truque). */
    void renderHatInHand(PoseStack pose, VertexConsumer vc, int light, int overlay)
    {
        ModelPart hat = p("hat");
        pose.pushPose();
        for (String n : TO_LEFT_HAND)
            p(n).translateAndRotate(pose);
        pose.translate(0, 10 / 16f, -0.4f);
        float x = hat.x, y = hat.y, z = hat.z, xr = hat.xRot, yr = hat.yRot, zr = hat.zRot;
        hat.x = hat.y = hat.z = 0;
        hat.xRot = Mth.PI;
        hat.yRot = 0;
        hat.zRot = 0;
        hat.visible = true;
        hat.render(pose, vc, light, overlay);
        hat.x = x;
        hat.y = y;
        hat.z = z;
        hat.xRot = xr;
        hat.yRot = yr;
        hat.zRot = zr;
        hat.visible = false;
        pose.popPose();
    }

    @Override
    public void setupAnim(TessalothEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float st = stageT, sway = Mth.sin(age * 0.05f);
        ModelPart torso = p("torso"), head = p("head"), armR = p("arm_r"), foreR = p("fore_r"), handR = p("hand_r"),
                armL = p("arm_l"), foreL = p("fore_l"), handL = p("hand_l"), control = p("control");

        torso.xRot = 0.12f + sway * 0.03f;
        torso.zRot = Mth.sin(age * 0.037f) * 0.04f;
        head.zRot = (Mth.floor(age / 40) % 2 == 0 ? 0.22f : -0.18f) + Mth.sin(age * 0.3f) * 0.02f;
        head.yRot = Mth.clamp(netHeadYaw, -50, 50) * Mth.DEG_TO_RAD;
        head.xRot = Mth.clamp(headPitch, -30, 30) * Mth.DEG_TO_RAD;
        p("jaw").xRot = 0.08f + Mth.sin(age * 0.09f) * 0.05f;
        for (int i = 0; i < 7; i++)
            p("hair" + i).xRot = 0.15f + Mth.sin(age * 0.08f + i) * 0.08f;
        for (String s : new String[] {"r", "l"})
        {
            p("coat_tail_" + s).xRot += Mth.sin(age * 0.06f + s.length()) * 0.06f;
            p("coat_tail2_" + s).xRot += Mth.sin(age * 0.06f - 0.8f) * 0.08f;
        }

        // Mão dos fios: estendida para a Pompom, sacudindo a cruz no ritmo dela.
        float reach = Mth.clamp((puppetDistance - 6) / 20f, 0, 1);
        armR.xRot = -1.55f - 0.35f * (1 - reach) - 0.35f * puppetLift + Mth.sin(age * 0.3f) * 0.05f;
        armR.yRot = Mth.clamp(puppetYaw, -75, 75) * Mth.DEG_TO_RAD * 0.85f;
        armR.zRot = 0.1f;
        foreR.xRot = -0.5f * (1 - reach) - 0.2f;
        handR.xRot = -(armR.xRot + foreR.xRot) + Mth.sin(age * 0.3f) * 0.15f;
        control.zRot = Mth.sin(age * 0.23f) * 0.25f;
        control.yRot = -armR.yRot;

        // A outra mão dedilha o ar.
        armL.xRot = -0.9f + sway * 0.1f;
        armL.zRot = -0.35f;
        foreL.xRot = -0.9f + Mth.sin(age * 0.08f) * 0.15f;
        handL.xRot = 0.3f;
        for (int k = 0; k < 4; k++)
        {
            p("finger_l" + k).xRot = -0.3f + Mth.sin(age * 0.35f + k * 0.9f) * 0.35f;
            p("finger_r" + k).xRot = -0.6f;
        }

        // O gesto de cada ataque.
        float g = gestureT;
        if (g >= 0 && g < GESTURE && e.stage() != INTRO && e.stage() != RISE)
        {
            float up = g < 14 ? g / 14f : g < GESTURE_HIT ? 1 : Math.max(0, 1 - (g - GESTURE_HIT) / 10f);
            float hit = g >= GESTURE_HIT - 3 ? Math.min(1, (g - GESTURE_HIT + 3) / 3f) * Math.max(0, 1 - (g - GESTURE_HIT - 6) / 10f) : 0;
            switch (e.action())
            {
                case NEEDLES -> {
                    armL.xRot = Mth.lerp(up, armL.xRot, -2.9f) + hit * 1.4f;
                    foreL.xRot = Mth.lerp(up, foreL.xRot, -0.2f);
                    for (int k = 0; k < 4; k++)
                        p("finger_l" + k).xRot = Mth.lerp(up, p("finger_l" + k).xRot, 0.4f) - hit * 0.6f;
                }
                case CARDS -> {
                    // Leva a mão para o outro ombro e arremessa de lado, abrindo os dedos.
                    armL.xRot = Mth.lerp(up, armL.xRot, -1.5f);
                    armL.yRot = Mth.lerp(up, 0, -0.9f) + hit * 1.8f;
                    foreL.xRot = Mth.lerp(up, foreL.xRot, -1.2f) + hit * 1.0f;
                    for (int k = 0; k < 4; k++)
                        p("finger_l" + k).xRot = -0.9f * up + hit * 1.1f;
                }
                case SWEEP -> {
                    // Belisca um fio no alto e o puxa para baixo de uma vez.
                    armL.xRot = Mth.lerp(up, armL.xRot, -2.4f) + hit * 1.6f;
                    armL.zRot = Mth.lerp(up, armL.zRot, -0.8f);
                    for (int k = 0; k < 4; k++)
                        p("finger_l" + k).xRot = k < 2 ? -1.2f * up : 0.2f;
                    torso.xRot += hit * 0.15f;
                }
                default -> {}
            }
        }

        // Atrás das cortinas fechadas os braços ficam junto ao corpo, para não atravessar o tecido.
        if (e.stage() == RISE || e.stage() == INTRO && st < CURTAIN_OPEN + 10)
        {
            armR.xRot = armL.xRot = -0.25f + sway * 0.05f;
            armR.yRot = armL.yRot = 0;
            armR.zRot = 0.25f;
            armL.zRot = -0.25f;
            foreR.xRot = foreL.xRot = -0.5f;
            handR.xRot = 0.2f;
            control.zRot = 0;
        }
        hatInHand = false;
        switch (e.stage())
        {
            case RISE -> {
                float climb = 1 - Mth.clamp(st / RISE_TICKS, 0, 1);
                armL.zRot = Mth.lerp(climb, armL.zRot, -2.6f);
                armR.zRot = Mth.lerp(climb, armR.zRot, 2.6f);
                head.xRot += 0.5f * climb;
            }
            case INTRO -> intro(st, age, torso, head, armR, foreR, handR, armL, foreL, handL);
            case YANK -> {
                float jerk = bump(st, 0, 6, 20, 40) + 0.6f * bump(st, 40, 46, 56, 70);
                armR.xRot -= 0.9f * jerk;
                armL.xRot -= 0.9f * jerk;
                foreR.xRot -= 0.4f * jerk;
                float laugh = bump(st, 20, 30, 80, YANK_TICKS);
                head.xRot -= 0.6f * laugh + Mth.sin(age * 1.6f) * 0.12f * laugh;
                p("jaw").xRot += 0.5f * laugh * (0.6f + 0.4f * Mth.sin(age * 1.8f));
                torso.xRot -= 0.2f * laugh;
            }
            case FALL -> {
                float k = Mth.clamp(st / 30f, 0, 1);
                torso.xRot = Mth.lerp(k, torso.xRot, -0.5f);
                torso.zRot = 0.3f * k;
                armR.xRot = Mth.lerp(k, armR.xRot, -0.2f);
                armL.xRot = Mth.lerp(k, armL.xRot, -0.3f);
                foreR.xRot = foreL.xRot = handR.xRot = 0;
                head.zRot = 0.8f * k;
                head.xRot = -0.4f * k;
                p("jaw").xRot = 0.6f * k;
            }
            default -> {}
        }
        p("hat").zRot += Mth.sin(age * 0.07f) * 0.05f;
        p("hat").visible = !hatInHand;
    }

    /** A abertura: braços abertos, reverência, a cartola na mão, a cruz mergulha nela e puxa a Pompom para fora. */
    private void intro(float st, float age, ModelPart torso, ModelPart head, ModelPart armR, ModelPart foreR, ModelPart handR,
            ModelPart armL, ModelPart foreL, ModelPart handL)
    {
        // Braços abertos enquanto as cortinas correm.
        float open = bump(st, 0, 20, CURTAIN_OPEN, CURTAIN_OPEN + 10);
        armL.zRot = Mth.lerp(open, armL.zRot, -1.4f);
        armR.zRot = Mth.lerp(open, armR.zRot, 1.4f);
        foreL.xRot = Mth.lerp(open, foreL.xRot, -0.2f);
        foreR.xRot = Mth.lerp(open, foreR.xRot, -0.2f);
        head.xRot -= 0.3f * open;
        // Reverência: o corpo dobra, a mão direita vai ao peito.
        float bow = bump(st, CURTAIN_OPEN, CURTAIN_OPEN + 10, BOW_END - 8, BOW_END);
        torso.xRot += 0.65f * bow;
        head.xRot += 0.3f * bow;
        armR.xRot = Mth.lerp(bow, armR.xRot, -1.0f);
        armR.yRot = Mth.lerp(bow, armR.yRot, -0.8f);
        armR.zRot = Mth.lerp(bow, armR.zRot, 0.1f);
        // Tira a cartola: a mão esquerda sobe até a cabeça...
        float lift = bump(st, BOW_END, BOW_END + 12, BOW_END + 14, HAT_OFF);
        float back = bump(st, HAT_BACK - 14, HAT_BACK - 2, HAT_BACK, INTRO_TICKS);
        float toHead = Math.max(lift, back);
        armL.xRot = Mth.lerp(toHead, armL.xRot, -3.0f);
        armL.zRot = Mth.lerp(toHead, armL.zRot, 0.35f);
        foreL.xRot = Mth.lerp(toHead, foreL.xRot, -1.2f);
        // ... e a segura estendida, de boca para cima, até devolvê-la.
        hatInHand = st >= BOW_END + 13 && st < HAT_BACK;
        float hold = bump(st, BOW_END + 14, HAT_OFF, HAT_BACK - 16, HAT_BACK - 12);
        // Bem alta, acima do palco, para a plateia ver o truque.
        armL.xRot = Mth.lerp(hold, armL.xRot, -2.2f);
        armL.zRot = Mth.lerp(hold, armL.zRot, -0.45f);
        foreL.xRot = Mth.lerp(hold, foreL.xRot, -0.2f);
        handL.xRot = Mth.lerp(hold, handL.xRot, 2.4f);
        // Abana a cartola depois do truque.
        if (st > POP + 4 && st < HAT_BACK - 16)
            armL.zRot += Mth.sin(age * 0.5f) * 0.15f;
        // A cruz dos fios mergulha na cartola e sobe de uma vez.
        float dip = bump(st, HAT_OFF, REACH - 6, REACH, POP);
        float pull = bump(st, POP - 1, POP + 2, POP + 10, POP + 26);
        armR.xRot = Mth.lerp(dip, armR.xRot, -2.35f) - 0.6f * pull;
        armR.yRot = Mth.lerp(dip, armR.yRot, -0.55f);
        armR.zRot = Mth.lerp(dip, armR.zRot, 0.1f);
        foreR.xRot = Mth.lerp(dip, foreR.xRot, -0.6f) - 0.4f * pull;
        handR.xRot = -(armR.xRot + foreR.xRot);
        // Ri do próprio truque.
        float laugh = bump(st, POP, POP + 6, POP + 30, POP + 40);
        head.xRot -= 0.5f * laugh;
        p("jaw").xRot += 0.45f * laugh * (0.6f + 0.4f * Mth.sin(age * 1.8f));
    }

    /** 0 antes de a, sobe até 1 em b, fica até c e volta a 0 em d. */
    static float bump(float t, float a, float b, float c, float d)
    {
        if (t <= a || t >= d) return 0;
        if (t < b) return (t - a) / (b - a);
        if (t <= c) return 1;
        return (d - t) / (d - c);
    }
}
