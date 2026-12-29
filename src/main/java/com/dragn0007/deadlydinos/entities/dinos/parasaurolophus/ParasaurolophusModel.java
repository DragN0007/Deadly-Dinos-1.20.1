package com.dragn0007.deadlydinos.entities.dinos.parasaurolophus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class ParasaurolophusModel extends DefaultedEntityGeoModel<Parasaurolophus> {

    public ParasaurolophusModel() {
        super(new ResourceLocation(DeadlyDinos.MODID, "parasaurolophus"), true);
    }

    @Override
    public void setCustomAnimations(Parasaurolophus animatable, long instanceId, AnimationState<Parasaurolophus> animationState) {
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tail(this, animationState, animatable);
    }


    public enum FemaleVariant {
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/female_blue.png")),
        CREAM(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/female_cream.png")),
        LIGHT_BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/female_light_blue.png")),
        PERIDOT(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/female_peridot.png")),
        PURPLE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/female_purple.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/female_red.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/male_blue.png")),
        CREAM(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/male_cream.png")),
        LIGHT_BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/male_light_blue.png")),
        PERIDOT(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/male_peridot.png")),
        PURPLE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/male_purple.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/parasaurolophus/male_red.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/parasaurolophus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/parasaurolophus.animation.json");

    @Override
    public ResourceLocation getModelResource(Parasaurolophus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Parasaurolophus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Parasaurolophus animatable) {return ANIMATION;}
}

