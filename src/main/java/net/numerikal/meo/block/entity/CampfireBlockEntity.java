package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.CampfireBlock;
import net.numerikal.meo.recipes.inputs.GrillingRecipeInput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.util.ImplementedContainer;
import org.jspecify.annotations.Nullable;

public class CampfireBlockEntity extends BlockEntity implements ImplementedContainer {
    public static final int CONTAINER_SIZE = 3;

    private static final int GRILLING_TIME = 20 * 60 * 3;
    private static final int BOILING_TIME = 20 * 60 * 3;

    public static final int START_FIRE_TIME = 20 * 60 * 3;
    public static final int ADD_FIRE_TIME = 20 * 20;
    public static final int MAX_FIRE_TIME = 20 * 60 * 7;

    private final NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
    private final int[] grillingTimes = new int[CONTAINER_SIZE];
    private final int[] boilingTimes = new int[CONTAINER_SIZE];
    private final boolean[] isCooking = new boolean[CONTAINER_SIZE];
    private final boolean[] isBoiling = new boolean[CONTAINER_SIZE];

    private int fireTime = 0;

    public CampfireBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.CAMPFIRE_BLOCK_ENTITY, worldPosition, blockState);
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return this.items;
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
        items.replaceAll(ignored -> ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, items);

        fireTime = input.getIntOr("fireTime", 0);

        for (int i = 0; i < CONTAINER_SIZE; i++) {
            isCooking[i] = input.getBooleanOr("isCooking" + i, false);
            isBoiling[i] = input.getBooleanOr("isBoiling" + i, false);
            grillingTimes[i] = input.getIntOr("grillingTime" + i, 0);
            boilingTimes[i] = input.getIntOr("boilingTime" + i, 0);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, items);
        output.putInt("fireTime", fireTime);

        for (int i = 0; i < CONTAINER_SIZE; i++) {
            output.putBoolean("isCooking" + i, isCooking[i]);
            output.putBoolean("isBoiling" + i, isBoiling[i]);
            output.putInt("grillingTime" + i, grillingTimes[i]);
            output.putInt("boilingTime" + i, boilingTimes[i]);
        }

        super.saveAdditional(output);
    }

    /* Resets both processing modes for one slot. Returns whether anything changed. */
    private boolean resetProcessing(int slot) {
        boolean changed = grillingTimes[slot] != 0
                || boilingTimes[slot] != 0
                || isCooking[slot]
                || isBoiling[slot];

        grillingTimes[slot] = 0;
        boilingTimes[slot] = 0;
        isCooking[slot] = false;
        isBoiling[slot] = false;

        return changed;
    }

    public void markDirtyOnly() {
        super.setChanged();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CampfireBlockEntity be) {
        if (level.isClientSide()) return;

        boolean dirty = false;
        boolean shouldSync = false;
        boolean cookingStateChanged = false;

        // A burnt campfire cannot be lit or process items.
        if (state.getValue(CampfireBlock.BURNT)) {
            if (be.fireTime != 0) {
                be.fireTime = 0;
                dirty = true;
                shouldSync = true;
            }

            if (state.getValue(CampfireBlock.LIT)) {
                state = state.setValue(CampfireBlock.LIT, false);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            }

            for (int i = 0; i < CONTAINER_SIZE; i++) {
                if (be.resetProcessing(i)) {
                    dirty = true;
                    cookingStateChanged = true;
                }
            }

            if (cookingStateChanged || shouldSync) {
                be.setChanged();
            } else if (dirty) {
                be.markDirtyOnly();
            }
            return;
        }

        boolean raining = level.isRainingAt(pos) || level.isRainingAt(pos.above());

        if (raining) {
            if (state.getValue(CampfireBlock.LIT)) {
                state = state.setValue(CampfireBlock.LIT, false);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            }

            if (be.fireTime != 0) {
                be.fireTime = 0;
                dirty = true;
                shouldSync = true;
            }
        } else if (be.fireTime > 0) {
            if (!state.getValue(CampfireBlock.LIT)) {
                state = state.setValue(CampfireBlock.LIT, true);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            } else {
                int previousFireTime = be.fireTime;
                be.fireTime--;
                dirty = true;

                if (be.fireTime == 0) {
                    // Extinguish the fire at the same time it becomes burnt.
                    state = state.setValue(CampfireBlock.BURNT, true)
                            .setValue(CampfireBlock.LIT, false);
                    level.setBlock(pos, state, Block.UPDATE_ALL);
                    shouldSync = true;
                } else if (previousFireTime > MAX_FIRE_TIME && be.fireTime <= MAX_FIRE_TIME) {
                    shouldSync = true;
                }
            }
        } else {
            if (state.getValue(CampfireBlock.LIT)) {
                state = state.setValue(CampfireBlock.LIT, false);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            }
        }

        boolean canProcessItems = state.getValue(CampfireBlock.LIT)
                && state.getValue(CampfireBlock.CAN_GRILL)
                && !state.getValue(CampfireBlock.BURNT);

        for (int i = 0; i < be.getContainerSize(); i++) {
            ItemStack stack = be.getItem(i);

            if (stack.isEmpty() || !canProcessItems) {
                if (be.resetProcessing(i)) {
                    dirty = true;
                    cookingStateChanged = true;
                }
                continue;
            }

            // IS_BOILED is both the marker for boilable items and their current state:
            // absent = not a boilable item; false = boilable and not boiled; true = boiled.
            boolean hasBoiledComponent = stack.has(MEOComponents.IS_BOILED);
            boolean isAlreadyBoiled = hasBoiledComponent
                    && stack.getOrDefault(MEOComponents.IS_BOILED, false);
            boolean canBoil = hasBoiledComponent && !isAlreadyBoiled;

            if (canBoil) {
                // Boiling and grilling are mutually exclusive for a slot.
                if (be.isCooking[i] || be.grillingTimes[i] != 0) {
                    be.isCooking[i] = false;
                    be.grillingTimes[i] = 0;
                    cookingStateChanged = true;
                    dirty = true;
                }

                if (!be.isBoiling[i]) {
                    be.isBoiling[i] = true;
                    cookingStateChanged = true;
                }

                be.boilingTimes[i]++;
                dirty = true;

                if (be.boilingTimes[i] >= BOILING_TIME) {
                    // Process exactly one item from the stack.
                    ItemStack result = stack.copy();
                    result.setCount(1);
                    result.set(MEOComponents.IS_BOILED, true);

                    if (stack.getCount() > 1) {
                        stack.shrink(1);
                        be.setItem(i, stack);
                        Block.popResource(level, pos, result);
                    } else {
                        be.setItem(i, result);
                    }

                    be.boilingTimes[i] = 0;
                    be.isBoiling[i] = false;
                    cookingStateChanged = true;
                    dirty = true;
                }

                // Do not attempt a grilling recipe during the same tick.
                continue;
            }

            // This slot is not currently boiling; clear any stale boiling progress/state.
            if (be.isBoiling[i] || be.boilingTimes[i] != 0) {
                be.isBoiling[i] = false;
                be.boilingTimes[i] = 0;
                cookingStateChanged = true;
                dirty = true;
            }

            var recipe = level.getServer().getRecipeManager().getRecipeFor(
                    MEORecipes.GRILLING_RECIPE_TYPE,
                    new GrillingRecipeInput(stack),
                    level
            );

            if (recipe.isEmpty()) {
                if (be.grillingTimes[i] != 0) {
                    be.grillingTimes[i] = 0;
                    dirty = true;
                }
                if (be.isCooking[i]) {
                    be.isCooking[i] = false;
                    cookingStateChanged = true;
                }
                continue;
            }

            if (!be.isCooking[i]) {
                be.isCooking[i] = true;
                cookingStateChanged = true;
            }

            be.grillingTimes[i]++;
            dirty = true;

            if (be.grillingTimes[i] >= GRILLING_TIME) {
                ItemStack result = recipe.get().value().assemble(new GrillingRecipeInput(stack));

                if (stack.getCount() > 1) {
                    stack.shrink(1);
                    be.setItem(i, stack);
                    Block.popResource(level, pos, result);
                } else {
                    be.setItem(i, result);
                }

                be.grillingTimes[i] = 0;
                be.isCooking[i] = false;
                cookingStateChanged = true;
                dirty = true;
            }
        }

        if (cookingStateChanged || shouldSync) {
            be.setChanged();
        } else if (dirty) {
            be.markDirtyOnly();
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, CampfireBlockEntity be) {
        if (state.getValue(CampfireBlock.LIT) && be.fireTime > 0
                && !level.isRainingAt(pos) && !level.isRainingAt(pos.above())) {
            be.fireTime--;
        }

        if (!state.getValue(CampfireBlock.LIT) || !state.getValue(CampfireBlock.CAN_GRILL)) return;

        for (int i = 0; i < be.getContainerSize(); i++) {
            ItemStack stack = be.getItem(i);
            double zOffset = i == 0 ? 0.3 : i == 1 ? 0.5 : 0.7;

            if (!stack.isEmpty() && (be.isCooking[i] || be.isBoiling[i])) {
                level.addParticle(
                        ParticleTypes.SMOKE,
                        pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + zOffset,
                        0, 0.05, 0
                );
            }
        }
    }

    public int getFireTime() {
        return fireTime;
    }

    public void setFireTime(int fireTime) {
        int clamped = Math.max(0, fireTime);
        if (this.fireTime != clamped) {
            this.fireTime = clamped;
            setChanged();
        }
    }
}
