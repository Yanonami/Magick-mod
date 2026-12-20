package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.entity.BloodBindEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

import static com.yanonami.magick.entity.BloodBindEntity.*;

/**
 * Abraço Sanguíneo: três tentáculos sobem do chão em espiral em volta da vítima (crescem enrolando até
 * a altura dela), pulsam enquanto drenam, apertam no rasgo e afundam; gotas de sangue brilhando correm
 * da vítima até quem lançou.
 */
public class BloodBindRenderer extends EntityRenderer<BloodBindEntity>
{
    public BloodBindRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(BloodBindEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(BloodBindEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        LivingEntity victim = e.victim();
        float width = victim != null ? victim.getBbWidth() : 0.6f, height = victim != null ? victim.getBbHeight() : 1.8f;
        Vec3 here = e.getPosition(partialTick);
        Vec3 vpos = victim != null && e.tickCount < RIP ? victim.getPosition(partialTick).subtract(here) : Vec3.ZERO;
        float grow = Mth.clamp(age / WRAP, 0f, 1f), sink = Mth.clamp((age - RIP - 2) / (LIFE - RIP - 2), 0f, 1f);
        float squeeze = age > RIP - 3 && age < RIP + 3 ? 0.75f : 1f;
        float pulse = 1f + 0.08f * Mth.sin(age * 0.9f);
        float reach = grow * (1f - sink);
        if (reach > 0.01f)
        {
            VertexConsumer vc = buffers.getBuffer(BloodTendrils.type());
            for (int k = 0; k < 3; k++)
            {
                // Hélice em volta da vítima.
                List<Vec3> pts = new ArrayList<>();
                int n = 18;
                float r0 = (width * 0.5f + 0.35f) * squeeze;
                for (int i = 0; i <= n; i++)
                {
                    float t = i / (float) n * reach;
                    float a = k * Mth.TWO_PI / 3 + t * Mth.TWO_PI * 1.3f + age * 0.05f;
                    float r = r0 * (1.25f - 0.3f * t) * (i == 0 ? 1.5f : 1f);
                    pts.add(vpos.add(Mth.cos(a) * r, -0.3 + t * (height + 0.3) * 0.95, Mth.sin(a) * r));
                }
                float[] radii = new float[n + 1];
                for (int i = 0; i <= n; i++)
                    radii[i] = Math.max(0.02f, 0.14f * pulse * (1f - i / (float) n * 0.75f));
                SolidShapes.tube(vc, pose.last(), pts, radii, 6, light, k == 1 ? BloodTendrils.DARK_TINT : BloodTendrils.TINT, 0.6f);
            }
        }
        // Gotas de sangue indo até quem lançou.
        LivingEntity owner = e.owner();
        if (owner != null && victim != null && age >= WRAP && age < RIP)
        {
            VertexConsumer fx = buffers.getBuffer(MagickRenderTypes.ENERGY);
            Vec3 from = vpos.add(0, height * 0.6, 0), to = owner.getPosition(partialTick).subtract(here).add(0, 1.1, 0);
            for (int k = 0; k < 8; k++)
            {
                float t = (age * 0.06f + k / 8f) % 1f;
                Vec3 p = from.add(to.subtract(from).scale(t)).add(0, Mth.sin(t * Mth.PI) * 1.2, 0);
                pose.pushPose();
                pose.translate(p.x, p.y, p.z);
                float s = 0.09f + 0.04f * Mth.sin(t * Mth.PI);
                TideSpearRenderer.prism(fx, pose.last().pose(), -s, s, s, s, 6, 0, BloodTendrils.BRIGHT, 0.8f, 0.8f);
                pose.popPose();
            }
        }
        super.render(e, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(BloodBindEntity e)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
