package net.numerikal.meo.client.util;

public class MEOMisc {
    public static int interpolateColor(int startColor, int endColor, float x) {
        x = Math.clamp(x, 0.0f, 1.0f);

        int a = (int) (((startColor >>> 24) & 0xFF) * (1 - x) + ((endColor >>> 24) & 0xFF) * x);
        int r = (int) (((startColor >>> 16) & 0xFF) * (1 - x) + ((endColor >>> 16) & 0xFF) * x);
        int g = (int) (((startColor >>> 8) & 0xFF) * (1 - x) + ((endColor >>> 8) & 0xFF) * x);
        int b = (int) ((startColor & 0xFF) * (1 - x) + (endColor & 0xFF) * x);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }
    public static float average(float... values){
        float result = 0;
        for (float value : values){
            result += value;
        }
        return result / values.length;
    }
}
