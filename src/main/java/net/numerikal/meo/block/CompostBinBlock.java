package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.CompostBinBlockEntity;
import net.numerikal.meo.data.MEOBlockStateProperties;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOComponents;
import org.jspecify.annotations.Nullable;

public class CompostBinBlock extends BaseEntityBlock {
    public static final IntegerProperty LEVEL = MEOBlockStateProperties.COMPOST_BIN_LEVEL;
    public static final BooleanProperty READY = MEOBlockStateProperties.READY;
    public CompostBinBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LEVEL, 0).setValue(READY, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LEVEL, READY);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.or(
                Block.box(0, 0, 0, 16, 1, 16),
                Block.box(0.5, 1, 2, 1.5, 15, 14),
                Block.box(2, 1, 0.5, 14, 15, 1.5),
                Block.box(2, 1, 14.5, 14, 15, 15.5),
                Block.box(14.5, 1, 2, 15.5, 15, 14),
                Block.box(0, 1, 0, 2, 16, 2),
                Block.box(0, 1, 14, 2, 16, 16),
                Block.box(14, 1, 14, 16, 16, 16),
                Block.box(14, 1, 0, 16, 16, 2),
                Block.box(1, 1, 1, 15,
                        Math.round((13 * state.getValue(LEVEL)/15f) + 2), 15)
        );
    }
    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (!level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.COMPOST_BIN_BLOCK_ENTITY, CompostBinBlockEntity::tick);
        else return createTickerHelper(type, MEOBlockEntities.COMPOST_BIN_BLOCK_ENTITY, CompostBinBlockEntity::clientTick);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof CompostBinBlockEntity be)) return InteractionResult.PASS;
        int compostLevel = state.getValue(LEVEL);

        if (stack.has(MEOComponents.WATER_AMOUNT)){
            float waterAmount = stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f);
            int hydrationRoom = CompostBinBlockEntity.MAX_HYDRATION - be.hydration;
            float waterTransferred = Math.min(waterAmount, hydrationRoom / 10f);
            if (waterTransferred > 0) {
                be.hydration += Math.round(waterTransferred * 10);
                stack.set(MEOComponents.WATER_AMOUNT, waterAmount - waterTransferred);
                be.setChanged();
                return InteractionResult.SUCCESS;
            }
        }

        if (stack.is(MEOTags.Items.BROWN_MATERIALS) && compostLevel < 7) {
            level.setBlock(pos, state.setValue(LEVEL, compostLevel + 1), Block.UPDATE_ALL);
            stack.consume(1, player);
            if (!level.isClientSide())
                level.playSound(null, pos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS);
            return InteractionResult.SUCCESS;
        } else if (stack.is(MEOTags.Items.GREEN_MATERIALS) && (compostLevel >= 7 && compostLevel < 15)) {
            level.setBlock(pos, state.setValue(LEVEL, compostLevel + 1), Block.UPDATE_ALL);
            stack.consume(1, player);
            if (!level.isClientSide())
                level.playSound(null, pos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(READY)){
            for (int i = 0; i < 3; i++) {
                if (!player.getInventory().add(MEOItems.COMPOST.getDefaultInstance())) {
                    player.drop(MEOItems.COMPOST.getDefaultInstance(), false);
                }
            }
            level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1f, 1f);
            level.setBlock(pos, state.setValue(LEVEL, 0).setValue(READY, false), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getBlockSupportShape(state, level, pos);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getBlockSupportShape(state, level, pos);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CompostBinBlock::new);
    }
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new CompostBinBlockEntity(worldPosition, blockState);
    }
}
