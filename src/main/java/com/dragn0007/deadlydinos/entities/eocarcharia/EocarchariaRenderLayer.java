package com.dragn0007.deadlydinos.entities.eocarcharia;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.items.DDDItems;
import com.dragn0007.deadlydinos.util.DeadlyDinosClientConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class EocarchariaRenderLayer extends GeoRenderLayer<Eocarcharia> {
    public EocarchariaRenderLayer(GeoRenderer<Eocarcharia> entityRendererIn) {super(entityRendererIn);}

    @Override
    public void render(PoseStack poseStack, Eocarcharia animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        ResourceLocation resourceLocation;

        if (DeadlyDinosClientConfig.PRED_EYE_EMISSION.get()) {
            resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/glowmask/eocarcharia_eyes_glowmask.png");
            RenderType type = RenderType.eyes(resourceLocation);
            getRenderer().reRender(
                    getDefaultBakedModel(animatable),
                    poseStack,
                    bufferSource,
                    animatable,
                    type,
                    bufferSource.getBuffer(type),
                    partialTick,
                    15728880,
                    OverlayTexture.NO_OVERLAY,
                    1.0F, 1.0F, 1.0F, 1.0F
            );
        }

        if (animatable.isSaddled()) {
            resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/eocarcharia/tack/saddle.png");
            RenderType renderType1 = RenderType.entityCutout(resourceLocation);
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack,
                    bufferSource,
                    animatable,
                    renderType1,
                    bufferSource.getBuffer(renderType1), partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1, 1, 1, 1);
        }

        List<ItemStack> armorSlots = (List<ItemStack>) animatable.getArmorSlots();
        ItemStack armorItemStack = armorSlots.get(2);

        if(animatable.isWearingArmor() && armorItemStack.is(DDDItems.EOCARCHARIA_ARMOR.get())) {
            resourceLocation = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/eocarcharia/tack/armor.png");
            RenderType renderType1 = RenderType.entityCutout(resourceLocation);
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack,
                    bufferSource,
                    animatable,
                    renderType1,
                    bufferSource.getBuffer(renderType1), partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1, 1, 1, 1);
        }
    }
}
