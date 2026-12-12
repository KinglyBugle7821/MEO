package net.numerikal.meo.system.player;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class PlayerWetness {
    public static void serverTick(ServerPlayer player) {
        if (player.tickCount % 20 == 0){
            Level level = player.level();
            BlockPos pos = player.blockPosition();

            float wetness = player.getAttachedOrElse(MEOAttachments.WETNESS, 0F);
            if (player.isInWater()) {
                wetness += 1;
            } else if (player.isInShallowWater()) {
                wetness += 0.5f;
            } else if (level.isRainingAt(pos) && level.isThundering()) {
                wetness += 1.0f / 15.0f;
            } else if (level.isRainingAt(pos)) {
                wetness += 1.0f / 30.0f;
            } else {
                float biomeTemp = level.getBiome(pos).value().getBaseTemperature();
                float dryingRate = (1.0f / 80.0f) * Math.clamp(0.3f + biomeTemp, 0.1f, 1.5f);
                wetness -= dryingRate;
            }

            player.setAttached(MEOAttachments.WETNESS, Math.clamp(wetness, 0.0f, 1.0f));
        }
    }
}
