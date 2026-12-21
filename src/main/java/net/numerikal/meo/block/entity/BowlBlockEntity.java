package net.numerikal.meo.block.entity;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.network.payload.PlayerAnimationPayload;
import net.numerikal.meo.recipes.BowlMixingRecipe;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.util.ImplementedContainer;
import net.numerikal.meo.util.WaterQuality;
import org.jspecify.annotations.Nullable;

public class BowlBlockEntity extends BlockEntity implements ImplementedContainer {
    public static final int CONTAINER_SIZE = 3;
    public static final int MAX_WATER_AMOUNT = 50;

    public static final int MIXING_TIME = 20; // A second
    public int mixingTime = MIXING_TIME;
    public boolean isMixing = false;
    public boolean hasMixingFinished = false;
    private int elapsedMixingTicks;
    private ItemStack pendingResult = ItemStack.EMPTY;
    private int animationPlayerId = -1;

    public int waterAmount = 0;
    public boolean boiled = false;
    public boolean salty = false;
    public WaterQuality waterQuality = WaterQuality.UNKNOWN;

    private final NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
    private RecipeHolder<BowlMixingRecipe> activeRecipe;
    public void beginMixing(ServerPlayer player, ItemStack result) {
        isMixing = true;
        hasMixingFinished = false;
        mixingTime = MIXING_TIME;
        elapsedMixingTicks = 0;
        animationPlayerId = player.getId();
        pendingResult = result.copy();
    }
    public BowlBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.BOWL_BLOCK_ENTITY, worldPosition, blockState);
    }
    public void consumeMixingItems() {
        for (int slot = 0; slot < getContainerSize(); slot++) {
            if (!getItem(slot).isEmpty()) removeItem(slot, 1);
        }
    }
    public static void tick(Level level, BlockPos pos, BlockState state, BowlBlockEntity be) {
        if (be.waterAmount == 0) {
            be.boiled = false;
            be.salty = false;
            be.waterQuality = WaterQuality.UNKNOWN;
        }
        if (!level.isClientSide() && level.isRainingAt(pos) && !state.getValue(MEOBlockStateProperties.LID) && level.getGameTime() % 20 == 0 && be.waterAmount < MAX_WATER_AMOUNT){
            if (be.waterAmount == 0) {
                be.waterQuality = WaterQuality.SAFE;
                be.salty = false;
                be.boiled = false;
            }
            be.waterAmount++;
            be.setChanged();
        }

        if (!be.isMixing) return;
        be.elapsedMixingTicks++;
        if (be.elapsedMixingTicks == 5) {
            sendAnimation(level, be.animationPlayerId, 21);
        }
        if (be.elapsedMixingTicks >= 25) {
            sendAnimation(level, be.animationPlayerId, 22);
            be.isMixing = false;
            be.hasMixingFinished = true;
            be.mixingTime = 0;
            be.consumeMixingItems();
            if (!be.pendingResult.isEmpty()) {
                level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5,
                        pos.getY() + 1, pos.getZ() + 0.5, be.pendingResult));
                be.pendingResult = ItemStack.EMPTY;
            }
            be.animationPlayerId = -1;
            be.setChanged();
        } else {
            be.mixingTime = MIXING_TIME - Math.max(0, be.elapsedMixingTicks - 5);
        }
    }
    private static void sendAnimation(Level level, int playerId, int animationKey) {
        if (playerId < 0 || level.getServer() == null) return;
        if (level.getEntity(playerId) instanceof ServerPlayer player) {
            ServerPlayNetworking.send(player, new PlayerAnimationPayload(playerId, animationKey));
        }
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
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items.replaceAll(ignored -> ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, this.items);

        waterAmount = input.getIntOr("water_amount", 0);
        boiled = input.getBooleanOr("boiled", false);
        salty = input.getBooleanOr("salty", false);
        waterQuality = WaterQuality.valueOf(input.getStringOr("water_quality", WaterQuality.UNKNOWN.name()));
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, this.items);
        output.putInt("water_amount", waterAmount);
        output.putBoolean("boiled", boiled);
        output.putBoolean("salty", salty);
        output.putString("water_quality", waterQuality.name());

        super.saveAdditional(output);
    }
    public int firstEmptySlot() {
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            if (this.getItem(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    public void markDirtyOnly() {
        super.setChanged();
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }
}
