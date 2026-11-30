package net.numerikal.meo.interaction;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.network.payload.KnappingDataPayload;
import net.numerikal.meo.network.payload.KnappingSyncPayload;
import net.numerikal.meo.recipes.inputs.KnappingRecipeInput;
import net.numerikal.meo.registry.misc.MEORecipes;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class KnappingInteraction {
    private static final Map<UUID, KnappingInteraction> INSTANCES = new ConcurrentHashMap<>();
    private static final long MIN_STRIKE_INTERVAL_MS = 450L;

    private long lastStrikeTime = 0L;
    public int knappingProgress = 0;

    public static KnappingInteraction forPlayer(Player player) {
        return INSTANCES.computeIfAbsent(player.getUUID(), ignored -> new KnappingInteraction());
    }

    public static void removePlayer(UUID playerId) {
        INSTANCES.remove(playerId);
    }

    public static boolean isFacingStone(Level level, Player player) {
        BlockPos playerPos = player.blockPosition();
        Direction facing = player.getDirection();
        BlockPos frontPos = playerPos.relative(facing);
        BlockState frontState = level.getBlockState(frontPos);
        return frontState.is(MEOTags.STONE_BLOCKS);
    }

    public void processServerStrike(ServerPlayer player, KnappingDataPayload payload) {
        if (!payload.isStroke()) {
            knappingProgress = 0;
            return;
        }
        if (!player.isAlive() || payload.hitPosition() <= 0 || payload.hitPosition() >= 64) {
            knappingProgress = 0;
            ServerPlayNetworking.send(player, new KnappingSyncPayload(false, 0));
            return;
        }

        ServerLevel level = player.level();
        if (!isFacingStone(level, player)) {
            knappingProgress = 0;
            ServerPlayNetworking.send(player, new KnappingSyncPayload(false, 0));
            return;
        }

        long now = System.currentTimeMillis();
        if (now - lastStrikeTime < MIN_STRIKE_INTERVAL_MS) {
            return;
        }
        lastStrikeTime = now;

        int hitPosition = payload.hitPosition();
        ItemStack mainHandItem = player.getMainHandItem();
        ItemStack offHandItem = player.getOffhandItem();

        var recipe = level.getServer().getRecipeManager().getRecipeFor(
                MEORecipes.KNAPPING_RECIPE_TYPE, new KnappingRecipeInput(mainHandItem, offHandItem), level);
        boolean hasRecipe = recipe.isPresent();

        if (hasRecipe) {
            int knappingPoint = Math.toIntExact(Math.round(32.5 * Math.cos((Math.PI / 31) * (hitPosition - 32)) + 7.5));
            knappingProgress += knappingPoint;

            if (knappingProgress >= 100) {
                ItemStack result = recipe.get().value().assemble(new KnappingRecipeInput(mainHandItem, offHandItem));
                offHandItem.consume(1, player);
                player.drop(result, false);
                knappingProgress = 0;
            } else if (knappingPoint < 0) {
                offHandItem.consume(1, player);
                knappingProgress = 0;
            }

            boolean canContinue = !offHandItem.isEmpty() && level.getServer().getRecipeManager().getRecipeFor(
                    MEORecipes.KNAPPING_RECIPE_TYPE, new KnappingRecipeInput(mainHandItem, offHandItem), level).isPresent();
            ServerPlayNetworking.send(player, new KnappingSyncPayload(canContinue, knappingProgress));
        } else {
            knappingProgress = 0;
            ServerPlayNetworking.send(player, new KnappingSyncPayload(false, 0));
        }
    }
}
