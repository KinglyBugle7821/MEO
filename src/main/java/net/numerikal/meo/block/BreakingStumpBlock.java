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
            Block.box(3, 10, 3, 13, 14, 13),
            Block.box(1, 0, 1, 15, 10, 15)
    );
    public static final VoxelShape BREAKING_2_SHAPE = Shapes.or(
            Block.box(1, 0, 1, 15, 4, 15),
            Block.box(3, 4, 3, 13, 14, 13)
    );
    public static final VoxelShape BREAKING_3_SHAPE = Shapes.or(
            Block.box(3, 4, 3, 13, 8, 13),
            Block.box(1, 0, 1, 15, 4, 15)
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
