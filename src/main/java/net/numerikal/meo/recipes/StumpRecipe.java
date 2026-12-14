package net.numerikal.meo.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.StumpRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class StumpRecipe implements Recipe<StumpRecipeInput> {
    private final ShapedRecipePattern pattern;
    private final ItemStackTemplate result;

    public StumpRecipe(ShapedRecipePattern pattern, ItemStackTemplate result) {
        this.pattern = pattern;
        this.result = result;
    }

    public ShapedRecipePattern getPattern() {
        return pattern;
    }

    public ItemStackTemplate getResult() {
        return result;
    }

    @Override
    public boolean matches(StumpRecipeInput input, Level level) {
        // The stump stores its slots relative to the player: input1..3 are the
        // near row and input7..9 are the far row. Feed the grid top-to-bottom
        // so pattern row 0 lines up with the far row the player sees.
        CraftingInput craftingInput = CraftingInput.of(3, 3, List.of(
                input.input7(), input.input8(), input.input9(),
                input.input4(), input.input5(), input.input6(),
                input.input1(), input.input2(), input.input3()
        ));
        return this.pattern.matches(craftingInput);
    }

    @Override
    public ItemStack assemble(StumpRecipeInput input) {
        return this.result.create();
    }

    private Optional<Ingredient> ingredientAt(int row, int column) {
        if (row < 0 || row >= this.pattern.height() || column < 0 || column >= this.pattern.width()) {
            return Optional.empty();
        }
        return this.pattern.ingredients().get(row * this.pattern.width() + column);
    }

    public Optional<Ingredient> getInput1() {
        return ingredientAt(2, 0);
    }

    public Optional<Ingredient> getInput2() {
        return ingredientAt(2, 1);
    }

    public Optional<Ingredient> getInput3() {
        return ingredientAt(2, 2);
    }

    public Optional<Ingredient> getInput4() {
        return ingredientAt(1, 0);
    }

    public Optional<Ingredient> getInput5() {
        return ingredientAt(1, 1);
    }

    public Optional<Ingredient> getInput6() {
        return ingredientAt(1, 2);
    }

    public Optional<Ingredient> getInput7() {
        return ingredientAt(0, 0);
    }

    public Optional<Ingredient> getInput8() {
        return ingredientAt(0, 1);
    }

    public Optional<Ingredient> getInput9() {
        return ingredientAt(0, 2);
    }

    public static final MapCodec<StumpRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ShapedRecipePattern.MAP_CODEC.forGetter(StumpRecipe::getPattern),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(StumpRecipe::getResult)
            ).apply(instance, StumpRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, StumpRecipe> STREAM_CODEC = StreamCodec.composite(
            ShapedRecipePattern.STREAM_CODEC,
            StumpRecipe::getPattern,
            ItemStackTemplate.STREAM_CODEC,
            StumpRecipe::getResult,
            StumpRecipe::new
    );

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "stump";
    }

    @Override
    public RecipeSerializer<? extends Recipe<StumpRecipeInput>> getSerializer() {
        return MEORecipes.STUMP_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<StumpRecipeInput>> getType() {
        return MEORecipes.STUMP_RECIPE_TYPE;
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
    public @Nullable RecipeBookCategory recipeBookCategory() {
        return null;
    }
}
