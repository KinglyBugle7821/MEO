package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.world.InteractionResult;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOMiniHelper;

public class MEOBlockBreakingEvent {
    public MEOBlockBreakingEvent(){
        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
            if (player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f) >= 0.4f)
                MEOMiniHelper.hurtServer(player, MEODamageTypes.BLEEDING_DAMAGE, 1);
            return InteractionResult.PASS;
        });
    }
}
