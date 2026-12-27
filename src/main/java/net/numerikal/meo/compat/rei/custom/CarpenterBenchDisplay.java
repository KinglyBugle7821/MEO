package net.numerikal.meo.compat.rei.custom;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.display.DisplaySerializer;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.numerikal.meo.compat.rei.MEOREICommon;
import net.numerikal.meo.recipes.CarpenterBenchRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record CarpenterBenchDisplay(
        EntryIngredient input1, EntryIngredient input2, EntryIngredient input3,
        EntryIngredient input4, EntryIngredient input5, EntryIngredient input6,
        EntryIngredient result, Optional<Identifier> location
) implements Display {
    public static final DisplaySerializer<CarpenterBenchDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("input1").forGetter(CarpenterBenchDisplay::input1),
                    EntryIngredient.codec().fieldOf("input2").forGetter(CarpenterBenchDisplay::input2),
                    EntryIngredient.codec().fieldOf("input3").forGetter(CarpenterBenchDisplay::input3),
                    EntryIngredient.codec().fieldOf("input4").forGetter(CarpenterBenchDisplay::input4),
                    EntryIngredient.codec().fieldOf("input5").forGetter(CarpenterBenchDisplay::input5),
                    EntryIngredient.codec().fieldOf("input6").forGetter(CarpenterBenchDisplay::input6),
                    EntryIngredient.codec().fieldOf("result").forGetter(CarpenterBenchDisplay::result),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(CarpenterBenchDisplay::location)
            ).apply(instance, CarpenterBenchDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::input1,
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::input2,
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::input3,
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::input4,
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::input5,
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::input6,
                    EntryIngredient.streamCodec(), CarpenterBenchDisplay::result,
                    ByteBufCodecs.optional(Identifier.STREAM_CODEC), CarpenterBenchDisplay::location,
                    CarpenterBenchDisplay::new));

    public CarpenterBenchDisplay(RecipeHolder<CarpenterBenchRecipe> entry) {
        this(entry.id().identifier(), entry.value());
    }

    public CarpenterBenchDisplay(Identifier identifier, CarpenterBenchRecipe recipe) {
        this(
                recipe.getInput1().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput2().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput3().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput4().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput5().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput6().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                EntryIngredients.of(recipe.getResult().create()),
                Optional.of(identifier)
        );
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(input1, input2, input3, input4, input5, input6);
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(result);
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return MEOREICommon.CARPENTER_BENCH;
    }

    @Override
    public Optional<Identifier> getDisplayLocation() {
        return location;
    }

    @Override
    public @Nullable DisplaySerializer<? extends Display> getSerializer() {
        return SERIALIZER;
    }
}
