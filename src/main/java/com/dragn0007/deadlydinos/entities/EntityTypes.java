package com.dragn0007.deadlydinos.entities;

import com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.Acrocanthosaurus;
import com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.anomaly.AnomalyAcrocanthosaurus;
import com.dragn0007.deadlydinos.entities.dinos.amargasaurus.Amargasaurus;
import com.dragn0007.deadlydinos.entities.dinos.anurognathus.Anurognathus;
import com.dragn0007.deadlydinos.entities.dinos.ceratosaurus.Ceratosaurus;
import com.dragn0007.deadlydinos.entities.dinos.diplodocus.Diplodocus;
import com.dragn0007.deadlydinos.entities.dinos.eocarcharia.Eocarcharia;
import com.dragn0007.deadlydinos.entities.dinos.euphoberia.Euphoberia;
import com.dragn0007.deadlydinos.entities.dinos.giant_crop_snail.CropSnail;
import com.dragn0007.deadlydinos.entities.dinos.gryposaurus.Gryposaurus;
import com.dragn0007.deadlydinos.entities.dinos.libanoculex.Libanoculex;
import com.dragn0007.deadlydinos.entities.dinos.meganeura.Meganeura;
import com.dragn0007.deadlydinos.entities.dinos.megaraptor.Megaraptor;
import com.dragn0007.deadlydinos.entities.dinos.mei_long.MeiLong;
import com.dragn0007.deadlydinos.entities.dinos.olorotitan.Olorotitan;
import com.dragn0007.deadlydinos.entities.dinos.oviraptor.Oviraptor;
import com.dragn0007.deadlydinos.entities.dinos.parasaurolophus.Parasaurolophus;
import com.dragn0007.deadlydinos.entities.dinos.spinosaurus.Spinosaurus;
import com.dragn0007.deadlydinos.entities.dinos.tarbosaurus.Tarbosaurus;
import com.dragn0007.deadlydinos.entities.dinos.triceratops.Triceratops;
import com.dragn0007.deadlydinos.entities.dinos.utahraptor.Utahraptor;
import com.dragn0007.deadlydinos.entities.dinos.velociraptor.Velociraptor;
import com.dragn0007.deadlydinos.entities.dinos.yutyrannus.Yutyrannus;
import com.dragn0007.deadlydinos.entities.reins.ReinsTieEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.dragn0007.deadlydinos.DeadlyDinos.MODID;

public class EntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);

    //Carnivores
    public static final RegistryObject<EntityType<Acrocanthosaurus>> ACROCANTHOSAURUS = ENTITY_TYPES.register("acrocanthosaurus",
            () -> EntityType.Builder.of(Acrocanthosaurus::new, MobCategory.CREATURE)
                    .sized(3f,3f)
                    .build(new ResourceLocation(MODID,"acrocanthosaurus").toString()));

    public static final RegistryObject<EntityType<AnomalyAcrocanthosaurus>> ANOMALOUS_ACROCANTHOSAURUS = ENTITY_TYPES.register("anomaly_acrocanthosaurus",
            () -> EntityType.Builder.of(AnomalyAcrocanthosaurus::new, MobCategory.CREATURE)
                    .sized(4f,4f)
                    .build(new ResourceLocation(MODID,"anomaly_acrocanthosaurus").toString()));

    public static final RegistryObject<EntityType<Ceratosaurus>> CERATOSAURUS = ENTITY_TYPES.register("ceratosaurus",
            () -> EntityType.Builder.of(Ceratosaurus::new, MobCategory.CREATURE)
                    .sized(2.2f,2.2f)
                    .build(new ResourceLocation(MODID,"ceratosaurus").toString()));

    public static final RegistryObject<EntityType<Eocarcharia>> EOCARCHARIA = ENTITY_TYPES.register("eocarcharia",
            () -> EntityType.Builder.of(Eocarcharia::new, MobCategory.CREATURE)
                    .sized(2.5f,2.5f)
                    .build(new ResourceLocation(MODID,"eocarcharia").toString()));

    public static final RegistryObject<EntityType<Megaraptor>> MEGARAPTOR = ENTITY_TYPES.register("megaraptor",
            () -> EntityType.Builder.of(Megaraptor::new, MobCategory.CREATURE)
                    .sized(1.0f,2.0f)
                    .build(new ResourceLocation(MODID,"megaraptor").toString()));

    public static final RegistryObject<EntityType<MeiLong>> MEI_LONG = ENTITY_TYPES.register("mei_long",
            () -> EntityType.Builder.of(MeiLong::new, MobCategory.CREATURE)
                    .sized(0.4f,0.4f)
                    .build(new ResourceLocation(MODID,"mei_long").toString()));

    public static final RegistryObject<EntityType<Oviraptor>> OVIRAPTOR = ENTITY_TYPES.register("oviraptor",
            () -> EntityType.Builder.of(Oviraptor::new, MobCategory.CREATURE)
                    .sized(0.6f,0.6f)
                    .build(new ResourceLocation(MODID,"oviraptor").toString()));

