package com.yanonami.magick.entity;

import com.yanonami.magick.armor.ArmorSet;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

/**
 * Um mago das escolas e vilas: veste a armadura do seu elemento e fica em paz até alguém o atacar. Aí ele e os
 * colegas por perto revidam com disparos do elemento.
 */
public class WizardEntity extends PathfinderMob implements RangedAttackMob
{
    private static final EntityDataAccessor<Byte> ELEMENT = SynchedEntityData.defineId(WizardEntity.class, EntityDataSerializers.BYTE);

    public WizardEntity(EntityType<? extends WizardEntity> type, Level level)
    {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return PathfinderMob.createMobAttributes().add(Attributes.MAX_HEALTH, 34).add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 24).add(Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(ELEMENT, (byte) 0);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new RangedAttackGoal(this, 1.0, 30, 50, 16f));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.5));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        // Atacar um mago chama os outros magos por perto (alertOthers pega a mesma classe).
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    public SpellElement element()
    {
        return SpellElement.values()[Math.floorMod(entityData.get(ELEMENT), SpellElement.values().length)];
    }

    /** Define o elemento e veste o conjunto de armadura dele. */
    public void setElement(SpellElement element)
    {
        entityData.set(ELEMENT, (byte) element.ordinal());
        for (ArmorSet set : ArmorSet.values())
            if (set.element == element)
            {
                var pieces = ModMetals.ARMOR.get(set);
                setItemSlot(EquipmentSlot.HEAD, new ItemStack(pieces.get(ArmorItem.Type.HELMET).get()));
                setItemSlot(EquipmentSlot.CHEST, new ItemStack(pieces.get(ArmorItem.Type.CHESTPLATE).get()));
                setItemSlot(EquipmentSlot.LEGS, new ItemStack(pieces.get(ArmorItem.Type.LEGGINGS).get()));
                setItemSlot(EquipmentSlot.FEET, new ItemStack(pieces.get(ArmorItem.Type.BOOTS).get()));
            }
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.SPELLBOOK.get()));
        for (EquipmentSlot slot : EquipmentSlot.values())
            setDropChance(slot, 0f);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
            @Nullable SpawnGroupData data, @Nullable CompoundTag tag)
    {
        if (getItemBySlot(EquipmentSlot.CHEST).isEmpty())
            setElement(SpellElement.values()[random.nextInt(SpellElement.values().length)]);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power)
    {
        SpellElement el = element();
        PatronShotEntity shot = new PatronShotEntity(level(), this, el, 5f, new ItemStack(ModItems.essence(el)));
        shot.setPos(getX(), getEyeY() - 0.2, getZ());
        double dx = target.getX() - getX(), dy = target.getY(0.4) - shot.getY(), dz = target.getZ() - getZ();
        shot.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.1, dz, 1.4f, 2f);
        level().addFreshEntity(shot);
        swing(InteractionHand.MAIN_HAND);
        playSound(SoundEvents.EVOKER_CAST_SPELL, 0.8f, 1.2f + random.nextFloat() * 0.2f);
    }

    @Override
    public Component getName()
    {
        return hasCustomName() ? super.getName() : Component.translatable("entity.magick.wizard." + element().id());
    }

    @Override
    public boolean removeWhenFarAway(double distance)
    {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putByte("Element", entityData.get(ELEMENT));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        entityData.set(ELEMENT, tag.getByte("Element"));
    }
}
