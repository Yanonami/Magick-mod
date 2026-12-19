package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.block.entity.ArcaneTableBlockEntity;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Itens flutuando sobre a Mesa Arcana: giram em círculo e balançam. Durante o ritual giram cada
 * vez mais rápido, sobem e se juntam no centro até sumir. A página pronta flutua girando no centro.
 */
public class ArcaneTableRenderer implements BlockEntityRenderer<ArcaneTableBlockEntity>
{
    private static final float ORBIT_RADIUS = 0.32f;
    private static final float ITEM_SCALE = 0.42f;
    private static final float RESULT_SCALE = 0.6f;

    private final ItemRenderer itemRenderer;

    public ArcaneTableRenderer(BlockEntityRendererProvider.Context context)
    {
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(ArcaneTableBlockEntity table, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int packedLight, int packedOverlay)
    {
        if (table.getLevel() == null)
            return;
        float time = table.getClientTicks() + partialTick;
        int light = LevelRenderer.getLightColor(table.getLevel(), table.getBlockPos().above());

        List<ItemStack> items = table.getItems();
        float ritual = table.isRitualActive()
                ? Mth.clamp((table.getRitualTicks() + partialTick) / ArcaneTableBlockEntity.RITUAL_TICKS, 0f, 1f) : 0f;
        float gather = smooth(ritual);
        float radius = ORBIT_RADIUS * (1f - gather);
        // Gira mais rápido durante o ritual (aceleração).
        float orbit = time * 2.5f + ritual * ritual * 900f;
        float vanish = 1f - smooth((ritual - 0.8f) / 0.2f);
        int itemLight = ritual > 0f ? LightTexture.FULL_BRIGHT : light;

        for (int i = 0; i < items.size(); i++)
        {
            pose.pushPose();
            float bob = Mth.sin(time * 0.1f + i * 1.3f) * 0.05f * (1f - gather);
            pose.translate(0.5, ArcaneTableBlockEntity.FLOAT_HEIGHT + bob + gather * 0.25, 0.5);
            pose.mulPose(Axis.YP.rotationDegrees(orbit + i * 360f / items.size()));
            pose.translate(radius, 0, 0);
            pose.mulPose(Axis.YP.rotationDegrees(time * 4f));
            float scale = ITEM_SCALE * vanish;
            pose.scale(scale, scale, scale);
            itemRenderer.renderStatic(items.get(i), ItemDisplayContext.FIXED, itemLight, OverlayTexture.NO_OVERLAY,
                    pose, buffers, table.getLevel(), i);
            pose.popPose();
        }

        ItemStack result = table.getResult();
        if (!result.isEmpty())
        {
            pose.pushPose();
            pose.translate(0.5, ArcaneTableBlockEntity.FLOAT_HEIGHT + 0.1 + Mth.sin(time * 0.08f) * 0.06, 0.5);
            pose.mulPose(Axis.YP.rotationDegrees(time * 3f));
            pose.scale(RESULT_SCALE, RESULT_SCALE, RESULT_SCALE);
            itemRenderer.renderStatic(result, ItemDisplayContext.FIXED, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY,
                    pose, buffers, table.getLevel(), 99);
            pose.popPose();
        }
    }

    private static float smooth(float x)
    {
        x = Mth.clamp(x, 0f, 1f);
        return x * x * (3f - 2f * x);
    }
}
