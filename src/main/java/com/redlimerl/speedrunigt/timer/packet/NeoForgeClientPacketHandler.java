package com.redlimerl.speedrunigt.timer.packet;

import net.minecraft.client.MinecraftClient;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class NeoForgeClientPacketHandler {
    private NeoForgeClientPacketHandler() {}

    public static <T extends TimerPacket<?>> void handle(T payload, IPayloadContext context) {
        payload.receiveServer2ClientPacket(MinecraftClient.getInstance());
    }
}
