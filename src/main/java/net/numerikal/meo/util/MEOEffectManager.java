package net.numerikal.meo.util;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.registry.misc.MEOEffects;

public class MEOEffectManager {
    public static void addEffect(
            Player player,
            Holder<MobEffect> effect,
            int duration,
            int amplifier
    ) {
        player.addEffect(new MobEffectInstance(
                effect,
                duration,
                amplifier,
                false,
                false,
                false
        ));
    }

    public static void addEffectWithProbability(Player player, Holder<MobEffect> effect, int duration, int amplifier, float probability) {
        RandomSource random = player.getRandom();

        if (random.nextFloat() < probability) {
            player.addEffect(new MobEffectInstance(
                    effect,
                    duration,
                    amplifier,
                    false,
                    false,
                    false
            ));
        }
    }

    public static void addWaterQualityDebuff(ItemStack waterStack, Player player){
        WaterQuality waterQuality = waterStack.getOrDefault(MEOComponents.WATER_QUALITY, WaterQuality.UNKNOWN);
        boolean isBoiled = waterStack.getOrDefault(MEOComponents.IS_BOILED, false);

        float boiledModifier = isBoiled ? 0.05f : 1f;
        switch (waterQuality) {
            case MURKY -> addEffectWithProbability(player, MEOEffects.INFECTION, 20 * 60 * 2, 0, 0.2f * boiledModifier);
            case DIRTY -> addEffectWithProbability(player, MEOEffects.INFECTION, 20 * 60 * 2, 0, 0.45f * boiledModifier);
            case TOXIC -> addEffectWithProbability(player, MobEffects.POISON, 20 * 15, 0,0.8f);
            case SALTY -> addEffectWithProbability(player, MEOEffects.DEHYDRATION, 20 * 10, 0, 0.7f);
            default -> {}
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
