package com.dragn0007.deadlydinos.entities.dinos.yutyrannus;

import com.dragn0007.deadlydinos.client.DinoEyesLayer;
import com.dragn0007.deadlydinos.entities.reins.ReinsRenderHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class YutyrannusRender extends GeoEntityRenderer<Yutyrannus> {
    public YutyrannusRender(EntityRendererProvider.Context renderManager) {
        super(renderManager, new YutyrannusModel());
        this.addRenderLayer(DinoEyesLayer.predator(this, "yutyrannus"));
        this.addRenderLayer(new YutyrannusRenderLayer(this));
    }

    @Override
    public void preRender(PoseStack poseStack, Yutyrannus entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if(entity.isBaby()) poseStack.scale(0.3F, 0.3F, 0.3F);
        else poseStack.scale(1.0F, 1.0F, 1.0F);

        if (!entity.isBaby()) {
            if (entity.hasChest()) model.getBone("saddlebags").ifPresent(b -> b.setHidden(false));
            else model.getBone("saddlebags").ifPresent(b -> b.setHidden(true));

            if (entity.isWearingArmor()) model.getBone("bedroll").ifPresent(b -> b.setHidden(false));
            else model.getBone("bedroll").ifPresent(b -> b.setHidden(true));

            if (entity.isSaddled()) {
                model.getBone("saddle").ifPresent(b -> b.setHidden(false));
                model.getBone("reins").ifPresent(b -> b.setHidden(false));
            } else {
                model.getBone("saddle").ifPresent(b -> b.setHidden(true));
                model.getBone("reins").ifPresent(b -> b.setHidden(true));
            }
        }

        ReinsRenderHelper.apply(model, animatable, isReRender);
        super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
    }
}


