package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;
import net.numerikal.meo.block.CarpenterBenchBlock;
import net.numerikal.meo.block.StumpBlock;

public class MEOMiscEvent {
    public MEOMiscEvent(){
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (!player.isSpectator()
                    && player.isCrouching()
                    && level.getBlockState(hit.getBlockPos()).getBlock() instanceof StumpBlock stump) {
                return stump.tryCraft(level, hit.getBlockPos(), player, player.getItemInHand(hand));
            }
            if (!player.isSpectator()
                    && player.isCrouching()
                    && level.getBlockState(hit.getBlockPos()).getBlock() instanceof CarpenterBenchBlock carpenterBench) {
                return carpenterBench.tryCraft(level, hit.getBlockPos(), player, player.getItemInHand(hand));
            }

            return InteractionResult.PASS;
        });
    }
}
