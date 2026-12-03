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
import net.numerikal.meo.recipes.StumpRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record StumpDisplay(
        EntryIngredient input1, EntryIngredient input2, EntryIngredient input3,
        EntryIngredient input4, EntryIngredient input5, EntryIngredient input6,
        EntryIngredient input7, EntryIngredient input8, EntryIngredient input9,
        EntryIngredient result, Optional<Identifier> location
) implements Display {
    public static final DisplaySerializer<StumpDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("input1").forGetter(StumpDisplay::input1),
                    EntryIngredient.codec().fieldOf("input2").forGetter(StumpDisplay::input2),
                    EntryIngredient.codec().fieldOf("input3").forGetter(StumpDisplay::input3),
                    EntryIngredient.codec().fieldOf("input4").forGetter(StumpDisplay::input4),
                    EntryIngredient.codec().fieldOf("input5").forGetter(StumpDisplay::input5),
                    EntryIngredient.codec().fieldOf("input6").forGetter(StumpDisplay::input6),
                    EntryIngredient.codec().fieldOf("input7").forGetter(StumpDisplay::input7),
                    EntryIngredient.codec().fieldOf("input8").forGetter(StumpDisplay::input8),
                    EntryIngredient.codec().fieldOf("input9").forGetter(StumpDisplay::input9),
                    EntryIngredient.codec().fieldOf("result").forGetter(StumpDisplay::result),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(StumpDisplay::location)
            ).apply(instance, StumpDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(), StumpDisplay::input1,
                    EntryIngredient.streamCodec(), StumpDisplay::input2,
                    EntryIngredient.streamCodec(), StumpDisplay::input3,
                    EntryIngredient.streamCodec(), StumpDisplay::input4,
                    EntryIngredient.streamCodec(), StumpDisplay::input5,
                    EntryIngredient.streamCodec(), StumpDisplay::input6,
                    EntryIngredient.streamCodec(), StumpDisplay::input7,
                    EntryIngredient.streamCodec(), StumpDisplay::input8,
                    EntryIngredient.streamCodec(), StumpDisplay::input9,
                    EntryIngredient.streamCodec(), StumpDisplay::result,
                    ByteBufCodecs.optional(Identifier.STREAM_CODEC), StumpDisplay::location,
                    StumpDisplay::new));

    public StumpDisplay(RecipeHolder<StumpRecipe> entry) {
        this(entry.id().identifier(), entry.value());
    }

    public StumpDisplay(Identifier identifier, StumpRecipe recipe) {
        this(
                recipe.getInput1().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput2().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput3().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput4().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput5().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput6().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput7().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput8().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                recipe.getInput9().map(EntryIngredients::ofIngredient).orElse(EntryIngredient.empty()),
                EntryIngredients.of(recipe.getResult().create()),
                Optional.of(identifier)
        );
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(input1, input2, input3, input4, input5, input6, input7, input8, input9);
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(result);
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return MEOREICommon.STUMP;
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