//    public static final RegistryObject<EntityType<Purussaurus>> PURUSSAURUS = ENTITY_TYPES.register("purussaurus",
//            () -> EntityType.Builder.of(Purussaurus::new,
//                            MobCategory.CREATURE)
//                    .sized(2f,2f)
//                    .build(new ResourceLocation(MODID,"purussaurus").toString()));

    public static final RegistryObject<EntityType<Spinosaurus>> SPINOSAURUS = ENTITY_TYPES.register("spinosaurus",
            () -> EntityType.Builder.of(Spinosaurus::new, MobCategory.CREATURE)
                    .sized(3f,4f)
                    .build(new ResourceLocation(MODID,"spinosaurus").toString()));

    public static final RegistryObject<EntityType<Tarbosaurus>> TARBOSAURUS = ENTITY_TYPES.register("tarbosaurus",
            () -> EntityType.Builder.of(Tarbosaurus::new, MobCategory.CREATURE)
                    .sized(3f,4f)
                    .build(new ResourceLocation(MODID,"tarbosaurus").toString()));

    public static final RegistryObject<EntityType<Utahraptor>> UTAHRAPTOR = ENTITY_TYPES.register("utahraptor",
            () -> EntityType.Builder.of(Utahraptor::new, MobCategory.CREATURE)
                    .sized(0.6f,1.8f)
                    .build(new ResourceLocation(MODID,"utahraptor").toString()));

    public static final RegistryObject<EntityType<Velociraptor>> VELOCIRAPTOR = ENTITY_TYPES.register("velociraptor",
            () -> EntityType.Builder.of(Velociraptor::new, MobCategory.CREATURE)
                    .sized(0.6f,0.6f)
                    .build(new ResourceLocation(MODID,"velociraptor").toString()));

    public static final RegistryObject<EntityType<Yutyrannus>> YUTYRANNUS = ENTITY_TYPES.register("yutyrannus",
            () -> EntityType.Builder.of(Yutyrannus::new, MobCategory.CREATURE)
                    .sized(2f,2.5f)
                    .build(new ResourceLocation(MODID,"yutyrannus").toString()));


    //Herbivores
    public static final RegistryObject<EntityType<Amargasaurus>> AMARGASAURUS = ENTITY_TYPES.register("amargasaurus",
            () -> EntityType.Builder.of(Amargasaurus::new, MobCategory.CREATURE)
                    .sized(3F,4.5f)
                    .build(new ResourceLocation(MODID,"amargasaurus").toString()));

    public static final RegistryObject<EntityType<Diplodocus>> DIPLODOCUS = ENTITY_TYPES.register("diplodocus",
            () -> EntityType.Builder.of(Diplodocus::new, MobCategory.CREATURE)
                    .sized(3F,4.5f)
                    .build(new ResourceLocation(MODID,"diplodocus").toString()));

    public static final RegistryObject<EntityType<Gryposaurus>> GRYPOSAURUS = ENTITY_TYPES.register("gryposaurus",
            () -> EntityType.Builder.of(Gryposaurus::new, MobCategory.CREATURE)
                    .sized(2f,3.5f)
                    .build(new ResourceLocation(MODID,"gryposaurus").toString()));

    public static final RegistryObject<EntityType<Olorotitan>> OLOROTITAN = ENTITY_TYPES.register("olorotitan",
            () -> EntityType.Builder.of(Olorotitan::new, MobCategory.CREATURE)
                    .sized(2f,3.5f)
                    .build(new ResourceLocation(MODID,"olorotitan").toString()));

    public static final RegistryObject<EntityType<Parasaurolophus>> PARASAUROLOPHUS = ENTITY_TYPES.register("parasaurolophus",
            () -> EntityType.Builder.of(Parasaurolophus::new, MobCategory.CREATURE)
                    .sized(2f,4.5f)
                    .build(new ResourceLocation(MODID,"parasaurolophus").toString()));

    public static final RegistryObject<EntityType<Triceratops>> TRICERATOPS = ENTITY_TYPES.register("triceratops",
            () -> EntityType.Builder.of(Triceratops::new, MobCategory.CREATURE)
                    .sized(3f,4.5f)
                    .build(new ResourceLocation(MODID,"triceratops").toString()));


    //Insects
    public static final RegistryObject<EntityType<CropSnail>> CROP_SNAIL = ENTITY_TYPES.register("giant_crop_snail",
            () -> EntityType.Builder.of(CropSnail::new, MobCategory.CREATURE)
                    .sized(0.6f,0.6f)
                    .build(new ResourceLocation(MODID,"giant_crop_snail").toString()));

    public static final RegistryObject<EntityType<Euphoberia>> EUPHOBERIA = ENTITY_TYPES.register("euphoberia",
            () -> EntityType.Builder.of(Euphoberia::new, MobCategory.CREATURE)
                    .sized(0.5f,0.3f)
                    .build(new ResourceLocation(MODID,"euphoberia").toString()));

    public static final RegistryObject<EntityType<Meganeura>> MEGANEURA = ENTITY_TYPES.register("meganeura",
            () -> EntityType.Builder.of(Meganeura::new, MobCategory.CREATURE)
                    .sized(0.4f,0.4f)
                    .build(new ResourceLocation(MODID,"meganeura").toString()));

    public static final RegistryObject<EntityType<Libanoculex>> LIBANOCULEX = ENTITY_TYPES.register("libanoculex",
            () -> EntityType.Builder.of(Libanoculex::new, MobCategory.CREATURE)
                    .sized(0.4f,0.4f)
                    .build(new ResourceLocation(MODID,"libanoculex").toString()));


    //Other
    public static final RegistryObject<EntityType<Anurognathus>> ANUROGNATHUS = ENTITY_TYPES.register("anurognathus",
            () -> EntityType.Builder.of(Anurognathus::new, MobCategory.CREATURE)
                    .sized(0.6f,0.6f)
                    .build(new ResourceLocation(MODID,"anurognathus").toString()));

    //misc
    public static final RegistryObject<EntityType<ReinsTieEntity>> REINS_TIE = ENTITY_TYPES.register("reins_tie",
            () -> EntityType.Builder.<ReinsTieEntity>of(ReinsTieEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f) // a bit bigger than the knot, so it's easier to click
                    .clientTrackingRange(10)
                    .updateInterval(Integer.MAX_VALUE) // no moving
                    .build(new ResourceLocation(MODID, "reins_tie").toString()));
}

