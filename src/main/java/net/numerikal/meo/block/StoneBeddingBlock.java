package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.StoneBeddingBlockEntity;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOComponents;
import org.jspecify.annotations.Nullable;

public class StoneBeddingBlock extends BaseEntityBlock {
    public static final IntegerProperty FUEL_LEVEL = IntegerProperty.create("fuel_level", 0, 7);
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty BURNT = BooleanProperty.create("burnt");
    public StoneBeddingBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState()
                .setValue(FUEL_LEVEL, 0)
                .setValue(LIT, false)
                .setValue(BURNT, false));
    }
    private boolean canLitFire(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player) {
        if (!state.getValue(LIT) && state.getValue(FUEL_LEVEL) == 7 && !state.getValue(BURNT)){
            if (stack.is(Items.FLINT_AND_STEEL)){
                if (!level.isClientSide()) {
                    level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 1f, 1f);
                    stack.hurtAndBreak(1, player, player.getUsedItemHand());
                }
                return true;
            } else if (stack.is(Items.FIRE_CHARGE) || (stack.is(MEOItems.TINDER_BUNDLE) && stack.getOrDefault(MEOComponents.LIT, false))){
                if (!level.isClientSide()) {
                    level.playSound(null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1f, 1f);
                    stack.consume(1, player);
                }
                return true;
            } else return false;
        } else return false;
    }
    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(StoneBeddingBlock::new);
    }
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int fuelLevel = state.getValue(FUEL_LEVEL);

        if (!(level.getBlockEntity(pos) instanceof StoneBeddingBlockEntity be)) {
            return InteractionResult.PASS;
        }
        if (canLitFire(stack, state, level, pos, player)) {
            if (!level.isClientSide())
                level.setBlock(pos, state.setValue(LIT, true), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        }
        if (isFuel(stack) && fuelLevel < 7 && !be.getItem(0).isEmpty()) {
            level.setBlock(pos, state.setValue(FUEL_LEVEL, fuelLevel + 1), Block.UPDATE_ALL);
            stack.consume(1, player);
            return InteractionResult.CONSUME;
        }
        if (stack.isEmpty()) {
            return pickUpItem(level, pos, player);
        }
        if (!be.getItem(0).isEmpty()) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide() && stack.is(MEOTags.Items.DRIED_POTTERY)) {
            be.setItem(0, stack.copyWithCount(1));
            stack.consume(1, player);
            level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 1f);
        }
        return InteractionResult.SUCCESS;
    }
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        return pickUpItem(level, pos, player);
    }
    private InteractionResult pickUpItem(Level level, BlockPos pos, Player player) {
        if (!(level.getBlockEntity(pos) instanceof StoneBeddingBlockEntity be)) {
            return InteractionResult.PASS;
        }
        ItemStack storedItem = be.getItem(0);
        if (storedItem.isEmpty()) {
            return InteractionResult.PASS;
        }
        if (isHoldingFuel(player)) {
            return InteractionResult.CONSUME;
        }
        if (!level.isClientSide()) {
            ItemStack pickedUp = storedItem.copy();
            if (!player.getInventory().add(pickedUp)) {
                player.drop(pickedUp, false);
            }
            be.setItem(0, ItemStack.EMPTY);
            level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1f, 1f);
        }
        return InteractionResult.SUCCESS;
    }
    private static boolean isFuel(ItemStack stack) {
        return stack.is(MEOTags.Items.WOOD_CHIPS) || stack.is(MEOTags.Items.LOG_BARKS) || stack.is(ItemTags.LOGS_THAT_BURN);
    }
    private static boolean isHoldingFuel(Player player) {
        return isFuel(player.getMainHandItem()) || isFuel(player.getOffhandItem());
    }
    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.STONE_BEDDING_BLOCK_ENTITY, StoneBeddingBlockEntity::clientTick);
        return createTickerHelper(type, MEOBlockEntities.STONE_BEDDING_BLOCK_ENTITY, StoneBeddingBlockEntity::serverTick);
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return !state.is(BlockTags.AIR);
    }
    @Override
    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        boolean areSidesCovered =
                level.getBlockState(pos.north()).isCollisionShapeFullBlock(level, pos)
                && level.getBlockState(pos.east()).isCollisionShapeFullBlock(level, pos)
                && level.getBlockState(pos.south()).isCollisionShapeFullBlock(level, pos)
                && level.getBlockState(pos.west()).isCollisionShapeFullBlock(level, pos);
        BlockPos below = pos.below();
        return this.mayPlaceOn(level.getBlockState(below), level, below) && areSidesCovered;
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
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FUEL_LEVEL, LIT, BURNT);
    }
    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        int mod = state.getValue(FUEL_LEVEL) * 2;
        return Block.box(0,0,0, 16, 2 + mod, 16);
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
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new StoneBeddingBlockEntity(worldPosition, blockState);
    }
}
