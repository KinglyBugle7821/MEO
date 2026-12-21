package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import org.jspecify.annotations.Nullable;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.util.WaterQuality;

public class WoodenBucketBlockEntity extends BlockEntity {
    public static final int MAX_WATER_AMOUNT = 500;

    public int waterAmount = 0;
    public WaterQuality waterQuality = WaterQuality.UNKNOWN;
    public boolean boiled = false;
    public boolean salty = false;

    public WoodenBucketBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.WOODEN_BUCKET_BLOCK_ENTITY, worldPosition, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, WoodenBucketBlockEntity be) {
        be.waterAmount = Math.clamp(be.waterAmount, 0, MAX_WATER_AMOUNT);
        if (be.waterAmount == 0) {
            be.boiled = false;
            be.salty = false;
            be.waterQuality = WaterQuality.UNKNOWN;
        }
        if (!level.isClientSide() && (level.isRainingAt(pos) || level.isRainingAt(pos.above())) && level.getGameTime() % 20 == 0 && be.waterAmount < MAX_WATER_AMOUNT){
            if (be.waterAmount == 0) {
                be.waterQuality = WaterQuality.SAFE;
                be.salty = false;
                be.boiled = false;
            }
            be.waterAmount++;
            be.setChanged();
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, WoodenBucketBlockEntity be) {
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (this.level == null || this.level.isClientSide()) return;
        BlockState state = this.getBlockState();
        this.level.sendBlockUpdated(this.worldPosition, state, state, Block.UPDATE_ALL);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("water_amount", waterAmount);
        output.putBoolean("boiled", boiled);
        output.putBoolean("salty", salty);
        output.putString("water_quality", waterQuality.name());
        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        waterAmount = input.getIntOr("water_amount", 0);
        boiled = input.getBooleanOr("boiled", false);
        salty = input.getBooleanOr("salty", false);
        waterQuality = WaterQuality.valueOf(input.getStringOr("water_quality", WaterQuality.UNKNOWN.name()));
    }

}
