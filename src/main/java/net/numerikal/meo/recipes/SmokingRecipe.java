package net.numerikal.meo.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.SmokingRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;

public class SmokingRecipe implements Recipe<SmokingRecipeInput> {
    private final ItemStackTemplate result;
    private final Ingredient input;

    public SmokingRecipe(ItemStackTemplate result, Ingredient input) {
        this.result = result;
        this.input = input;
    }

    public ItemStackTemplate getResult() {
        return result;
    }

    public Ingredient getInput() {
        return input;
    }

    @Override
    public boolean matches(SmokingRecipeInput input, Level level) {
        return this.input.test(input.input());
    }

    @Override
    public ItemStack assemble(SmokingRecipeInput input) {
        return this.result.create();
    }
    public static final MapCodec<SmokingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(SmokingRecipe::getResult),
                    Ingredient.CODEC.fieldOf("input").forGetter(SmokingRecipe::getInput)
            ).apply(instance, SmokingRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, SmokingRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStackTemplate.STREAM_CODEC,
            SmokingRecipe::getResult,
            Ingredient.CONTENTS_STREAM_CODEC,
            SmokingRecipe::getInput,
            SmokingRecipe::new
    );
    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "smoking";
    }

    @Override
    public RecipeSerializer<? extends Recipe<SmokingRecipeInput>> getSerializer() {
        return MEORecipes.SMOKING_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<SmokingRecipeInput>> getType() {
        return MEORecipes.SMOKING_RECIPE_TYPE;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }
}
