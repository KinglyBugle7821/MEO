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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.WoodenBucketBlockEntity;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.util.WaterQuality;
import net.numerikal.meo.util.MEOWaterItemHandler;
import org.jspecify.annotations.Nullable;

public class WoodenBucketBlock extends BaseEntityBlock {
    public WoodenBucketBlock(Properties properties) {
        super(properties);
    }
    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (!level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.WOODEN_BUCKET_BLOCK_ENTITY, WoodenBucketBlockEntity::tick);
        else return createTickerHelper(type, MEOBlockEntities.WOODEN_BUCKET_BLOCK_ENTITY, WoodenBucketBlockEntity::clientTick);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof WoodenBucketBlockEntity be))
            return InteractionResult.PASS;
        if (stack.has(MEOComponents.WATER_AMOUNT)) {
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
            if (be.waterAmount < WoodenBucketBlockEntity.MAX_WATER_AMOUNT) {
                int stateNewWaterAmount = (int) Math.min(be.waterAmount + stackWaterAmount, WoodenBucketBlockEntity.MAX_WATER_AMOUNT);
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
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(WoodenBucketBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new WoodenBucketBlockEntity(worldPosition, blockState);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.or(
                Block.box(3, 0, 3, 13, 1, 13),
                Block.box(3, 1, 2, 13, 13, 3),
                Block.box(3, 1, 13, 13, 13, 14),
                Block.box(2, 1, 3, 3, 13, 13),
                Block.box(13, 1, 3, 14, 13, 13)
        );
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }
}
