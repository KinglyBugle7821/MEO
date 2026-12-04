package net.numerikal.meo.util;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.registry.misc.MEOEffects;

public class MEOEffectManager {
    private static final MobEffectInstance NAUSEA = new MobEffectInstance(
            MobEffects.NAUSEA,
            20 * 7,
            0,
            false,
            false,
            false);
    private static final MobEffectInstance POISON = new MobEffectInstance(
            MobEffects.POISON,
            20 * 5,
            0,
            false,
            false,
            false);
    private static final MobEffectInstance DEHYDRATION = new MobEffectInstance(
            MEOEffects.DEHYDRATION,
            20 * 5,
            0,
            false,
            false,
            false);

    private static final MobEffectInstance BLEEDING_0 =
            new MobEffectInstance(
                    MEOEffects.BLEEDING,
                    20 * 5,
                    0,
                    false, false, false
            );
    private static final MobEffectInstance BLEEDING_1 =
            new MobEffectInstance(
                    MEOEffects.BLEEDING,
                    20 * 5,
                    1,
                    false, false, false
            );
    private static final MobEffectInstance BLEEDING_2 =
            new MobEffectInstance(
                    MEOEffects.BLEEDING,
                    20 * 5,
                    2,
                    false, false, false
            );

    public static void addWaterQualityDebuff(WaterQuality quality, Player player){
        if (quality != WaterQuality.SAFE) {
            player.addEffect(NAUSEA);
        }
        if (quality.equals(WaterQuality.TOXIC)) {
            player.addEffect(POISON);
        }
        if (quality.equals(WaterQuality.SALTY)){
            player.addEffect(DEHYDRATION);
        }
    }

    private static MobEffectInstance effect(
            Holder<MobEffect> effect,
            int duration,
            int amplifier
    ) {
        return new MobEffectInstance(
                effect,
                duration,
                amplifier,
                false,
                false,
                false
        );
    }

    private static void apply(
            Player player,
            Holder<MobEffect> effect,
            int duration,
            int amplifier
    ) {
        player.addEffect(effect(effect, duration, amplifier));
    }

    public static class InjuryEffect {
        public static void head(Player player, int severity) {
            switch (severity) {
                case 1 -> {
                    apply(player,
                            MobEffects.NAUSEA,
                            20 * 3,
                            0);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            0);
                }
                case 2 -> {
                    apply(player,
                            MobEffects.NAUSEA,
                            20 * 4,
                            1);
                    apply(player,
                            MobEffects.SLOWNESS,
                            20 * 4,
                            0);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            1);
                }
                case 3 -> {
                    apply(player,
                            MobEffects.BLINDNESS,
                            20 * 2,
                            0);
                    apply(player,
                            MobEffects.NAUSEA,
                            20 * 5,
                            1);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            2);
                }
            }
        }

        public static void body(Player player, int severity) {
            switch (severity) {
                case 1 -> {
                    apply(player,
                            MobEffects.WEAKNESS,
                            20 * 3,
                            0);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            0);
                }
                case 2 -> {
                    apply(player,
                            MobEffects.WEAKNESS,
                            20 * 4,
                            1);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            1);
                }
                case 3 -> {
                    apply(player,
                            MobEffects.WEAKNESS,
                            20 * 5,
                            2);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            2);
                }
            }
        }

        public static void arms(Player player, int severity) {
            switch (severity) {
                case 1 -> {
                    apply(player,
                            MobEffects.MINING_FATIGUE,
                            20 * 3,
                            0);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            0);
                }
                case 2 -> {
                    apply(player,
                            MobEffects.MINING_FATIGUE,
                            20 * 4,
                            1);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            1);
                }
                case 3 -> {
                    apply(player,
                            MobEffects.MINING_FATIGUE,
                            20 * 5,
                            2);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            2);
                }
            }
        }

        public static void legs(Player player, int severity) {
            switch (severity) {
                case 1 -> {
                    apply(player,
                            MobEffects.SLOWNESS,
                            20 * 3,
                            0);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            0);
                }
                case 2 -> {
                    apply(player,
                            MobEffects.SLOWNESS,
                            20 * 4,
                            1);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            1);
                }
                case 3 -> {
                    apply(player,
                            MobEffects.SLOWNESS,
                            20 * 5,
                            2);
                    apply(player,
                            MEOEffects.BLEEDING,
                            20 * 5,
                            2);
                }
            }
        }
    }
}
