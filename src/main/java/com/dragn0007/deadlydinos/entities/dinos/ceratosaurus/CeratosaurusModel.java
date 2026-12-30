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
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        BROWN("brown.png"),
        LILAC("lilac.png"),
        MAHOGANY("mahogany.png"),
        SILVER("silver.png"),
        TAN("tan.png"),
        MELANISTIC("melanistic.png"),
        ALBINO("albino.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/ceratosaurus/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/ceratosaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/ceratosaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Ceratosaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Ceratosaurus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Ceratosaurus animatable) {return ANIMATION;}
}

