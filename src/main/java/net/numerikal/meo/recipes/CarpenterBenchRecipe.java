package net.numerikal.meo.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.util.ExtraCodecs;
import net.numerikal.meo.recipes.inputs.CarpenterBenchRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CarpenterBenchRecipe implements Recipe<CarpenterBenchRecipeInput> {
    private final ItemStackTemplate result;
    private final ShapedRecipePattern pattern;
    private final PatternData patternData;

    private CarpenterBenchRecipe(PatternData patternData, ItemStackTemplate result) {
        this.patternData = patternData;
        this.pattern = patternData.toPattern();
        this.result = result;
    }

    public CarpenterBenchRecipe(ShapedRecipePattern pattern, ItemStackTemplate result) {
        this.pattern = pattern;
        this.patternData = PatternData.fromPattern(pattern);
        this.result = result;
    }

    public ShapedRecipePattern getPattern() {
        return pattern;
    }

    public ItemStackTemplate getResult() {
        return result;
    }

    @Override
    public boolean matches(CarpenterBenchRecipeInput input, Level level) {
        CraftingInput craftingInput = CraftingInput.of(6, 1, List.of(
                input.input4(), input.input5(), input.input6(),
                input.input1(), input.input2(), input.input3()
        ));
        if (this.pattern.height() != 1 || craftingInput.ingredientCount() != this.pattern.ingredients().stream().flatMap(Optional::stream).count()) {
            return false;
        }

        for (int offset = 0; offset <= craftingInput.width() - this.pattern.width(); offset++) {
            boolean matches = true;
            for (int column = 0; column < craftingInput.width(); column++) {
                Optional<Ingredient> expected = column >= offset && column < offset + this.pattern.width()
                        ? this.pattern.ingredients().get(column - offset)
                        : Optional.empty();
                if (!Ingredient.testOptionalIngredient(expected, craftingInput.getItem(column, 0))) {
                    matches = false;
                    break;
                }
            }
            if (matches) return true;
        }
        return false;
    }

    @Override
    public ItemStack assemble(CarpenterBenchRecipeInput input) {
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
    public static final MapCodec<CarpenterBenchRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    PatternData.CODEC.forGetter(recipe -> recipe.patternData),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(CarpenterBenchRecipe::getResult)
            ).apply(instance, CarpenterBenchRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, CarpenterBenchRecipe> STREAM_CODEC = StreamCodec.composite(
            ShapedRecipePattern.STREAM_CODEC,
            CarpenterBenchRecipe::getPattern,
            ItemStackTemplate.STREAM_CODEC,
            CarpenterBenchRecipe::getResult,
            CarpenterBenchRecipe::new
    );

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "carpenter_bench";
    }

    @Override
    public RecipeSerializer<? extends Recipe<CarpenterBenchRecipeInput>> getSerializer() {
        return MEORecipes.CARPENTER_BENCH_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<CarpenterBenchRecipeInput>> getType() {
        return MEORecipes.CARPENTER_BENCH_RECIPE_TYPE;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    private record PatternData(Map<Character, Ingredient> key, List<String> rows) {
        private static final Codec<Character> SYMBOL_CODEC = Codec.STRING.comapFlatMap(symbol -> {
            if (symbol.length() != 1 || symbol.charAt(0) == ' ') {
                return DataResult.error(() -> "Recipe keys must be one non-space character");
            }
            return DataResult.success(symbol.charAt(0));
        }, String::valueOf);

        private static final Codec<List<String>> ROWS_CODEC = Codec.STRING.listOf().comapFlatMap(rows -> {
            if (rows.size() != 1) return DataResult.error(() -> "Carpenter bench recipes must have exactly one row");
            int width = rows.getFirst().length();
            if (width < 1 || width > 6) return DataResult.error(() -> "Carpenter bench recipe width must be between 1 and 6");
            if (rows.getFirst().isBlank()) return DataResult.error(() -> "Carpenter bench recipe row cannot be blank");
            return DataResult.success(rows);
        }, rows -> rows);

        private static final MapCodec<PatternData> CODEC = RecordCodecBuilder.<PatternData>mapCodec(instance ->
                instance.group(
                        ExtraCodecs.strictUnboundedMap(SYMBOL_CODEC, Ingredient.CODEC).fieldOf("key").forGetter(PatternData::key),
                        ROWS_CODEC.fieldOf("pattern").forGetter(PatternData::rows)
                ).apply(instance, PatternData::new)
        ).flatXmap(data -> data.validate(), DataResult::success);

        private DataResult<PatternData> validate() {
            String row = rows.getFirst();
            for (int i = 0; i < row.length(); i++) {
                char symbol = row.charAt(i);
                if (symbol != ' ' && !key.containsKey(symbol)) {
                    return DataResult.error(() -> "Pattern references undefined symbol '" + symbol + "'");
                }
            }
            for (char symbol : key.keySet()) {
                if (row.indexOf(symbol) < 0) return DataResult.error(() -> "Key defines unused symbol '" + symbol + "'");
            }
            return DataResult.success(this);
        }

        private ShapedRecipePattern toPattern() {
            List<Optional<Ingredient>> ingredients = new ArrayList<>(rows.getFirst().length());
            for (int i = 0; i < rows.getFirst().length(); i++) {
                char symbol = rows.getFirst().charAt(i);
                ingredients.add(symbol == ' ' ? Optional.empty() : Optional.of(key.get(symbol)));
            }
            return new ShapedRecipePattern(rows.getFirst().length(), 1, ingredients, Optional.empty());
        }

        private static PatternData fromPattern(ShapedRecipePattern pattern) {
            Map<Character, Ingredient> key = new HashMap<>();
            StringBuilder row = new StringBuilder(pattern.width());
            for (int i = 0; i < pattern.width(); i++) {
                Optional<Ingredient> ingredient = pattern.ingredients().get(i);
                if (ingredient.isEmpty()) {
                    row.append(' ');
                } else {
                    char symbol = (char) ('a' + i);
                    key.put(symbol, ingredient.get());
                    row.append(symbol);
                }
            }
            return new PatternData(key, List.of(row.toString()));
        }
    }
}
