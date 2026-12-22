package net.numerikal.meo.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;

public class WoodenMeshItem extends Item {
    public WoodenMeshItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        BlockState state = level.getBlockState(clickedPos);
        boolean canBeReplaced = state.canBeReplaced();
        if (state.isAir() || !state.isFaceSturdy(level, clickedPos, Direction.UP) || state.is(MEOTags.Blocks.HAS_SOMETHING_TO_DO_WITH_WOODEN_MESH))
            return InteractionResult.PASS;
        BlockPos pos = switch (context.getClickedFace()){
            case DOWN -> clickedPos.below();
            case UP -> clickedPos.above();
            case NORTH -> clickedPos.north();
            case SOUTH -> clickedPos.south();
            case WEST -> clickedPos.west();
            case EAST -> clickedPos.east();
        };
        boolean areSidesCovered =
                level.getBlockState(pos.north()).isCollisionShapeFullBlock(level, pos)
                        && level.getBlockState(pos.east()).isCollisionShapeFullBlock(level, pos)
                        && level.getBlockState(pos.south()).isCollisionShapeFullBlock(level, pos)
                        && level.getBlockState(pos.west()).isCollisionShapeFullBlock(level, pos);
        if (!areSidesCovered)
            return InteractionResult.PASS;
        if (canBeReplaced)
            return placeCharcoalPile(context, clickedPos);
        else
            return placeCharcoalPile(context, pos);
    }
    private InteractionResult placeCharcoalPile(UseOnContext context, BlockPos pos){
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        BlockState state = level.getBlockState(pos);
        if (state.isAir() || state.canBeReplaced()){
            level.setBlock(pos.above(), MEOBlocks.CHARCOAL_PILE_BASE.defaultBlockState(), Block.UPDATE_ALL);
            level.playLocalSound(pos, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1f, 1f, true);
            stack.consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        } else return InteractionResult.PASS;
    }
}
