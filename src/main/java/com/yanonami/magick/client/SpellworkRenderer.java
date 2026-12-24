package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.SpellworkEntity;
import com.yanonami.magick.entity.SpellworkEntity.Kind;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

/** Desenha a quarta leva de magias ({@link SpellworkEntity}) com blocos em escala e energia, nos tempos da entidade. */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SpellworkRenderer extends EntityRenderer<SpellworkEntity>
{
    private static final int BRIGHT = 0xF000F0;

    private static final ResourceLocation DRYAD = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/carnivorous_dryad.png");
    /** O corpo do sino (o bloco só desenha a armação) e a cabeça de planta carnívora da Dríade Carnívora. */
    private final net.minecraft.client.model.geom.ModelPart bell, trapNeck, trapUpper, trapLower;

    public SpellworkRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        bell = context.bakeLayer(net.minecraft.client.model.geom.ModelLayers.BELL).getChild("bell_body");
        var dryad = context.bakeLayer(CarnivorousDryadModel.LAYER);
        trapNeck = com.yanonami.magick.client.mesh.CarnivorousDryadMesh.get(dryad, "neck");
        trapUpper = com.yanonami.magick.client.mesh.CarnivorousDryadMesh.get(dryad, "trap_upper");
        trapLower = com.yanonami.magick.client.mesh.CarnivorousDryadMesh.get(dryad, "trap_lower");
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerEntityRenderer(ModEntities.SPELLWORK.get(), SpellworkRenderer::new);
    }

    @Override
    public boolean shouldRender(SpellworkEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(SpellworkEntity e)
    {
        return new ResourceLocation("minecraft", "textures/misc/white.png");
    }

    @Override
    public void render(SpellworkEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float t = e.tickCount + partial;
        Kind kind = e.kind();
        float[] glow = EnergyShapes.rgb(kind.element.glowColor()), core = EnergyShapes.rgb(kind.element.coreColor());
        float fade = Mth.clamp((kind.life - t) / 8f, 0f, 1f);
        Vec3 aim = e.aim();
        pose.pushPose();
        switch (kind)
        {
            case ANVIL -> {
                float k = Mth.clamp(t / SpellworkEntity.ANVIL_FALL, 0f, 1f);
                if (k < 1)
                    flat(pose, buffers, Vec3.ZERO, 1.5f + 2 * (1 - k), 0.25f, glow, 0.4f + 0.5f * k);
                else
                {
                    flat(pose, buffers, Vec3.ZERO, SpellworkEntity.POOL, SpellworkEntity.POOL, EnergyShapes.rgb(0xFF6A10), 0.45f * fade);
                    flat(pose, buffers, Vec3.ZERO, SpellworkEntity.POOL, 0.3f, core, 0.8f * fade);
                }
                float y = 20 * (1 - k * k);
                block(pose, buffers, Blocks.ANVIL.defaultBlockState(), new Vec3(0, y, 0), 2.4f, (float) Math.toDegrees(Math.atan2(aim.x, aim.z)), 0);
                if (k < 1)
                    beam(buffers, pose, new Vec3(0, y + 1, 0), new Vec3(0, y + 6, 0), 1.6f, EnergyShapes.rgb(0xFF7418), 0.6f);
            }
            case GEYSERS -> {
                for (int i = 0; i < SpellworkEntity.GEYSER_COUNT; i++)
                {
                    Vec3 g = SpellworkEntity.geyser(aim, i);
                    float a = t - SpellworkEntity.geyserAt(i);
                    if (a < -6)
                        continue;
                    if (a < 0)
                        flat(pose, buffers, g, 0.6f + 0.15f * (6 + a), 0.2f, glow, 0.7f);
                    else if (a < 18)
                    {
                        float h = a < 4 ? a * 1.4f : 5.6f * (1 - (a - 4) / 14f);
                        beam(buffers, pose, g, g.add(0, h, 0), 1.4f, glow, 0.6f);
                        beam(buffers, pose, g, g.add(0, h * 0.9, 0), 0.6f, core, 0.9f);
                        flat(pose, buffers, g, 1.2f + a * 0.08f, 0.3f, core, 0.8f * (1 - a / 18));
                    }
                }
            }
            case PENDULUM -> {
                Vec3 b = SpellworkEntity.bob(aim, t);
                beam(buffers, pose, Vec3.ZERO, b, 0.2f, EnergyShapes.rgb(0x6A6058), 0.95f);
                block(pose, buffers, Blocks.CHAIN.defaultBlockState(), new Vec3(0, -0.5, 0), 1f, 0, 0);
                float roll = (float) Math.toDegrees(SpellworkEntity.swing(t));
                block(pose, buffers, Blocks.POLISHED_GRANITE.defaultBlockState(), b.add(0, -1.4, 0), 2.8f, (float) Math.toDegrees(Math.atan2(aim.x, aim.z)), roll);
                block(pose, buffers, Blocks.GRANITE.defaultBlockState(), b.add(0, -0.6, 0), 1.4f, (float) Math.toDegrees(Math.atan2(aim.x, aim.z)) + 45, roll);
            }
            case COILS -> {
                float c = SpellworkEntity.CAGE;
                Vec3[] corners = {new Vec3(c, 0, c), new Vec3(-c, 0, c), new Vec3(-c, 0, -c), new Vec3(c, 0, -c)};
                float rise = Mth.clamp(t / 8f, 0f, 1f) * fade;
                for (int i = 0; i < 4; i++)
                {
                    Vec3 p = corners[i];
                    block(pose, buffers, Blocks.LIGHTNING_ROD.defaultBlockState(), p.add(0, 1.5 * rise - 1.5, 0), 1.6f, 0, 0);
                    block(pose, buffers, Blocks.COPPER_BLOCK.defaultBlockState(), p.add(0, -0.4, 0), 0.9f, 45, 0);
                    Vec3 q = corners[(i + 1) % 4];
                    for (int h = 0; h < 3; h++)
                        Bolts.bolt(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), p.add(0, 0.5 + h, 0), q.add(0, 0.5 + h, 0),
                                e.getId() * 13L + i * 5 + h * 31 + (long) (t / 2), 0.05f, glow, rise, 2);
                }
            }
            case AVALANCHE -> {
                float s = SpellworkEntity.snow(t);
                pose.pushPose();
                pose.translate(0, s / 2, 0);
                Vec3 side = new Vec3(-aim.z, 0, aim.x);
                pose.mulPose(Axis.of(side.toVector3f()).rotation(t * 0.45f / Math.max(0.5f, s / 2)));
                block(pose, buffers, Blocks.SNOW_BLOCK.defaultBlockState(), new Vec3(0, -s / 2, 0), s, 0, 0);
                block(pose, buffers, Blocks.PACKED_ICE.defaultBlockState(), new Vec3(0, -s * 0.36, 0), s * 0.72f, 45, 45);
                pose.popPose();
            }
            case MOON -> {
                pose.pushPose();
                pose.translate(0, 0.2, 0);
                pose.mulPose(Axis.YP.rotationDegrees(t * 12));
                pose.mulPose(Axis.XP.rotationDegrees(t * 7));
                block(pose, buffers, Blocks.CRYING_OBSIDIAN.defaultBlockState(), new Vec3(0, -0.8, 0), 1.6f, 0, 0);
                block(pose, buffers, Blocks.OBSIDIAN.defaultBlockState(), new Vec3(0, -0.55, 0), 1.1f, 45, 45);
                pose.popPose();
                pose.pushPose();
                pose.translate(0, 0.2, 0);
                pose.mulPose(Minecraft.getInstance().getEntityRenderDispatcher().cameraOrientation());
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 1.5f, 0.2f, glow, 0.7f * fade);
                pose.popPose();
            }
            case BELL -> {
                float k = Mth.clamp(t / SpellworkEntity.BELL_DROP, 0f, 1f);
                float swing = 0;
                for (int toll : SpellworkEntity.TOLLS)
                {
                    float a = t - toll;
                    if (a >= 0 && a < 20)
                    {
                        swing = Mth.sin(a * 0.6f) * 18 * (1 - a / 20);
                        flat(pose, buffers, Vec3.ZERO, 1 + a / 20 * SpellworkEntity.BELL_R, 0.5f, glow, 0.9f * (1 - a / 20));
                        flat(pose, buffers, Vec3.ZERO, 0.5f + a / 20 * SpellworkEntity.BELL_R * 0.8f, 0.25f, core, 0.7f * (1 - a / 20));
                    }
                }
                // A armação do bloco e o corpo do sino no mesmo espaço; o sino balança no próprio eixo, como no jogo.
                float s = 3.4f * fade;
                Vec3 at = new Vec3(0, 16 * (1 - k * k), 0);
                block(pose, buffers, Blocks.BELL.defaultBlockState(), at, s, 0, 0);
                pose.pushPose();
                pose.translate(at.x, at.y, at.z);
                pose.scale(s, s, s);
                pose.translate(-0.5, 0, -0.5);
                bell.zRot = swing * Mth.DEG_TO_RAD;
                bell.render(pose, net.minecraft.client.renderer.blockentity.BellRenderer.BELL_RESOURCE_LOCATION.buffer(buffers, net.minecraft.client.renderer.RenderType::entitySolid), BRIGHT, OverlayTexture.NO_OVERLAY);
                pose.popPose();
            }
            case FLYTRAPS -> {
                float grow = Mth.clamp(t / 10f, 0f, 1f) * fade;
                for (int i = 0; i < SpellworkEntity.TRAP_COUNT; i++)
                {
                    Vec3 f = SpellworkEntity.trap(e.getId(), i);
                    float b = SpellworkEntity.bite(i, t);
                    block(pose, buffers, Blocks.MOSS_BLOCK.defaultBlockState(), f.add(0, -0.2, 0), 0.9f * grow, i * 40, 0);
                    beam(buffers, pose, f, f.add(0, 1.3 * grow, 0), 0.2f, EnergyShapes.rgb(0x3A8A30), 0.95f);
                    // A cabeça da Dríade Carnívora: a boca abre e fecha de golpe na mordida.
                    trapNeck.setPos(0, 0, 0);
                    trapNeck.setRotation(0.25f * b, 0, 0);
                    trapUpper.xRot = -0.75f * (1 - b);
                    trapLower.xRot = 0.5f * (1 - b);
                    pose.pushPose();
                    pose.translate(f.x, f.y + 1.3 * grow, f.z);
                    pose.mulPose(Axis.YP.rotationDegrees(i * 72f + Mth.sin(t * 0.08f + i) * 25));
                    pose.scale(-2.2f * grow, -2.2f * grow, 2.2f * grow);
                    trapNeck.render(pose, buffers.getBuffer(net.minecraft.client.renderer.RenderType.entityCutoutNoCull(DRYAD)), BRIGHT, OverlayTexture.NO_OVERLAY);
                    pose.popPose();
                }
            }
            case PRISM -> {
                pose.pushPose();
                pose.mulPose(Axis.YP.rotationDegrees(t * 6));
                block(pose, buffers, Blocks.AMETHYST_CLUSTER.defaultBlockState(), new Vec3(0, -0.4, 0), 0.9f, 0, 0);
                block(pose, buffers, Blocks.GLASS.defaultBlockState(), new Vec3(0, -0.3, 0), 0.6f, 45, 45);
                pose.popPose();
                float on = Mth.clamp(t / 5f, 0f, 1f) * fade;
                float[][] colors = {EnergyShapes.rgb(0xFF6A6A), EnergyShapes.rgb(0xFFF07A), EnergyShapes.rgb(0x7AC8FF)};
                for (int j = 0; j < 3; j++)
                {
                    Vec3 d = SpellworkEntity.ray(aim, j, t).scale(SpellworkEntity.RAY);
                    beam(buffers, pose, Vec3.ZERO, d, 0.7f, colors[j], 0.45f * on);
                    beam(buffers, pose, Vec3.ZERO, d, 0.18f, core, 0.95f * on);
                }
            }
            case DISC -> {
                pose.pushPose();
                Vec3 side = new Vec3(-aim.z, 0, aim.x);
                pose.mulPose(Axis.YP.rotation((float) Math.atan2(aim.x, aim.z)));
                pose.mulPose(Axis.XP.rotationDegrees(90 + (float) Math.toDegrees(Math.asin(Mth.clamp(aim.y, -1, 1)))));
                pose.mulPose(Axis.ZP.rotationDegrees(t * 40));
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 1.1f, 0.35f, glow, 0.8f);
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 0.7f, 0.2f, core, 1f);
                for (int q = 0; q < 3; q++)
                {
                    pose.mulPose(Axis.ZP.rotationDegrees(120));
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(),
                            List.of(new Vec3(0.3, 0, 0), new Vec3(1.2, 0.5, 0), new Vec3(1.5, 1.2, 0)), 0.25f, core, 0.9f);
                }
                pose.popPose();
            }
        }
        pose.popPose();
    }

    /** Um bloco com a base em "at", escalado, girado em y (yaw) e depois inclinado (roll). */
    private static void block(PoseStack pose, MultiBufferSource buffers, BlockState state, Vec3 at, float scale, float yaw, float roll)
    {
        if (scale <= 0.01f)
            return;
        pose.pushPose();
        pose.translate(at.x, at.y, at.z);
        pose.mulPose(Axis.YP.rotationDegrees(yaw));
        pose.mulPose(Axis.ZP.rotationDegrees(roll));
        pose.scale(scale, scale, scale);
        pose.translate(-0.5, 0, -0.5);
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(state, pose, buffers, BRIGHT, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    /** Anel ou disco deitado no chão. */
    private static void flat(PoseStack pose, MultiBufferSource buffers, Vec3 at, float r, float w, float[] c, float a)
    {
        pose.pushPose();
        pose.translate(at.x, at.y + 0.05, at.z);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        if (w >= r)
            EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), r, c, a);
        else
            EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), r, w, c, a);
        pose.popPose();
    }

    private static void beam(MultiBufferSource buffers, PoseStack pose, Vec3 a, Vec3 b, float w, float[] c, float alpha)
    {
        Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(a, b), w, c, alpha);
    }
}
