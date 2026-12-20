package com.yanonami.magick.armor;

import net.minecraft.ChatFormatting;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

/** Peça de armadura de um elemento: modelo 3D próprio, bônus mágico por peça e efeito do conjunto completo. */
public class MagickArmorItem extends ArmorItem
{
    private final ArmorSet set;

    public MagickArmorItem(ArmorSet set, Type type)
    {
        super(set, type, set.element == com.yanonami.magick.spell.SpellElement.FIRE ? new Properties().fireResistant() : new Properties());
        this.set = set;
    }

    public ArmorSet set()
    {
        return set;
    }

    @Override
    public @Nullable String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type)
    {
        return set.texture(getType());
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer)
    {
        consumer.accept(new IClientItemExtensions()
        {
            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot,
                    HumanoidModel<?> original)
            {
                HumanoidModel<?> model = com.yanonami.magick.client.armor.ArmorModels.model(set, getType(), entity);
                return model == null ? original : model;
            }
        });
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("armor.magick.piece_bonus", set.element.displayName(),
                ArmorBonuses.PIECE_DAMAGE_PERCENT, ArmorBonuses.PIECE_MANA).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("armor.magick.set_bonus").withStyle(set.element.textColor()));
        tooltip.add(Component.literal(" ").append(Component.translatable("armor.magick.set." + set.id))
                .withStyle(ChatFormatting.GRAY));
    }
}
