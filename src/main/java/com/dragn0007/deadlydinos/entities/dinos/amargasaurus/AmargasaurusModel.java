package com.dragn0007.deadlydinos.entities.dinos.amargasaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.Tags;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

;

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
        SILVER("silver.png", 0.90, BiomeTags.IS_HILL),
        BLUE("blue.png", 0.90, Tags.Biomes.IS_WET),
        PURPLE("purple.png", 0.90, Tags.Biomes.IS_COLD),
        IVORY("ivory.png", 0.90, Tags.Biomes.IS_SANDY),
        HONEYED("honeyed.png",0.50, BiomeTags.IS_FOREST),
        MELANISTIC("melanistic.png", 0.02, BiomeTags.IS_OVERWORLD),
        ALBINO("albino.png", 0.02, BiomeTags.IS_OVERWORLD);

        private final ResourceLocation male;
        private final ResourceLocation female;
        private final double rarity;
        private final TagKey<Biome> biome;
        Variant(String name, double rarity, TagKey<Biome> biome) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/amargasaurus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/amargasaurus/female/" + name);
            this.rarity = rarity;
            this.biome = biome;
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public double getRarity() {return rarity;}
        public TagKey<Biome> getBiome() {return biome;}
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

