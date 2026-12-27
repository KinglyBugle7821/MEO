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
    private record TraversalNode(BlockPos pos, int consecutiveLeaves) {}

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
                    Map<BlockPos, Integer> bestLeafRun = new HashMap<>();
                    Set<BlockPos> leavesToRemove = new HashSet<>();
                    pending.add(new TraversalNode(origin.above(), 0));
                    int logAmount = 0;

                    while (!pending.isEmpty()) {
                        TraversalNode node = pending.removeFirst();
                        BlockPos current = node.pos();
                        int consecutiveLeaves = node.consecutiveLeaves();

                        BlockState currentState = level.getBlockState(current);
                        boolean isLog = currentState.is(log) || currentState.is(breakingLog);
                        boolean isLeaves = currentState.is(leaves);
                        if (!isLog && !isLeaves) continue;

                        int nextLeafRun = isLog ? 0 : consecutiveLeaves + 1;
                        if (nextLeafRun > 2) continue;
                        Integer previousBest = bestLeafRun.get(current);
                        if (previousBest != null && previousBest <= nextLeafRun) continue;
                        bestLeafRun.put(current, nextLeafRun);

                        if (isLog) {
                            logAmount++;
                            level.setBlock(current, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                        } else {
                            leavesToRemove.add(current);
                        }
                        for (Direction direction : Direction.values()) {
                            pending.addLast(new TraversalNode(current.relative(direction), nextLeafRun));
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
