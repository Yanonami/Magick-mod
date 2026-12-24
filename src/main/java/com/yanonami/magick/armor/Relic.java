package com.yanonami.magick.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

/** Relíquias: peças de vestir únicas, com um poder próprio e sem conjunto (modelos de tools/Conjurations.java). */
public enum Relic implements ArmorMaterial
{
    VOID_MASK("void_mask", SpellElement.GRAVITY, ArmorItem.Type.HELMET, 3, 363),
    CRIMSON_VESTIGE("crimson_vestige", SpellElement.DEATH, ArmorItem.Type.CHESTPLATE, 7, 450),
    CRYSTAL_WINGS("crystal_wings", SpellElement.GRAVITY, ArmorItem.Type.CHESTPLATE, 5, 520),
    VELMORATH_MASK("velmorath_mask", SpellElement.GRAVITY, ArmorItem.Type.HELMET, 4, 600),
    EMBER_WINGS("ember_wings", SpellElement.FIRE, ArmorItem.Type.CHESTPLATE, 5, 520),
    STORM_WINGS("storm_wings", SpellElement.LIGHTNING, ArmorItem.Type.CHESTPLATE, 5, 520),
    TITAN_GAUNTLETS("titan_gauntlets", SpellElement.EARTH, ArmorItem.Type.CHESTPLATE, 6, 480),
    FROST_GAUNTLETS("frost_gauntlets", SpellElement.ICE, ArmorItem.Type.CHESTPLATE, 6, 480),
    SHADOW_CAPE("shadow_cape", SpellElement.DEATH, ArmorItem.Type.CHESTPLATE, 4, 400),
    GALE_CAPE("gale_cape", SpellElement.AIR, ArmorItem.Type.CHESTPLATE, 4, 400);

    public final String id;
    public final SpellElement element;
    public final ArmorItem.Type type;
    private final int defense, durability;

    Relic(String id, SpellElement element, ArmorItem.Type type, int defense, int durability)
    {
        this.id = id;
        this.element = element;
        this.type = type;
        this.defense = defense;
        this.durability = durability;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type)
    {
        return durability;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type)
    {
        return defense;
    }

    @Override
    public int getEnchantmentValue()
    {
        return 16;
    }

    @Override
    public SoundEvent getEquipSound()
    {
        return SoundEvents.ARMOR_EQUIP_LEATHER;
    }

    @Override
    public Ingredient getRepairIngredient()
    {
        return Ingredient.of(ModMetals.INGOTS.get(Metal.of(element)).get());
    }

    @Override
    public String getName()
    {
        return Magick.MODID + ":" + id;
    }

    @Override
    public float getToughness()
    {
        return 1.5f;
    }

    @Override
    public float getKnockbackResistance()
    {
        return 0f;
    }
}
