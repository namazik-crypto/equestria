package com.equestria.entity;

import com.equestria.registry.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Пони-житель: полноценный Villager (торговля, профессии, кровати, работа, размножение),
 * но с 3D-моделью GeckoLib и пони-звуками.
 */
public class PonyVillager extends Villager implements GeoEntity {
    public static final int VARIANTS = 8;

    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.pony_villager.walk");
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.pony_villager.idle");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public PonyVillager(net.minecraft.world.entity.EntityType<? extends PonyVillager> type, Level level) {
        super(type, level);
    }

    /** Окрас (0..7) зависит от UUID, поэтому стабилен после перезахода. */
    public int getCoatVariant() {
        return (int) (Math.abs(getUUID().getLeastSignificantBits()) % VARIANTS);
    }

    // ---------- Анимации ----------
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "move", 4, state ->
                state.isMoving() ? state.setAndContinue(WALK) : state.setAndContinue(IDLE)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    // ---------- Звуки ----------
    @Override
    protected SoundEvent getAmbientSound() {
        return isSleeping() ? null : ModSounds.get("pony", "idle");
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.get("pony", "hurt");
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.get("pony", "death");
    }

    @Override
    public SoundEvent getNotifyTradeSound() {
        return ModSounds.get("pony", "happy");
    }

    // ---------- Размножение: детёныши тоже пони ----------
    @Override
    public Villager getBreedOffspring(ServerLevel level, AgeableMob partner) {
        PonyVillager baby = com.equestria.registry.ModEntities.PONY_VILLAGER.get().create(level);
        if (baby != null) {
            DifficultyInstance diff = level.getCurrentDifficultyAt(baby.blockPosition());
            baby.finalizeSpawn(level, diff, MobSpawnType.BREEDING, null, null);
        }
        return baby;
    }
}
