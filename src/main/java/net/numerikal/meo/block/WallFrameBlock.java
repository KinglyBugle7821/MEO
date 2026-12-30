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
import net.numerikal.meo.block.property.RoofFilling;
import net.numerikal.meo.block.property.WallFilling;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class WallFrameBlock extends HorizontalDirectionalBlock {
    public static final EnumProperty<WallFilling> WALL_FRAME_FILLING = EnumProperty.create("wall_filling", WallFilling.class);
    public static final VoxelShape SHAPE = Shapes.or(
            Block.box(0, 0, 15, 1, 16, 16),
            Block.box(1, 0, 15, 15, 1, 16),
            Block.box(1, 15, 15, 15, 16, 16),
            Block.box(15, 0, 15, 16, 16, 16)
    );
    public static final VoxelShape SHAPE_FILLED = Block.box(0, 0, 14, 16, 16, 16);


    public WallFrameBlock(Properties properties) {
        super(properties);
        registerDefaultState(
                defaultBlockState()
                        .setValue(FACING, Direction.NORTH)
                        .setValue(WALL_FRAME_FILLING, WallFilling.NONE));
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
                && state.getValue(WALL_FRAME_FILLING) == WallFilling.NONE) {

            level.setBlock(
                    pos,
                    state.setValue(WALL_FRAME_FILLING, WallFilling.THATCH),
                    Block.UPDATE_ALL
            );

            stack.consume(1, player);

            return InteractionResult.SUCCESS;
        }
        if (stack.is(MEOItems.MUD_CLUMP)
                && state.getValue(WALL_FRAME_FILLING) == WallFilling.THATCH) {
            level.setBlock(
                    pos,
                    state.setValue(WALL_FRAME_FILLING, WallFilling.DAUB),
                    Block.UPDATE_ALL
            );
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
        WallFilling filling = state.getValue(WALL_FRAME_FILLING);
        if (filling == WallFilling.THATCH) {
            ItemStack retrievedItem = MEOBlocks.THATCH.asItem().getDefaultInstance();
            state = state.setValue(WALL_FRAME_FILLING, WallFilling.NONE);

            level.setBlock(pos, state, Block.UPDATE_ALL);
            giveRetrievedItem(player, retrievedItem);
            playRemoveSound(level, pos);
            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            return InteractionResult.SUCCESS;
        }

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
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        Direction direction = state.getValue(FACING);
        VoxelShape shape = SHAPE;
        VoxelShape shapeFilled = SHAPE_FILLED;
        switch (direction){
            case EAST -> {
                shape = Shapes.rotate(shape, Rotation.CLOCKWISE_90.rotation());
                shapeFilled =Shapes.rotate(shapeFilled, Rotation.CLOCKWISE_90.rotation());
            }
            case SOUTH -> {
                shape = Shapes.rotate(shape, Rotation.CLOCKWISE_180.rotation());
                shapeFilled =Shapes.rotate(shapeFilled, Rotation.CLOCKWISE_180.rotation());
            }
            case WEST -> {
                shape = Shapes.rotate(shape, Rotation.COUNTERCLOCKWISE_90.rotation());
                shapeFilled =Shapes.rotate(shapeFilled, Rotation.COUNTERCLOCKWISE_90.rotation());
            }
        }
        return state.getValue(WALL_FRAME_FILLING) != WallFilling.NONE ? shapeFilled : shape;
    }
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);
        VoxelShape shapeFilled = SHAPE_FILLED;

        return switch (direction){
            case EAST -> Shapes.rotate(shapeFilled, Rotation.CLOCKWISE_90.rotation());
            case SOUTH -> Shapes.rotate(shapeFilled, Rotation.CLOCKWISE_180.rotation());
            case WEST -> Shapes.rotate(shapeFilled, Rotation.COUNTERCLOCKWISE_90.rotation());
            default -> SHAPE_FILLED;
        };
    }
    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite());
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
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, WALL_FRAME_FILLING);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(WallFrameBlock::new);
    }
}
