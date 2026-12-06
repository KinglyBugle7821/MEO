package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.numerikal.meo.MEO;

public record RopeClimbingPayload(boolean active) implements CustomPacketPayload {
    public static final Type<RopeClimbingPayload> TYPE = new Type<>(MEO.id("rope_climbing"));
    public static final StreamCodec<RegistryFriendlyByteBuf, RopeClimbingPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            RopeClimbingPayload::active,
            RopeClimbingPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
