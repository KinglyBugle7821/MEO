package net.numerikal.meo.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class LogItem extends Item {
    private final Block logBlock;
    public LogItem(Properties properties, Block logBlock) {
        super(properties);
        this.logBlock = logBlock;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        BlockState state = level.getBlockState(clickedPos);
        boolean canBeReplaced = state.canBeReplaced();
        if (state.isAir() || !state.isFaceSturdy(level, clickedPos, Direction.UP)) return InteractionResult.PASS;

        if (canBeReplaced)
            return placeLog(context, clickedPos, Direction.Axis.Y);
        else return switch (context.getClickedFace()){
            case UP -> placeLog(context, clickedPos.above(), Direction.Axis.Y);
            case DOWN -> placeLog(context, clickedPos.below(), Direction.Axis.Y);
            case EAST -> placeLog(context, clickedPos.east(), Direction.Axis.X);
            case WEST -> placeLog(context, clickedPos.west(), Direction.Axis.X);
            case NORTH -> placeLog(context, clickedPos.north(), Direction.Axis.Z);
            case SOUTH -> placeLog(context, clickedPos.south(), Direction.Axis.Z);
        };
    }
    private InteractionResult placeLog(UseOnContext context, BlockPos pos, Direction.Axis axis){
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        BlockState state = level.getBlockState(pos);
        BlockState belowState = level.getBlockState(pos.below());
        BlockState logState = logBlock.defaultBlockState().setValue(BlockStateProperties.AXIS, axis);
        if (belowState.isAir()){
            FallingBlockEntity.fall(level, pos, logState);
            level.playLocalSound(pos, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1f, 1f, true);
            stack.consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        }
        else if (state.isAir() || state.canBeReplaced()){
            level.setBlock(pos, logState, Block.UPDATE_ALL);
            level.playLocalSound(pos, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1f, 1f, true);
            stack.consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        } else return InteractionResult.PASS;
    }
}
