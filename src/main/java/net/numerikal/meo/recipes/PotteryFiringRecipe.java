package net.numerikal.meo.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.PotteryFiringRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;

public class PotteryFiringRecipe implements Recipe<PotteryFiringRecipeInput> {
    private final ItemStackTemplate result;
    private final Ingredient input;

    public PotteryFiringRecipe(ItemStackTemplate result, Ingredient input) {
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
    public boolean matches(PotteryFiringRecipeInput input, Level level) {
        return this.input.test(input.input());
    }

    @Override
    public ItemStack assemble(PotteryFiringRecipeInput input) {
        return this.result.create();
    }
    public static final MapCodec<PotteryFiringRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(PotteryFiringRecipe::getResult),
                    Ingredient.CODEC.fieldOf("input").forGetter(PotteryFiringRecipe::getInput)
            ).apply(instance, PotteryFiringRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, PotteryFiringRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStackTemplate.STREAM_CODEC,
            PotteryFiringRecipe::getResult,
            Ingredient.CONTENTS_STREAM_CODEC,
            PotteryFiringRecipe::getInput,
            PotteryFiringRecipe::new
    );
    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "pottery_firing";
    }

    @Override
    public RecipeSerializer<? extends Recipe<PotteryFiringRecipeInput>> getSerializer() {
        return MEORecipes.POTTERY_FIRING_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<PotteryFiringRecipeInput>> getType() {
        return MEORecipes.POTTERY_FIRING_RECIPE_TYPE;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }
}
