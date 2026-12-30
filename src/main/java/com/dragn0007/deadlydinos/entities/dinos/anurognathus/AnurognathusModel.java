package com.dragn0007.deadlydinos.entities.dinos.anurognathus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class AnurognathusModel extends DefaultedEntityGeoModel<Anurognathus> {
    public AnurognathusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "anurognathus"), true);}

    @Override
    public void setCustomAnimations(Anurognathus animatable, long instanceId, AnimationState<Anurognathus> animationState) {
        if (animatable.isRidingShoulder()) return;
        DinoLook.head(this, animationState, "neck", "head");
    }

    public enum Variant {
        SILVER("silver.png"),
        BROWN("brown.png"),
        RED("red.png"),
        TAN("tan.png"),
        MELANISTIC("melanistic.png"),
        ALBINO("albino.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/anurognathus/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/anurognathus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/anurognathus.animation.json");

    @Override
    public ResourceLocation getModelResource(Anurognathus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Anurognathus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Anurognathus animatable) {return ANIMATION;}
}

