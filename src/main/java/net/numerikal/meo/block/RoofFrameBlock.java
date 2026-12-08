
package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.numerikal.meo.block.property.RoofAdditionalFrame;
import net.numerikal.meo.block.property.RoofFilling;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.HashMap;
import java.util.Map;

public class RoofFrameBlock extends HorizontalDirectionalBlock {

    public static final EnumProperty<RoofFilling> ROOF_FRAME_FILLING =
            EnumProperty.create("roof_frame_filling", RoofFilling.class);

    public static final EnumProperty<RoofAdditionalFrame> ROOF_ADDITIONAL_FRAME =
            EnumProperty.create("roof_additional_frame", RoofAdditionalFrame.class);


    public RoofFrameBlock(Properties properties) {
        super(properties);

        registerDefaultState(
                defaultBlockState()
                        .setValue(FACING, Direction.NORTH)
                        .setValue(ROOF_FRAME_FILLING, RoofFilling.NONE)
                        .setValue(ROOF_ADDITIONAL_FRAME, RoofAdditionalFrame.NONE)
        );
    }

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult
    ) {
        if (stack.is(MEOBlocks.THATCH.asItem())
                && state.getValue(ROOF_FRAME_FILLING) != RoofFilling.THATCH) {

            level.setBlock(
                    pos,
                    state.setValue(ROOF_FRAME_FILLING, RoofFilling.THATCH),
                    Block.UPDATE_ALL
            );

            stack.consume(1, player);

            return InteractionResult.SUCCESS;
        }

        if (stack.is(MEOItems.WOODEN_STAKE)) {
            Direction right = state.getValue(FACING).getClockWise();
            double sideOffset = (hitResult.getLocation().x - (pos.getX() + 0.5)) * right.getStepX()
                    + (hitResult.getLocation().z - (pos.getZ() + 0.5)) * right.getStepZ();
            RoofAdditionalFrame current = state.getValue(ROOF_ADDITIONAL_FRAME);
            RoofAdditionalFrame updated;

            if (sideOffset >= 0) {
                if (current == RoofAdditionalFrame.RIGHT || current == RoofAdditionalFrame.RIGHT_LEFT) {
                    return InteractionResult.TRY_WITH_EMPTY_HAND;
                }
                updated = current == RoofAdditionalFrame.LEFT
                        ? RoofAdditionalFrame.RIGHT_LEFT
                        : RoofAdditionalFrame.RIGHT;
            } else {
                if (current == RoofAdditionalFrame.LEFT || current == RoofAdditionalFrame.RIGHT_LEFT) {
                    return InteractionResult.TRY_WITH_EMPTY_HAND;
                }
                updated = current == RoofAdditionalFrame.RIGHT
                        ? RoofAdditionalFrame.RIGHT_LEFT
                        : RoofAdditionalFrame.LEFT;
            }

            level.setBlock(pos, state.setValue(ROOF_ADDITIONAL_FRAME, updated), Block.UPDATE_ALL);
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }


    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {
        RoofFilling filling = state.getValue(ROOF_FRAME_FILLING);
        if (filling != RoofFilling.NONE) {
            ItemStack retrievedItem = MEOBlocks.THATCH.asItem().getDefaultInstance();
            state = state.setValue(ROOF_FRAME_FILLING, RoofFilling.NONE);

            level.setBlock(pos, state, Block.UPDATE_ALL);
            giveRetrievedItem(player, retrievedItem);
            playRemoveSound(level, pos);
            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            return InteractionResult.SUCCESS;
        }

        RoofAdditionalFrame additionalFrame = state.getValue(ROOF_ADDITIONAL_FRAME);
        if (additionalFrame == RoofAdditionalFrame.NONE) {
            return InteractionResult.PASS;
        }

        Direction right = state.getValue(FACING).getClockWise();
        double sideOffset = (hitResult.getLocation().x - (pos.getX() + 0.5)) * right.getStepX()
                + (hitResult.getLocation().z - (pos.getZ() + 0.5)) * right.getStepZ();
        boolean clickedRight = sideOffset >= 0;
        RoofAdditionalFrame updated = switch (additionalFrame) {
            case RIGHT -> clickedRight ? RoofAdditionalFrame.NONE : RoofAdditionalFrame.RIGHT;
            case LEFT -> clickedRight ? RoofAdditionalFrame.LEFT : RoofAdditionalFrame.NONE;
            case RIGHT_LEFT -> clickedRight ? RoofAdditionalFrame.LEFT : RoofAdditionalFrame.RIGHT;
            case NONE -> RoofAdditionalFrame.NONE;
        };

        if (updated == additionalFrame) {
            return InteractionResult.PASS;
        }

        level.setBlock(pos, state.setValue(ROOF_ADDITIONAL_FRAME, updated), Block.UPDATE_ALL);
        giveRetrievedItem(player, MEOItems.WOODEN_STAKE.getDefaultInstance());
        playRemoveSound(level, pos);
        level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
        return InteractionResult.SUCCESS;
    }

    private static void giveRetrievedItem(Player player, ItemStack item) {
        if (!player.getInventory().add(item)) {
            player.drop(item, false);
        }
    }

    private static void playRemoveSound(Level level, BlockPos pos) {
        level.playSound(
                null,
                pos,
                SoundEvents.ITEM_FRAME_REMOVE_ITEM,
                SoundSource.BLOCKS,
                1.0F,
                1.0F
        );
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(
                FACING,
                ROOF_FRAME_FILLING,
                ROOF_ADDITIONAL_FRAME
        );
    }


    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection());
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

    private static VoxelShape createBlockSupportShape(Direction direction, RoofAdditionalFrame frame){
        VoxelShape shape = Shapes.empty();
        for (int i = 0; i < 8; i++) {
            if (frame == RoofAdditionalFrame.RIGHT)
                shape = Shapes.or(
                        shape,
                        Block.box(15, i * 2, 0, 16, 2 + i * 2, 16 - i * 2));
            else if (frame == RoofAdditionalFrame.LEFT)
                shape = Shapes.or(
                        shape,
                        Block.box(0, 14 - i * 2, 0, 1, 16 - i * 2, 2 + i * 2));
            else if (frame == RoofAdditionalFrame.RIGHT_LEFT)
                shape = Shapes.or(
                        shape,
                        Block.box(15, i * 2, 0, 16, 2 + i * 2, 16 - i * 2),
                        Block.box(0, 14 - i * 2, 0, 1, 16 - i * 2, 2 + i * 2));
        }
        return rotateShape(direction, shape);
    }

    private static VoxelShape rotateShape(Direction direction, VoxelShape shape) {
        switch (direction){
            case EAST -> shape = Shapes.rotate(shape, Rotation.CLOCKWISE_90.rotation());
            case SOUTH -> shape = Shapes.rotate(shape, Rotation.CLOCKWISE_180.rotation());
            case WEST -> shape = Shapes.rotate(shape, Rotation.COUNTERCLOCKWISE_90.rotation());
        }
        return shape;
    }

    private static VoxelShape createBlockBaseShape(Direction direction, boolean filled){
        VoxelShape shape = Block.box(0, 0, 14, 16, 2, 16);
        for (int i = 0; i < 8; i++) {
            int mod = i * 2;
            if (filled) shape =
                    Shapes.or(
                            shape,
                            Block.box(0, mod, 14 - mod, 16, 2 + mod, 16 - mod));
            else shape =
                    Shapes.or(
                            shape,
                            Block.box(0, 14, 0, 16, 16, 2),
                            Block.box(15, mod, 14 - mod, 16, 2 + mod, 16 - mod),
                            Block.box(0, mod, 14 - mod, 1, 2 + mod, 16 - mod)
                    );
        }
        return rotateShape(direction, shape);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        RoofAdditionalFrame frame = state.getValue(ROOF_ADDITIONAL_FRAME);
        boolean filled = state.getValue(ROOF_FRAME_FILLING) != RoofFilling.NONE;

        VoxelShape SHAPE = switch (facing){
            case EAST -> switch (frame){
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, filled),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, filled),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, filled),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, filled),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.RIGHT_LEFT));
            };
            case SOUTH -> switch (frame) {
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, filled),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, filled),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, filled),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, filled),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.RIGHT_LEFT));
            };
            case WEST -> switch (frame) {
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, filled),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, filled),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, filled),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, filled),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.RIGHT_LEFT));
            };
            default -> switch (frame) {
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, filled),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, filled),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, filled),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, filled),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.RIGHT_LEFT));
            };
        };
        return SHAPE;
    }


    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction facing = state.getValue(FACING);
        RoofAdditionalFrame frame = state.getValue(ROOF_ADDITIONAL_FRAME);

        VoxelShape SHAPE = switch (facing){
            case EAST -> switch (frame){
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, true),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, true),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, true),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.EAST, true),
                        createBlockSupportShape(Direction.EAST, RoofAdditionalFrame.RIGHT_LEFT));
            };
            case SOUTH -> switch (frame) {
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, true),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, true),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, true),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.SOUTH, true),
                        createBlockSupportShape(Direction.SOUTH, RoofAdditionalFrame.RIGHT_LEFT));
            };
            case WEST -> switch (frame) {
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, true),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, true),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, true),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.WEST, true),
                        createBlockSupportShape(Direction.WEST, RoofAdditionalFrame.RIGHT_LEFT));
            };
            default -> switch (frame) {
                case NONE -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, true),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.NONE));
                case RIGHT -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, true),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.RIGHT));
                case LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, true),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.LEFT));
                case RIGHT_LEFT -> Shapes.or(
                        createBlockBaseShape(Direction.NORTH, true),
                        createBlockSupportShape(Direction.NORTH, RoofAdditionalFrame.RIGHT_LEFT));
            };
        };
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        return this.getBlockSupportShape(state, level, pos);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(RoofFrameBlock::new);
    }
}
