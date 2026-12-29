package com.dragn0007.deadlydinos.entities.dinos.tarbosaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class TarbosaurusModel extends DefaultedEntityGeoModel<Tarbosaurus> {
    public TarbosaurusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "tarbosaurus"), true);}

    @Override
    public void setCustomAnimations(Tarbosaurus animatable, long instanceId, AnimationState<Tarbosaurus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tail(this, animationState, animatable);
    }

    public enum FemaleVariant {
        FAWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/female_fawn.png")),
        GOLD(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/female_gold.png")),
        RUST(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/female_rust.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/female_tan.png"));
        public final ResourceLocation resourceLocation;
        FemaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static FemaleVariant variantFromOrdinal(int variant) { return FemaleVariant.values()[variant % FemaleVariant.values().length];}
    }

    public enum MaleVariant {
        FAWN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/male_fawn.png")),
        GOLD(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/male_gold.png")),
        RUST(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/male_rust.png")),
        TAN(new ResourceLocation(DeadlyDinos.MODID, "textures/entity/tarbosaurus/male_tan.png"));
        public final ResourceLocation resourceLocation;
        MaleVariant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static MaleVariant variantFromOrdinal(int variant) { return MaleVariant.values()[variant % MaleVariant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/tarbosaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/tarbosaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Tarbosaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Tarbosaurus object) {
        if (object.isFemale()) return object.getFemaleTextureLocation();
        else if (object.isMale()) return object.getMaleTextureLocation();
        else return object.getFemaleTextureLocation();
    }

    @Override
    public ResourceLocation getAnimationResource(Tarbosaurus animatable) {return ANIMATION;}
}

