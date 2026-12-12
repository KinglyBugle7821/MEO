package net.numerikal.meo.system.player;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOCalculations;
import net.numerikal.meo.util.MEOEffectManager;
import net.numerikal.meo.util.MEOMiniHelper;

public class PlayerNutrition {
    public static void serverTick(ServerPlayer player) {
        float carbs = player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1.0F);
        float proteins = player.getAttachedOrElse(MEOAttachments.PROTEIN, 1.0F);
        float fats = player.getAttachedOrElse(MEOAttachments.FAT, 1.0F);

        if (player.tickCount % (20 * 30) == 0) {
            carbs -= MEOCalculations.TNCorrelation(player) + MEOCalculations.HuNCorrelation(player);
            proteins -= MEOCalculations.TNCorrelation(player) + MEOCalculations.HuNCorrelation(player);
            fats -= MEOCalculations.TNCorrelation(player) + MEOCalculations.HuNCorrelation(player);

            player.setAttached(MEOAttachments.CARBOHYDRATE, Math.max(carbs, 0));
            player.setAttached(MEOAttachments.PROTEIN, Math.max(proteins, 0));
            player.setAttached(MEOAttachments.FAT, Math.max(fats, 0));
        }
        if (player.tickCount % 20 == 0) {
            if (carbs == 0 || proteins == 0 || fats == 0) {
                MEOMiniHelper.hurtServer(player, MEODamageTypes.MALNUTRITION_DAMAGE, 1f);
            }
            if (carbs <= 0.25f) {
                MEOEffectManager.addEffect(player, MobEffects.HUNGER, 60, 0);
            }
            if (carbs <= 0f) {
                MEOEffectManager.addEffect(player, MobEffects.HUNGER, 60, 1);
                MEOEffectManager.addEffect(player, MobEffects.MINING_FATIGUE, 60, 0);
                MEOEffectManager.addEffect(player, MobEffects.SLOWNESS, 60, 0);
            }

            if (proteins <= 0.25f) {
                MEOEffectManager.addEffect(player, MobEffects.WEAKNESS, 60, 0);
            }
            if (proteins <= 0f) {
                MEOEffectManager.addEffect(player, MobEffects.WEAKNESS, 60, 1);
                MEOEffectManager.addEffect(player, MobEffects.SLOWNESS, 60, 0);
            }

            if (fats <= 0f) {
                MEOEffectManager.addEffect(player, MobEffects.WEAKNESS, 60, 0);
                MEOEffectManager.addEffect(player, MobEffects.SLOWNESS, 60, 0);
            }
        }
    }
}
