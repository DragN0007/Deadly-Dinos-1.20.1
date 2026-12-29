package com.dragn0007.deadlydinos.entities.dinos.gryposaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class GryposaurusModel extends DefaultedEntityGeoModel<Gryposaurus> {

    public GryposaurusModel() {
        super(new ResourceLocation(DeadlyDinos.MODID, "gryposaurus"), true);
    }

    @Override
    public void setCustomAnimations(Gryposaurus animatable, long instanceId, AnimationState<Gryposaurus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }


    public enum FemaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/female_brown.png")),
        LILAC(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/female_lilac.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/female_mahogany.png")),
        PURPLE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/female_purple.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        BROWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/male_brown.png")),
        LILAC(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/male_lilac.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/male_mahogany.png")),
        PURPLE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/gryposaurus/male_purple.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/gryposaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/gryposaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Gryposaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Gryposaurus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Gryposaurus animatable) {return ANIMATION;}
}

