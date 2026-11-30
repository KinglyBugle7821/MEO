package net.numerikal.meo.client.animation;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.client.animation.PlayerAnimationRegistry;

public final class PlayerAnimationManager {
    private PlayerAnimationManager(){}
    public static void playAnimation(AbstractClientPlayer player, Identifier animationId){
        var layer = PlayerAnimationAccess.getPlayerAnimationLayer(player, PlayerAnimationRegistry.ANIMATION_LAYER_ID);

        if (!(layer instanceof PlayerAnimationController controller)) return;

        boolean success = controller.triggerAnimation(animationId);
        if (!success){
            System.err.println("[MEO] Failed to play animation: " + animationId);
        }
    }
    public static void stopAnimation(AbstractClientPlayer player){
        var layer = PlayerAnimationAccess.getPlayerAnimationLayer(
                player,
                PlayerAnimationRegistry.ANIMATION_LAYER_ID
        );

        if (layer instanceof PlayerAnimationController controller) {
            controller.stopTriggeredAnimation();
        }
    }
}
