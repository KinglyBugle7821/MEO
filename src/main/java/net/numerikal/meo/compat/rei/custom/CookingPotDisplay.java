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
import net.numerikal.meo.recipes.CookingPotRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record CookingPotDisplay(EntryIngredient input1, EntryIngredient input2, EntryIngredient input3, EntryIngredient input4, EntryIngredient input5, EntryIngredient input6, EntryIngredient result, boolean needsWater, boolean needsSalt, Optional<Identifier> location) implements Display {
    public static final DisplaySerializer<CookingPotDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("input1").forGetter(CookingPotDisplay::input1),
                    EntryIngredient.codec().fieldOf("input2").forGetter(CookingPotDisplay::input2),
                    EntryIngredient.codec().fieldOf("input3").forGetter(CookingPotDisplay::input3),
                    EntryIngredient.codec().fieldOf("input4").forGetter(CookingPotDisplay::input4),
                    EntryIngredient.codec().fieldOf("input5").forGetter(CookingPotDisplay::input5),
                    EntryIngredient.codec().fieldOf("input6").forGetter(CookingPotDisplay::input6),
                    EntryIngredient.codec().fieldOf("result").forGetter(CookingPotDisplay::result),
                    Codec.BOOL.optionalFieldOf("needs_water", false).forGetter(CookingPotDisplay::needsWater),
                    Codec.BOOL.optionalFieldOf("needs_salt", false).forGetter(CookingPotDisplay::needsSalt),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(CookingPotDisplay::location)
            ).apply(instance, CookingPotDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::input1,

                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::input2,

                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::input3,

                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::input4,

                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::input5,

                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::input6,

                    EntryIngredient.streamCodec(),
                    CookingPotDisplay::result,

                    ByteBufCodecs.BOOL,
                    CookingPotDisplay::needsWater,

                    ByteBufCodecs.BOOL,
                    CookingPotDisplay::needsSalt,

                    ByteBufCodecs.optional(Identifier.STREAM_CODEC),
                    CookingPotDisplay::location,

                    CookingPotDisplay::new));

    public CookingPotDisplay (RecipeHolder<CookingPotRecipe> entry){
        this(entry.id().identifier(), entry.value());
    }
    public CookingPotDisplay(Identifier identifier, CookingPotRecipe recipe){
        this(
                input(recipe, 0),
                input(recipe, 1),
                input(recipe, 2),
                input(recipe, 3),
                input(recipe, 4),
                input(recipe, 5),
                EntryIngredients.of(recipe.getResult().create()),
                recipe.getWater().orElse(false),
                recipe.getSalt().orElse(false),
                Optional.of(identifier)
        );
    }

    private static EntryIngredient input(CookingPotRecipe recipe, int index) {
        return index < recipe.getIngredients().size()
                ? EntryIngredients.ofIngredient(recipe.getIngredients().get(index))
                : EntryIngredient.empty();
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
        return MEOREICommon.COOKING_POT;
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
