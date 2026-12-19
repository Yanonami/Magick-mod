package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.Magick;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

/**
 * Renderizador comum das criaturas do mod: textura em textures/entity/&lt;id&gt;.png, a camada que
 * brilha no escuro (&lt;id&gt;_glow.png, se houver) e um tamanho.
 */
public class MagickMobRenderer<T extends Mob, M extends EntityModel<T>> extends MobRenderer<T, M>
{
    private final ResourceLocation texture;
    private final float scale;

    public MagickMobRenderer(EntityRendererProvider.Context context, M model, String id, float shadow, float scale, boolean glow)
    {
        super(context, model, shadow * scale);
        this.texture = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + ".png");
        this.scale = scale;
        if (glow)
        {
            RenderType eyes = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + "_glow.png"));
            addLayer(new EyesLayer<>(this)
            {
                @Override
                public RenderType renderType()
                {
                    return eyes;
                }
            });
        }
    }

    @Override
    protected void scale(T mob, PoseStack pose, float partialTick)
    {
        pose.scale(scale, scale, scale);
    }

    @Override
    public ResourceLocation getTextureLocation(T mob)
    {
        return texture;
    }
}
