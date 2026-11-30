package net.numerikal.meo.world.feature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.numerikal.meo.MEO;
import net.numerikal.meo.world.feature.custom.ReedFeature;

public abstract class MEOFeature<FC extends FeatureConfiguration> {

    public static ReedFeature REED_FEATURE;

    public static void initialize() {
        REED_FEATURE = Registry.register(
                BuiltInRegistries.FEATURE,
                MEO.id("reed"),
                new ReedFeature(ProbabilityFeatureConfiguration.CODEC)
        );
    }
}
