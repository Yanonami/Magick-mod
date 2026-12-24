package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.WizardEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

/** O mago: corpo humano (a pele de tools/WizardSkin.java) com a armadura 3D do elemento por cima. */
public class WizardRenderer extends HumanoidMobRenderer<WizardEntity, HumanoidModel<WizardEntity>>
{
    private static final ResourceLocation SKIN = new ResourceLocation(Magick.MODID, "textures/entity/wizard.png");

    public WizardRenderer(EntityRendererProvider.Context ctx)
    {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.5f);
        addLayer(new HumanoidArmorLayer<>(this, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
                new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), ctx.getModelManager()));
    }

    @Override
    public ResourceLocation getTextureLocation(WizardEntity entity)
    {
        return SKIN;
    }
}
