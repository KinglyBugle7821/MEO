package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.numerikal.meo.MEO;

public record KnappingSyncPayload(boolean active, int progress) implements CustomPacketPayload {
    public static final Type<KnappingSyncPayload> TYPE = new Type<>(MEO.id("knapping_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, KnappingSyncPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            KnappingSyncPayload::active,
            ByteBufCodecs.VAR_INT,
            KnappingSyncPayload::progress,
            KnappingSyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
