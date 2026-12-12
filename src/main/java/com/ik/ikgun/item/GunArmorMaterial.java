package com.ik.ikgun.item;

import com.ik.ikgun.IKGunMod;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.IArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;

public enum GunArmorMaterial implements IArmorMaterial {
    TACTICAL("tactical", 38, new int[]{4, 7, 9, 4}, 14, SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.15F),
    ASSAULT("assault", 46, new int[]{5, 8, 10, 5}, 16, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.5F, 0.30F),
    HAZMAT("hazmat", 34, new int[]{3, 6, 8, 3}, 12, SoundEvents.ARMOR_EQUIP_LEATHER, 2.0F, 0.10F);

    private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};
    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantmentValue;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;

    GunArmorMaterial(String name, int dur, int[] prot, int ench, SoundEvent sound, float tough, float kb) {
        this.name = name;
        this.durabilityMultiplier = dur;
        this.slotProtections = prot;
        this.enchantmentValue = ench;
        this.sound = sound;
        this.toughness = tough;
        this.knockbackResistance = kb;
    }

    @Override public int getDurabilityForSlot(EquipmentSlotType slot) { return HEALTH_PER_SLOT[slot.getIndex()] * durabilityMultiplier; }
    @Override public int getDefenseForSlot(EquipmentSlotType slot) { return slotProtections[slot.getIndex()]; }
    @Override public int getEnchantmentValue() { return enchantmentValue; }
    @Override public SoundEvent getEquipSound() { return sound; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.IRON_INGOT); }
    @Override public String getName() { return IKGunMod.MOD_ID + ":" + name; }
    @Override public float getToughness() { return toughness; }
    @Override public float getKnockbackResistance() { return knockbackResistance; }
}
