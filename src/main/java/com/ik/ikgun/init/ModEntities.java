package com.ik.ikgun.init;

import com.ik.ikgun.IKGunMod;
import com.ik.ikgun.entity.SoldierEntity;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITIES, IKGunMod.MOD_ID);

    public static final RegistryObject<EntityType<SoldierEntity>> SOLDIER = ENTITIES.register("soldier",
            () -> EntityType.Builder.of(SoldierEntity::new, EntityClassification.CREATURE)
                    .sized(0.6F, 1.95F)
                    .build("soldier"));
}
