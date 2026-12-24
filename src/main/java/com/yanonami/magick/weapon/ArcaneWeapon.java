package com.yanonami.magick.weapon;

import com.yanonami.magick.armor.Metal;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * As armas arcanas, ao menos uma por elemento: números de combate (também é o material, como em ArmorSet) e o custo do
 * poder do botão direito. O poder em si é {@link WeaponStrikeEntity}; o modelo 3D vem de tools/Weapons.java.
 */
public enum ArcaneWeapon implements Tier
{
    //                                                   dano velocidade alcance  mana recarga vida do poder
    STAR_SHATTERER("star_shatterer", SpellElement.FIRE, 11, 0.9f, 0.5, 45, 160, 40),
    TIDE_CRESCENT("tide_crescent", SpellElement.WATER, 8, 1.4f, 0.5, 25, 60, 80),
    TWIN_FANGS("twin_fangs", SpellElement.EARTH, 7, 1.7f, 0, 20, 70, 50),
    STORM_STINGER("storm_stinger", SpellElement.LIGHTNING, 7, 1.8f, 0, 30, 80, 20),
    FROZEN_BRAMBLES("frozen_brambles", SpellElement.ICE, 6, 2.0f, 0, 35, 120, 50),
    RIFT_PRISM("rift_prism", SpellElement.GRAVITY, 8, 1.6f, 0, 45, 180, 48),
    HALO_LANCE("halo_lance", SpellElement.DEATH, 8, 1.2f, 1.5, 30, 90, 18),
    UMBRA_ROSE("umbra_rose", SpellElement.NATURE, 6, 1.6f, 0, 35, 140, 62),
    PRISM_AXE("prism_axe", SpellElement.LIGHT, 10, 1.0f, 0, 40, 130, 32),
    WIND_HARP("wind_harp", SpellElement.AIR, 7, 1.7f, 0, 28, 90, 34),
    AZURE_BOW("azure_bow", SpellElement.WATER, 5, 1.8f, 0, 14, 20, 48),
    SPINE_LASH("spine_lash", SpellElement.DEATH, 7, 1.4f, 1.5, 38, 160, 150),
    CINDER_PIKE("cinder_pike", SpellElement.FIRE, 9, 1.2f, 1.5, 32, 110, 90),
    KRAKEN_TRIDENT("kraken_trident", SpellElement.WATER, 8, 1.3f, 1.0, 38, 160, 100),
    BEASTFANG("beastfang", SpellElement.EARTH, 10, 1.4f, 0, 34, 120, 24),
    TWIN_VOLTS("twin_volts", SpellElement.LIGHTNING, 6, 2.2f, 0, 30, 100, 60),
    GLACIER_GREATSWORD("glacier_greatsword", SpellElement.ICE, 12, 0.9f, 0.5, 30, 120, 40),
    VOID_GLAIVE("void_glaive", SpellElement.GRAVITY, 9, 1.3f, 1.0, 38, 140, 50),
    GRAVE_SCYTHE("grave_scythe", SpellElement.DEATH, 10, 1.1f, 1.5, 40, 160, 70),
    THORN_SABRE("thorn_sabre", SpellElement.NATURE, 8, 1.7f, 0, 32, 120, 60),
    RUNE_RIFLE("rune_rifle", SpellElement.LIGHT, 6, 1.2f, 0, 38, 160, 80),
    FOLIO_AXE("folio_axe", SpellElement.AIR, 9, 1.1f, 0, 36, 160, 80);

    public final String id;
    public final SpellElement element;
    public final int damage;
    public final float speed;
    /** Blocos a mais de alcance no golpe. */
    public final double reach;
    public final int mana, cooldown, life;

    ArcaneWeapon(String id, SpellElement element, int damage, float speed, double reach, int mana, int cooldown, int life)
    {
        this.id = id;
        this.element = element;
        this.damage = damage;
        this.speed = speed;
        this.reach = reach;
        this.mana = mana;
        this.cooldown = cooldown;
        this.life = life;
    }

    @Override
    public int getUses()
    {
        return 1800;
    }

    @Override
    public float getSpeed()
    {
        return 8f;
    }

    /** O dano todo vai no construtor do item. */
    @Override
    public float getAttackDamageBonus()
    {
        return 0f;
    }

    @Override
    @SuppressWarnings("deprecation") // o Forge usa a etiqueta do material; aqui só importa para quebrar teias
    public int getLevel()
    {
        return 3;
    }

    @Override
    public int getEnchantmentValue()
    {
        return 16;
    }

    @Override
    public Ingredient getRepairIngredient()
    {
        return Ingredient.of(ModMetals.INGOTS.get(Metal.of(element)).get());
    }
}
