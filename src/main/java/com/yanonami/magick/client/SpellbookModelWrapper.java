package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Envolve o modelo do livro fechado: na mão em terceira pessoa ele não é desenhado,
 * porque ali {@link SpellbookHeldLayer} desenha o livro aberto. Nas outras vistas
 * (inventário, chão, moldura, mesa) o modelo normal continua.
 */
public class SpellbookModelWrapper extends BakedModelWrapper<BakedModel>
{
    private final BakedModel hidden;

    public SpellbookModelWrapper(BakedModel original)
    {
        super(original);
        this.hidden = new Hidden(original);
    }

    @Override
    public BakedModel applyTransform(ItemDisplayContext context, PoseStack pose, boolean leftHand)
    {
        if (context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND || context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
            return hidden;
        return super.applyTransform(context, pose, leftHand);
    }

    @Override
    public List<BakedModel> getRenderPasses(ItemStack stack, boolean fabulous)
    {
        return List.of(this);
    }

    /** Modelo sem nenhuma face. */
    private static final class Hidden extends BakedModelWrapper<BakedModel>
    {
        Hidden(BakedModel original)
        {
            super(original);
        }

        @Override
        public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand)
        {
            return List.of();
        }

        @Override
        public @NotNull List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand,
                                                 @NotNull ModelData data, @Nullable RenderType renderType)
        {
            return List.of();
        }

        @Override
        public List<BakedModel> getRenderPasses(ItemStack stack, boolean fabulous)
        {
            return List.of(this);
        }
    }
}
