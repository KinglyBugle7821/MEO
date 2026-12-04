
package net.numerikal.meo.system.player;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOEffectManager;

public class PlayerFatigue {
    public static void serverTick(ServerPlayer player) {
        float fatigue = player.getAttachedOrElse(
                MEOAttachments.FATIGUE, 0f
        );

        if (player.isSleeping() && player.getSleepTimer() >= 99) {
            player.setAttached(MEOAttachments.FATIGUE, 0f);
            return;
        }

        if (fatigue >= 0.95f) {
            MEOEffectManager.addEffect(player, MobEffects.SLOWNESS, 40, 1);
            MEOEffectManager.addEffect(player, MobEffects.MINING_FATIGUE, 40, 1);
            MEOEffectManager.addEffect(player, MobEffects.WEAKNESS, 40, 1);
        } else if (fatigue >= 0.85f) {
            MEOEffectManager.addEffect(player, MobEffects.SLOWNESS, 40, 0);
            MEOEffectManager.addEffect(player, MobEffects.MINING_FATIGUE, 40, 1);
            MEOEffectManager.addEffect(player, MobEffects.WEAKNESS, 40, 0);

        } else if (fatigue >= 0.70f) {
            MEOEffectManager.addEffect(player, MobEffects.SLOWNESS, 40, 0);
            MEOEffectManager.addEffect(player, MobEffects.MINING_FATIGUE, 40, 0);

        } else if (fatigue >= 0.50f) {
            MEOEffectManager.addEffect(player, MobEffects.MINING_FATIGUE, 40, 0);
        }
        MEOAttachments.keepAttachmentInbound(player, MEOAttachments.FATIGUE, 0f, 0f, 1f);

    }
}
