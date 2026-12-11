package com.redlimerl.speedrunigt.timer.packet;

import com.redlimerl.speedrunigt.timer.packet.packets.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.DirectionalPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class TimerPackets {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registerPacket(registrar, TimerInitializePacket.IDENTIFIER, TimerInitializePacket.CODEC);
        registerPacket(registrar, TimerStartPacket.IDENTIFIER, TimerStartPacket.CODEC);
        registerPacket(registrar, TimerCompletePacket.IDENTIFIER, TimerCompletePacket.CODEC);
        registerPacket(registrar, TimerUncompletedPacket.IDENTIFIER, TimerUncompletedPacket.CODEC);
        registerPacket(registrar, TimerChangeCategoryPacket.IDENTIFIER, TimerChangeCategoryPacket.CODEC);
        registerPacket(registrar, TimerDataConditionPacket.IDENTIFIER, TimerDataConditionPacket.CODEC);
        registerPacket(registrar, TimerCustomConditionPacket.IDENTIFIER, TimerCustomConditionPacket.CODEC);
        registerPacket(registrar, TimerTimelinePacket.IDENTIFIER, TimerTimelinePacket.CODEC);
        registerPacket(registrar, TimerAchieveAdvancementPacket.IDENTIFIER, TimerAchieveAdvancementPacket.CODEC);
        registerPacket(registrar, TimerAchieveCriteriaPacket.IDENTIFIER, TimerAchieveCriteriaPacket.CODEC);
    }

    private static <T extends TimerPacket<?>> void registerPacket(PayloadRegistrar registrar,
                                                                   CustomPayload.Id<T> id,
                                                                   PacketCodec<RegistryByteBuf, T> codec) {
        registrar.playBidirectional(id, codec, new DirectionalPayloadHandler<>(
                NeoForgeClientPacketHandler::handle,
                (payload, context) -> payload.receiveClient2ServerPacket(context.player().getServer())
        ));
    }
}
