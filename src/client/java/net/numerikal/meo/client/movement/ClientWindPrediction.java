package net.numerikal.meo.client.movement;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.client.network.ClientEnvironmentData;
import net.numerikal.meo.system.world.WindPhysics;

import java.util.Map;
import java.util.WeakHashMap;

/** Temporary local prediction. The server-side wind validator is not implemented yet. */
public final class ClientWindPrediction {
    /** Maximum horizontal wind-only velocity, in blocks per tick. */
    public static double maxWindVelocity = 0.20;

    /** Per movement tick, remaining wind velocity is multiplied by this value. */
    public static double windVelocityDecay = 0.85;

    private static final Map<LocalPlayer, State> STATES = new WeakHashMap<>();

    private ClientWindPrediction() {}

    public static void configure(double maximumVelocity, double decayPerTick) {
        if (!Double.isFinite(maximumVelocity) || maximumVelocity < 0.0) {
            throw new IllegalArgumentException("maximumVelocity must be finite and non-negative");
        }
        if (!Double.isFinite(decayPerTick) || decayPerTick < 0.0 || decayPerTick > 1.0) {
            throw new IllegalArgumentException("decayPerTick must be between 0 and 1");
        }
        maxWindVelocity = maximumVelocity;
        windVelocityDecay = decayPerTick;
    }

    /** Returns only the delta to add; existing player movement is left intact. */
    public static Vec3 accelerationDelta(LocalPlayer player, float blockFriction) {
        int direction = ClientEnvironmentData.getWindDirection();
        float strength = ClientEnvironmentData.getWindStrength();

        if (strength <= WindPhysics.MIN_STRENGTH || player.isInWater() || player.isInPowderSnow
                || player.level().getBlockState(player.blockPosition()).is(Blocks.CAVE_AIR)
                || player.level().getBrightness(LightLayer.SKY, player.blockPosition()) == 0) {
            STATES.remove(player);
            return Vec3.ZERO;
        }

        State state = STATES.computeIfAbsent(player, ignored -> new State());
        long tick = player.level().getGameTime();
        if (state.lastTick == tick) {
            return Vec3.ZERO;
        }
        state.lastTick = tick;

        Vec3 acceleration = WindPhysics.acceleration(player, direction, strength);
        if (acceleration == Vec3.ZERO || acceleration.lengthSqr() == 0.0) {
            state.velocity = Vec3.ZERO;
            return Vec3.ZERO;
        }

        // travelInAir applies block friction and air drag after this helper returns.
        double retained = windVelocityDecay
                * Math.clamp((double) blockFriction, 0.0, 1.0)
                * 0.91;
        Vec3 decayed = state.velocity.scale(retained);
        Vec3 next = clampHorizontal(decayed.add(acceleration), maxWindVelocity);
        state.velocity = next;

        // Previous wind velocity is already present in delta movement. Add only
        // this tick's change so wind is not accumulated a second time.
        return next.subtract(decayed);
    }

    /** Forget predicted momentum clipped by a horizontal collision. */
    public static void afterMovement(LocalPlayer player) {
        State state = STATES.get(player);
        if (state != null && player.horizontalCollision) {
            state.velocity = Vec3.ZERO;
        }
    }

    private static Vec3 clampHorizontal(Vec3 velocity, double maximum) {
        double length = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        if (length <= maximum || length == 0.0) {
            return new Vec3(velocity.x, 0.0, velocity.z);
        }
        double scale = maximum / length;
        return new Vec3(velocity.x * scale, 0.0, velocity.z * scale);
    }

    private static final class State {
        private long lastTick = Long.MIN_VALUE;
        private Vec3 velocity = Vec3.ZERO;
    }
}
