package com.dragn0007.deadlydinos.client;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.entities.AbstractDinoMount;
import com.dragn0007.deadlydinos.network.DDDNetwork;
import com.dragn0007.deadlydinos.network.RemoveHalterPacket;
import com.dragn0007.deadlydinos.network.ToggleReinsPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Predicate;


//author: Mothfet
@Mod.EventBusSubscriber(modid = DeadlyDinos.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ReinsClientHandler {
    private static final boolean DEBUG_SHOW_ZONES = false;

    private static int lastToggleTick = -100;
    private static int lastHalterTick = -100;

    @SubscribeEvent
    public static void onUseKey(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isUseItem() || event.getHand() != InteractionHand.MAIN_HAND) return;
        if (Screen.hasControlDown()) return; // ctrl + right-click is for the halter (onHalterKey)

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null) {
            return;
        }

        AbstractDinoMount best = findHead(mc, player, (AbstractDinoMount mount) -> mount.canTakeReins(player));
        if (best == null) return;

        event.setCanceled(true);
        event.setSwingHand(true);

        if (player.tickCount - lastToggleTick < 10) return;
        lastToggleTick = player.tickCount;
        DDDNetwork.INSTANCE.sendToServer(new ToggleReinsPacket(best.getId()));
    }

    // ctrl + right-click the head with an empty hand: take the halter off (owner only)
    @SubscribeEvent
    public static void onHalterKey(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isUseItem() || event.getHand() != InteractionHand.MAIN_HAND) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null) return;
        if (!Screen.hasControlDown() || !player.getMainHandItem().isEmpty()) return;

        AbstractDinoMount best = findHead(mc, player, (AbstractDinoMount mount) -> mount.isHaltered() && !mount.isVehicle());
        if (best == null) return;

        // don't hit the mount
        event.setCanceled(true);
        event.setSwingHand(true);

        if (player.tickCount - lastHalterTick < 10) return;
        lastHalterTick = player.tickCount;
        DDDNetwork.INSTANCE.sendToServer(new RemoveHalterPacket(best.getId()));
    }

    // the nearest mount whose head (see headZones) the player is looking at, for which allowed is true.
    // Null if there's none, or if a block or another entity is in the way.
    @Nullable
    private static AbstractDinoMount findHead(Minecraft mc, LocalPlayer player, Predicate<AbstractDinoMount> allowed) {
        float partial = mc.getFrameTime();
        Vec3 eye = player.getEyePosition(partial);
        Vec3 look = player.getViewVector(partial);
        double reach = player.getEntityReach();
        Vec3 end = eye.add(look.scale(reach));

        AbstractDinoMount best = null;
        double bestDist = Double.MAX_VALUE;
        for (AbstractDinoMount mount : mc.level.getEntitiesOfClass(AbstractDinoMount.class, player.getBoundingBox().inflate(reach + 3))) {
            if (!allowed.test(mount)) continue;
            for (AABB zone : headZones(mount, partial)) {
                Optional<Vec3> hit = zone.clip(eye, end);
                if (hit.isPresent()) {
                    double dist = eye.distanceToSqr(hit.get());
                    if (dist < bestDist) {
                        bestDist = dist;
                        best = mount;
                    }
                }
            }
        }
        if (best == null) return null;

        HitResult normalHit = mc.hitResult;
        if (normalHit != null && normalHit.getType() != HitResult.Type.MISS
                && !(normalHit instanceof EntityHitResult entityHit && entityHit.getEntity() == best)
                && eye.distanceToSqr(normalHit.getLocation()) < bestDist) {
            return null;
        }
        return best;
    }

    private static AABB[] headZones(AbstractDinoMount mount, float partial) {
        float yaw = Mth.rotLerp(partial, mount.yBodyRotO, mount.yBodyRot) * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        Vec3 base = mount.getPosition(partial);
        double w = mount.getBbWidth();
        double h = mount.getBbHeight();

        Vec3 neck = base.add(forward.scale(w * 1)).add(0, h * 1, 0);
        Vec3 head = base.add(forward.scale(w * 1)).add(0, h * 1, 0);

        return new AABB[] {
                AABB.ofSize(neck, 1.0, 1.0, 1.0),
                AABB.ofSize(head, 1.0, 1.0, 1.0)
        };
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (!DEBUG_SHOW_ZONES || event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cam = event.getCamera().getPosition();
        float partial = event.getPartialTick();
        MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
        VertexConsumer lines = buffers.getBuffer(RenderType.lines());

        for (AbstractDinoMount mount : mc.level.getEntitiesOfClass(AbstractDinoMount.class, mc.player.getBoundingBox().inflate(8))) {
            for (AABB zone : headZones(mount, partial)) {
                // boxes are drawn relative to the camera
                LevelRenderer.renderLineBox(poseStack, lines, zone.move(-cam.x, -cam.y, -cam.z), 1.0F, 0.0F, 0.0F, 1.0F);
            }
        }
        buffers.endBatch(RenderType.lines());
    }
}