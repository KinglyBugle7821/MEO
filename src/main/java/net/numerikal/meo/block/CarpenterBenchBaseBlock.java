package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.data.MEOBlockStateProperties;
import net.numerikal.meo.block.property.Parts;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;
import org.jspecify.annotations.NonNull;

public class CarpenterBenchBaseBlock extends HorizontalDirectionalBlock {
    public static final EnumProperty<Parts> PARTS = MEOBlockStateProperties.PARTS;
    public static final IntegerProperty STAGES = IntegerProperty.create("stages", 0, 2);
    public CarpenterBenchBaseBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(PARTS, Parts.LEFT).setValue(STAGES, 0));
    }
    private static @NonNull BlockPos getPartnerPos(BlockPos pos, Parts part, Direction facing) {
        BlockPos partnerPos;
        if (part == Parts.RIGHT) switch (facing) {
            case EAST -> partnerPos = pos.south();
            case SOUTH -> partnerPos = pos.west();
            case WEST -> partnerPos = pos.north();
            default -> partnerPos = pos.east();
        } else switch (facing) {
            case EAST -> partnerPos = pos.north();
            case SOUTH -> partnerPos = pos.east();
            case WEST -> partnerPos = pos.south();
            default -> partnerPos = pos.west();
        }
        return partnerPos;
    }
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        Direction facing = state.getValue(FACING);
        Parts part = state.getValue(PARTS);
        BlockPos partnerPos = getPartnerPos(pos, part, facing);
        BlockState partnerState = level.getBlockState(partnerPos);
        int stage = state.getValue(STAGES);
        int partnerStage = partnerState.getValue(STAGES);

        if (!partnerState.is(this))
            return InteractionResult.PASS;
        if ((stage == 0 && partnerStage == 0) && (stack.is(MEOItems.WOODEN_STAKE) && stack.getCount() >= 4)) {
            level.setBlock(pos, state.setValue(STAGES, 1), Block.UPDATE_ALL);
            level.setBlock(partnerPos, partnerState.setValue(STAGES, 1), Block.UPDATE_ALL);
            stack.consume(4, player);
            return InteractionResult.SUCCESS;
        } else if ((stage == 1 && partnerStage == 1) && (stack.is(MEOTags.Items.PLANKS) && stack.getCount() >= 2)) {
            level.setBlock(pos, state.setValue(STAGES, 2), Block.UPDATE_ALL);
            level.setBlock(partnerPos, partnerState.setValue(STAGES, 2), Block.UPDATE_ALL);
            stack.consume(2, player);
            return InteractionResult.SUCCESS;
        } else if ((stage == 2 && partnerStage == 2) && (stack.is(MEOTags.Items.PLANKS) && stack.getCount() >= 1)) {
            if (part == Parts.RIGHT) {
                level.setBlock(pos, MEOBlocks.CARPENTER_BENCH.defaultBlockState().setValue(PARTS, Parts.RIGHT).setValue(FACING, facing), Block.UPDATE_ALL);
                level.setBlock(partnerPos, MEOBlocks.CARPENTER_BENCH.defaultBlockState().setValue(PARTS, Parts.LEFT).setValue(FACING, facing), Block.UPDATE_ALL);
            } else {
                level.setBlock(pos, MEOBlocks.CARPENTER_BENCH.defaultBlockState().setValue(PARTS, Parts.LEFT).setValue(FACING, facing), Block.UPDATE_ALL);
                level.setBlock(partnerPos, MEOBlocks.CARPENTER_BENCH.defaultBlockState().setValue(PARTS, Parts.RIGHT).setValue(FACING, facing), Block.UPDATE_ALL);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (oldState.is(this))
            return;

        Direction facing = state.getValue(FACING);
        BlockPos partnerPos = switch (facing){
            case EAST -> pos.north();
            case SOUTH -> pos.east();
            case WEST -> pos.south();
            default -> pos.west();
        };
        if (state.getValue(PARTS) == Parts.LEFT)
            level.setBlock(partnerPos, this.defaultBlockState()
                            .setValue(FACING, facing)
                            .setValue(PARTS, Parts.RIGHT), Block.UPDATE_ALL);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape shapeBase0 = Block.box(0,0,0,16,2,16);
        VoxelShape shapeBaseL1 = Shapes.or(
                Block.box(12, 0, 2, 14, 14, 4),
                Block.box(12, 0, 12, 14, 14, 14),
                Block.box(0, 14, 0, 16, 16, 16)
        );
        VoxelShape shapeBaseL2 = Shapes.or(
                Block.box(12, 0, 2, 14, 14, 4),
                Block.box(12, 0, 12, 14, 11, 14),
                Block.box(0, 14, 0, 16, 16, 16),
                Block.box(0, 11, 4, 16, 14, 16)
        );

        VoxelShape shapeBaseR1 = Shapes.or(
                Block.box(2, 0, 2, 4, 14, 4),
                Block.box(2, 0, 12, 4, 14, 14),
                Block.box(0, 14, 0, 16, 16, 16)
        );
        VoxelShape shapeBaseR2 = Shapes.or(
                Block.box(2, 0, 2, 4, 14, 4),
                Block.box(2, 0, 12, 4, 11, 14),
                Block.box(0, 14, 0, 16, 16, 16),
                Block.box(0, 11, 4, 16, 14, 16)
        );
        int stage = state.getValue(STAGES);
        Direction facing = state.getValue(FACING);
        Parts part = state.getValue(PARTS);
        if (stage == 0)
            return shapeBase0;
        if (part == Parts.RIGHT) {
            if (stage == 1) return switch (facing) {
                case EAST -> Shapes.rotate(shapeBaseR1, Rotation.CLOCKWISE_90.rotation());
                case SOUTH -> Shapes.rotate(shapeBaseR1, Rotation.CLOCKWISE_180.rotation());
                case WEST -> Shapes.rotate(shapeBaseR1, Rotation.COUNTERCLOCKWISE_90.rotation());
                default -> shapeBaseR1;
            }; else if (stage == 2) return switch (facing) {
                case EAST -> Shapes.rotate(shapeBaseR2, Rotation.CLOCKWISE_90.rotation());
                case SOUTH -> Shapes.rotate(shapeBaseR2, Rotation.CLOCKWISE_180.rotation());
                case WEST -> Shapes.rotate(shapeBaseR2, Rotation.COUNTERCLOCKWISE_90.rotation());
                default -> shapeBaseR2;
            };
        } else {
            if (stage == 1) return switch (facing) {
                case EAST -> Shapes.rotate(shapeBaseL1, Rotation.CLOCKWISE_90.rotation());
                case SOUTH -> Shapes.rotate(shapeBaseL1, Rotation.CLOCKWISE_180.rotation());
                case WEST -> Shapes.rotate(shapeBaseL1, Rotation.COUNTERCLOCKWISE_90.rotation());
                default -> shapeBaseL1;
            }; else if (stage == 2) return switch (facing) {
                case EAST -> Shapes.rotate(shapeBaseL2, Rotation.CLOCKWISE_90.rotation());
                case SOUTH -> Shapes.rotate(shapeBaseL2, Rotation.CLOCKWISE_180.rotation());
                case WEST -> Shapes.rotate(shapeBaseL2, Rotation.COUNTERCLOCKWISE_90.rotation());
                default -> shapeBaseL2;
            };
        }
        return shapeBase0;
    }

    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        Parts part = state.getValue(PARTS);
        Direction facing = state.getValue(FACING);
        BlockPos partnerPos = getPartnerPos(pos, part, facing);
        BlockState partnerState = level.getBlockState(partnerPos);
        if (partnerState.is(this))
            level.setBlock(partnerPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        super.destroy(level, pos, state);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return (BlockState)this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }
    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return (BlockState)state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getBlockSupportShape(state, level, pos);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getBlockSupportShape(state, level, pos);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PARTS, STAGES, FACING);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(CarpenterBenchBaseBlock::new);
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
        if (level instanceof LevelAccessor levelAccessor && !state.canSurvive(level, pos))
            this.destroy(levelAccessor, pos, state);
        return !state.canSurvive(level, pos)
                ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos below = pos.below();
        BlockPos partnerPos = getPartnerPos(pos, state.getValue(PARTS), state.getValue(FACING));
        return this.mayPlaceOn(level.getBlockState(below), level, below) && (level.getBlockState(partnerPos).is(BlockTags.AIR) || level.getBlockState(partnerPos).is(this));
    }
}
