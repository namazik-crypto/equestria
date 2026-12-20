package com.equestria.client;

import com.equestria.Equestria;
import com.equestria.entity.PonyVillager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class PonyVillagerModel extends GeoModel<PonyVillager> {
    @Override
    public ResourceLocation getModelResource(PonyVillager pony) {
        return new ResourceLocation(Equestria.MODID, "geo/pony_villager.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(PonyVillager pony) {
        return new ResourceLocation(Equestria.MODID,
                "textures/entity/pony_villager_" + pony.getCoatVariant() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(PonyVillager pony) {
        return new ResourceLocation(Equestria.MODID, "animations/pony_villager.animation.json");
    }

    /** Голова поворачивается за взглядом. */
    @Override
    public void setCustomAnimations(PonyVillager pony, long instanceId, AnimationState<PonyVillager> state) {
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        if (head != null) {
            EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(data.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(data.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}
