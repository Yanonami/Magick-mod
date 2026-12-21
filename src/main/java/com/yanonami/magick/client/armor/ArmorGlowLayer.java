package com.yanonami.magick.client.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.Magick;
import com.yanonami.magick.armor.MagickArmorItem;
import com.yanonami.magick.armor.RelicItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

/** As partes que brilham no escuro das armaduras (lava, sangue, olhos...), por cima da armadura normal. */
public class ArmorGlowLayer<T extends LivingEntity, M extends HumanoidModel<T>> extends RenderLayer<T, M>
{
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    public ArmorGlowLayer(RenderLayerParent<T, M> parent)
    {
        super(parent);
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void render(PoseStack pose, MultiBufferSource buffers, int light, T entity, float limbSwing, float limbAmount, float partialTick,
            float age, float yaw, float pitch)
    {
        for (EquipmentSlot slot : SLOTS)
        {
            ArmorModel model;
            String texture;
            if (entity.getItemBySlot(slot).getItem() instanceof MagickArmorItem armor)
            {
                model = ArmorModels.model(armor.set(), armor.getType(), entity);
                texture = armor.set().glowTexture(armor.getType());
            }
            else if (entity.getItemBySlot(slot).getItem() instanceof RelicItem item)
            {
                model = ArmorModels.model(item.relic, entity);
                texture = "textures/entity/armor_" + item.relic.id + "_glow.png";
            }
            else
                continue;
            if (model == null)
                continue;
            getParentModel().copyPropertiesTo((HumanoidModel) model);
            model.setAllVisible(false);
            switch (slot)
            {
                case HEAD -> {
                    model.head.visible = true;
                    model.hat.visible = true;
                }
                case CHEST -> {
                    model.body.visible = true;
                    model.rightArm.visible = true;
                    model.leftArm.visible = true;
                }
                case LEGS -> {
                    model.body.visible = true;
                    model.rightLeg.visible = true;
                    model.leftLeg.visible = true;
                }
                default -> {
                    model.rightLeg.visible = true;
                    model.leftLeg.visible = true;
                }
            }
            ResourceLocation glow = ResourceLocation.fromNamespaceAndPath(Magick.MODID, texture);
            model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(glow)), 0xF000F0, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        }
    }
}
