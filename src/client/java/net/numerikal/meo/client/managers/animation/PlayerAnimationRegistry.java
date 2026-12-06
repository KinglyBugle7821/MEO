package net.numerikal.meo.client.managers.animation;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.animation.layered.modifier.FirstPersonOffsetModifier;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonConfiguration;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import com.zigythebird.playeranimcore.enums.PlayState;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;

public final class PlayerAnimationRegistry {

    public static final Identifier ANIMATION_LAYER_ID =
            MEO.id("interactions");

    private PlayerAnimationRegistry() {}

    public static void register() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(
                ANIMATION_LAYER_ID,
                1500,
                player -> {
                    PlayerAnimationController controller =
                            new PlayerAnimationController(
                                    player,
                                    (ctrl, state, setter) -> PlayState.STOP
                            );

                    controller.setFirstPersonMode(
                            FirstPersonMode.THIRD_PERSON_MODEL
                    );

                    controller.setFirstPersonConfiguration(
                            new FirstPersonConfiguration()
                                    .setShowRightArm(true)
                                    .setShowLeftArm(true)
                                    .setShowRightItem(true)
                                    .setShowLeftItem(true)
                                    .setShowArmor(false)
                    );

                    controller.setFirstPersonFollowsCamera(true);

                    controller.addModifier(
                            new FirstPersonOffsetModifier(3.0F),
                            0);
                    controller.setFirstPersonTransitionLength(4);

                    return controller;
                }
        );
    }
}