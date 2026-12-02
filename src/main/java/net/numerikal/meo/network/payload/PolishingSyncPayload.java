package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.numerikal.meo.MEO;

public record PolishingSyncPayload(boolean active, int progress) implements CustomPacketPayload {
    public static final Type<PolishingSyncPayload> TYPE = new Type<>(MEO.id("polishing_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, PolishingSyncPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            PolishingSyncPayload::active,
            ByteBufCodecs.VAR_INT,
            PolishingSyncPayload::progress,
            PolishingSyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
