package net.numerikal.meo.registry.misc;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.numerikal.meo.MEO;
import net.numerikal.meo.recipes.DryingRecipe;
import net.numerikal.meo.recipes.GrillingRecipe;
import net.numerikal.meo.recipes.KnappingRecipe;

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

    public static void initialize(){}
}
