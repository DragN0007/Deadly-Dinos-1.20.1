package com.dragn0007.deadlydinos.entities.reins;

import com.dragn0007.deadlydinos.entities.AbstractDinoMount;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

import java.util.Optional;

public class ReinsRenderHelper {
    private ReinsRenderHelper() {}

    @Nullable private static Entity anchorEntity = null;
    @Nullable private static GeoBone anchorBone = null;

    public static void apply(BakedGeoModel model, Object animatable, boolean isReRender) {
        boolean held = animatable instanceof AbstractDinoMount reins && reins.isHeldByReins();
        Optional<GeoBone> reinsBone = model.getBone("reins");
        Optional<GeoBone> rightReinsBone = model.getBone("right");
        Optional<GeoBone> leftReinsBone = model.getBone("left");

        rightReinsBone.ifPresent(bone -> {
            bone.setHidden(held);
            bone.setTrackingMatrices(held);
        });

        leftReinsBone.ifPresent(bone -> {
            bone.setHidden(held);
            bone.setTrackingMatrices(held);
        });

        if (animatable instanceof Entity entity) {
            if (!isReRender || entity != anchorEntity) anchorEntity = entity;
        }

        anchorBone = reinsBone.orElse(null);
    }

    @Nullable
    public static Vec3 ropeAnchor(Entity entity) {
        if (entity != anchorEntity || anchorBone == null || !(entity instanceof LivingEntity living)) return null;
        Vector3d bit = anchorBone.getLocalPosition();
        float partialTick = Minecraft.getInstance().getPartialTick();
        double angle = Mth.lerp(partialTick, living.yBodyRotO, living.yBodyRot) * Mth.DEG_TO_RAD + Mth.HALF_PI;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        double z = cos * bit.x + sin * bit.z;
        double x = sin * bit.x - cos * bit.z;
        return new Vec3(x, bit.y, z);
    }
}
