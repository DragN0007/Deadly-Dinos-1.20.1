package com.dragn0007.deadlydinos.entities.dinos.ceratosaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class CeratosaurusModel extends DefaultedEntityGeoModel<Ceratosaurus> {
    public CeratosaurusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "ceratosaurus"), true);}

    @Override
    public void setCustomAnimations(Ceratosaurus animatable, long instanceId, AnimationState<Ceratosaurus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_brown.png")),
        LILAC(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_lilac.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_mahogany.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_tan.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_brown.png")),
        LILAC(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_lilac.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_mahogany.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male_tan.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/ceratosaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/ceratosaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Ceratosaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Ceratosaurus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Ceratosaurus animatable) {return ANIMATION;}
}

