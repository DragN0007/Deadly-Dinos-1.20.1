package com.dragn0007.deadlydinos.entities.dinos.amargasaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class AmargasaurusModel extends DefaultedEntityGeoModel<Amargasaurus> {

    public AmargasaurusModel() {
        super(new ResourceLocation(DeadlyDinos.MODID, "amargasaurus"), true);
    }

    @Override
    public void setCustomAnimations(Amargasaurus animatable, long instanceId, AnimationState<Amargasaurus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);

        CoreGeoBone row_1 = getAnimationProcessor().getBone("spikes_row_1");
        CoreGeoBone row_2 = getAnimationProcessor().getBone("spikes_row_2");
        CoreGeoBone row_3 = getAnimationProcessor().getBone("spikes_row_3");
        CoreGeoBone row_4 = getAnimationProcessor().getBone("spikes_row_4");
        CoreGeoBone row_5 = getAnimationProcessor().getBone("spikes_row_5");

        if (animatable.isInOffensive()) {
            row_1.setRotX(-94.5F);
            row_2.setRotX(-94.5F);
            row_3.setRotX(-94.5F);
            row_4.setRotX(-94.5F);
            row_5.setRotX(-94.5F);
        } else if (animatable.isInDefensive()) {
            row_1.setRotX(32);
            row_2.setRotX(32);
            row_3.setRotX(32);
            row_4.setRotX(32);
            row_5.setRotX(32);
        } else {
            row_1.setRotX(0);
            row_2.setRotX(0);
            row_3.setRotX(0);
            row_4.setRotX(0);
            row_5.setRotX(0);
        }
    }

    public enum Variant {
        SILVER("silver.png"),
        BLUE("blue.png"),
        PURPLE("purple.png"),
        IVORY("ivory.png"),
        HONEYED("honeyed.png"),
        MELANISTIC("melanistic.png"),
        ALBINO("albino.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/amargasaurus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/amargasaurus/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/amargasaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/amargasaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(Amargasaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Amargasaurus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Amargasaurus animatable) {return ANIMATION;}
}

