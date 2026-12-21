package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import org.jspecify.annotations.Nullable;

public class CompostBinBlockEntity extends BlockEntity {
    public static final int COMPOST_TIME = (int) (20 * 60 * 20 * 3.5);
    public static final int MAX_HYDRATION = 100;
    public int compostTime = 0;
    public int hydration = 0;
    public CompostBinBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.COMPOST_BIN_BLOCK_ENTITY, worldPosition, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, CompostBinBlockEntity be) {
        System.out.println("Hydration: " + be.hydration);
        System.out.println("Compost time: " + be.compostTime);
        if (state.getValue(MEOBlockStateProperties.COMPOST_BIN_LEVEL) == 15) {
            be.hydration = Math.clamp(be.hydration - 1, 0, MAX_HYDRATION);
            if (be.hydration > 0) be.compostTime++;
            if (be.compostTime >= COMPOST_TIME){
                level.setBlock(pos, state.setValue(MEOBlockStateProperties.COMPOST_BIN_READY, true), Block.UPDATE_ALL);
                be.compostTime = 0;
                setChanged(level, pos, state);
            }
        } else {
            be.compostTime = 0;
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        compostTime = input.getIntOr("compost_time", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("compost_time", compostTime);
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, CompostBinBlockEntity be) {
    }
    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void markDirtyOnly() {
        super.setChanged();
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (level == null || level.isClientSide()) return;
        BlockState state = getBlockState();
        level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_ALL);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

}
