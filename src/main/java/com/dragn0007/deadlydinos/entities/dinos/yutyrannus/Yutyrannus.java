package com.dragn0007.deadlydinos.entities.dinos.yutyrannus;

import com.dragn0007.deadlydinos.common.gui.SmallInvMenu;
import com.dragn0007.deadlydinos.entities.*;
import com.dragn0007.deadlydinos.entities.ai.DinoNearestAttackableTargetGoal;
import com.dragn0007.deadlydinos.entities.ai.DinoOwnerHurtByTargetGoal;
import com.dragn0007.deadlydinos.entities.ai.DinoOwnerHurtTargetGoal;
import com.dragn0007.deadlydinos.items.DDDItems;
import com.dragn0007.deadlydinos.util.DDDSoundEvents;
import com.dragn0007.deadlydinos.util.DDDTags;
import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkHooks;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class Yutyrannus extends AbstractDinoMount implements GeoEntity {

	public Yutyrannus(EntityType<? extends Yutyrannus> type, Level level) {
		super(type, level);
		noCulling = false;}

	public static AttributeSupplier.Builder createAttributes() {return Mob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 60.0D)
				.add(Attributes.ATTACK_DAMAGE, 8D)
				.add(Attributes.KNOCKBACK_RESISTANCE, 0.8F)
				.add(Attributes.ARMOR_TOUGHNESS, 3D)
				.add(Attributes.ARMOR, 3D)
				.add(Attributes.MOVEMENT_SPEED, 0.27F)
				.add(Attributes.FOLLOW_RANGE, 48D);}

	public final TailSwing tailSwing = new TailSwing();

	public boolean canHoldBedroll() {return true;}

	@Override
	public boolean canJump() {return false;}

	@Override
	public boolean canWearArmor() {return true;}

	@Override
	public int getInventorySize() {return 27;}

	public static final Ingredient FOOD_ITEMS = Ingredient.of(DDDTags.Items.CARNIVORE_EATS);
	public boolean isFood(ItemStack itemStack) {return FOOD_ITEMS.test(itemStack);}

	public void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1D));
		this.goalSelector.addGoal(1, new HurtByTargetGoal(this));
		this.goalSelector.addGoal(4, new BreedGoal(this, 1.0D));
		this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
		this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 2.0D, true));
		this.goalSelector.addGoal(1, new DinoNearestAttackableTargetGoal<>(this, Monster.class, false));

		this.goalSelector.addGoal(0, new DinoOwnerHurtByTargetGoal(this));
		this.goalSelector.addGoal(1, new DinoOwnerHurtTargetGoal(this));
		this.goalSelector.addGoal(3, new SearchForCarnivoreFoodGoal());

		this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 15.0F, 1.3F, 1.3F,
				entity -> entity instanceof Player && this.isBaby() && !this.isTamed()));

		this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, LivingEntity.class, 15.0F, 1.8F, 1.8F,
				entity -> entity.getType().is(DDDTags.Entity_Types.SMALL_DINOS_RUN_FROM) && this.isBaby()));

		this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, LivingEntity.class, 15.0F, 2.0F, 1.8F,
				entity -> entity.getType().is(DDDTags.Entity_Types.MEDIUM_DINOS_RUN_FROM) && !this.isTamed()));

		this.goalSelector.addGoal(1, new DinoNearestAttackableTargetGoal<>(this, Player.class, 3, true, false,
				entity -> entity instanceof Player && !this.isBaby() && !this.isTamed()));

		this.goalSelector.addGoal(2, new DinoNearestAttackableTargetGoal<>(this, LivingEntity.class, 3, true, false,
				entity -> entity.getType().is(DDDTags.Entity_Types.MEDIUM_PREDATOR_PREY) && huntCooldown <= 0 && !this.isBaby() && !this.isTamed()));

		this.goalSelector.addGoal(2, new DinoNearestAttackableTargetGoal<>(this, LivingEntity.class, 3, true, false,
				entity -> entity.getType().is(DDDTags.Entity_Types.PREDATORS) && !entity.getType().is(DDDTags.Entity_Types.LARGE_PREDATORS) && !this.isBaby() && !(entity.getType() == (EntityTypes.YUTYRANNUS.get())) && !this.isTamed()));

		this.goalSelector.addGoal(2, new DinoNearestAttackableTargetGoal<>(this, LivingEntity.class, 3, true, false,
				entity -> entity.getType().is(DDDTags.Entity_Types.HERBIVORES) && huntCooldown <= 0 && !this.isBaby() && !this.isTamed()));
	}

	public boolean doHurtTarget(Entity entity) {
		if (!super.doHurtTarget(entity)) return false;
		if (entity instanceof LivingEntity target) {
			int chance = this.random.nextInt(100);
			int ticks = DinoCare.biteTicks(this, 60);
			if (DeadlyDinosCommonConfig.INJURY_EFFECTS.get()) {
				DinoCare.breakBone(this, target, chance, 4, 2);
				if (chance <= 5) DinoCare.concussion(this, target);
				if (chance <= 15) DinoCare.bleed(target, ticks);
			}
			if (DeadlyDinosCommonConfig.ILLNESS_EFFECTS.get()) {
				if (chance <= 2) DinoCare.aeromonas(target);
			}
		}
		return true;
	}

	@Override
	public int regenInterval() {return 600;}

	@Override
	public Item unfertilizedEgg() {return DDDItems.YUTYRANNUS_EGG.get();}

	public void tick() {
		super.tick();
		if (this.isOnSnow()) {
			if (!this.hasSpeedEffect()) this.applySpeedEffect();
		} else {
			if (this.hasSpeedEffect()) this.removeSpeedEffect();
		}
	}

	public void applySpeedEffect() {
		MobEffectInstance effectInstance = new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 0, false, false);
		this.addEffect(effectInstance);
	}

	public boolean hasSpeedEffect() {return this.hasEffect(MobEffects.MOVEMENT_SPEED);}
	public void removeSpeedEffect() {DinoCare.removeOwnEffect(this, MobEffects.MOVEMENT_SPEED);}

	// no arrow damage
	@Override
	public boolean isInvulnerableTo(DamageSource source) {
		return DinoCare.isArrow(source) ||  super.isInvulnerableTo(source);
	}

	@Override
	public float getStepHeight() {return 1.6F;}

	public double getMaxBackwards() {return 0.25;}
	public double getAcceleration() {return 0.06;}
	public float getTurnRate() {return 0.8F;}

	public final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

	public <T extends GeoAnimatable> PlayState predicate(software.bernie.geckolib.core.animation.AnimationState<T> tAnimationState) {
		double currentSpeed = this.getDeltaMovement().lengthSqr();
		double speedThreshold = 0.02;
		double x = this.getX() - this.xo;
		double z = this.getZ() - this.zo;
		boolean isMoving = (x * x + z * z) > 0.0001;

		AnimationController<T> controller = tAnimationState.getController();

		if (isMoving) {
			if (hasSpeedEffect()) {
				controller.setAnimation(DDDAnimations.SPRINT);
				controller.setAnimationSpeed(1.7);
			} else if ((!hasSpeedEffect() && currentSpeed > speedThreshold) || (this.isVehicle() && this.getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(SPRINT_SPEED_MOD))) {
				controller.setAnimation(DDDAnimations.SPRINT);
				controller.setAnimationSpeed(2.0);
			} else if (this.isVehicle() && this.getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(WALK_SPEED_MOD)) {
				controller.setAnimation(DDDAnimations.WALK);
				controller.setAnimationSpeed(2.3);
			} else {
				controller.setAnimation(DDDAnimations.WALK);
				controller.setAnimationSpeed(1.8);
			}
		} else {
			controller.setAnimation(DDDAnimations.IDLE);
			controller.setAnimationSpeed(0.8);
		}

		return PlayState.CONTINUE;}

	public <T extends GeoAnimatable> PlayState eatingPredicate(software.bernie.geckolib.core.animation.AnimationState<T> tAnimationState) {
		AnimationController<T> controller = tAnimationState.getController();
		if (this.isEating()) {
			controller.setAnimation(DDDAnimations.ATTACK);
			controller.setAnimationSpeed(0.8);
		}
		return PlayState.CONTINUE;
	}

	@Override
	public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
		controllers.add(new AnimationController<>(this, "controller", 2, this::predicate));
		controllers.add(new AnimationController<>(this, "eatingController", 2, this::eatingPredicate));
		controllers.add(DDDAnimations.genericAttackAnimation(this, DDDAnimations.ATTACK));}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {return this.geoCache;}

	public SoundEvent getAmbientSound() {
		super.getAmbientSound();
		return DDDSoundEvents.MEDIUM_CARNIVORE_AMBIENT.get();
	}

	public SoundEvent getDeathSound() {
		super.getDeathSound();
		return SoundEvents.PHANTOM_DEATH;
	}

	public SoundEvent getHurtSound(DamageSource p_30720_) {
		super.getHurtSound(p_30720_);
		return SoundEvents.POLAR_BEAR_WARNING;
	}

	public void playStepSound(BlockPos p_28254_, BlockState p_28255_) {
		this.playSound(SoundEvents.POLAR_BEAR_STEP, 0.15F, 1.0F);
	}

	@Override
	public void positionRider(Entity entity, Entity.MoveFunction moveFunction) {
		if (this.hasPassenger(entity)) {
			double offsetX = 0.0;
			double offsetY = 1.6;
			double offsetZ = -0.3;

			double radYaw = Math.toRadians(this.getYRot());

			double offsetXRotated = offsetX * Math.cos(radYaw) - offsetZ * Math.sin(radYaw);
			double offsetYRotated = offsetY;
			double offsetZRotated = offsetX * Math.sin(radYaw) + offsetZ * Math.cos(radYaw);

			double x = this.getX() + offsetXRotated;
			double y = this.getY() + offsetYRotated;
			double z = this.getZ() + offsetZRotated;

			entity.setPos(x, y, z);
		}
	}

	public void openInventory(Player player) {
		if(player instanceof ServerPlayer serverPlayer && this.isTamed()) {
			NetworkHooks.openScreen(serverPlayer, new SimpleMenuProvider((containerId, inventory, p) ->
					new SmallInvMenu(containerId, inventory, this.inventory, this), this.getDisplayName()), (data) -> {
				data.writeInt(this.getInventorySize());
				data.writeInt(this.getId());
			});
		}}

	@Override
	@Nullable
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance instance, MobSpawnType spawnType, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
		if (data == null) {data = new AgeableMobGroupData(0.2F);}
		setGender(random.nextInt(Gender.values().length));
		setColor();
		return super.finalizeSpawn(serverLevelAccessor, instance, spawnType, data, tag);
	}

	public boolean canParent() {return !this.isVehicle() && !this.isBaby() && this.isInLove();}

	@Override
	public Item fertilizedEgg() {return DDDItems.FERTILIZED_YUTYRANNUS_EGG.get();}

	@Override
	public boolean isSaddle(ItemStack itemStack) {return itemStack.is(DDDItems.YUTYRANNUS_SADDLE.get());}

	@Override
	public DinoCare.BlockBreaking blockBreaking() {return DinoCare.BlockBreaking.MEDIUM;}

	public void setColor() {
		double roll = random.nextDouble(); //our rarity dice roll, from 1-100
		List<YutyrannusModel.Variant> biomeBasedCommon = new ArrayList<>(); //commons based on the biome
		List<YutyrannusModel.Variant> allCommons = new ArrayList<>(); //any common
		for (YutyrannusModel.Variant variant : YutyrannusModel.Variant.values()) {
			boolean matchesBiome = this.getBiomeIn(variant.getBiome());
			if (variant.getRarity() == 0.90) {
				allCommons.add(variant);
				if (matchesBiome) biomeBasedCommon.add(variant);
			} else if (matchesBiome) {
				if (roll < variant.getRarity()) {
					this.setVariant(variant.ordinal());
					return;
				} roll -= variant.getRarity();
			}
		}

		List<YutyrannusModel.Variant> variantList = !biomeBasedCommon.isEmpty() ? biomeBasedCommon : allCommons;
		if (!variantList.isEmpty()) {
			YutyrannusModel.Variant variant = variantList.get(random.nextInt(variantList.size()));
			this.setVariant(variant.ordinal());
		} else this.setVariant(0);
	}

	@Override
	public Item trophy() {return DDDItems.YUTYRANNUS_TROPHY.get();}
}
