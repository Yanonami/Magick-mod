package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.LightBladeEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Espada e lança de luz 3D. O modelo é feito de "troncos" ao longo do eixo da arma (+Y = ponta):
 * cada um com seção em losango (lâminas, pontas) ou quadrada (cabo, guarda, haste). É desenhado
 * três vezes: corpo dourado sólido, um halo de luz em volta (aditivo) e um miolo branco brilhante.
 */
public class LightBladeRenderer extends EntityRenderer<LightBladeEntity>
{
    private static final boolean DIAMOND = true, SQUARE = false;

    /** Peça: seção (losango ou quadrada), y inicial e final, meia-largura e meia-espessura em cada ponta. */
    private record Part(boolean diamond, float y0, float y1, float w0, float w1, float d0, float d1, boolean blade) {}

    private static final Part[] SWORD = {
            new Part(DIAMOND, -0.80f, -0.74f, 0f, 0.055f, 0f, 0.055f, false),     // pomo
            new Part(DIAMOND, -0.74f, -0.69f, 0.055f, 0.02f, 0.055f, 0.02f, false),
            new Part(SQUARE, -0.69f, -0.45f, 0.03f, 0.03f, 0.03f, 0.03f, false),  // cabo
            new Part(SQUARE, -0.45f, -0.38f, 0.27f, 0.27f, 0.045f, 0.045f, false), // guarda
            new Part(DIAMOND, -0.47f, -0.36f, 0.32f, 0.32f, 0.02f, 0.02f, false), //   pontas da guarda
            new Part(DIAMOND, -0.38f, 0.50f, 0.10f, 0.085f, 0.028f, 0.024f, true), // lâmina
            new Part(DIAMOND, 0.50f, 0.82f, 0.085f, 0f, 0.024f, 0f, true),        // ponta
    };
    private static final Part[] SPEAR = {
            new Part(DIAMOND, -1.08f, -1.0f, 0f, 0.05f, 0f, 0.05f, false),        // ponteira
            new Part(SQUARE, -1.0f, 0.50f, 0.028f, 0.028f, 0.028f, 0.028f, false), // haste
            new Part(SQUARE, 0.42f, 0.56f, 0.05f, 0.05f, 0.05f, 0.05f, false),    // colar
            new Part(DIAMOND, 0.56f, 0.62f, 0.05f, 0.16f, 0.02f, 0.02f, false),   // asas da ponta
            new Part(DIAMOND, 0.56f, 0.80f, 0.03f, 0.12f, 0.03f, 0.03f, true),    // ponta em folha
            new Part(DIAMOND, 0.80f, 1.14f, 0.12f, 0f, 0.03f, 0f, true),
    };

    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.LIGHT.glowColor());
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.LIGHT.coreColor());

    public LightBladeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(LightBladeEntity blade, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        byte state = blade.state();
        float ticks = blade.phaseTicks() + partialTick;
        float alpha = 1f, scale = 1f;
        Quaternionf rotation;
        pose.pushPose();

        if (state != LightBladeEntity.FLYING && state != LightBladeEntity.STUCK && blade.getOwner() instanceof Player owner)
        {
            // Posição a partir do dono, para acompanhar o jogador sem tremer.
            Vec3 at = state == LightBladeEntity.RISING
                    ? LightBladeEntity.risePosition(blade.spot(), owner, blade.slot(), ticks, partialTick)
                    : LightBladeEntity.guardPosition(owner, blade.slot(), partialTick, blade.tickCount + partialTick);
            Vec3 offset = at.subtract(blade.getPosition(partialTick));
            pose.translate(offset.x, offset.y, offset.z);

            float bodyYaw = Mth.lerp(partialTick, owner.yBodyRotO, owner.yBodyRot);
            float tilt = LightBladeEntity.guardTilt(blade.slot());
            if (state == LightBladeEntity.RISING)
                tilt *= Mth.clamp((ticks - LightBladeEntity.EMERGE_TICKS) / (LightBladeEntity.RISE_TICKS - LightBladeEntity.EMERGE_TICKS), 0f, 1f);
            // Em pé, de frente para as costas do mago, um pouco aberta para fora.
            rotation = new Quaternionf().rotateY(-bodyYaw * Mth.DEG_TO_RAD).rotateZ(tilt * Mth.DEG_TO_RAD);
            if (state == LightBladeEntity.AIMING)
            {
                Entity target = blade.target();
                if (target != null)
                {
                    Vec3 dir = target.getBoundingBox().getCenter().subtract(at).normalize();
                    Quaternionf aim = new Quaternionf().rotationTo(new Vector3f(0, 1, 0), dir.toVector3f());
                    rotation.slerp(aim, Mth.clamp(ticks / LightBladeEntity.AIM_TICKS, 0f, 1f));
                }
            }
            if (state == LightBladeEntity.RISING)
                drawGlyph(blade, offset, ticks, partialTick, pose, buffers);
        }
        else
        {
            float y = Mth.lerp(partialTick, blade.yRotO, blade.getYRot()) * Mth.DEG_TO_RAD;
            float p = Mth.lerp(partialTick, blade.xRotO, blade.getXRot()) * Mth.DEG_TO_RAD;
            Vector3f dir = new Vector3f(Mth.sin(y) * Mth.cos(p), Mth.sin(p), Mth.cos(y) * Mth.cos(p));
            rotation = new Quaternionf().rotationTo(new Vector3f(0, 1, 0), dir);
            if (state == LightBladeEntity.STUCK)
            {
                float fade = Mth.clamp((ticks - LightBladeEntity.STUCK_TICKS) / LightBladeEntity.FADE_TICKS, 0f, 1f);
                alpha = 1f - fade;
                scale = 1f - fade * 0.3f;
            }
        }

        pose.mulPose(rotation);
        pose.scale(scale, scale, scale);
        Part[] model = blade.kind() == LightBladeEntity.SPEAR ? SPEAR : SWORD;
        float pulse = 0.85f + 0.15f * Mth.sin((blade.tickCount + partialTick) * 0.25f + blade.slot());
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();

        TextureAtlasSprite gold = BoxDrawer.sprite("block/gold_block");
        VertexConsumer solid = buffers.getBuffer(WaterSphere.renderType());
        for (Part part : model)
            solidPart(solid, m, n, part, gold, alpha);

        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
        for (Part part : model)
        {
            energyPart(energy, m, part, 0.06f, 1.9f, GLOW, 0.22f * alpha * pulse);
            if (part.blade())
                energyPart(energy, m, part, 0.005f, 1.15f, CORE, 0.55f * alpha);
        }
        pose.popPose();
        super.render(blade, yaw, partialTick, pose, buffers, light);
    }

    /** Círculo de luz no chão de onde a arma sai, com um feixe subindo; some quando ela termina de subir. */
    private static void drawGlyph(LightBladeEntity blade, Vec3 offset, float ticks, float partialTick, PoseStack pose, MultiBufferSource buffers)
    {
        float fade = 1f - Mth.clamp((ticks - LightBladeEntity.EMERGE_TICKS) / 12f, 0f, 1f);
        if (fade <= 0f)
            return;
        float grow = Mth.clamp(ticks / 5f, 0f, 1f);
        pose.pushPose();
        Vec3 spot = blade.spot().subtract(blade.getPosition(partialTick)).subtract(offset);
        pose.translate(spot.x, spot.y + 0.03, spot.z);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);

        // Feixe: dois planos em cruz.
        Matrix4f beam = pose.last().pose();
        float h = 2.2f * grow, w = 0.18f;
        for (int k = 0; k < 2; k++)
        {
            float dx = k == 0 ? w : 0, dz = k == 0 ? 0 : w;
            vc.vertex(beam, -dx, 0, -dz).color(GLOW[0], GLOW[1], GLOW[2], 0.4f * fade).endVertex();
            vc.vertex(beam, dx, 0, dz).color(GLOW[0], GLOW[1], GLOW[2], 0.4f * fade).endVertex();
            vc.vertex(beam, dx * 0.3f, h, dz * 0.3f).color(CORE[0], CORE[1], CORE[2], 0f).endVertex();
            vc.vertex(beam, -dx * 0.3f, h, -dz * 0.3f).color(CORE[0], CORE[1], CORE[2], 0f).endVertex();
        }

        pose.mulPose(Axis.XP.rotationDegrees(90));
        pose.mulPose(Axis.ZP.rotationDegrees(ticks * 6f));
        Matrix4f m = pose.last().pose();
        EnergyShapes.ring(vc, m, 0.6f * grow, 0.07f, GLOW, 0.7f * fade);
        EnergyShapes.ring(vc, m, 0.42f * grow, 0.035f, CORE, 0.8f * fade);
        EnergyShapes.disc(vc, m, 0.4f * grow, GLOW, 0.18f * fade);
        // Quatro marcas em cruz no anel, como um selo.
        for (int i = 0; i < 4; i++)
        {
            float a = i * Mth.HALF_PI;
            float cx = Mth.cos(a) * 0.6f * grow, cy = Mth.sin(a) * 0.6f * grow, s = 0.09f;
            vc.vertex(m, cx - s, cy, 0).color(CORE[0], CORE[1], CORE[2], 0.9f * fade).endVertex();
            vc.vertex(m, cx, cy - s, 0).color(CORE[0], CORE[1], CORE[2], 0.9f * fade).endVertex();
            vc.vertex(m, cx + s, cy, 0).color(CORE[0], CORE[1], CORE[2], 0.9f * fade).endVertex();
            vc.vertex(m, cx, cy + s, 0).color(CORE[0], CORE[1], CORE[2], 0.9f * fade).endVertex();
        }
        pose.popPose();
    }

    /** Cantos da seção (no plano XZ) com meia-largura w e meia-espessura d. */
    private static float[][] section(boolean diamond, float w, float d)
    {
        return diamond
                ? new float[][]{{w, 0}, {0, d}, {-w, 0}, {0, -d}}
                : new float[][]{{w, d}, {-w, d}, {-w, -d}, {w, -d}};
    }

    private static void solidPart(VertexConsumer vc, Matrix4f m, Matrix3f n, Part part, TextureAtlasSprite sprite, float alpha)
    {
        float[][] a = section(part.diamond(), part.w0(), part.d0()), b = section(part.diamond(), part.w1(), part.d1());
        // Caixas também precisam de tampa (o losango afina até zero, a caixa não).
        if (!part.diamond())
        {
            cap(vc, m, n, b, part.y1(), sprite, alpha, 1);
            cap(vc, m, n, a, part.y0(), sprite, alpha, -1);
        }
        for (int k = 0; k < 4; k++)
        {
            int j = (k + 1) % 4;
            float nx = (a[k][0] + a[j][0]) / 2, nz = (a[k][1] + a[j][1]) / 2;
            float len = Mth.sqrt(nx * nx + nz * nz);
            if (len > 1e-5f)
            {
                nx /= len;
                nz /= len;
            }
            float u0 = Mth.lerp(k / 4f, sprite.getU0(), sprite.getU1()), u1 = Mth.lerp((k + 1) / 4f, sprite.getU0(), sprite.getU1());
            solid(vc, m, n, a[k][0], part.y0(), a[k][1], u0, sprite.getV1(), nx, nz, alpha);
            solid(vc, m, n, a[j][0], part.y0(), a[j][1], u1, sprite.getV1(), nx, nz, alpha);
            solid(vc, m, n, b[j][0], part.y1(), b[j][1], u1, sprite.getV0(), nx, nz, alpha);
            solid(vc, m, n, b[k][0], part.y1(), b[k][1], u0, sprite.getV0(), nx, nz, alpha);
        }
    }

    private static void cap(VertexConsumer vc, Matrix4f m, Matrix3f n, float[][] s, float y, TextureAtlasSprite sprite, float alpha, int ny)
    {
        float u = (sprite.getU0() + sprite.getU1()) / 2, v = (sprite.getV0() + sprite.getV1()) / 2;
        for (float[] c : s)
            vc.vertex(m, c[0], y, c[1]).color(1f, 0.93f, 0.7f, alpha).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                    .uv2(LightTexture.FULL_BRIGHT).normal(n, 0, ny, 0).endVertex();
    }

    private static void solid(VertexConsumer vc, Matrix4f m, Matrix3f n, float x, float y, float z, float u, float v,
                              float nx, float nz, float alpha)
    {
        vc.vertex(m, x, y, z).color(1f, 0.93f, 0.7f, alpha).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(LightTexture.FULL_BRIGHT).normal(n, nx, 0, nz).endVertex();
    }

    /** A peça em luz (aditiva), engordada: "grow" soma à largura, "scale" multiplica. */
    private static void energyPart(VertexConsumer vc, Matrix4f m, Part part, float grow, float scale, float[] c, float alpha)
    {
        float[][] a = section(part.diamond(), part.w0() * scale + grow, part.d0() * scale + grow);
        float[][] b = section(part.diamond(), part.w1() * scale + grow, part.d1() * scale + grow);
        float y0 = part.y0() - grow, y1 = part.y1() + grow;
        for (int k = 0; k < 4; k++)
        {
            int j = (k + 1) % 4;
            vc.vertex(m, a[k][0], y0, a[k][1]).color(c[0], c[1], c[2], alpha).endVertex();
            vc.vertex(m, a[j][0], y0, a[j][1]).color(c[0], c[1], c[2], alpha).endVertex();
            vc.vertex(m, b[j][0], y1, b[j][1]).color(c[0], c[1], c[2], alpha).endVertex();
            vc.vertex(m, b[k][0], y1, b[k][1]).color(c[0], c[1], c[2], alpha).endVertex();
        }
    }

    @Override
    public ResourceLocation getTextureLocation(LightBladeEntity entity)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
