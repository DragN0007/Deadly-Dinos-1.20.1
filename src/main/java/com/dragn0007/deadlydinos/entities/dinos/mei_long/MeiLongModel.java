package com.dragn0007.deadlydinos.entities.dinos.mei_long;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class MeiLongModel extends DefaultedEntityGeoModel<MeiLong> {
    public MeiLongModel() {super(new ResourceLocation(DeadlyDinos.MODID, "mei_long"), true);}

    @Override
    public void setCustomAnimations(MeiLong animatable, long instanceId, AnimationState<MeiLong> animationState) {
        if (animatable.isRidingShoulder()) return;
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/female_red.png")),
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/female_brown.png")),
        BLACK(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/female_black.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/female_mahogany.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/male_red.png")),
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/male_brown.png")),
        BLACK(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/male_black.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/mei_long/male_mahogany.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/mei_long.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/mei_long.animation.json");

    @Override
    public ResourceLocation getModelResource(MeiLong object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(MeiLong object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(MeiLong animatable) {return ANIMATION;}
}

