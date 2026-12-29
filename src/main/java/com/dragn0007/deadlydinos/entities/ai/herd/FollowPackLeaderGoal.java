package com.dragn0007.deadlydinos.entities.ai.herd;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.List;

public class FollowPackLeaderGoal<T extends Mob & PackDino<T>> extends Goal {

    private final T mob;
    private int timeToRecalcPath;
    private int nextStartTick;

    public FollowPackLeaderGoal(T mob) {
        this.mob = mob;
        this.nextStartTick = this.nextStartTick();
    }

    private int nextStartTick() {
        return reducedTickDelay(200 + this.mob.getRandom().nextInt(200) % 20);
    }

    @Override
    public boolean canUse() {
        Pack<T> pack = this.mob.pack();
        if (pack.hasFollowers()) return false;
        if (pack.isFollower()) return true;
        if (this.mob instanceof TamableAnimal tamable && (tamable.isOrderedToSit() || tamable.isInSittingPose())) return false;
        if (this.nextStartTick > 0) {
            --this.nextStartTick;
            return false;
        }
        this.nextStartTick = this.nextStartTick();

        @SuppressWarnings("unchecked")
        Class<T> type = (Class<T>) this.mob.getClass();
        List<T> nearby = this.mob.level().getEntitiesOfClass(type, this.mob.getBoundingBox().inflate(8.0D),
                other -> other.pack().canBeFollowed() || !other.pack().isFollower());
        T leader = nearby.stream().filter(other -> other.pack().canBeFollowed()).findAny().orElse(this.mob);
        leader.pack().addFollowers(nearby.stream().filter(other -> !other.pack().isFollower()));
        return pack.isFollower();
    }

    @Override
    public boolean canContinueToUse() {
        return this.mob.pack().isFollower() && this.mob.pack().inRangeOfLeader();
    }

    @Override
    public void start() {
        this.timeToRecalcPath = 0;
    }

    @Override
    public void stop() {
        this.mob.pack().stopFollowing();
    }

    @Override
    public void tick() {
        if (--this.timeToRecalcPath > 0) return;
        this.timeToRecalcPath = this.adjustedTickDelay(10);

        T leader = this.mob.pack().leader();
        if (leader == null) return;
        if (this.mob.distanceToSqr(leader) > 16.0D) {
            this.mob.getNavigation().moveTo(leader, 1.0D);
        } else {
            this.mob.getNavigation().stop();
        }
    }
}
