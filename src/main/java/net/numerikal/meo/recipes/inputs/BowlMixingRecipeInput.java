package net.numerikal.meo.recipes.inputs;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record BowlMixingRecipeInput(ItemStack input1, ItemStack input2, ItemStack input3, boolean hasWater) implements RecipeInput {

    @Override
    public ItemStack getItem(int index) {
        return switch (index){
            case 0 -> input1;
            case 1 -> input2;
            case 2 -> input3;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int size() {
        return 3;
    }
    public int[] filledSlots() {
        int count = 0;
        for (int i = 0; i < size(); i++) {
            if (!getItem(i).isEmpty()) {
                count++;
            }
        }

        int[] slots = new int[count];
        int index = 0;
        for (int i = 0; i < size(); i++) {
            if (!getItem(i).isEmpty()) {
                slots[index++] = i;
            }
        }
        return slots;
    }
}
