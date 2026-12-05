package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.numerikal.meo.block.StumpBlock;

public class MEOMiscEvent {
    public MEOMiscEvent(){
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator() || !player.isCrouching()
                    || !(level.getBlockState(hit.getBlockPos()).getBlock() instanceof StumpBlock stump)) {
                return net.minecraft.world.InteractionResult.PASS;
            }
            return stump.tryCraft(level, hit.getBlockPos(), player, player.getItemInHand(hand));
        });
    }
}
