package com.dragn0007.deadlydinos.entities.dinos.velociraptor;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class VelociraptorModel extends DefaultedEntityGeoModel<Velociraptor> {
    public VelociraptorModel() {super(new ResourceLocation(DeadlyDinos.MODID, "velociraptor"), true);}

    @Override
    public void setCustomAnimations(Velociraptor animatable, long instanceId, AnimationState<Velociraptor> animationState) {
        if (animatable.isRidingShoulder()) return;
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/female_red.png")),
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/female_blue.png")),
        SILVER(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/female_silver.png")),
        CREAM(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/female_cream.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        RED(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/male_red.png")),
        BLUE(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/male_blue.png")),
        SILVER(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/male_silver.png")),
        CREAM(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/velociraptor/male_cream.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/velociraptor.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/velociraptor.animation.json");

    @Override
    public ResourceLocation getModelResource(Velociraptor object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Velociraptor object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Velociraptor animatable) {return ANIMATION;}
}

