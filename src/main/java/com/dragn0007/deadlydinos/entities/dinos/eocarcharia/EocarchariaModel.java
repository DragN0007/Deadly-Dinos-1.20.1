package com.dragn0007.deadlydinos.entities.dinos.eocarcharia;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class EocarchariaModel extends DefaultedEntityGeoModel<Eocarcharia> {
    public EocarchariaModel() {super(new ResourceLocation(DeadlyDinos.MODID, "eocarcharia"), true);}

    @Override
    public void setCustomAnimations(Eocarcharia animatable, long instanceId, AnimationState<Eocarcharia> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        BLUE("blue.png"), //common
        LILAC("lilac.png"), //common
        SEAL("seal.png"), //common
        TAN("tan.png"), //common
        PIGEON("pigeon.png"), //uncommon
        GULL("gull.png"), //uncommon
        MELANISTIC("melanistic.png"), //rare
        ALBINO("albino.png"); //rare

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/eocarcharia/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/eocarcharia/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/eocarcharia.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/eocarcharia.animation.json");

    @Override
    public ResourceLocation getModelResource(Eocarcharia object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Eocarcharia object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Eocarcharia animatable) {return ANIMATION;}
}

