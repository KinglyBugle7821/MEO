package net.numerikal.meo.util;

import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOCalculations {
    public static float NSCorrelation(Player player){ // PlayerNutrition - PlayerStamina
        float nutritionSum = player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1.0F) +
                player.getAttachedOrElse(MEOAttachments.PROTEIN, 1.0F) +
                player.getAttachedOrElse(MEOAttachments.FAT, 1.0F);
        return -0.005f * nutritionSum + 0.025f;
    }

    public static float NTCorrelation(Player player){ // PlayerNutrition - PlayerTemperature
        float nutritionSum = player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1.0F) +
                player.getAttachedOrElse(MEOAttachments.FAT, 1.0F);
        return 0.07f * nutritionSum;
    }

    public static float HSCorrelation(Player player){ //PlayerHydration - PlayerStamina
        float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1f);
        return -0.08f * hydration + 0.08f;
    }

    public static float HTCorrelation (Player player){ // PlayerHydration - PlayerTemperature
        float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0f);
        float playerTemperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37F);
        return (float) (Math.clamp((Math.log(-6 * hydration + 8) / Math.log(2)) - 3, -2, 0) *
                Math.clamp((playerTemperature - 37) / 3f, 0f, 1f)
        );
    }
    public static float THCorrelation (Player player) { // PlayerTemperature - PlayerHydration
        float playerTemperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37F);
        // Hydration drains slowly at rest and somewhat faster during heat stress.
        float biomeTemperature = player.level().getBiome(player.blockPosition()).value().getBaseTemperature();
        float extremeBiomeWeight = Math.max(
                smoothStep(1.5f, 2.0f, biomeTemperature),
                smoothStep(0.15f, -0.5f, biomeTemperature)
        );
        float heatDrain = smoothStep(37.0f, 41.0f, playerTemperature)
                * extremeBiomeWeight * 0.003f;
        return 0.00075f + heatDrain;
    }

    public static float HuNCorrelation(Player player){ // Hunger - PlayerNutrition
        float hunger = ((float) player.getFoodData().getFoodLevel());
        return -0.0025f * hunger + 0.05f;
    }

    public static float TNCorrelation(Player player) { //PlayerTemperature - PlayerNutrition
        float temperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37.0f);
        return 0.001f + Math.min(Math.abs(temperature - 37.0f), 8.0f) * 0.00015f;
    }

    private static float smoothStep(float edge0, float edge1, float value) {
        float progress = Math.clamp((value - edge0) / (edge1 - edge0), 0.0f, 1.0f);
        return progress * progress * (3.0f - 2.0f * progress);
    }

    public static float STCorrelation(Player player) { //Season - Temperature
        int seasonId = player.level().getAttachedOrElse(MEOAttachments.SEASON, 0);

        return seasonId == 0 ? 0 : seasonId == 1 ? 2 : seasonId == 2 ? -2 : seasonId == 3 ? -5 : 0;
    }

    public static float WTCorrelation (Player player) { //PlayerWetness - PlayerTemperature
        float wetness = player.getAttachedOrElse(MEOAttachments.WETNESS, 0.0F);
        return -(wetness/10);
    }

    public static float WiTCorrelation (Player player) { //Wind - PlayerTemperature
        float windStrength = player.level().getAttachedOrElse(MEOAttachments.WIND_STRENGTH, 0.05F);
        return -(windStrength/15);
    }

    public static float ETCorrelation (Player player) { //Exposure - Temperature
        float temperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37F);
        float exposure = player.getAttachedOrElse(MEOAttachments.EXPOSURE, 1f);
        float modifier = Math.clamp((37f - temperature)/3, -1, 1);
        return modifier * (-0.25f * exposure + 0.25f);
    }
}
