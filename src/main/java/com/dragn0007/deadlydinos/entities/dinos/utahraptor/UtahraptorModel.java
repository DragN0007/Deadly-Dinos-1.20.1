package com.dragn0007.deadlydinos.entities.dinos.utahraptor;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.DinoLook;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.Tags;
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
        RED("red.png", 0.90, Tags.Biomes.IS_DRY_OVERWORLD),
        BLUE("blue.png", 0.90, Tags.Biomes.IS_WET),
        GREEN("green.png", 0.90, Tags.Biomes.IS_DENSE),
        PLUM("plum.png", 0.90, BiomeTags.IS_BADLANDS),
        GRACKLE("grackle.png", 0.50, Tags.Biomes.IS_CONIFEROUS),
        MELANISTIC("melanistic.png", 0.02, BiomeTags.IS_OVERWORLD),
        ALBINO("albino.png", 0.02, BiomeTags.IS_OVERWORLD);

        private final ResourceLocation male;
        private final ResourceLocation female;
        private final double rarity;
        private final TagKey<Biome> biome;
        Variant(String name, double rarity, TagKey<Biome> biome) {
            this.male = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/utahraptor/male/" + name);
            this.female = new ResourceLocation(DeadlyDinos.MODID, "textures/entity/utahraptor/female/" + name);
            this.rarity = rarity;
            this.biome = biome;
        }
        public ResourceLocation getGenderLoc(boolean isMale) {return isMale ? male : female;}
        public double getRarity() {return rarity;}
        public TagKey<Biome> getBiome() {return biome;}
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

