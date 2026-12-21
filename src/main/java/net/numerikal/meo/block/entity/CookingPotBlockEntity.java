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
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.CampfireBlock;
import net.numerikal.meo.block.property.FireSize;
import net.numerikal.meo.block.property.MEOBlockStateProperties;
import net.numerikal.meo.recipes.CookingPotRecipe;
import net.numerikal.meo.recipes.inputs.CookingPotRecipeInput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.util.ImplementedContainer;
import net.numerikal.meo.util.WaterQuality;
import org.jspecify.annotations.Nullable;

public class CookingPotBlockEntity extends BlockEntity implements ImplementedContainer {
    public static final int CONTAINER_SIZE = 6;
    public static final int MAX_WATER_AMOUNT = 100;

    private final NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
    public int waterAmount = 0;
    public boolean boiled = false;
    public boolean salty = false;
    public WaterQuality waterQuality = WaterQuality.UNKNOWN;

    /** Remaining ticks for a composite meal. Only used while {@link #isCooking} is true. */
    private int cookingTime = 0;
    private boolean isCooking = false;
    private RecipeHolder<CookingPotRecipe> activeRecipe;

    /** Remaining ticks for the per-slot fallback, one entry per pot slot. */
    private final int[] slotCookingTimes = new int[CONTAINER_SIZE];

