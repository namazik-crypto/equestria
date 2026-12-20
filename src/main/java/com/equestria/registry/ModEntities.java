package com.equestria.registry;

import com.equestria.Equestria;
import com.equestria.entity.PonyVillager;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Equestria.MODID);

    public static final RegistryObject<EntityType<PonyVillager>> PONY_VILLAGER = ENTITIES.register("pony_villager",
            () -> EntityType.Builder.of(PonyVillager::new, MobCategory.MISC)
                    .sized(0.8F, 1.4F)
                    .clientTrackingRange(10)
                    .build(Equestria.MODID + ":pony_villager"));
}
