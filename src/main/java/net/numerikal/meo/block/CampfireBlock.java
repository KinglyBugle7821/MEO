package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.CampfireBlockEntity;
import net.numerikal.meo.block.property.FireSize;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOComponents;
import org.jspecify.annotations.Nullable;

public class CampfireBlock extends BaseEntityBlock {
    public static final EnumProperty<FireSize> FIRE_SIZE = EnumProperty.create("fire_size", FireSize.class);
    public static final BooleanProperty CAN_GRILL = BooleanProperty.create("can_grill");
    public static final BooleanProperty CAN_SMOKE = BooleanProperty.create("can_smoke");
    public static final BooleanProperty BURNT = BooleanProperty.create("burnt");

    public static final VoxelShape SHAPE_0 = Block.box(3, 0, 3, 13, 12, 13);
    public static final VoxelShape SHAPE_1 = Shapes.or(
            Block.box(7, 15, 1, 9, 16, 15),
            Block.box(7, 0, 0, 9, 16, 1),
            Block.box(7, 0, 15, 9, 16, 16),
            Block.box(3, 0, 3, 13, 12, 13)
    );
    public static final VoxelShape SHAPE_2 = Shapes.or(
            Block.box(14, 0, 0, 16, 16, 2),
            Block.box(0, 0, 0, 2, 16, 2),
            Block.box(14, 0, 14, 16, 16, 16),
            Block.box(0, 0, 14, 2, 16, 16),
            Block.box(0, 15, 0, 16, 16, 16),
            Block.box(3, 0, 3, 13, 12, 13)
    );

    public CampfireBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState()
                .setValue(CAN_GRILL, false)
                .setValue(CAN_SMOKE, false)
                .setValue(BURNT, false)
                .setValue(FIRE_SIZE, FireSize.NONE));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CAN_GRILL, BURNT, FIRE_SIZE, CAN_SMOKE);
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP);
    }

    public static int getLightEmission(BlockState currentBlockState) {
        FireSize fireSize = currentBlockState.getValue(FIRE_SIZE);

        return switch (fireSize){
            case NONE -> 0;
            case SMALL -> 7;
            case MEDIUM -> 12;
            case BIG -> 15;
        };
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.CAMPFIRE_BLOCK_ENTITY, CampfireBlockEntity::clientTick);
        return createTickerHelper(type, MEOBlockEntities.CAMPFIRE_BLOCK_ENTITY, CampfireBlockEntity::serverTick);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.isEmpty()) {
            return pickUpItem(level, pos, player);
        }
        if (!(level.getBlockEntity(pos) instanceof CampfireBlockEntity be)) {
            return InteractionResult.PASS;
        }
        if (stack.is(MEOItems.WOODEN_MESH) && !state.getValue(CAN_SMOKE) && state.getValue(CAN_GRILL)){
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(CAN_SMOKE, true).setValue(CAN_GRILL, false), Block.UPDATE_ALL);
                stack.consume(1, player);
                level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 1f);
            }
            return InteractionResult.SUCCESS;
        }
        if (stack.is(Items.STICK) && !state.getValue(CAN_GRILL) && !state.getValue(CAN_SMOKE)){
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(CAN_GRILL, true), Block.UPDATE_ALL);
                stack.consume(1, player);
                level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 1f);
            }
            return InteractionResult.SUCCESS;
        }
        if (canLitFire(stack, state, level, pos, player)){
            if (!level.isClientSide()) {
                be.setFireTime(CampfireBlockEntity.START_FIRE_TIME);
                level.setBlock(pos, state.setValue(FIRE_SIZE, FireSize.SMALL), Block.UPDATE_ALL);
            }
            return InteractionResult.SUCCESS;
        }
        if (canAddFireTime(stack, state, be)){
            if (!level.isClientSide()) {
                level.playSound(null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1f, 1f);
                be.setFireTime(be.getFireTime() + CampfireBlockEntity.ADD_FIRE_TIME);
                stack.consume(1, player);
            }
            return InteractionResult.SUCCESS;
        }
        if (((stack.is(MEOTags.Items.RAW_FOOD) || stack.is(MEOTags.Items.DRIED_FOOD)) || stack.is(MEOItems.WATER_POUCH)) && (state.getValue(CAN_GRILL) || state.getValue(CAN_SMOKE))){
            for (int i = 0; i < be.getContainerSize(); i++) {
                if (be.getItem(i).isEmpty()){
                    if (!level.isClientSide()) {
                        be.setItem(i, stack.copyWithCount(1));
                        stack.consume(1, player);
                        level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1f, 1f);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        return pickUpItem(level, pos, player);
    }

    private InteractionResult pickUpItem(Level level, BlockPos pos, Player player) {
        if (!(level.getBlockEntity(pos) instanceof CampfireBlockEntity campfireBlockEntity)) {
            return InteractionResult.PASS;
        }

        for (int i = campfireBlockEntity.getContainerSize() - 1; i >= 0; i--) {
            ItemStack storedItem = campfireBlockEntity.getItem(i);
            if (!storedItem.isEmpty()) {
                if (!level.isClientSide()) {
                    ItemStack pickedUp = storedItem.copy();
                    if (!player.getInventory().add(pickedUp)) {
                        player.drop(pickedUp, false);
                    }
                    campfireBlockEntity.setItem(i, ItemStack.EMPTY);
                    level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1f, 1f);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    private boolean canLitFire(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player) {
        if ((state.getValue(FIRE_SIZE) == FireSize.NONE) && !state.getValue(BURNT)){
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
    private boolean canAddFireTime(ItemStack stack, BlockState state, CampfireBlockEntity be) {
        return ((state.getValue(FIRE_SIZE) != FireSize.NONE) && stack.is(MEOTags.Items.CAMPFIRE_FUELS) && !state.getValue(BURNT)) &&
                !(be.getFireTime() > CampfireBlockEntity.MAX_FIRE_TIME);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        if (level instanceof ServerLevel serverLevel) {
            if (onState.getValue(FIRE_SIZE) != FireSize.NONE) return;
            DamageSource damageSource = new DamageSource(
                    level.registryAccess()
                            .lookupOrThrow(Registries.DAMAGE_TYPE)
                            .get(DamageTypes.ON_FIRE.identifier()).orElseThrow());
            if (entity.tickCount % 20 == 0) entity.hurtServer(serverLevel, damageSource, 1);
        }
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
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        if (state.getValue(CAN_GRILL)) return SHAPE_1;
        else if (state.getValue(CAN_SMOKE)) return SHAPE_2;
        else return SHAPE_0;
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
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CampfireBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CampfireBlockEntity(pos, state);
    }

    private static final VoxelShape SHAPE_VIRTUAL_POST = Block.column(4.0, 0.0, 16.0);
    public static boolean isSmokeyPos(Level level, BlockPos pos) {
        for (int i = 1; i <= 5; ++i) {
            BlockPos posToCheck = pos.below(i);
            BlockState blockState = level.getBlockState(posToCheck);
            if (blockState.getValue(FIRE_SIZE) != FireSize.NONE) {
                return true;
            }
            boolean smokeBlocked = Shapes.joinIsNotEmpty(SHAPE_VIRTUAL_POST, blockState.getCollisionShape(level, pos, CollisionContext.empty()), BooleanOp.AND);
            if (!smokeBlocked) continue;
            BlockState belowState = level.getBlockState(posToCheck.below());
            return belowState.getValue(FIRE_SIZE) != FireSize.NONE;
        }
        return false;
    }
}
