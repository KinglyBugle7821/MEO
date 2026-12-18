package net.numerikal.meo.interaction;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.block.StumpBlock;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.network.payload.PolishingDataPayload;
import net.numerikal.meo.network.payload.PolishingSyncPayload;
import net.numerikal.meo.registry.items.MEOItems;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PolishingInteraction {
    private static final Map<UUID, PolishingInteraction> INSTANCES = new ConcurrentHashMap<>();
    public static final int POLISHING_DURATION_TICKS = 20 * 20; // 20 seconds at 20 TPS

    private boolean polishing = false;
    private @Nullable BlockPos targetPos = null;
    public int polishingProgress = 0;

    public static PolishingInteraction forPlayer(Player player) {
        return INSTANCES.computeIfAbsent(player.getUUID(), ignored -> new PolishingInteraction());
    }

    public static void removePlayer(UUID playerId) {
        INSTANCES.remove(playerId);
    }

    public static void serverTick(ServerPlayer player) {
        PolishingInteraction instance = INSTANCES.get(player.getUUID());
        if (instance != null && instance.polishing) {
            instance.serverPolishing(player);
        }
    }

    public static boolean isFacingStump(Level level, Player player) {
        return InteractionConditions.isFacingBlock(level, player,
                state -> state.is(MEOTags.Blocks.STUMPS)
                        && state.hasProperty(StumpBlock.CAN_CRAFT)
                        && !state.getValue(StumpBlock.CAN_CRAFT));
    }
    public static boolean isHoldingFlake(Player player){
        ItemStack stack = player.getMainHandItem();
        return stack.is(MEOItems.FLINT_FLAKE);
    }

    public void processServerAction(ServerPlayer player, PolishingDataPayload payload) {
        if (!payload.active()) {
            stop();
            return;
        }
        if (!player.isAlive() || !isFacingStump(player.level(), player)) {
            stop();
            ServerPlayNetworking.send(player, new PolishingSyncPayload(false, 0));
            return;
        }
        if (polishing) {
            return;
        }

        polishing = true;
        polishingProgress = 0;
        targetPos = InteractionConditions.getFrontBlockPos(player);
        player.level().playSound(null, targetPos, SoundEvents.WOOD_HIT, SoundSource.BLOCKS, 1.0F, 1.0F);
        ServerPlayNetworking.send(player, new PolishingSyncPayload(true, 0));
    }

    public void serverPolishing(ServerPlayer player) {
        if (!polishing) return;

        ServerLevel level = player.level();
        BlockPos frontPos = InteractionConditions.getFrontBlockPos(player);
        if (!player.isAlive() || targetPos == null || !frontPos.equals(targetPos) || !isFacingStump(level, player)) {
            stop();
            ServerPlayNetworking.send(player, new PolishingSyncPayload(false, 0));
            return;
        }

        polishingProgress++;
        if (polishingProgress >= POLISHING_DURATION_TICKS) {
            BlockState frontState = level.getBlockState(frontPos);
            level.setBlock(frontPos, frontState.setValue(StumpBlock.CAN_CRAFT, true), Block.UPDATE_ALL);
            stop();
            ServerPlayNetworking.send(player, new PolishingSyncPayload(false, POLISHING_DURATION_TICKS));
        } else if (polishingProgress % 10 == 0) {
            ServerPlayNetworking.send(player, new PolishingSyncPayload(true, polishingProgress));
        }
    }

    private void stop() {
        polishing = false;
        polishingProgress = 0;
        targetPos = null;
    }
}

