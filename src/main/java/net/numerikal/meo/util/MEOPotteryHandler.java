package net.numerikal.meo.util;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlocks;

public class MEOPotteryHandler {
    public static boolean canPlaceLid(ItemStack stack, BlockState state){
        return stack.is(MEOBlocks.CLAY_POTTERY_LID.asItem()) && !state.getValue(MEOBlockStateProperties.LID);
    }
    public static boolean canTakeLid(BlockState state){
        return state.getValue(MEOBlockStateProperties.LID);
    }
    public static InteractionResult placeLid(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player){
        level.setBlock(pos, state.setValue(MEOBlockStateProperties.LID, true), Block.UPDATE_ALL);
        stack.consume(1, player);
        level.playLocalSound(pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 1f, true);
        return InteractionResult.SUCCESS;
    }
    public static InteractionResult takeLid(BlockState state, Level level, BlockPos pos, Player player){
        level.setBlock(pos, state.setValue(MEOBlockStateProperties.LID, false), Block.UPDATE_ALL);
        if (!player.getInventory().add(MEOBlocks.CLAY_POTTERY_LID.asItem().getDefaultInstance()))
            player.drop(MEOBlocks.CLAY_POTTERY_LID.asItem().getDefaultInstance(), false);
        level.playLocalSound(pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 1f, true);
        return InteractionResult.SUCCESS;
    }
}
