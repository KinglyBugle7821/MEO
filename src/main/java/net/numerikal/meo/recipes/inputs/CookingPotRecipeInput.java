package net.numerikal.meo.recipes.inputs;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record CookingPotRecipeInput(ItemStack input1, ItemStack input2, ItemStack input3,
                                    ItemStack input4, ItemStack input5, ItemStack input6,
                                    boolean hasWater, boolean hasSalt) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index) {
            case 0 -> input1;
            case 1 -> input2;
            case 2 -> input3;
            case 3 -> input4;
            case 4 -> input5;
            case 5 -> input6;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int size() {
        return 6;
    }

    /**
     * Returns the indexes of all non-empty pot slots, in slot order.
     */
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
