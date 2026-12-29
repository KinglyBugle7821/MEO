package net.numerikal.meo.block;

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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.property.PotteryTypes;

public class ClayTableBlock extends Block {
    public static final EnumProperty<PotteryTypes> POTTERY_TYPE = EnumProperty.create("pottery_type", PotteryTypes.class);
    public static final VoxelShape SHAPE = Shapes.or(
            Block.box(2, 0, 2, 4, 14, 4),
            Block.box(2, 0, 12, 4, 14, 14),
            Block.box(12, 0, 2, 14, 14, 4),
            Block.box(12, 0, 12, 14, 14, 14),
            Block.box(0, 14, 0, 16, 16, 16),
            Block.box(2, 7, 4, 4, 8, 12),
            Block.box(12, 7, 4, 14, 8, 12),
            Block.box(4, 7, 2, 12, 8, 4),
            Block.box(4, 7, 12, 12, 8, 14)
    );
    public ClayTableBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(POTTERY_TYPE, PotteryTypes.BLANK));
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        PotteryTypes potteryType = state.getValue(POTTERY_TYPE);
        if (potteryType == PotteryTypes.BLANK) {
            if (stack.is(Items.CLAY_BALL)) {
                level.setBlock(pos, state.setValue(POTTERY_TYPE, PotteryTypes.CLUMP), Block.UPDATE_ALL);
                stack.consume(1, player);
                return InteractionResult.SUCCESS;
            }
            else return InteractionResult.TRY_WITH_EMPTY_HAND;
        }
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        PotteryTypes potteryType = state.getValue(POTTERY_TYPE);
        if (potteryType == PotteryTypes.CLUMP){
            ItemStack retrievedItem = Items.CLAY_BALL.getDefaultInstance();
            if (!player.getInventory().add(retrievedItem)) {
                player.drop(retrievedItem, false);
            }
            level.setBlock(pos, state.setValue(POTTERY_TYPE, PotteryTypes.BLANK), Block.UPDATE_ALL);
            level.playLocalSound(pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.PLAYERS, 1f, 1f, true);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POTTERY_TYPE);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return SHAPE;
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
