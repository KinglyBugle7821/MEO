package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.CampfireBlock;
import net.numerikal.meo.block.property.FireSize;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.util.WaterQuality;
import org.jspecify.annotations.Nullable;

public class JugBlockEntity extends BlockEntity {
    private static final int BOILING_TIME = 20 * 60 * 3;
    private static final int EVAPORATING_TIME = 20 * 60 * 10;
    public static final int MAX_WATER_AMOUNT = 200;
    private boolean isBoiling = false;
    private boolean isEvaporating = false;
    private int boilingTime = BOILING_TIME;
    private int evaporatingTime = EVAPORATING_TIME;

    public int waterAmount = 0;
    public boolean boiled = false;
    public boolean salty = false;
    public WaterQuality waterQuality = WaterQuality.UNKNOWN;

    public JugBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.JUG_BLOCK_ENTITY, worldPosition, blockState);
    }


    public static void tick(Level level, BlockPos pos, BlockState state, JugBlockEntity be) {
        be.waterAmount = Math.clamp(be.waterAmount, 0, MAX_WATER_AMOUNT);
        //Sets the boiled state to be false if there's no water
        if (be.waterAmount == 0) {
            be.boiled = false;
            be.salty = false;
            be.waterQuality = WaterQuality.UNKNOWN;
        }
        if (!level.isClientSide() && (level.isRainingAt(pos) || level.isRainingAt(pos.above())) && !state.getValue(MEOBlockStateProperties.LID) && level.getGameTime() % 20 == 0 && be.waterAmount < MAX_WATER_AMOUNT){
            if (be.waterAmount == 0) {
                be.waterQuality = WaterQuality.SAFE;
                be.salty = false;
                be.boiled = false;
            }
            be.waterAmount++;
            be.setChanged();
        }
        if (level.isClientSide()) return;
        BlockState belowState = level.getBlockState(pos.below());
        boolean hasFire = belowState.is(MEOBlocks.CAMPFIRE)
                && belowState.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE;
        boolean wasBoiling = be.isBoiling;
        boolean wasEvaporating = be.isEvaporating;
        be.isBoiling = !be.boiled && be.waterAmount > 0 && hasFire;
        be.isEvaporating =
                be.waterAmount > 0
                && hasFire
                && !state.getValue(MEOBlockStateProperties.LID);
        if (wasBoiling != be.isBoiling || wasEvaporating != be.isEvaporating) {
            be.setChanged();
        }

        //Water boiling
        if (be.isBoiling){

            if (state.getValue(MEOBlockStateProperties.LID))
                be.boilingTime -= 2;
            else
                be.boilingTime--;
            if (be.boilingTime <= 0 && !be.boiled){
                be.boiled = true;
                be.boilingTime = BOILING_TIME;
                be.isBoiling = false;
                be.setChanged();
            } else
                be.markDirtyOnly();
        }
        if (be.isEvaporating){
            be.evaporatingTime--;
            if (be.evaporatingTime <= 0){
                if (be.salty){
                    int saltAmount = Math.round((float) be.waterAmount / 20);
                    for (int i = 0; i < saltAmount; i++) {
                        ItemEntity roughSaltItem = new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), MEOItems.ROUGH_SALT.getDefaultInstance());
                        level.addFreshEntity(roughSaltItem);
                    }
                }
                be.evaporatingTime = EVAPORATING_TIME;
                be.waterAmount = 0;
                be.isEvaporating = false;
                be.setChanged();
            } else
                be.markDirtyOnly();
        }
    }
    public static void clientTick(Level level, BlockPos pos, BlockState state, JugBlockEntity be) {
        if (!be.isEvaporating && !be.isBoiling) {
            return;
        }
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.9;
        double z = pos.getZ() + 0.5;
        int count = 1 + level.getRandom().nextInt(2);

        for (int i = 0; i < count; i++) {
            level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0.0, 0.08, 0.0);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("boiling_time", boilingTime);
        output.putInt("water_amount", waterAmount);
        output.putBoolean("is_boiling", isBoiling);
        output.putBoolean("is_evaporating", isEvaporating);
        output.putBoolean("boiled", boiled);
        output.putBoolean("salty", salty);
        output.putString("water_quality", waterQuality.name());

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        boilingTime = input.getIntOr("boiling_time", BOILING_TIME);
        waterAmount = input.getIntOr("water_amount", 0);
        isBoiling = input.getBooleanOr("is_boiling", false);
        isEvaporating = input.getBooleanOr("is_evaporating", false);
        boiled = input.getBooleanOr("boiled", false);
        salty = input.getBooleanOr("salty", false);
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
