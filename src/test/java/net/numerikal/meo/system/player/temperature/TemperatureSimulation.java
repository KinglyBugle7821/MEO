package net.numerikal.meo.system.player.temperature;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Deterministic parameter grid and step-response sampler; run with gradlew temperatureSimulation. */
public final class TemperatureSimulation {
    private static final int UPDATES = 4800; // 40 minutes at one update per 10 game ticks
    private static final float[] AMBIENTS = {-30, -15, 0, 10, 20, 30, 40, 55};
    private static final float[] WINDS = {0, 0.5f, 1};
    private static final float[] WETNESSES = {0, 1};
    private static final float[] INSULATIONS = {0, 0.2f, 0.42f};
    private static final float[] EXPOSURES = {0, 1};
    private static final boolean[] IMMERSION = {false, true};
    private record Result(String id, float ambient, float wind, float wet, float insulation,
                          float exposure, float hydration, float activity, boolean immersed,
                          float min, float max, float end, float maxStep, int comfortExit,
                          int hypothermiaOnset, int overheatingOnset, float finalWindowRange) {}

    public static void main(String[] args) {
        List<Result> results = new ArrayList<>();
        int id = 0;
        for (float ambient : AMBIENTS) for (float wind : WINDS)
            for (float wet : WETNESSES) for (float insulation : INSULATIONS)
                for (float exposure : EXPOSURES) for (float hydration : new float[]{0.2f, 0.7f, 1f})
                    for (boolean immersed : IMMERSION)
                    for (int activity = 0; activity < 2; activity++) {
                    float biome = ambient >= 35 ? 2f : ambient <= -5 ? -0.5f : 0.5f;
                    results.add(run("grid-%03d".formatted(++id), ambient, biome, wind, wet,
                            insulation, exposure, hydration, activity, immersed, false));
                }
        Result coldSnap = run("event-cold-snap", -15, -0.5f, 0.8f, 0, 0.42f, 1, 0.7f, 0, false, true);
        Result wetCold = run("event-get-wet", -15, -0.5f, 1, 0, 0, 1, 0.7f, 0, false, false);
        Result hotSnap = run("event-hot-snap", 40, 2f, 0.5f, 0, 0.2f, 1, 0.7f, 0, false, true);
        System.out.println("scenarios=" + results.size() + ", updates/scenario=" + UPDATES + ", dt=10 game ticks (0.5 s)");
        summarize("grid", results);
        summarize("events", List.of(coldSnap, wetCold, hotSnap));
        System.out.println("worst by final distance from neutral:");
        results.stream().sorted(Comparator.comparingDouble(r -> -Math.abs(r.end() - 37)))
                .limit(8).forEach(TemperatureSimulation::print);
        System.out.println("event details:");
        print(coldSnap); print(wetCold); print(hotSnap);
        System.out.println("mountain at midnight: biome ambient + altitude - 3C night; clear weather, wind=.7, dry, bare, exposed");
        for (float biome : new float[]{0f, 0.2f, 0.8f}) {
            for (int altitude : new int[]{160, 200, 256}) {
                float ambient = Math.clamp(18f + 9f * biome
                        + Math.clamp((64f - altitude) * 0.025f, -12f, 12f) - 3f, -30f, 60f);
                print(run("mountain-night", ambient, biome, 0.7f, 0, 0, 1,
                        0.7f, 0, false, false));
            }
        }
        float mountainBiome = 0.2f;
        int mountainAltitude = 200;
        float mountainAmbient = 18f + 9f * mountainBiome
                + Math.clamp((64f - mountainAltitude) * 0.025f, -12f, 12f) - 3f;
        System.out.println("mountain comparison: biome=.2 altitude=200 ambient=" + mountainAmbient + "C");
        print(run("bare-wind-70", mountainAmbient, mountainBiome, 0.7f, 0, 0, 1,
                0.7f, 0, false, false));
        print(run("insulation-42pct", mountainAmbient, mountainBiome, 0.7f, 0, 0.42f, 1,
                0.7f, 0, false, false));
        print(run("sheltered", mountainAmbient, mountainBiome, 0.7f, 0, 0, 0,
                0.7f, 0, false, false));
        print(run("wind-calm", mountainAmbient, mountainBiome, 0, 0, 0, 1,
                0.7f, 0, false, false));
    }

    private static Result run(String id, float ambient, float biome, float wind, float wet,
                              float insulation, float exposure, float hydration, int activity,
                              boolean immersed, boolean shift) {
        float body = 37, min = body, max = body, maxStep = 0;
        int comfortExit = -1;
        float windowMin = Float.POSITIVE_INFINITY;
        float windowMax = Float.NEGATIVE_INFINITY;
        float finalWindow = 0;
        int hypothermiaOnset = -1;
        int overheatingOnset = -1;
        for (int i = 1; i <= UPDATES; i++) {
            float currentAmbient = shift && i < UPDATES / 2 ? 20 : ambient;
            float currentWet = id.equals("event-get-wet") && i >= UPDATES / 2 ? 1 : wet;
            float next = TemperatureRegulationModel.step(new TemperatureRegulationModel.Inputs(
                    currentAmbient, biome, body, insulation, exposure, currentWet, hydration,
                    wind, immersed, activity == 0 ? 0 : 0.009f, 0, 0));
            maxStep = Math.max(maxStep, Math.abs(next - body));
            body = next;
            min = Math.min(min, body); max = Math.max(max, body);
            if (comfortExit < 0 && (body < 36 || body > 38)) comfortExit = i;
            if (hypothermiaOnset < 0 && body <= 34.5f) hypothermiaOnset = i * 10;
            if (overheatingOnset < 0 && body >= 39.5f) overheatingOnset = i * 10;
            if (i > UPDATES - 200) { windowMin = Math.min(windowMin, body); windowMax = Math.max(windowMax, body); }
            if (i == UPDATES) finalWindow = windowMax - windowMin;
        }
        return new Result(id, ambient, wind, wet, insulation, exposure, hydration,
                activity == 0 ? 0 : 0.009f, immersed, min, max, body,
                maxStep, comfortExit, hypothermiaOnset, overheatingOnset, finalWindow);
    }

    private static void summarize(String label, List<Result> rows) {
        double avgEnd = rows.stream().mapToDouble(Result::end).average().orElse(0);
        long outside = rows.stream().filter(r -> r.end() < 34.5 || r.end() > 39.5).count();
        double avgStep = rows.stream().mapToDouble(Result::maxStep).average().orElse(0);
        long unstable = rows.stream().filter(r -> r.finalWindowRange() > 0.05).count();
        System.out.printf(Locale.ROOT, "%s n=%d avg_end=%.2fC effect_threshold=%d max_step_avg=%.4fC unsettled_final=%d%n",
                label, rows.size(), avgEnd, outside, avgStep, unstable);
    }

    private static void print(Result r) {
        System.out.printf(Locale.ROOT, "%s amb=%.1f wind=%.1f wet=%.1f ins=%.2f exp=%.1f hydration=%.1f " +
                        "activity=%.4f immersed=%s min/max/end=%.2f/%.2f/%.2f " +
                        "comfortExitUpdate=%d hypothermiaTick=%d overheatingTick=%d maxStep=%.4f finalRange=%.4f%n",
                r.id(), r.ambient(), r.wind(), r.wet(), r.insulation(), r.exposure(),
                r.hydration(), r.activity(), r.immersed(), r.min(),
                r.max(), r.end(), r.comfortExit(), r.hypothermiaOnset(), r.overheatingOnset(),
                r.maxStep(), r.finalWindowRange());
    }
}
