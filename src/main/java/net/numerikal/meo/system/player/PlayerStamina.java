package net.numerikal.meo.system.player;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOEffects;
import net.numerikal.meo.util.MEOCalculations;

public class PlayerStamina {
    public static void serverTick(ServerPlayer player) {
        if (player.tickCount % 10 != 0) return;

        float stamina = player.getAttachedOrElse(MEOAttachments.STAMINA, 1F);

        if (player.isSprinting()) {
            float staminaDecrease = MEOCalculations.NSCorrelation(player) + MEOCalculations.HSCorrelation(player);
            stamina -= staminaDecrease;
            float fatigue = player.getAttachedOrElse(MEOAttachments.FATIGUE, 0f);
            player.setAttached(MEOAttachments.FATIGUE, Math.min(fatigue + 0.002f, 1));
        }
        else {
            if (player.hasEffect(MEOEffects.FEVER)) stamina += 0.025f;
            else stamina += 0.05f;
        }

        stamina = Math.max(stamina, 0F);

        player.setAttached(MEOAttachments.STAMINA, Math.clamp(stamina, 0F, 1F));

        MobEffectInstance slowness = new MobEffectInstance(MobEffects.SLOWNESS, 5 * 20, 0, false, false, false);

        if (stamina <= 0) {
            player.addEffect(slowness);
        }
    }
}