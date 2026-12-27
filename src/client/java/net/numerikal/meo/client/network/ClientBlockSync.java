package net.numerikal.meo.client.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.network.payload.PlaceBlockPayload;

public final class ClientBlockSync {
    private ClientBlockSync() {}

    public static boolean placeBlockAndSync(BlockPos pos, BlockState state) {
        Minecraft client = Minecraft.getInstance();
        ClientLevel level = client.level;
        if (level == null) return false;

        BlockPos immutablePos = pos.immutable();
        level.setBlock(immutablePos, state, Block.UPDATE_ALL);
        if (client.getConnection() != null) {
            ClientPlayNetworking.send(new PlaceBlockPayload(immutablePos, state));
        }
        return true;
    }

    public static boolean placeBlockAndSync(BlockPos pos, Block block) {
        return placeBlockAndSync(pos, block.defaultBlockState());
    }
}
