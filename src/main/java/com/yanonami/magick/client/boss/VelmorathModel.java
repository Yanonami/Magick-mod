package com.yanonami.magick.client.boss;

import com.yanonami.magick.Magick;
import com.yanonami.magick.boss.VelmorathEntity;
import com.yanonami.magick.client.mesh.VelmorathMesh;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;

import static com.yanonami.magick.boss.VelmorathEntity.*;

/**
 * Animação de Velmorath. Com o véu ele se move como uma boneca: quase parado, com a cabeça que pula de um ângulo para
 * outro, e gestos exagerados de bobo da corte; quando avança, se agacha e caça. Sem o véu, tudo se solta: as metades da
 * máscara flutuam ao lado da cabeça de fogo, os chifres do chapéu se erguem, nascem dois braços e ele não toca o chão.
 */
public class VelmorathModel extends HierarchicalModel<VelmorathEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "velmorath"), "main");

    /**
     * Poses do braço direito (o esquerdo é o espelho): braço x y z, antebraço x z, mão x y z. As que tocam o corpo foram
     * calculadas para a palma cair no lugar certo.
     */
    private static final float[] COVER = {-1.86f, -0.123f, 0.497f, -1.70f, 0.030f, 0.254f, -0.200f, 0.327f},
            PRAY = {-0.578f, -0.714f, 0.356f, -1.908f, -0.114f, -0.984f, 0.717f, -0.397f},
            BOW_FRONT = {-0.358f, -0.925f, 0.611f, -1.659f, 0.110f, -0.355f, -1.134f, -0.222f},
            BOW_BACK = {1.243f, -0.221f, -0.498f, -1.719f, -0.042f, 0.159f, 0.464f, -0.847f},
            OPEN = {-1.0f, 0.5f, 1.15f, -0.7f, 0f, -0.5f, 0f, 0.3f},
            RAISED = {-2.7f, 0f, 0.45f, -0.5f, 0f, 0.3f, 0f, 0f},
            SLASHED = {-0.7f, -0.5f, -0.1f, -0.3f, 0f, -0.4f, 0f, 0f},
            JUGGLER = {-0.75f, 0.1f, 0.3f, -1.35f, 0f, 0.2f, 0f, 0f},
            GRIEF = {-0.75f, -0.75f, 0.45f, -1.75f, 0f, -0.3f, 0f, -0.3f},
            STALK = {-0.95f, 0.45f, 0.5f, -0.9f, 0f, 0.7f, 0f, 0f},
            LOOSE = {-0.25f, 0f, 0.45f, -0.5f, 0f, -0.1f, 0f, 0f};

    private final ModelPart root;
    private final Map<String, ModelPart> parts = new HashMap<>();

    public VelmorathModel(ModelPart root)
    {
        this.root = root;
    }

    private ModelPart p(String name)
    {
        return parts.computeIfAbsent(name, n -> VelmorathMesh.get(root, n));
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(VelmorathEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float u = e.unveiled(age), veil = 1 - u, st = e.stageTime(age);
        float descent = e.stage() == DESCENT ? Mth.clamp(st / DESCENT_TICKS, 0, 1) : 1;
        float shake = e.stage() == UNVEILING ? bump(st, 0, 20, 70, 85) : 0, scream = e.stage() == UNVEILING ? bump(st, 66, 74, 98, 115) : 0;
        float dying = e.stage() == DYING ? Mth.clamp(st / DEATH_TICKS, 0, 1) : 0;
        float hunt = e.stage() == HUNT ? st : -1, partial = age - e.tickCount;
        float stride = e.walkAnimation.position(partial), pace = Mth.clamp(e.walkAnimation.speed(partial), 0, 1);
        // Agachado de caçador: no fim da cena da lâmpada e sempre que avança com o véu.
        float prowl = veil * Math.max(bump(hunt, HUNT_LOOK, HUNT_GO, HUNT_TICKS, HUNT_TICKS + 1), e.attack() == NONE ? pace : 0);
        float gaze = e.attackTime(GAZE, age), point = e.attackTime(POINT, age), fan = e.attackTime(FEATHERS, age), step = e.attackTime(STEP, age),
                pillars = e.attackTime(PILLARS, age), rings = e.attackTime(RINGS, age), maw = e.attackTime(MAW, age),
                juggle = e.attackTime(JUGGLE, age), lamp = e.attackTime(LAMP, age), cart = e.attackTime(CARTWHEEL, age), flame = e.attackTime(FLAME, age);
        float dance = bump(e.attackTime(DANCE, age), 0, 10, JUDGE_TO, LENGTH[DANCE]), grief = bump(e.attackTime(FREEZE, age), 0, 12, JUDGE_TO, LENGTH[FREEZE]);
        float slam = Math.max(bump(lamp, LAMP_ONE - 5, LAMP_ONE, LAMP_ONE + 3, LAMP_ONE + 10), bump(lamp, LAMP_TWO - 5, LAMP_TWO, LAMP_TWO + 6, LENGTH[LAMP])),
                windup = Math.max(bump(lamp, 3, 18, LAMP_ONE - 6, LAMP_ONE - 1), bump(lamp, LAMP_ONE + 8, LAMP_ONE + 15, LAMP_TWO - 6, LAMP_TWO - 1));
        float hop = Mth.sin(age * 0.4f), roll = cart < 0 ? -1 : cartwheel(cart);

        ModelPart all = p("all"), hips = p("hips"), torso = p("torso"), head = p("head");
        all.y += Mth.sin(age * 0.05f) * 1.4f * u;

        // ---------- cabeça ----------
        // A boneca não vira a cabeça: ela pula de um ângulo para outro.
        float beat = age / 46f;
        int tick = Mth.floor(beat);
        float jump = Mth.clamp((beat - tick) * 14, 0, 1), tilt = Mth.lerp(jump, angle(tick - 1), angle(tick));
        head.yRot += Mth.clamp(netHeadYaw, -60, 60) * Mth.DEG_TO_RAD;
        head.xRot += Mth.clamp(headPitch, -40, 40) * Mth.DEG_TO_RAD * 0.8f;
        head.zRot += tilt * (veil * 0.8f + 0.25f) + Mth.sin(age * 2.7f) * 0.05f * shake;
        head.yRot += Mth.sin(age * 3.1f) * 0.12f * shake;
        head.xRot += shake * 0.35f - scream * 0.8f;
        // Na caçada: cabeça baixa atrás da lâmpada, até se erguer de um golpe, torta.
        head.xRot += bump(hunt, 0, 12, HUNT_LOOK, HUNT_LOOK + 3) * 0.75f - prowl * 0.55f;
        head.zRot += bump(hunt, HUNT_LOOK, HUNT_LOOK + 3, HUNT_GO + 6, HUNT_GO + 14) * 0.6f;

        // ---------- a máscara e o chapéu ----------
        // Quando ele revela o rosto, a máscara se entreabre e o sol aparece na fresta.
        float peek = veil * bump(gaze, GAZE_OPEN - 3, GAZE_OPEN + 1, GAZE_END, GAZE_END + 8);
        for (int s : new int[] {-1, 1})
        {
            // Na segunda forma as metades se soltam e flutuam ao lado da cabeça de fogo.
            ModelPart mask = p("mask_" + side(s));
            float bob = Mth.sin(age * 0.07f + s), say = s < 0 ? grief : dance, hush = s < 0 ? dance : grief;
            mask.yRot -= s * peek * 0.8f - s * u * 0.25f;
            mask.x += s * u * (9 + scream * 5);
            mask.y += u * (-7 + bob * 1.2f);
            mask.zRot += s * u * (0.2f + bob * 0.06f) + say * 0.12f * hop * (s < 0 ? 0 : 1);
            // A metade que fala cresce para a frente; a outra se encolhe.
            mask.z -= say * 2.5f;
            mask.xScale = mask.yScale = 1 + say * 0.3f - hush * 0.12f;
        }
        // Chifres moles: balançam atrasados, um depois do outro, e se erguem quando o véu cai.
        float shakeHat = 0.05f + pace * 0.12f + dance * 0.25f + Math.max(slam, windup) * 0.2f + (juggle >= 0 ? 0.12f : 0);
        for (int i = 0; i < 4; i++)
        {
            float beatHat = age * (dance > 0 || pace > 0.3f ? 0.4f : 0.08f) + i * 1.3f;
            for (int j = 0; j < 4; j++)
            {
                ModelPart h = p("horn" + i + "_" + j);
                h.zRot = h.zRot * (j == 0 ? 1 - 0.35f * u : 1 - 1.15f * u) + Mth.sin(beatHat - j * 0.7f) * shakeHat;
                h.xRot += Mth.cos(beatHat * 0.8f - j * 0.7f) * shakeHat * 0.5f;
            }
            p("bell" + i).zRot += Mth.sin(beatHat * 1.7f) * (0.2f + shakeHat);
        }
        ModelPart sun = p("sun");
        sun.visible = u + peek > 0;
        sun.xScale = sun.yScale = sun.zScale = Math.max(0.01f, Math.max(u, peek * 0.8f) * (1.35f + Mth.sin(age * 0.2f) * 0.06f + scream * 0.8f));
        sun.zRot += age * 0.03f;
        for (int i = 0; i < 12; i++)
            p("flame" + i).yScale = 0.9f + 0.35f * Mth.sin(age * 0.35f + i * 2.1f);
        // ---------- auréola, runas e isca ----------
        ModelPart halo = p("halo");
        halo.zRot += age * (0.006f + 0.02f * u) + Math.max(0, pillars) * 0.03f;
        halo.visible = u > 0.02f; // só nasce com a cabeça de fogo
        halo.xScale = halo.yScale = Math.max(0.02f, 1.16f * u);
        float cast = bump(rings, 0, 14, 56, 70);
        for (int r = 0; r < 2; r++)
        {
            ModelPart ring = p("runes" + r);
            float size = r == 0 ? 0.8f + 0.2f * u : u;
            ring.visible = size > 0.02f && descent > 0.9f;
            size *= 1 - 0.35f * cast + (rings > 14 && rings < 60 ? 0.25f * Mth.abs(Mth.sin((rings - 20) * Mth.PI / 16)) : 0);
            ring.xScale = ring.zScale = ring.yScale = Math.max(0.02f, size);
            // Inclina, depois gira em torno do próprio eixo.
            ring.yRot += (r == 0 ? 1 : -1) * age * (0.012f + 0.02f * u + 0.1f * cast);
            ring.xRot *= 1 - cast;
            ring.zRot = ring.zRot * (1 - cast) + Mth.sin(age * 0.02f + r) * 0.08f;
        }
        // A isca: pende nas costas e é jogada por cima da cabeça na chegada.
        float flick = e.stage() == DESCENT ? 0 : hunt < 0 || hunt > HUNT_GO ? 1 : hunt < HUNT_THROW ? -0.12f * bump(hunt, 10, HUNT_THROW, HUNT_THROW, HUNT_THROW + 1)
                : hunt < HUNT_CATCH ? -0.12f + 1.32f * (hunt - HUNT_THROW) / (HUNT_CATCH - HUNT_THROW)
                : 1 + 0.2f * (float) Math.exp((HUNT_CATCH - hunt) / 10) * Mth.cos((hunt - HUNT_CATCH) * 0.45f);
        // A pancada: a lâmpada vai para trás e desce em arco até o chão.
        flick -= windup * 0.95f;
        float aside = hunt >= 0 ? Mth.clamp((hunt - HUNT_GO) / 20, 0, 1) : 1 - Math.max(slam, windup);
        for (int i = 0; i < 9; i++)
        {
            ModelPart l = p("lure" + i);
            l.xRot = l.xRot * (0.25f + 0.75f * flick) * (1 - 0.55f * slam) + Mth.sin(age * 0.05f - i * 0.4f) * 0.03f;
            l.zRot += Mth.sin(age * 0.04f - i * 0.5f) * 0.03f;
            if (i == 0)
            {
                l.xRot -= (1 - flick) * 2.1f - slam * 0.75f;
                l.zRot += aside * 0.75f; // na luta fica de lado, para não tapar o rosto
            }
        }

        // ---------- corpo ----------
        torso.xRot += Mth.sin(age * 0.05f) * 0.02f;
        double speed = Math.min(0.5, Math.hypot(e.getX() - e.xo, e.getZ() - e.zo));
        hips.xRot += (float) speed * 0.5f * u;
        torso.xRot += prowl * 0.6f;
        torso.zRot += prowl * Mth.sin(stride * 0.45f) * 0.1f;
        torso.xRot += bump(hunt, 8, HUNT_THROW, HUNT_THROW + 2, HUNT_CATCH) * -0.3f + bump(hunt, HUNT_THROW + 4, HUNT_CATCH, HUNT_CATCH + 6, HUNT_CATCH + 20) * 0.35f;
        torso.xRot += slam * 0.8f - windup * 0.35f + grief * 0.45f - dance * 0.1f;
        torso.zRot += dance * hop * 0.3f + grief * 0.12f;
        head.xRot += grief * 0.3f - slam * 0.5f - (juggle >= 0 ? bump(juggle, 0, 10, 70, LENGTH[JUGGLE]) * 0.3f : 0);
        head.zRot += -dance * hop * 0.55f - grief * 0.5f;
        for (int i = 0; i < 5; i++)
            p("drape" + i).xRot -= Math.max(0, torso.xRot) * 0.8f + Mth.sin(age * 0.06f + i) * 0.03f + (float) speed * 0.3f; // o pano pende a prumo
        for (int i = 0; i < 6; i++)
        {
            p("rag" + i).xRot += Mth.sin(age * 0.06f + i * 0.8f) * 0.08f + u * (0.35f + 0.25f * Mth.sin(age * 0.09f + i)) + scream * 0.7f + (float) speed * 0.8f;
            p("tail" + i).xRot += Mth.sin(age * 0.06f + i * 0.8f - 1f) * 0.16f + u * 0.3f;
            p("rag" + i).zRot -= u * (i - 2.5f) * 0.1f;
            p("rag" + i).xRot += dance * Mth.abs(hop) * 0.4f;
        }

        // ---------- braços ----------
        float[] rest = lerp(PRAY, LOOSE, u);
        pose(-1, rest, 1);
        pose(1, rest, 1);
        for (int s : new int[] {-1, 1})
        {
            p("arm_" + side(s)).zRot += s * -Mth.sin(age * 0.05f) * 0.03f;
            fingers(s, 0.12f + 0.1f * Mth.sin(age * 0.08f), 0.03f, age);
        }
        if (prowl > 0)
            both(STALK, prowl, 0.25f, age);
        // Desce com o rosto coberto; a máscara racha entre os dedos.
        float hide = Math.max(e.stage() == DESCENT ? 1 : hunt >= 0 ? 1 - Mth.clamp(hunt / 14, 0, 1) : 0, bump(st, 4, 18, 58, 66) * (e.stage() == UNVEILING ? 1 : 0));
        hide = Math.max(hide, bump(gaze, 0, 12, GAZE_OPEN - 2, GAZE_OPEN + 2));
        if (hide > 0)
            both(COVER, hide, gaze > 38 ? 0.25f : 0.02f, age);
        float reveal = Math.max(bump(gaze, GAZE_OPEN - 2, GAZE_OPEN + 3, GAZE_END, LENGTH[GAZE]), scream);
        if (reveal > 0)
        {
            both(OPEN, reveal, 0.3f, age);
            torso.xRot += reveal * (gaze >= 0 ? 0.35f : -0.3f);
            head.xRot -= gaze >= 0 ? reveal * 0.3f : 0;
            head.z -= gaze >= 0 ? reveal * 3 : 0;
            head.zRot += gaze >= 0 ? reveal * 0.45f : 0;
        }
        float aim = bump(point, 0, 14, 44, LENGTH[POINT]);
        if (aim > 0)
        {
            // O dedo do meio não: só o indicador fica esticado (o mais perto do polegar).
            float kick = point > POINT_FIRE ? Math.max(0, 1 - (point - POINT_FIRE) / 8) : 0;
            net.minecraft.world.phys.Vec3 way = e.aim().subtract(e.position().add(0, 4.6, 0));
            float down = (float) -Math.atan2(way.y, way.horizontalDistance());
            pose(-1, new float[] {-Mth.HALF_PI + down - kick * 0.35f, 0.05f, 0, 0, 0, 0, 0, 0}, aim);
            pose(1, BOW_BACK, aim);
            for (int k = 0; k < 3; k++)
            {
                p("finger_r" + k).xRot -= aim * 1.5f;
                p("tip_r" + k).xRot -= aim * 1.6f;
            }
            torso.yRot += aim * 0.25f;
            head.yRot -= aim * 0.25f;
            head.zRot -= aim * 0.35f * veil;
        }
        float bow = bump(fan, 0, 12, 18, 24), fling = bump(fan, 19, 25, 42, LENGTH[FEATHERS]);
        if (bow > 0)
        {
            pose(-1, BOW_FRONT, bow);
            pose(1, BOW_BACK, bow);
            hips.xRot += bow * 0.2f;
            torso.xRot += bow * 0.85f;
            head.xRot += bow * 0.5f;
        }
        if (fling > 0)
        {
            both(OPEN, fling, 0.3f, age);
            torso.xRot -= fling * 0.25f;
        }
        if (step >= 0)
        {
            // Some como uma folha virada de lado e reaparece atrás do alvo.
            float gone = bump(step, 5, STEP_GONE, STEP_GONE + 1, STEP_GONE + 7);
            all.xScale = Math.max(0.02f, 1 - gone);
            all.yScale = 1 + gone * 0.5f;
            all.y -= gone * 12;
            float lift = bump(step, 15, 22, STEP_HIT - 3, STEP_HIT + 1), slash = bump(step, STEP_HIT - 3, STEP_HIT + 1, 40, LENGTH[STEP]);
            both(RAISED, lift, 0.3f, age);
            both(SLASHED, slash, 0.15f, age);
            torso.xRot += slash * 0.5f - lift * 0.25f;
            head.zRot += lift * 0.7f;
        }
        float hands = Math.max(bump(pillars, 0, 14, 66, LENGTH[PILLARS]), cast);
        if (hands > 0)
        {
            both(RAISED, hands * (pillars >= 0 ? 1 : 0), 0.25f, age);
            both(OPEN, hands * (rings >= 0 ? 1 : 0), 0.25f, age);
            head.xRot -= hands * 0.35f;
            torso.xRot -= hands * 0.12f;
        }

        if (juggle >= 0)
        {
            // As mãos sobem e descem trocadas; cada arremesso dá um tranco para a frente.
            float w = bump(juggle, 0, 8, 72, LENGTH[JUGGLE]);
            both(JUGGLER, w, 0.15f, age);
            for (int s : new int[] {-1, 1})
                p("fore_" + side(s)).xRot += Mth.sin(age * 0.55f + (s > 0 ? Mth.PI : 0)) * 0.4f * w;
            float since = juggle - JUGGLE_FROM;
            if (since >= 0 && since < JUGGLE_STEP * ORBS)
            {
                float toss = Math.max(0, 1 - since % JUGGLE_STEP / 6);
                p("arm_" + side((int) (since / JUGGLE_STEP) % 2 == 0 ? -1 : 1)).xRot -= toss * 0.9f;
                torso.xRot += toss * 0.2f;
            }
        }
        if (windup > 0)
            both(OPEN, windup, 0.3f, age);
        if (slam > 0)
            both(SLASHED, slam, 0.2f, age);
        if (dance > 0)
        {
            both(OPEN, dance, 0.3f, age);
            for (int s : new int[] {-1, 1})
                p("arm_" + side(s)).zRot += hop * 0.45f * dance;
        }
        if (grief > 0)
        {
            pose(-1, GRIEF, grief);
            pose(1, new float[] {0.1f, 0f, 0.12f, -0.15f, 0f, 0f, 0f, 0f}, grief);
        }
        float burn = bump(flame, 2, FLAME_FROM - 4, FLAME_TO, LENGTH[FLAME]);
        if (burn > 0)
        {
            // Uma mão erguida ao lado da cabeça, a outra estendida varrendo o fogo.
            float way = flameYaw(flame) * Mth.DEG_TO_RAD;
            pose(-1, RAISED, burn);
            pose(1, new float[] {-1.45f, 0f, 0f, -0.05f, 0f, -0.5f, 0f, 0f}, burn);
            torso.yRot += way * 0.5f * burn;
            p("arm_l").yRot += way * 0.5f * burn;
            fingers(1, -0.2f * burn, 0.35f * burn, age);
            head.xRot -= burn * 0.15f;
        }
        if (roll >= 0)
            both(RAISED, 1, 0.35f, age);

        // Os dois braços de santo.
        for (int i = 0; i < 2; i++)
        {
            int s = i % 2 == 0 ? -1 : 1;
            ModelPart a = p("xarm" + i), f = p("xfore" + i), h = p("xhand" + i);
            a.visible = u > 0.02f;
            a.xScale = a.zScale = a.yScale = Math.max(0.02f, u);
            float wave = Mth.sin(age * 0.055f + (s > 0 ? 0.6f : 0));
            a.zRot += s * (-wave * 0.16f - hands * 0.3f + bump(maw, 4, 14, MAW_BITE - 2, MAW_BITE + 4) * 0.5f);
            a.xRot += wave * 0.15f - bump(maw, MAW_BITE - 2, MAW_BITE + 2, 62, 78) * 0.8f;
            f.xRot += -0.2f - wave * 0.25f;
            f.zRot += s * wave * 0.15f;
            h.xRot += Mth.sin(age * 0.08f + i) * 0.25f;
            h.yRot += Mth.sin(age * 0.06f + i * 2) * 0.4f;
        }

        // As bocas dos ombros respiram, e escancaram na mordida.
        float gape = bump(maw, 2, MAW_PULL, MAW_BITE - 2, MAW_BITE + 1), snap = bump(maw, MAW_BITE - 1, MAW_BITE + 1, 60, LENGTH[MAW]);
        float size = 0.9f + 0.12f * u + 0.45f * Math.max(gape, snap) + 0.15f * scream;
        for (int s : new int[] {-1, 1})
        {
            ModelPart up = p("jaw_up_" + side(s)), low = p("jaw_low_" + side(s));
            up.xScale = up.yScale = up.zScale = low.xScale = low.yScale = low.zScale = size;
            float breath = 0.06f + 0.06f * Mth.sin(age * 0.08f + s) + prowl * 0.18f;
            up.xRot += -breath - gape * 0.6f - scream * 0.4f + snap * 0.1f;
            low.xRot += breath + gape * 0.5f + scream * 0.4f - snap * 0.1f;
        }
        torso.xRot += -gape * 0.3f + snap * 0.45f;
        if (gape > 0)
            all.zRot += Mth.sin(age * 1.7f) * 0.015f * gape;

        // Pernas: passos longos e agachados no chão; soltas, com a ponta do pé para baixo, no ar.
        float air = Math.max(u, e.stage() == DESCENT ? 1 - Mth.clamp((descent - 0.85f) / 0.15f, 0, 1) : 0), ground = 1 - air, crouch = Math.max(prowl, Math.max(slam * 0.8f, windup * 0.4f)) * ground;
        hips.y += crouch * 6.5f;
        for (int s : new int[] {-1, 1})
        {
            String n = side(s);
            float phase = stride * 0.45f + (s > 0 ? Mth.PI : 0), swing = Mth.sin(phase) * pace * ground, lift = Math.max(0, Mth.cos(phase)) * pace * ground;
            ModelPart thigh = p("thigh_" + n), shin = p("shin_" + n);
            thigh.xRot = -hips.xRot - swing * 0.65f - lift * 0.35f - crouch * 0.6f + air * (s > 0 ? -0.35f : 0.05f + 0.05f * Mth.sin(age * 0.05f));
            thigh.zRot = -s * (0.03f + crouch * 0.12f);
            shin.xRot = lift * 0.9f + crouch * 1.1f + air * (s > 0 ? 0.75f : 0.15f);
            p("foot_" + n).xRot = -(thigh.xRot + hips.xRot + shin.xRot) * ground + lift * 0.4f + air * 0.9f;
        }
        // Dança: pula de um pé para o outro, chutando o ar.
        all.y -= dance * Mth.abs(hop) * 5;
        for (int s : new int[] {-1, 1})
        {
            float kick = Math.max(0, s * hop) * dance;
            p("thigh_" + side(s)).xRot -= kick * 1.1f;
            p("shin_" + side(s)).xRot += kick * 0.5f;
        }
        if (roll >= 0)
        {
            // Estrela: de lado para quem ele ataca, uma volta inteira em torno do meio do corpo.
            for (int s : new int[] {-1, 1})
            {
                p("thigh_" + side(s)).setRotation(0, 0, -s * 0.75f);
                p("shin_" + side(s)).xRot = 0.1f;
                p("foot_" + side(s)).xRot = 0.8f;
            }
            Quaternionf turn = new Quaternionf().rotationX(roll * Mth.TWO_PI).rotateY(bump(roll, -0.01f, 0.12f, 0.88f, 1.01f) * Mth.HALF_PI);
            Vector3f euler = turn.getEulerAnglesZYX(new Vector3f()), middle = turn.transform(new Vector3f(0, -18, 0));
            all.setRotation(euler.x, euler.y, euler.z);
            all.x -= middle.x;
            all.y -= 18 + middle.y;
            all.z -= middle.z;
        }
        // A lâmpada pende sempre a prumo, com um balanço que vai morrendo depois do arremesso.
        ModelPart lantern = p("lantern");
        float sway = Mth.sin(age * 0.09f) * 0.1f + (hunt > HUNT_CATCH ? 0.9f * (float) Math.exp((HUNT_CATCH - hunt) / 14) * Mth.sin((hunt - HUNT_CATCH) * 0.35f) : 0);
        Quaternionf held = new Quaternionf();
        for (String part : TO_LANTERN)
            if (!part.equals("lantern"))
                held.mul(new Quaternionf().rotationZYX(p(part).zRot, p(part).yRot, p(part).xRot));
        Vector3f plumb = held.invert().rotateZYX(Mth.sin(age * 0.07f) * 0.08f, 0, sway).getEulerAnglesZYX(new Vector3f());
        lantern.setRotation(plumb.x, plumb.y, plumb.z);

        // Morte: se curva para trás, treme e é esticado para a fenda.
        if (dying > 0)
        {
            float d = Mth.clamp(dying * 3, 0, 1), end = Mth.clamp((dying - 0.8f) / 0.2f, 0, 1);
            both(OPEN, d, 0.35f, age);
            torso.xRot -= d * 0.5f;
            head.xRot -= d * 0.7f;
            all.zRot += Mth.sin(age * 2.3f) * 0.03f * dying;
            all.xScale = all.zScale = Math.max(0.01f, 1 - end);
            all.yScale = 1 + end * 1.5f;
            all.y -= end * 40;
        }
    }

    // ---------- ajudas ----------

    private static final String[] TO_LANTERN = {"all", "hips", "torso", "lure0", "lure1", "lure2", "lure3", "lure4", "lure5", "lure6", "lure7", "lure8", "lantern"};

    /** Leva "pose" (na origem do modelo já animado) até o meio da lâmpada. */
    void toLantern(PoseStack pose)
    {
        for (String part : TO_LANTERN)
            p(part).translateAndRotate(pose);
        pose.translate(0, 11 / 16f, 0);
    }

    private static String side(int s)
    {
        return s < 0 ? "r" : "l";
    }

    /** Ângulo sorteado da cabeça da boneca. */
    private static float angle(int n)
    {
        float r = Mth.frac(Mth.sin(n * 12.9898f) * 43758.547f);
        return (r < 0 ? r + 1 : r) * 0.9f - 0.45f;
    }

    /** 0..1..0: sobe de a até b, segura e desce de c até d (0 fora disso, ou com o tempo -1). */
    private static float bump(float t, float a, float b, float c, float d)
    {
        if (t < a || t > d)
            return 0;
        float k = Mth.clamp(Math.min((t - a) / (b - a), (d - t) / (d - c)), 0, 1);
        return k * k * (3 - 2 * k);
    }

    private static float[] lerp(float[] a, float[] b, float t)
    {
        float[] r = new float[a.length];
        for (int i = 0; i < r.length; i++)
            r[i] = Mth.lerp(t, a[i], b[i]);
        return r;
    }

    private void both(float[] pose, float weight, float spread, float age)
    {
        if (weight <= 0)
            return;
        for (int s : new int[] {-1, 1})
        {
            pose(s, pose, weight);
            fingers(s, 0, spread * weight, age);
        }
    }

    /** Leva o braço de um lado (s = -1 direito) até a pose, com esse peso. */
    private void pose(int s, float[] q, float w)
    {
        String n = side(s);
        ModelPart arm = p("arm_" + n), fore = p("fore_" + n), hand = p("hand_" + n);
        arm.xRot = Mth.lerp(w, arm.xRot, q[0]);
        arm.yRot = Mth.lerp(w, arm.yRot, -s * q[1]);
        arm.zRot = Mth.lerp(w, arm.zRot, -s * q[2]);
        fore.xRot = Mth.lerp(w, fore.xRot, q[3]);
        fore.zRot = Mth.lerp(w, fore.zRot, -s * q[4]);
        hand.xRot = Mth.lerp(w, hand.xRot, q[5]);
        hand.yRot = Mth.lerp(w, hand.yRot, -s * q[6]);
        hand.zRot = Mth.lerp(w, hand.zRot, -s * q[7]);
    }

    private void fingers(int s, float curl, float spread, float age)
    {
        String n = side(s);
        for (int k = 0; k < 4; k++)
        {
            ModelPart f = p("finger_" + n + k);
            f.xRot -= curl + Mth.sin(age * 0.13f + k * 0.9f) * 0.05f;
            f.zRot += (1.5f - k) * spread;
            p("tip_" + n + k).xRot -= curl * 1.2f;
        }
    }
}
