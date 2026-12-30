package com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.anomaly;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class AnomalyAcrocanthosaurusModel extends DefaultedEntityGeoModel<AnomalyAcrocanthosaurus> {
    public AnomalyAcrocanthosaurusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "acrocanthosaurus_anomaly"), true);}

    @Override
    public void setCustomAnimations(AnomalyAcrocanthosaurus animatable, long instanceId, AnimationState<AnomalyAcrocanthosaurus> animationState) {
        DinoLook.head(this, animationState, "neck", "head");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        ANOMALY("anomaly.png");

        private final ResourceLocation male;
        private final ResourceLocation female;
        Variant(String name) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/acrocanthosaurus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/acrocanthosaurus/female/" + name);
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/anomaly_acrocanthosaurus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/acrocanthosaurus.animation.json");

    @Override
    public ResourceLocation getModelResource(AnomalyAcrocanthosaurus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(AnomalyAcrocanthosaurus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(AnomalyAcrocanthosaurus animatable) {return ANIMATION;}
}

