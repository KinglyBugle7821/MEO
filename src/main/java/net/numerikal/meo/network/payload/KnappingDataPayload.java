package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;

public record KnappingDataPayload(boolean isStroke, int hitPosition) implements CustomPacketPayload {
    public static final Identifier KNAPPING_DATA_PAYLOAD_ID = MEO.id("knapping_data_id");

    public static final Type<KnappingDataPayload> TYPE = new Type<>(KNAPPING_DATA_PAYLOAD_ID);

    public static final StreamCodec<RegistryFriendlyByteBuf, KnappingDataPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            KnappingDataPayload::isStroke,
            ByteBufCodecs.VAR_INT,
            KnappingDataPayload::hitPosition,
            KnappingDataPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
