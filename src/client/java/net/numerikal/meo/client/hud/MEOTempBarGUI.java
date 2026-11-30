package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOTempBarGUI {

    private static final Identifier THERMOMETER = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/thermometer.png");
    private static final Identifier THERMOMETER_ARROW = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/thermometer_arrow.png");

    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            Player player = client.player;
            if (player == null) return;

            float playerTemperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37f);
            int temperature = Math.round(7.8f * Math.max(Math.min(playerTemperature, 42), 32) - 288.6f);

            int barWidth = 81;
            int barHeight = 9;

            int barX = width / 2 + 91 - barWidth;
            int barY = height - 49 - barHeight - 2;

            int arrowWidth = 8;
            int arrowHeight = 8;

            int arrowX = barX + (barWidth - arrowWidth) / 2 + temperature;
            int arrowY = barY + (barHeight - arrowHeight) / 2 - 2;
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER,
                    barX, barY,
                    0, 0,
                    81, 9,
                    81, 9
            );
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER_ARROW,
                    arrowX, arrowY,
                    0, 0,
                    8, 8,
                    8, 8
                    );
        };
    }
}
