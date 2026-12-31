package com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.Tags;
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
        BLACK("black.png", 0.90, Tags.Biomes.IS_PLAINS),
        BROWN("brown.png", 0.90, BiomeTags.IS_SAVANNA),
        BLUE("blue.png", 0.90, Tags.Biomes.IS_WET),
        STONE("stone.png", 0.90, BiomeTags.IS_HILL),
        MELANISTIC("melanistic.png", 0.02, BiomeTags.IS_OVERWORLD),
        ALBINO("albino.png", 0.02, BiomeTags.IS_OVERWORLD);

        private final ResourceLocation male;
        private final ResourceLocation female;
        private final double rarity;
        private final TagKey<Biome> biome;
        Variant(String name, double rarity, TagKey<Biome> biome) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/acrocanthosaurus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/acrocanthosaurus/female/" + name);
            this.rarity = rarity;
            this.biome = biome;
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public double getRarity() {return rarity;}
        public TagKey<Biome> getBiome() {return biome;}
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

