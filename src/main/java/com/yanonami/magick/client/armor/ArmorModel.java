package com.yanonami.magick.client.armor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

/**
 * Modelo de armadura 3D (gerado por tools/Armors.java). As partes com nomes conhecidos ganham
 * animação: capa ("cape", "cape2") e saias ("tasset_*") balançam com o passo, asas ("wing_left",
 * "wing_right") batem devagar, penachos ("plume") ondulam, chamas ("flame0".."flame9") tremulam
 * e tentáculos ("tendril0".."tendril23", quatro gomos de seis) serpenteiam e avançam quando a criatura golpeia.
 */
public class ArmorModel extends HumanoidModel<LivingEntity>
{
    private final List<ModelPart> capes = new ArrayList<>(), flames = new ArrayList<>(), plumes = new ArrayList<>(), tendrils = new ArrayList<>();
    private final ModelPart wingLeft, wingRight, tassetFront, tassetBack;

    public ArmorModel(ModelPart root, BiFunction<ModelPart, String, ModelPart> get)
    {
        super(root);
        for (String n : new String[] {"cape", "cape2", "cape3"})
            add(capes, root, get, n);
        for (int i = 0; i < 10; i++)
            add(flames, root, get, "flame" + i);
        for (String n : new String[] {"plume", "plume2"})
            add(plumes, root, get, n);
        for (int i = 0; i < 24; i++)
            add(tendrils, root, get, "tendril" + i);
        wingLeft = find(root, get, "wing_left");
        wingRight = find(root, get, "wing_right");
        tassetFront = find(root, get, "tasset_front");
        tassetBack = find(root, get, "tasset_back");
    }

    private static void add(List<ModelPart> list, ModelPart root, BiFunction<ModelPart, String, ModelPart> get, String name)
    {
        ModelPart p = find(root, get, name);
        if (p != null)
            list.add(p);
    }

    private static ModelPart find(ModelPart root, BiFunction<ModelPart, String, ModelPart> get, String name)
    {
        try
        {
            return get.apply(root, name);
        }
        catch (IllegalArgumentException | java.util.NoSuchElementException e)
        {
            return null;
        }
    }

    /** Põe as partes animadas na pose deste instante (as partes do corpo vêm do jogador). */
    public void animate(LivingEntity entity)
    {
        float pt = Minecraft.getInstance().getFrameTime();
        float t = entity.tickCount + pt;
        float speed = Math.min(1f, entity.walkAnimation.speed(pt));
        float swing = entity.walkAnimation.position(pt);
        double fall = Math.max(0, -entity.getDeltaMovement().y);
        int i = 0;
        for (ModelPart cape : capes)
        {
            cape.resetPose();
            float lift = (float) Math.min(0.6, fall * 0.8);
            cape.xRot += (i == 0 ? 0.05f + speed * 0.7f + lift : speed * 0.25f) + Mth.sin(t * 0.08f + i) * 0.04f;
            cape.zRot += Mth.sin(t * 0.05f + i * 1.3f) * 0.03f;
            i++;
        }
        float flap = Mth.sin(t * 0.11f);
        if (wingLeft != null)
        {
            wingLeft.resetPose();
            wingLeft.yRot += -0.12f - flap * 0.14f;
            wingLeft.zRot += -flap * 0.05f;
        }
        if (wingRight != null)
        {
            wingRight.resetPose();
            wingRight.yRot += 0.12f + flap * 0.14f;
            wingRight.zRot += flap * 0.05f;
        }
        float legs = Mth.cos(swing * 0.6662f) * 1.4f * speed;
        if (tassetFront != null)
        {
            tassetFront.resetPose();
            tassetFront.xRot += -Math.abs(legs) * 0.45f;
        }
        if (tassetBack != null)
        {
            tassetBack.resetPose();
            tassetBack.xRot += Math.abs(legs) * 0.45f;
        }
        i = 0;
        for (ModelPart flame : flames)
        {
            flame.resetPose();
            float k = 1f + Mth.sin(t * 0.55f + i * 1.7f) * 0.18f;
            flame.yScale = k;
            flame.xScale = flame.zScale = 2f - k;
            i++;
        }
        i = 0;
        for (ModelPart plume : plumes)
        {
            plume.resetPose();
            plume.xRot += Mth.sin(t * 0.1f + i) * 0.06f + speed * 0.3f;
            i++;
        }
        i = 0;
        float lunge = Mth.sin(entity.getAttackAnim(pt) * Mth.PI);
        for (ModelPart tendril : tendrils)
        {
            tendril.resetPose();
            float phase = t * 0.09f + i % 6 * 1.1f - i / 6 * 0.8f;
            tendril.xRot += Mth.cos(phase) * 0.12f + lunge * 0.4f;
            tendril.zRot += Mth.sin(phase) * 0.14f;
            i++;
        }
    }
}
