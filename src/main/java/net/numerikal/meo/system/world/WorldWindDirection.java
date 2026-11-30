
package net.numerikal.meo.system.world;

import net.minecraft.server.level.ServerLevel;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class WorldWindDirection {
    public static boolean serverTick(ServerLevel level) {
        int windDirection = level.getAttachedOrElse(
                MEOAttachments.WIND_DIRECTION, 0
        );

        int direction = level.getAttachedOrElse(
                MEOAttachments.WIND_DIRECTION_TARGET, 0
        );

        if (level.getGameTime() % 12000 == 0) {
            direction = level.getRandom().nextInt(360);

            level.setAttached(
                    MEOAttachments.WIND_DIRECTION_TARGET, direction
            );
        }

        int difference = (direction - windDirection + 540) % 360 - 180;
        int nextDirection = windDirection;

        if (difference > 0) nextDirection = (windDirection + 1) % 360;
        else if (difference < 0) nextDirection = (windDirection + 359) % 360;

        if (nextDirection != windDirection) {
            level.setAttached(MEOAttachments.WIND_DIRECTION, nextDirection);
            return true;
        }
        return false;
    }
}
