package net.numerikal.meo.world.feature;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.FallenFeatureBlock;
import net.numerikal.meo.registry.block.MEOBlocks;

public class MEOConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_POTATO =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_potato")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_CARROT =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_carrot")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_OAT =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_oat")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_LENTIL =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_lentil")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_TOMATO =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_tomato")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_CABBAGE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_cabbage")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_ONION =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_onion")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_GINGER =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("wild_ginger")
            );


    public static final ResourceKey<ConfiguredFeature<?, ?>> YARROW =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("yarrow")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHAMOMILE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("chamomile")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> MINT =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("mint")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> SAGE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("sage")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> LOOSE_STONE_CONFIGURED_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("loose_stone")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLINT_NODULE_CONFIGURED_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("flint_nodule")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_BRANCH_CONFIGURED_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MEO.id("fallen_branch")
            );
    public static final ResourceKey<ConfiguredFeature<?, ?>> REED_SHORT = ResourceKey.create(
            Registries.CONFIGURED_FEATURE, MEO.id("reed_short"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> REED_TALL = ResourceKey.create(
            Registries.CONFIGURED_FEATURE, MEO.id("reed_tall"));

    public static void configure(BootstrapContext<ConfiguredFeature<?,?>> context) {
        FeatureUtils.register(context, REED_SHORT, MEOFeature.REED_FEATURE, new ProbabilityFeatureConfiguration(0.3F));
        FeatureUtils.register(context, REED_TALL, MEOFeature.REED_FEATURE, new ProbabilityFeatureConfiguration(0.8F));


        FeatureUtils.register(
                context, WILD_POTATO,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_POTATO))));
        FeatureUtils.register(
                context, WILD_CARROT,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_CARROT))));
        FeatureUtils.register(
                context, WILD_OAT,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_OAT))));
        FeatureUtils.register(
                context, WILD_LENTIL,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_LENTIL))));
        FeatureUtils.register(
                context, WILD_TOMATO,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_TOMATO))));
        FeatureUtils.register(
                context, WILD_CABBAGE,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_CABBAGE))));
        FeatureUtils.register(
                context, WILD_ONION,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_ONION))));
        FeatureUtils.register(
                context, WILD_GINGER,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(wildCropPatchBuilder(MEOBlocks.WILD_GINGER))));

        FeatureUtils.register(
                context, YARROW,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(flowerPatchBuilder(MEOBlocks.YARROW))));
        FeatureUtils.register(
                context, CHAMOMILE,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(flowerPatchBuilder(MEOBlocks.CHAMOMILE))));
        FeatureUtils.register(
                context, MINT,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(flowerPatchBuilder(MEOBlocks.MINT))));
        FeatureUtils.register(
                context, SAGE,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(flowerPatchBuilder(MEOBlocks.SAGE))));

        FeatureUtils.register(
                context, LOOSE_STONE_CONFIGURED_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(fallenBlockPatchBuilder(MEOBlocks.LOOSE_STONE))));
        FeatureUtils.register(
                context, FLINT_NODULE_CONFIGURED_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(fallenBlockPatchBuilder(MEOBlocks.FLINT_NODULE))));
        FeatureUtils.register(
                context, FALLEN_BRANCH_CONFIGURED_KEY,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(fallenBlockPatchBuilder(MEOBlocks.FALLEN_BRANCH))));


    }

    private static WeightedList.Builder<BlockState> flowerPatchBuilder(Block block) {
        WeightedList.Builder<BlockState> states = WeightedList.builder();
        states.add(block.defaultBlockState(), 1);
        return states;
    }
    private static WeightedList.Builder<BlockState> wildCropPatchBuilder(Block block) {
        WeightedList.Builder<BlockState> states = WeightedList.builder();
        for (int age = 0; age <= 7; age++) {
            states.add(block.defaultBlockState().setValue(CropBlock.AGE, age), 1);
        }
        return states;
    }
    private static WeightedList.Builder<BlockState> fallenBlockPatchBuilder(Block block) {
        WeightedList.Builder<BlockState> states = WeightedList.builder();

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            for (int variant = 1; variant <= 3; variant++) {
                states.add(block.defaultBlockState().setValue(FallenFeatureBlock.FACING, direction).setValue(FallenFeatureBlock.VARIANT, variant), 1);
            }
        }
        return states;
    }
}
