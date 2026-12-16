package net.numerikal.meo.network.payload;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.MEO;

/**
 * Sent by the client after it predicts a block placement so the common side can apply the same change.
 */
public record PlaceBlockPayload(BlockPos pos, BlockState state) implements CustomPacketPayload {
    public static final Type<PlaceBlockPayload> TYPE = new Type<>(MEO.id("place_block"));

    public static final StreamCodec<RegistryFriendlyByteBuf, PlaceBlockPayload> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            PlaceBlockPayload::pos,
            ByteBufCodecs.fromCodecWithRegistries(BlockState.CODEC),
            PlaceBlockPayload::state,
            PlaceBlockPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
