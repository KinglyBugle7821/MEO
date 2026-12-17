package net.numerikal.meo.client.renderer;

public final class CoughCameraShake {
    private static int ticksRemaining;

    private CoughCameraShake() {}

    public static void start() {
        ticksRemaining = 14;
    }

    public static float intensity(float partialTick) {
        if (ticksRemaining <= 0) return 0.0F;
        float progress = 1.0F - (ticksRemaining - partialTick) / 14.0F;
        return (float) Math.sin(progress * Math.PI);
    }

    public static double bounce(float partialTick) {
        if (ticksRemaining <= 0) return 0.0;
        float progress = 1.0F - (ticksRemaining - partialTick) / 14.0F;
        return Math.sin(progress * Math.PI * 4.0) * Math.exp(-progress * 3.0) * 0.045;
    }

    public static void tick() {
        if (ticksRemaining > 0) ticksRemaining--;
    }
}
