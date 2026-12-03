package net.numerikal.meo.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.registry.block.MEOBlocks;

public class ReedBundleItem extends Item {
    public ReedBundleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        BlockState state = level.getBlockState(clickedPos);
        boolean canBeReplaced = state.canBeReplaced();
        if (state.isAir() || !state.isFaceSturdy(level, clickedPos, Direction.UP)) return InteractionResult.PASS;

        if (canBeReplaced) return placeSheaf(context, clickedPos);
        else return switch (context.getClickedFace()){
            case UP -> placeSheaf(context, clickedPos.above());
            case DOWN -> placeSheaf(context, clickedPos.below());
            case EAST -> placeSheaf(context, clickedPos.east());
            case WEST -> placeSheaf(context, clickedPos.west());
            case NORTH -> placeSheaf(context, clickedPos.north());
            case SOUTH -> placeSheaf(context, clickedPos.south());
        };
    }

    private InteractionResult placeSheaf(UseOnContext context, BlockPos pos){
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        BlockState state = level.getBlockState(pos);
        if (state.isAir() || state.canBeReplaced()){
            level.setBlock(pos, MEOBlocks.GRASS_SHEAF.defaultBlockState(), Block.UPDATE_ALL);
            level.playLocalSound(pos, SoundEvents.GRASS_PLACE, SoundSource.BLOCKS, 1f, 1f, true);
            stack.consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        } else return InteractionResult.PASS;
    }
}
