package net.numerikal.meo.util;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.registry.items.MEOItems;

public class MEOWaterItemHandler {
    public static float waterCapacity(ItemStack stack) {
        return stack.is(MEOItems.WATER_POUCH) ? 100.0f : 0;
    }

    public static InteractionResult playerPickUpWaterFromCauldron(BlockState state, ItemStack waterStack, Level level, BlockPos pos){
        int waterLevel = state.getValue(BlockStateProperties.LEVEL_CAULDRON);
        float waterAmount = waterStack.getOrDefault(MEOComponents.WATER_AMOUNT, 0.0f);
        if (waterLevel <= 0 || waterAmount >= 100.0f) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            float addedWater = Math.min(
                    100.0f - waterAmount,
                    100.0f / 3.0f
            );
            float newWaterAmount = waterAmount + addedWater;
            if (waterLevel == 1){
                level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), Block.UPDATE_ALL);
            } else {
                level.setBlock(pos, state.setValue(
                        BlockStateProperties.LEVEL_CAULDRON, waterLevel - 1), Block.UPDATE_ALL
                );
            }
            waterStack.set(MEOComponents.WATER_AMOUNT, newWaterAmount);
            waterStack.set(MEOComponents.WATER_QUALITY, WaterQuality.SAFE);

            level.playSound(
                    null,
                    pos,
                    SoundEvents.BOTTLE_FILL,
                    SoundSource.BLOCKS,
                    1.0f,
                    1.0f
            );
        }
        return InteractionResult.SUCCESS;
    }
