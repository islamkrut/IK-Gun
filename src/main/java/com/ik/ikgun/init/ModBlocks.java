package com.ik.ikgun.init;

import com.ik.ikgun.IKGunMod;
import com.ik.ikgun.block.NukeBombBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, IKGunMod.MOD_ID);

    public static final RegistryObject<Block> TACTICAL_NUKE = BLOCKS.register("tactical_nuke",
            () -> new NukeBombBlock(AbstractBlock.Properties.of(Material.METAL).strength(3.0F), 35.0F, 18.0F, 900, 1));

    public static final RegistryObject<Block> TSAR_NUKE = BLOCKS.register("tsar_nuke",
            () -> new NukeBombBlock(AbstractBlock.Properties.of(Material.METAL).strength(4.0F), 85.0F, 36.0F, 2400, 3));

    public static final RegistryObject<Block> NEUTRON_BOMB = BLOCKS.register("neutron_bomb",
            () -> new NukeBombBlock(AbstractBlock.Properties.of(Material.METAL).strength(3.0F), 20.0F, 42.0F, 1800, 2));
}
