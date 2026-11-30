package net.numerikal.meo.recipes.inputs;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record KnappingRecipeInput(ItemStack mainHandItem, ItemStack offHandItem) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index){
            case 0 -> this.mainHandItem;
            case 1 -> this.offHandItem;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int size() {
        return 2;
    }
}
