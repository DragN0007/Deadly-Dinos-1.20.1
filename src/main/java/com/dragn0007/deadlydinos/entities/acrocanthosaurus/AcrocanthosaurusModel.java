package com.dragn0007.deadlydinos.entities.acrocanthosaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class AcrocanthosaurusModel extends DefaultedEntityGeoModel<Acrocanthosaurus> {
    public AcrocanthosaurusModel() {super(new ResourceLocation(DeadlyDinos.MODID, "acrocanthosaurus"), true);}

    @Override
    public void setCustomAnimations(Acrocanthosaurus animatable, long instanceId, AnimationState<Acrocanthosaurus> animationState) {
        CoreGeoBone neck = getAnimationProcessor().getBone("neck");
        CoreGeoBone head = getAnimationProcessor().getBone("head");

        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (neck != null) {
            neck.setRotX(neck.getRotX() + (entityData.headPitch() * Mth.DEG_TO_RAD));
            float maxYaw = Mth.clamp(entityData.netHeadYaw(), -25.0f, 25.0f);
            neck.setRotY(neck.getRotY() + (maxYaw * Mth.DEG_TO_RAD));
        }

        if (head != null) {
            head.setRotX(head.getRotX() + (entityData.headPitch() * Mth.DEG_TO_RAD));
            float maxYaw = Mth.clamp(entityData.netHeadYaw(), -25.0f, 25.0f);
            head.setRotY(head.getRotY() + (maxYaw * Mth.DEG_TO_RAD));
        }

        Minecraft mc = Minecraft.getInstance();
        float partialTick = mc.getPartialTick();
        CoreGeoBone tail1 = getAnimationProcessor().getBone("tail");
        CoreGeoBone tail2 = getAnimationProcessor().getBone("tail2");
        CoreGeoBone tail3 = getAnimationProcessor().getBone("tail3");

        float target1 = tail1.getRotY();
        float target2 = tail2.getRotY();
        float target3 = tail3.getRotY();

        float prevRot = animatable.prevRot;
        float rot = Mth.rotLerp(partialTick, animatable.yBodyRotO, animatable.yBodyRot);
        float rotDiff = Mth.degreesDifference(prevRot, rot);

        float amt = rotDiff / 3 * Mth.DEG_TO_RAD;

        float amt1 = Mth.clamp(amt + animatable.prevYRot1, -20 * Mth.DEG_TO_RAD, 20 * Mth.DEG_TO_RAD);
        float amt2 = Mth.clamp(amt + animatable.prevYRot2, -20 * Mth.DEG_TO_RAD, 20 * Mth.DEG_TO_RAD);
        float amt3 = Mth.clamp(amt + animatable.prevYRot3, -20 * Mth.DEG_TO_RAD, 20 * Mth.DEG_TO_RAD);

        float step1 = (target1 - animatable.prevYRot1) / 40 * partialTick;
        float step2 = (target2 - animatable.prevYRot2) / 40 * partialTick;
        float step3 = (target3 - animatable.prevYRot3) / 40 * partialTick;

        tail1.setRotY(amt1 + step1);
        tail2.setRotY(amt2 + step2);
        tail3.setRotY(amt3 + step3);

        animatable.prevRot = rot;
        animatable.prevYRot1 = tail1.getRotY();
        animatable.prevYRot2 = tail2.getRotY();
        animatable.prevYRot3 = tail3.getRotY();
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

