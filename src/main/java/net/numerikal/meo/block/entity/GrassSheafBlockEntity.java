package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.GrassSheafBlock;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import org.jspecify.annotations.Nullable;

public class GrassSheafBlockEntity extends BlockEntity {
    private static final int DRYING_TIME = 20 * 60 * 3;
    private int dryingTime = DRYING_TIME;

    public GrassSheafBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.GRASS_SHEAF_BLOCK_ENTITY, worldPosition, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, GrassSheafBlockEntity be) {
        if (level.isClientSide()) return;
        if (level.isRainingAt(pos)) {
            if (be.dryingTime != DRYING_TIME) {
                be.dryingTime = DRYING_TIME;
                be.markDirtyOnly();
            }
            return;
        }
        if (isWeatherClear(level, pos)){
            be.dryingTime--;
            if (be.dryingTime <= 0 && !state.getValue(GrassSheafBlock.IS_DRY)){
                BlockState dryState = state.setValue(GrassSheafBlock.IS_DRY, true);
                level.setBlock(pos, dryState, Block.UPDATE_ALL);
                be.dryingTime = DRYING_TIME;
                setChanged(level, pos, dryState);
            } else if (be.dryingTime <= 0 && state.getValue(GrassSheafBlock.IS_DRY)){
                level.setBlock(pos, Blocks.FIRE.defaultBlockState(), Block.UPDATE_ALL);
            } else {
                be.markDirtyOnly();
            }
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("drying_time", dryingTime);

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        dryingTime = input.getIntOr("drying_time", DRYING_TIME);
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

    private static boolean isWeatherClear(Level level, BlockPos pos) {
        int timeOfDay = (int) (level.getOverworldClockTime() % 24000);
        boolean isNight = timeOfDay >= 13000 || timeOfDay < 1000;
        return !level.isRainingAt(pos) && level.getBrightness(LightLayer.SKY, pos) >= 12 && !isNight;
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, GrassSheafBlockEntity be) {
        if (isWeatherClear(level, pos)){
            RandomSource random = level.getRandom();
            level.addParticle(ParticleTypes.SMOKE,
                    pos.getX() + random.nextDouble(), pos.getY() + 0.5, pos.getZ() + random.nextDouble(),
                    0,0.05,0);
        }
    }
}
