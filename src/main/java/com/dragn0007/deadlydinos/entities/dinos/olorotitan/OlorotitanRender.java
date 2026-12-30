package com.dragn0007.deadlydinos.entities.dinos.olorotitan;

import com.dragn0007.deadlydinos.entities.reins.ReinsRenderHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class OlorotitanRender extends GeoEntityRenderer<Olorotitan> {
    public OlorotitanRender(EntityRendererProvider.Context renderManager) {
        super(renderManager, new OlorotitanModel());
        //this.addRenderLayer(DinoEyesLayer.prey(this, "olorotitan"));
        this.addRenderLayer(new OlorotitanTackLayer(this));
    }

    @Override
    public void preRender(PoseStack poseStack, Olorotitan entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if(entity.isBaby()) poseStack.scale(0.3F, 0.3F, 0.3F);

        if (!entity.isBaby()) {
            if (entity.hasChest()) {
                model.getBone("saddlebags").ifPresent(b -> b.setHidden(false));
            } else {
                model.getBone("saddlebags").ifPresent(b -> b.setHidden(true));
            }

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


