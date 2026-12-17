package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.numerikal.meo.MEO;

public record CoughShakePayload() implements CustomPacketPayload {
    public static final Type<CoughShakePayload> TYPE = new Type<>(MEO.id("cough_shake"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CoughShakePayload> CODEC = StreamCodec.unit(new CoughShakePayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
