package com.dragn0007.deadlydinos.network;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.entities.AbstractDinoMount;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = DeadlyDinos.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DDDNetwork {

    public static class HandleSpeedRequest {
        public final int speedMod;

        public HandleSpeedRequest(int speedMod) {this.speedMod = speedMod;}

        public static void encode(HandleSpeedRequest msg, FriendlyByteBuf buffer) {buffer.writeInt(msg.speedMod);}

        public static HandleSpeedRequest decode(FriendlyByteBuf buffer) {
            return new HandleSpeedRequest(buffer.readInt());
        }

        public static void handle(HandleSpeedRequest msg, Supplier<NetworkEvent.Context> context) {
            NetworkEvent.Context ctx = context.get();
            ctx.enqueueWork(() -> {
                ServerPlayer player = ctx.getSender();
                if(player != null) {
                    if(player.getVehicle() instanceof AbstractDinoMount dinoMount) {
                        dinoMount.handleSpeedRequest(msg.speedMod);
                    }
                }
            });
            ctx.setPacketHandled(true);
        }
    }

    public static class ToggleTillerPowerRequest {
        private final int id;

        public ToggleTillerPowerRequest(int id) {this.id = id;}

        public static void encode(ToggleTillerPowerRequest msg, FriendlyByteBuf buffer) {buffer.writeInt(msg.id);}

        public static ToggleTillerPowerRequest decode(FriendlyByteBuf buffer) {
            return new ToggleTillerPowerRequest(buffer.readInt());
        }

        public static void handle(ToggleTillerPowerRequest msg, Supplier<NetworkEvent.Context> context) {
            ServerPlayer player = context.get().getSender();
            if(player != null) {
                if(player.level().getEntity(msg.id) instanceof AbstractDinoMount dinoMount) {
                    dinoMount.cycleMode();
                }
            }
        }
    }

    public static class ToggleBattlePowerRequest {
        private final int id;

        public ToggleBattlePowerRequest(int id) {this.id = id;}

        public static void encode(ToggleBattlePowerRequest msg, FriendlyByteBuf buffer) {buffer.writeInt(msg.id);}

        public static ToggleBattlePowerRequest decode(FriendlyByteBuf buffer) {
            return new ToggleBattlePowerRequest(buffer.readInt());
        }

        public static void handle(ToggleBattlePowerRequest msg, Supplier<NetworkEvent.Context> context) {
            ServerPlayer player = context.get().getSender();
            if(player != null) {
                if(player.level().getEntity(msg.id) instanceof AbstractDinoMount dinoMount) {
                    dinoMount.cycleBattleMode();
                }
            }
        }
    }

    public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), message);
    }

    public static <MSG> void sendToTracking(MSG message, Entity entity) {
        INSTANCE.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), message);
    }

    public static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(DeadlyDinos.MODID, "ddd_network"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    @SubscribeEvent
    public static void commonSetupEvent(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            INSTANCE.registerMessage(0, HandleSpeedRequest.class, HandleSpeedRequest::encode, HandleSpeedRequest::decode, HandleSpeedRequest::handle);
            INSTANCE.registerMessage(1, ToggleTillerPowerRequest.class, ToggleTillerPowerRequest::encode, ToggleTillerPowerRequest::decode, ToggleTillerPowerRequest::handle);
            INSTANCE.registerMessage(2, ToggleBattlePowerRequest.class, ToggleBattlePowerRequest::encode, ToggleBattlePowerRequest::decode, ToggleBattlePowerRequest::handle);
            INSTANCE.registerMessage(3, SyncReinsPacket.class, SyncReinsPacket::encode, SyncReinsPacket::decode, SyncReinsPacket::handle);
            INSTANCE.registerMessage(4, ToggleReinsPacket.class, ToggleReinsPacket::encode, ToggleReinsPacket::decode, ToggleReinsPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
            INSTANCE.registerMessage(5, RemoveHalterPacket.class, RemoveHalterPacket::encode, RemoveHalterPacket::decode, RemoveHalterPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        });
    }
}
