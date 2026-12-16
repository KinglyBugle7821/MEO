package net.numerikal.meo.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.numerikal.meo.block.StoneBeddingBlock;
import net.numerikal.meo.recipes.inputs.PotteryFiringRecipeInput;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.util.ImplementedContainer;
import org.jspecify.annotations.Nullable;

public class StoneBeddingBlockEntity extends BlockEntity implements ImplementedContainer {
    public static final int CONTAINER_SIZE = 1;
    private final NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

    public static final int FIRING_TIME = 20 * 60 * 8;
    private int firingTime = FIRING_TIME;
    private boolean isFiring = false;

    public StoneBeddingBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MEOBlockEntities.STONE_BEDDING_BLOCK_ENTITY, worldPosition, blockState);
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
    public net.minecraft.nbt.CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
    public void markDirtyOnly() {
        super.setChanged();
    }
    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items.replaceAll(ignored -> ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, this.items);
        firingTime = input.getIntOr("firingTime", FIRING_TIME);
        isFiring = input.getBooleanOr("isFiring", false);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, this.items);
        output.putInt("firingTime", firingTime);
        output.putBoolean("isFiring", isFiring);
        super.saveAdditional(output);
    }
    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, StoneBeddingBlockEntity be) {
        ItemStack stack = be.getItem(0);

        if (!stack.isEmpty() && be.isFiring) {
            RandomSource random = level.getRandom();
            level.addParticle(ParticleTypes.SMOKE,
                    pos.getX() + random.nextDouble(), pos.getY() + 1, pos.getZ() + random.nextDouble(),
                    0,0.05,0);
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, StoneBeddingBlockEntity be) {
        if (level.isClientSide() || level.getServer() == null) return;
        ItemStack stack = be.getItem(0);
        var recipe = level.getServer().getRecipeManager().getRecipeFor(
                MEORecipes.POTTERY_FIRING_RECIPE_TYPE, new PotteryFiringRecipeInput(stack), level);
        boolean hasRecipe = recipe.isPresent();
        if (state.getValue(StoneBeddingBlock.BURNT)) level.setBlock(pos, state.setValue(StoneBeddingBlock.LIT, false), Block.UPDATE_ALL);
        if (state.getValue(BlockStateProperties.LIT) && hasRecipe && !stack.isEmpty()){
            if (!be.isFiring) {
                be.isFiring = true;
                be.setChanged();
            }
            be.firingTime--;
            if (be.firingTime <= 0){
                ItemStack result = recipe.get().value().assemble(new PotteryFiringRecipeInput(stack));
                if (stack.getCount() > 1) {
                    stack.shrink(1);
                    be.setItem(0, stack);
                    Block.popResource(level, pos, result);
                } else {
                    be.setItem(0, result);
                    level.setBlock(pos, state.setValue(StoneBeddingBlock.BURNT, true), Block.UPDATE_ALL);
                }
                be.firingTime = FIRING_TIME;
                be.setChanged();
            } else {
                be.markDirtyOnly();
            }
        } else {
            if (be.firingTime != FIRING_TIME) {
                be.firingTime = FIRING_TIME;
                be.markDirtyOnly();
            }
            if (be.isFiring) {
                be.isFiring = false;
                be.setChanged();
            }
        }
    }
}
