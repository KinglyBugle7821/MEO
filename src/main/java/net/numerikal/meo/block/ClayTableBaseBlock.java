package net.numerikal.meo.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class ClayTableBaseBlock extends Block {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 4);
    public static final VoxelShape SHAPE_0 = Block.box(0,0,0, 16,2,16);
    public static final VoxelShape SHAPE_1 = Shapes.or(
            Block.box(6, 0, 6, 10, 14, 10),
            Block.box(0, 14, 0, 16, 16, 16)
    );
    public ClayTableBaseBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(STAGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int stage = state.getValue(STAGE);
        if (stack.is(MEOItems.WOODEN_STAKE) && stage < 4) {
            level.setBlock(pos, state.cycle(STAGE), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        } else if (stack.is(MEOItems.WOODEN_STAKE) && stage == 4){
            level.setBlock(pos, MEOBlocks.CLAY_TABLE.defaultBlockState(), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getValue(STAGE) == 0 ? SHAPE_0 : SHAPE_1;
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
