package com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class AcrocanthosaurusModel extends DefaultedEntityGeoModel<Acrocanthosaurus> {
    public AcrocanthosaurusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "acrocanthosaurus"), true);}

    @Override
    public void setCustomAnimations(Acrocanthosaurus animatable, long instanceId, AnimationState<Acrocanthosaurus> animationState) {
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        BLACK("black.png"),
        BROWN("brown.png"),
        BLUE("blue.png"),
        STONE("stone.png"),
        MELANISTIC("melanistic.png"),
        ALBINO("albino.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/acrocanthosaurus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/acrocanthosaurus/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/acrocanthosaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/acrocanthosaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Acrocanthosaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Acrocanthosaurus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Acrocanthosaurus animatable) {return ANIMATION;}
}

