package net.numerikal.meo.compat.rei.custom;

import com.mojang.serialization.Codec;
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
import net.numerikal.meo.recipes.BowlMixingRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record BowlMixingDisplay(EntryIngredient input1, EntryIngredient input2, EntryIngredient input3, EntryIngredient result, boolean needsWater, Optional<Identifier> location) implements Display {
    public static final DisplaySerializer<BowlMixingDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("input1").forGetter(BowlMixingDisplay::input1),
                    EntryIngredient.codec().fieldOf("input2").forGetter(BowlMixingDisplay::input2),
                    EntryIngredient.codec().fieldOf("input3").forGetter(BowlMixingDisplay::input3),
                    EntryIngredient.codec().fieldOf("result").forGetter(BowlMixingDisplay::result),
                    Codec.BOOL.optionalFieldOf("needs_water", false).forGetter(BowlMixingDisplay::needsWater),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(BowlMixingDisplay::location)
            ).apply(instance, BowlMixingDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(),
                    BowlMixingDisplay::input1,

                    EntryIngredient.streamCodec(),
                    BowlMixingDisplay::input2,

                    EntryIngredient.streamCodec(),
                    BowlMixingDisplay::input3,
                    EntryIngredient.streamCodec(),
                    BowlMixingDisplay::result,

                    ByteBufCodecs.BOOL,
                    BowlMixingDisplay::needsWater,

                    ByteBufCodecs.optional(Identifier.STREAM_CODEC),
                    BowlMixingDisplay::location,

                    BowlMixingDisplay::new));

    public BowlMixingDisplay(RecipeHolder<BowlMixingRecipe> entry){
        this(entry.id().identifier(), entry.value());
    }
    public BowlMixingDisplay(Identifier identifier, BowlMixingRecipe recipe){
        this(
                input(recipe, 0),
                input(recipe, 1),
                input(recipe, 2),
                EntryIngredients.of(recipe.getResult().create()),
                recipe.getWater().orElse(false),
                Optional.of(identifier)
        );
    }

    private static EntryIngredient input(BowlMixingRecipe recipe, int index) {
        return index < recipe.getIngredients().size()
                ? EntryIngredients.ofIngredient(recipe.getIngredients().get(index))
                : EntryIngredient.empty();
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(input1, input2, input3);
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(result);
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return MEOREICommon.BOWL_MIXING;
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
