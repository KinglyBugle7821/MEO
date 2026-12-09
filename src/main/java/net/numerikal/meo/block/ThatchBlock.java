package net.numerikal.meo.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOMiniHelper;
import org.jspecify.annotations.Nullable;

public class ThatchBlock extends LooseBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 1, 8);

    public ThatchBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(STAGE, 1));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
        if (entity instanceof FallingBlockEntity fallingBlockEntity && fallingBlockEntity.getBlockState().is(this)){
            int stage = state.getValue(STAGE);
            if (stage < 8) level.setBlock(pos, state.setValue(STAGE, stage + 1), Block.UPDATE_ALL);
            else level.setBlock(pos.above(), state, Block.UPDATE_ALL);

            fallingBlockEntity.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int protectionDistance = 5;
        Vec3 posVec3 = Vec3.atCenterOf(pos);
        boolean northCovered = MEOMiniHelper.isBlocked(level, posVec3,
                new Vec3(0, 0, -1), protectionDistance);
        boolean southCovered = MEOMiniHelper.isBlocked(level, posVec3,
                new Vec3(0, 0, 1), protectionDistance);
        boolean eastCovered = MEOMiniHelper.isBlocked(level, posVec3,
                new Vec3(1, 0, 0), protectionDistance);
        boolean westCovered = MEOMiniHelper.isBlocked(level, posVec3,
                new Vec3(-1, 0, 0), protectionDistance);
        boolean upCovered = MEOMiniHelper.isBlocked(level, posVec3,
                new Vec3(0, 1, 0), 1);
        super.randomTick(state, level, pos, random);
        int windDir = level.getAttachedOrElse(MEOAttachments.WIND_DIRECTION, 0);
        if (northCovered && (windDir >= 315 || windDir < 45)) return;
        if (westCovered && windDir >= 45 && windDir < 135) return;
        if (southCovered && windDir >= 135 && windDir < 225) return;
        if (eastCovered && windDir >= 225 && windDir < 315) return;
        if (upCovered) return;
        float windStrength = level.getAttachedOrElse(MEOAttachments.WIND_STRENGTH, 0f);
        double degradationChance = windStrength <= 0.4
                ? 0.25 * windStrength
                : 0.1 + 0.21033 * Math.log(
                1.0 + 15.494 * (windStrength - 0.4)
        );
        if (random.nextFloat() <= degradationChance){
            int stage = state.getValue(STAGE);
            if (stage > 1) level.setBlock(pos, state.setValue(STAGE, stage - 1), Block.UPDATE_ALL);
            else level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        }
    }
    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        hayStacking(level, pos, state);
    }

    private void hayStacking(Level level, BlockPos pos, BlockState state){
        BlockState belowState = level.getBlockState(pos.below());
        if (belowState.is(this) && belowState.getValue(STAGE) < 8){
            int belowStage = belowState.getValue(STAGE);
            int stage = state.getValue(STAGE);
            if (belowStage + stage > 8){
                level.setBlock(pos.below(), belowState.setValue(STAGE, 8), Block.UPDATE_ALL);
                level.setBlock(pos, state.setValue(STAGE, (belowStage + stage) - 8), Block.UPDATE_ALL);
            } else {
                level.setBlock(pos.below(), belowState.setValue(STAGE, belowStage + stage), Block.UPDATE_ALL);
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            }
        }
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.is(this.asItem()) && state.getValue(STAGE) != 8){
            stack.consume(1, player);
            level.setBlock(pos, state.cycle(STAGE), Block.UPDATE_ALL);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        int height = state.getValue(STAGE) * 2;
        return Block.box(0, 0, 0, 16, height, 16);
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
