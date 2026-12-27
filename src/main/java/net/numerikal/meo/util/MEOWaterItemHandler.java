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
