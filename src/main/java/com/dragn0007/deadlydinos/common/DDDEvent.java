package com.dragn0007.deadlydinos.common;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.entities.EntityTypes;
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
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = DeadlyDinos.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DDDEvent {

    @SubscribeEvent
    public static void entityAttrbiuteCreationEvent(EntityAttributeCreationEvent event) {
        event.put(EntityTypes.ACROCANTHOSAURUS.get(), Acrocanthosaurus.createAttributes().build());
        event.put(EntityTypes.ANOMALOUS_ACROCANTHOSAURUS.get(), AnomalyAcrocanthosaurus.createAttributes().build());
        event.put(EntityTypes.EOCARCHARIA.get(), Eocarcharia.createAttributes().build());
        event.put(EntityTypes.MEGARAPTOR.get(), Megaraptor.createAttributes().build());
        event.put(EntityTypes.UTAHRAPTOR.get(), Utahraptor.createAttributes().build());
        event.put(EntityTypes.VELOCIRAPTOR.get(), Velociraptor.createAttributes().build());
        event.put(EntityTypes.YUTYRANNUS.get(), Yutyrannus.createAttributes().build());
        event.put(EntityTypes.PARASAUROLOPHUS.get(), Parasaurolophus.createAttributes().build());
        event.put(EntityTypes.TRICERATOPS.get(), Triceratops.createAttributes().build());
        event.put(EntityTypes.OLOROTITAN.get(), Olorotitan.createAttributes().build());
        event.put(EntityTypes.MEI_LONG.get(), MeiLong.createAttributes().build());
        event.put(EntityTypes.CERATOSAURUS.get(), Ceratosaurus.createAttributes().build());
        event.put(EntityTypes.GRYPOSAURUS.get(), Gryposaurus.createAttributes().build());
        event.put(EntityTypes.OVIRAPTOR.get(), Oviraptor.createAttributes().build());
        event.put(EntityTypes.CROP_SNAIL.get(), CropSnail.createAttributes().build());
        event.put(EntityTypes.TARBOSAURUS.get(), Tarbosaurus.createAttributes().build());
        event.put(EntityTypes.DIPLODOCUS.get(), Diplodocus.createAttributes().build());
        event.put(EntityTypes.AMARGASAURUS.get(), Amargasaurus.createAttributes().build());
        event.put(EntityTypes.ANUROGNATHUS.get(), Anurognathus.createAttributes().build());
        event.put(EntityTypes.EUPHOBERIA.get(), Euphoberia.createAttributes().build());
        event.put(EntityTypes.MEGANEURA.get(), Meganeura.createAttributes().build());
        event.put(EntityTypes.LIBANOCULEX.get(), Libanoculex.createAttributes().build());
        event.put(EntityTypes.SPINOSAURUS.get(), Spinosaurus.createAttributes().build());
    }

    @SubscribeEvent
    public static void spawnPlacementRegisterEvent(SpawnPlacementRegisterEvent event) {
        event.register(EntityTypes.ACROCANTHOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.ANOMALOUS_ACROCANTHOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.EOCARCHARIA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.MEGARAPTOR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.UTAHRAPTOR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Utahraptor::checkDesertDinoSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.VELOCIRAPTOR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.YUTYRANNUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.PARASAUROLOPHUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.TRICERATOPS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.OLOROTITAN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.MEI_LONG.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.CERATOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.GRYPOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.OVIRAPTOR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Oviraptor::checkDesertDinoSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.CROP_SNAIL.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.TARBOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.DIPLODOCUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.AMARGASAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.ANUROGNATHUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.EUPHOBERIA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.MEGANEURA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.LIBANOCULEX.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
        event.register(EntityTypes.SPINOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
    }
}