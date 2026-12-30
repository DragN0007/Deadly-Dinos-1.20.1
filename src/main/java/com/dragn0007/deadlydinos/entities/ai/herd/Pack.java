package com.dragn0007.deadlydinos.entities.ai.herd;

import net.minecraft.world.entity.Mob;

import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Pack<T extends Mob & PackDino<T>> {

    private final T mob;
    private final Supplier<Integer> maxSize;
    @Nullable
    private T leader;
    private int size = 1;

    public Pack(T mob, Supplier<Integer> maxSize) {
        this.mob = mob;
        this.maxSize = maxSize;
    }

    @Nullable
    public T leader() {return this.leader;}
    public boolean hasFollowers() {return this.size > 1;}
    public boolean isFollower() {return this.leader != null && this.leader.isAlive();}
    public boolean canBeFollowed() {return this.hasFollowers() && this.size < this.maxSize.get();}
    public boolean inRangeOfLeader() {return this.leader != null && this.mob.distanceToSqr(this.leader) <= 121.0D;}

    public void addFollowers(Stream<T> others) {
        others.limit(Math.max(0, this.maxSize.get() - this.size))
                .filter(other -> other != this.mob)
                .forEach(other -> other.pack().startFollowing(this.mob));
    }

    public void startFollowing(T newLeader) {
        this.leader = newLeader;
        newLeader.pack().size++;
    }

    public void stopFollowing() {
        if (this.leader != null) {
            this.leader.pack().size--;
            this.leader = null;
        }
    }

    public void tick() {
        if (this.mob.level().isClientSide || !this.hasFollowers() || this.mob.getRandom().nextInt(200) != 0) return;
        this.size = 1 + this.mob.level().getEntitiesOfClass(Mob.class, this.mob.getBoundingBox().inflate(20.0D),
                other -> other instanceof PackDino<?> member && member.pack().leader() == this.mob).size();
    }
}
