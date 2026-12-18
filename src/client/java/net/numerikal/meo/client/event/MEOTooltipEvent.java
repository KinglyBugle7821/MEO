package net.numerikal.meo.client.event;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.util.FoodNutrition;
import net.numerikal.meo.util.WaterQuality;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class MEOTooltipEvent {
    public MEOTooltipEvent(){
        ItemTooltipCallback.EVENT.register((stack, context, type, tooltip) -> {
            Float waterAmount = stack.get(MEOComponents.WATER_AMOUNT);
            WaterQuality waterQuality = stack.get(MEOComponents.WATER_QUALITY);
            Float spoilTime = stack.get(MEOComponents.SPOIL_TIME);
            Float containerSpoilTime = stack.get(MEOComponents.CONTAINER_SPOIL_TIME);
            Boolean isSpoiled = stack.get(MEOComponents.IS_SPOILED);
            Boolean isBoiled = stack.get(MEOComponents.IS_BOILED);
            Boolean isSalty = stack.get(MEOComponents.IS_SALTY);

            Boolean isLit = stack.get(MEOComponents.LIT);
            Integer fireTime = stack.get(MEOComponents.FIRE_TIME);

            if (isLit != null && fireTime != null){
                tooltip.add(Component.translatable("item.meo.tinder_bundle.is_lit", isLit ? "Lit" : "Unlit").withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.translatable("item.meo.tinder_bundle.fire_time", Math.round(fireTime / 20d)).withStyle(ChatFormatting.GRAY));
            }

            if (waterAmount != null && waterQuality != null && isBoiled != null && isSalty != null) {
                String waterQualityText =
                        waterQuality == WaterQuality.SAFE ? "Safe" :
                                waterQuality == WaterQuality.MURKY ? "Murky" :
                                        waterQuality == WaterQuality.DIRTY ? "Dirty" :
                                                waterQuality == WaterQuality.TOXIC ? "Toxic" :
                                                        waterQuality == WaterQuality.UNKNOWN ? "-" : "Unknown";
                String isBoiledText = isBoiled ? "Boiled" : "Not Boiled";
                String isSaltyText = isSalty ? "Salty" : "Not Salty";

                tooltip.add(Component.translatable("item.meo.water_pouch.amount_info", Math.ceil(waterAmount)).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.translatable("item.meo.water_pouch.quality_info", waterQualityText).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.literal(isBoiledText).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.literal(isSaltyText).withStyle(ChatFormatting.GRAY));
            }
            if (spoilTime != null && containerSpoilTime != null && isSpoiled != null){
                boolean inContainer = isInOpenContainer(stack);
                int days = (int) Math.floor((inContainer ? containerSpoilTime : spoilTime) / 20);
                int hours = (int) Math.floor(((inContainer ? containerSpoilTime : spoilTime) % 20) * 1.2f);
                tooltip.add(Component.translatable("item.meo.food.spoil_time",
                        stack.getDisplayName().getString(),
                        days,
                        hours
                ).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.literal(isSpoiled ? "Spoiled" : "Not Spoiled Yet")
                        .withStyle(isSpoiled ? ChatFormatting.DARK_RED : ChatFormatting.GRAY));
            }

            addFoodTooltip(stack, Items.BREAD, tooltip, FoodNutrition.BREAD);
            addFoodTooltip(stack, Items.POTATO, tooltip, FoodNutrition.POTATO);
            addFoodTooltip(stack, Items.BAKED_POTATO, tooltip, FoodNutrition.BAKED_POTATO);
            addFoodTooltip(stack, Items.DRIED_KELP, tooltip, FoodNutrition.DRIED_KELP);
            addFoodTooltip(stack, Items.MELON_SLICE, tooltip, FoodNutrition.MELON_SLICE);
            addFoodTooltip(stack, Items.PUMPKIN_PIE, tooltip, FoodNutrition.PUMPKIN_PIE);
            addFoodTooltip(stack, Items.COOKIE, tooltip, FoodNutrition.COOKIE);

            addFoodTooltip(stack, Items.BEEF, tooltip, FoodNutrition.BEEF);
            addFoodTooltip(stack, Items.COOKED_BEEF, tooltip, FoodNutrition.COOKED_BEEF);
            addFoodTooltip(stack, Items.CHICKEN, tooltip, FoodNutrition.CHICKEN);
            addFoodTooltip(stack, Items.COOKED_CHICKEN, tooltip, FoodNutrition.COOKED_CHICKEN);
            addFoodTooltip(stack, Items.RABBIT, tooltip, FoodNutrition.RABBIT);
            addFoodTooltip(stack, Items.COOKED_RABBIT, tooltip, FoodNutrition.COOKED_RABBIT);
            addFoodTooltip(stack, Items.COD, tooltip, FoodNutrition.COD);
            addFoodTooltip(stack, Items.COOKED_COD, tooltip, FoodNutrition.COOKED_COD);
            addFoodTooltip(stack, Items.SALMON, tooltip, FoodNutrition.SALMON);
            addFoodTooltip(stack, Items.COOKED_SALMON, tooltip, FoodNutrition.COOKED_SALMON);
            addFoodTooltip(stack, Items.TROPICAL_FISH, tooltip, FoodNutrition.TROPICAL_FISH);

            addFoodTooltip(stack, Items.APPLE, tooltip, FoodNutrition.APPLE);
            addFoodTooltip(stack, Items.BEETROOT, tooltip, FoodNutrition.BEETROOT);
            addFoodTooltip(stack, Items.CARROT, tooltip, FoodNutrition.CARROT);
            addFoodTooltip(stack, Items.CHORUS_FRUIT, tooltip, FoodNutrition.CHORUS_FRUIT);
            addFoodTooltip(stack, Items.GLOW_BERRIES, tooltip, FoodNutrition.GLOW_BERRIES);
            addFoodTooltip(stack, Items.SWEET_BERRIES, tooltip, FoodNutrition.SWEET_BERRIES);
            addFoodTooltip(stack, Items.GOLDEN_APPLE, tooltip, FoodNutrition.GOLDEN_APPLE);
            addFoodTooltip(stack, Items.ENCHANTED_GOLDEN_APPLE, tooltip, FoodNutrition.ENCHANTED_GOLDEN_APPLE);
            addFoodTooltip(stack, Items.GOLDEN_CARROT, tooltip, FoodNutrition.GOLDEN_CARROT);
            addFoodTooltip(stack, Items.MUSHROOM_STEW, tooltip, FoodNutrition.MUSHROOM_STEW);
            addFoodTooltip(stack, Items.BEETROOT_SOUP, tooltip, FoodNutrition.BEETROOT_SOUP);

            addFoodTooltip(stack, Items.PORKCHOP, tooltip, FoodNutrition.PORKCHOP);
            addFoodTooltip(stack, Items.COOKED_PORKCHOP, tooltip, FoodNutrition.COOKED_PORKCHOP);
            addFoodTooltip(stack, Items.MUTTON, tooltip, FoodNutrition.MUTTON);
            addFoodTooltip(stack, Items.COOKED_MUTTON, tooltip, FoodNutrition.COOKED_MUTTON);
        });
    }

    private boolean isInOpenContainer(ItemStack stack) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return false;

        for (int i = 0; i < minecraft.player.getInventory().getContainerSize(); i++) {
            if (minecraft.player.getInventory().getItem(i) == stack) return false;
        }

        for (var slot : minecraft.player.containerMenu.slots) {
            if (slot.getItem() == stack) return true;
        }
        return false;
    }

    private void addFoodTooltip(ItemStack stack, Item item, List<Component> tooltip, FoodNutrition foodNutrition){
        boolean shiftDown = GLFW.glfwGetKey(
                Minecraft.getInstance().getWindow().handle(),
                GLFW.GLFW_KEY_LEFT_SHIFT
        ) == GLFW.GLFW_PRESS
                || GLFW.glfwGetKey(
                Minecraft.getInstance().getWindow().handle(),
                GLFW.GLFW_KEY_RIGHT_SHIFT
        ) == GLFW.GLFW_PRESS;

        if (stack.is(item)) {
            if (shiftDown) {
                tooltip.add(Component.translatable("item.meo.food.nutrition.carbohydrates", foodNutrition.getCarbohydrates()).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.translatable("item.meo.food.nutrition.proteins", foodNutrition.getProtein()).withStyle(ChatFormatting.GRAY));
                tooltip.add(Component.translatable("item.meo.food.nutrition.fats", foodNutrition.getFat()).withStyle(ChatFormatting.GRAY));
            } else {
                tooltip.add(Component.translatable("item.meo.info.press_shift").withStyle(ChatFormatting.GRAY));
            }
        }
    }
}
