package net.numerikal.meo.system.player.temperature;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOEffects;

public final class MEOTempMech {
    public static final float NEUTRAL_BODY_TEMPERATURE = TemperatureRegulationModel.NEUTRAL_BODY_TEMPERATURE;
    public static final float FREEZING_THRESHOLD = TemperatureRegulationModel.FREEZING_THRESHOLD;
    public static final float OVERHEATING_THRESHOLD = TemperatureRegulationModel.OVERHEATING_THRESHOLD;

    private MEOTempMech() {}

    public static void tempMech(Player player) {
        Level level = player.level();
        BlockPos playerPos = player.blockPosition();
        float ambientTemperature = getAmbientTemperature(level, player, playerPos);
        float storedTemperature = player.getAttachedOrElse(
                MEOAttachments.TEMPERATURE,
                NEUTRAL_BODY_TEMPERATURE
        );
        float bodyTemperature = Float.isFinite(storedTemperature)
                ? Math.clamp(storedTemperature, TemperatureRegulationModel.MIN_BODY_TEMPERATURE,
                        TemperatureRegulationModel.MAX_BODY_TEMPERATURE)
                : NEUTRAL_BODY_TEMPERATURE;

        float insulation = getClothingInsulation(player);
        float exposure = player.getAttachedOrElse(MEOAttachments.EXPOSURE, 1.0f);
        float wetness = player.getAttachedOrElse(MEOAttachments.WETNESS, 0.0f);
        float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0f);
        float wind = Math.clamp(
                level.getAttachedOrElse(MEOAttachments.WIND_STRENGTH, 0.05f),
                0.0f,
                1.0f
        );

        float biomeTemperature = level.getBiome(player.blockPosition()).value().getBaseTemperature();
        float activityHeat = 0.009f * (player.isSprinting() ? 1.0f : 0.0f)
                + 0.003f * (player.isJumping() ? 1.0f : 0.0f);
        float feverHeat = player.hasEffect(MEOEffects.FEVER) ? 0.009f : 0.0f;
        float nutrition = player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1.0f)
                + player.getAttachedOrElse(MEOAttachments.FAT, 1.0f);
        float nutritionHeat = (nutrition - 2.0f) * 0.0009f;
        float nextTemperature = TemperatureRegulationModel.step(new TemperatureRegulationModel.Inputs(
                ambientTemperature, biomeTemperature, bodyTemperature, insulation, exposure,
                wetness, hydration, wind, player.isInWater(), activityHeat, feverHeat, nutritionHeat));
        player.setAttached(MEOAttachments.TEMPERATURE, nextTemperature);
        updateTemperatureEffects(player, nextTemperature);
    }

    private static float getAmbientTemperature(Level level, Player player, BlockPos playerPos) {
        float biomeTemperature = 18.0f + 9.0f * level.getBiome(playerPos).value().getBaseTemperature();
        float altitudeAdjustment = Math.clamp((64.0f - playerPos.getY()) * 0.025f, -12.0f, 12.0f);
        float sunlightAdjustment = 0.0f;
        float dayNightAdjustment = 0.0f;
        float weatherAdjustment = 0.0f;

        float overworldWeight = level.dimension().equals(Level.OVERWORLD) ? 1.0f : 0.0f;
        int time = (int) (level.getOverworldClockTime() % 24000);
        dayNightAdjustment = overworldWeight
                * 3.0f * (float) Math.cos(Math.PI * (time - 6000) / 12000.0);
        sunlightAdjustment = overworldWeight
                * 2.0f * level.getBrightness(LightLayer.SKY, playerPos) / 15.0f;
        float rainWeight = level.isRaining() ? 1.0f : 0.0f;
        float thunderWeight = level.isThundering() ? 1.0f : 0.0f;
        weatherAdjustment = overworldWeight * (-3.0f * rainWeight - 2.0f * thunderWeight);

        float seasonAdjustment = switch (level.getAttachedOrElse(MEOAttachments.SEASON, 0)) {
            case 1 -> 2.0f;
            case 2 -> -2.0f;
            case 3 -> -5.0f;
            default -> 0.0f;
        };
        float blockTemperature = (float) LocalBlockThermalField.getTemperatureOffset(level, player);
        return Math.clamp(
                biomeTemperature + altitudeAdjustment + dayNightAdjustment + sunlightAdjustment
                        + weatherAdjustment + seasonAdjustment + blockTemperature,
                -30.0f,
                60.0f
        );
    }

    private static float getClothingInsulation(Player player) {
        boolean cap = player.getItemBySlot(EquipmentSlot.HEAD).is(MEOTags.Items.CAP);
        boolean tunic = player.getItemBySlot(EquipmentSlot.CHEST).is(MEOTags.Items.TUNIC);
        boolean furCloak = player.getItemBySlot(EquipmentSlot.CHEST).is(MEOItems.FUR_CLOAK);
        boolean pants = player.getItemBySlot(EquipmentSlot.LEGS).is(MEOTags.Items.PANTS);
        boolean boots = player.getItemBySlot(EquipmentSlot.FEET).is(MEOTags.Items.BOOTS);
        return 1.0f - (1.0f - (cap ? 0.05f : 0.0f))
                * (1.0f - (tunic ? 0.20f : 0.0f))
                * (1.0f - (pants ? 0.15f : 0.0f))
                * (1.0f - (boots ? 0.10f : 0.0f))
                * (1.0f - (furCloak ? 0.40f : 0.0f));
    }

    private static void updateTemperatureEffects(Player player, float temperature) {
        boolean freezing = temperature <= FREEZING_THRESHOLD
                || (player.hasEffect(MEOEffects.FREEZING) && temperature < 35.0f);
        if (freezing) {
            int amplifier = temperature <= 31.0f ? 2 : temperature <= 33.0f ? 1 : 0;
            player.addEffect(new MobEffectInstance(MEOEffects.FREEZING, 40, amplifier, false, false, false));
        } else {
            player.removeEffect(MEOEffects.FREEZING);
        }

        boolean overheating = temperature >= OVERHEATING_THRESHOLD
                || (player.hasEffect(MEOEffects.OVERHEATING) && temperature > 39.0f);
        if (overheating) {
            int amplifier = temperature >= 43.0f ? 2 : temperature >= 41.0f ? 1 : 0;
            player.addEffect(new MobEffectInstance(MEOEffects.OVERHEATING, 40, amplifier, false, false, false));
        } else {
            player.removeEffect(MEOEffects.OVERHEATING);
        }
    }
}
