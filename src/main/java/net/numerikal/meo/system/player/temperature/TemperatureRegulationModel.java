package net.numerikal.meo.system.player.temperature;

/** Pure temperature step shared by the Minecraft adapter and offline simulations. */
public final class TemperatureRegulationModel {
    public static final float NEUTRAL_BODY_TEMPERATURE = 37.0f;
    public static final float NEUTRAL_AMBIENT_TEMPERATURE = 20.0f;
    public static final float MIN_BODY_TEMPERATURE = 25.0f;
    public static final float MAX_BODY_TEMPERATURE = 45.0f;
    public static final float FREEZING_THRESHOLD = 34.5f;
    public static final float OVERHEATING_THRESHOLD = 39.5f;

    // Transfer is per temperature update (10 game ticks), not per game tick.
    private static final float AIR_TRANSFER_RATE = 0.0004125f;
    private static final float WATER_TRANSFER_RATE = 0.002625f;
    private static final float WET_WIND_TRANSFER_RATE = 0.00015f;
    private static final float HOMEOSTASIS_RATE = 0.0072f;
    private static final float COLD_AIR_GAIN = 4.5f;
    private static final float COLD_WIND_GAIN = 2.0f;
    private static final float WARM_WIND_GAIN = 0.45f;
    private static final float MAX_COLD_TRANSFER_PER_UPDATE = 0.04f;

    public record Inputs(float ambient, float biome, float body, float insulation,
                         float exposure, float wetness, float hydration, float wind,
                         boolean immersed, float activity, float fever,
                         float nutrition) {}

    private TemperatureRegulationModel() {}

    public static float step(Inputs in) {
        float ambient = in.ambient();
        float body = clamp(in.body(), MIN_BODY_TEMPERATURE, MAX_BODY_TEMPERATURE);
        float insulation = clamp(in.insulation(), 0f, 1f);
        float exposure = clamp(in.exposure(), 0f, 1f);
        float wetness = clamp(in.wetness(), 0f, 1f);
        float hydration = clamp(in.hydration(), 0f, 1f);
        float wind = clamp(in.wind(), 0f, 1f);

        float stress = ambient - NEUTRAL_AMBIENT_TEMPERATURE;
        float extreme = extremeBiomeWeight(in.biome());
        float hotBiome = smoothStep(1.5f, 2f, in.biome());
        float hotStress = smoothStep(0f, 8f, stress);
        float sensitivity = biomeSensitivity(in.biome(), stress);
        float coldExposure = Math.max(20f - ambient, 0f);
        float coldAirGain = 1f + (COLD_AIR_GAIN - 1f) * smoothStep(0f, 5f, coldExposure);
        float windGain = stress < 0f ? COLD_WIND_GAIN : WARM_WIND_GAIN;
        float air = stress * AIR_TRANSFER_RATE * sensitivity
                * (0.45f + 0.55f * exposure) * (1f - 0.65f * insulation)
                * coldAirGain * (1f + windGain * wind);
        float waterTemp = clamp(ambient - 4f, 4f, 32f);
        float water = (waterTemp - body) * WATER_TRANSFER_RATE * sensitivity
                * (1f - 0.35f * insulation);
        float wetWind = wetness * (0.35f + 0.65f * wind) * coldExposure * WET_WIND_TRANSFER_RATE
                * sensitivity * (0.45f + 0.55f * exposure) * (1f - insulation);
        float transfer = in.immersed()
                ? water
                : Math.max(air - wetWind, -MAX_COLD_TRANSFER_PER_UPDATE);

        float hotBody = smoothStep(37f, 38.5f, body);
        float regulationLoss = (1f - hydration) * hotStress * hotBody * extreme;
        float homeostasis = (37f - body) * HOMEOSTASIS_RATE * (1f - regulationLoss);
        float sweating = clamp((body - 37.5f) / 2f, 0f, 1f)
                * Math.max(ambient - 20f, 0f) * 0.000048f * hydration * exposure;
        float hydrationCooling = 0.0015f * hotStress * hydration * (0.5f + 0.5f * exposure);
        float dehydrationStress = smoothStep(0.25f, 0f, hydration);
        float dehydrationTarget = 39f + 4f * dehydrationStress;
        float dehydrationHeat = (dehydrationTarget - body) * 0.01f * dehydrationStress
                * hotBiome * hotStress;
        float next = clamp(body + transfer + homeostasis + in.activity() + in.fever()
                        + in.nutrition() + dehydrationHeat - sweating - hydrationCooling,
                MIN_BODY_TEMPERATURE, MAX_BODY_TEMPERATURE);
        float hydrationRegulation = smoothStep(0.75f, 0.85f, hydration)
                * extreme * Math.max(hotStress, hotBody);
        float regulated = Math.min(next, Math.max(38.5f, body - 0.05f));
        return next + (regulated - next) * hydrationRegulation;
    }

    private static float biomeSensitivity(float biome, float stress) {
        float hot = smoothStep(1.5f, 2f, biome) * smoothStep(0f, 8f, stress);
        float cold = smoothStep(0.15f, -0.5f, biome) * smoothStep(0f, 8f, -stress);
        return 1f + 0.65f * (hot + cold);
    }

    private static float extremeBiomeWeight(float biome) {
        return Math.max(smoothStep(1.5f, 2f, biome), smoothStep(0.15f, -0.5f, biome));
    }

    private static float smoothStep(float e0, float e1, float value) {
        float p = clamp((value - e0) / (e1 - e0), 0f, 1f);
        return p * p * (3f - 2f * p);
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
