package com.dragn0007.deadlydinos.entities.dinos.diplodocus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class DiplodocusModel extends DefaultedEntityGeoModel<Diplodocus> {

    public DiplodocusModel() {
        super(new ResourceLocation(DeadlyDinos.MODID, "diplodocus"), true);
    }

    @Override
    public void setCustomAnimations(Diplodocus animatable, long instanceId, AnimationState<Diplodocus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }


    public enum FemaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/female_brown.png")),
        CHOCOLATE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/female_chocolate.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/female_red.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/female_mahogany.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/male_brown.png")),
        CHOCOLATE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/male_chocolate.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/male_red.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/male_mahogany.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/diplodocus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/diplodocus.animation.json");

    @Override
    public ResourceLocation getModelResource(Diplodocus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Diplodocus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Diplodocus animatable) {return ANIMATION;}
}

