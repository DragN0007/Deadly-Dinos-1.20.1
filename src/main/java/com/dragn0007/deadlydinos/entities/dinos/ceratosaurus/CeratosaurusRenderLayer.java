package com.dragn0007.deadlydinos.entities.dinos.ceratosaurus;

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
public class CeratosaurusRenderLayer extends GeoRenderLayer<Ceratosaurus> {
    public CeratosaurusRenderLayer(GeoRenderer<Ceratosaurus> entityRendererIn) {super(entityRendererIn);}

    @Override
    public void render(PoseStack poseStack, Ceratosaurus animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        ResourceLocation resourceLocation;

        if (animatable.isHaltered()) {
            if (DeadlyDinosClientConfig.ALTERNATIVE_HALTER.get())
                resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/tack/halter.png");
            else resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/tack/muzzle_halter.png");

            RenderType renderType1 = RenderType.entityCutout(resourceLocation);
            getRenderer().reRender(
                    getDefaultBakedModel(animatable), poseStack, bufferSource,
                    animatable, renderType1, bufferSource.getBuffer(renderType1),
                    partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1.0F, 1.0F, 1.0F, 1.0F
            );
        }

        if (animatable.isSaddled() || animatable.hasChest()) {
            resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/tack/saddle.png");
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
