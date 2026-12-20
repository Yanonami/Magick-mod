package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.SeismicRiftEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.model.data.ModelData;

import java.util.List;

/**
 * Fenda Sísmica: o chão racha por onde ela passa. Uma fenda escura em zigue-zague (com galhos menores
 * saindo dos lados) se abre e alarga, e dos dois lados placas do próprio chão (o bloco que está ali:
 * grama, pedra, areia...) se erguem tortas; tudo volta a assentar e some no fim.
 */
public class SeismicRiftRenderer extends EntityRenderer<SeismicRiftEntity>
{
    static final ResourceLocation STONE = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/stone.png"),
            TUFF = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/tuff.png"),
            DEEPSLATE = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/cobbled_deepslate.png");
    private static final ResourceLocation CRACK = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/black_concrete.png");
    private static final float[] DARK = {0.35f, 0.33f, 0.32f};

    public SeismicRiftRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(SeismicRiftEntity rift, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    /** Número "aleatório" fixo (0..1) para o ponto i e a semente s. */
    private static float hash(int i, int s)
    {
        float h = Mth.sin(i * 12.9898f + s * 78.233f) * 43758.547f;
        return h - Mth.floor(h);
    }

    @Override
    public void render(SeismicRiftEntity rift, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = rift.tickCount + partialTick;
        List<Vec3> trail = rift.trail;
        if (trail.size() < 2)
            return;
        Vec3 here = rift.getPosition(partialTick);
        float fade = 1f - Mth.clamp((age - (SeismicRiftEntity.LIFE - 12)) / 12f, 0f, 1f);
        Vec3 dir = rift.heading(), side = new Vec3(-dir.z, 0, dir.x);
        VertexConsumer crack = buffers.getBuffer(SolidShapes.solid(CRACK));
        BlockRenderDispatcher blocks = Minecraft.getInstance().getBlockRenderer();

        // Pontos da fenda: cada ponto do rastro desviado para um lado ou outro (zigue-zague).
        Vec3[] zig = new Vec3[trail.size()];
        for (int i = 0; i < trail.size(); i++)
            zig[i] = trail.get(i).subtract(here).add(side.scale((hash(i, 1) - 0.5) * 0.9)).add(0, 0.02, 0);

        for (int i = 1; i < trail.size(); i++)
        {
            float since = age - i;
            float open = Mth.clamp(since / 4f, 0f, 1f) * fade;
            if (open <= 0f)
                continue;
            slab(crack, pose, zig[i - 1], zig[i], 0.22f * open + 0.04f, light);
            // Galho pequeno.
            if (i % 2 == 0)
            {
                Vec3 out = side.scale(hash(i, 2) < 0.5 ? -1 : 1).scale(0.7 + hash(i, 3) * 0.6).add(dir.scale(hash(i, 4) * 0.5));
                slab(crack, pose, zig[i], zig[i].add(out.scale(open)), 0.08f * open + 0.02f, light);
            }
        }
        // Segunda passada: placas do chão (renderSingleBlock troca de buffer, então vem depois das faixas).
        for (int i = 1; i < trail.size(); i++)
        {
            float since = age - i;
            if (Mth.clamp(since / 4f, 0f, 1f) * fade <= 0f)
                continue;
            Vec3 world = trail.get(i);
            BlockPos below = BlockPos.containing(world.x, world.y - 0.5, world.z);
            BlockState ground = rift.level().getBlockState(below);
            if (ground.getRenderShape() != RenderShape.MODEL)
                continue;
            int groundLight = LevelRenderer.getLightColor(rift.level(), below.above());
            float lift = Mth.clamp(since / 3f, 0f, 1f) * (1f - Mth.clamp((since - 25f) / 10f, 0f, 1f)) * fade;
            for (int s = -1; s <= 1; s += 2)
            {
                pose.pushPose();
                Vec3 c = zig[i].add(side.scale(s * (0.45 + hash(i, 5 + s) * 0.15)));
                pose.translate(c.x, c.y - 0.12, c.z);
                pose.mulPose(Axis.YP.rotationDegrees(-rift.getYRot() + (hash(i, 7 + s) - 0.5f) * 40f));
                pose.mulPose(Axis.ZP.rotationDegrees(-s * (14f + hash(i, 9 + s) * 18f) * lift));
                pose.mulPose(Axis.XP.rotationDegrees((hash(i, 11 + s) - 0.5f) * 20f * lift));
                pose.scale(0.62f, 0.22f, 0.75f);
                pose.translate(-0.5, 0, -0.5);
                blocks.renderSingleBlock(ground, pose, buffers, groundLight, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
                pose.popPose();
            }
        }
        super.render(rift, yaw, partialTick, pose, buffers, light);
    }

    /** Faixa escura rente ao chão de a até b, com a largura dada (uma caixa bem fina). */
    private static void slab(VertexConsumer vc, PoseStack pose, Vec3 a, Vec3 b, float width, int light)
    {
        Vec3 d = b.subtract(a);
        double len = d.length();
        if (len < 1e-3)
            return;
        pose.pushPose();
        Vec3 mid = a.add(b).scale(0.5);
        pose.translate(mid.x, mid.y, mid.z);
        pose.mulPose(Axis.YP.rotation((float) Math.atan2(d.x, d.z)));
        pose.scale(width, 0.03f, (float) len + width * 0.5f);
        SolidShapes.cube(vc, pose.last(), light, DARK);
        pose.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(SeismicRiftEntity rift)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
