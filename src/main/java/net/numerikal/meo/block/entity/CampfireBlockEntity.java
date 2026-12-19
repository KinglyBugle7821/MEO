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
import net.numerikal.meo.block.property.FireSize;
import net.numerikal.meo.recipes.inputs.GrillingRecipeInput;
import net.numerikal.meo.recipes.inputs.SmokingRecipeInput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.util.ImplementedContainer;
import org.jspecify.annotations.Nullable;

public class CampfireBlockEntity extends BlockEntity implements ImplementedContainer {
    public static final int CONTAINER_SIZE = 3;

    public static final int START_FIRE_TIME = (int) (20 * 60 * 1.5);
    public static final int ADD_FIRE_TIME = 20 * 30;
    public static final int MAX_FIRE_TIME = 20 * 60 * 7;
    private static final int SMALL_FIRE_TIME = (int) (20 * 60 * 2.33);
    private static final int MEDIUM_FIRE_TIME = 20 * 60 * 14 / 3;

    private final NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
    private final int[] grillingTimes = new int[CONTAINER_SIZE];
    private final int[] smokingTimes = new int[CONTAINER_SIZE];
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
            smokingTimes[i] = input.getIntOr("smokingTime" + i, 0);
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
            output.putInt("smokingTime" + i, smokingTimes[i]);
            output.putInt("boilingTime" + i, boilingTimes[i]);
        }

        super.saveAdditional(output);
    }

    /* Resets both processing modes for one slot. Returns whether anything changed. */
    private boolean resetProcessing(int slot) {
        boolean changed = grillingTimes[slot] != 0
                || smokingTimes[slot] != 0
                || boilingTimes[slot] != 0
                || isCooking[slot]
                || isBoiling[slot];

        grillingTimes[slot] = 0;
        smokingTimes[slot] = 0;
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

        if (state.getValue(CampfireBlock.BURNT)) {
            if (be.fireTime != 0) {
                be.fireTime = 0;
                dirty = true;
                shouldSync = true;
            }

            if (state.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE) {
                state = state.setValue(CampfireBlock.FIRE_SIZE, FireSize.NONE);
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
            if (state.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE) {
                state = state.setValue(CampfireBlock.FIRE_SIZE, FireSize.NONE);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            }

            if (be.fireTime != 0) {
                be.fireTime = 0;
                dirty = true;
                shouldSync = true;
            }
        } else if (be.fireTime > 0) {
            FireSize fireSize = state.getValue(CampfireBlock.FIRE_SIZE);
            if (be.fireTime <= SMALL_FIRE_TIME && fireSize != FireSize.SMALL) {
                state = state.setValue(CampfireBlock.FIRE_SIZE, FireSize.SMALL);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            } else if (be.fireTime > SMALL_FIRE_TIME && be.fireTime <= MEDIUM_FIRE_TIME && fireSize != FireSize.MEDIUM) {
                state = state.setValue(CampfireBlock.FIRE_SIZE, FireSize.MEDIUM);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            } else if (be.fireTime > MEDIUM_FIRE_TIME && be.fireTime <= MAX_FIRE_TIME && fireSize != FireSize.BIG) {
                state = state.setValue(CampfireBlock.FIRE_SIZE, FireSize.BIG);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            } else {
                int previousFireTime = be.fireTime;
                be.fireTime--;
                dirty = true;

                if (be.fireTime == 0) {
                    state = state.setValue(CampfireBlock.BURNT, true)
                            .setValue(CampfireBlock.FIRE_SIZE, FireSize.NONE);
                    level.setBlock(pos, state, Block.UPDATE_ALL);
                    shouldSync = true;
                } else if (previousFireTime > MAX_FIRE_TIME && be.fireTime <= MAX_FIRE_TIME) {
                    shouldSync = true;
                }
            }
        } else {
            if (state.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE) {
                state = state.setValue(CampfireBlock.FIRE_SIZE, FireSize.NONE);
                level.setBlock(pos, state, Block.UPDATE_ALL);
            }
        }

        boolean canProcessItems = state.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE
                && (state.getValue(CampfireBlock.CAN_GRILL) || state.getValue(CampfireBlock.CAN_SMOKE))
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

            boolean hasBoiledComponent = stack.has(MEOComponents.IS_BOILED);
            boolean isAlreadyBoiled = hasBoiledComponent
                    && stack.getOrDefault(MEOComponents.IS_BOILED, false);
            boolean canBoil = hasBoiledComponent && !isAlreadyBoiled;

            int grillingTime = state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.SMALL ?
                    20 * 60 * 5 : state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.MEDIUM ?
                    20 * 60 * 3 : 20 * 60 * 1;
            int smokingTime = state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.SMALL ?
                    20 * 60 * 5 : state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.MEDIUM ?
                    20 * 60 * 3 : 20 * 60 * 1;
            int boilingTime = state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.SMALL ?
                    20 * 60 * 5 : state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.MEDIUM ?
                    20 * 60 * 3 : 20 * 60 * 1;

            if (canBoil) {
                if (be.isCooking[i] || (be.grillingTimes[i] != 0 || be.smokingTimes[i] != 0)) {
                    be.isCooking[i] = false;
                    be.grillingTimes[i] = 0;
                    be.smokingTimes[i] = 0;
                    cookingStateChanged = true;
                    dirty = true;
                }

                if (!be.isBoiling[i]) {
                    be.isBoiling[i] = true;
                    cookingStateChanged = true;
                }

                be.boilingTimes[i]++;
                dirty = true;

                if (be.boilingTimes[i] >= boilingTime) {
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

                continue;
            }

            if (be.isBoiling[i] || be.boilingTimes[i] != 0) {
                be.isBoiling[i] = false;
                be.boilingTimes[i] = 0;
                cookingStateChanged = true;
                dirty = true;
            }

            var smokingRecipe = level.getServer().getRecipeManager().getRecipeFor(
                    MEORecipes.SMOKING_RECIPE_TYPE,
                    new SmokingRecipeInput(stack),
                    level
            );
            var grillingRecipe = level.getServer().getRecipeManager().getRecipeFor(
                    MEORecipes.GRILLING_RECIPE_TYPE,
                    new GrillingRecipeInput(stack),
                    level
            );
            if (state.getValue(CampfireBlock.CAN_SMOKE)) {
                if (smokingRecipe.isEmpty()) {
                    if (be.smokingTimes[i] != 0) {
                        be.smokingTimes[i] = 0;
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

                be.smokingTimes[i]++;
                dirty = true;

                if (be.smokingTimes[i] >= smokingTime) {
                    ItemStack result = smokingRecipe.get().value().assemble(new SmokingRecipeInput(stack));
                    if (stack.getCount() > 1) {
                        stack.shrink(1);
                        be.setItem(i, stack);
                        Block.popResource(level, pos, result);
                    } else {
                        be.setItem(i, result);
                    }
                    be.smokingTimes[i] = 0;
                    be.isCooking[i] = false;
                    cookingStateChanged = true;
                    dirty = true;
                }
            } else {
                if (grillingRecipe.isEmpty()) {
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

                if (be.grillingTimes[i] >= grillingTime) {
                    ItemStack result = grillingRecipe.get().value().assemble(new GrillingRecipeInput(stack));
                    if (stack.getCount() > 1) {
                        stack.shrink(1);
                        be.setItem(i, stack);

                        if (state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.BIG) {
                            Block.popResource(level, pos, MEOItems.ASH.getDefaultInstance());
                        } else {
                            Block.popResource(level, pos, result);
                        }
                    } else {
                        if (state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.BIG) {
                            be.setItem(i, MEOItems.ASH.getDefaultInstance());
                        } else {
                            be.setItem(i, result);
                        }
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
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, CampfireBlockEntity be) {
        if (state.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE && be.fireTime > 0
                && !level.isRainingAt(pos) && !level.isRainingAt(pos.above())) {
            be.fireTime--;
        }

        if (state.getValue(CampfireBlock.FIRE_SIZE) == FireSize.NONE
                || (!state.getValue(CampfireBlock.CAN_GRILL) && !state.getValue(CampfireBlock.CAN_SMOKE))) return;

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
