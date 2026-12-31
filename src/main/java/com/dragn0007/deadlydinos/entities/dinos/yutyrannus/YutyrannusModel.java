package com.dragn0007.deadlydinos.entities.dinos.yutyrannus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.Tags;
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
        BLACK("black.png", 0.90, Tags.Biomes.IS_MOUNTAIN),
        WHITE("white.png", 0.90, Tags.Biomes.IS_COLD_OVERWORLD),
        PURPLE("purple.png", 0.90, Tags.Biomes.IS_CONIFEROUS),
        BLUE("blue.png", 0.90, Tags.Biomes.IS_WET),
        GRACKLE("grackle.png", 0.50, Tags.Biomes.IS_CONIFEROUS),
        MELANISTIC("melanistic.png", 0.02, BiomeTags.IS_OVERWORLD),
        ALBINO("albino.png", 0.02, BiomeTags.IS_OVERWORLD);

        private final ResourceLocation male;
        private final ResourceLocation female;
        private final double rarity;
        private final TagKey<Biome> biome;
        Variant(String name, double rarity, TagKey<Biome> biome) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/yutyrannus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/yutyrannus/female/" + name);
            this.rarity = rarity;
            this.biome = biome;
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public double getRarity() {return rarity;}
        public TagKey<Biome> getBiome() {return biome;}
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

