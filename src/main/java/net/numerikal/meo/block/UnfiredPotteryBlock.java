package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.util.MEOMiniHelper;

public class UnfiredPotteryBlock extends HorizontalDirectionalBlock {
    private int dryingTime = 3;
    private static final VoxelShape DEFAULT_SHAPE = Shapes.or(
            Block.box(2, 0, 2, 14, 1, 14),
            Block.box(2, 1, 3, 3, 11, 14),
            Block.box(13, 1, 2, 14, 11, 13),
            Block.box(2, 1, 2, 13, 11, 3),
            Block.box(3, 1, 13, 14, 11, 14)
    );
    public final Block driedBlock;
    public UnfiredPotteryBlock(Properties properties, Block driedBlock) {
        super(properties);
        this.driedBlock = driedBlock;
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (MEOMiniHelper.isWeatherClear(level, pos)){
            dryingTime--;
            if (dryingTime <= 0) {
                level.setBlock(pos, driedBlock.defaultBlockState().setValue(FACING, state.getValue(FACING)), Block.UPDATE_ALL);
                dryingTime = 3;
            }
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(properties -> new UnfiredPotteryBlock(properties, driedBlock));
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        ItemEntity clayItemEntity =
                new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), Items.CLAY_BALL.getDefaultInstance());
        level.addFreshEntity(clayItemEntity);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        if (state.is(MEOBlocks.UNFIRED_CLAY_COOKING_POT)) return turkishKebab(state, CookingPotBlock.SHAPE);
        else if (state.is(MEOBlocks.UNFIRED_CLAY_JUG)) return turkishKebab(state, JugBlock.SHAPE);
        else if (state.is(MEOBlocks.UNFIRED_CLAY_BOWL)) return turkishKebab(state, BowlBlock.SHAPE);
        else if (state.is(MEOBlocks.UNFIRED_CLAY_STORAGE_JAR)) return turkishKebab(state, StorageJarBlock.SHAPE);
        else if (state.is(MEOBlocks.UNFIRED_CLAY_POTTERY_LID)) return turkishKebab(state, PotteryLidBlock.SHAPE);
        else return DEFAULT_SHAPE;
    }
    public VoxelShape turkishKebab(BlockState state, VoxelShape SHAPE){
        Direction direction = state.getValue(FACING);

        return switch (direction){
            case EAST -> Shapes.rotate(SHAPE, Rotation.COUNTERCLOCKWISE_90.rotation());
            case NORTH -> Shapes.rotate(SHAPE, Rotation.CLOCKWISE_180.rotation());
            case WEST -> Shapes.rotate(SHAPE, Rotation.CLOCKWISE_90.rotation());
            default -> SHAPE;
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
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection());
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP);
    }
    @Override
    protected BlockState updateShape(
            final BlockState state,
            final LevelReader level,
            final ScheduledTickAccess ticks,
            final BlockPos pos,
            final Direction directionToNeighbour,
            final BlockPos neighbourPos,
            final BlockState neighbourState,
            final RandomSource random
    ) {
        return !state.canSurvive(level, pos)
                ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos below = pos.below();
        return this.mayPlaceOn(level.getBlockState(below), level, below);
    }
    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(
                FACING,
                rotation.rotate(state.getValue(FACING))
        );
    }
    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(
                mirror.getRotation(state.getValue(FACING))
        );
    }
}
