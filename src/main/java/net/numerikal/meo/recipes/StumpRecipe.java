package net.numerikal.meo.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.StumpRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class StumpRecipe implements Recipe<StumpRecipeInput> {
    private final ItemStackTemplate result;
    private final Optional<Ingredient> input1;
    private final Optional<Ingredient> input2;
    private final Optional<Ingredient> input3;
    private final Optional<Ingredient> input4;
    private final Optional<Ingredient> input5;
    private final Optional<Ingredient> input6;
    private final Optional<Ingredient> input7;
    private final Optional<Ingredient> input8;
    private final Optional<Ingredient> input9;

    public StumpRecipe(ItemStackTemplate result,
                       Optional<Ingredient> input1, Optional<Ingredient> input2, Optional<Ingredient> input3,
                       Optional<Ingredient> input4, Optional<Ingredient> input5, Optional<Ingredient> input6,
                       Optional<Ingredient> input7, Optional<Ingredient> input8, Optional<Ingredient> input9) {
        this.result = result;
        this.input1 = input1;
        this.input2 = input2;
        this.input3 = input3;
        this.input4 = input4;
        this.input5 = input5;
        this.input6 = input6;
        this.input7 = input7;
        this.input8 = input8;
        this.input9 = input9;

    }

    public Optional<Ingredient> getInput1() {
        return input1;
    }
    public Optional<Ingredient> getInput2() {
        return input2;
    }
    public Optional<Ingredient> getInput3() {
        return input3;
    }
    public Optional<Ingredient> getInput4() {
        return input4;
    }
    public Optional<Ingredient> getInput5() {
        return input5;
    }
    public Optional<Ingredient> getInput6() {
        return input6;
    }
    public Optional<Ingredient> getInput7() {
        return input7;
    }
    public Optional<Ingredient> getInput8() {
        return input8;
    }
    public Optional<Ingredient> getInput9() {
        return input9;
    }

    public ItemStackTemplate getResult(){
        return this.result;
    }

    @Override
    public boolean matches(StumpRecipeInput input, Level level) {
        return matches(this.input1, input.input1()) && matches(this.input2, input.input2()) && matches(this.input3, input.input3()) &&
                matches(this.input4, input.input4()) && matches(this.input5, input.input5()) && matches(this.input6, input.input6()) &&
                matches(this.input7, input.input7()) && matches(this.input8, input.input8()) && matches(this.input9, input.input9());
    }

    private static boolean matches(Optional<Ingredient> ingredient, ItemStack stack) {
        return Ingredient.testOptionalIngredient(ingredient, stack);
    }

    @Override
    public ItemStack assemble(StumpRecipeInput input) {
        return this.result.create();
    }
    public static final MapCodec<StumpRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(StumpRecipe::getResult),
                    Ingredient.CODEC.optionalFieldOf("input1").forGetter(StumpRecipe::getInput1),
                    Ingredient.CODEC.optionalFieldOf("input2").forGetter(StumpRecipe::getInput2),
                    Ingredient.CODEC.optionalFieldOf("input3").forGetter(StumpRecipe::getInput3),
                    Ingredient.CODEC.optionalFieldOf("input4").forGetter(StumpRecipe::getInput4),
                    Ingredient.CODEC.optionalFieldOf("input5").forGetter(StumpRecipe::getInput5),
                    Ingredient.CODEC.optionalFieldOf("input6").forGetter(StumpRecipe::getInput6),
                    Ingredient.CODEC.optionalFieldOf("input7").forGetter(StumpRecipe::getInput7),
                    Ingredient.CODEC.optionalFieldOf("input8").forGetter(StumpRecipe::getInput8),
                    Ingredient.CODEC.optionalFieldOf("input9").forGetter(StumpRecipe::getInput9)
            ).apply(instance, StumpRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, StumpRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStackTemplate.STREAM_CODEC,
            StumpRecipe::getResult,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput1,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput2,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput3,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput4,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput5,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput6,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput7,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput8,
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
            StumpRecipe::getInput9,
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
