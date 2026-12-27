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
import net.numerikal.meo.recipes.PotteryFiringRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record PotteryFiringDisplay(EntryIngredient input, EntryIngredient result, Optional<Identifier> location) implements Display {
    public static final DisplaySerializer<PotteryFiringDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("input").forGetter(PotteryFiringDisplay::input),
                    EntryIngredient.codec().fieldOf("result").forGetter(PotteryFiringDisplay::result),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(PotteryFiringDisplay::location)
            ).apply(instance, PotteryFiringDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(),
                    PotteryFiringDisplay::input,

                    EntryIngredient.streamCodec(),
                    PotteryFiringDisplay::result,

                    ByteBufCodecs.optional(Identifier.STREAM_CODEC),
                    PotteryFiringDisplay::location,

                    PotteryFiringDisplay::new));

    public PotteryFiringDisplay(RecipeHolder<PotteryFiringRecipe> entry) {
        this(entry.id().identifier(), entry.value());
    }

    public PotteryFiringDisplay(Identifier identifier, PotteryFiringRecipe recipe) {
        this(
                EntryIngredients.ofIngredient(recipe.getInput()),
                EntryIngredients.of(recipe.getResult().create()),
                Optional.of(identifier)
        );
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(input);
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(result);
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return MEOREICommon.POTTERY_FIRING;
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