    public CookingPotBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.COOKING_POT_BLOCK_ENTITY, worldPosition, blockState);
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return this.items;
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

        this.cookingTime = Math.max(0, input.getIntOr("cookingTime", 0));
        this.isCooking = input.getBooleanOr("isCooking", false);
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            this.slotCookingTimes[i] = Math.max(0, input.getIntOr("slotCookingTime" + i, 0));
        }
        waterAmount = input.getIntOr("water_amount", 0);
        boiled = input.getBooleanOr("boiled", false);
        salty = input.getBooleanOr("salty", false);
        waterQuality = WaterQuality.valueOf(input.getStringOr("water_quality", WaterQuality.UNKNOWN.name()));
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, this.items);
        output.putInt("cookingTime", this.cookingTime);
        output.putBoolean("isCooking", this.isCooking);
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            output.putInt("slotCookingTime" + i, this.slotCookingTimes[i]);
        }
        output.putInt("water_amount", waterAmount);
        output.putBoolean("boiled", boiled);
        output.putBoolean("salty", salty);
        output.putString("water_quality", waterQuality.name());

        super.saveAdditional(output);
    }

    public void markDirtyOnly() {
        super.setChanged();
    }

    public boolean isCooking() {
        return this.isCooking;
    }

    public int getCookingTime() {
        return this.cookingTime;
    }

    public int getSlotCookingTime(int slot) {
        return this.slotCookingTimes[slot];
    }

    public int firstEmptySlot() {
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            if (this.getItem(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns whether any slot is mid-cook or a composite meal is in progress.
     */
    public boolean hasAnySlotCooking() {
        if (this.isCooking) {
            return true;
        }
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            if (this.slotCookingTimes[i] > 0) {
                return true;
            }
        }
        return false;
    }

    private CookingPotRecipeInput createInput(boolean hasWater, boolean hasSalt) {
        return new CookingPotRecipeInput(
                this.getItem(0), this.getItem(1), this.getItem(2),
                this.getItem(3), this.getItem(4), this.getItem(5),
                hasWater, hasSalt
        );
    }

    private CookingPotRecipeInput createSingleInput(int slot, boolean hasWater, boolean hasSalt) {
        ItemStack[] stacks = new ItemStack[CONTAINER_SIZE];
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            stacks[i] = i == slot ? this.getItem(i) : ItemStack.EMPTY;
        }
        return new CookingPotRecipeInput(
                stacks[0], stacks[1], stacks[2],
                stacks[3], stacks[4], stacks[5],
                hasWater, hasSalt
        );
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CookingPotBlockEntity be) {
        if (level.isClientSide() || level.getServer() == null) return;
        if (be.waterAmount == 0) {
            be.boiled = false;
            be.salty = false;
            be.waterQuality = WaterQuality.UNKNOWN;
        }
        if ((level.isRainingAt(pos) || level.isRainingAt(pos.above())) && !state.getValue(MEOBlockStateProperties.LID) && level.getGameTime() % 20 == 0 && be.waterAmount < MAX_WATER_AMOUNT){
            if (be.waterAmount == 0) {
                be.waterQuality = WaterQuality.SAFE;
                be.salty = false;
                be.boiled = false;
            }
            be.waterAmount++;
            be.setChanged();
        }
        boolean canCook = be.canCook(level, pos);
        boolean hasWater = be.waterAmount == CookingPotBlockEntity.MAX_WATER_AMOUNT;
        boolean hasSalt = be.salty;
        CookingPotRecipeInput input = be.createInput(hasWater, hasSalt);

        boolean dirty = false;
        boolean sync = false;

        // Composite meals take priority over the per-slot fallback.
        RecipeHolder<CookingPotRecipe> meal = canCook
                ? level.getServer().getRecipeManager()
                        .getRecipeFor(MEORecipes.COOKING_POT_RECIPE_TYPE, input, level)
                        .orElse(null)
                : null;

        if (meal != null) {
            if (be.resetSlotProgress()) {
                dirty = true;
                sync = true;
            }

            CookingPotRecipe recipe = meal.value();
            // Restart the timer whenever the active composite recipe changes
            // or has no time left.
            if (!be.isCooking || be.cookingTime <= 0 || be.activeRecipe != meal) {
                be.isCooking = true;
                be.cookingTime = recipe.getCookingTime();
                be.activeRecipe = meal;
                dirty = true;
                sync = true;
            }
            if (state.getValue(MEOBlockStateProperties.LID)) be.cookingTime -= 2;
            else be.cookingTime--;
            dirty = true;

            if (be.cookingTime <= 0) {
                be.finishComposite(level, pos, input, recipe);
                be.cookingTime = 0;
                be.isCooking = false;
                be.activeRecipe = null;
                dirty = true;
                sync = true;
            }
        } else {
            if (be.isCooking || be.cookingTime != 0) {
                be.isCooking = false;
                be.cookingTime = 0;
                be.activeRecipe = null;
                dirty = true;
                sync = true;
            }

            for (int slot = 0; slot < CONTAINER_SIZE; slot++) {
                ItemStack stack = be.getItem(slot);
                if (stack.isEmpty() || !canCook) {
                    if (be.slotCookingTimes[slot] != 0) {
                        be.slotCookingTimes[slot] = 0;
                        dirty = true;
                        sync = true;
                    }
                    continue;
                }

                CookingPotRecipeInput singleInput = be.createSingleInput(slot, hasWater, hasSalt);
                RecipeHolder<CookingPotRecipe> holder = level.getServer().getRecipeManager()
                        .getRecipeFor(MEORecipes.COOKING_POT_RECIPE_TYPE, singleInput, level)
                        .orElse(null);

                if (holder == null) {
                    if (be.slotCookingTimes[slot] != 0) {
                        be.slotCookingTimes[slot] = 0;
                        dirty = true;
                        sync = true;
                    }
                    continue;
                }

                CookingPotRecipe recipe = holder.value();
                if (be.slotCookingTimes[slot] <= 0) {
                    be.slotCookingTimes[slot] = recipe.getCookingTime();
                }

                be.slotCookingTimes[slot]--;
                dirty = true;

                if (be.slotCookingTimes[slot] <= 0) {
                    be.finishSlot(level, pos, slot, singleInput, recipe);
                    be.slotCookingTimes[slot] = 0;
                    dirty = true;
                    sync = true;
                }
            }
        }

        if (sync) {
            be.setChanged();
        } else if (dirty) {
            be.markDirtyOnly();
        }
    }

    private boolean resetSlotProgress() {
        boolean changed = false;
        for (int i = 0; i < CONTAINER_SIZE; i++) {
            if (this.slotCookingTimes[i] != 0) {
                this.slotCookingTimes[i] = 0;
                changed = true;
            }
        }
        return changed;
    }

    private void finishComposite(Level level, BlockPos pos, CookingPotRecipeInput input, CookingPotRecipe recipe) {
        int[] slots = recipe.matchSlots(input);
        if (slots == null) {
            return;
        }

        ItemStack result = recipe.assemble(input);
        for (int slot : slots) {
            this.consumeOne(level, pos, slot);
        }
        recipe.getContainerRemainder().ifPresent(remainder ->
                this.deliver(level, pos, remainder.create(), -1));
        this.consumeWaterIfRequired(level, pos, recipe);

        if (!result.isEmpty()) {
            Block.popResource(level, pos, result);
        }
    }

    private void finishSlot(Level level, BlockPos pos, int slot, CookingPotRecipeInput input, CookingPotRecipe recipe) {
        ItemStack result = recipe.assemble(input);
        this.consumeOne(level, pos, slot);
        this.deliver(level, pos, result, slot);
        recipe.getContainerRemainder().ifPresent(remainder ->
                this.deliver(level, pos, remainder.create(), -1));
        this.consumeWaterIfRequired(level, pos, recipe);
    }

    /**
     * Consumes the pot's water once a recipe that requires water has
     * finished, since the water evaporates while the meal cooks.
     */
    private void consumeWaterIfRequired(Level level, BlockPos pos, CookingPotRecipe recipe) {
        if (!recipe.getWater().orElse(false)) {
            return;
        }
        BlockState state = this.getBlockState();
        if (this.waterAmount > 0)
            this.waterAmount = 0;
    }

    /**
     * Consumes exactly one item from a slot, returning the item's crafting
     * remainder (if any) to the pot.
     */
    private void consumeOne(Level level, BlockPos pos, int slot) {
        ItemStack stack = this.getItem(slot);
        if (stack.isEmpty()) {
            return;
        }

        @Nullable ItemStackTemplate remainder = stack.getItem().getCraftingRemainder();
        stack.shrink(1);
        this.setItem(slot, stack.isEmpty() ? ItemStack.EMPTY : stack);

        if (remainder != null) {
            this.deliver(level, pos, remainder.create(), slot);
        }
    }

    /**
     * Inserts a stack into the pot, preferring {@code preferredSlot}, then any
     * matching stack, then any empty slot. Anything that does not fit is
     * dropped above the pot.
     */
    private void deliver(Level level, BlockPos pos, ItemStack stack, int preferredSlot) {
        if (stack.isEmpty()) {
            return;
        }

        if (preferredSlot >= 0) {
            stack = this.mergeIntoSlot(preferredSlot, stack);
            if (stack.isEmpty()) {
                return;
            }
        }

        for (int i = 0; i < CONTAINER_SIZE && !stack.isEmpty(); i++) {
            stack = this.mergeIntoSlot(i, stack);
        }

        if (!stack.isEmpty()) {
            Block.popResource(level, pos, stack);
        }
    }

    private ItemStack mergeIntoSlot(int slot, ItemStack stack) {
        ItemStack existing = this.getItem(slot);
        if (existing.isEmpty()) {
            this.setItem(slot, stack);
            return ItemStack.EMPTY;
        }
        if (!ItemStack.isSameItemSameComponents(existing, stack)) {
            return stack;
        }

        int space = existing.getMaxStackSize() - existing.getCount();
        if (space <= 0) {
            return stack;
        }

        int moved = Math.min(space, stack.getCount());
        existing.grow(moved);
        stack.shrink(moved);
        this.setItem(slot, existing);
        return stack;
    }

    private boolean canCook(Level level, BlockPos pos) {
        BlockState below = level.getBlockState(pos.below());
        return below.is(MEOBlocks.CAMPFIRE)
                && below.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE;
    }

    /**
     * Client-side particles used to show that the pot is cooking. The server
     * does not move items while a meal cooks, so this only gives feedback.
     */
    public static void clientTick(Level level, BlockPos pos, BlockState state, CookingPotBlockEntity be) {
        if (!be.hasAnySlotCooking()) {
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
}
