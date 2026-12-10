package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOStaminaGUI {
    public static boolean visible = true;

    private static final Identifier STAMINA_BAR = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/thermometer_and_stamina.png");

    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();

            Player player = client.player;

            if (player == null) return;
            float stamina = player.getAttachedOrElse(MEOAttachments.STAMINA, 1F);

            visible = stamina != 1;
            if (!visible) return;

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            int staminaWidth = 80, staminaHeight = 2;
            int staminaX = width / 2 - staminaWidth / 2;
            int staminaY = height - 32 - staminaHeight;

            int staminaVariableWidth = staminaWidth / 2 - Math.round(-(staminaWidth / 2) * stamina + (staminaWidth / 2));
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    STAMINA_BAR,
                    staminaX + (staminaWidth - staminaVariableWidth) - staminaWidth / 2, staminaY,
                    1, 48,
                    staminaVariableWidth, staminaHeight - 1,
                    139, 49
            );
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    STAMINA_BAR,
                    staminaX + staminaWidth / 2, staminaY,
                    42, 48,
                    staminaVariableWidth, staminaHeight - 1,
                    139, 49
            );
        };
    }
}
