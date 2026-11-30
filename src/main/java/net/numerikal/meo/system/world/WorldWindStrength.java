package net.numerikal.meo.system.world;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class WorldWindStrength {
    public static boolean serverTick(ServerLevel level) {
        float windStrength = level.getAttachedOrElse(MEOAttachments.WIND_STRENGTH, 0.05f);

        float strength = level.getAttachedOrElse(MEOAttachments.WIND_STRENGTH_TARGET, 0.05f);

        if (level.getGameTime() % 4000 == 0) {
            RandomSource random = level.getRandom();
            int randomChance = random.nextInt(1, 100);

            if (randomChance < 50) strength *= nextFloat(random, 0f, 0.2f);
            else if (randomChance < 75) strength *= nextFloat(random, 0.2f, 0.5f);
            else if (randomChance < 92) strength *= nextFloat(random, 0.5f, 0.8f);
            else strength *= nextFloat(random, 0.8f, 1f);

            level.setAttached(MEOAttachments.WIND_STRENGTH_TARGET, strength);
        }

        float difference = strength - windStrength;
        float nextStrength = windStrength;

        if (difference > 0) nextStrength = Math.min(windStrength + 0.01f, 1f);
        else if (difference < 0) nextStrength = Math.max(windStrength - 0.01f, 0f);

        if (Float.compare(nextStrength, windStrength) != 0) {
            level.setAttached(MEOAttachments.WIND_STRENGTH, nextStrength);
            return true;
        }
        return false;
    }

    public static float nextFloat(RandomSource random, float min, float max) {
        return min + random.nextFloat() * (max - min);
    }
}
