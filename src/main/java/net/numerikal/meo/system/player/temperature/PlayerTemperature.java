package net.numerikal.meo.system.player.temperature;

import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOEffects;

public class PlayerTemperature {
    private static final float COLD_COUGH_THRESHOLD = 35.2f;
    private static final int COLD_COUGH_EXPOSURE_TICKS = 5 * 60 * 20;

    public static void serverTick(ServerPlayer player) {
        if (player.tickCount % 10 == 0) {
            MEOTempMech.tempMech(player);
        }

        if (player.tickCount % 20 != 0) return;

        float temperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37f);
        if (temperature < COLD_COUGH_THRESHOLD) {
            int exposureTicks = player.getAttachedOrElse(MEOAttachments.COLD_EXPOSURE_TICK, 0) + 20;
            if (exposureTicks >= COLD_COUGH_EXPOSURE_TICKS) {
                player.addEffect(new MobEffectInstance(MEOEffects.COUGHING, 20 * 60, 0, false, false, true));
                exposureTicks = 0;
            }
            player.setAttached(MEOAttachments.COLD_EXPOSURE_TICK, exposureTicks);
        } else {
            player.setAttached(MEOAttachments.COLD_EXPOSURE_TICK, 0);
        }
    }
}
