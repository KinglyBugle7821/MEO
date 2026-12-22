package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import org.jspecify.annotations.Nullable;

public class CharcoalPileBlockEntity extends BlockEntity {
    public static final int MAX_BURN_TIME = 20 * 60 * 20 * 2;
    public int burnTime = 0;
    public CharcoalPileBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.CHARCOAL_PILE_BLOCK_ENTITY, worldPosition, blockState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CharcoalPileBlockEntity be) {
        if (state.getValue(BlockStateProperties.LIT)){
            be.burnTime++;
            if (be.burnTime >= MAX_BURN_TIME){
                level.setBlock(pos, state.setValue(MEOBlockStateProperties.READY, true).setValue(BlockStateProperties.LIT, false), Block.UPDATE_ALL);
                be.burnTime = 0;
            }
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, CharcoalPileBlockEntity be) {
        if (state.getValue(BlockStateProperties.LIT)){
            double x = pos.getX() + 0.5;
            double y = pos.getY() + 0.9;
            double z = pos.getZ() + 0.5;
            int count = 1 + level.getRandom().nextInt(2);

            for (int i = 0; i < count; i++) {
                level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0.0, 0.08, 0.0);
            }
        }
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

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        burnTime = input.getIntOr("burn_time", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("burn_time", burnTime);
    }
}
