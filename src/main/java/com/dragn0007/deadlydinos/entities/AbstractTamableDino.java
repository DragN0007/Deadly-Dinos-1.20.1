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
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;
import java.util.function.Predicate;

public abstract class AbstractTamableDino extends TamableAnimal {
    public AbstractTamableDino(EntityType<? extends TamableAnimal> p_27557_, Level p_27558_) {super(p_27557_, p_27558_);}

    public boolean doneStalking = false;
    public boolean isDoneStalking() {return this.doneStalking;}
    public void setDoneStalking(boolean doneStalking) {this.doneStalking = doneStalking;}

    public boolean isOnSand() {
        BlockState blockState = this.level().getBlockState(this.blockPosition().below());
        return blockState.is(DDDTags.Blocks.SAND);
    }

    public boolean isOnSnow() {
        BlockState blockState = this.level().getBlockState(this.blockPosition().below());
        return blockState.is(Blocks.SNOW) || blockState.is(Blocks.SNOW_BLOCK) || blockState.is(Blocks.POWDER_SNOW);
    }

    public enum Gender {FEMALE, MALE}
    public boolean isFemale() {return this.getGender() == 0;}
    public boolean isMale() {return this.getGender() == 1;}
    public static final EntityDataAccessor<Integer> GENDER = SynchedEntityData.defineId(AbstractTamableDino.class, EntityDataSerializers.INT);
    public int getGender() {return this.entityData.get(GENDER);}
    public void setGender(int gender) {this.entityData.set(GENDER, gender);}

    public boolean eat = false;
    public boolean isEating() {return this.eat;}
    public void setEating(boolean eating) {this.eat = eating;}

    private int rideCooldownCounter;

    public boolean ridingShoulder = false;
    public boolean isRidingShoulder() {return this.ridingShoulder;}
    public void setRidingShoulder(boolean ridingShoulder) {this.ridingShoulder = ridingShoulder;}

    public boolean setEntityOnShoulder(ServerPlayer player) {
        CompoundTag compoundtag = new CompoundTag();
        compoundtag.putString("id", this.getEncodeId());
        this.saveWithoutId(compoundtag);
        if (player.setEntityOnShoulder(compoundtag)) {
            this.discard();
            return true;
        } else return false;
    }

    public boolean canSitOnShoulder() {return this.rideCooldownCounter > 100;}

    int eatingTick = 0;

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
        AbstractTamableDino partner = (AbstractTamableDino) animal;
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
        ++this.rideCooldownCounter;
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

        this.regenHealthCounter = DinoCare.regen(this, this.regenHealthCounter, this.regenInterval(), this.regenAmount());
        this.eggTime = DinoCare.layEgg(this, this.isFemale(), this.eggTime, this.unfertilizedEgg());
        DinoCare.breakBlocks(this, this.blockBreaking());

