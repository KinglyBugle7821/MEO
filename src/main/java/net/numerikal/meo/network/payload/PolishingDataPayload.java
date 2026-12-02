package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;

public record PolishingDataPayload(boolean active) implements CustomPacketPayload {
    public static final Identifier POLISHING_DATA_PAYLOAD_ID = MEO.id("polishing_data_id");

    public static final Type<PolishingDataPayload> TYPE = new Type<>(POLISHING_DATA_PAYLOAD_ID);

    public static final StreamCodec<RegistryFriendlyByteBuf, PolishingDataPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            PolishingDataPayload::active,
            PolishingDataPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
