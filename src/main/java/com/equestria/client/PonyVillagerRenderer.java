package com.equestria.client;

import com.equestria.entity.PonyVillager;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class PonyVillagerRenderer extends GeoEntityRenderer<PonyVillager> {
    public PonyVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new PonyVillagerModel());
        this.shadowRadius = 0.5F;
    }

    @Override
    public void render(PonyVillager entity, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        float scale = 0.75F * (entity.isBaby() ? 0.6F : 1.0F);
        poseStack.scale(scale, scale, scale);
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        poseStack.popPose();
    }
}
