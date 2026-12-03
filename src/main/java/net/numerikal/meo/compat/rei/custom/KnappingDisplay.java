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
import net.numerikal.meo.recipes.KnappingRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record KnappingDisplay(EntryIngredient mainHand, EntryIngredient offHand, EntryIngredient result, Optional<Identifier> location) implements Display {
    public static final DisplaySerializer<KnappingDisplay> SERIALIZER = DisplaySerializer.of(
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    EntryIngredient.codec().fieldOf("main_hand").forGetter(KnappingDisplay::mainHand),
                    EntryIngredient.codec().fieldOf("off_hand").forGetter(KnappingDisplay::offHand),
                    EntryIngredient.codec().fieldOf("result").forGetter(KnappingDisplay::result),
                    Identifier.CODEC.optionalFieldOf("location").forGetter(KnappingDisplay::location)
            ).apply(instance, KnappingDisplay::new)),
            StreamCodec.composite(
                    EntryIngredient.streamCodec(),
                    KnappingDisplay::mainHand,

                    EntryIngredient.streamCodec(),
                    KnappingDisplay::offHand,

                    EntryIngredient.streamCodec(),
                    KnappingDisplay::result,

                    ByteBufCodecs.optional(Identifier.STREAM_CODEC),
                    KnappingDisplay::location,

                    KnappingDisplay::new));

    public KnappingDisplay(RecipeHolder<KnappingRecipe> entry) {
        this(entry.id().identifier(), entry.value());
    }

    public KnappingDisplay(Identifier identifier, KnappingRecipe recipe) {
        this(
                EntryIngredients.ofIngredient(recipe.getMainHandItem()),
                EntryIngredients.ofIngredient(recipe.getOffHandItem()),
                EntryIngredients.of(recipe.getResult().create()),
                Optional.of(identifier)
        );
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(mainHand, offHand);
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(result);
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return MEOREICommon.KNAPPING;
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
