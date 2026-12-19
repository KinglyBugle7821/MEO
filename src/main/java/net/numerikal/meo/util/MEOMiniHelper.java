package net.numerikal.meo.util;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.network.payload.PlayerAnimationPayload;

public class MEOMiniHelper {
    public static void hurtServer(Player player, ResourceKey<DamageType> damageType, float amount){
        if (player instanceof ServerPlayer serverPlayer){
            DamageSource damageSource = new DamageSource(
                    serverPlayer.level().registryAccess()
                            .lookupOrThrow(Registries.DAMAGE_TYPE)
                            .get(damageType.identifier()).orElseThrow());
            serverPlayer.hurtServer(serverPlayer.level(), damageSource, amount);
        }
    }
    public static void hurtServer(LivingEntity livingEntity, ResourceKey<DamageType> damageType, float amount){
        if (livingEntity.level() instanceof ServerLevel level) {
            DamageSource damageSource = new DamageSource(
                    livingEntity.level().registryAccess()
                            .lookupOrThrow(Registries.DAMAGE_TYPE)
                            .get(damageType.identifier()).orElseThrow());
            livingEntity.hurtServer(level, damageSource, amount);
        }
    }
    public static boolean isBlocked(
            Level level,
            Vec3 start,
            Vec3 direction,
            double distance
    ) {
        // Start outside the block containing the origin so the ray cannot
        // report that block (for example, the caller's thatch block) as cover.
        Vec3 rayStart = start.add(direction.scale(0.501));
        Vec3 end = rayStart.add(direction.scale(distance));
        BlockHitResult hit = level.clip(
                new ClipContext(
                        rayStart,
                        end,
                        ClipContext.Block.COLLIDER,
                        ClipContext.Fluid.NONE,
                        CollisionContext.empty()
                )
        );

        return hit.getType() == HitResult.Type.BLOCK;
    }
    public static void playAnimation(Player player, Level level, int animationKey){
        if (player instanceof ServerPlayer serverPlayer) {
            ServerPlayNetworking.send(
                    serverPlayer,
                    new PlayerAnimationPayload(player.getId(), animationKey)
            );
        }
        var payload = new PlayerAnimationPayload(player.getId(), animationKey);
        if (!(level instanceof ServerLevel serverLevel)) return;
        for (ServerPlayer viewer : serverLevel.players()) {
            ServerPlayNetworking.send(viewer, payload);
        }
    }
    public static void selectionSort(float[] arr){
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {

            // Assume the current position holds
            // the minimum element
            int maxIdx = i;

            // Iterate through the unsorted portion
            // to find the actual minimum
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIdx]) {

                    // Update maxIdx if a bigger element
                    // is found
                    maxIdx = j;
                }
            }

            // Move minimum element to its
            // correct position
            float temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;
        }
    }
    public static boolean isWeatherClear(Level level, BlockPos pos) {
        int timeOfDay = (int) (level.getOverworldClockTime() % 24000);
        boolean isNight = timeOfDay >= 13000 || timeOfDay < 1000;
        return !level.isRainingAt(pos) && level.getBrightness(LightLayer.SKY, pos) >= 12 && !isNight;
    }
}
