package com.dragn0007.deadlydinos.client;

import com.dragn0007.deadlydinos.entities.TailSwing;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

// shared head / tail bone movement for dino models
public final class DinoLook {

    private static final float HEAD_YAW = 25.0F;
    private static final float TAIL_YAW_MOVING = 25.0F;
    private static final float TAIL_YAW_STILL = 10.F;
    private static final float TAIL_SWING_MAX = 20.0F * Mth.DEG_TO_RAD;
    private static final String[] TAILS = {"tail1", "tail2", "tail3"};

    private DinoLook() {}

    // neck / head follow look direction
    public static void head(GeoModel<?> model, AnimationState<?> state, String... bones) {
        EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
        float pitch = data.headPitch() * Mth.DEG_TO_RAD;
        float yaw = Mth.clamp(data.netHeadYaw(), -HEAD_YAW, HEAD_YAW) * Mth.DEG_TO_RAD;
        for (String name : bones) {
            CoreGeoBone bone = model.getAnimationProcessor().getBone(name);
            if (bone == null) continue;
            bone.setRotX(bone.getRotX() + pitch);
            bone.setRotY(bone.getRotY() + yaw);
        }
    }

    // tail1 / tail2 / tail3 swing opposite the head; wider swing while moving
    public static void tail(GeoModel<?> model, AnimationState<?> state, Entity dino) {
        EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
        double x = dino.getX() - dino.xo;
        double z = dino.getZ() - dino.zo;
        float limit = (x * x + z * z) > 0.0001 ? TAIL_YAW_MOVING : TAIL_YAW_STILL;
        float yaw = Mth.clamp(data.netHeadYaw(), -limit, limit) * Mth.DEG_TO_RAD;
        for (String name : TAILS) {
            CoreGeoBone bone = model.getAnimationProcessor().getBone(name);
            if (bone == null) bone.setRotY(bone.getRotY() - yaw);
        }
    }

    // tail lags behind body turns
    public static void tailSwing(GeoModel<?> model, LivingEntity dino, TailSwing swing) {
        float partialTick = Minecraft.getInstance().getPartialTick();
        float rot = Mth.rotLerp(partialTick, dino.yBodyRotO, dino.yBodyRot);
        float amt = Mth.degreesDifference(swing.bodyRot, rot) / 3 * Mth.DEG_TO_RAD;

        for (int i = 0; i < TAILS.length; i++) {
            CoreGeoBone bone = model.getAnimationProcessor().getBone(TAILS[i]);
            if (bone == null) continue;
            float target = bone.getRotY();
            float swung = Mth.clamp(amt + swing.tailRot[i], -TAIL_SWING_MAX, TAIL_SWING_MAX);
            float step = (target - swing.tailRot[i]) / 40 * partialTick;
            bone.setRotY(swung + step);
            swing.tailRot[i] = bone.getRotY();
        }
        swing.bodyRot = rot;
    }
}
