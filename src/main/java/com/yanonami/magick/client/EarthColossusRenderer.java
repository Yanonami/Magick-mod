package com.yanonami.magick.client;

import com.yanonami.magick.entity.EarthColossusEntity;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

/** O colosso: modelo sólido (com a luz do lugar) e as fendas de lava e os olhos brilhando por cima. */
public class EarthColossusRenderer extends SpellBeastRenderer<EarthColossusEntity>
{
    public EarthColossusRenderer(EntityRendererProvider.Context context)
    {
        super(context, new EarthColossusModel(context.bakeLayer(EarthColossusModel.LAYER)), "earth_colossus", EarthColossusEntity.SCALE, 1f);
        solid = true;
    }

    @Override
    public boolean shouldRender(EarthColossusEntity colossus, Frustum frustum, double x, double y, double z)
    {
        return true;
    }
}
