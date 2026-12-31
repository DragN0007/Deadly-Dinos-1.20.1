package com.dragn0007.deadlydinos.entities.dinos.diplodocus;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.Tags;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class DiplodocusModel extends DefaultedEntityGeoModel<Diplodocus> {

    public DiplodocusModel() {
        super(new ResourceLocation(DeadlyDinos.MODID, "diplodocus"), true);
    }

    @Override
    public void setCustomAnimations(Diplodocus animatable, long instanceId, AnimationState<Diplodocus> animationState) {
        DinoLook.head(this, animationState, "neck");
        DinoLook.tailSwing(this, animatable, animatable.tailSwing);
    }

    public enum Variant {
        BROWN("brown.png", 0.90, BiomeTags.IS_BADLANDS),
        BLUE("blue.png", 0.90, Tags.Biomes.IS_WET),
        CHOCOLATE("chocolate.png", 0.90, Tags.Biomes.IS_DENSE),
        MAHOGANY("mahogany.png", 0.90, Tags.Biomes.IS_HOT_OVERWORLD),
        RED("red.png", 0.90, BiomeTags.IS_SAVANNA),
        STONE("stone.png", 0.90, BiomeTags.IS_HILL),
        MELANISTIC("melanistic.png", 0.02, BiomeTags.IS_OVERWORLD),
        ALBINO("albino.png", 0.02, BiomeTags.IS_OVERWORLD);

        private final ResourceLocation male;
        private final ResourceLocation female;
        private final double rarity;
        private final TagKey<Biome> biome;
        Variant(String name, double rarity, TagKey<Biome> biome) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/diplodocus/female/" + name);
            this.rarity = rarity;
            this.biome = biome;
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public double getRarity() {return rarity;}
        public TagKey<Biome> getBiome() {return biome;}
        public static Variant variantFromOrdinal(int variant) {return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = new ResourceLocation(DeadlyDinos.MODID, "geo/diplodocus.geo.json");
    public static final ResourceLocation ANIMATION = new ResourceLocation(DeadlyDinos.MODID, "animations/diplodocus.animation.json");

    @Override
    public ResourceLocation getModelResource(Diplodocus object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(Diplodocus object) {
        return Variant.variantFromOrdinal(object.getVariant()).getGenderLoc(object.isMale());
    }

    @Override
    public ResourceLocation getAnimationResource(Diplodocus animatable) {return ANIMATION;}
}

