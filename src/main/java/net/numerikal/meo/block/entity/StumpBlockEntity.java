package net.numerikal.meo.block.entity;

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
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.util.ImplementedContainer;
import org.jspecify.annotations.Nullable;

public class StumpBlockEntity extends BlockEntity implements ImplementedContainer {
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
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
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

    public static void clientTick(Level level, BlockPos blockPos, BlockState blockState, StumpBlockEntity workStumpBlockEntity) {
    }

    public static void serverTick(Level level, BlockPos blockPos, BlockState blockState, StumpBlockEntity be) {
        /* N ^
        6, 7, 8
        3, 4, 5
        0, 1, 2
        */

        Item[][] blockStackArray = {
                {be.items.get(0).getItem(), be.items.get(1).getItem(), be.items.get(2).getItem()},
                {be.items.get(3).getItem(), be.items.get(4).getItem(), be.items.get(5).getItem()},
                {be.items.get(6).getItem(), be.items.get(7).getItem(), be.items.get(8).getItem()}
        };
        for (Item[] blockStack : blockStackArray){
            for (Item itemsInBlock : blockStack){
                System.out.print(itemsInBlock + " ");
            }
            System.out.println();
        }
    }
}
