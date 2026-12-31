package com.dragn0007.deadlydinos.entities.dinos.eocarcharia;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.Tags;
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
        BLUE("blue.png", 0.90, Tags.Biomes.IS_WET),
        LILAC("lilac.png", 0.90, BiomeTags.IS_HILL),
        SEAL("seal.png", 0.90, Tags.Biomes.IS_DENSE),
        TAN("tan.png", 0.90, BiomeTags.IS_SAVANNA),
        PIGEON("pigeon.png", 0.50, BiomeTags.IS_TAIGA),
        GULL("gull.png", 0.50, BiomeTags.IS_BEACH),
        MELANISTIC("melanistic.png", 0.02, BiomeTags.IS_OVERWORLD),
        ALBINO("albino.png", 0.02, BiomeTags.IS_OVERWORLD);

        private final ResourceLocation male;
        private final ResourceLocation female;
        private final double rarity;
        private final TagKey<Biome> biome;
        Variant(String name, double rarity, TagKey<Biome> biome) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/eocarcharia/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/eocarcharia/female/" + name);
            this.rarity = rarity;
            this.biome = biome;
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public double getRarity() {return rarity;}
        public TagKey<Biome> getBiome() {return biome;}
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

