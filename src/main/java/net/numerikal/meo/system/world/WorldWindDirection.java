
package net.numerikal.meo.system.world;

import net.minecraft.server.level.ServerLevel;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class WorldWindDirection {

    public static boolean serverTick(ServerLevel level) {
        int windDirection = level.getAttachedOrElse(
                MEOAttachments.WIND_DIRECTION, 0
        );

        int targetDirection = level.getAttachedOrElse(
                MEOAttachments.WIND_DIRECTION_TARGET, 0
        );

        if (level.getGameTime() % 12000 == 0) {
            targetDirection = level.getRandom().nextInt(360);

            level.setAttached(
                    MEOAttachments.WIND_DIRECTION_TARGET,
                    targetDirection
            );
        }

        if (windDirection == targetDirection) {
            return false;
        }

        int difference = (targetDirection - windDirection + 540) % 360 - 180;

        if (level.getGameTime() % 4 != 0) {
            return false;
        }

        int nextDirection = difference > 0
                ? (windDirection + 1) % 360
                : (windDirection + 359) % 360;

        level.setAttached(
                MEOAttachments.WIND_DIRECTION,
                nextDirection
        );

        return true;
    }
}
