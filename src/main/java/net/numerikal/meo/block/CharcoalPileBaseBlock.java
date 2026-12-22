package net.numerikal.meo.block;

import net.minecraft.core.BlockPos;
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
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class CharcoalPileBaseBlock extends Block {
    public static final IntegerProperty STAGE = MEOBlockStateProperties.CHARCOAL_PILE_BASE_STAGE;
    public CharcoalPileBaseBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(STAGE, 0));
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int stage = state.getValue(STAGE);
        if (stack.is(MEOTags.Items.WOOD_CHIPS) && stack.getCount() >= 2 && stage < 4){
            level.setBlock(pos, state.setValue(STAGE, stage + 1), Block.UPDATE_ALL);
            stack.consume(2, player);
            return InteractionResult.SUCCESS;
        } else if (stack.is(MEOItems.MUD_CLUMP) && stack.getCount() >= 3 && stage >= 4){
            level.setBlock(pos, MEOBlocks.CHARCOAL_PILE.defaultBlockState(), Block.UPDATE_ALL);
            stack.consume(3, player);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }
    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape baseShape = Block.box(-3,0,-3,19,1,19);
        VoxelShape shapeStage1 = Shapes.or(baseShape, Block.box(-3,1,-3,19,3,19));
        VoxelShape shapeStage2 = Shapes.or(shapeStage1, Block.box(-2, 3, -2, 18, 6, 18));
        VoxelShape shapeStage3 = Shapes.or(shapeStage2,
                Block.box(-1,6,-1,17,7,17),
                Block.box(0, 7, 0, 16, 8, 16),
                Block.box(1, 8, 1, 15, 9, 15));
        VoxelShape shapeStage4 = Shapes.or(shapeStage3,
                Block.box(2, 9, 2, 14, 10, 14),
                Block.box(5, 10, 5, 11, 11, 11));
        int stage = state.getValue(MEOBlockStateProperties.CHARCOAL_PILE_BASE_STAGE);
        return switch (stage){
            case 1 -> shapeStage1;
            case 2 -> shapeStage2;
            case 3 -> shapeStage3;
            case 4 -> shapeStage4;
            default -> baseShape;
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
}
