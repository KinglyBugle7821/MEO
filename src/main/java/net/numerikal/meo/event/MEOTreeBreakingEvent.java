package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.util.LogBlocks;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MEOTreeBreakingEvent {
    private record TraversalNode(BlockPos pos, int consecutiveLeaves, int consecutiveAir) {}

    public MEOTreeBreakingEvent(){
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            BlockState belowState = level.getBlockState(pos.below());
            for (LogBlocks.RealLogs logs : LogBlocks.RealLogs.values()){
                Block log = logs.getLogBlock();
                Block breakingLog = logs.getBreakingLogBlock();
                Block stump = logs.getStumpBlock();
                Block leaves = logs.getLeavesBlock();
                if ((state.is(breakingLog) || state.is(log)) && belowState.is(stump)){
                    BlockPos origin = pos.immutable();
                    ArrayDeque<TraversalNode> pending = new ArrayDeque<>();
                    Map<BlockPos, Integer> visitedStates = new HashMap<>();
                    Set<BlockPos> leavesToRemove = new HashSet<>();
                    pending.add(new TraversalNode(origin.above(), 0, 0));
                    int logAmount = 0;

                    while (!pending.isEmpty()) {
                        TraversalNode node = pending.removeFirst();
                        BlockPos current = node.pos();
                        int consecutiveLeaves = node.consecutiveLeaves();
                        int consecutiveAir = node.consecutiveAir();

                        BlockState currentState = level.getBlockState(current);
                        boolean isLog = currentState.is(log) || currentState.is(breakingLog);
                        boolean isLeaves = currentState.is(leaves);
                        boolean isAir = currentState.isAir();
                        if (!isLog && !isLeaves && !isAir) continue;

                        int nextLeafRun = isLog ? 0 : isLeaves ? consecutiveLeaves + 1 : consecutiveLeaves;
                        int nextAirRun = isAir ? consecutiveAir + 1 : 0;
                        if (nextLeafRun > 1 || nextAirRun > 1) continue;

                        int stateMask = 1 << (nextLeafRun * 2 + nextAirRun);
                        int visitedMask = visitedStates.getOrDefault(current, 0);
                        if ((visitedMask & stateMask) != 0) continue;
                        visitedStates.put(current, visitedMask | stateMask);

                        if (isLog) {
                            logAmount++;
                            level.setBlock(current, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                        } else if (isLeaves) {
                            leavesToRemove.add(current);
                        }
                        for (Direction direction : Direction.values()) {
                            pending.addLast(new TraversalNode(current.relative(direction), nextLeafRun, nextAirRun));
                        }
                    }
                    for (BlockPos leafPos : leavesToRemove) {
                        level.setBlock(leafPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                    }
                    if (logAmount > 0) {
                        ItemEntity drops = new ItemEntity(level, origin.getX(), origin.getY(), origin.getZ(),
                                new ItemStack(logs.getLogItem(), logAmount));
                        level.addFreshEntity(drops);
                    }
                }
            }
        });
    }
}
