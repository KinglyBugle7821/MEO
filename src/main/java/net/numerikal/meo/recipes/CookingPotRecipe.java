package net.numerikal.meo.recipes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.CookingPotRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

/**
 * A cooking pot recipe.
 *
 * <p>Ingredients are matched in an order-insensitive way, but the amount of
 * filled pot slots has to match the ingredient count exactly. This means a
 * recipe with two ingredients only matches a pot containing exactly two
 * non-empty slots.</p>
 *
 * <p>The {@code water} field can require water ({@code true}), forbid it
 * ({@code false}) or ignore the water state (field omitted).</p>
 */
public class CookingPotRecipe implements Recipe<CookingPotRecipeInput> {
    public static final int DEFAULT_COOKING_TIME = 20 * 60;

    private final List<Ingredient> ingredients;
    private final ItemStackTemplate result;
    private final Optional<Boolean> water;
    private final Optional<Boolean> salt;
    private final int cookingTime;
    private final Optional<ItemStackTemplate> containerRemainder;

    public CookingPotRecipe(List<Ingredient> ingredients, ItemStackTemplate result,
                            Optional<Boolean> water, Optional<Boolean> salt,
                            int cookingTime, Optional<ItemStackTemplate> containerRemainder) {
        this.ingredients = List.copyOf(ingredients);
        this.result = result;
        this.water = water;
        this.salt = salt;
        this.cookingTime = Math.max(1, cookingTime);
        this.containerRemainder = containerRemainder;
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
    public Optional<Boolean> getSalt() {
        return this.salt;
    }

    public int getCookingTime() {
        return this.cookingTime;
    }

    public Optional<ItemStackTemplate> getContainerRemainder() {
        return this.containerRemainder;
    }

    public boolean matchesWater(boolean hasWater) {
        return this.water.isEmpty() || this.water.get() == hasWater;
    }
    public boolean matchesSalt(boolean hasSalt) {
        return this.salt.isEmpty() || this.salt.get() == hasSalt;
    }

    /**
     * Matches the recipe against the pot and returns the slot used by each
     * ingredient, or {@code null} when the recipe does not match.
     *
     * <p>The returned array is indexed by ingredient. Backtracking is used so
     * overlapping tags and duplicate ingredients are handled correctly.</p>
     */
    public @Nullable int[] matchSlots(CookingPotRecipeInput input) {
        if (!matchesWater(input.hasWater())) {
            return null;
        }
        if (!matchesSalt(input.hasSalt())) {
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

    private boolean assign(int ingredientIndex, CookingPotRecipeInput input, int[] filledSlots,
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
    public boolean matches(CookingPotRecipeInput input, Level level) {
        return matchSlots(input) != null;
    }

    @Override
    public ItemStack assemble(CookingPotRecipeInput input) {
        return this.result.create();
    }

    public static final MapCodec<CookingPotRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(CookingPotRecipe::getIngredients),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(CookingPotRecipe::getResult),
                    Codec.BOOL.optionalFieldOf("water").forGetter(CookingPotRecipe::getWater),
                    Codec.BOOL.optionalFieldOf("salt").forGetter(CookingPotRecipe::getSalt),
                    Codec.INT.optionalFieldOf("cooking_time", DEFAULT_COOKING_TIME).forGetter(CookingPotRecipe::getCookingTime),
                    ItemStackTemplate.CODEC.optionalFieldOf("container_remainder").forGetter(CookingPotRecipe::getContainerRemainder)
            ).apply(instance, CookingPotRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, CookingPotRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
            CookingPotRecipe::getIngredients,
            ItemStackTemplate.STREAM_CODEC,
            CookingPotRecipe::getResult,
            ByteBufCodecs.optional(ByteBufCodecs.BOOL),
            CookingPotRecipe::getWater,
            ByteBufCodecs.optional(ByteBufCodecs.BOOL),
            CookingPotRecipe::getSalt,
            ByteBufCodecs.VAR_INT,
            CookingPotRecipe::getCookingTime,
            ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC),
            CookingPotRecipe::getContainerRemainder,
            CookingPotRecipe::new
    );

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "cooking_pot";
    }

    @Override
    public RecipeSerializer<? extends Recipe<CookingPotRecipeInput>> getSerializer() {
        return MEORecipes.COOKING_POT_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<CookingPotRecipeInput>> getType() {
        return MEORecipes.COOKING_POT_RECIPE_TYPE;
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
