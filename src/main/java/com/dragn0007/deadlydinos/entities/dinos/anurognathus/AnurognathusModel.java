package com.dragn0007.deadlydinos.entities.dinos.anurognathus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class AnurognathusModel extends DefaultedEntityGeoModel<Anurognathus> {
    public AnurognathusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "anurognathus"), true);}

    @Override
    public void setCustomAnimations(Anurognathus animatable, long instanceId, AnimationState<Anurognathus> animationState) {
        if (animatable.isRidingShoulder()) return;
        DinoLook.head(this, animationState, "neck", "head");
    }

    public enum FemaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/female_red.png")),
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/female_brown.png")),
        SILVER(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/female_silver.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/female_tan.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/male_red.png")),
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/male_brown.png")),
        SILVER(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/male_silver.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/male_tan.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/anurognathus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/anurognathus.animation.json");

    @Override
    public ResourceLocation getModelResource(Anurognathus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Anurognathus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Anurognathus animatable) {return ANIMATION;}
}

