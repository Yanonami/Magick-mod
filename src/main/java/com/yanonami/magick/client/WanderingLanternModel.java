package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.WanderingLanternMesh;
import com.yanonami.magick.entity.WanderingLanternEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Lanterna Andarilha. Animações: anda nas três perninhas em sequência (como um tripé cambaleante),
 * o corpo balança e quica, a alça faz pêndulo, a chaminha de dentro tremula e cresce/encolhe; olha
 * em volta virando o corpo inteiro. No clarão, dá um pulinho, a chama cresce muito e a alça chacoalha.
 */
public class WanderingLanternModel extends HierarchicalModel<WanderingLanternEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "wandering_lantern"), "main");

    private final ModelPart root, body, handle, flame;
    private final ModelPart[] legs = new ModelPart[3], shins = new ModelPart[3];

    public WanderingLanternModel(ModelPart root)
    {
        this.root = root;
        body = WanderingLanternMesh.get(root, "body");
        handle = WanderingLanternMesh.get(root, "handle");
        flame = WanderingLanternMesh.get(root, "flame");
        for (int i = 0; i < 3; i++)
        {
            legs[i] = WanderingLanternMesh.get(root, "leg" + i);
            shins[i] = WanderingLanternMesh.get(root, "shin" + i);
        }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(WanderingLanternEntity lantern, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = limbSwing * 1.3f;
        float amount = Math.min(limbSwingAmount * 1.4f, 1f);

        for (int i = 0; i < 3; i++)
        {
            float phase = walk + i * Mth.TWO_PI / 3f;
            legs[i].xRot += Mth.cos(phase) * 0.6f * amount;
            shins[i].xRot += Math.max(0f, Mth.sin(phase)) * 0.6f * amount;
        }
        body.y -= Math.abs(Mth.sin(walk * 1.5f)) * 0.8f * amount - Mth.sin(age * 0.08f) * 0.3f;
        body.zRot = Mth.sin(walk) * 0.1f * amount + Mth.sin(age * 0.05f) * 0.03f;
        body.xRot = 0.08f * amount;
        body.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.5f;
        handle.zRot = Mth.sin(age * 0.15f + walk) * (0.15f + 0.35f * amount);

        // Chaminha tremulando.
        float flicker = 1f + Mth.sin(age * 0.6f) * 0.08f + Mth.sin(age * 1.7f) * 0.05f;
        flame.xScale = flicker;
        flame.yScale = flicker + Mth.sin(age * 0.9f) * 0.08f;

        // Clarão.
        float flash = lantern.flashAnim(age);
        if (flash > 0f)
        {
            float burst = Mth.sin(flash * Mth.PI);
            flame.xScale += 0.6f * burst;
            flame.yScale += 0.9f * burst;
            body.y -= 3f * burst;
            handle.zRot += Mth.sin(age * 2.2f) * 0.5f * burst;
            for (int i = 0; i < 3; i++)
                legs[i].xRot *= 1f + burst;
        }
    }
}
