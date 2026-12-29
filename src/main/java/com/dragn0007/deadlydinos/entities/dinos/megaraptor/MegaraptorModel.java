package com.dragn0007.deadlydinos.entities.dinos.megaraptor;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class MegaraptorModel extends DefaultedEntityGeoModel<Megaraptor> {
    public MegaraptorModel() {super(new ResourceLocation(DeadlyDinos.MODID, "megaraptor"), true);}

    @Override
    public void setCustomAnimations(Megaraptor animatable, long instanceId, AnimationState<Megaraptor> animationState) {
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        DARK_OAK(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/megaraptor/female_dark_oak.png")),
        BIRCH(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/megaraptor/female_birch.png")),
        MANGROVE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/megaraptor/female_mangrove.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        DARK_OAK(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/megaraptor/male_dark_oak.png")),
        BIRCH(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/megaraptor/male_birch.png")),
        MANGROVE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/megaraptor/male_mangrove.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/megaraptor.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/megaraptor.animation.json");

    @Override
    public ResourceLocation getModelResource(Megaraptor object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Megaraptor object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Megaraptor animatable) {return ANIMATION;}
}

