package com.dragn0007.deadlydinos.entities.yutyrannus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.util.DeadlyDinosClientConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

@OnlyIn(Dist.CLIENT)
public class YutyrannusRenderLayer extends GeoRenderLayer<Yutyrannus> {
    public YutyrannusRenderLayer(GeoRenderer<Yutyrannus> entityRendererIn) {super(entityRendererIn);}

    @Override
    public void render(PoseStack poseStack, Yutyrannus animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        ResourceLocation resourceLocation;
        if (DeadlyDinosClientConfig.PRED_EYE_EMISSION.get() && (animatable.level().getDayTime() > 13000 && animatable.level().getDayTime() < 23000)) {
            resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/glowmask/yutyrannus.png");
            RenderType type = RenderType.eyes(resourceLocation);
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack, bufferSource, animatable, type, bufferSource.getBuffer(type),
                    partialTick, 15728880, OverlayTexture.NO_OVERLAY,
                    1.0F, 1.0F, 1.0F, 1.0F
            );
        }

        if (animatable.isSaddled() || animatable.hasChest()) {
            resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/yutyrannus/tack/saddle.png");
        } else return;

        RenderType renderType1 = RenderType.entityCutout(resourceLocation);
        getRenderer().reRender(
                getDefaultBakedModel(animatable), poseStack, bufferSource,
                animatable, renderType1, bufferSource.getBuffer(renderType1),
                partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F
        );
    }
}
