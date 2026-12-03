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
import net.numerikal.meo.recipes.DryingRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record DryingDisplay(EntryIngredient input, EntryIngredient result, Optional<Identifier> location) implements Display {
    public static final DisplaySerializer<DryingDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("input").forGetter(DryingDisplay::input),
                    EntryIngredient.codec().fieldOf("result").forGetter(DryingDisplay::result),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(DryingDisplay::location)
            ).apply(instance, DryingDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(),
                    DryingDisplay::input,

                    EntryIngredient.streamCodec(),
                    DryingDisplay::result,

                    ByteBufCodecs.optional(Identifier.STREAM_CODEC),
                    DryingDisplay::location,

                    DryingDisplay::new));

    public DryingDisplay(RecipeHolder<DryingRecipe> entry) {
        this(entry.id().identifier(), entry.value());
    }

    public DryingDisplay(Identifier identifier, DryingRecipe recipe) {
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
        return MEOREICommon.DRYING;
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
