package net.numerikal.meo.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class ThatchBedrollBlock extends BedBlock {
    public static final BooleanProperty ROLLED = BooleanProperty.create("rolled");

    public ThatchBedrollBlock(Properties properties) {
        super(DyeColor.WHITE, properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(PART, BedPart.FOOT)).setValue(OCCUPIED, false).setValue(ROLLED, true));
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        return this.useWithoutItem(state, level, pos, player, hitResult);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!state.getValue(ROLLED) && !player.isCrouching()) return super.useWithoutItem(state, level, pos, player, hitResult);
        else if (!state.getValue(ROLLED) && player.isCrouching()) {
            BlockPos otherHalfPos = pos.relative(getDirectionToOtherHalf(state));
            BlockState otherHalfState = level.getBlockState(otherHalfPos);
            if (otherHalfState.is(this) && otherHalfState.getValue(PART) != state.getValue(PART)){
                level.setBlock(otherHalfPos, otherHalfState.setValue(ROLLED, true), Block.UPDATE_ALL);
            }
            level.setBlock(pos, state.setValue(ROLLED, true), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        } else {
            BlockPos otherHalfPos = pos.relative(getDirectionToOtherHalf(state));
            BlockState otherHalfState = level.getBlockState(otherHalfPos);
            if (otherHalfState.is(this) && otherHalfState.getValue(PART) != state.getValue(PART)) {
                level.setBlock(otherHalfPos, otherHalfState.setValue(ROLLED, false), Block.UPDATE_ALL);
            }
            level.setBlock(pos, state.setValue(ROLLED, false), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        }
    }

    private static Direction getDirectionToOtherHalf(BlockState state) {
        Direction facing = state.getValue(FACING);
        return state.getValue(PART) == BedPart.FOOT ? facing : facing.getOpposite();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PART, OCCUPIED, ROLLED);
    }
}
