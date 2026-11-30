package net.numerikal.meo.system.world;

import net.minecraft.server.level.ServerLevel;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class WorldSeasons {
    public static boolean serverTick(ServerLevel level) {
        if (level.getGameTime() % 600 == 0) {
            int seasonId = level.getAttachedOrElse(MEOAttachments.SEASON, 0);
            int nextSeasonId = (seasonId + 1) % 4;
            level.setAttached(MEOAttachments.SEASON, nextSeasonId);
            return nextSeasonId != seasonId;
        }
        return false;
    }
}
