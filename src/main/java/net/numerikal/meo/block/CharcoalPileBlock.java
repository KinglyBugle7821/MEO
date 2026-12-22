package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.CharcoalPileBlockEntity;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOComponents;
import org.jspecify.annotations.Nullable;

public class CharcoalPileBlock extends BaseEntityBlock {
    public static final BooleanProperty READY = MEOBlockStateProperties.READY;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public CharcoalPileBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(READY, false).setValue(LIT, false));
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (canLitFire(stack, state, level, pos, player)){
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(LIT, true), Block.UPDATE_ALL);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
    private boolean canLitFire(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player) {
        if (!state.getValue(LIT) && !state.getValue(READY)){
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
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.CHARCOAL_PILE_BLOCK_ENTITY, CharcoalPileBlockEntity::clientTick);
        return createTickerHelper(type, MEOBlockEntities.CHARCOAL_PILE_BLOCK_ENTITY, CharcoalPileBlockEntity::serverTick);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(READY, LIT);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CharcoalPileBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new CharcoalPileBlockEntity(worldPosition, blockState);
    }
    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.or(
                Block.box(-3,0,-3,19,1,19),
                Block.box(-3,1,-3,19,3,19),
                Block.box(-2, 3, -2, 18, 6, 18),
                Block.box(-1,6,-1,17,7,17),
                Block.box(0, 7, 0, 16, 8, 16),
                Block.box(1, 8, 1, 15, 9, 15),
                Block.box(2, 9, 2, 14, 10, 14),
                Block.box(5, 10, 5, 11, 11, 11));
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
