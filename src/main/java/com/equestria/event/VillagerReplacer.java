package com.equestria.event;

import com.equestria.Equestria;
import com.equestria.entity.PonyVillager;
import com.equestria.registry.ModEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Заменяет любого ванильного жителя пони с теми же данными (профессия, сделки, возраст, мозг, позиция).
 * Работает и для деревень (жители из структур), и для вылеченных зомби-жителей, и для яиц призыва.
 */
@Mod.EventBusSubscriber(modid = Equestria.MODID)
public class VillagerReplacer {
    @SubscribeEvent
    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        Entity entity = event.getEntity();
        if (entity.getType() != EntityType.VILLAGER) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;

        CompoundTag tag = entity.saveWithoutId(new CompoundTag());
        event.setCanceled(true);

        level.getServer().execute(() -> {
            PonyVillager pony = ModEntities.PONY_VILLAGER.get().create(level);
            if (pony == null) return;
            pony.load(tag);
            level.addFreshEntity(pony);
        });
    }
}
