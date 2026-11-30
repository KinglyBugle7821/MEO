package net.numerikal.meo.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.numerikal.meo.recipes.inputs.KnappingRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;
import org.jspecify.annotations.Nullable;

public class KnappingRecipe implements Recipe<KnappingRecipeInput> {
    private final ItemStackTemplate result;
    private final Ingredient mainHandItem;
    private final Ingredient offHandItem;

    public KnappingRecipe(ItemStackTemplate result, Ingredient mainHandItem, Ingredient offHandItem) {
        this.result = result;
        this.mainHandItem = mainHandItem;
        this.offHandItem = offHandItem;
    }

    public ItemStackTemplate getResult(){
        return this.result;
    }
    public Ingredient getMainHandItem(){
        return this.mainHandItem;
    }

    public Ingredient getOffHandItem() {
        return this.offHandItem;
    }

    @Override
    public boolean matches(KnappingRecipeInput input, Level level) {
        return this.mainHandItem.test(input.mainHandItem()) && this.offHandItem.test(input.offHandItem());
    }

    @Override
    public ItemStack assemble(KnappingRecipeInput input) {
        return this.result.create();
    }
    public static final MapCodec<KnappingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(KnappingRecipe::getResult),
                    Ingredient.CODEC.fieldOf("mainHandItem").forGetter(KnappingRecipe::getMainHandItem),
                    Ingredient.CODEC.fieldOf("offHandItem").forGetter(KnappingRecipe::getOffHandItem)
            ).apply(instance, KnappingRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, KnappingRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStackTemplate.STREAM_CODEC,
            KnappingRecipe::getResult,
            Ingredient.CONTENTS_STREAM_CODEC,
            KnappingRecipe::getMainHandItem,
            Ingredient.CONTENTS_STREAM_CODEC,
            KnappingRecipe::getOffHandItem,
            KnappingRecipe::new
    );
    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "knapping";
    }

    @Override
    public RecipeSerializer<? extends Recipe<KnappingRecipeInput>> getSerializer() {
        return MEORecipes.KNAPPING_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<KnappingRecipeInput>> getType() {
        return MEORecipes.KNAPPING_RECIPE_TYPE;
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
