package net.numerikal.meo.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.data.MEODamageTypes;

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
}
