package com.dragn0007.deadlydinos.entities.dinos.spinosaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class SpinosaurusModel extends DefaultedEntityGeoModel<Spinosaurus> {
    public SpinosaurusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "spinosaurus"), true);}

    @Override
    public void setCustomAnimations(Spinosaurus animatable, long instanceId, AnimationState<Spinosaurus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/spinosaurus/female_blue.png")),
        CINNAMON(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/spinosaurus/female_cinnamon.png")),
        SILVER(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/spinosaurus/female_silver.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/spinosaurus/male_blue.png")),
        CINNAMON(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/spinosaurus/male_cinnamon.png")),
        SILVER(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/spinosaurus/male_silver.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/spinosaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/spinosaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Spinosaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Spinosaurus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Spinosaurus animatable) {return ANIMATION;}
}

