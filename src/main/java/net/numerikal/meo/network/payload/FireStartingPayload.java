package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.numerikal.meo.MEO;

public record FireStartingPayload(boolean active) implements CustomPacketPayload {
    public static final Type<FireStartingPayload> TYPE = new Type<>(MEO.id("fire_starting_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, FireStartingPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            FireStartingPayload::active,
            FireStartingPayload::new
    );
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
