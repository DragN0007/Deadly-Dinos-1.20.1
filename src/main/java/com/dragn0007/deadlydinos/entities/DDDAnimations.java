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

    public static final RawAnimation IDLE = RawAnimation.begin().then("idle", Animation.LoopType.LOOP);
    public static final RawAnimation WALK = RawAnimation.begin().then("walk", Animation.LoopType.LOOP);
    public static final RawAnimation RUN = RawAnimation.begin().then("run", Animation.LoopType.LOOP);
    public static final RawAnimation SPRINT = RawAnimation.begin().then("sprint", Animation.LoopType.LOOP);
    public static final RawAnimation STALK = RawAnimation.begin().then("stalk", Animation.LoopType.LOOP);
    public static final RawAnimation JUMP = RawAnimation.begin().then("jump", Animation.LoopType.PLAY_ONCE);
    public static final RawAnimation SWIM = RawAnimation.begin().then("swim", Animation.LoopType.LOOP);
}