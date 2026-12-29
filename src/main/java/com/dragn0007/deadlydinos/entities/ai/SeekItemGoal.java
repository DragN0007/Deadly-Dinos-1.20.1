package com.dragn0007.deadlydinos.entities.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.function.Predicate;

public class SeekItemGoal extends Goal {

    protected final Mob mob;
    private final Predicate<ItemEntity> wanted;
    private final double speed;
    private final double reachSqr;
    @Nullable
    protected ItemEntity item;
    private int repathDelay;

    public SeekItemGoal(Mob mob, Predicate<ItemEntity> wanted, double speed, double reachSqr) {
        this.mob = mob;
        this.wanted = wanted;
        this.speed = speed;
        this.reachSqr = reachSqr;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    // for extra conditions (not tamed, not sitting, etc)
    protected boolean canSeek() {
        return true;
    }

    // what happens when it reaches the item (default = eats it)
    protected void onReach(ItemEntity itemEntity) {
        ItemStack stack = itemEntity.getItem();
        stack.shrink(1);
        if (stack.isEmpty()) itemEntity.discard();
    }

    @Override
    public boolean canUse() {
        if (!this.canSeek() || this.mob.getRandom().nextInt(reducedTickDelay(10)) != 0) return false;
        this.item = this.mob.level().getEntitiesOfClass(ItemEntity.class, this.mob.getBoundingBox().inflate(8.0D), this.wanted)
                .stream().min(Comparator.comparingDouble(this.mob::distanceToSqr)).orElse(null);
        return this.item != null;
    }

    @Override
    public boolean canContinueToUse() {
        return this.item != null && this.wanted.test(this.item) && this.canSeek() && this.mob.distanceToSqr(this.item) < 256.0D;
    }

    @Override
    public void start() {
        this.repathDelay = 0;
    }

    @Override
    public void stop() {
        this.item = null;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (this.item == null) return;
        if (--this.repathDelay <= 0) {
            this.repathDelay = this.adjustedTickDelay(10);
            this.mob.getNavigation().moveTo(this.item, this.speed);
        }
        if (this.mob.distanceToSqr(this.item) < this.reachSqr) {
            this.onReach(this.item);
            this.item = null;
        }
    }
}
