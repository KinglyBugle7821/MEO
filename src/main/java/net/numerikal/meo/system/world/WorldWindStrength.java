
package net.numerikal.meo.system.world;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class WorldWindStrength {

    public static boolean serverTick(ServerLevel level) {
        float windStrength = level.getAttachedOrElse(
                MEOAttachments.WIND_STRENGTH, 0.05f
        );

        float targetStrength = level.getAttachedOrElse(
                MEOAttachments.WIND_STRENGTH_TARGET, 0.05f
        );

        if (level.getGameTime() % 4000 == 0) {
            targetStrength = generateWindStrength(level.getRandom());

            level.setAttached(
                    MEOAttachments.WIND_STRENGTH_TARGET,
                    targetStrength
            );
        }

        if (Float.compare(windStrength, targetStrength) == 0) {
            return false;
        }

        float difference = targetStrength - windStrength;

        float nextStrength = windStrength + Math.copySign(
                Math.min(Math.abs(difference), 0.0025f),
                difference
        );

        level.setAttached(
                MEOAttachments.WIND_STRENGTH,
                nextStrength
        );

        return true;
    }

    private static float generateWindStrength(RandomSource random) {
        int chance = random.nextInt(100);

        if (chance < 50) return nextFloat(random, 0.0f, 0.2f);
        if (chance < 75) return nextFloat(random, 0.2f, 0.5f);
        if (chance < 92) return nextFloat(random, 0.5f, 0.8f);

        return nextFloat(random, 0.8f, 1.0f);
    }

    private static float nextFloat(RandomSource random, float min, float max) {
        return min + random.nextFloat() * (max - min);
    }
}
