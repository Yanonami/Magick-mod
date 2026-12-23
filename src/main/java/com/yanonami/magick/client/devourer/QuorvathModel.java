package com.yanonami.magick.client.devourer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.QuorvathMesh;
import com.yanonami.magick.devourer.QuorvathEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;

/**
 * Animação de Quorvath: respira, bate devagar as asas rasgadas, a cauda ondula, as quatro cabeças de cão olham em volta e mordem o ar. {@link #jawOpen} afasta as cabeças e abre o buraco da goela entre elas. No ombro
 * ({@link #perch}) ele se encolhe: asas fechadas, pernas dobradas e a cauda caída pelas costas do dono.
 */
public class QuorvathModel extends HierarchicalModel<QuorvathEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "quorvath"), "main");
    private static final String[] MOUTH = {"all", "body", "neck", "head", "jaw"};

    private final ModelPart root;
    private final Map<String, ModelPart> parts = new HashMap<>();
    float jawOpen;
    boolean perch;

    public QuorvathModel(ModelPart root)
    {
        this.root = root;
    }

    ModelPart p(String name)
    {
        return parts.computeIfAbsent(name, n -> QuorvathMesh.get(root, n));
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    /** Leva a pose até o fundo da bocarra. */
    void toMouth(PoseStack pose)
    {
        for (String n : MOUTH)
            p(n).translateAndRotate(pose);
        pose.translate(0, 1 / 16f, -6 / 16f);
    }

    @Override
    public void setupAnim(QuorvathEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float breath = Mth.sin(age * 0.09f);
        p("body").y += breath * 0.3f;
        p("neck").xRot += breath * 0.04f;
        float flap = Mth.sin(age * (perch ? 0.08f : 0.14f));
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            p("wing_" + n).zRot += s * (perch ? 0.55f + flap * 0.05f : flap * 0.22f);
            p("wing_" + n).yRot += s * (perch ? 0.5f : 0);
            p("wing2_" + n).zRot += s * (perch ? -0.3f : flap * 0.12f);
        }
        for (int i = 0; i < 8; i++)
        {
            ModelPart t = p("tail" + i);
            t.xRot += Mth.sin(age * 0.07f - i * 0.55f) * 0.07f - (perch ? (i == 0 ? 1.7f : 0.12f) : 0);
            t.yRot += Mth.sin(age * 0.05f - i * 0.6f) * 0.09f;
        }
        for (int i = 0; i < 4; i++)
        {
            p("sidehead" + i).yRot += Mth.sin(age * 0.12f + i * 1.7f) * 0.22f;
            p("sidehead" + i).xRot += Mth.sin(age * 0.09f + i * 2.3f) * 0.1f;
            p("sidejaw" + i).xRot = Math.max(0, Mth.sin(age * 0.21f + i * 2.1f)) * 0.55f + jawOpen * 0.5f;
        }
        if (perch)
        {
            for (String n : new String[] {"fr", "fl"})
            {
                p("leg_" + n).xRot -= 0.5f;
                p("shin_" + n).xRot += 0.9f;
            }
            for (String n : new String[] {"br", "bl"})
            {
                p("leg_" + n).xRot -= 0.9f;
                p("shin_" + n).xRot += 1.4f;
            }
        }
        // A goela abre afastando as quatro cabeças (sempre um pouco entreaberta).
        float open = 0.15f + Math.max(0, Mth.sin(age * 0.05f)) * 0.15f + jawOpen;
        for (int i = 0; i < 4; i++)
        {
            ModelPart h = p("sidehead" + i);
            h.x += (i % 2 == 0 ? -1 : 1) * open * 2.2f;
            h.y += (i < 2 ? -1 : 1) * open * 2.2f;
            h.yRot += (i % 2 == 0 ? -1 : 1) * open * 0.3f;
        }
        p("head").xRot -= jawOpen * 0.35f;
        p("neck").xRot -= jawOpen * 0.2f;
    }
}
