package net.numerikal.meo.block.entity;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.network.payload.PlayerAnimationPayload;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.util.ImplementedContainer;
import org.jspecify.annotations.Nullable;

public class StumpBlockEntity extends BlockEntity implements ImplementedContainer {
    public static final int CRAFTING_TIME = 20; // A second
    public int craftingTime = CRAFTING_TIME;
    public boolean isCrafting = false;
    public boolean hasCraftingFinished = false;
    public int processAnimationKey = 7;
    public int finishAnimationKey = 8;
    private int animationPlayerId = -1;
    private int elapsedCraftingTicks;
    private ItemStack pendingResult = ItemStack.EMPTY;

    public static final int CONTAINER_SIZE = 9;
    private final NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

    public StumpBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.STUMP_BLOCK_ENTITY, worldPosition, blockState);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (level == null || level.isClientSide()) return;
        BlockState state = getBlockState();
        level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_ALL);
    }
    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    public void consumeCraftingItems() {
        for (int slot = 0; slot < getContainerSize(); slot++) {
            if (!getItem(slot).isEmpty()) removeItem(slot, 1);
        }
    }

    public void beginCrafting(ServerPlayer player, ItemStack result) {
        isCrafting = true;
        hasCraftingFinished = false;
        craftingTime = CRAFTING_TIME;
        elapsedCraftingTicks = 0;
        animationPlayerId = player.getId();
        pendingResult = result.copy();
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items.replaceAll(ignored -> ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, this.items);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, this.items);
        super.saveAdditional(output);
    }
    @Override
    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    public static void tick(Level level, BlockPos blockPos, BlockState blockState, StumpBlockEntity be) {
        if (!be.isCrafting) return;
        be.elapsedCraftingTicks++;
        if (be.elapsedCraftingTicks == 5) {
            sendAnimation(level, be.animationPlayerId, be.processAnimationKey);
        }
        if (be.elapsedCraftingTicks >= 25) {
            sendAnimation(level, be.animationPlayerId, be.finishAnimationKey);
            be.isCrafting = false;
            be.hasCraftingFinished = true;
            be.craftingTime = 0;
            be.consumeCraftingItems();
            if (!be.pendingResult.isEmpty()) {
                level.addFreshEntity(new ItemEntity(level, blockPos.getX() + 0.5,
                        blockPos.getY() + 1, blockPos.getZ() + 0.5, be.pendingResult));
                be.pendingResult = ItemStack.EMPTY;
            }
            be.animationPlayerId = -1;
        } else {
            be.craftingTime = CRAFTING_TIME - Math.max(0, be.elapsedCraftingTicks - 5);
        }
    }

    private static void sendAnimation(Level level, int playerId, int animationKey) {
        if (playerId < 0 || level.getServer() == null) return;
        if (level.getEntity(playerId) instanceof ServerPlayer player) {
            ServerPlayNetworking.send(player, new PlayerAnimationPayload(playerId, animationKey));
        }
    }

    public static void clientTick(Level level, BlockPos blockPos, BlockState blockState, StumpBlockEntity be) {

    }
}
