package com.dragn0007.deadlydinos.entities.dinos.utahraptor;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class UtahraptorModel extends DefaultedEntityGeoModel<Utahraptor> {
    public UtahraptorModel() {super(new ResourceLocation(DeadlyDinos.MODID, "utahraptor"), true);}

    @Override
    public void setCustomAnimations(Utahraptor animatable, long instanceId, AnimationState<Utahraptor> animationState) {
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        RED("red.png"),
        BLUE("blue.png"),
        GREEN("green.png"),
        PLUM("plum.png"),
        GRACKLE("plum.png"),
        MELANISTIC("melanistic.png"),
        ALBINO("albino.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/utahraptor/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/utahraptor/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/utahraptor.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/utahraptor.animation.json");

    @Override
    public ResourceLocation getModelResource(Utahraptor object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Utahraptor object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Utahraptor animatable) {return ANIMATION;}
}

