package com.dragn0007.deadlydinos.entities.dinos.triceratops;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class TriceratopsModel extends DefaultedEntityGeoModel<Triceratops> {
    public TriceratopsModel() {super(new ResourceLocation(DeadlyDinos.MODID, "triceratops"), true);}

    @Override
    public void setCustomAnimations(Triceratops animatable, long instanceId, AnimationState<Triceratops> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }


    public enum FemaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/female_brown.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/female_mahogany.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/female_red.png")),
        RUST(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/female_rust.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/male_brown.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/male_mahogany.png")),
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/male_red.png")),
        RUST(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/triceratops/male_rust.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}}

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/triceratops.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/triceratops.animation.json");

    @Override
    public ResourceLocation getModelResource(Triceratops object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Triceratops object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Triceratops animatable) {return ANIMATION;}
}

