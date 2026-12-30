package com.dragn0007.deadlydinos.util;

import net.minecraftforge.common.ForgeConfigSpec;

public class DeadlyDinosClientConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue PRED_EYE_EMISSION;
    public static final ForgeConfigSpec.BooleanValue PREY_EYE_EMISSION;
    public static final ForgeConfigSpec.BooleanValue ALTERNATIVE_HALTER;

    static {
        BUILDER.push("General");
        PRED_EYE_EMISSION = BUILDER.comment("Should carnivorous dinosaurs have glowing (emissive) eyes at night?")
                .define("Predator Eye Emission", true);
        PREY_EYE_EMISSION = BUILDER.comment("Should herbivorous dinosaurs have glowing (emissive) eyes at night?")
                .define("Prey Eye Emission", false);
        ALTERNATIVE_HALTER = BUILDER.comment("Should halters look more like a bridle instead of a muzzle?")
                .define("Bridle-Like Halters", false);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
