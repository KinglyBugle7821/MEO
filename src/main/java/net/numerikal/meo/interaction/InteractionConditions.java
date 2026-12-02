package net.numerikal.meo.interaction;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.function.Predicate;

/**
 * Shared situation/condition helpers for both client and server interactions.
 */
public final class InteractionConditions {
    private InteractionConditions() {}

    public static BlockPos getFrontBlockPos(Player player) {
        BlockPos playerPos = player.blockPosition();
        Direction facing = player.getDirection();
        return playerPos.relative(facing);
    }

    public static BlockState getFrontBlockState(Level level, Player player) {
        return level.getBlockState(getFrontBlockPos(player));
    }

    public static boolean isFacingBlock(Level level, Player player, Block block) {
        return getFrontBlockState(level, player).is(block);
    }

    public static boolean isFacingBlockTag(Level level, Player player, TagKey<Block> tag) {
        return getFrontBlockState(level, player).is(tag);
    }

    public static boolean isFacingBlock(Level level, Player player, Predicate<BlockState> predicate) {
        return predicate.test(getFrontBlockState(level, player));
    }

    public static boolean isLookingAtBlock(Level level, Player player, double maxDistance, Block block) {
        return isLookingAtBlock(level, player, maxDistance, state -> state.is(block));
    }

    public static boolean isLookingAtBlockTag(Level level, Player player, double maxDistance, TagKey<Block> tag) {
        return isLookingAtBlock(level, player, maxDistance, state -> state.is(tag));
    }

    public static boolean isLookingAtBlock(Level level, Player player, double maxDistance, Predicate<BlockState> predicate) {
        HitResult hit = player.pick(maxDistance, 0.0F, false);
        if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
            BlockState state = level.getBlockState(blockHit.getBlockPos());
            return predicate.test(state);
        }
        return false;
    }

    public static boolean isHoldingMainHand(Player player, Item item) {
        return player.getMainHandItem().is(item);
    }

    public static boolean isHoldingMainHand(Player player, TagKey<Item> tag) {
        return player.getMainHandItem().is(tag);
    }

    public static boolean isHoldingMainHand(Player player, Predicate<ItemStack> predicate) {
        return predicate.test(player.getMainHandItem());
    }

    public static boolean isHoldingOffHand(Player player, Item item) {
        return player.getOffhandItem().is(item);
    }

    public static boolean isHoldingOffHand(Player player, TagKey<Item> tag) {
        return player.getOffhandItem().is(tag);
    }

    public static boolean isHoldingOffHand(Player player, Predicate<ItemStack> predicate) {
        return predicate.test(player.getOffhandItem());
    }
}
