package com.redlimerl.speedrunigt.timer.packet;

import net.minecraft.client.MinecraftClient;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Collection;

public class TimerPacketUtils {

    public static void sendClient2ServerPacket(MinecraftClient client, TimerPacket<?> packet) {
        if (client.getNetworkHandler() != null) PacketDistributor.sendToServer(packet);
    }

    public static void sendServer2ClientPacket(Collection<ServerPlayerEntity> players, TimerPacket<?> packet) {
        for (ServerPlayerEntity player : players) sendServer2ClientPacket(player, packet);
    }

    public static void sendServer2ClientPacket(MinecraftServer server, TimerPacket<?> packet) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) sendServer2ClientPacket(player, packet);
    }

    public static void sendServer2ClientPacket(ServerPlayerEntity player, TimerPacket<?> packet) {
        PacketDistributor.sendToPlayer(player, packet);
    }
}
