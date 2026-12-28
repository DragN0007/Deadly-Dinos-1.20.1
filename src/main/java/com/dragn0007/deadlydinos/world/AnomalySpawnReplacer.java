package com.dragn0007.deadlydinos.world;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.entities.AbstractDino;
import com.dragn0007.deadlydinos.entities.EntityTypes;
import com.dragn0007.deadlydinos.entities.acrocanthosaurus.Acrocanthosaurus;
import com.dragn0007.deadlydinos.entities.acrocanthosaurus.anomaly.AnomalyAcrocanthosaurus;
import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

@Mod.EventBusSubscriber(modid = DeadlyDinos.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnomalySpawnReplacer {

    @SubscribeEvent
    public static void onSpawn(EntityJoinLevelEvent event) {
        Random random = new Random();
        if (DeadlyDinosCommonConfig.SPAWN_ANOMALIES.get()) {

            if (event.getEntity() instanceof Acrocanthosaurus) {
                if (event.getEntity().getClass() == Acrocanthosaurus.class) {
                    Acrocanthosaurus acrocanthosaurus = (Acrocanthosaurus) event.getEntity();
                    if (event.getLevel().isClientSide) return;
                    AnomalyAcrocanthosaurus anomaly = EntityTypes.ANOMALOUS_ACROCANTHOSAURUS.get().create(event.getLevel());
                    if (anomaly != null && event.getLevel().getRandom().nextDouble() < 0.005) {
                        anomaly.copyPosition(acrocanthosaurus);
                        anomaly.setCustomName(acrocanthosaurus.getCustomName());
                        anomaly.setGender(random.nextInt(AbstractDino.Gender.values().length));

//                        if (anomaly.isFemale()) {
//                            anomaly.setVariant(random.nextInt(AnomalyAcrocanthosaurusModel.FemaleVariant.values().length));
//                        } else if (anomaly.isMale()) {
//                            anomaly.setVariant(random.nextInt(AnomalyAcrocanthosaurusModel.MaleVariant.values().length));
//                        }

                        if (event.getLevel().isClientSide) acrocanthosaurus.remove(Entity.RemovalReason.DISCARDED);
                        event.getLevel().addFreshEntity(anomaly);
                        acrocanthosaurus.remove(Entity.RemovalReason.DISCARDED);
                        event.setCanceled(true);

                        if (DeadlyDinosCommonConfig.DEBUG_LOG.get())
                            System.out.println("An Acrocanthosaurus has become Anomalous at " + anomaly.getOnPos());
                    }
                }
            }

        }
    }
}