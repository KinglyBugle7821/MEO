package net.numerikal.meo.registry.misc;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.numerikal.meo.MEO;
import net.numerikal.meo.recipes.*;

public class MEORecipes {
    public static final RecipeSerializer<GrillingRecipe> GRILLING_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("grilling"),
            new RecipeSerializer<>(GrillingRecipe.CODEC, GrillingRecipe.STREAM_CODEC)
    );
    public static final RecipeType<GrillingRecipe> GRILLING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("grilling"),
            new RecipeType<GrillingRecipe>() { }
    );

    public static final RecipeSerializer<DryingRecipe> DRYING_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("drying"),
            new RecipeSerializer<>(DryingRecipe.CODEC, DryingRecipe.STREAM_CODEC)
    );
    public static final RecipeType<DryingRecipe> DRYING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("drying"),
            new RecipeType<DryingRecipe>() { }
    );

    public static final RecipeSerializer<KnappingRecipe> KNAPPING_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("knapping"),
            new RecipeSerializer<>(KnappingRecipe.CODEC, KnappingRecipe.STREAM_CODEC)
    );
    public static final RecipeType<KnappingRecipe> KNAPPING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("knapping"),
            new RecipeType<KnappingRecipe>() { }
    );

    public static final RecipeSerializer<StumpRecipe> STUMP_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("stump"),
            new RecipeSerializer<>(StumpRecipe.CODEC, StumpRecipe.STREAM_CODEC)
    );
    public static final RecipeType<StumpRecipe> STUMP_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("stump"),
            new RecipeType<StumpRecipe>() { }
    );

    public static final RecipeSerializer<PotteryFiringRecipe> POTTERY_FIRING_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("pottery_firing"),
            new RecipeSerializer<>(PotteryFiringRecipe.CODEC, PotteryFiringRecipe.STREAM_CODEC)
    );
    public static final RecipeType<PotteryFiringRecipe> POTTERY_FIRING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("pottery_firing"),
            new RecipeType<PotteryFiringRecipe>() { }
    );

    public static final RecipeSerializer<CookingPotRecipe> COOKING_POT_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("cooking_pot"),
            new RecipeSerializer<>(CookingPotRecipe.CODEC, CookingPotRecipe.STREAM_CODEC)
    );
    public static final RecipeType<CookingPotRecipe> COOKING_POT_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("cooking_pot"),
            new RecipeType<CookingPotRecipe>() { }
    );

    public static final RecipeSerializer<BowlMixingRecipe> BOWL_MIXING_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("bowl_mixing"),
            new RecipeSerializer<>(BowlMixingRecipe.CODEC, BowlMixingRecipe.STREAM_CODEC)
    );
    public static final RecipeType<BowlMixingRecipe> BOWL_MIXING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("bowl_mixing"),
            new RecipeType<BowlMixingRecipe>() { }
    );

    public static final RecipeSerializer<SmokingRecipe> SMOKING_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("smoking"),
            new RecipeSerializer<>(SmokingRecipe.CODEC, SmokingRecipe.STREAM_CODEC)
    );
    public static final RecipeType<SmokingRecipe> SMOKING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("smoking"),
            new RecipeType<SmokingRecipe>() { }
    );

    public static final RecipeSerializer<CarpenterBenchRecipe> CARPENTER_BENCH_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            MEO.id("carpenter_bench"),
            new RecipeSerializer<>(CarpenterBenchRecipe.CODEC, CarpenterBenchRecipe.STREAM_CODEC)
    );
    public static final RecipeType<CarpenterBenchRecipe> CARPENTER_BENCH_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            MEO.id("carpenter_bench"),
            new RecipeType<CarpenterBenchRecipe>() { }
    );
    public static void initialize(){}
}
