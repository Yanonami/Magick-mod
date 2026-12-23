package com.yanonami.magick.client.theater;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.PompomMesh;
import com.yanonami.magick.theater.PompomEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;

import static com.yanonami.magick.theater.PompomEntity.*;

/**
 * Animação da Pompom. Fofa: respira, balança as orelhas, quica e se encolhe antes de saltar; rolando vira uma bola.
 * Na virada treme cada vez mais até a tampa da cabeça se abrir para trás e o queixo cair: a boca ocupa a barriga
 * inteira, a língua fica para fora e os olhos de botão dão lugar aos vermelhos. A língua do TONGUE vai até
 * {@link #tongueReach} (o renderizador calcula, em unidades do modelo).
 */
public class PompomModel extends HierarchicalModel<PompomEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "pompom"), "main");
    /** Caminho de cada gancho onde o fio prende (topo, patas e rabo). */
    static final String[][] HOOKS = {{"all", "body", "arm_r", "hook_r"}, {"all", "body", "arm_l", "hook_l"},
            {"all", "body", "top", "s0", "hook_top"}, {"all", "body", "tail"}};

    private final ModelPart root;
    private final Map<String, ModelPart> parts = new HashMap<>();
    /** Alcance e inclinação da língua no TONGUE (0 = parada). */
    float tongueReach, tonguePitch;

    public PompomModel(ModelPart root)
    {
        this.root = root;
    }

    ModelPart p(String name)
    {
        return parts.computeIfAbsent(name, n -> PompomMesh.get(root, n));
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    /** Leva a pose até o gancho "i" (ver {@link #HOOKS}). */
    void toHook(PoseStack pose, int i)
    {
        for (String n : HOOKS[i])
            p(n).translateAndRotate(pose);
    }

    @Override
    public void setupAnim(PompomEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        ModelPart body = p("body"), top = p("top"), jaw = p("jaw");
        float st = e.stageTime(age), breath = Mth.sin(age * 0.15f);
        boolean air = !e.onGround() && e.stage() != DESCEND;
        boolean mad = e.bizarre();

        // Respira e balança as orelhas.
        body.y += breath * 0.6f;
        body.yScale = 1 + breath * 0.025f;
        body.xScale = body.zScale = 1 - breath * 0.015f;
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            p("ear_" + n).zRot += Mth.sin(age * 0.11f + s) * 0.08f;
            p("ear2_" + n).xRot += Mth.sin(age * 0.13f + s * 2) * 0.12f + (mad ? 0.5f : 0);
            p("arm_" + n).zRot += s * Mth.sin(age * 0.2f) * 0.1f;
            if (air)
            {
                p("arm_" + n).zRot += s * -0.9f;
                p("leg_" + n).xRot = -0.5f;
                p("ear_" + n).xRot += 0.45f;
            }
        }

        float open = 0;
        switch (e.stage())
        {
            case DESCEND -> {
                // Saltando da cartola: encolhida, dando cambalhotas, e abre os braços no fim ("ta-da!").
                float k = Mth.clamp(st / DESCEND_TICKS, 0, 1), tada = Mth.clamp((k - 0.8f) / 0.2f, 0, 1);
                body.xRot = -Mth.TWO_PI * 2 * Math.min(1, k / 0.8f);
                for (int s : new int[] {-1, 1})
                {
                    String n = s < 0 ? "r" : "l";
                    p("arm_" + n).zRot += s * Mth.lerp(tada, 0.4f, -1.8f);
                    p("leg_" + n).xRot = Mth.lerp(tada, -1.0f, 0);
                    p("ear_" + n).xRot += 0.9f * (1 - tada);
                }
            }
            case TURN -> {
                // Treme cada vez mais forte; a cabeça se rasga em TURN_RIP.
                float k = Mth.clamp(st / TURN_RIP, 0, 1);
                body.zRot = Mth.sin(age * 2.3f) * 0.18f * k;
                body.xRot = Mth.cos(age * 1.7f) * 0.1f * k;
                for (int s : new int[] {-1, 1})
                    p("arm_" + (s < 0 ? "r" : "l")).zRot += s * -(0.6f + Mth.sin(age * 1.9f + s) * 0.7f) * k;
                open = Mth.clamp((st - TURN_RIP + 6) / 12f, 0, 1);
                open = open * open * (3 - 2 * open);
            }
            case BIZARRE -> open = 0.45f + Mth.sin(age * 0.12f) * 0.08f;
            default -> {}
        }

        float slam = e.attackTime(SLAM, age);
        if (slam >= 0)
        {
            if (slam < SLAM_LEAP)
            {
                float c = Mth.sin(slam / SLAM_LEAP * Mth.HALF_PI);
                body.yScale *= 1 - 0.18f * c;
                body.xScale *= 1 + 0.1f * c;
                body.zScale *= 1 + 0.1f * c;
                body.y += 3 * c;
            }
            else if (air)
                body.yScale *= 1.12f;
            if (mad)
                open = 0.8f;
        }
        float roll = e.attackTime(ROLL, age);
        if (roll >= ROLL_FROM && roll <= ROLL_TO + 4)
        {
            body.xRot = -(roll - ROLL_FROM) * (mad ? 0.75f : 0.55f);
            body.y -= 2;
            for (int s : new int[] {-1, 1})
            {
                String n = s < 0 ? "r" : "l";
                p("ear_" + n).xRot += 1.3f;
                p("arm_" + n).zRot += s * 0.6f;
            }
            open = 0;
        }
        float bite = e.attackTime(BITE, age);
        if (bite >= 0)
        {
            // Escancara, avança e fecha de uma vez.
            open = bite < BITE_LUNGE ? 0.45f + 0.55f * bite / BITE_LUNGE : bite < BITE_LUNGE + 6 ? 1 : Math.max(0.05f, 1 - (bite - BITE_LUNGE - 6) / 3f);
            if (bite >= BITE_LUNGE + 9)
                open = 0.45f * Mth.clamp((bite - BITE_LUNGE - 9) / 10f, 0, 1);
            body.xRot = bite < BITE_LUNGE ? -0.15f * bite / BITE_LUNGE : 0.2f;
        }
        float tongue = e.attackTime(TONGUE, age);
        if (tongue >= 0)
            open = tongue < TONGUE_CHOMP ? 1 : Math.max(0.3f, 1 - (tongue - TONGUE_CHOMP) / 4f);
        float bounce = e.attackTime(BOUNCE, age);
        if (bounce >= 0)
        {
            // Agacha antes de cada pulo e se estica no ar, rindo.
            for (int at : BOUNCES)
            {
                float c = TessalothModel.bump(bounce, at - 4, at - 1, at, at + 3);
                body.yScale *= 1 - 0.2f * c;
                body.xScale *= 1 + 0.12f * c;
                body.zScale *= 1 + 0.12f * c;
            }
            if (air)
            {
                body.yScale *= 1.1f;
                body.yRot = bounce * 0.25f;
            }
        }
        float spit = e.attackTime(SPIT, age);
        if (spit >= 0)
        {
            // Incha e cospe em três golfadas.
            float puff = 0;
            for (int at : SPITS)
                puff = Math.max(puff, TessalothModel.bump(spit, at - 6, at - 1, at, at + 3));
            body.xScale *= 1 + 0.1f * puff;
            body.zScale *= 1 + 0.1f * puff;
            open = Math.max(open, 0.5f + 0.5f * puff);
            body.xRot = -0.25f * puff;
        }
        float frenzy = e.attackTime(FRENZY, age);
        if (frenzy >= 0)
        {
            // Três mordidas seguidas, a cabeça sacudindo.
            float o = 0;
            for (int at : SNAPS)
                o = Math.max(o, TessalothModel.bump(frenzy, at - 6, at, at + 4, at + 7));
            open = 0.15f + 0.85f * o;
            body.xRot = 0.2f * o;
            body.zRot = Mth.sin(age * 1.7f) * 0.12f;
        }
        if (e.deathTime > 0)
        {
            float d = Mth.clamp((e.deathTime + age % 1) / 20f, 0, 1);
            body.zRot = d * 1.35f;
            body.y += d * 4;
            open = mad ? 0.3f : 0;
        }

        top.xRot = -0.85f * open;
        jaw.xRot = 0.32f * open;
        body.y -= 3 * open;

        p("eye_r").visible = p("eye_l").visible = !mad;
        p("mad_r").visible = p("mad_l").visible = mad;
        if (mad)
        {
            float twitch = Mth.sin(age * 0.9f) > 0.92f ? 0.25f : 0;
            p("mad_r").zRot += twitch;
            p("mad_l").zRot -= twitch;
        }

        // A língua: escondida na fofa; para fora e mole na bizarra; reta e esticada no TONGUE.
        boolean show = open > 0.15f;
        for (int i = 0; i < 6; i++)
            p("tongue" + i).visible = show;
        if (show)
        {
            if (tongueReach > 0)
            {
                ModelPart t0 = p("tongue0");
                t0.xRot = tonguePitch - jaw.xRot;
                t0.zScale = Math.max(1, tongueReach / (6 * 7.6f + 8));
                for (int i = 1; i < 6; i++)
                    p("tongue" + i).xRot = Mth.sin(age * 1.5f + i) * 0.03f;
            }
            else
                for (int i = 0; i < 6; i++)
                    p("tongue" + i).xRot = (i == 0 ? 0.05f : 0.22f) + Mth.sin(age * 0.18f - i * 0.7f) * 0.12f;
        }
    }
}
