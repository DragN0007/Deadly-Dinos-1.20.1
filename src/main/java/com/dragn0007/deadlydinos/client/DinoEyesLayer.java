package com.dragn0007.deadlydinos.client;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.util.DeadlyDinosClientConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeConfigSpec;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import javax.annotation.Nullable;

// Glowing eyes at night, shared by every dino; the texture is textures/entity/<folder>/eyes.png.
// Carnivores and herbivores each have their own client config option (Predator / Prey Eye Emission).
// A dino whose eyes.png hasn't been drawn yet is skipped, so the layer can be added before the texture exists.
@OnlyIn(Dist.CLIENT)
public class DinoEyesLayer<T extends Entity & GeoAnimatable> extends GeoRenderLayer<T> {

    private final ResourceLocation texture;
    private final ForgeConfigSpec.BooleanValue enabled;
    @Nullable
    private Boolean textureExists;

    private DinoEyesLayer(GeoRenderer<T> renderer, String folder, ForgeConfigSpec.BooleanValue enabled) {
        super(renderer);
        this.texture = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/" + folder + "/eyes.png");
        this.enabled = enabled;
    }

    public static <T extends Entity & GeoAnimatable> DinoEyesLayer<T> predator(GeoRenderer<T> renderer, String folder) {
        return new DinoEyesLayer<>(renderer, folder, DeadlyDinosClientConfig.PRED_EYE_EMISSION);
    }

    public static <T extends Entity & GeoAnimatable> DinoEyesLayer<T> prey(GeoRenderer<T> renderer, String folder) {
        return new DinoEyesLayer<>(renderer, folder, DeadlyDinosClientConfig.PREY_EYE_EMISSION);
    }

    // night = 13000 to 23000 of each 24000 tick day (day time continues to count up across days)
    public static boolean isNight(Level level) {
        long time = level.getDayTime() % 24000L;
        return time > 13000 && time < 23000;
    }

    @Override
    public void render(PoseStack poseStack, T animatable, BakedGeoModel bakeModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        if (!this.enabled.get() || !isNight(animatable.level()) || !this.hasTexture()) return;

        RenderType eyes = RenderType.eyes(this.texture);
        getRenderer().reRender(getDefaultBakedModel(animatable),
                poseStack, bufferSource, animatable, eyes, bufferSource.getBuffer(eyes),
                partialTick, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F);
    }

    private boolean hasTexture() {
        if (this.textureExists == null) this.textureExists = Minecraft.getInstance().getResourceManager().getResource(this.texture).isPresent();
        return this.textureExists;
    }
}
