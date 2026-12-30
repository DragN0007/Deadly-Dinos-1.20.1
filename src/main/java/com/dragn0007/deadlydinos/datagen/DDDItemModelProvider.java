package com.dragn0007.deadlydinos.datagen;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.blocks.DDDBlocks;
import com.dragn0007.deadlydinos.items.DDDItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class DDDItemModelProvider extends ItemModelProvider {
    public DDDItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DeadlyDinos.MODID, existingFileHelper);
    }

    @Override
    public void registerModels() {
        simpleItem(DDDItems.DDD_ENTITIES);
        simpleItem(DDDItems.DDD_ITEMS);
        simpleItem(DDDItems.DDD_FOOD);
        simpleItem(DDDItems.DDD_BLOCKS);
        simpleItem(DDDItems.DDD);
        simpleItem(DDDItems.BLEEDING);

        simpleSpriteBlock(DDDBlocks.CHAIN_LINK_FENCE);
        simpleSpriteBlock(DDDBlocks.HORIZONTAL_BAR_FENCE);
        simpleSpriteBlock(DDDBlocks.WIDE_BAR_FENCE);
        simpleSpriteBlock(DDDBlocks.WIRE_FENCE);
        simpleSpriteBlock(DDDBlocks.ELECTRIC_WIRE_FENCE);

        handheldItem(DDDItems.ANOMALY_BONE_SWORD);
        handheldItem(DDDItems.ANOMALY_BONE_PICKAXE);
        handheldItem(DDDItems.ANOMALY_BONE_SHOVEL);
        handheldItem(DDDItems.ANOMALY_BONE_AXE);
        handheldItem(DDDItems.ANOMALY_BONE_HOE);
        handheldItem(DDDItems.ANOMALY_BONE_DAGGER);
        handheldItem(DDDItems.BONE_SWORD);
        handheldItem(DDDItems.BONE_PICKAXE);
        handheldItem(DDDItems.BONE_SHOVEL);
        handheldItem(DDDItems.BONE_AXE);
        handheldItem(DDDItems.BONE_HOE);
        handheldItem(DDDItems.BONE_DAGGER);
        simpleItem(DDDItems.RIOT_HELMET);
        simpleItem(DDDItems.RIOT_CHESTPLATE);
        simpleItem(DDDItems.RIOT_LEGGINGS);
        simpleItem(DDDItems.RIOT_BOOTS);
        handheldItem(DDDItems.HUNTING_KNIFE);
        handheldItem(DDDItems.TACTICAL_KNIFE);
        handheldItem(DDDItems.CROWBAR);

        simpleItem(DDDItems.DINO_HALTER);
        simpleItem(DDDItems.AMARGASAURUS_SADDLE);
        simpleItem(DDDItems.CERATOSAURUS_SADDLE);
//        simpleItem(DDDItems.DIPLODOCUS_SADDLE);
        simpleItem(DDDItems.EOCARCHARIA_SADDLE);
//        simpleItem(DDDItems.GRYPOSAURUS_SADDLE);
//        simpleItem(DDDItems.OLOROTITAN_SADDLE);
//        simpleItem(DDDItems.PARASAUROLOPHUS_SADDLE);
//        simpleItem(DDDItems.TRICERATOPS_SADDLE);
        simpleItem(DDDItems.YUTYRANNUS_SADDLE);

        advancedItem(DDDItems.ACROCANTHOSAURUS_SPAWN_EGG, "acrocanthosaurus_egg");
        advancedItem(DDDItems.FERTILIZED_ACROCANTHOSAURUS_EGG, "acrocanthosaurus_egg");
        simpleItem(DDDItems.ACROCANTHOSAURUS_EGG);
        simpleItem(DDDItems.ACROCANTHOSAURUS_TROPHY);

        advancedItem(DDDItems.CERATOSAURUS_SPAWN_EGG, "ceratosaurus_egg");
        advancedItem(DDDItems.FERTILIZED_CERATOSAURUS_EGG, "ceratosaurus_egg");
        simpleItem(DDDItems.CERATOSAURUS_EGG);
        simpleItem(DDDItems.CERATOSAURUS_TROPHY);

        advancedItem(DDDItems.EOCARCHARIA_SPAWN_EGG, "eocarcharia_egg");
        advancedItem(DDDItems.FERTILIZED_EOCARCHARIA_EGG, "eocarcharia_egg");
        simpleItem(DDDItems.EOCARCHARIA_EGG);
        simpleItem(DDDItems.EOCARCHARIA_TROPHY);

        advancedItem(DDDItems.MEGARAPTOR_SPAWN_EGG, "megaraptor_egg");
        advancedItem(DDDItems.FERTILIZED_MEGARAPTOR_EGG, "megaraptor_egg");
        simpleItem(DDDItems.MEGARAPTOR_EGG);
        simpleItem(DDDItems.MEGARAPTOR_TROPHY);

        advancedItem(DDDItems.MEI_LONG_SPAWN_EGG, "mei_long_egg");
        advancedItem(DDDItems.FERTILIZED_MEI_LONG_EGG, "mei_long_egg");
        simpleItem(DDDItems.MEI_LONG_EGG);
        simpleItem(DDDItems.MEI_LONG_TROPHY);

        advancedItem(DDDItems.OVIRAPTOR_SPAWN_EGG, "oviraptor_egg");
        advancedItem(DDDItems.FERTILIZED_OVIRAPTOR_EGG, "oviraptor_egg");
        simpleItem(DDDItems.OVIRAPTOR_EGG);
        simpleItem(DDDItems.OVIRAPTOR_TROPHY);

        advancedItem(DDDItems.TARBOSAURUS_SPAWN_EGG, "tarbosaurus_egg");
        advancedItem(DDDItems.FERTILIZED_TARBOSAURUS_EGG, "tarbosaurus_egg");
        simpleItem(DDDItems.TARBOSAURUS_EGG);
        simpleItem(DDDItems.TARBOSAURUS_TROPHY);

        advancedItem(DDDItems.UTAHRAPTOR_SPAWN_EGG, "utahraptor_egg");
        advancedItem(DDDItems.FERTILIZED_UTAHRAPTOR_EGG, "utahraptor_egg");
        simpleItem(DDDItems.UTAHRAPTOR_EGG);
        simpleItem(DDDItems.UTAHRAPTOR_TROPHY);

        advancedItem(DDDItems.VELOCIRAPTOR_SPAWN_EGG, "velociraptor_egg");
        advancedItem(DDDItems.FERTILIZED_VELOCIRAPTOR_EGG, "velociraptor_egg");
        simpleItem(DDDItems.VELOCIRAPTOR_EGG);
        simpleItem(DDDItems.VELOCIRAPTOR_TROPHY);

        advancedItem(DDDItems.YUTYRANNUS_SPAWN_EGG, "yutyrannus_egg");
        advancedItem(DDDItems.FERTILIZED_YUTYRANNUS_EGG, "yutyrannus_egg");
        simpleItem(DDDItems.YUTYRANNUS_EGG);
        simpleItem(DDDItems.YUTYRANNUS_TROPHY);

        advancedItem(DDDItems.AMARGASAURUS_SPAWN_EGG, "amargasaurus_egg");
        advancedItem(DDDItems.FERTILIZED_AMARGASAURUS_EGG, "amargasaurus_egg");
        simpleItem(DDDItems.AMARGASAURUS_EGG);
        simpleItem(DDDItems.AMARGASAURUS_TROPHY);

        advancedItem(DDDItems.DIPLODOCUS_SPAWN_EGG, "diplodocus_egg");
        advancedItem(DDDItems.FERTILIZED_DIPLODOCUS_EGG, "diplodocus_egg");
        simpleItem(DDDItems.DIPLODOCUS_EGG);
        simpleItem(DDDItems.DIPLODOCUS_TROPHY);

        advancedItem(DDDItems.GRYPOSAURUS_SPAWN_EGG, "gryposaurus_egg");
        advancedItem(DDDItems.FERTILIZED_GRYPOSAURUS_EGG, "gryposaurus_egg");
        simpleItem(DDDItems.GRYPOSAURUS_EGG);
        simpleItem(DDDItems.GRYPOSAURUS_TROPHY);

        advancedItem(DDDItems.OLOROTITAN_SPAWN_EGG, "olorotitan_egg");
        advancedItem(DDDItems.FERTILIZED_OLOROTITAN_EGG, "olorotitan_egg");
        simpleItem(DDDItems.OLOROTITAN_EGG);
        simpleItem(DDDItems.OLOROTITAN_TROPHY);

        advancedItem(DDDItems.PARASAUROLOPHUS_SPAWN_EGG, "parasaurolophus_egg");
        advancedItem(DDDItems.FERTILIZED_PARASAUROLOPHUS_EGG, "parasaurolophus_egg");
        simpleItem(DDDItems.PARASAUROLOPHUS_EGG);
        simpleItem(DDDItems.PARASAUROLOPHUS_TROPHY);

        advancedItem(DDDItems.TRICERATOPS_SPAWN_EGG, "triceratops_egg");
        advancedItem(DDDItems.FERTILIZED_TRICERATOPS_EGG, "triceratops_egg");
        simpleItem(DDDItems.TRICERATOPS_EGG);
        simpleItem(DDDItems.TRICERATOPS_TROPHY);

        advancedItem(DDDItems.GIANT_CROP_SNAIL_SPAWN_EGG, "giant_crop_snail_egg");
        advancedItem(DDDItems.FERTILIZED_GIANT_CROP_SNAIL_EGG, "giant_crop_snail_egg");
        simpleItem(DDDItems.GIANT_CROP_SNAIL_EGG);

        advancedItem(DDDItems.EUPHOBERIA_SPAWN_EGG, "euphoberia_egg");
        advancedItem(DDDItems.FERTILIZED_EUPHOBERIA_EGG, "euphoberia_egg");
        simpleItem(DDDItems.EUPHOBERIA_EGG);

        advancedItem(DDDItems.MEGANEURA_SPAWN_EGG, "meganeura_egg");
        advancedItem(DDDItems.FERTILIZED_MEGANEURA_EGG, "meganeura_egg");
        simpleItem(DDDItems.MEGANEURA_EGG);

        advancedItem(DDDItems.LIBANOCULEX_SPAWN_EGG, "libanoculex_egg");
        advancedItem(DDDItems.FERTILIZED_LIBANOCULEX_EGG, "libanoculex_egg");
        simpleItem(DDDItems.LIBANOCULEX_EGG);


        advancedItem(DDDItems.ANUROGNATHUS_SPAWN_EGG, "anurognathus_egg");
        advancedItem(DDDItems.FERTILIZED_ANUROGNATHUS_EGG, "anurognathus_egg");
        simpleItem(DDDItems.ANUROGNATHUS_EGG);

        advancedItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_SPAWN_EGG, "anomaly_acrocanthosaurus_egg");

        simpleItem(DDDItems.GAUZE_WRAP);
        simpleItem(DDDItems.BUG_BITE_CREAM);
        simpleItem(DDDItems.BACTERIAL_ANTIBIOTIC);
        simpleItem(DDDItems.PARASITIC_ANTIBIOTIC);
        simpleItem(DDDItems.BIRD_FLU_SHOT);

        simpleItem(DDDItems.RAW_SMALL_MEAT);
        simpleItem(DDDItems.COOKED_SMALL_MEAT);
        simpleItem(DDDItems.RAW_MEDIUM_MEAT);
        simpleItem(DDDItems.COOKED_MEDIUM_MEAT);
        simpleItem(DDDItems.RAW_LARGE_MEAT);
        simpleItem(DDDItems.COOKED_LARGE_MEAT);

        simpleItem(DDDItems.LIBANOCULEX);
        simpleItem(DDDItems.MEGANEURA);
        simpleItem(DDDItems.EUPHOBERIA);

        simpleItem(DDDItems.LARGE_CARNIVORE_CLAW);
        simpleItem(DDDItems.LARGE_CARNIVORE_LEG);
        simpleItem(DDDItems.LARGE_CARNIVORE_RIBS);
        simpleItem(DDDItems.LARGE_CARNIVORE_SKULL);
        simpleItem(DDDItems.LARGE_CARNIVORE_SPINE);
        simpleItem(DDDItems.LARGE_CARNIVORE_TAIL);
        simpleItem(DDDItems.LARGE_CARNIVORE_TOOTH);

        simpleItem(DDDItems.MEDIUM_CARNIVORE_CLAW);
        simpleItem(DDDItems.MEDIUM_CARNIVORE_LEG);
        simpleItem(DDDItems.MEDIUM_CARNIVORE_RIBS);
        simpleItem(DDDItems.MEDIUM_CARNIVORE_SKULL);
        simpleItem(DDDItems.MEDIUM_CARNIVORE_SPINE);
        simpleItem(DDDItems.MEDIUM_CARNIVORE_TAIL);
        simpleItem(DDDItems.MEDIUM_CARNIVORE_TOOTH);
        simpleItem(DDDItems.MEDIUM_RAPTOR_CLAW);

        simpleItem(DDDItems.SMALL_CARNIVORE_CLAW);
        simpleItem(DDDItems.SMALL_CARNIVORE_LEG);
        simpleItem(DDDItems.SMALL_CARNIVORE_RIBS);
        simpleItem(DDDItems.SMALL_CARNIVORE_SKULL);
        simpleItem(DDDItems.SMALL_CARNIVORE_SPINE);
        simpleItem(DDDItems.SMALL_CARNIVORE_TAIL);
        simpleItem(DDDItems.SMALL_CARNIVORE_TOOTH);
        simpleItem(DDDItems.SMALL_RAPTOR_CLAW);

        simpleItem(DDDItems.LARGE_HERBIVORE_CLAW);
        simpleItem(DDDItems.LARGE_HERBIVORE_LEG);
        simpleItem(DDDItems.LARGE_HERBIVORE_RIBS);
        simpleItem(DDDItems.LARGE_HERBIVORE_SKULL);
        simpleItem(DDDItems.LARGE_HERBIVORE_SPINE);
        simpleItem(DDDItems.LARGE_HERBIVORE_TAIL);
        simpleItem(DDDItems.LARGE_HERBIVORE_TOOTH);

        simpleItem(DDDItems.MEDIUM_HERBIVORE_CLAW);
        simpleItem(DDDItems.MEDIUM_HERBIVORE_LEG);
        simpleItem(DDDItems.MEDIUM_HERBIVORE_RIBS);
        simpleItem(DDDItems.MEDIUM_HERBIVORE_SKULL);
        simpleItem(DDDItems.MEDIUM_HERBIVORE_SPINE);
        simpleItem(DDDItems.MEDIUM_HERBIVORE_TAIL);
        simpleItem(DDDItems.MEDIUM_HERBIVORE_TOOTH);

        simpleItem(DDDItems.SMALL_HERBIVORE_CLAW);
        simpleItem(DDDItems.SMALL_HERBIVORE_LEG);
        simpleItem(DDDItems.SMALL_HERBIVORE_RIBS);
        simpleItem(DDDItems.SMALL_HERBIVORE_SKULL);
        simpleItem(DDDItems.SMALL_HERBIVORE_SPINE);
        simpleItem(DDDItems.SMALL_HERBIVORE_TAIL);
        simpleItem(DDDItems.SMALL_HERBIVORE_TOOTH);

        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_CLAW);
        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_LEG);
        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_RIBS);
        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_SKULL);
        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_SPINE);
        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_TAIL);
        simpleItem(DDDItems.ANOMALY_ACROCANTHOSAURUS_TOOTH);

        simpleItem(DDDItems.EOCARCHARIA_ARMOR);

        simpleItem(DDDItems.CRACKER);
        simpleItem(DDDItems.DINO_SANDWICH);
        simpleItem(DDDItems.CANNED_VEGGIES);
        simpleItem(DDDItems.CANNED_MEAT);
        simpleItem(DDDItems.CANNED_STEW);
        simpleItem(DDDItems.MRE);
        simpleItem(DDDItems.SODA);
        simpleItem(DDDItems.ESCARGOT);
        simpleItem(DDDItems.COOKED_ESCARGOT );
        simpleItem(DDDItems.DINO_NUGGET_1);
        simpleItem(DDDItems.DINO_NUGGET_2);
        simpleItem(DDDItems.DINO_NUGGET_3);
        simpleItem(DDDItems.HEARTY_SALAD);
        simpleItem(DDDItems.DINO_DUMPLING);
        simpleItem(DDDItems.CHICKEN_NOODLE_SOUP);
        simpleItem(DDDItems.DINO_ROAST);
        simpleItem(DDDItems.BONE_MARROW);
        simpleItem(DDDItems.BROTH);
        simpleItem(DDDItems.DOUGH);
    }

    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/handheld")).texture("layer0",
                new ResourceLocation(DeadlyDinos.MODID,"item/" + item.getId().getPath()));
    }

    public ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(DeadlyDinos.MODID,"item/" + item.getId().getPath()));
    }

    public ItemModelBuilder advancedItem(RegistryObject<Item> item, String getTextureName) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(DeadlyDinos.MODID,"item/" + getTextureName));
    }

    private ItemModelBuilder simpleSpriteBlock(RegistryObject<Block> block) {
        return withExistingParent(block.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(DeadlyDinos.MODID,"block/" + block.getId().getPath()));
    }
}