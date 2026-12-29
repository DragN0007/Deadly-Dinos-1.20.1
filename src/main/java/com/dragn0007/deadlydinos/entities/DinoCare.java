package com.dragn0007.deadlydinos.entities;

import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

public final class DinoCare {

    private DinoCare() {
    }

    // heals a little every <insert interval here> ticks, returns updated counter
    public static int regen(Mob dino, int counter, int interval, float amount) {
        if (interval <= 0 || !(dino.level() instanceof ServerLevel level)) return counter;
        counter++;
        if (dino.getHealth() < dino.getMaxHealth() && counter >= interval && dino.isAlive()) {
            dino.setHealth(dino.getHealth() + amount);
            level.sendParticles(ParticleTypes.HEART, dino.getRandomX(0.6D), dino.getRandomY(), dino.getRandomZ(0.6D), 1, 0.0D, 0.0D, 0.0D, 0.0D);
            counter = 0;
        }
        return counter;
    }

    // lays an unfertilized egg now and then; returns updated timer
    public static int layEgg(Mob dino, boolean female, int eggTime, @Nullable Item egg) {
        if (egg == null || !DeadlyDinosCommonConfig.ALLOW_EGG_LAY.get() || dino.level().isClientSide || !dino.isAlive() || dino.isBaby())
            return eggTime;
        if (eggTime > 0) eggTime--;
        if (eggTime > 0 || (DeadlyDinosCommonConfig.GENDERS_AFFECT_BIPRODUCTS.get() && !female)) return eggTime;

        dino.spawnAtLocation(egg);
        dino.playSound(SoundEvents.CHICKEN_EGG, 1.0F, (dino.getRandom().nextFloat() - dino.getRandom().nextFloat()) * 0.2F + 1.0F);
        return newEggTime(dino);
    }

    public static int newEggTime(Mob dino) {
        return dino.getRandom().nextInt(DeadlyDinosCommonConfig.DINO_EGG_LAY_TIME.get()) + 6000;
    }
}
