package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.numerikal.meo.block.entity.StumpBlockEntity;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.network.payload.PlayerAnimationPayload;
import net.numerikal.meo.recipes.inputs.StumpRecipeInput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.util.UpSelectableSlotContainer;
import org.jspecify.annotations.Nullable;

import java.util.OptionalInt;

public class StumpBlock extends BaseEntityBlock implements UpSelectableSlotContainer {
    public static final BooleanProperty CAN_CRAFT = BooleanProperty.create("can_craft");

    public StumpBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(CAN_CRAFT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CAN_CRAFT);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof StumpBlockEntity be)) return InteractionResult.PASS;
        if (player.isCrouching()){
            return craft(level, pos, player, be, stack);
        } else {
            if (!state.getValue(CAN_CRAFT)) return InteractionResult.PASS;
            else {
                if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
                OptionalInt hitSlot = getHitSlot(hitResult, player.getDirection());
                if (hitSlot.isEmpty()) {
                    return InteractionResult.PASS;
                } else {
                    int slot = hitSlot.getAsInt();
                    if (be.getItem(slot).isEmpty() || be.getItem(slot).is(stack.getItem()))
                        addItem(level, pos, player, be, stack, slot);
                    return InteractionResult.SUCCESS;
                }
            }
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof StumpBlockEntity be)) return InteractionResult.PASS;
        if (player.isCrouching()) {
            return craft(level, pos, player, be, ItemStack.EMPTY);
        }
        if (!state.getValue(CAN_CRAFT)) {
            return InteractionResult.PASS;
        }

        OptionalInt hitSlot = getHitSlot(hitResult, player.getDirection());
        if (hitSlot.isEmpty()) return InteractionResult.PASS;
        else {
            removeItem(level, pos, player, be, hitSlot.getAsInt());
            return InteractionResult.SUCCESS;
        }
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (!level.isClientSide()) return createTickerHelper(type, MEOBlockEntities.STUMP_BLOCK_ENTITY, StumpBlockEntity::tick);
        else return createTickerHelper(type, MEOBlockEntities.STUMP_BLOCK_ENTITY, StumpBlockEntity::clientTick);
    }

    public InteractionResult tryCraft(Level level, BlockPos pos, Player player, ItemStack tool) {
        if (!(level.getBlockEntity(pos) instanceof StumpBlockEntity be)) return InteractionResult.PASS;
        return craft(level, pos, player, be, tool);
    }

    private InteractionResult craft(Level level, BlockPos pos, Player player, StumpBlockEntity be, ItemStack tool) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (level.getServer() == null) return InteractionResult.PASS;
        ItemStack[] beStack = {
                be.getItem(0), be.getItem(1), be.getItem(2),
                be.getItem(3), be.getItem(4), be.getItem(5),
                be.getItem(6), be.getItem(7), be.getItem(8),
        };
        StumpRecipeInput input = new StumpRecipeInput(
                beStack[0], beStack[1], beStack[2],
                beStack[3], beStack[4], beStack[5],
                beStack[6], beStack[7], beStack[8]
        );
        var recipe = level.getServer().getRecipeManager()
                .getRecipeFor(MEORecipes.STUMP_RECIPE_TYPE, input, level);
        if (recipe.isEmpty()) return InteractionResult.PASS;

        ItemStack result = recipe.get().value().assemble(input);
        if (isCorrectTool(result, tool)){
            otherAnimationKey(be, tool);
            if (be.isCrafting) return InteractionResult.SUCCESS;
            be.beginCrafting((ServerPlayer) player, result);
            ServerPlayNetworking.send((ServerPlayer) player,
                    new PlayerAnimationPayload(player.getId(), animationKey(tool)));

            be.setChanged();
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
    private void otherAnimationKey(StumpBlockEntity be, ItemStack tool){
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
    private int animationKey(ItemStack tool){
        if (tool.isEmpty()) return 6;
        else if (tool.is(ItemTags.SWORDS)) return 9;
        else if (tool.is(ItemTags.AXES)) return 12;
        else return 6;
    }

    private void addItem(Level level, BlockPos pos, Player player, StumpBlockEntity be, ItemStack stack, int slot) {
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
    private void removeItem(Level level, BlockPos pos, Player player, StumpBlockEntity be, int slot){
        ItemStack retrievedItem = be.removeItem(slot, 1);
        SoundEvent soundEvent = SoundEvents.ITEM_FRAME_REMOVE_ITEM;
        level.playSound(null, pos, soundEvent, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!player.getInventory().add(retrievedItem)) {
            player.drop(retrievedItem, false);
        }
        level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(StumpBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StumpBlockEntity(pos, state);
    }

    @Override
    public int getRows() {
        return 3;
    }

    @Override
    public int getColumns() {
        return 3;
    }
}
