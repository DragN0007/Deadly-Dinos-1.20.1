package com.dragn0007.deadlydinos.entities.dinos.yutyrannus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class YutyrannusModel extends DefaultedEntityGeoModel<Yutyrannus> {
    public YutyrannusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "yutyrannus"), true);}

    @Override
    public void setCustomAnimations(Yutyrannus animatable, long instanceId, AnimationState<Yutyrannus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        BLACK("black.png"),
        WHITE("white.png"),
        PURPLE("purple.png"),
        BLUE("blue.png"),
        MELANISTIC("melanistic.png"),
        ALBINO("albino.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/yutyrannus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/yutyrannus/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/yutyrannus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/yutyrannus.animation.json");

    @Override
    public ResourceLocation getModelResource(Yutyrannus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Yutyrannus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Yutyrannus animatable) {return ANIMATION;}
}

