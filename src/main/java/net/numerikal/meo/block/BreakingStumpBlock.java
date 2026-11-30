package net.numerikal.meo.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BreakingStumpBlock extends Block {
    public static final IntegerProperty BREAKING_STAGE = IntegerProperty.create("breaking_stage", 1, 3);

    public BreakingStumpBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(BREAKING_STAGE, 1));
    }
    public static final VoxelShape BREAKING_1_SHAPE = Shapes.or(
            Block.box(0, 0, 0, 16, 8, 16),
            Block.box(2, 8, 2, 14, 12, 14),
            Block.box(5, 12, 5, 11, 14, 11)
    );
    public static final VoxelShape BREAKING_2_SHAPE = Shapes.or(
            Block.box(6, 6, 6, 10, 8, 10),
            Block.box(2, 0, 2, 14, 4, 14),
            Block.box(4, 4, 4, 12, 6, 12)
    );
    public static final VoxelShape BREAKING_3_SHAPE = Shapes.or(
            Block.box(4, 0, 4, 12, 2, 12),
            Block.box(6, 2, 6, 10, 4, 10)
    );

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BREAKING_STAGE);
    }
    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        int breakingStage = state.getValue(BREAKING_STAGE);

        return switch (breakingStage){
            case 2 -> BREAKING_2_SHAPE;
            case 3 -> BREAKING_3_SHAPE;
            default -> BREAKING_1_SHAPE;
        };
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