//    public static void playerPickUpWaterFromPottery(
//            BlockState state,
//            ItemStack waterStack,
//            Level level,
//            BlockPos pos,
//            int waterPickUpAmount,
//            int beWaterAmount,
//            boolean beBoiled,
//            int beMaxWaterAmount){
//
//        float stackWaterAmount = waterStack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f);
//        boolean stackWaterBoiled = waterStack.getOrDefault(MEOComponents.IS_BOILED, false);
//        float stackWaterGain = Math.min(100f - stackWaterAmount, beWaterAmount);
//
//        stackWaterAmount -= stackWaterGain;
//
//        hydration = Math.clamp(hydration, 0.0f, 1.0f);
//        waterAmount = Math.clamp(waterAmount, 0.0f, 100.0f);
//
//
//        if (stateHasWater && 100 - stackWaterAmount >= waterPickUpAmount) {
//            //Checks if stackWaterBoiled should be true or false
//            if (stateWaterBoiled && (stackWaterBoiled || stackWaterAmount == 0)) waterStack.set(MEOComponents.IS_BOILED, true);
//            else waterStack.set(MEOComponents.IS_BOILED, false);
//
//            waterStack.set(MEOComponents.WATER_AMOUNT, stackWaterAmount + waterPickUpAmount); // For water in general
//
//            //Empties the state water
//            level.setBlock(pos,
//                    state.setValue(MEOBlockStateProperties.WATER, false)
//                    .setValue(MEOBlockStateProperties.BOILED, false),
//                    Block.UPDATE_ALL);
//
//            //Adds water to the stack
//            waterStack.set(MEOComponents.WATER_AMOUNT, stackWaterAmount + waterPickUpAmount);
//            level.playLocalSound(pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1f, 1f, true);
//        }
//    }
//    public static void playerPourWaterToPottery(BlockState state, ItemStack waterStack, Level level, BlockPos pos, int waterPourAmount){
//        boolean stateHasWater = state.getValue(MEOBlockStateProperties.WATER);
//        boolean stateWaterBoiled = state.getValue(MEOBlockStateProperties.BOILED);
//
//        float stackWaterAmount = waterStack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f);
//        boolean stackWaterBoiled = waterStack.getOrDefault(MEOComponents.IS_BOILED, false);
//        if (!stateHasWater && stackWaterAmount >= waterPourAmount){
//            //Checks if stateWaterBoiled should be true or false
////            if ((stateWaterBoiled || !stateHasWater) && stackWaterBoiled) state = state.setValue(MEOBlockStateProperties.BOILED, true);
////            else state = state.setValue(MEOBlockStateProperties.BOILED, false);
//            //Simplified version of the top:
//            state = state.setValue(MEOBlockStateProperties.BOILED, stackWaterBoiled);
//
//            level.setBlock(pos, state.setValue(MEOBlockStateProperties.WATER, true), Block.UPDATE_ALL); // For water in general
//
//            //Decreases the waterAmount of the stack
//            waterStack.set(MEOComponents.WATER_AMOUNT, stackWaterAmount - waterPourAmount);
//            if (waterStack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f) == 0)
//                waterStack.set(MEOComponents.IS_BOILED, false);
//            level.playLocalSound(pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 1f, 1f, true);
//        }
//    }
//    public static InteractionResult playerPourWaterToJug(BlockState state, ItemStack stack, Level level, BlockPos pos){
//        float stackWaterAmount = stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f);
//        boolean stackWaterBoiled = stack.getOrDefault(MEOComponents.IS_BOILED, false);
//
//        int stateWaterLevel = state.getValue(JugBlock.WATER_LEVEL);
//        // Cancels the action if water level is or more than 2
//        if (stateWaterLevel >= 2)
//            return InteractionResult.PASS;
//
//        if (!level.isClientSide()) {
//            if (stateWaterLevel == 0) {
//                if (stackWaterBoiled) state = state.setValue(MEOBlockStateProperties.BOILED, true);
//                else  state = state.setValue(MEOBlockStateProperties.BOILED, false);
//            } else if (stateWaterLevel == 1 && state.getValue(MEOBlockStateProperties.BOILED)) {
//                if (stackWaterBoiled) state = state.setValue(MEOBlockStateProperties.BOILED, true);
//                else state = state.setValue(MEOBlockStateProperties.BOILED, false);
//            } else if (stateWaterLevel == 1 && !state.getValue(MEOBlockStateProperties.BOILED))
//                state = state.setValue(MEOBlockStateProperties.BOILED, false);
//            level.setBlock(pos, state.setValue(JugBlock.WATER_LEVEL, stateWaterLevel + 1), Block.UPDATE_ALL);
//            stack.set(MEOComponents.WATER_AMOUNT, stackWaterAmount - 100f);
//        }
//        return InteractionResult.SUCCESS;
//    }
//
//    public static InteractionResult playerPickUpWaterFromJug(BlockState state, ItemStack waterStack, Level level, BlockPos pos){
//        int waterLevel = state.getValue(JugBlock.WATER_LEVEL);
//        float waterAmount = waterStack.getOrDefault(MEOComponents.WATER_AMOUNT, 0.0f);
//        if (waterLevel <= 0 || waterAmount >= 100.0f) return InteractionResult.PASS;
//        if (!level.isClientSide()) {
//            float addedWater = Math.min(
//                    100.0f - waterAmount,
//                    100.0f
//            );
//            float newWaterAmount = waterAmount + addedWater;
//            level.setBlock(pos, state.setValue(
//                    JugBlock.WATER_LEVEL, waterLevel - 1), Block.UPDATE_ALL
//            );
//            waterStack.set(MEOComponents.WATER_AMOUNT, newWaterAmount);
//            waterStack.set(MEOComponents.WATER_QUALITY, WaterQuality.SAFE);
//            waterStack.set(MEOComponents.IS_BOILED, state.getValue(MEOBlockStateProperties.BOILED));
//
//            level.playSound(
//                    null,
//                    pos,
//                    SoundEvents.BOTTLE_FILL,
//                    SoundSource.BLOCKS,
//                    1.0f,
//                    1.0f
//            );
//        }
//        return InteractionResult.SUCCESS;
//    }

    public static void playerDrink(ItemStack waterStack, Player player){
        float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1f);
        float waterAmount = waterStack.getOrDefault(MEOComponents.WATER_AMOUNT, 0.0f);
        boolean isSalty = waterStack.getOrDefault(MEOComponents.IS_SALTY, false);
        WaterQuality waterQuality = waterStack.getOrDefault(MEOComponents.WATER_QUALITY, WaterQuality.UNKNOWN);
        float hydrationGain = Math.min(1.0f - hydration, waterAmount / 100.0f);

        if (isSalty)
            hydrationGain *= 0.3f;
        hydration +=
                waterQuality == WaterQuality.SAFE ? hydrationGain :
                        waterQuality == WaterQuality.MURKY ? hydrationGain * 0.85f :
                                waterQuality == WaterQuality.DIRTY ? hydrationGain * 0.7f :
                                        waterQuality == WaterQuality.TOXIC ? hydrationGain * 0.5f : 0.75f;
        waterAmount -= hydrationGain * 100.0f;

        hydration = Math.clamp(hydration, 0.0f, 1.0f);
        waterAmount = Math.clamp(waterAmount, 0.0f, 100.0f);

        player.setAttached(MEOAttachments.HYDRATION, hydration);
        waterStack.set(MEOComponents.WATER_AMOUNT, (float) Math.ceil(waterAmount));

        MEOEffectManager.addWaterQualityDebuff(waterStack, player);

        waterStack.hurtAndBreak(1, player, player.getUsedItemHand());
    }
}
