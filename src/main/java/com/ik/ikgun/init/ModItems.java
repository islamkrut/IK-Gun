package com.ik.ikgun.init;

import com.ik.ikgun.IKGunMod;
import com.ik.ikgun.item.FirearmItem;
import com.ik.ikgun.item.GunArmorMaterial;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = IKGunMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, IKGunMod.MOD_ID);

    // Оружие
    public static final RegistryObject<Item> ASSAULT_RIFLE = ITEMS.register("assault_rifle",
            () -> new FirearmItem(new Item.Properties().tab(ItemGroup.TAB_COMBAT).stacksTo(1),
                    FirearmItem.WeaponMode.ASSAULT, 1, 4.5F, 0.5F, 6.0D, 4));
    public static final RegistryObject<Item> SHOTGUN = ITEMS.register("shotgun",
            () -> new FirearmItem(new Item.Properties().tab(ItemGroup.TAB_COMBAT).stacksTo(1),
                    FirearmItem.WeaponMode.SHOTGUN, 6, 4.0F, 6.0F, 4.5D, 16));
    public static final RegistryObject<Item> SNIPER_RIFLE = ITEMS.register("sniper_rifle",
            () -> new FirearmItem(new Item.Properties().tab(ItemGroup.TAB_COMBAT).stacksTo(1),
                    FirearmItem.WeaponMode.SNIPER, 1, 7.5F, 0.05F, 18.0D, 22));
    public static final RegistryObject<Item> ROCKET_LAUNCHER = ITEMS.register("rocket_launcher",
            () -> new FirearmItem(new Item.Properties().tab(ItemGroup.TAB_COMBAT).stacksTo(1),
                    FirearmItem.WeaponMode.ROCKET, 1, 3.2F, 0.4F, 10.0D, 25));

    // Тактическая броня
    public static final RegistryObject<Item> TACTICAL_HELMET = ITEMS.register("tactical_helmet",
            () -> new ArmorItem(GunArmorMaterial.TACTICAL, EquipmentSlotType.HEAD, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> TACTICAL_CHESTPLATE = ITEMS.register("tactical_chestplate",
            () -> new ArmorItem(GunArmorMaterial.TACTICAL, EquipmentSlotType.CHEST, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> TACTICAL_LEGGINGS = ITEMS.register("tactical_leggings",
            () -> new ArmorItem(GunArmorMaterial.TACTICAL, EquipmentSlotType.LEGS, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> TACTICAL_BOOTS = ITEMS.register("tactical_boots",
            () -> new ArmorItem(GunArmorMaterial.TACTICAL, EquipmentSlotType.FEET, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));

    // Штурмовая броня
    public static final RegistryObject<Item> ASSAULT_HELMET = ITEMS.register("assault_helmet",
            () -> new ArmorItem(GunArmorMaterial.ASSAULT, EquipmentSlotType.HEAD, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> ASSAULT_CHESTPLATE = ITEMS.register("assault_chestplate",
            () -> new ArmorItem(GunArmorMaterial.ASSAULT, EquipmentSlotType.CHEST, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> ASSAULT_LEGGINGS = ITEMS.register("assault_leggings",
            () -> new ArmorItem(GunArmorMaterial.ASSAULT, EquipmentSlotType.LEGS, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> ASSAULT_BOOTS = ITEMS.register("assault_boots",
            () -> new ArmorItem(GunArmorMaterial.ASSAULT, EquipmentSlotType.FEET, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));

    // Радиационная броня
    public static final RegistryObject<Item> HAZMAT_HELMET = ITEMS.register("hazmat_helmet",
            () -> new ArmorItem(GunArmorMaterial.HAZMAT, EquipmentSlotType.HEAD, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> HAZMAT_CHESTPLATE = ITEMS.register("hazmat_chestplate",
            () -> new ArmorItem(GunArmorMaterial.HAZMAT, EquipmentSlotType.CHEST, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> HAZMAT_LEGGINGS = ITEMS.register("hazmat_leggings",
            () -> new ArmorItem(GunArmorMaterial.HAZMAT, EquipmentSlotType.LEGS, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> HAZMAT_BOOTS = ITEMS.register("hazmat_boots",
            () -> new ArmorItem(GunArmorMaterial.HAZMAT, EquipmentSlotType.FEET, new Item.Properties().tab(ItemGroup.TAB_COMBAT)));

    // Ядерные бомбы
    public static final RegistryObject<Item> TACTICAL_NUKE_ITEM = ITEMS.register("tactical_nuke",
            () -> new BlockItem(ModBlocks.TACTICAL_NUKE.get(), new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> TSAR_NUKE_ITEM = ITEMS.register("tsar_nuke",
            () -> new BlockItem(ModBlocks.TSAR_NUKE.get(), new Item.Properties().tab(ItemGroup.TAB_COMBAT)));
    public static final RegistryObject<Item> NEUTRON_BOMB_ITEM = ITEMS.register("neutron_bomb",
            () -> new BlockItem(ModBlocks.NEUTRON_BOMB.get(), new Item.Properties().tab(ItemGroup.TAB_COMBAT)));

    @SubscribeEvent
    public static void onRegisterItems(final RegistryEvent.Register<Item> event) {
        event.getRegistry().register(
                new ForgeSpawnEggItem(ModEntities.SOLDIER, 0x2F4222, 0x141414,
                        new Item.Properties().tab(ItemGroup.TAB_MISC))
                        .setRegistryName(IKGunMod.MOD_ID, "soldier_spawn_egg")
        );
    }
}
