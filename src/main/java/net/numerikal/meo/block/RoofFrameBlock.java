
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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.property.RoofFilling;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class RoofFrameBlock extends HorizontalDirectionalBlock {

    public static final EnumProperty<RoofFilling> ROOF_FRAME_FILLING =
            EnumProperty.create("roof_frame_filling", RoofFilling.class);

    public static final BooleanProperty LEFT = BooleanProperty.create("left");
    public static final BooleanProperty RIGHT = BooleanProperty.create("right");


    public RoofFrameBlock(Properties properties) {
        super(properties);

        registerDefaultState(
                defaultBlockState()
                        .setValue(FACING, Direction.NORTH)
                        .setValue(ROOF_FRAME_FILLING, RoofFilling.NONE)
                        .setValue(LEFT, false)
                        .setValue(RIGHT, false)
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
                && state.getValue(ROOF_FRAME_FILLING)== RoofFilling.NONE) {

            level.setBlock(
                    pos,
                    state.setValue(ROOF_FRAME_FILLING, RoofFilling.THATCH),
                    Block.UPDATE_ALL
            );

            stack.consume(1, player);

            return InteractionResult.SUCCESS;
        }
        if (stack.is(MEOItems.MUD_CLUMP)
                && state.getValue(ROOF_FRAME_FILLING) == RoofFilling.THATCH) {
            level.setBlock(
                    pos,
                    state.setValue(ROOF_FRAME_FILLING, RoofFilling.DAUB),
                    Block.UPDATE_ALL
            );
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }

        if (stack.is(MEOItems.WOODEN_STAKE)) {
            Direction right = state.getValue(FACING).getClockWise();
            double sideOffset = (hitResult.getLocation().x - (pos.getX() + 0.5)) * right.getStepX()
                    + (hitResult.getLocation().z - (pos.getZ() + 0.5)) * right.getStepZ();

            BlockState updated;
            if (sideOffset >= 0) {
                if (state.getValue(RIGHT)) {
                    return InteractionResult.TRY_WITH_EMPTY_HAND;
                }
                updated = state.setValue(RIGHT, true);
            } else {
                if (state.getValue(LEFT)) {
                    return InteractionResult.TRY_WITH_EMPTY_HAND;
                }
                updated = state.setValue(LEFT, true);
            }

            level.setBlock(pos, updated, Block.UPDATE_ALL);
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
        if (filling == RoofFilling.THATCH) {
            ItemStack retrievedItem = MEOBlocks.THATCH.asItem().getDefaultInstance();
            state = state.setValue(ROOF_FRAME_FILLING, RoofFilling.NONE);

            level.setBlock(pos, state, Block.UPDATE_ALL);
            giveRetrievedItem(player, retrievedItem);
            playRemoveSound(level, pos);
            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            return InteractionResult.SUCCESS;
        }

        boolean hasLeft = state.getValue(LEFT);
        boolean hasRight = state.getValue(RIGHT);
        if (!hasLeft && !hasRight) {
            return InteractionResult.PASS;
        }

        Direction right = state.getValue(FACING).getClockWise();
        double sideOffset = (hitResult.getLocation().x - (pos.getX() + 0.5)) * right.getStepX()
                + (hitResult.getLocation().z - (pos.getZ() + 0.5)) * right.getStepZ();
        boolean clickedRight = sideOffset >= 0;

        BlockState updated;
        if (clickedRight && hasRight) {
            updated = state.setValue(RIGHT, false);
        } else if (!clickedRight && hasLeft) {
            updated = state.setValue(LEFT, false);
        } else {
            return InteractionResult.PASS;
        }

        level.setBlock(pos, updated, Block.UPDATE_ALL);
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
                LEFT,
                RIGHT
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

    private static VoxelShape createBlockSupportShape(Direction direction, boolean left, boolean right) {
        if (!left && !right) {
            return Shapes.empty();
        }
        VoxelShape shape = Shapes.empty();
        for (int i = 0; i < 8; i++) {
            if (right) {
                shape = Shapes.or(
                        shape,
                        Block.box(15, i * 2, 0, 16, 2 + i * 2, 16 - i * 2));
            }
            if (left) {
                shape = Shapes.or(
                        shape,
                        Block.box(0, 14 - i * 2, 0, 1, 16 - i * 2, 2 + i * 2));
            }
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
        boolean left = state.getValue(LEFT);
        boolean right = state.getValue(RIGHT);
        boolean filled = state.getValue(ROOF_FRAME_FILLING) != RoofFilling.NONE;

        return Shapes.or(
                createBlockBaseShape(facing, filled),
                createBlockSupportShape(facing, left, right)
        );
    }


    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction facing = state.getValue(FACING);
        boolean left = state.getValue(LEFT);
        boolean right = state.getValue(RIGHT);

        return Shapes.or(
                createBlockBaseShape(facing, true),
                createBlockSupportShape(facing, left, right)
        );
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
