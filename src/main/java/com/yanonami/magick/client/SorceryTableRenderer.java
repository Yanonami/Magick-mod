package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.block.SorceryTableBlock;
import com.yanonami.magick.block.entity.SorceryTableBlockEntity;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** Desenha o livro deitado sobre o pano roxo, no meio da mesa (na emenda entre as duas metades). */
public class SorceryTableRenderer implements BlockEntityRenderer<SorceryTableBlockEntity>
{
    /** Altura do tampo + pano, em pixels de bloco. */
    private static final float TABLE_TOP = 16.5f / 16f;
    /** Leve giro do livro sobre a mesa, para não parecer alinhado demais. */
    private static final float BOOK_YAW = -12f;
    /** Tamanho do livro sobre a mesa em relação ao modelo do item. */
    private static final float BOOK_SCALE = 0.94f;

    private final ItemRenderer itemRenderer;

    public SorceryTableRenderer(BlockEntityRendererProvider.Context context)
    {
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(SorceryTableBlockEntity table, float partialTick, PoseStack pose,
                       MultiBufferSource buffer, int packedLight, int packedOverlay)
    {
        ItemStack book = table.getBook();
        if (book.isEmpty() || table.getLevel() == null)
            return;

        Direction facing = table.getBlockState().getValue(SorceryTableBlock.FACING);

        pose.pushPose();
        // Gira para a direção da mesa (os modelos foram feitos com a frente virada para o norte).
        pose.translate(0.5, 0, 0.5);
        pose.mulPose(Axis.YP.rotationDegrees(-(facing.toYRot() + 180f)));
        pose.translate(-0.5, 0, -0.5);
        // A emenda com a outra metade fica em x = 0 do bloco MAIN.
        pose.translate(0, TABLE_TOP, 0.5);
        pose.mulPose(Axis.YP.rotationDegrees(BOOK_YAW));
        // Escala aplicada a partir da base, para o livro continuar apoiado no pano.
        pose.scale(BOOK_SCALE, BOOK_SCALE, BOOK_SCALE);
        // Sem transformação de exibição o modelo fica centralizado; sobe meio bloco para apoiar o fundo do livro.
        pose.translate(0, 0.5, 0);

        int light = LevelRenderer.getLightColor(table.getLevel(), table.getBlockPos().above());
        itemRenderer.renderStatic(book, ItemDisplayContext.NONE, light, OverlayTexture.NO_OVERLAY,
                pose, buffer, table.getLevel(), 0);
        pose.popPose();
    }
}
