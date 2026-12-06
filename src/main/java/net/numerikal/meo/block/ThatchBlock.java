package net.numerikal.meo.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class ThatchBlock extends LooseBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 1, 8);

    public ThatchBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(STAGE, 1));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        hayStacking(level, pos, state);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        super.neighborChanged(state, level, pos, block, orientation, movedByPiston);
        hayStacking(level, pos, state);
    }

    private void hayStacking(Level level, BlockPos pos, BlockState state){
        BlockState belowState = level.getBlockState(pos.below());
        if (belowState.is(this) && belowState.getValue(STAGE) < 8){
            int belowStage = belowState.getValue(STAGE);
            int stage = state.getValue(STAGE);
            if (belowStage + stage > 8){
                level.setBlock(pos.below(), belowState.setValue(STAGE, 8), Block.UPDATE_ALL);
                level.setBlock(pos, state.setValue(STAGE, (belowStage + stage) - 8), Block.UPDATE_ALL);
            } else {
                level.setBlock(pos.below(), belowState.setValue(STAGE, belowStage + stage), Block.UPDATE_ALL);
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            }
        }
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.is(this.asItem()) && state.getValue(STAGE) != 8){
            stack.consume(1, player);
            level.setBlock(pos, state.cycle(STAGE), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        int height = state.getValue(STAGE) * 2;
        return Block.box(0, 0, 0, 16, height, 16);
    }
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }
    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }
}
