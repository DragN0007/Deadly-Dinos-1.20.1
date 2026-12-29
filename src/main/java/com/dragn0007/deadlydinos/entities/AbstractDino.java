package com.dragn0007.deadlydinos.entities;

import com.dragn0007.deadlydinos.entities.ai.SeekItemGoal;
import com.dragn0007.deadlydinos.util.DDDTags;
import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public abstract class AbstractDino extends Animal {
    public AbstractDino(EntityType<? extends Animal> p_27557_, Level p_27558_) {
        super(p_27557_, p_27558_);
    }

    double x = this.getX() - this.xo;
    double z = this.getZ() - this.zo;
    public boolean isMoving = (x * x + z * z) > 0.0001;

    public boolean doneStalking = false;

    public boolean isDoneStalking() {
        return this.doneStalking;
    }

    public void setDoneStalking(boolean doneStalking) {
        this.doneStalking = doneStalking;
    }

    public boolean getBiomeIn(TagKey tags) {
        return this.level().getBiome(this.getOnPos()).is(tags);
    }

    public boolean isOnSand() {
        BlockState blockState = this.level().getBlockState(this.blockPosition().below());
        return blockState.is(DDDTags.Blocks.SAND);
    }

    public boolean isOnSnow() {
        BlockState blockState = this.level().getBlockState(this.blockPosition().below());
        return blockState.is(Blocks.SNOW) || blockState.is(Blocks.SNOW_BLOCK) || blockState.is(Blocks.POWDER_SNOW);
    }

    public enum Gender {FEMALE, MALE}

    public boolean isFemale() {
        return this.getGender() == 0;
    }

    public boolean isMale() {
        return this.getGender() == 1;
    }

    public static final EntityDataAccessor<Integer> GENDER = SynchedEntityData.defineId(AbstractDino.class, EntityDataSerializers.INT);

    public int getGender() {
        return this.entityData.get(GENDER);
    }

    public void setGender(int gender) {
        this.entityData.set(GENDER, gender);
    }

    public boolean eat = false;

    public boolean isEating() {
        return this.eat;
    }

    public void setEating(boolean eating) {
        this.eat = eating;
    }

    int eatingTick = 0;
    int doneStalkingTick = 0;

    // shared upkeep
    public int regenHealthCounter = 0;
    public int huntCooldown;
    public int eggTime = DinoCare.newEggTime(this);

    // tick between natural heals (0 means it doesn't heal on its own)
    public int regenInterval() {return 0;}

    // how much it heals each time
    public float regenAmount() {return 2;}

    // unfertilized egg laid now and then; null = none
    @Nullable
    public Item unfertilizedEgg() {return null;}

    @Nullable
    public Item fertilizedEgg() {return null;}

    @Nullable
    public DinoCare.BlockBreaking blockBreaking() {return null;}

    public boolean canParent() {return !this.isBaby() && this.isInLove();}

    @Override
    public boolean canMate(Animal animal) {
        if (animal == this || animal.getClass() != this.getClass() || this.fertilizedEgg() == null) return false;
        AbstractDino partner = (AbstractDino) animal;
        if (!this.canParent() || !partner.canParent()) return false;
        return !DeadlyDinosCommonConfig.GENDERS_AFFECT_BREEDING.get() || (this.getGender() != partner.getGender() && this.isFemale());
    }

    @Override
    @Nullable
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        DinoCare.layFertilizedEgg(this, partner, this.fertilizedEgg(), this.isFemale());
        return null;
    }

    public void tick() {
        super.tick();
        if (eatingTick >= 20) {
            eatingTick = 0;
            setEating(false);
        }

        if (isEating()) {
            eatingTick++;
            navigation.stop();
            setEating(false);
        }

        if (this.isDoneStalking()) doneStalkingTick++;
        if (doneStalkingTick >= 60) {
            setDoneStalking(false);
            doneStalkingTick = 0;
        }

        this.regenHealthCounter = DinoCare.regen(this, this.regenHealthCounter, this.regenInterval(), this.regenAmount());
        this.eggTime = DinoCare.layEgg(this, this.isFemale(), this.eggTime, this.unfertilizedEgg());
        DinoCare.breakBlocks(this, this.blockBreaking());

        if (huntCooldown > 0) huntCooldown--;
        if (this.getTarget() != null && !this.getTarget().isAlive() && huntCooldown == 0) huntCooldown = DeadlyDinosCommonConfig.HUNT_COOLDOWN.get();
    }

    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Panicking", this.getPanicking());
        tag.putInt("EggLayTime", this.eggTime);
    }

    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Panicking")) this.setPanicking(tag.getBoolean("Panicking"));
        if (tag.contains("EggLayTime")) this.eggTime = tag.getInt("EggLayTime");
    }

    public boolean isPanicking = false;

    public boolean isPanicking() {
        return this.getHealth() < this.getMaxHealth() / 3 && this.isAlive();
    }

    public boolean getPanicking() {
        return this.isPanicking;
    }

    public void setPanicking(boolean panicking) {
        this.isPanicking = panicking;
    }

    public class DinoPanicGoal extends PanicGoal {
        public DinoPanicGoal(double speedMod) {
            super(AbstractDino.this, speedMod);
        }

        public boolean shouldPanic() {
            return this.mob.isFreezing() || this.mob.isOnFire() || this.mob.getHealth() < this.mob.getMaxHealth() / 3 && this.mob.isAlive();
        }
    }

    int moreCropsTicks;

    static class PickCropsGoal extends MoveToBlockGoal {
        public final AbstractDino dino;
        public boolean wantsToPick;
        public boolean canPick;

        public PickCropsGoal(AbstractDino dino) {
            super(dino, 0.7F, 16);
            this.dino = dino;
        }

        public boolean canUse() {
            if (this.nextStartTick <= 0) {
                if (!net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.dino.level(), this.dino))
                    return false;
                this.canPick = false;
                this.wantsToPick = true;
            }
            return super.canUse();
        }

        public boolean canContinueToUse() {
            return this.canPick && super.canContinueToUse();
        }

        public void tick() {
            super.tick();

            this.dino.getLookControl().setLookAt(
                    (double) this.blockPos.getX() + 0.5D,
                    this.blockPos.getY() + 1,
                    (double) this.blockPos.getZ() + 0.5D, 10.0F,
                    (float) this.dino.getMaxHeadXRot());

            if (this.isReachedTarget()) {
                Level level = this.dino.level();
                BlockPos blockpos = this.blockPos.above();
                BlockState blockstate = level.getBlockState(blockpos);
                Block block = blockstate.getBlock();

                if (this.canPick && block instanceof CropBlock) {
                    blockstate.getBlock().getDrops(blockstate, (ServerLevel) level, blockpos, null).forEach
                            (stack -> level.addFreshEntity(new ItemEntity(level,
                                    blockpos.getX() + 0.5,
                                    blockpos.getY() + 0.5,
                                    blockpos.getZ() + 0.5, stack)));

                    level.destroyBlock(blockPos, true);
                    level.levelEvent(2001, blockpos, Block.getId(blockstate));
                }

                this.dino.setEating(true);
                this.dino.moreCropsTicks = 40;
                this.canPick = false;
                this.nextStartTick = 20;
            }
        }

        public boolean isValidTarget(LevelReader levelReader, BlockPos blockPos) {
            BlockState blockstate = levelReader.getBlockState(blockPos);
            if (blockstate.is(Blocks.FARMLAND) && this.wantsToPick && !this.canPick) {
                blockstate = levelReader.getBlockState(blockPos.above());
                if (blockstate.getBlock() instanceof CropBlock) {
                    this.canPick = true;
                    return true;
                }
            }
            return false;
        }
    }

    // carnivore
    static final Predicate<ItemEntity> DESIRABLE_CARNIVORE_LOOT = (itemEntity) -> !itemEntity.hasPickUpDelay() && itemEntity.isAlive() && itemEntity.getItem().is(DDDTags.Items.CARNIVORE_DESIRES);
    public class SearchForCarnivoreFoodGoal extends SeekItemGoal {
        public SearchForCarnivoreFoodGoal() {super(AbstractDino.this, DESIRABLE_CARNIVORE_LOOT, 1.0D, 20.0D);}
    }

    // herbivore
    static final Predicate<ItemEntity> DESIRABLE_HERBIVORE_LOOT = (itemEntity) -> !itemEntity.hasPickUpDelay() && itemEntity.isAlive() && itemEntity.getItem().is(DDDTags.Items.HERBIVORE_EATS);
        public class SearchForHerbivoreFoodGoal extends SeekItemGoal {
            public SearchForHerbivoreFoodGoal() {
                super(AbstractDino.this, DESIRABLE_HERBIVORE_LOOT, 1.0D, 20.0D);
            }
        }

    public static class SwimGoal extends RandomSwimmingGoal {
        private final AbstractDino entity;

        public SwimGoal(AbstractDino entity) {
            super(entity, 1.0D, 40);
            this.entity = entity;
        }

        @Override
        public boolean canUse() {
            return this.entity.isInWater() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.entity.isInWater() && super.canContinueToUse();
        }
    }
}