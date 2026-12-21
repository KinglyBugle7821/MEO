package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.JugBlockEntity;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.util.MEOPotteryHandler;
import net.numerikal.meo.util.MEOWaterItemHandler;
import net.numerikal.meo.util.WaterQuality;
import org.jspecify.annotations.Nullable;

public class JugBlock extends BaseEntityBlock {
    protected static final VoxelShape SHAPE = Shapes.or(
            Block.box(3, 0, 3, 13, 12, 13),
            Block.box(7, 2, 0, 9, 10, 1),
            Block.box(7, 9, 1, 9, 10, 3),
            Block.box(7, 2, 1, 9, 3, 3),
            Block.box(5, 8, 13, 11, 12, 16)
    );
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty LID = MEOBlockStateProperties.LID;

    public JugBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
                .setValue(FACING, Direction.NORTH)
                .setValue(LID, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, LID);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (!level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.JUG_BLOCK_ENTITY, JugBlockEntity::tick);
        else return createTickerHelper(type, MEOBlockEntities.JUG_BLOCK_ENTITY, JugBlockEntity::clientTick);
    }
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof JugBlockEntity be))
            return InteractionResult.PASS;

        if (MEOPotteryHandler.canPlaceLid(stack, state))
            return MEOPotteryHandler.placeLid(stack, state, level, pos, player);

        if (state.getValue(LID))
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        int saltRequired = Math.round(be.waterAmount / 50f);
        if (stack.is(MEOTags.Items.SALTS) && stack.count() >= saltRequired) {
            be.salty = true;
            stack.consume(saltRequired, player);
            be.setChanged();
        }
        if (stack.has(MEOComponents.WATER_AMOUNT) && !state.getValue(LID)) {
            float stackWaterAmount = stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f);
            boolean stackWaterBoiled = stack.getOrDefault(MEOComponents.IS_BOILED, false);
            boolean stackWaterSalty= stack.getOrDefault(MEOComponents.IS_SALTY, false);
            WaterQuality stackWaterQuality = stack.getOrDefault(MEOComponents.WATER_QUALITY, WaterQuality.UNKNOWN);

            //Water taking logic
            if (stackWaterAmount < MEOWaterItemHandler.waterCapacity(stack) && be.waterAmount > 0){
                int takenWaterAmount = (int) Math.min(be.waterAmount, MEOWaterItemHandler.waterCapacity(stack) - stackWaterAmount);

                be.waterAmount -= takenWaterAmount;
                be.setChanged();
                stack.set(MEOComponents.WATER_AMOUNT, stackWaterAmount + takenWaterAmount);
                stack.set(MEOComponents.IS_BOILED, be.boiled);
                stack.set(MEOComponents.IS_SALTY, be.salty);
                stack.set(MEOComponents.WATER_QUALITY, be.waterQuality);
                if (!level.isClientSide())
                    level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.PLAYERS);

                return InteractionResult.SUCCESS;
            }
            //Water pouring logic
            if (be.waterAmount < JugBlockEntity.MAX_WATER_AMOUNT) {
                int stateNewWaterAmount = (int) Math.min(be.waterAmount + stackWaterAmount, JugBlockEntity.MAX_WATER_AMOUNT);
                int addedWaterAmount = -(be.waterAmount) + stateNewWaterAmount;

                be.boiled = (be.boiled || be.waterAmount == 0)
                        && stackWaterBoiled;
                be.salty = (be.salty || be.waterAmount == 0)
                        && stackWaterSalty;
                be.waterAmount += addedWaterAmount;
                be.setChanged();

                if (be.waterQuality == WaterQuality.TOXIC || stackWaterQuality == WaterQuality.TOXIC)
                    be.waterQuality = WaterQuality.TOXIC;
                else if (be.waterQuality == WaterQuality.DIRTY || stackWaterQuality == WaterQuality.DIRTY)
                    be.waterQuality = WaterQuality.DIRTY;
                else if (be.waterQuality == WaterQuality.MURKY || stackWaterQuality == WaterQuality.MURKY)
                    be.waterQuality = WaterQuality.MURKY;
                else if (be.waterQuality == WaterQuality.SAFE || stackWaterQuality == WaterQuality.SAFE)
                    be.waterQuality = WaterQuality.SAFE;
                else if (be.waterQuality == WaterQuality.UNKNOWN || stackWaterQuality == WaterQuality.UNKNOWN)
                    be.waterQuality = WaterQuality.UNKNOWN;
                stack.set(MEOComponents.WATER_AMOUNT, stackWaterAmount - addedWaterAmount);
                if (!level.isClientSide())
                    level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.PLAYERS);

                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (MEOPotteryHandler.canTakeLid(state))
            return MEOPotteryHandler.takeLid(state, level, pos, player);
        else return InteractionResult.PASS;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(JugBlock::new);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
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
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP) || (state.is(MEOBlocks.CAMPFIRE) && state.getValue(CampfireBlock.CAN_GRILL));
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
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new JugBlockEntity(worldPosition, blockState);
    }
}
