package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.CampfireBlock;
import net.numerikal.meo.block.GrassSheafBlock;
import net.numerikal.meo.block.JugBlock;
import net.numerikal.meo.block.property.FireSize;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.util.MEOMiniHelper;
import net.numerikal.meo.util.WaterQuality;
import org.jspecify.annotations.Nullable;

public class JugBlockEntity extends BlockEntity {
    private static final int BOILING_TIME = 20 * 60 * 3;
    public static final int MAX_WATER_AMOUNT = 200;
    private int boilingTime = BOILING_TIME;

    public int waterAmount = 0;
    public boolean boiled = false;
    public WaterQuality waterQuality = WaterQuality.UNKNOWN;

    public JugBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.JUG_BLOCK_ENTITY, worldPosition, blockState);
    }


    public static void tick(Level level, BlockPos pos, BlockState state, JugBlockEntity be) {
        be.waterAmount = Math.clamp(be.waterAmount, 0, MAX_WATER_AMOUNT);
        //Sets the boiled state to be false if there's no water
        if (be.waterAmount == 0) {
            be.boiled = false;
            be.waterQuality = WaterQuality.UNKNOWN;
        }
        if (level.isClientSide()) return;
        BlockState belowState = level.getBlockState(pos.below());

        //Water boiling
        if (!be.boiled
                && be.waterAmount != 0
                && belowState.is(MEOBlocks.CAMPFIRE)
                && belowState.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE){

            if (state.getValue(MEOBlockStateProperties.LID))
                be.boilingTime -= 2;
            else
                be.boilingTime--;

            if (be.boilingTime <= 0 && !be.boiled){
                be.boiled = true;
                be.boilingTime = BOILING_TIME;
                setChanged(level, pos, state);
            } else
                be.markDirtyOnly();
        }
    }
    public static void clientTick(Level level, BlockPos blockPos, BlockState blockState, JugBlockEntity jugBlockEntity) {

    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("boiling_time", boilingTime);
        output.putInt("water_amount", waterAmount);
        output.putBoolean("boiled", boiled);
        output.putString("water_quality", waterQuality.name());

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        boilingTime = input.getIntOr("boiling_time", BOILING_TIME);
        waterAmount = input.getIntOr("water_amount", 0);
        boiled = input.getBooleanOr("boiled", false);
        waterQuality = WaterQuality.valueOf(input.getStringOr("water_quality", WaterQuality.UNKNOWN.name()));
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
