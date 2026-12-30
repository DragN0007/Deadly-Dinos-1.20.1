package com.dragn0007.deadlydinos.world;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.entities.AbstractDino;
import com.dragn0007.deadlydinos.entities.EntityTypes;
import com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.Acrocanthosaurus;
import com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.anomaly.AnomalyAcrocanthosaurus;
import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DeadlyDinos.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnomalySpawnReplacer {

    @SubscribeEvent
    public static void onSpawn(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || event.loadedFromDisk()) return;
        if (DeadlyDinosCommonConfig.SPAWN_ANOMALIES.get()) {

            if (event.getEntity() instanceof Acrocanthosaurus acrocanthosaurus) {
                if (event.getEntity().getClass() == Acrocanthosaurus.class && event.getLevel().getRandom().nextDouble() < 0.005) {
                    AnomalyAcrocanthosaurus anomaly = EntityTypes.ANOMALOUS_ACROCANTHOSAURUS.get().create(event.getLevel());
                    if (anomaly != null) {
                        anomaly.copyPosition(acrocanthosaurus);
                        anomaly.setCustomName(acrocanthosaurus.getCustomName());
                        anomaly.setGender(event.getLevel().getRandom().nextInt(AbstractDino.Gender.values().length));

//                        if (anomaly.isFemale()) {
//                            anomaly.setVariant(random.nextInt(AnomalyAcrocanthosaurusModel.FemaleVariant.values().length));
//                        } else if (anomaly.isMale()) {
//                            anomaly.setVariant(random.nextInt(AnomalyAcrocanthosaurusModel.MaleVariant.values().length));
//                        }

                        event.getLevel().addFreshEntity(anomaly);
                        acrocanthosaurus.remove(Entity.RemovalReason.DISCARDED);
                        event.setCanceled(true);

                        if (DeadlyDinosCommonConfig.DEBUG_LOG.get())
                            DeadlyDinos.LOGGER.info("An Acrocanthosaurus has become Anomalous at " + anomaly.getOnPos());
                    }
                }
            }
        }
    }
}