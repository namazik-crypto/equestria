package com.equestria.registry;

import com.equestria.Equestria;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Equestria.MODID);

    /** Голоса: generic-пони и главная шестёрка (для следующих этапов мода). */
    public static final String[] VOICES = {
            "pony", "twilight_sparkle", "rainbow_dash", "pinkie_pie", "rarity", "applejack", "fluttershy"
    };
    public static final String[] KINDS = {"idle", "happy", "hurt", "death", "tame", "neigh"};

    private static final Map<String, RegistryObject<SoundEvent>> ALL = new HashMap<>();

    static {
        for (String voice : VOICES) {
            for (String kind : KINDS) {
                String name = voice + "_" + kind;
                ALL.put(name, SOUNDS.register(name,
                        () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(Equestria.MODID, name))));
            }
        }
    }

    public static SoundEvent get(String voice, String kind) {
        return ALL.get(voice + "_" + kind).get();
    }
}
