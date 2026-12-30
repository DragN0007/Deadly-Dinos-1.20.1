package com.dragn0007.deadlydinos.entities.dinos.oviraptor;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class OviraptorModel extends DefaultedEntityGeoModel<Oviraptor> {
    public OviraptorModel() {super(new ResourceLocation(DeadlyDinos.MODID, "oviraptor"), true);}

    @Override
    public void setCustomAnimations(Oviraptor animatable, long instanceId, AnimationState<Oviraptor> animationState) {
        if (animatable.isRidingShoulder()) return;
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/female_red.png")),
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/female_blue.png")),
        GREEN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/female_green.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/female_mahogany.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/male_red.png")),
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/male_blue.png")),
        GREEN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/male_green.png")),
        MAHOGANY(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/oviraptor/male_mahogany.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/oviraptor.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/oviraptor.animation.json");

    @Override
    public ResourceLocation getModelResource(Oviraptor object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Oviraptor object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Oviraptor animatable) {return ANIMATION;}
}

