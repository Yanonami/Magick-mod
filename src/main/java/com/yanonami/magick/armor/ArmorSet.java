package com.yanonami.magick.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * Os conjuntos de armadura, um por elemento. Cada um é o material (proteção, resistência...) e diz
 * como as peças são desenhadas: três modelos 3D gerados por tools/Armors.java (parte de cima =
 * capacete e peitoral; calças; botas), com textura em textures/entity/armor_&lt;id&gt;_&lt;parte&gt;.png.
 */
public enum ArmorSet implements ArmorMaterial
{
    // proteção: botas, calças, peitoral, capacete
    EMBER_FIEND("ember_fiend", SpellElement.FIRE, new int[] {3, 6, 8, 3}, 2f, 0f, 30, 14, SoundEvents.ARMOR_EQUIP_NETHERITE),
    BLOOD_WRAITH("blood_wraith", SpellElement.DEATH, new int[] {3, 6, 7, 3}, 1.5f, 0f, 28, 18, SoundEvents.ARMOR_EQUIP_LEATHER),
    VOID_KNIGHT("void_knight", SpellElement.GRAVITY, new int[] {3, 6, 8, 3}, 2.5f, 0.05f, 33, 10, SoundEvents.ARMOR_EQUIP_NETHERITE),
    SUN_PALADIN("sun_paladin", SpellElement.LIGHT, new int[] {3, 6, 8, 3}, 2f, 0f, 30, 22, SoundEvents.ARMOR_EQUIP_GOLD),
    STORM_WANDERER("storm_wanderer", SpellElement.LIGHTNING, new int[] {2, 5, 7, 2}, 1f, 0f, 26, 16, SoundEvents.ARMOR_EQUIP_LEATHER),
    RAVEN_MANTLE("raven_mantle", SpellElement.AIR, new int[] {2, 5, 6, 2}, 1f, 0f, 25, 18, SoundEvents.ARMOR_EQUIP_ELYTRA),
    FROSTFUR("frostfur", SpellElement.ICE, new int[] {3, 6, 8, 3}, 2f, 0.05f, 30, 12, SoundEvents.ARMOR_EQUIP_IRON),
    ROCKBONE("rockbone", SpellElement.EARTH, new int[] {3, 6, 8, 3}, 2f, 0.1f, 34, 9, SoundEvents.ARMOR_EQUIP_NETHERITE),
    TIDECREST("tidecrest", SpellElement.WATER, new int[] {3, 6, 7, 3}, 1.5f, 0f, 28, 16, SoundEvents.ARMOR_EQUIP_TURTLE),
    THORNWARDEN("thornwarden", SpellElement.NATURE, new int[] {3, 6, 7, 3}, 1.5f, 0.05f, 28, 16, SoundEvents.ARMOR_EQUIP_LEATHER);

    private static final int[] DURABILITY = {13, 15, 16, 11};

    public final String id;
    public final SpellElement element;
    private final int[] defense;
    private final float toughness, knockback;
    private final int durability, enchantment;
    private final SoundEvent sound;

    ArmorSet(String id, SpellElement element, int[] defense, float toughness, float knockback, int durability, int enchantment,
            SoundEvent sound)
    {
        this.id = id;
        this.element = element;
        this.defense = defense;
        this.toughness = toughness;
        this.knockback = knockback;
        this.durability = durability;
        this.enchantment = enchantment;
        this.sound = sound;
    }

    public Metal metal()
    {
        return Metal.of(element);
    }

    /** Qual dos três modelos desenha a peça. */
    public static String part(ArmorItem.Type type)
    {
        return switch (type)
        {
            case HELMET, CHESTPLATE -> "upper";
            case LEGGINGS -> "legs";
            case BOOTS -> "feet";
        };
    }

    public String texture(ArmorItem.Type type)
    {
        return Magick.MODID + ":textures/entity/armor_" + id + "_" + part(type) + ".png";
    }

    public String glowTexture(ArmorItem.Type type)
    {
        return "textures/entity/armor_" + id + "_" + part(type) + "_glow.png";
    }

    public static ArmorSet of(SpellElement element)
    {
        for (ArmorSet s : values())
            if (s.element == element)
                return s;
        return null;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type)
    {
        return DURABILITY[type.ordinal() == 0 ? 3 : type.ordinal() == 1 ? 2 : type.ordinal() == 2 ? 1 : 0] * durability;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type)
    {
        return switch (type)
        {
            case BOOTS -> defense[0];
            case LEGGINGS -> defense[1];
            case CHESTPLATE -> defense[2];
            case HELMET -> defense[3];
        };
    }

    @Override
    public int getEnchantmentValue()
    {
        return enchantment;
    }

    @Override
    public SoundEvent getEquipSound()
    {
        return sound;
    }

    @Override
    public Ingredient getRepairIngredient()
    {
        return Ingredient.of(ModMetals.INGOTS.get(metal()).get());
    }

    @Override
    public String getName()
    {
        return Magick.MODID + ":" + id;
    }

    @Override
    public float getToughness()
    {
        return toughness;
    }

    @Override
    public float getKnockbackResistance()
    {
        return knockback;
    }
}
