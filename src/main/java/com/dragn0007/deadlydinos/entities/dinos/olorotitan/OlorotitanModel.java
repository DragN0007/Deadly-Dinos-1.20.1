package com.dragn0007.deadlydinos.entities.dinos.olorotitan;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class OlorotitanModel extends DefaultedEntityGeoModel<Olorotitan> {

    public OlorotitanModel() {
        super(new ResourceLocation(DeadlyDinos.MODID, "olorotitan"), true);
    }

    @Override
    public void setCustomAnimations(Olorotitan animatable, long instanceId, AnimationState<Olorotitan> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }


    public enum FemaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/female_brown.png")),
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/female_blue.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/female_red.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/female_tan.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/male_brown.png")),
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/male_blue.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/male_red.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/olorotitan/male_tan.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/olorotitan.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/olorotitan.animation.json");

    @Override
    public ResourceLocation getModelResource(Olorotitan object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Olorotitan object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Olorotitan animatable) {return ANIMATION;}
}

