package net.numerikal.meo.client.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.animation.PlayerAnimationManager;
import net.numerikal.meo.client.hud.*;
import net.numerikal.meo.client.interaction.ClientKnappingInteraction;
import net.numerikal.meo.interaction.KnappingInteraction;
import net.numerikal.meo.network.payload.KnappingDataPayload;
import org.lwjgl.glfw.GLFW;

public class KeyHandler {
    public static void register(){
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
        KeyMapping knapping = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.knapping",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_R,
                        MEO_CATEGORY
                ));
        KeyMapping strikeKnapping = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.meo.knapping_strike",
                        InputConstants.Type.MOUSE,
                        GLFW.GLFW_MOUSE_BUTTON_1,
                        MEO_CATEGORY
                ));

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (MEOKnappingGUI.visible) {
                client.options.keyUp.setDown(false);
                client.options.keyDown.setDown(false);
                client.options.keyLeft.setDown(false);
                client.options.keyRight.setDown(false);
                client.options.keyJump.setDown(false);
                client.options.keyShift.setDown(false);
                client.options.keySprint.setDown(false);
                client.options.keyAttack.setDown(false);
                while (client.options.keyAttack.consumeClick()) {}
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LocalPlayer player = client.player;
            if (player == null) return;
            while (strikeKnapping.consumeClick()) {
                ClientKnappingInteraction.onClientKnapping(client);
            }
            while (openInjuryKey.consumeClick()) {
                MEOInjuryGUI.visible = !MEOInjuryGUI.visible;
            }
            while (switchHUDKey.consumeClick()){
                MEOFatigueGUI.visible = !MEOFatigueGUI.visible;
                MEOStaminaGUI.visible = !MEOStaminaGUI.visible;
            }
            while (openMEOAttributesKey.consumeClick()) {
                MEOAttributesGUI.visible = !MEOAttributesGUI.visible;
            }
            while (knapping.consumeClick()){
                if (MEOKnappingGUI.visible) {
                    MEOKnappingGUI.close(player);
                    ClientPlayNetworking.send(new KnappingDataPayload(false, 0));
                    continue;
                }
                if (client.level == null || !player.isAlive() || client.gui.screen() != null
                        || !KnappingInteraction.isFacingStone(client.level, player)) {
                    player.sendOverlayMessage(Component.translatable("interaction.knapping.missing_stone"));
                    continue;
                }
                MEOKnappingGUI.open();
                PlayerAnimationManager.playAnimation(player, MEOPlayerAnimations.KNAPPING_KNEEL);
            }
            if (MEOKnappingGUI.visible && (!player.isAlive() || client.gui.screen() != null || client.level == null
                    || !KnappingInteraction.isFacingStone(client.level, player))) {
                MEOKnappingGUI.close(player);
                ClientPlayNetworking.send(new KnappingDataPayload(false, 0));
            }
        });
    }
}
