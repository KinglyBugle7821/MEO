package net.numerikal.meo.recipes.inputs;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record StumpRecipeInput(ItemStack input1, ItemStack input2, ItemStack input3,
                               ItemStack input4, ItemStack input5, ItemStack input6,
                               ItemStack input7, ItemStack input8, ItemStack input9) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index){
            case 0 -> this.input1;
            case 1 -> this.input2;
            case 2 -> this.input3;
            case 3 -> this.input4;
            case 4 -> this.input5;
            case 5 -> this.input6;
            case 6 -> this.input7;
            case 7 -> this.input8;
            case 8 -> this.input9;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int size() {
        return 9;
    }
}
