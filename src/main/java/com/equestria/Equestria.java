package com.equestria;

import com.equestria.registry.ModEntities;
import com.equestria.registry.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Equestria.MODID)
public class Equestria {
    public static final String MODID = "equestria";

    public Equestria() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModSounds.SOUNDS.register(bus);
    }
}
