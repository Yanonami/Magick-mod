package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.SoupGolemEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

/** Golem de Sopa, com os olhos brilhando no escuro. */
public class SoupGolemRenderer extends MobRenderer<SoupGolemEntity, SoupGolemModel>
{
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/soup_golem.png");
    private static final RenderType EYES =
            RenderType.eyes(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/soup_golem_eyes.png"));

    public SoupGolemRenderer(EntityRendererProvider.Context context)
    {
        super(context, new SoupGolemModel(context.bakeLayer(SoupGolemModel.LAYER)), 0.4f);
        addLayer(new EyesLayer<>(this)
        {
            @Override
            public RenderType renderType()
            {
                return EYES;
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(SoupGolemEntity golem)
    {
        return TEXTURE;
    }
}
