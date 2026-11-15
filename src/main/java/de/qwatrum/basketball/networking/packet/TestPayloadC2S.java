package de.qwatrum.basketball.networking.packet;

import de.qwatrum.basketball.Basketball;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record TestPayloadC2S(String name, double x, double y, double z) implements CustomPacketPayload {

    public static final Type<TestPayloadC2S> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "test_payload")
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, TestPayloadC2S> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            TestPayloadC2S::name,
            ByteBufCodecs.DOUBLE,
            TestPayloadC2S::x,
            ByteBufCodecs.DOUBLE,
            TestPayloadC2S::y,
            ByteBufCodecs.DOUBLE,
            TestPayloadC2S::z,
            TestPayloadC2S::new

    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
