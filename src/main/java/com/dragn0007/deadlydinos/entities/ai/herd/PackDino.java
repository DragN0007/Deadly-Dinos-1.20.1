package com.dragn0007.deadlydinos.entities.ai.herd;

import net.minecraft.world.entity.Mob;

public interface PackDino<T extends Mob & PackDino<T>> {

    Pack<T> pack();

    default boolean isFollower() {return this.pack().isFollower();}
    default boolean hasFollowers() {return this.pack().hasFollowers();}
}