        if (huntCooldown > 0) huntCooldown--;
        if (this.getTarget() != null && !this.getTarget().isAlive() && huntCooldown == 0) huntCooldown = DeadlyDinosCommonConfig.HUNT_COOLDOWN.get();
    }

    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (this.isFood(itemStack)) {
            int i = this.getAge();
            if (!this.level().isClientSide && i == 0 && this.canFallInLove()) {
                this.usePlayerItem(player, hand, itemStack);
                this.setInLove(player);
                return InteractionResult.SUCCESS;
            }
        }

        if (DeadlyDinosCommonConfig.ALLOW_TAMING.get() && this.isBaby() && !this.isTame() && this.isFood(itemStack) && this.random.nextInt(5) == 0 && !net.minecraftforge.event.ForgeEventFactory.onAnimalTame(this, player)) {
            this.tame(player);
            return InteractionResult.SUCCESS;
        }

        if (this.isTame() && this.isBaby() && this.isFood(itemStack)) {
            int i = this.getAge();
            this.usePlayerItem(player, hand, itemStack);
            this.ageUp(getSpeedUpSecondsWhenFeeding(-i), true);
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        if (this.level().isClientSide) {
            boolean flag = this.isOwnedBy(player) || this.isTame() || this.isFood(itemStack) && !this.isTame();
            return flag ? InteractionResult.CONSUME : InteractionResult.PASS;
        } else if (this.isTame()) {
            if (this.isFood(itemStack) && this.getHealth() < this.getMaxHealth()) {
                this.heal(2.0F);

                if (!player.getAbilities().instabuild) {
                    itemStack.shrink(1);
                }

                this.gameEvent(GameEvent.EAT, this);
                return InteractionResult.SUCCESS;
            } else {
                InteractionResult interactionresult = super.mobInteract(player, hand);
                if ((!interactionresult.consumesAction() || this.isBaby()) && this.isOwnedBy(player) && !player.isShiftKeyDown()) {
                    this.setOrderedToSit(!this.isOrderedToSit());
                    this.jumping = false;
                    this.navigation.stop();
                    this.setTarget(null);
                    return InteractionResult.SUCCESS;
                } else {
                    return interactionresult;
                }
            }
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    private boolean orderedToSit;
    public boolean isOrderedToSit() {return this.orderedToSit;}
    public void setOrderedToSit(boolean p_21840_) {this.orderedToSit = p_21840_;}

    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Wandering", this.getToldToWander());
        tag.putBoolean("Panicking", this.getPanicking());
        tag.putBoolean("Sitting", this.orderedToSit);
        if (this.getOwnerUUID() != null) tag.putUUID("Owner", this.getOwnerUUID());
        tag.putInt("EggLayTime", this.eggTime);
    }

    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Wandering")) this.setToldToWander(tag.getBoolean("Wandering"));
        if (tag.contains("Panicking")) this.setPanicking(tag.getBoolean("Panicking"));
        this.orderedToSit = tag.getBoolean("Sitting");
        this.setInSittingPose(this.orderedToSit);

        UUID uuid;
        if (tag.hasUUID("Owner")) {
            uuid = tag.getUUID("Owner");
        } else {
            String s = tag.getString("Owner");
            uuid = OldUsersConverter.convertMobOwnerIfNecessary(this.getServer(), s);
        }
        if (uuid != null) {
            try {
                this.setOwnerUUID(uuid);
                this.setTame(true);
            } catch (Throwable throwable) {
                this.setTame(false);
            }
        }
        if (tag.contains("EggLayTime")) this.eggTime = tag.getInt("EggLayTime");
    }

    public boolean isPanicking = false;
    public boolean isPanicking() {return this.getHealth() < this.getMaxHealth() / 3 && this.isAlive();}
    public boolean getPanicking() {return this.isPanicking;}
    public void setPanicking(boolean panicking) {this.isPanicking = panicking;}

    protected class DinoPanicGoal extends PanicGoal {
        public DinoPanicGoal(double v) {super(AbstractTamableDino.this, v);}

        public boolean shouldPanic() {
            return this.mob.isFreezing() || this.mob.isOnFire() || this.mob.getHealth() < this.mob.getMaxHealth() / 3 && this.mob.isAlive();
        }
    }

    public boolean toldToWander = false;
    public boolean wasToldToWander() {return this.toldToWander;}
    public boolean getToldToWander() {return this.toldToWander;}
    public void setToldToWander(boolean toldToWander) {this.toldToWander = toldToWander;}

    int moreCropsTicks;

    static class PickCropsGoal extends MoveToBlockGoal {
        public final AbstractTamableDino dino;
        public boolean wantsToPick;
        public boolean canPick;

        public PickCropsGoal(AbstractTamableDino dino) {
            super(dino, 0.7F, 16);
            this.dino = dino;
        }

        public boolean canUse() {
        if (this.dino.isTame()) {
            return false;
            } else if (this.nextStartTick <= 0) {
                if (!net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.dino.level(), this.dino)) return false;
                this.canPick = false;
                this.wantsToPick = true;
            }
            return super.canUse();
        }

        public boolean canContinueToUse() {return this.canPick && super.canContinueToUse();}

        public void tick() {
            super.tick();

            this.dino.getLookControl().setLookAt(
                    (double)this.blockPos.getX() + 0.5D,
                    this.blockPos.getY() + 1,
                    (double)this.blockPos.getZ() + 0.5D, 10.0F,
                    (float)this.dino.getMaxHeadXRot());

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
                this.dino.moreCropsTicks = 0;
                this.canPick = false;
                this.nextStartTick = 0;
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
        public SearchForCarnivoreFoodGoal() {super(AbstractTamableDino.this, DESIRABLE_CARNIVORE_LOOT, 1.0D, 10.0D);}

        @Override
        protected boolean canSeek() {
            return !isTame() && !isOrderedToSit() && !isInSittingPose() && !isInPowderSnow && getTarget() == null && getLastHurtByMob() == null;
        }
    }

    // herbivore
    static final Predicate<ItemEntity> DESIRABLE_HERBIVORE_LOOT = (itemEntity) -> !itemEntity.hasPickUpDelay() && itemEntity.isAlive() && itemEntity.getItem().is(DDDTags.Items.HERBIVORE_EATS);
    public class SearchForHerbivoreFoodGoal extends SeekItemGoal {
        public SearchForHerbivoreFoodGoal() {super(AbstractTamableDino.this, AbstractDino.DESIRABLE_HERBIVORE_LOOT, 1.0D, 20.0D);}

        @Override
        protected boolean canSeek() {
            return !isTame();
        }
    }
}