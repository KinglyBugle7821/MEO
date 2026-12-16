package net.numerikal.meo.recipes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.BowlMixingRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class BowlMixingRecipe implements Recipe<BowlMixingRecipeInput> {
    private final List<Ingredient> ingredients;
    private final ItemStackTemplate result;
    private final Optional<Boolean> water;

    public BowlMixingRecipe(List<Ingredient> ingredients,
                            ItemStackTemplate result,
                            Optional<Boolean> water) {
        this.ingredients = ingredients;
        this.result = result;
        this.water = water;
    }
    public List<Ingredient> getIngredients() {
        return this.ingredients;
    }

    public ItemStackTemplate getResult() {
        return this.result;
    }

    public Optional<Boolean> getWater() {
        return this.water;
    }
    public boolean matchesWater(boolean hasWater) {
        return this.water.isEmpty() || this.water.get() == hasWater;
    }
    public @Nullable int[] matchSlots(BowlMixingRecipeInput input) {
        if (!matchesWater(input.hasWater())) {
            return null;
        }

        int[] filledSlots = input.filledSlots();
        if (filledSlots.length == 0 || filledSlots.length != this.ingredients.size()) {
            return null;
        }

        int[] assignment = new int[this.ingredients.size()];
        boolean[] used = new boolean[filledSlots.length];
        if (!assign(0, input, filledSlots, used, assignment)) {
            return null;
        }
        return assignment;
    }
    private boolean assign(int ingredientIndex, BowlMixingRecipeInput input, int[] filledSlots,
                           boolean[] used, int[] assignment) {
        if (ingredientIndex >= this.ingredients.size()) {
            return true;
        }

        Ingredient ingredient = this.ingredients.get(ingredientIndex);
        for (int i = 0; i < filledSlots.length; i++) {
            if (used[i]) {
                continue;
            }

            int slot = filledSlots[i];
            if (!ingredient.test(input.getItem(slot))) {
                continue;
            }

            used[i] = true;
            assignment[ingredientIndex] = slot;
            if (this.assign(ingredientIndex + 1, input, filledSlots, used, assignment)) {
                return true;
            }
            used[i] = false;
        }
        return false;
    }
    @Override
    public boolean matches(BowlMixingRecipeInput input, Level level) {
        return matchSlots(input) != null;
    }

    @Override
    public ItemStack assemble(BowlMixingRecipeInput input) {
        return this.result.create();
    }
    public static final MapCodec<BowlMixingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(BowlMixingRecipe::getIngredients),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(BowlMixingRecipe::getResult),
                    Codec.BOOL.optionalFieldOf("water").forGetter(BowlMixingRecipe::getWater)
            ).apply(instance, BowlMixingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, BowlMixingRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
            BowlMixingRecipe::getIngredients,
            ItemStackTemplate.STREAM_CODEC,
            BowlMixingRecipe::getResult,
            ByteBufCodecs.optional(ByteBufCodecs.BOOL),
            BowlMixingRecipe::getWater,
            BowlMixingRecipe::new
    );
    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "bowl_mixing";
    }

    @Override
    public RecipeSerializer<? extends Recipe<BowlMixingRecipeInput>> getSerializer() {
        return MEORecipes.BOWL_MIXING_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<BowlMixingRecipeInput>> getType() {
        return MEORecipes.BOWL_MIXING_RECIPE_TYPE;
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
