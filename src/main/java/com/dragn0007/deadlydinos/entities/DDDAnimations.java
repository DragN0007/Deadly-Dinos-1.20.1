package com.dragn0007.deadlydinos.entities;

import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;

public class DDDAnimations {
    public static final RawAnimation ATTACK = RawAnimation.begin().thenPlay("attack");
    public static <T extends LivingEntity & GeoAnimatable> AnimationController<T> genericAttackAnimation(T animatable, RawAnimation attackAnimation) {
        return new AnimationController<>(animatable, "attack", 1, state -> {
            if (animatable.swinging) return state.setAndContinue(attackAnimation);
            state.getController().forceAnimationReset();
            return PlayState.STOP;
        });
    }

    public static final RawAnimation WALK_BACKWARDS = RawAnimation.begin().then("walk_backwards", Animation.LoopType.LOOP);
    public static final RawAnimation IDLE = RawAnimation.begin().then("idle", Animation.LoopType.LOOP);
    public static final RawAnimation WALK = RawAnimation.begin().then("walk", Animation.LoopType.LOOP);
    public static final RawAnimation RUN = RawAnimation.begin().then("run", Animation.LoopType.LOOP);
    public static final RawAnimation SPRINT = RawAnimation.begin().then("sprint", Animation.LoopType.LOOP);
    public static final RawAnimation STALK = RawAnimation.begin().then("stalk", Animation.LoopType.LOOP);
    public static final RawAnimation JUMP = RawAnimation.begin().then("jump", Animation.LoopType.PLAY_ONCE);
    public static final RawAnimation SWIM = RawAnimation.begin().then("swim", Animation.LoopType.LOOP);
    public static final RawAnimation JUMP_LOOP = RawAnimation.begin().then("jump", Animation.LoopType.LOOP);
    public static final RawAnimation CLIMB = RawAnimation.begin().then("climb", Animation.LoopType.LOOP);
    public static final RawAnimation SIT = RawAnimation.begin().then("sit", Animation.LoopType.LOOP);
    public static final RawAnimation SHOULDER_SIT = RawAnimation.begin().then("shoulder_sit", Animation.LoopType.LOOP);
    public static final RawAnimation MOVE = RawAnimation.begin().then("move", Animation.LoopType.LOOP);
    public static final RawAnimation FLAP = RawAnimation.begin().then("flap", Animation.LoopType.LOOP);
    public static final RawAnimation FLY = RawAnimation.begin().then("fly", Animation.LoopType.LOOP);
    public static final RawAnimation SWIM_IDLE = RawAnimation.begin().then("swim_idle", Animation.LoopType.LOOP);
    public static final RawAnimation SPRINT_SWIM = RawAnimation.begin().then("sprint_swim", Animation.LoopType.LOOP);
    public static final RawAnimation ANOMALY_IDLE = RawAnimation.begin().then("anomaly_idle", Animation.LoopType.LOOP);
    public static final RawAnimation ANOMALY_WALK = RawAnimation.begin().then("anomaly_walk", Animation.LoopType.LOOP);
    public static final RawAnimation ANOMALY_SPRINT = RawAnimation.begin().then("anomaly_sprint", Animation.LoopType.LOOP);
}