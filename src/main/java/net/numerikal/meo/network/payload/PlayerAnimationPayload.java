package net.numerikal.meo.network.payload;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.numerikal.meo.MEO;

public record PlayerAnimationPayload(int entityId, int animationKey)
        implements CustomPacketPayload {
    public static final Type<PlayerAnimationPayload> TYPE =
            new Type<>(MEO.id("player_animation"));

    public static final StreamCodec<RegistryFriendlyByteBuf, PlayerAnimationPayload> CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, PlayerAnimationPayload::entityId,
                    ByteBufCodecs.VAR_INT, PlayerAnimationPayload::animationKey,
                    PlayerAnimationPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}