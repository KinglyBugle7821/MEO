package net.numerikal.meo.client.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.hud.MEOAttributesGUI;
import net.numerikal.meo.client.hud.MEOFatigueGUI;
import net.numerikal.meo.client.hud.MEOInjuryGUI;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import org.lwjgl.glfw.GLFW;

public class KeyHandler {
    private static boolean jumpHeldBeforeInteractionLock;
    private static boolean crouchHeldBeforeInteractionLock;
    private static boolean upHeldBeforeInteractionLock;
    private static boolean downHeldBeforeInteractionLock;

    public static boolean isJumpHeldForInteraction() {
        return jumpHeldBeforeInteractionLock;
    }

    public static boolean isCrouchHeldForInteraction() {
        return crouchHeldBeforeInteractionLock;
    }

    public static boolean isUpHeldForInteraction() {
        return upHeldBeforeInteractionLock;
    }

    public static boolean isDownHeldForInteraction() {
        return downHeldBeforeInteractionLock;
    }

    public static void register() {
        KeyMapping.Category MEO_CATEGORY = KeyMapping.Category.register(
                MEO.id("meo_category")
        );
        KeyMapping openInjuryKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.open_injury",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_I,
                        MEO_CATEGORY
                ));
        KeyMapping switchHUDKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.switch_hud",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_J,
                        MEO_CATEGORY
                ));
        KeyMapping openMEOAttributesKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.open_meo_attributes_key",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_K,
                        MEO_CATEGORY
                ));
        KeyMapping interactKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.interact",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_R,
                        MEO_CATEGORY
                ));
        KeyMapping interactionActionKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.interaction_action",
                        InputConstants.Type.MOUSE,
                        GLFW.GLFW_MOUSE_BUTTON_1,
                        MEO_CATEGORY
                ));

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            jumpHeldBeforeInteractionLock = client.options.keyJump.isDown();
            crouchHeldBeforeInteractionLock = client.options.keyShift.isDown();
            upHeldBeforeInteractionLock = client.options.keyUp.isDown();
            downHeldBeforeInteractionLock = client.options.keyDown.isDown();
            if (ClientInteractionManager.shouldLockMovement()) {
                client.options.keyUp.setDown(false);
                client.options.keyDown.setDown(false);
                client.options.keyLeft.setDown(false);
                client.options.keyRight.setDown(false);
                client.options.keyJump.setDown(false);
                client.options.keyShift.setDown(false);
                client.options.keySprint.setDown(false);
            }
            if (ClientInteractionManager.shouldBlockAttackKey()) {
                client.options.keyAttack.setDown(false);
                while (client.options.keyAttack.consumeClick()) {}
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LocalPlayer player = client.player;
            if (player == null) return;

            while (interactionActionKey.consumeClick()) {
                ClientInteractionManager.handleActionKey(client, player);
            }
            while (openInjuryKey.consumeClick()) {
                MEOInjuryGUI.visible = !MEOInjuryGUI.visible;
            }
            while (switchHUDKey.consumeClick()) {
                MEOFatigueGUI.visible = !MEOFatigueGUI.visible;
            }
            while (openMEOAttributesKey.consumeClick()) {
                MEOAttributesGUI.visible = !MEOAttributesGUI.visible;
            }
            while (interactKey.consumeClick()) {
                ClientInteractionManager.handleInteractKey(client, player);
            }

            ClientInteractionManager.tick(client, player);
        });
    }
}
