package net.numerikal.meo.system.world;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Shared wind direction, exposure, and acceleration calculations. */
public final class WindPhysics {
    public static final double CHECK_DISTANCE = 16.0;
    public static final double BASE_ACCELERATION = 0.01;
    public static final float MIN_STRENGTH = 0.5F;

    private static final double[] HEIGHT_SAMPLES = {0.2, 0.5, 0.8};

    private WindPhysics() {}

    public static Vec3 direction(int degrees) {
        double radians = Math.toRadians(degrees);
        return new Vec3(Math.sin(radians), 0.0, Math.cos(radians));
    }

    public static float exposure(Entity entity, Vec3 direction) {
        Level level = entity.level();
        int unobstructedRays = 0;

        for (double heightRatio : HEIGHT_SAMPLES) {
            Vec3 target = entity.position().add(0.0, entity.getBbHeight() * heightRatio, 0.0);
            Vec3 start = target.subtract(direction.scale(CHECK_DISTANCE));
            BlockHitResult hit = level.clip(new ClipContext(
                    start,
                    target,
                    ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE,
                    entity
            ));
            if (hit.getType() == HitResult.Type.MISS) {
                unobstructedRays++;
            }
        }

        return (float) unobstructedRays / HEIGHT_SAMPLES.length;
    }

    public static Vec3 acceleration(Entity entity, int directionDegrees, float strength) {
        float clampedStrength = Math.clamp(strength, 0.0F, 1.0F);
        if (clampedStrength <= MIN_STRENGTH || entity.isInWater() || entity.isInPowderSnow) {
            return Vec3.ZERO;
        }

        Vec3 direction = direction(directionDegrees);
        float exposure = exposure(entity, direction);
        double magnitude = BASE_ACCELERATION * clampedStrength * exposure;
        return new Vec3(direction.x * magnitude, 0.0, direction.z * magnitude);
    }
}
