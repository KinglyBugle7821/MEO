package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.numerikal.meo.block.entity.CarpenterBenchBlockEntity;
import net.numerikal.meo.block.entity.StumpBlockEntity;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.block.property.Parts;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.network.payload.PlayerAnimationPayload;
import net.numerikal.meo.recipes.inputs.CarpenterBenchRecipeInput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.util.UpSelectableSlotContainer;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.OptionalInt;

public class CarpenterBenchBlock extends BaseEntityBlock implements UpSelectableSlotContainer {
    public static final EnumProperty<Parts> PARTS = MEOBlockStateProperties.PARTS;
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

    public CarpenterBenchBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(PARTS, Parts.LEFT).setValue(FACING, Direction.NORTH));
    }
    @Override
    public int getRows() {
        return 1;
    }

    @Override
    public int getColumns() {
        return 3;
    }
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        Parts part = state.getValue(PARTS);
        Direction facing = state.getValue(FACING);

        if (!(level.getBlockEntity(pos) instanceof CarpenterBenchBlockEntity be))
            return InteractionResult.PASS;
        if (stack.isEmpty())
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        OptionalInt hitSlot = getHitSlot(hitResult, state.getValue(FACING));
        if (hitSlot.isEmpty()) {
            return InteractionResult.PASS;
        } else {
            int slot = hitSlot.getAsInt();
            if (be.getItem(slot).isEmpty() || be.getItem(slot).is(stack.getItem()))
                addItem(level, pos, player, be, stack, slot);
            return InteractionResult.SUCCESS;
        }
    }
    public InteractionResult tryCraft(Level level, BlockPos pos, Player player, ItemStack stack) {
        BlockState state = level.getBlockState(pos);
        Parts part = state.getValue(PARTS);
        Direction facing = state.getValue(FACING);
        BlockPos partnerPos;
        if (part.equals(Parts.LEFT)){
            switch (facing) {
                case EAST -> partnerPos = pos.north();
                case SOUTH -> partnerPos = pos.east();
                case WEST -> partnerPos = pos.south();
                default -> partnerPos = pos.west();
            }
            if (!(level.getBlockEntity(pos) instanceof CarpenterBenchBlockEntity beLeft && level.getBlockEntity(partnerPos) instanceof  CarpenterBenchBlockEntity beRight)) return InteractionResult.PASS;
            if (player.isCrouching())
                return craft(level, pos, player, beLeft, beRight, ItemStack.EMPTY);
        } else {
            switch (facing) {
                case EAST -> partnerPos = pos.south();
                case SOUTH -> partnerPos = pos.west();
                case WEST -> partnerPos = pos.north();
                default -> partnerPos = pos.east();
            }
            if (!(level.getBlockEntity(pos) instanceof CarpenterBenchBlockEntity beRight && level.getBlockEntity(partnerPos) instanceof  CarpenterBenchBlockEntity beLeft)) return InteractionResult.PASS;
            if (player.isCrouching())
                return craft(level, pos, player, beLeft, beRight, ItemStack.EMPTY);
        }
        return InteractionResult.PASS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        Parts part = state.getValue(PARTS);
        Direction facing = state.getValue(FACING);
        BlockPos partnerPos;
        if (part.equals(Parts.LEFT)){
            switch (facing) {
                case EAST -> partnerPos = pos.north();
                case SOUTH -> partnerPos = pos.east();
                case WEST -> partnerPos = pos.south();
                default -> partnerPos = pos.west();
            }
            if (!(level.getBlockEntity(pos) instanceof CarpenterBenchBlockEntity beLeft && level.getBlockEntity(partnerPos) instanceof  CarpenterBenchBlockEntity beRight)) return InteractionResult.PASS;
            if (player.isCrouching())
                return craft(level, pos, player, beLeft, beRight, ItemStack.EMPTY);
        } else {
            switch (facing) {
                case EAST -> partnerPos = pos.south();
                case SOUTH -> partnerPos = pos.west();
                case WEST -> partnerPos = pos.north();
                default -> partnerPos = pos.east();
            }
            if (!(level.getBlockEntity(pos) instanceof CarpenterBenchBlockEntity beRight && level.getBlockEntity(partnerPos) instanceof  CarpenterBenchBlockEntity beLeft)) return InteractionResult.PASS;
            if (player.isCrouching())
                return craft(level, pos, player, beLeft, beRight, ItemStack.EMPTY);
        }
        if (!(level.getBlockEntity(pos) instanceof CarpenterBenchBlockEntity be)) return InteractionResult.PASS;

        OptionalInt hitSlot = getHitSlot(hitResult, state.getValue(FACING));
        if (hitSlot.isEmpty()) return InteractionResult.PASS;
        else {
            removeItem(level, pos, player, be, hitSlot.getAsInt());
            return InteractionResult.SUCCESS;
        }
    }
    private int animationKey(ItemStack tool){
        if (tool.isEmpty()) return 6;
        else if (tool.is(ItemTags.SWORDS)) return 9;
        else if (tool.is(ItemTags.AXES)) return 12;
        else return 6;
    }
    private InteractionResult craft(Level level, BlockPos pos, Player player, CarpenterBenchBlockEntity beLeft, CarpenterBenchBlockEntity beRight, ItemStack tool) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (level.getServer() == null) return InteractionResult.PASS;
        ItemStack[] beStack = {
                beLeft.getItem(0), beLeft.getItem(1), beLeft.getItem(2),
                beRight.getItem(0), beRight.getItem(1), beRight.getItem(2)
        };
        CarpenterBenchRecipeInput input = new CarpenterBenchRecipeInput(
                beStack[0], beStack[1], beStack[2],
                beStack[3], beStack[4], beStack[5]
        );
        var recipe = level.getServer().getRecipeManager()
                .getRecipeFor(MEORecipes.CARPENTER_BENCH_RECIPE_TYPE, input, level);
        if (recipe.isEmpty()) return InteractionResult.PASS;

        ItemStack result = recipe.get().value().assemble(input);
        if (isCorrectTool(result, tool)){
            otherAnimationKey(beLeft, tool);
            if (beLeft.isCrafting) return InteractionResult.SUCCESS;
            beLeft.beginCrafting((ServerPlayer) player, result, beRight);
            ServerPlayNetworking.send((ServerPlayer) player,
                    new PlayerAnimationPayload(player.getId(), animationKey(tool)));

            beLeft.setChanged();
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.PASS;
        }
    }
    private boolean isCorrectTool(ItemStack result, ItemStack playerStack) {
        boolean requiresAxe = result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_AXE);
        boolean requiresPickaxe = result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_PICKAXE);
        boolean requiresShovel = result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_SHOVEL);
        boolean requiresSword = result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_SWORD);

        if (!requiresAxe && !requiresPickaxe && !requiresShovel && !requiresSword) return true;
        return (requiresAxe && playerStack.is(ItemTags.AXES))
                || (requiresPickaxe && playerStack.is(ItemTags.PICKAXES))
                || (requiresShovel && playerStack.is(ItemTags.SHOVELS))
                || (requiresSword && playerStack.is(ItemTags.SWORDS));
    }
    private void otherAnimationKey(CarpenterBenchBlockEntity be, ItemStack tool){
        if (tool.isEmpty()) {
            be.processAnimationKey = 7;
            be.finishAnimationKey = 8;
        } else if (tool.is(ItemTags.SWORDS)) {
            be.processAnimationKey = 10;
            be.finishAnimationKey = 11;
        } else if (tool.is(ItemTags.AXES)) {
            be.processAnimationKey = 13;
            be.finishAnimationKey = 14;
        } else {
            be.processAnimationKey = 7;
            be.finishAnimationKey = 8;
        }
    }
    private void addItem(Level level, BlockPos pos, Player player, CarpenterBenchBlockEntity be, ItemStack stack, int slot) {
        player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
        SoundEvent soundEvent = SoundEvents.ITEM_FRAME_ADD_ITEM;
        ItemStack slotStack = be.getItem(slot);
        if (slotStack.isEmpty()) {
            be.setItem(slot, stack.consumeAndReturn(1, player));
        } else if (slotStack.is(stack.getItem()) && slotStack.getCount() < slotStack.getMaxStackSize()) {
            slotStack.grow(1);
            if (!player.isCreative())
                stack.shrink(1);
            be.setChanged();
        } else {
            return;
        }
        level.playSound(null, pos, soundEvent, SoundSource.BLOCKS, 1.0F, 1.0F);
    }
    private void removeItem(Level level, BlockPos pos, Player player, CarpenterBenchBlockEntity be, int slot){
        ItemStack retrievedItem = be.removeItem(slot, 1);
        SoundEvent soundEvent = SoundEvents.ITEM_FRAME_REMOVE_ITEM;
        level.playSound(null, pos, soundEvent, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!player.getInventory().add(retrievedItem)) {
            player.drop(retrievedItem, false);
        }
        level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PARTS, FACING);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CarpenterBenchBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new CarpenterBenchBlockEntity(worldPosition, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return createTickerHelper(type, MEOBlockEntities.CARPENTER_BENCH_BLOCK_ENTITY, CarpenterBenchBlockEntity::tick);
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape shapeLeft = Shapes.or(
                Block.box(12, 0, 2, 14, 14, 4),
                Block.box(12, 0, 12, 14, 11, 14),
                Block.box(0, 14, 0, 16, 16, 16),
                Block.box(0, 11, 4, 16, 14, 16),
                Block.box(0, 12, 2, 12, 14, 4)
        );
        VoxelShape shapeRight = Shapes.or(
                Block.box(2, 0, 2, 4, 14, 4),
                Block.box(2, 0, 12, 4, 11, 14),
                Block.box(0, 14, 0, 16, 16, 16),
                Block.box(0, 11, 4, 16, 14, 16),
                Block.box(4, 12, 2, 16, 14, 4)
        );
        Direction facing = state.getValue(FACING);
        Parts parts = state.getValue(PARTS);
        if (parts == Parts.RIGHT) {
            return switch (facing) {
                case EAST -> Shapes.rotate(shapeRight, Rotation.CLOCKWISE_90.rotation());
                case SOUTH -> Shapes.rotate(shapeRight, Rotation.CLOCKWISE_180.rotation());
                case WEST -> Shapes.rotate(shapeRight, Rotation.COUNTERCLOCKWISE_90.rotation());
                default -> shapeRight;
            };
        } else {
            return switch (facing) {
                case EAST -> Shapes.rotate(shapeLeft, Rotation.CLOCKWISE_90.rotation());
                case SOUTH -> Shapes.rotate(shapeLeft, Rotation.CLOCKWISE_180.rotation());
                case WEST -> Shapes.rotate(shapeLeft, Rotation.COUNTERCLOCKWISE_90.rotation());
                default -> shapeLeft;
            };
        }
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
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        Parts part = state.getValue(PARTS);
        Direction facing = state.getValue(FACING);
        BlockPos partnerPos = getPartnerPos(pos, part, facing);
        BlockState partnerState = level.getBlockState(partnerPos);
        if (partnerState.is(this))
            level.setBlock(partnerPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        super.destroy(level, pos, state);
    }

    private static @NonNull BlockPos getPartnerPos(BlockPos pos, Parts part, Direction facing) {
        BlockPos partnerPos;
        if (part == Parts.RIGHT) switch (facing) {
            case EAST -> partnerPos = pos.south();
            case SOUTH -> partnerPos = pos.west();
            case WEST -> partnerPos = pos.north();
            default -> partnerPos = pos.east();
        } else switch (facing) {
            case EAST -> partnerPos = pos.north();
            case SOUTH -> partnerPos = pos.east();
            case WEST -> partnerPos = pos.south();
            default -> partnerPos = pos.west();
        }
        return partnerPos;
    }

    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP);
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
        if (level instanceof LevelAccessor levelAccessor && !state.canSurvive(level, pos))
            this.destroy(levelAccessor, pos, state);
        return !state.canSurvive(level, pos)
                ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos below = pos.below();
        return this.mayPlaceOn(level.getBlockState(below), level, below);
    }
}
