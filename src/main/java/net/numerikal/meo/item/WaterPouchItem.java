package net.numerikal.meo.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.util.MEOWaterItemHandler;
import net.numerikal.meo.util.WaterQuality;
import org.jspecify.annotations.Nullable;

public class WaterPouchItem extends Item {
    public WaterPouchItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        if (!stack.has(MEOComponents.WATER_AMOUNT)) return;

        if (stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f) == 0) {
            stack.set(MEOComponents.IS_BOILED, false);
            stack.set(MEOComponents.IS_SALTY, false);
            stack.set(MEOComponents.WATER_QUALITY, WaterQuality.UNKNOWN);
        }
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        float currentWater = stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0.0f);
        return Math.round(0.13f * currentWater);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockHitResult hitResult = Item.getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hitResult.getBlockPos();
            if (level.mayInteract(player, pos)
                    && level.getFluidState(pos).is(FluidTags.WATER)
                    && level.getFluidState(pos).isSource()) {

                float currentWater = stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0.0f);
                if (currentWater >= 100.0f) {return InteractionResult.FAIL;}

                if (!level.isClientSide()) {
                    boolean dirty = isWaterDirty(level, pos);
                    boolean murky = isWaterMurky(level, pos);
                    boolean toxic = isWaterToxic(level, pos);
                    boolean salty = isWaterSalty(level, pos);
                    WaterQuality currentWaterQuality = stack.get(MEOComponents.WATER_QUALITY);
                    switch (currentWaterQuality){
                        case SAFE, UNKNOWN -> stack.set(MEOComponents.WATER_QUALITY,
                                toxic ? WaterQuality.TOXIC :
                                        dirty ? WaterQuality.DIRTY :
                                                murky ? WaterQuality.MURKY :
                                                        WaterQuality.SAFE);
                        case MURKY -> stack.set(MEOComponents.WATER_QUALITY,
                                toxic ? WaterQuality.TOXIC :
                                        dirty ? WaterQuality.DIRTY : WaterQuality.MURKY);
                        case DIRTY -> stack.set(MEOComponents.WATER_QUALITY,
                                toxic ? WaterQuality.TOXIC : WaterQuality.DIRTY);
                        case TOXIC -> stack.set(MEOComponents.WATER_QUALITY, WaterQuality.TOXIC);
                        case null -> stack.set(MEOComponents.WATER_QUALITY, WaterQuality.UNKNOWN);
                    }
                    if (salty)
                        stack.set(MEOComponents.IS_SALTY, true);
                    else
                        stack.set(MEOComponents.IS_SALTY, false);
                    stack.set(MEOComponents.WATER_AMOUNT, 100.0f);

                    level.playSound(
                            null,
                            player.getX(), player.getY(), player.getZ(),
                            SoundEvents.BOTTLE_FILL,
                            SoundSource.NEUTRAL,
                            1.0f, 1.0f
                    );

                    level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
                }

                return InteractionResult.SUCCESS;
            }
        }

        return super.use(level, player, hand);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();
        BlockState state = level.getBlockState(pos);
        ItemStack stack = context.getItemInHand();

        float waterAmount = stack.getOrDefault(MEOComponents.WATER_AMOUNT, 0f);
        if (state.is(Blocks.WATER_CAULDRON)) {
            return MEOWaterItemHandler.playerPickUpWaterFromCauldron(state, stack, level, pos);
        }
        if (state.is(MEOBlocks.LOOSE_DIRT) || state.is(Blocks.DIRT) && waterAmount >= 50f){
            level.setBlock(pos, Blocks.MUD.defaultBlockState(), Block.UPDATE_ALL);
            stack.set(MEOComponents.WATER_AMOUNT, waterAmount - 50f);
            if (!level.isClientSide())
                level.playSound(null, pos, SoundEvents.MUD_PLACE, SoundSource.PLAYERS);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide() && entity instanceof ServerPlayer player) {
            if (!stack.has(MEOComponents.WATER_AMOUNT)) return stack;
            MEOWaterItemHandler.playerDrink(stack, player);
        }

        return stack;
    }
    private boolean hasNearbyBlock(Level level, BlockPos center, Block block) {
        Direction[] directions = {
                Direction.NORTH,
                Direction.EAST,
                Direction.SOUTH,
                Direction.WEST,
                Direction.DOWN
        };

        for (Direction direction : directions) {
            for (int i = 1; i <= 10; i++) {
                BlockPos pos = center.relative(direction, i);
                BlockState state = level.getBlockState(pos);

                if (state.is(block)) {
                    BlockPos waterPos = pos.relative(direction.getOpposite());

                    if (level.getBlockState(waterPos).is(Blocks.WATER)) {
                        return true;
                    }
                }

                if (!state.is(Blocks.WATER)) {
                    break;
                }
            }
        }

        return false;
    }
    private boolean hasNearbyBlock(Level level, BlockPos center, TagKey<Block> block) {
        Direction[] directions = {
                Direction.NORTH,
                Direction.EAST,
                Direction.SOUTH,
                Direction.WEST,
                Direction.DOWN
        };

        for (Direction direction : directions) {
            for (int i = 1; i <= 10; i++) {
                BlockPos pos = center.relative(direction, i);
                BlockState state = level.getBlockState(pos);

                if (state.is(block)) {
                    BlockPos waterPos = pos.relative(direction.getOpposite());

                    if (level.getBlockState(waterPos).is(Blocks.WATER)) {
                        return true;
                    }
                }

                if (!state.is(Blocks.WATER)) {
                    break;
                }
            }
        }

        return false;
    }

    private boolean isWaterSalty(Level level, BlockPos pos) {
        return ((level.getBiome(pos).is(BiomeTags.IS_OCEAN) || level.getBiome(pos).is(BiomeTags.IS_BEACH)) &&
                (hasNearbyBlock(level, pos, Blocks.WATER) || hasNearbyBlock(level, pos, Blocks.SAND)));
    }
    private boolean isWaterDirty(Level level, BlockPos center) {
        return hasNearbyBlock(level, center, MEOTags.Blocks.DIRTY_BLOCKS);
    }
    private boolean isWaterMurky(Level level, BlockPos center) {
        return hasNearbyBlock(level, center, MEOTags.Blocks.STONE_BLOCKS);
    }
    private boolean isWaterToxic(Level level, BlockPos center) {
        return hasNearbyBlock(level, center, MEOTags.Blocks.TOXIC_BLOCKS);
    }
}
