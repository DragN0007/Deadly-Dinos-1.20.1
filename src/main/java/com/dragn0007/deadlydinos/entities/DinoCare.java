package com.dragn0007.deadlydinos.entities;

import com.dragn0007.deadlydinos.effects.DDDEffects;
import com.dragn0007.deadlydinos.util.DDDTags;
import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

public final class DinoCare {

    // which blocks a dino breaks through while chasing something, by size
    public enum BlockBreaking {
        SMALL(DDDTags.Blocks.SMALL_DINO_DESTROYS, DeadlyDinosCommonConfig.SMALL_DINOS_DESTROY_BLOCKS),
        MEDIUM(DDDTags.Blocks.MEDIUM_DINO_DESTROYS, DeadlyDinosCommonConfig.MEDIUM_DINOS_DESTROY_BLOCKS),
        LARGE(DDDTags.Blocks.LARGE_DINO_DESTROYS, DeadlyDinosCommonConfig.LARGE_DINOS_DESTROY_BLOCKS);

        private final TagKey<Block> blocks;
        private final ForgeConfigSpec.BooleanValue enabled;

        BlockBreaking(TagKey<Block> blocks, ForgeConfigSpec.BooleanValue enabled) {
            this.blocks = blocks;
            this.enabled = enabled;
        }
    }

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

    // break blocks in the way while chasing something (server side only)
    public static void breakBlocks(Mob dino, @Nullable BlockBreaking breaking) {
        if (breaking == null || !dino.horizontalCollision || !dino.isAggressive() || dino.level().isClientSide || !breaking.enabled.get())
            return;
        if (!ForgeEventFactory.getMobGriefingEvent(dino.level(), dino)) return;

        AABB aabb = dino.getBoundingBox().inflate(0.3D);
        for (BlockPos pos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
            if (dino.level().getBlockState(pos).is(breaking.blocks)) dino.level().destroyBlock(pos, true, dino);
        }
    }

    public static void layFertilizedEgg(Animal mother, AgeableMob partner, @Nullable Item egg, boolean female) {
        if (egg == null || !(mother.level() instanceof ServerLevel level)) return;
        // with genders on, only female lays (either lays with genders off)
        if (DeadlyDinosCommonConfig.GENDERS_AFFECT_BREEDING.get() && !female) return;

        for (int i = 0; i < DeadlyDinosCommonConfig.DINO_EGG_LAY_AMOUNT.get(); i++) {
            level.addFreshEntity(new ItemEntity(level, mother.getX(), mother.getY(), mother.getZ(), new ItemStack(egg)));
        }
        level.playSound(null, mother.getX(), mother.getY(), mother.getZ(), SoundEvents.CHICKEN_EGG, SoundSource.NEUTRAL, 1.0F, 1.0F);

        mother.setAge(6000);
        mother.resetLove();
        if (partner instanceof Animal father) {
            father.setAge(6000);
            father.resetLove();
        }
    }

    // arrows / "shot" entities; used by dinos that are immune
    public static boolean isArrow(DamageSource source) {
        return source.getDirectEntity() instanceof AbstractArrow;
    }

    // remove a boost a dino gave itself (without impacting potions and beacons)
    public static void removeOwnEffect(LivingEntity dino, MobEffect effect) {
        MobEffectInstance current = dino.getEffect(effect);
        if (current != null && !current.isVisible() && !current.isAmbient()) dino.removeEffect(effect);
    }

    // on death: sometimes a fertilized egg (only females when genders affect biproducts) and sometimes a trophy
    // chances are out of 100
    public static void dropDeathLoot(Mob dino, boolean female, @Nullable Item egg, @Nullable Item trophy) {
        RandomSource random = dino.getRandom();
        if (egg != null && (female || !DeadlyDinosCommonConfig.GENDERS_AFFECT_BIPRODUCTS.get()) && random.nextInt(100) < DeadlyDinosCommonConfig.EGG_CHANCE.get()) {
            dino.spawnAtLocation(egg);
        }
        if (trophy != null && random.nextInt(100) < DeadlyDinosCommonConfig.TROPHY_CHANCE.get()) {
            dino.spawnAtLocation(trophy);
        }
    }

    // -- bite injuries --
    // effect length: peaceful = 0, normal = normalSeconds, hard = double normalSeconds
    public static int biteTicks(Mob dino, int normalSeconds) {
        return switch (dino.level().getDifficulty()) {
            case NORMAL -> normalSeconds * 20;
            case HARD -> normalSeconds * 40;
            default -> 0;
        };
    }

    // broken leg: (armMax <= chance <= legMax), broken arm: (chance <= armMax)
    public static void breakBone(Mob dino, LivingEntity target, int chance, int legMax, int armMax) {
        if (chance <= legMax && chance >= armMax) {
            target.addEffect(new MobEffectInstance(DDDEffects.BROKEN_LEG.get(), DeadlyDinosCommonConfig.BROKEN_BONE_HEAL_TIME.get(), 2, true, false, true), dino);
        } else if (chance <= armMax) {
            target.addEffect(new MobEffectInstance(DDDEffects.BROKEN_ARM.get(), DeadlyDinosCommonConfig.BROKEN_BONE_HEAL_TIME.get(), 2, true, false, true), dino);
        }
    }

    public static void concussion(Mob dino, LivingEntity target) {
        target.addEffect(new MobEffectInstance(DDDEffects.CONCUSSION.get(), DeadlyDinosCommonConfig.CONCUSSION_HEAL_TIME.get(), 1, true, false, true), dino);
    }

    // starts bleeding, or makes existing bleeding one level worse (max level 4)
    public static void bleed(LivingEntity target, int ticks) {
        if (ticks <= 0) return;
        MobEffectInstance current = target.getEffect(DDDEffects.BLEEDING.get());
        if (current == null) {
            target.addEffect(new MobEffectInstance(DDDEffects.BLEEDING.get(), ticks, 0, true, false, true));
        } else if (current.getAmplifier() < 3) {
            target.addEffect(new MobEffectInstance(DDDEffects.BLEEDING.get(), ticks, current.getAmplifier() + 1, true, false, true));
        }
    }

    public static void birdFlu(Mob dino, LivingEntity target, int ticks) {
        target.addEffect(new MobEffectInstance(DDDEffects.BIRD_FLU.get(), ticks, 0, true, false, true), dino);
    }

    public static void bugBite(LivingEntity target, int ticks, int amplifier) {
        if (!target.hasEffect(DDDEffects.BUG_BITE.get())) {
            target.addEffect(new MobEffectInstance(DDDEffects.BUG_BITE.get(), ticks, amplifier, true, false, true));
        }
    }

    public static void aeromonas(LivingEntity target) {
        target.addEffect(new MobEffectInstance(DDDEffects.AEROMONAS.get(), MobEffectInstance.INFINITE_DURATION, 0, true, false, true));
    }

    // spawns a wild baby; gneder and variant follow the species' own finalizeSpawn
    // meant for DinoEggBlock.tick() use
    public static void hatchBaby(ServerLevel level, EntityType<?> dino, double x, double y, double z, float yRot) {
        if (!(dino.create(level) instanceof AgeableMob baby)) return;
        baby.moveTo(x, y, z, yRot, 0.0F);
        baby.finalizeSpawn(level, level.getCurrentDifficultyAt(baby.blockPosition()), MobSpawnType.BREEDING, null, null);
        baby.setAge(-24000);
        level.addFreshEntity(baby);
    }


}
